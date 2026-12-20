pipeline{
  agent any
  stages{
    stage('checkout'){
      steps{
        checkout scm
      }
    }
    stage('build'){
      steps{
        echo 'building the application'
        bat 'javac Calculator.java'
      }
    }
    stage('test'){
      steps{
        echo 'testing the application'
        bat 'java -ea Calculator'
      }
    }
    stage('run'){
      steps{
        echo 'running the application'
        bat 'java Calculator.java'
      }
    }
  }
    post{
      success{
        echo 'build passed'
      }
      failure{
        echo 'build failed'
      }
  }
}
