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
                sh 'mvn clean compile'
            }
        }

        stage('Test') {
            steps {
                sh 'mvn test'
            }
        }
    }
}
