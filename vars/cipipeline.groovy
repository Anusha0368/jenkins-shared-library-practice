def call() {
pipeline {
agent any

stages {
stsge('Build') {
steps {
echo 'building application'
}
}
stage('test') {
steps {
echo 'testing application'
}
}
}
}
}
