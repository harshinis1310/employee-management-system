pipeline {
    agent any

    tools {
        jdk 'JDK21'
        maven 'Maven3'
    }

    environment {
        DOCKER_REPO = 'YOUR_DOCKERHUB_USERNAME/employee-management-system'
    }

    stages {

        stage('Checkout') {
            steps {
                echo 'Checking out source code from GitHub...'
                checkout scm
            }
        }

        stage('Maven Validate') {
            steps {
                echo 'Validating Maven project...'
                bat 'mvn -B validate'
            }
        }

        stage('Maven Clean Package') {
            steps {
                echo 'Compiling, testing and packaging...'
                bat 'mvn -B clean package'
            }
        }

        stage('JUnit Test Results') {
            steps {
                echo 'Publishing JUnit test results...'
                junit 'target/surefire-reports/*.xml'
            }
        }

        stage('Docker Image Build') {
            steps {
                echo 'Building Docker Image...'
                bat 'docker build -t %DOCKER_REPO%:%BUILD_NUMBER% .'
            }
        }

        stage('Docker Image Tag') {
            steps {
                echo 'Tagging Docker Image...'
                bat 'docker tag %DOCKER_REPO%:%BUILD_NUMBER% %DOCKER_REPO%:latest'
            }
        }

        stage('Push to Docker Hub') {
            steps {
                withCredentials([
                    usernamePassword(
                        credentialsId: 'dockerhub-credentials',
                        usernameVariable: 'DOCKER_USERNAME',
                        passwordVariable: 'DOCKER_PASSWORD'
                    )
                ]) {
                    bat '''
                        @echo off
                        echo Logging in to Docker Hub...
                        powershell.exe -NoLogo -NoProfile -NonInteractive -ExecutionPolicy Bypass -Command "$env:DOCKER_PASSWORD | docker login --username $env:DOCKER_USERNAME --password-stdin; exit $LASTEXITCODE"
                        if errorlevel 1 exit /b 1

                        echo Pushing build-number image...
                        docker push %DOCKER_REPO%:%BUILD_NUMBER%
                        if errorlevel 1 (
                            docker logout
                            exit /b 1
                        )

                        echo Pushing latest image...
                        docker push %DOCKER_REPO%:latest
                        if errorlevel 1 (
                            docker logout
                            exit /b 1
                        )

                        echo Both images pushed successfully!
                        docker logout
                        exit /b 0
                    '''
                }
            }
        }
    }

    post {
        success {
            echo 'Pipeline completed successfully! Image pushed to Docker Hub.'
        }

        failure {
            echo 'Pipeline failed. Check the Console Output above.'
        }
    }
}