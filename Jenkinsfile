
pipeline {

    agent {
        label 'windows'
    }

    tools {
        maven 'Maven3'
    }

	
    options {
        timestamps()
        disableConcurrentBuilds()
        skipDefaultCheckout(true)
    }
    
    triggers {
    cron('TZ=Asia/Kolkata\n0 22 * * *')
	}
	

    parameters {

        choice(
            name: 'BROWSER',
            choices: ['chrome', 'firefox', 'edge'],
            description: 'Select the browser'
        )

        choice(
            name: 'TEST_SUITE',
            choices: ['regression', 'smoke', 'all'],
            description: 'Select the test suite'
        )

        choice(
            name: 'ENVIRONMENT',
            choices: ['qa', 'dev', 'uat'],
            description: 'Select the application environment'
        )
    }

    stages {

        stage('Checkout') {

            steps {

                echo 'Downloading source code from GitHub'

                git branch: 'main',
                    url: 'https://github.com/Chandra091999/Java-Selenium-BDD-Framework.git'
            }
        }

        stage('Verify Configuration') {

            steps {

                echo "Browser: ${params.BROWSER}"
                echo "Test Suite: ${params.TEST_SUITE}"
                echo "Environment: ${params.ENVIRONMENT}"

                bat 'java -version'
                bat 'mvn -version'
            }
        }

        stage('Execute Automation Tests') {

            steps {

                echo 'Starting automation test execution'

                bat """
                    mvn clean test -P${params.TEST_SUITE} -Dbrowser=${params.BROWSER} -Denvironment=${params.ENVIRONMENT}
                """
            }
        }
    }

    post {

        always {

            echo 'Publishing automation test reports'

            junit testResults: 'target/surefire-reports/TEST-*.xml',
                  allowEmptyResults: false

            publishHTML(target: [
                reportDir: 'target',
                reportFiles: 'cucumber-report.html',
                reportName: 'Cucumber HTML Report',
                keepAll: true,
                alwaysLinkToLastBuild: true,
                allowMissing: false
            ])
        }

        success {
            echo 'Automation tests completed successfully'
        }

        failure {
            echo 'Automation execution failed. Check console output and reports.'
        }

        unstable {
            echo 'Build completed with unstable results'
        }
    }
}
