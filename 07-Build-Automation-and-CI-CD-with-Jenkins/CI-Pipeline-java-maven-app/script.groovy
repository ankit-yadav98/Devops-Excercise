def buildJar(){
    echo "Building application..."
    dir('07-Build-Automation-and-CI-CD-with-Jenkins/CI-Pipeline-java-maven-app'){
        sh 'mvn -version'
        sh 'mvn package'
    }
}

def buildImage(){
    echo "Building the docker image..."
    withCredentials([usernamePassword(credentialsId: 'dockerhub-cred' , usernameVariable: 'USER', passwordVariable: 'PASS')]){
        dir('07-Build-Automation-and-CI-CD-with-Jenkins/CI-Pipeline-java-maven-app'){
            sh 'docker build -t ankityadav98/demo-app:2.0 .'
            sh 'echo $PASS | docker login -u $USER --password-stdin'
            sh 'docker push ankityadav98/demo-app:2.0'
        }
    }
}

def deployApp(){
    echo "deploying application..."
}

return this