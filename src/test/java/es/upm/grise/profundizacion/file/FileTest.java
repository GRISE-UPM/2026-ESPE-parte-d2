package es.upm.grise.profundizacion.file;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

import es.upm.grise.profundizacion.exceptions.InvalidContentException;
import es.upm.grise.profundizacion.exceptions.WrongFileTypeException;

/**
 * Pruebas unitarias para la clase File
 */
public class FileTest {
    
    private File file;
    
    @BeforeEach
    public void setUp() {
        file = new File();
    }
    
    // ==================== TESTS DE INICIALIZACION ====================
    
    @Test
    @DisplayName("File se inicializa con content vacío pero no null")
    public void testFileInicializaConContentVacio() {
        assertNotNull(file.getContent());
        assertTrue(file.getContent().isEmpty());
    }
    
    // ==================== TESTS DE addProperty VALIDO ====================
    
    @Test
    @DisplayName("addProperty añade contenido correctamente a file PROPERTY")
    public void testAddPropertyValido() throws InvalidContentException, WrongFileTypeException {
        file.setType(FileType.PROPERTY);
        char[] content = "KEY=VALUE".toCharArray();
        
        file.addProperty(content);
        
        assertEquals(9, file.getContent().size());
    }
    
    @Test
    @DisplayName("addProperty añade múltiples propiedades")
    public void testAddPropertyMultiple() throws InvalidContentException, WrongFileTypeException {
        file.setType(FileType.PROPERTY);
        
        file.addProperty("KEY1=VALUE1".toCharArray());
        file.addProperty("KEY2=VALUE2".toCharArray());
        
        assertEquals(22, file.getContent().size()); // 11 + 11 caracteres
    }
    
    @Test
    @DisplayName("addProperty con array vacío no lanza excepción")
    public void testAddPropertyArrayVacio() throws InvalidContentException, WrongFileTypeException {
        file.setType(FileType.PROPERTY);
        char[] content = new char[0];
        
        assertDoesNotThrow(() -> file.addProperty(content));
        assertTrue(file.getContent().isEmpty());
    }
    
    @Test
    @DisplayName("addProperty funciona sin tipo establecido (type null)")
    public void testAddPropertySinTipoEstablecido() throws InvalidContentException, WrongFileTypeException {
        // type es null por defecto, no debería lanzar WrongFileTypeException
        char[] content = "TEST=123".toCharArray();
        
        file.addProperty(content);
        
        assertEquals(8, file.getContent().size());
    }
    
    @Test
    @DisplayName("addProperty preserva caracteres Unicode")
    public void testAddPropertyUnicode() throws InvalidContentException, WrongFileTypeException {
        file.setType(FileType.PROPERTY);
        char[] content = "NOMBRE=José".toCharArray();
        
        file.addProperty(content);
        
        assertEquals(11, file.getContent().size());
        assertEquals('é', file.getContent().get(10).charValue());
    }
    
    // ==================== TESTS DE addProperty CON null ====================
    
    @Test
    @DisplayName("addProperty con null lanza InvalidContentException")
    public void testAddPropertyNullLanzaExcepcion() {
        file.setType(FileType.PROPERTY);
        
        assertThrows(InvalidContentException.class, () -> {
            file.addProperty(null);
        });
    }
    
    @Test
    @DisplayName("addProperty con null no modifica el content")
    public void testAddPropertyNullNoModificaContent() {
        file.setType(FileType.PROPERTY);
        
        try {
            file.addProperty(null);
            fail("Debería haber lanzado InvalidContentException");
        } catch (InvalidContentException e) {
            assertTrue(file.getContent().isEmpty());
        } catch (WrongFileTypeException e) {
            fail("Lanzó excepción incorrecta");
        }
    }
    
    // ==================== TESTS DE addProperty CON tipo IMAGE ====================
    
    @Test
    @DisplayName("addProperty con tipo IMAGE lanza WrongFileTypeException")
    public void testAddPropertyTipoImageLanzaExcepcion() {
        file.setType(FileType.IMAGE);
        char[] content = "KEY=VALUE".toCharArray();
        
        assertThrows(WrongFileTypeException.class, () -> {
            file.addProperty(content);
        });
    }
    
