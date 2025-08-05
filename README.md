-Hay que crear las dependencias en el pom
Dependencias básicas:
    JPA
    Starter-security
    starter-web
    starter-validation
    mysql-connector-j
    starter-test
    security-test
Dependencias para validaciones:
    jakarta.validation-api
    hibernate-validator
Dependencias para el JWT
    jjwt
    jaxb-api
    jaxb-runtime
Hacer las carpetas: modules, security, utils

Configurar primero el DBConnection para poder agregarlo al properties

Configuar todos los archivos

para entrar a Swagger: http://localhost:8080/swagger-ui/index.html
los pasos son:
1.Crear el rol de de admin y crea un user con esa base de datos
2.Dentro de PasswordEncoder tienes que ejecutar el main para que te de la contraseña encriptada
3.Actualiza la contraseña que pusiste por la encriptada
4.Abre postman e inicia sesión:
    http://localhost:8080/api/auth
con el body de 
    {
        "username": "root",
        "password": "root"
    }
Debe de darte un token que copiaremos y pegaremos en la seccion de authorize de Swagger

y ya podemos registrar un nuevo usuario, este es el body request que usualmente se le pone al swagger:
    {
        "username": "nuevoAdmin",
        "password": "root1",
        "rol": {
            "id": 1,
            "name": "ADMIN"
        }
    }
