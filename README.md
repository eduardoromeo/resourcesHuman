# OrangeHRM - Employee Registration (TDD example)

Proyecto de ejemplo que implementa la lógica de validación para el registro de empleados y creación de usuarios siguiendo la metodología TDD.

Estructura:

- `src/main/java` - clases `Empleado`, `Usuario` y repositorio en memoria
- `src/test/java` - pruebas unitarias con JUnit 5

Cómo ejecutar las pruebas:

```bash
cd orangehrm-employee-registration
mvn test
```

Notas:
- El repositorio en memoria está inicializado con el usuario `admin` para probar duplicados.
