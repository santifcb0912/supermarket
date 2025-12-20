
**Sobre el Proyecto**

Sistema backend RESTful desarrollado en Java y Spring Boot. El sistema simula la gestión completa de operaciones de una cadena de supermercados, incluyendo control de inventario, procesamiento de ventas con descuentos automáticos, gestión multi-sucursal y análisis de datos comerciales.

**Representa mi capacidad para:**

. Diseñar y desarrollar APIs RESTful escalables y mantenibles
. Implementar arquitecturas multicapa con separación de responsabilidades
. Trabajar con bases de datos relacionales usando JPA/Hibernate
. Aplicar patrones de diseño y principios SOLID
. Resolver problemas algorítmicos de manera eficiente

**Características Principales**

 **Gestión de Productos**

 .CRUD completo de productos con validaciones
 .Control automático de inventario y stock
. Categorización de productos
. Gestión de fechas de expiración
. Actualización automática de stock al realizar ventas


 **Gestión de Ventas**

. Registro de ventas con múltiples productos
. Cálculo automático de descuentos (15% para compras de 5+ unidades)
. Actualización transaccional de stock
. Sistema de estados de venta (SUCCESS/FAILED/PENDING)
. Borrado lógico con flag active (mantiene integridad de datos)
. Restricción de eliminación por rol (solo superusuarios)
. Cálculo automático de totales y subtotales


 **Gestión de Sucursales**

. CRUD completo de sucursales
. Asignación de ventas a sucursales específicas
. Información detallada (gerente, ubicación, horarios, contacto)


 **Análisis de Datos Comerciales**

. Productos más vendidos por sucursal 
. Filtrado de ventas por sucursal
. Consultas por rangos de fechas personalizadas
. Métricas agregadas: ingresos totales, cantidad vendida, número de transacciones
. Cálculo de precio promedio ponderado

**Tecnologías Utilizadas**
Backend Core
Java 17                    - Lenguaje de programación
Spring Boot 3.5.7          - Framework principal
Spring Data JPA            - Capa de persistencia
Hibernate                  - ORM (Object-Relational Mapping)
Maven                      - Gestión de dependencias y build

Base de Datos
PostgreSQL 13+             - Base de datos relacional (producción)
H2 Database                - Base de datos en memoria (testing)

Librerías y Herramientas
Lombok                     - Reducción de código boilerplate
Jackson                    - Serialización/deserialización JSON
Spring Boot DevTools       - Hot reload en desarrollo

Control de Versiones
Git                        - Sistema de control de versiones
GitHub                     - Repositorio remoto

**Arquitectura del Sistema**

