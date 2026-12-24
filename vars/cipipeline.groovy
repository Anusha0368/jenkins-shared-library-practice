def call() {
pipeline {
agent any

stages {
stage('Build') {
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
