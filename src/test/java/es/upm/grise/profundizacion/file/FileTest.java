package es.upm.grise.profundizacion.file;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import es.upm.grise.profundizacion.exceptions.InvalidContentException;
import es.upm.grise.profundizacion.exceptions.WrongFileTypeException;

public class FileTest {

    @Test
    public void smokeTest() {
        System.out.println("--------------------------------------------------");
        System.out.println("PRUEBA: smokeTest");
        System.out.println("Datos de entrada: instancia vacía de File");
        
        File file = new File();

        System.out.println("Salida esperada: objeto File no nulo y contenido vacío");
        System.out.println("Salida obtenida: file != null = " + (file != null)
                + ", content vacío = " + file.getContent().isEmpty());

        assertNotNull(file);
        assertNotNull(file.getContent());
        assertTrue(file.getContent().isEmpty());

        System.out.println("Estado de la prueba: CORRECTA ✅");
        System.out.println("--------------------------------------------------");
    }

    @Test
    public void addPropertyAddsContentCorrectly() throws Exception {
        System.out.println("--------------------------------------------------");
        System.out.println("PRUEBA: addPropertyAddsContentCorrectly");

        File file = new File();
        file.setType(FileType.PROPERTY);
        char[] input = { 'A', '=', '1' };

        System.out.println("Datos de entrada: tipo PROPERTY, contenido = A=1");

        file.addProperty(input);

        System.out.println("Salida esperada: tamaño del contenido = 3");
        System.out.println("Salida obtenida: tamaño = " + file.getContent().size());

        assertEquals(3, file.getContent().size());

        System.out.println("Estado de la prueba: CORRECTA ✅");
        System.out.println("--------------------------------------------------");
    }

    @Test
    public void addPropertyWithNullThrowsInvalidContentException() {
        System.out.println("--------------------------------------------------");
        System.out.println("PRUEBA: addPropertyWithNullThrowsInvalidContentException");

        File file = new File();
        file.setType(FileType.PROPERTY);

        System.out.println("Datos de entrada: contenido = null");
        System.out.println("Salida esperada: InvalidContentException");

        try {
            file.addProperty(null);
            System.out.println("Salida obtenida: NO se lanzó excepción ❌");
            fail();
        } catch (InvalidContentException e) {
            System.out.println("Salida obtenida: InvalidContentException lanzada");
            System.out.println("Estado de la prueba: CORRECTA ✅");
        } catch (Exception e) {
            System.out.println("Salida obtenida: Excepción incorrecta ❌");
            fail();
        }

        System.out.println("--------------------------------------------------");
    }

    @Test
    public void addPropertyOnImageFileThrowsWrongFileTypeException() {
        System.out.println("--------------------------------------------------");
        System.out.println("PRUEBA: addPropertyOnImageFileThrowsWrongFileTypeException");

        File file = new File();
        file.setType(FileType.IMAGE);
        char[] input = { 'A', '=', '1' };

        System.out.println("Datos de entrada: tipo IMAGE, contenido = A=1");
        System.out.println("Salida esperada: WrongFileTypeException");

        try {
            file.addProperty(input);
            System.out.println("Salida obtenida: NO se lanzó excepción ❌");
            fail();
        } catch (WrongFileTypeException e) {
            System.out.println("Salida obtenida: WrongFileTypeException lanzada");
            System.out.println("Estado de la prueba: CORRECTA ✅");
        } catch (Exception e) {
            System.out.println("Salida obtenida: Excepción incorrecta ❌");
            fail();
        }

        System.out.println("--------------------------------------------------");
    }

    @Test
    public void getCRC32ReturnsZeroWhenContentIsEmpty() {
        System.out.println("--------------------------------------------------");
        System.out.println("PRUEBA: getCRC32ReturnsZeroWhenContentIsEmpty");

        File file = new File();
        file.setType(FileType.PROPERTY);

        System.out.println("Datos de entrada: contenido vacío");
        System.out.println("Salida esperada: CRC32 = 0");

        long crc = file.getCRC32();
        System.out.println("Salida obtenida: CRC32 = " + crc);

        assertEquals(0L, crc);

        System.out.println("Estado de la prueba: CORRECTA ✅");
        System.out.println("--------------------------------------------------");
    }

    @Test
    public void getCRC32WithContentReturnsZeroBecauseFileUtilsIsNotConfigurable() throws Exception {
        System.out.println("--------------------------------------------------");
        System.out.println("PRUEBA: getCRC32WithContentReturnsZeroBecauseFileUtilsIsNotConfigurable");

        File file = new File();
        file.setType(FileType.PROPERTY);
        char[] input = { 'A', 'B' };

        System.out.println("Datos de entrada: contenido = AB");

        file.addProperty(input);

        System.out.println("Salida esperada: CRC32 = 0 (por diseño de FileUtils)");

        long crc = file.getCRC32();
        System.out.println("Salida obtenida: CRC32 = " + crc);

        assertEquals(0L, crc);

        System.out.println("Estado de la prueba: CORRECTA ✅");
        System.out.println("--------------------------------------------------");
    }
}