El proyecto implementa una Arquitectura en Capas (Layered Architecture) que garantiza separación de responsabilidades, alta cohesión y bajo acoplamiento:
```
┌──────────────────────────────────────────────────────────────┐
│                   CLIENTE (Postman/Frontend)                │
│                                                              │
│  HTTP REST Requests (JSON)                                   │
└────────────────────────┬─────────────────────────────────────┘
                         │
                         ▼
┌──────────────────────────────────────────────────────────────┐
│               CAPA DE PRESENTACIÓN (Controllers)            │
│  ┌─────────────┐  ┌─────────────┐  ┌─────────────┐           │
│  │    Sale     │  │   Product   │  │   Branch    │           │
│  │ Controller  │  │ Controller  │  │ Controller  │           │
│  └─────────────┘  └─────────────┘  └─────────────┘           │
│                                                              │
│  Responsabilidades:                                          │
│  • Recibir peticiones HTTP                                   │
│  • Validar parámetros de entrada                             │
│  • Formatear respuestas (ResponseEntity)                     │
│  • Manejo de códigos de estado HTTP                          │
│  • Delegación a capa de servicio                             │
└────────────────────────┬─────────────────────────────────────┘
                         │ Llamadas a métodos
                         ▼
┌──────────────────────────────────────────────────────────────┐
│            CAPA DE LÓGICA DE NEGOCIO (Services)             │
│  ┌─────────────┐  ┌─────────────┐  ┌─────────────┐           │
│  │    Sale     │  │   Product   │  │   Branch    │           │
│  │   Service   │  │   Service   │  │   Service   │           │
│  └─────────────┘  └─────────────┘  └─────────────┘           │
│                                                              │
│  Responsabilidades:                                          │
│  • Lógica de negocio (descuentos, cálculos)                  │ 
│  • Validaciones de reglas de negocio                         │ 
│  • Coordinación entre repositorios                           │
│  • Transformación Entity ↔ DTO                               │
│  • Manejo de transacciones (@Transactional)                  │
└────────────────────────┬─────────────────────────────────────┘
                         │ Operaciones CRUD
                         ▼
┌──────────────────────────────────────────────────────────────┐
│             CAPA DE ACCESO A DATOS (Repositories)           │
│  ┌─────────────┐  ┌─────────────┐  ┌─────────────┐           │
│  │    ISale    │  │  IProduct   │  │   IBranch   │           │
│  │ Repository  │  │ Repository  │  │ Repository  │           │
│  └─────────────┘  └─────────────┘  └─────────────┘           │
│  ┌─────────────┐                                             │ 
│  │ISaleDetail  │                                             │
│  │ Repository  │                                             │
│  └─────────────┘                                             │
│                                                              │
│  Responsabilidades:                                          │
│  • Queries JPQL personalizadas                               │
│  • Métodos derivados de JPA                                  │
│  • Acceso directo a base de datos                            │
└────────────────────────┬─────────────────────────────────────┘
                         │ SQL/JPQL
                         ▼
┌──────────────────────────────────────────────────────────────┐
│                  BASE DE DATOS (PostgreSQL)                 │
│                                                              │
│  Tablas: sale, sale_detail, product, branch                  │
│  Relaciones: OneToMany, ManyToOne                            │
│  Constraints: FK, NOT NULL, borrado lógico                   │
└──────────────────────────────────────────────────────────────┘

┌──────────────────────────────────────────────────────────────┐
│                CAPA DE TRANSFERENCIA (DTOs)                │
│                                                              │
│  SaleDTO, ProductDTO, BranchDTO                              │
│  SaleDetailDTO, SaleDetailInputDTO                           │
│  TopSellingProductDTO                                        │
│                                                              │
│  Responsabilidades:                                          │
│  • Transferencia de datos entre capas                        │
│  • Desacoplamiento de entidades JPA                          │
│  • Formateo de respuestas JSON                               │
└──────────────────────────────────────────────────────────────┘

┌──────────────────────────────────────────────────────────────┐
│                  CAPA DE MAPEO (Mapper)                     │
│                                                              │
│  Mapper.java (métodos estáticos)                             │
│  • toDTO(Sale) → SaleDTO                                     │
│  • toDTO(Product) → ProductDTO                               │
│  • toDTO(Branch) → BranchDTO                                 │
│                                                              │
│  Responsabilidades:                                          │
│  • Transformación Entity → DTO                               │
│  • Centralización de lógica de conversión                    │
│  • Cálculo de campos derivados (subtotales)                  │
└──────────────────────────────────────────────────────────────┘
```
**Ventajas de la Arquitectura en Capas**

- **Separación de Responsabilidades**  
  Cada capa tiene un propósito único y bien definido  

- **Mantenibilidad**  
  Cambios en una capa no afectan a las demás  

- **Testabilidad**  
  Fácil crear tests unitarios por capa  

- **Escalabilidad**  
  Permite agregar funcionalidades sin refactorización masiva  

- **Reutilización**  
  Servicios pueden ser invocados desde múltiples controllers  

- **Seguridad**  
  Los DTOs evitan exponer la estructura interna de las entidades  

## Endpoints de la API

**Productos**

| Método  | Endpoint              | Descripción                  |
|---------|-----------------------|------------------------------|
| GET     | /api/products         | Obtener todos los productos |
| POST    | /api/products         | Crear nuevo producto         |
| PUT     | /api/products/{id}    | Actualizar producto          |
| DELETE  | /api/products/{id}    | Eliminar producto            |


  ## DEMOSTRACIÓN ABML PRODUCTOS CON JSON

