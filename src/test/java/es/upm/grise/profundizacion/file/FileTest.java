package es.upm.grise.profundizacion.file;

import static org.junit.jupiter.api.Assertions.*;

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
       Constructor
       ========================= */

    @Test
    void constructor_shouldInitializeContentNotNullAndEmpty() {
        assertNotNull(file.getContent(), "El contenido no debe ser null");
        assertTrue(file.getContent().isEmpty(), "El contenido debe iniciar vacío");
    }

    /* =========================
       addProperty()
       ========================= */

    @Test
    void addProperty_validContent_shouldAddCharacters()
            throws InvalidContentException, WrongFileTypeException {

        file.setType(FileType.PROPERTY);
        char[] data = "KEY=VALUE".toCharArray();

        file.addProperty(data);

        assertEquals(data.length, file.getContent().size(),
                "El contenido debe tener el número correcto de caracteres");
    }

    @Test
    void addProperty_nullContent_shouldThrowInvalidContentException() {
        file.setType(FileType.PROPERTY);

        assertThrows(InvalidContentException.class,
                () -> file.addProperty(null));
    }

    @Test
    void addProperty_imageFile_shouldThrowWrongFileTypeException() {
        file.setType(FileType.IMAGE);
        char[] data = "KEY=VALUE".toCharArray();

        assertThrows(WrongFileTypeException.class,
                () -> file.addProperty(data));
    }

    /* =========================
       getCRC32()
       ========================= */

    @Test
    void getCRC32_emptyContent_shouldReturnZero() {
        long crc = file.getCRC32();

        assertEquals(0L, crc, "Si el contenido está vacío, CRC32 debe ser 0");
    }

    @Test
    void getCRC32_nonEmptyContent_shouldReturnCRCFromFileUtils()
            throws InvalidContentException, WrongFileTypeException {

        file.setType(FileType.PROPERTY);
        file.addProperty("ABC".toCharArray());

        // Simulamos el CRC esperado según FileUtils
        FileUtils utils = new FileUtils();
        utils.setCRC(12345L);

        long crc = file.getCRC32();

        assertEquals(12345L, crc,
                "El CRC32 debe ser el valor devuelto por FileUtils");
    }
}
