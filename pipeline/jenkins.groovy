pipeline {
    agent any

    parameters {
        choice(name: 'OS', choices: ['linux', 'darwin', 'windows', 'all'], description: 'Target OS')
        choice(name: 'ARCH', choices: ['amd64', 'arm64'], description: 'Target architecture')
    }

    environment {
        REPO = 'https://github.com/HelenZalizniuk/kbot'
        BRANCH = 'main'
        REGISTRY = 'ghcr.io/helenzalizniuk/kbot'
        APP_VERSION = "v1.0.0"
    }

    stages {
        stage('Clone') {
            steps {
                echo 'Cloning repository...'
                git branch: "${env.BRANCH}", url: "${env.REPO}"
            }
        }

        stage('Build') {
            steps {
                echo "Building for OS=${params.OS} ARCH=${params.ARCH}"
                sh '''
                    docker build \
                      --platform ${OS}/${ARCH} \
                      -t ${REGISTRY}:${APP_VERSION}-${OS}-${ARCH} .
                '''
            }
        }

        stage('Push') {
            steps {
                echo 'Pushing image to registry...'
                sh '''
                    echo "docker push ${REGISTRY}:${APP_VERSION}-${OS}-${ARCH}"
                '''
            }
        }
    }

    post {
        success {
            echo "Pipeline completed successfully for ${params.OS}/${params.ARCH}"
        }
        failure {
            echo "Pipeline failed"
        }
    }
}
