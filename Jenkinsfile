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
    }

    post {
        always {
            cleanWs()
        }
    }
}
 
