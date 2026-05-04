package com.emna.plantes.service;

import java.io.IOException;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;

import com.emna.plantes.entites.Image;

public interface ImageService {
	Image uplaodImage(MultipartFile file) throws IOException; 
	Image getImageDetails(Long id) throws IOException; 
	ResponseEntity<byte[]> getImage(Long id) throws IOException; 
	void deleteImage(Long id) ;
	
	Image uplaodImagePlant(MultipartFile file,Long idPlant) throws IOException; 
	List<Image> getImagesParPlant(Long plantId);
}
