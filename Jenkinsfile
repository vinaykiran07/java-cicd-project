
pipeline {
    agent any

    options {
        timestamps()
    }

    environment {
        IMAGE_NAME = 'employee-management:1.0'
        CONTAINER_NAME = 'employee-management'
        APP_PORT = '8082'
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Build and Test') {
            steps {
                sh 'chmod +x mvnw'
                sh './mvnw clean package'
            }
        }

        stage('Docker Build') {
            steps {
                sh 'docker build -t $IMAGE_NAME .'
            }
        }

        stage('Deploy') {
            steps {
                sh '''
                    docker rm -f $CONTAINER_NAME || true

                    docker run -d \
                      --restart unless-stopped \
                      --name $CONTAINER_NAME \
                      -p $APP_PORT:8080 \
                      $IMAGE_NAME
                '''
            }
        }

        stage('Verify') {
            steps {
                sh '''
                    sleep 10
                    curl --fail http://localhost:$APP_PORT/actuator/health
                '''
            }
        }
    }
}