### 🟢 Alta (Solicitud)

```json
{
  "productName": "SixPack Cerveza Poker",
  "expirationDate": "2026-04-23",
  "price": 18000.00,
  "stockQuantity": 500,
  "category": "Licores"
}


Respuesta:
{
    "productId": 102,
    "productName": "SixPack Cerveza Poker ",
    "expirationDate": "2026-04-23",
    "price": 18.000,
    "stockQuantity": 500,
    "category": "Licores"
} 
status code: 201 created

===========================================================

  Lectura
Respuesta:

[
    {
        "productId": 52,
        "productName": "Coca cola ",
        "expirationDate": "2026-04-23",
        "price": 7000.00,
        "stockQuantity": 270,
        "category": "Gaseosas"
    },
    {
        "productId": 1,
        "productName": "Leche Entera",
        "expirationDate": "2025-12-31",
        "price": 5000.00,
        "stockQuantity": 66,
        "category": "Lácteos"
    },
    {
        "productId": 102,
        "productName": "SixPack Cerveza Poker ",
        "expirationDate": "2026-04-23",
        "price": 18000.00,
        "stockQuantity": 500,
        "category": "Licores"
    }

   
]

 ============================================================
       
   Baja

    localhost:8080/api/products/102
    status code:  204  no content          
=============================================================

   Lectura de productos despues de Baja
[
    {
        "productId": 52,
        "productName": "Coca cola ",
        "expirationDate": "2026-04-23",
        "price": 7000.00,
        "stockQuantity": 270,
        "category": "Gaseosas"
    },
    {
        "productId": 1,
        "productName": "Leche Entera",
        "expirationDate": "2025-12-31",
        "price": 5000.00,
        "stockQuantity": 66,
        "category": "Lácteos"
    }
] 

==============================================================

  Modificacion

localhost:8080/api/products/1
modifico producto con id 1, de ser leche entera pasa a deslactosada y de valer 5000
vale ahora 5.500
{
    "productId": 1,
    "productName": "Leche deslactosada",
    "expirationDate": "2025-12-31",
    "price": 5500.00,
    "stockQuantity": 66,
    "category": "Lácteos"
}
```
==============================================================
   
 ## Endpoints de la API

**Ventas**

| Método  | Endpoint                                                                                                   | Descripción                             |
|---------|------------------------------------------------------------------------------------------------------------|-----------------------------------------|
| GET     | /api/sales                                                                                                 | Obtener todas las ventas activas        |
| POST    | /api/sales                                                                                                 | Crear nueva venta                       |
| PUT     | /api/sales/{id}                                                                                            | Actualizar venta                        |
| DELETE  | /api/sales/{id}?superUser=true                                                                             | Eliminar venta (requiere permisos)      |
| GET     | /api/sales/by-branch/{branchId}                                                                            | Ventas de una sucursal                  |
| GET     | /api/sales/by-branch/{branchId}/date-range?startDate=2025-12-05&endDate=2025-12-19                         | Ventas por sucursal y rango de fechas   |
| GET     | /api/sales/top-Selling/{branchId}?limit=1                                                                  | Productos más vendidos                  |


**DEMOSTRACION ALTA DE UNA VENTA CON:**
- Descuento ya incorporado del 15% x la compra de 5 productos o mas
- Calculo del subtotal x producto
- Internamente en la BD se descuenta el stock del producto despues de la venta

**Solicitud:**
```json
{ 
  "paymentMethod": "CREDIT CARD",
  "branchId": 103,
  "detailList": [
    {
      "productId": 52,
      "cantProd": 2
    },
    {
      "productId": 1, 
      "cantProd": 4
    }   
  ]
}

**Respuesta:**

{
    "saleId": 353,
    "date": "19/12/25 17:58:01",
    "paymentMethod": "CREDIT CARD",
    "discount": 5400.0000,
    "state": "SUCCESS",
    "branchId": 103,
    "detailList": null,
    "details": [
      {
            "saleDetailId": 304,
            "productId": 52,
            "prodName": "Coca cola ",
            "cantProd": 2,
            "price": 7000.00,
            "subTotal": 14000.00
        },
        {
            "saleDetailId": 305,
            "productId": 1,
            "prodName": "Leche deslactosada",
            "cantProd": 4,
            "price": 5500.00,
            "subTotal": 22000.00
        }
    ],
    "totalAmount": 30600.0000
}
```
**VENTAS POR SUCURSAL Y RANGO DE FECHAS**

