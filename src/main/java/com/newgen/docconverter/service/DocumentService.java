package com.newgen.docconverter.service;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.file.Paths;
import java.util.Base64;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.newgen.docconverter.util.FileUtil;


@Service
public class DocumentService {

	 private static final Logger logger = LoggerFactory.getLogger(DocumentService.class);

	    private static final String BASE_DIR = System.getProperty("user.dir");
	    private static final String DOWNLOAD_DIR = Paths.get(BASE_DIR, "downloads").toString();

	    public String processFile(MultipartFile file) throws Exception {

	        if (file.isEmpty()) {
	            throw new IllegalArgumentException("File is empty");
	        }

	        logger.info("Processing file: {}", file.getOriginalFilename());

	        // Unique file name (avoid overwrite)
	        String fileName = UUID.randomUUID()  + "_" + file.getOriginalFilename();

	        // Convert to Base64
	        String base64 = Base64.getEncoder().encodeToString(file.getBytes());
	        logger.info("Converted to Base64");
	        logger.info("Base64 Length: {}", base64.length());
	        logger.info("Base64 Preview: {}", base64.substring(0, Math.min(100, base64.length())));

	        // Convert Base64 → Stream
	        byte[] decodedBytes = Base64.getDecoder().decode(base64);
	        InputStream inputStream = new ByteArrayInputStream(decodedBytes);

	        logger.info("Converted Base64 → InputStream");
	        logger.info("Decoded Byte Size: {}", decodedBytes.length);
	        logger.info("Stream created successfully");

	        // Save file
	        String filePath = Paths.get(DOWNLOAD_DIR, fileName).toString();
	        FileUtil.saveFile(inputStream, filePath);

	        logger.info("File saved at: {}", filePath);

	        return filePath;
	    }
}
