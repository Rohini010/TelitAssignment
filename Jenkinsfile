
pipeline {

    agent any

    tools {
        jdk 'JDK21'
        maven 'Maven3'
    }

    options {
        timestamps()
        timeout(time: 30, unit: 'MINUTES')
        buildDiscarder(
            logRotator(numToKeepStr: '10')
        )
    }

    stages {

        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build') {
            steps {
                bat 'mvn clean compile'
            }
        }

        stage('Run E2E Tests') {
            steps {
                bat 'mvn clean test'
            }
        }
    }

    post {

        always {
            archiveArtifacts(
                artifacts: 'target/surefire-reports/**/*',
                allowEmptyArchive: true
            )
        }

        success {
            echo 'E2E Tests Passed!'
        }

        failure {
            echo 'E2E Tests Failed!'
        }

        cleanup {
            echo 'Pipeline execution completed.'
        }
    }
}
