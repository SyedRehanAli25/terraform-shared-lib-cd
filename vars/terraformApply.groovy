def call(Map args = [:]) {
    def path = args.path ?: '.'
    def env  = args.env ?: 'dev'

    echo "CD: terraform apply for ${env}"

    sh """
      terraform -chdir=${path} apply \
        -input=false \
        -auto-approve \
        ${env}.tfplan
    """
}
