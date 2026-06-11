package com.example.project_springboot_y_angular;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

/** URLs
 * http://localhost:8080/api/apirest
 * http://localhost:8080/
 * http://localhost:8080/productos
 * http://localhost:8080/swagger-ui/index.html
 * http://localhost:8080/v3/api-docs
 */

@SpringBootApplication
@EnableScheduling
public class ProjectSpringbootYAngularApplication {
    public static void main(String[] args) {
        SpringApplication.run(ProjectSpringbootYAngularApplication.class, args);
        System.out.println("Running");
    }
}

/*
Hacer dos controller, uno con apirest y otra normal
Para el controller con apirest usaremos @RestController
Para el web utilizaremos el @Controller

Motor de templates
thymeleaf - motor de plantillas

Hacer una web que te renderice una tabla de un array de 5 o mas cuadros

-- Revisar Hibernate

- Estudiar docker

- Pasar la lista a una base de datos (elegir una, si es posible a H2)

- Wsl

- Intetar poner una base de datos en docker en caso de no poder hacer una base de datos en el pc


Pasos:
1. Instalar WSL2
2. Instalar Ubuntu dentro de WSL
3. Instalar/configurar Docker
4. Levantar una base de datos en Docker
5. Conectar Spring Boot a esa BD
6. Añadir JPA/Hibernate
7. Persistencia real
*/