package es.upm.grise.profundizacion.file;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import es.upm.grise.profundizacion.exceptions.InvalidContentException;
import es.upm.grise.profundizacion.exceptions.WrongFileTypeException;

public class FileTest {

    private File file;

    @BeforeEach
    public void setUp() {
        file = new File();
    }

    // ==================== Tests para addProperty ====================

    @Test
    public void testAddPropertyWithValidContent() throws InvalidContentException, WrongFileTypeException {
        // Given
        file.setType(FileType.PROPERTY);
        char[] content = {'H', 'o', 'l', 'a'};

        // When
        file.addProperty(content);

        // Then
        assertEquals(4, file.getContent().size());
        assertEquals('H', file.getContent().get(0));
        assertEquals('o', file.getContent().get(1));
        assertEquals('l', file.getContent().get(2));
        assertEquals('a', file.getContent().get(3));
    }

    @Test
    public void testAddPropertyWithNullContentThrowsInvalidContentException() {
        // Given
        file.setType(FileType.PROPERTY);

        // When & Then
        assertThrows(InvalidContentException.class, () -> {
            file.addProperty(null);
        });
    }

    @Test
    public void testAddPropertyWithImageTypeThrowsWrongFileTypeException() {
        // Given
        file.setType(FileType.IMAGE);
        char[] content = {'t', 'e', 's', 't'};

        // When & Then
        assertThrows(WrongFileTypeException.class, () -> {
            file.addProperty(content);
        });
    }

    @Test
    public void testAddPropertyWithEmptyArrayDoesNotAddContent() throws InvalidContentException, WrongFileTypeException {
        // Given
        file.setType(FileType.PROPERTY);
        char[] content = {};

        // When
        file.addProperty(content);

        // Then
        assertTrue(file.getContent().isEmpty());
    }

    @Test
    public void testAddPropertyMultipleTimes() throws InvalidContentException, WrongFileTypeException {
        // Given
        file.setType(FileType.PROPERTY);
        char[] content1 = {'A', 'B'};
        char[] content2 = {'C', 'D'};

        // When
        file.addProperty(content1);
        file.addProperty(content2);

        // Then
        assertEquals(4, file.getContent().size());
        assertEquals('A', file.getContent().get(0));
        assertEquals('B', file.getContent().get(1));
        assertEquals('C', file.getContent().get(2));
        assertEquals('D', file.getContent().get(3));
    }

    @Test
    public void testAddPropertyWithNullTypeDoesNotThrowException() throws InvalidContentException, WrongFileTypeException {
        // Given - type is null by default
        char[] content = {'X', 'Y'};

        // When
        file.addProperty(content);

        // Then
        assertEquals(2, file.getContent().size());
    }

    // ==================== Tests para getCRC32 ====================

    @Test
    public void testGetCRC32WithEmptyContentReturnsZero() {
        // Given - content is empty by default

        // When
        long result = file.getCRC32();

        // Then
        assertEquals(0L, result);
    }

    @Test
    public void testGetCRC32WithContentThrowsArrayIndexOutOfBounds() throws InvalidContentException, WrongFileTypeException {
        // Given
        file.setType(FileType.PROPERTY);
        char[] content = {'A'};
        file.addProperty(content);

        // When & Then
        // Nota: El código original tiene un bug en getCRC32() que causa ArrayIndexOutOfBoundsException
        // porque el array de bytes se crea con content.size() pero se accede a posiciones i*2 e i*2+1
        assertThrows(ArrayIndexOutOfBoundsException.class, () -> {
            file.getCRC32();
        });
    }

    // ==================== Tests para setters/getters ====================

    @Test
    public void testGetContentReturnsEmptyListByDefault() {
        // When
        var content = file.getContent();

        // Then
        assertNotNull(content);
        assertTrue(content.isEmpty());
    }

    @Test
    public void testSetTypeToProperty() throws InvalidContentException, WrongFileTypeException {
        // Given
        file.setType(FileType.PROPERTY);
        char[] content = {'T'};

        // When & Then - no exception should be thrown
        assertDoesNotThrow(() -> file.addProperty(content));
    }

    @Test
    public void testSetTypeToImage() {
        // Given
        file.setType(FileType.IMAGE);
        char[] content = {'T'};

        // When & Then
        assertThrows(WrongFileTypeException.class, () -> {
            file.addProperty(content);
        });
    }

}
