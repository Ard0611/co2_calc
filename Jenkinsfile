def ant(String target) {
    if (isUnix()) { sh "ant ${target}" } else { bat "ant ${target}" }
}
pipeline {
    agent any
    triggers { pollSCM('H/2 * * * *') }
    stages {
        stage('Build')    { steps { script { ant('clean compile') } } }
        stage('Test')     { steps { script { ant('test') } } }
        stage('Mutation') { steps { script { ant('mutation') } } }
        stage('SpotBugs') { steps { script { ant('spotbugs') } } }
        stage('Metrics')  { steps { script { ant('metrics') } } }
    }
    post { always { archiveArtifacts artifacts: 'reports/**', allowEmptyArchive: true } }
}
