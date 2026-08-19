# 0.- Credential Grafana
    Import add a Empty character to start the credential.
# 1. Comprobar sustitución de .env
podman-compose config

# 2. Localizar Grafana
podman ps

# 3. Comprobar variables reales del contenedor
podman exec -it <grafana> env | grep GF_SECURITY

# 4. Detectar espacios/caracteres adicionales
podman exec -it <grafana> sh -c \
'printf "USER=[%s]\nPASS=[%s]\n" "$GF_SECURITY_ADMIN_USER" "$GF_SECURITY_ADMIN_PASSWORD"'

# 5. Comprobar longitudes
podman exec -it <grafana> sh -c \
'echo "USER length: ${#GF_SECURITY_ADMIN_USER}"; echo "PASS length: ${#GF_SECURITY_ADMIN_PASSWORD}"'

# 6. Revisar .env
cat -vet .env

# 7. Revisar persistencia
podman exec -it <grafana> ls -lah /var/lib/grafana

# 8. Revisar logs
podman logs <grafana> 2>&1 | grep -i auth