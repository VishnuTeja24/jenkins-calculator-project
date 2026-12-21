pipeline {

    agent any

    stages {

        stage('Build') {
            steps {
                echo 'Building Calculator Application'

                bat 'javac -d build Calculator.java CalculatorTest.java'
            }
        }

        stage('Test') {
            steps {
                echo 'Testing Calculator Application'

                bat 'java -cp build CalculatorTest'
            }
        }

        stage('Package') {
            steps {
                echo 'Packaging Application'

                bat 'jar cf calculator.jar -C build .'
            }
        }

        stage('Deploy') {
            steps {
                echo 'Deployment stage completed'
            }
        }
    }

    post {
        success {
            echo 'Pipeline executed successfully!'
        }

        failure {
            echo 'Pipeline failed!'
        }
    }
}