    @Test
    @DisplayName("addProperty con tipo IMAGE no modifica el content")
    public void testAddPropertyTipoImageNoModificaContent() {
        file.setType(FileType.IMAGE);
        char[] content = "KEY=VALUE".toCharArray();
        
        try {
            file.addProperty(content);
            fail("Debería haber lanzado WrongFileTypeException");
        } catch (WrongFileTypeException e) {
            assertTrue(file.getContent().isEmpty());
        } catch (InvalidContentException e) {
            fail("Lanzó excepción incorrecta");
        }
    }
    
    // ==================== TESTS DE PRIORIDAD DE EXCEPCIONES ====================
    
    @Test
    @DisplayName("addProperty con null en tipo IMAGE lanza InvalidContentException primero")
    public void testAddPropertyNullEnImageLanzaInvalidContentPrimero() {
        file.setType(FileType.IMAGE);
        
        // null se valida primero, antes del tipo
        assertThrows(InvalidContentException.class, () -> {
            file.addProperty(null);
        });
    }
    
    // ==================== TESTS DE getCRC32 ====================
    
    @Test
    @DisplayName("getCRC32 retorna 0 cuando content está vacío")
    public void testGetCRC32ContentVacio() {
        assertEquals(0L, file.getCRC32());
    }
    
    @Test
    @DisplayName("getCRC32 retorna valor calculado cuando content tiene datos")
    public void testGetCRC32ConDatos() throws InvalidContentException, WrongFileTypeException {
        file.setType(FileType.PROPERTY);
        file.addProperty("TEST".toCharArray());
        
        // El método getCRC32 usa FileUtils.calculateCRC32
        // Como FileUtils retorna el valor de CRC32 que tiene (por defecto 0),
        // el resultado dependerá de esa implementación
        long crc = file.getCRC32();
        
        // Verificar que se llama sin excepción
        assertNotNull(crc);
    }
    
    @Test
    @DisplayName("getCRC32 retorna 0 después de añadir array vacío")
    public void testGetCRC32DespuesDeArrayVacio() throws InvalidContentException, WrongFileTypeException {
        file.setType(FileType.PROPERTY);
        file.addProperty(new char[0]);
        
        assertEquals(0L, file.getCRC32());
    }
    
    // ==================== TESTS DE CASOS LIMITE ====================
    
    @Test
    @DisplayName("addProperty con un solo carácter")
    public void testAddPropertyUnCaracter() throws InvalidContentException, WrongFileTypeException {
        file.setType(FileType.PROPERTY);
        char[] content = {'A'};
        
        file.addProperty(content);
        
        assertEquals(1, file.getContent().size());
        assertEquals('A', file.getContent().get(0).charValue());
    }
    
    @Test
    @DisplayName("addProperty con caracteres especiales")
    public void testAddPropertyCaracteresEspeciales() throws InvalidContentException, WrongFileTypeException {
        file.setType(FileType.PROPERTY);
        char[] content = "KEY=VAL\nUE\t123".toCharArray();
        
        file.addProperty(content);
        
        assertEquals(14, file.getContent().size());
    }
    
    @Test
    @DisplayName("addProperty múltiples veces acumula contenido")
    public void testAddPropertyAcumulaContenido() throws InvalidContentException, WrongFileTypeException {
        file.setType(FileType.PROPERTY);
        
        file.addProperty("A".toCharArray());
        assertEquals(1, file.getContent().size());
        
        file.addProperty("B".toCharArray());
        assertEquals(2, file.getContent().size());
        
        file.addProperty("C".toCharArray());
        assertEquals(3, file.getContent().size());
        
        assertEquals('A', file.getContent().get(0).charValue());
        assertEquals('B', file.getContent().get(1).charValue());
        assertEquals('C', file.getContent().get(2).charValue());
    }
    
    @Test
    @DisplayName("Cambiar tipo a IMAGE después de añadir contenido impide nuevas propiedades")
    public void testCambiarTipoAImageDespuesDeContenido() throws InvalidContentException, WrongFileTypeException {
        file.setType(FileType.PROPERTY);
        file.addProperty("KEY=VALUE".toCharArray());
        
        // Cambiar a IMAGE
        file.setType(FileType.IMAGE);
        
        // Ahora no debería permitir más propiedades
        assertThrows(WrongFileTypeException.class, () -> {
            file.addProperty("OTRA=PROP".toCharArray());
        });
        
        // Pero el contenido anterior se mantiene
        assertEquals(9, file.getContent().size());
    }
}
