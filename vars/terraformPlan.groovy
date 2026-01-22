def call(Map args = [:]) {
    def path = args.path ?: '.'
    def env  = args.env ?: 'dev'

    echo "CD: terraform plan for ${env}"

    sh """
      terraform -chdir=${path} plan \
        -input=false \
        -var-file=env/${env}.tfvars \
        -out=${env}.tfplan
    """
}