localhost:8080/api/sales/by-branch/103/date-range?startDate=2025-12-05&endDate=2025-12-19
```json
[
    {
        "saleId": 302,
        "date": "05/12/25 16:41:45",
        "paymentMethod": "CREDIT CARD",
        "discount": 5100.00,
        "state": "SUCCESS",
        "branchId": 103,
        "detailList": null,
        "details": [
            {
                "saleDetailId": 252,
                "productId": 52,
                "prodName": "Coca cola ",
                "cantProd": 2,
                "price": 7000.00,
                "subTotal": 14000.00
            },
            {
                "saleDetailId": 253,
                "productId": 1,
                "prodName": "Leche deslactosada",
                "cantProd": 4,
                "price": 5000.00,
                "subTotal": 20000.00
            }
        ],
        "totalAmount": 28900.00
    },
    {
        "saleId": 352,
        "date": "19/12/25 17:53:25",
        "paymentMethod": "CREDIT CARD",
        "discount": 5400.00,
        "state": "SUCCESS",
        "branchId": 103,
        "detailList": null,
        "details": [
            {
                "saleDetailId": 302,
                "productId": 52,
                "prodName": "Coca cola ",
                "cantProd": 2,
                "price": 7000.00,
                "subTotal": 14000.00
            },
            {
                "saleDetailId": 303,
                "productId": 1,
                "prodName": "Leche deslactosada",
                "cantProd": 4,
                "price": 5500.00,
                "subTotal": 22000.00
            }
        ],
        "totalAmount": 30600.00
    }
]
```  

**TOP 1 PRODUCTOS MAS VENDIDOS POR SUCURSAL**
localhost:8080/api/sales/top-Selling/103?limit=1
```json
[
    {
        "productId": 1,
        "productName": "Leche deslactosada",
        "category": "Lácteos",
        "totalQuantitySold": 43,
        "totalRevenue": 221000.00,
        "numberOfSales": 15,
        "averageUnitPrice": 5139.53
    }
]

```



  **Sucursales**

| **Método** | **Endpoint**           | **Descripción**                  |
|------------|------------------------|----------------------------------|
| GET        | /api/branch            | Obtener todas las sucursales     |
| POST       | /api/branch            | Crear nueva sucursal             |
| PUT        | /api/branch/{id}       | Actualizar sucursal              |
| DELETE     | /api/branch/{id}       | Eliminar sucursal                |

**LISTA DE SUCURSALES**
```json
[
    {
        "branchId": 103,
        "name": "Alkosto Avenida 68",
        "location": "Cra 68B #72-43, Bogotá, Cundinamarca, Colombia",
        "manager": "Maria Rodriguez",
        "phoneNumber": "+57 1 800 654321",
        "openingHours": "Lunes a Domingo 08:00 - 21:00"
    }
]
```
## Mejoras a realizar

- Este sistema puede crecer creando clases como **Empleados**, **Clientes**, **Gerentes**, **Proveedores**,  
  donde pueden heredar de una clase `"persona"` implementando el concepto de **herencia**.

- Implementar **Spring Security** para controlar que los empleados solo puedan ver datos de su sucursal  
  o aplicar **encriptación de datos sensibles** como salarios, información personal, métodos de pago.

- Este sistema a futuro puede necesitar de **microservicios** cuando el número de clientes crezca.

- Se debe **testear el sistema** al finalizar antes de lanzarlo a producción (**Deploy**)  
  con herramientas como **JUnit**, **Mockito**, **SonarQube**, **MockMVC**, entre otros.
