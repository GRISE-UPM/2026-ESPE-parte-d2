# Conversación con GitHub Copilot - Pruebas Unitarias

## Parte D - Julio Blacio Machuca

---

## Contexto

Se solicitó crear pruebas unitarias para la clase `File.java` usando JUnit 5.

## Análisis del Código

### Clase `File`
- **`addProperty(char[] newcontent)`**: Añade caracteres al contenido del archivo
  - Lanza `InvalidContentException` si el contenido es `null`
  - Lanza `WrongFileTypeException` si el tipo de archivo es `IMAGE`
  
- **`getCRC32()`**: Calcula el CRC32 del contenido
  - Devuelve `0L` si el contenido está vacío
  - Nota: Tiene un bug que causa `ArrayIndexOutOfBoundsException`

### Tipos de Archivo (`FileType`)
- `PROPERTY`: Permite añadir propiedades
- `IMAGE`: No permite añadir propiedades

## Pruebas Creadas

Se crearon **11 pruebas unitarias** en `FileTest.java`:

### Tests para `addProperty`:
1. `testAddPropertyWithValidContent` - Contenido válido se añade correctamente
2. `testAddPropertyWithNullContentThrowsInvalidContentException` - Contenido null lanza excepción
3. `testAddPropertyWithImageTypeThrowsWrongFileTypeException` - Tipo IMAGE lanza excepción
4. `testAddPropertyWithEmptyArrayDoesNotAddContent` - Array vacío no añade contenido
5. `testAddPropertyMultipleTimes` - Múltiples llamadas acumulan contenido
6. `testAddPropertyWithNullTypeDoesNotThrowException` - Tipo null no lanza excepción

### Tests para `getCRC32`:
7. `testGetCRC32WithEmptyContentReturnsZero` - Contenido vacío devuelve 0
8. `testGetCRC32WithContentThrowsArrayIndexOutOfBounds` - Documenta el bug existente

### Tests para setters/getters:
9. `testGetContentReturnsEmptyListByDefault` - Lista vacía por defecto
10. `testSetTypeToProperty` - Configurar tipo PROPERTY funciona
11. `testSetTypeToImage` - Configurar tipo IMAGE bloquea addProperty

## Resultado de las Pruebas

```
[INFO] Tests run: 11, Failures: 0, Errors: 0, Skipped: 0
[INFO] BUILD SUCCESS
```

## Observaciones

Se detectó un **bug en el método `getCRC32()`**: El array de bytes se crea con tamaño `content.size()`, pero se accede a posiciones `i * 2` e `i * 2 + 1`, causando `ArrayIndexOutOfBoundsException` cuando hay contenido. La prueba documenta este comportamiento.

---

*Conversación generada el 3 de febrero de 2026 usando GitHub Copilot (Claude Opus 4.5)*
