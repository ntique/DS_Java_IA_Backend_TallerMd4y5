# Bitácora IA

| # | Fase | Herramienta y modo | Para qué | Qué revisé | Qué rechacé o corregí |
|---|---|---|---|---|---|
| 1 | Fase 0 | Asistente en chat | Preparar configuración base, `secrets.properties` con MySQL (`root` / `admin`) y reglas del proyecto | Ubicación de `secrets.properties` en la raíz, propiedades de Spring Boot y ausencia de Lombok | Corregí líneas pegadas en `application.properties` y saqué `secrets.properties` de subcarpetas (`target`, `.github`, `templates`) hacia la raíz |
| 2 | Fase 1 | Asistente en chat | Crear clases base de `compartido`, `salon` y `usuario` con getters y setters explícitos | Nombres de paquetes (`com.devsenior.sillon`), enums (`Plan`, `Rol`) y conexión a MySQL con `root` / `admin` | Verifiqué que no se usara Lombok y que cada campo tuviera sus getters y setters explícitos |