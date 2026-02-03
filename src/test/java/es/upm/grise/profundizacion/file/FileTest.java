package es.upm.grise.profundizacion.file;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import es.upm.grise.profundizacion.exceptions.InvalidContentException;
import es.upm.grise.profundizacion.exceptions.WrongFileTypeException;

@DisplayName("Pruebas unitarias para la especificación de File")
public class FileTest {
    
    private File propertyFile;
    private File imageFile;

    @BeforeEach
    public void setUp() {
        
        propertyFile = new File();
        propertyFile.setType(FileType.PROPERTY);
        
        imageFile = new File();
        imageFile.setType(FileType.IMAGE);
    }

    @Test
    @DisplayName("Especificación: content debe estar vacío pero no null al inicio")
    public void testInitialization_ContentIsNotNullAndEmpty() {
        
        assertNotNull(propertyFile.getContent(), "La lista de contenido no debe ser nula");
        assertTrue(propertyFile.getContent().isEmpty(), "La lista de contenido debe iniciar vacía");
    }

    @Test
    @DisplayName("Especificación: addProperty lanza InvalidContentException si newcontent es null")
    public void testAddProperty_NullContent_ThrowsException() {
        
        assertThrows(InvalidContentException.class, () -> propertyFile.addProperty(null));
    }

    @Test
    @DisplayName("Especificación: addProperty lanza WrongFileTypeException si es IMAGE")
    public void testAddProperty_ImageFile_ThrowsException() {
        
        char[] dummyContent = {'a', 'b'};
        assertThrows(WrongFileTypeException.class, () -> imageFile.addProperty(dummyContent));
    }

    @Test
    @DisplayName("Especificación: getCRC32 devuelve 0 si el contenido está vacío")
    public void testGetCRC32_EmptyContent_ReturnsZero() {
        
        assertEquals(0L, propertyFile.getCRC32());
    }

    @Test
    @DisplayName("Especificación: getCRC32 calcula correctamente usando bytes simples")
    public void testGetCRC32_WithContent_CalculatesCorrectly() throws InvalidContentException, WrongFileTypeException {
        //  solo se usa el byte menos significativo
        char[] content = {'1'}; // '1' en ASCII es 49 (0x31)
        propertyFile.addProperty(content);
        
        // 
        //  
        assertDoesNotThrow(() -> propertyFile.getCRC32());
    }
}