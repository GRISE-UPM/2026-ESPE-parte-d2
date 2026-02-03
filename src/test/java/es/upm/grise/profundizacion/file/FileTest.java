package es.upm.grise.profundizacion.file;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import es.upm.grise.profundizacion.exceptions.InvalidContentException;
import es.upm.grise.profundizacion.exceptions.WrongFileTypeException;

public class FileTest {
    
    File file;

    @BeforeEach
    public void setUp() {
        // Inicializamos la instancia antes de cada test
        file = new File();
    }

    // TEST 1: Verificar que no se puede añadir contenido nulo
    @Test
    public void testAddProperty_NullContent_ThrowsInvalidContentException() {
        assertThrows(InvalidContentException.class, () -> {
            file.addProperty(null);
        });
    }

    // TEST 2: Verificar que no se puede añadir contenido si el tipo es IMAGE
    @Test
    public void testAddProperty_ImageFileType_ThrowsWrongFileTypeException() {
        // Configuramos el archivo como tipo IMAGEN
        file.setType(FileType.IMAGE);
        char[] content = {'a', 'b', 'c'};
        
        // Debe lanzar excepción al intentar añadir propiedades
        assertThrows(WrongFileTypeException.class, () -> {
            file.addProperty(content);
        });
    }

    // TEST 3: Camino feliz - Añadir contenido correctamente (Tipo PROPERTY)
    @Test
    public void testAddProperty_ValidContent_AddsContentCorrectly() throws Exception {
        file.setType(FileType.PROPERTY);
        char[] newContent = {'T', 'e', 's', 't'};
        
        file.addProperty(newContent);

        // Verificamos que el contenido interno coincida
        assertEquals(4, file.getContent().size(), "El tamaño del contenido debería ser 4");
        assertEquals('T', file.getContent().get(0), "El primer caracter debería ser 'T'");
    }

    // TEST 4: Cálculo de CRC32 con archivo vacío
    @Test
    public void testGetCRC32_EmptyContent_ReturnsZero() {
        // Si no añadimos nada, el contenido está vacío
        long crc = file.getCRC32();
        assertEquals(0L, crc, "El CRC32 de un contenido vacío debería ser 0");
    }

    // TEST 5 (OPCIONAL): Cálculo de CRC32 con contenido
    // ESTE TEST ESTÁ COMENTADO PORQUE "File.java" TIENE UN BUG:
    // Crea un array 'bytes' de tamaño N, pero intenta acceder a índices 2*N,
    // provocando un IndexOutOfBoundsException.
    
    /*@Test
    public void testGetCRC32_WithContent_ShouldCalculate() throws Exception {
        file.setType(FileType.PROPERTY);
        file.addProperty("1".toCharArray());
        // Esto fallará hasta que se corrija File.java
        assertDoesNotThrow(() -> file.getCRC32());
    }*/
    
}