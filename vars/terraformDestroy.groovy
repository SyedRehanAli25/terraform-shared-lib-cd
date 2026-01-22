def call(Map args = [:]) {
    def path = args.path ?: '.'
    def env  = args.env ?: 'dev'

    echo "CD: terraform destroy for ${env}"

    sh """
      terraform -chdir=${path} destroy \
        -auto-approve \
        -var-file=env/${env}.tfvars
    """
}

