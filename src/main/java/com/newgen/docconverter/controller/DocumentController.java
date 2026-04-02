package com.newgen.docconverter.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.newgen.docconverter.model.ApiResponse;
import com.newgen.docconverter.service.DocumentService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/document")
public class DocumentController {
	
	@Autowired
	private DocumentService documentService;
	
	@PostMapping("/convert")
	public ResponseEntity<ApiResponse> convertFile(@RequestParam("file") MultipartFile  file){
		try {
			String result = documentService.processFile(file);
			return ResponseEntity.ok(new ApiResponse("Success", result));
		}catch (Exception e) {
			return ResponseEntity.internalServerError().body(new ApiResponse("Error", e.getMessage()));
		}
	}
	

}
