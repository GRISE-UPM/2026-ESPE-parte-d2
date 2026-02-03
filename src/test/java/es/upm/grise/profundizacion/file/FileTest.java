package es.upm.grise.profundizacion.file;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import es.upm.grise.profundizacion.exceptions.InvalidContentException;
import es.upm.grise.profundizacion.exceptions.WrongFileTypeException;

public class FileTest {

private File file;

@BeforeEach
void setUp() {
    file = new File();
    file.setType(FileType.PROPERTY);
}

// --------------------------------------------------
// addProperty Tests
// --------------------------------------------------

@Test
void addProperty_shouldAddContentCorrectly() throws Exception {

    char[] data = {'A','B','C'};

    file.addProperty(data);

    assertEquals(3, file.getContent().size());
    assertEquals('A', file.getContent().get(0));
    assertEquals('B', file.getContent().get(1));
    assertEquals('C', file.getContent().get(2));
}

@Test
void addProperty_shouldAppendContent() throws Exception {

    file.addProperty(new char[]{'A'});
    file.addProperty(new char[]{'B'});

    assertEquals(2, file.getContent().size());
    assertEquals('A', file.getContent().get(0));
    assertEquals('B', file.getContent().get(1));
}

@Test
void addProperty_shouldThrowInvalidContentException_whenNull() {

    assertThrows(InvalidContentException.class, () -> {
        file.addProperty(null);
    });
}

@Test
void addProperty_shouldThrowWrongFileTypeException_whenImageType() {

    file.setType(FileType.IMAGE);

    assertThrows(WrongFileTypeException.class, () -> {
        file.addProperty(new char[]{'A'});
    });
}

// --------------------------------------------------
// getCRC32 Tests
// --------------------------------------------------

@Test
void getCRC32_shouldReturnZero_whenContentEmpty() {

    long crc = file.getCRC32();

    assertEquals(0L, crc);
}

@Test
void getCRC32_shouldReturnZero_whenFileUtilsReturnsZero() throws Exception {

    file.addProperty(new char[]{'A'});

    long crc = file.getCRC32();

    assertEquals(0L, crc);
}


}
