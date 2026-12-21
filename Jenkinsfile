pipeline {
    agent any

    environment {
        APP_NAME = 'Calculator'
        APP_VERSION = '1.0'
    }

    parameters {
        choice(
            name: 'ENVIRONMENT',
            choices: ['dev', 'qa', 'prod'],
            description: 'Select deployment environment'
        )
    }

    stages {

        stage('Build') {
            steps {
                echo "Building ${env.APP_NAME}"

                bat 'if not exist build mkdir build'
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
                echo 'Creating JAR file'

                bat 'jar cf calculator.jar -C build .'

                archiveArtifacts artifacts: 'calculator.jar',
                                 fingerprint: true
            }
        }

        stage('Production Approval') {
            when {
                expression {
                    params.ENVIRONMENT == 'prod'
                }
            }

            steps {
                timeout(time: 15, unit: 'MINUTES') {
                    input message: 'Approve production deployment?',
                          ok: 'Deploy'
                }
            }
        }

        stage('Deploy') {
            steps {
                echo "Application: ${env.APP_NAME}"
                echo "Version: ${env.APP_VERSION}"
                echo "Environment: ${params.ENVIRONMENT}"

                echo 'Deployment simulation completed'
            }
        }
    }

    post {

        success {
            echo 'Pipeline completed successfully!'
        }

        failure {
            echo 'Pipeline failed. Check console logs.'
        }

        aborted {
            echo 'Pipeline was aborted.'
        }

        always {
            echo 'Pipeline execution finished.'
        }
    }
}
