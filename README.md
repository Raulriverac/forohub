# 📚 ForoHub API

![Java](https://img.shields.io/badge/Java-25-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.x-brightgreen)
![MySQL](https://img.shields.io/badge/MySQL-Database-blue)
![JWT](https://img.shields.io/badge/JWT-Security-red)

API REST desarrollada con **Spring Boot** para la gestión de tópicos en un foro.

Proyecto realizado como parte del challenge backend de **Alura Latam**.

---

# 🚀 Tecnologías utilizadas

* Java
* Spring Boot
* Spring Security
* JWT
* Spring Data JPA
* Hibernate
* MySQL
* Maven
* Insomnia

---

# 🧠 Arquitectura del proyecto

```
forohub
│
├── controller
│       TopicoController
│       AutenticacionController
│
├── domain
│   ├── topico
│   │       Topico
│   │
│   └── usuario
│           Usuario
│
├── repository
│       TopicoRepository
│       UsuarioRepository
│
└── infra
    └── security
            SecurityConfigurations
            SecurityFilter
            TokenService
```

---

# 🔐 Seguridad

La API utiliza autenticación basada en **JWT**.

Flujo de autenticación:

1. Usuario hace login
2. El servidor genera un token JWT
3. El cliente envía el token en cada request

Header requerido:

```
Authorization: Bearer TOKEN
```

---

# 📡 Endpoints

## Login

POST /login

```
{
 "login":"admin",
 "clave":"123456"
}
```

---

## Crear tópico

POST /topicos

```
{
 "titulo":"Problema con Spring",
 "mensaje":"No entiendo JWT",
 "autor":"Fabiola",
 "curso":"Spring Boot"
}
```

---

## Listar tópicos

GET /topicos?page=0&size=5

---

## Buscar tópico

GET /topicos/{id}

---

## Actualizar tópico

PUT /topicos/{id}

---

## Eliminar tópico

DELETE /topicos/{id}

---

# 📊 Ejemplo de respuesta

```
{
 "id":1,
 "titulo":"Problema con Spring",
 "mensaje":"No entiendo JWT",
 "autor":"Fabiola",
 "curso":"Spring Boot"
}
```

---

# 🗄️ Base de datos

Motor utilizado:

MySQL

Tabla principal:

```
topicos
```

Campos:

* id
* titulo
* mensaje
* autor
* curso

---

# 🧪 Pruebas de la API

Las pruebas se realizaron con:

Insomnia

---

# ⚙️ Instalación

1 Clonar repositorio

```
git clone https://github.com/TU_USUARIO/forohub.git
```

2 Entrar al proyecto

```
cd forohub
```

3 Ejecutar aplicación

```
mvn spring-boot:run
```

---

# 🌐 Acceso a la API

```
http://localhost:8080
```

---

# 👩‍💻 Autor

Proyecto desarrollado por **Raul Rivera** como parte del challenge backend de Alura.

---

# ⭐ Contribuciones

Si deseas contribuir puedes hacer un **fork** del proyecto y enviar un **pull request**.
