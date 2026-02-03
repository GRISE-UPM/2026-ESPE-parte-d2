package es.upm.grise.profundizacion.file;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import es.upm.grise.profundizacion.exceptions.InvalidContentException;
import es.upm.grise.profundizacion.exceptions.WrongFileTypeException;

class FileTest {

    private File file;

    @BeforeEach
    void setUp() {
        file = new File();
    }

    /* =========================
     * Constructor
     * ========================= */

    @Test
    void constructorShouldInitializeEmptyContent() {
        assertNotNull(file.getContent(), "El contenido no debe ser null");
        assertTrue(file.getContent().isEmpty(), "El contenido debe inicializarse vacío");
    }

    /* =========================
     * addProperty()
     * ========================= */

    @Test
    void addPropertyShouldThrowExceptionWhenContentIsNull() {
        file.setType(FileType.PROPERTY);

        assertThrows(
            InvalidContentException.class,
            () -> file.addProperty(null)
        );
    }

    @Test
    void addPropertyShouldThrowExceptionWhenFileTypeIsImage() {
        file.setType(FileType.IMAGE);
        char[] content = {'A', '=', '1'};

        assertThrows(
            WrongFileTypeException.class,
            () -> file.addProperty(content)
        );
    }

    @Test
    void addPropertyShouldAddCharactersToContent() throws Exception {
        file.setType(FileType.PROPERTY);
        char[] content = {'A', '=', '1'};

        file.addProperty(content);

        assertEquals(3, file.getContent().size());
        assertEquals('A', file.getContent().get(0));
        assertEquals('=', file.getContent().get(1));
        assertEquals('1', file.getContent().get(2));
    }

    @Test
    void addPropertyShouldAppendContentToExistingContent() throws Exception {
        file.setType(FileType.PROPERTY);

        file.addProperty(new char[] {'A', '=', '1'});
        file.addProperty(new char[] {';', 'B', '=', '2'});

        assertEquals(7, file.getContent().size());
        assertEquals('B', file.getContent().get(4));
    }

    /* =========================
     * getCRC32()
     * ========================= */

    @Test
    void getCRC32ShouldReturnZeroWhenContentIsEmpty() {
        long crc = file.getCRC32();
        assertEquals(0L, crc);
    }

    @Test
    void getCRC32ShouldExecuteWhenContentIsNotEmpty() throws Exception {
        File file = new File();
        file.setType(FileType.PROPERTY);
        file.addProperty(new char[] {'A', '=', '1'});

        long crc = file.getCRC32();

        assertNotNull(crc);
    }
}
