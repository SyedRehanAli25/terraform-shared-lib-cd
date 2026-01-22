def call(Map args = [:]) {
    def path = args.path ?: '.'

    echo "Running terraform validate in ${path}"

    sh """
      terraform -chdir=${path} validate
    """
}

