def call(String imageName, String newTag, String manifestPath, String gitCredId = 'github-creds') {
    withCredentials([usernamePassword(credentialsId: gitCredId, usernameVariable: 'GIT_USER', passwordVariable: 'GIT_TOKEN')]) {
        sh """
            sed -i "s|${imageName}:[^[:space:]]*|${imageName}:${newTag}|g" ${manifestPath}
            git config user.name "R82-desing"
            git config user.email "jenkins@local"
            git add ${manifestPath}
            git diff --cached --quiet || (git commit -m "chore: update ${imageName} tag to ${newTag} [skip ci]" && git push https://${GIT_USER}:${GIT_TOKEN}@github.com/R82-desing/Devops-Mega-Project-Jenkins-ArgoCD.git main)
        """
    }
}
