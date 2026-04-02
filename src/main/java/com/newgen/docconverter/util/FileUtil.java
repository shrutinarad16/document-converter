package com.newgen.docconverter.util;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOError;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileUtil {
	
	public static void saveFile(InputStream inputStream, String filePath) throws IOException {

        Path path = Path.of(filePath);

        // Ensure directory exists
        Files.createDirectories(path.getParent());

        try (OutputStream outputStream = Files.newOutputStream(path)) {

            byte[] buffer = new byte[8192];
            int bytesRead;

            while ((bytesRead = inputStream.read(buffer)) != -1) {
                outputStream.write(buffer, 0, bytesRead);
            }
        }
    }

}
