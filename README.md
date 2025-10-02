# 🛠️ Microservicios con Spring Boot, Spring Cloud y MongoDB

Este proyecto implementa una arquitectura de microservicios con **Spring Boot 3**, **Spring Cloud**, **Eureka Server** (Service Discovery), **Config Server** (Configuración centralizada) y **MongoDB** como base de datos.

---

## 📌 Estructura del proyecto

```
ecommerce/
 ├── config-server/          # Servidor de configuración centralizada
 ├── discovery-server/       # Eureka Server (Service Registry)
 ├── customer-microservice/  # Microservicio de clientes con MongoDB
```

---

## 🚀 Tecnologías

* **Java 17+**
* **Spring Boot 3**
* **Spring Cloud 2023**
* **Eureka Server / Client**
* **Spring Cloud Config Server**
* **MongoDB**
* **Maven**

---

## ⚙️ Configuración

### 🔹 1. Config Server (`config-server`)

Archivo: `src/main/resources/application.yml`

```yaml
spring:
  application:
    name: config-server
  profiles:
    active: native
  cloud:
    config:
      server:
        native:
          search-locations: classpath:/config

server:
  port: 8888
```

En `src/main/resources/config/` se encuentran las configuraciones de cada microservicio:

* `discovery-server.yml`
* `customer-microservice.yml`

---

### 🔹 2. Discovery Server (`discovery-server`)

Archivo de configuración (`discovery-server.yml` en config-server):

```yaml
server:
  port: 8761

eureka:
  instance:
    hostname: localhost
  client:
    register-with-eureka: false
    fetch-registry: false
    service-url:
      defaultZone: http://${eureka.instance.hostname}:${server.port}/eureka/
```

Clase principal:

```java
@SpringBootApplication
@EnableEurekaServer
public class DiscoveryServerApplication {
    public static void main(String[] args) {
        SpringApplication.run(DiscoveryServerApplication.class, args);
    }
}
```

---

### 🔹 3. Customer Microservice (`customer-microservice`)

Archivo de configuración (`customer-microservice.yml` en config-server):

```yaml
spring:
  application:
    name: customer-microservice
  data:
    mongodb:
      host: localhost
      port: 27017
      database: customer_db
      username: root
      password: pass
      authentication-database: admin

server:
  port: 8091

eureka:
  client:
    service-url:
      defaultZone: http://localhost:8761/eureka/
```

Dependencias principales (`pom.xml`):

```xml
<dependency>
    <groupId>org.springframework.cloud</groupId>
    <artifactId>spring-cloud-starter-netflix-eureka-client</artifactId>
</dependency>
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-data-mongodb</artifactId>
</dependency>
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-web</artifactId>
</dependency>
```

Clase principal:

```java
@SpringBootApplication
@EnableEurekaClient
public class CustomerMicroserviceApplication {
    public static void main(String[] args) {
        SpringApplication.run(CustomerMicroserviceApplication.class, args);
    }
}
```

---

## ▶️ Ejecución

1. Levantar **MongoDB** (local o Docker):

```bash
docker run -d -p 27017:27017 \
  -e MONGO_INITDB_ROOT_USERNAME=root \
  -e MONGO_INITDB_ROOT_PASSWORD=pass \
  mongo:6
```

2. Levantar los servicios en este orden:

   * **Config Server** → [http://localhost:8888](http://localhost:8888)
   * **Discovery Server** → [http://localhost:8761](http://localhost:8761)
   * **Customer Microservice** → [http://localhost:8091](http://localhost:8091)

3. Verifica que el `customer-microservice` aparece en el panel de Eureka.

---

## 📂 Endpoints del Customer Microservice

Ejemplo de controlador REST:

```java
@RestController
@RequestMapping("/api/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerRepository repository;

    @PostMapping
    public Customer save(@RequestBody Customer customer) {
        return repository.save(customer);
    }

    @GetMapping
    public List<Customer> findAll() {
        return repository.findAll();
    }
}
```

---

## 📜 Licencia

Este proyecto se distribuye bajo la licencia MIT.
