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

	@Test
	public void testAddProperty_NullContent_ThrowsInvalidContentException() {
		assertThrows(InvalidContentException.class, () -> {
			file.addProperty(null);
		});
	}

	@Test
	public void testAddProperty_ImageType_ThrowsWrongFileTypeException() {
		file.setType(FileType.IMAGE);
		char[] content = {'a', 'b', 'c'};
		
		assertThrows(WrongFileTypeException.class, () -> {
			file.addProperty(content);
		});
	}

	@Test
	public void testAddProperty_Success() throws InvalidContentException, WrongFileTypeException {
		file.setType(FileType.PROPERTY);
		char[] content = {'T', 'e', 's', 't'};
		
		file.addProperty(content);
		
		assertEquals(4, file.getContent().size());
		assertEquals('T', file.getContent().get(0));
	}

	@Test
	public void testGetCRC32_EmptyContent_ReturnsZero() {
		assertEquals(0L, file.getCRC32());
	}

	/**
	 * Nota: El código actual de File.java tiene un error de diseño en getCRC32() 
	 * donde el array 'bytes' es demasiado pequeño (size vs size*2). 
	 * Este test fallará con ArrayIndexOutOfBoundsException hasta que se corrija el código fuente.
	 */
	@Test
	public void testGetCRC32_WithContent_ReturnsValue() throws InvalidContentException, WrongFileTypeException {
		file.setType(FileType.PROPERTY);
		file.addProperty(new char[]{'a'});
		
		// En una situación real, aquí usaríamos un Mock para FileUtils ya que 
		// File.java hace un 'new FileUtils()' interno.
		assertDoesNotThrow(() -> file.getCRC32());
	}
}