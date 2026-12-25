pipeline {
    agent any

    stages {
        stage('Checkout') {
            steps {
                echo 'Checking out Airline Booking project'
            }
        }

        stage('Build') {
            steps {
                sh 'mvn clean package -DskipTests'
            }
        }

        stage('Test') {
            steps {
                sh 'mvn test'
            }
        }

        stage('Archive') {
            steps {
                archiveArtifacts artifacts: 'target/*.jar',
                                 fingerprint: true
            }
        }

        stage('Application Health Check') {
            steps {
                script {
                    try {
                        sh '''
                            JAR=$(find target -maxdepth 1 -name "*.jar" ! -name "*.original" | head -n 1)

                            if [ -z "$JAR" ]; then
                                echo "ERROR: Application JAR not found"
                                exit 1
                            fi

                            nohup java -jar "$JAR" > app.log 2>&1 &
                            echo $! > app.pid

                            for i in $(seq 1 30); do
                                RESPONSE=$(curl -fsS http://localhost:8080/api/health 2>/dev/null || true)

                                if [ "$RESPONSE" = "Airline Booking Application is UP" ]; then
                                    echo "$RESPONSE"
                                    echo "Application health check PASSED"
                                    exit 0
                                fi

                                sleep 2
                            done

                            echo "ERROR: Application health check FAILED"
                            cat app.log
                            exit 1
                        '''
                    } finally {
                        sh '''
                            if [ -f app.pid ]; then
                                PID=$(cat app.pid)

                                if kill -0 "$PID" 2>/dev/null; then
                                    kill -15 "$PID" 2>/dev/null || true

                                    for i in $(seq 1 15); do
                                        if ! kill -0 "$PID" 2>/dev/null; then
                                            break
                                        fi
                                        sleep 1
                                    done

                                    if kill -0 "$PID" 2>/dev/null; then
                                        echo "ERROR: Temporary application did not stop."
                                        exit 1
                                    fi
                                fi

                                rm -f app.pid
                            fi
                        '''
                    }
                }
            }
        }

        stage('Deploy') {
            steps {
                sh '''
                    echo "Preparing application for deployment..."

                    cp target/airline-booking-app-0.0.1-SNAPSHOT.jar /opt/airline-deployment/new.jar

                    echo "Starting deployment script..."

                    /opt/airline-deployment/deploy.sh
                '''
            }
        }
    }

    post {
        always {
            cleanWs()
        }
    }
}

