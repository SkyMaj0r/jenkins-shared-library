def call(String outputJarName) {
    stage('Compile Java') {
        sh 'javac *.java'
    }
    stage('Package JAR') {
        sh "jar cvf ${outputJarName} *.class"
    }
}