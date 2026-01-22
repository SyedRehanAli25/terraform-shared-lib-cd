def call(Map args = [:]) {
    def path = args.path ?: '.'

    echo "CD: terraform init in ${path}"

    sh """
      terraform -chdir=${path} init \
        -input=false \
        -backend=true
    """
}
