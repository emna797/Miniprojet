package com.emna.plantes.service;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.emna.plantes.entites.Image;
import com.emna.plantes.entites.plante;
import com.emna.plantes.repos.ImageRepository;
import com.emna.plantes.repos.PlanteRepository;

@Service 
public class ImageServiceImpl implements ImageService {
	
	 @Autowired 
	    ImageRepository imageRepository; 
	     
	    @Autowired 
	    PlanteService planteService;
	    @Autowired
	    PlanteRepository planteRepository;
	@Override
	public Image uplaodImage(MultipartFile file) throws IOException {
		 /*Ce code commenté est équivalent au code utilisant le design pattern Builder 
	       * Image image = new Image(null, file.getOriginalFilename(),  
	                         file.getContentType(), file.getBytes(), null); 
	       return imageRepository.save(image);*/ 
	 
	        return imageRepository.save(Image.builder() 
	                .name(file.getOriginalFilename()) 
	                .type(file.getContentType()) 
	                .image(file.getBytes()).build() ); 
	}

	@Override
	public Image getImageDetails(Long id) throws IOException {
		 final Optional<Image> dbImage = imageRepository. findById (id); 
		 
	        return Image.builder() 
	                .idImage(dbImage.get().getIdImage()) 
	                .name(dbImage.get().getName()) 
	                .type(dbImage.get().getType()) 
	                .image(dbImage.get().getImage()).build() ;
	}

	@Override
	public ResponseEntity<byte[]> getImage(Long id) throws IOException {
		final Optional<Image> dbImage = imageRepository. findById (id); 
		 
        return ResponseEntity 
                .ok() 
                .contentType(MediaType.valueOf(dbImage.get().getType())) 
                .body(dbImage.get().getImage()); 
	}

	@Override
	public void deleteImage(Long id) {
		 imageRepository.deleteById(id);
		
	}

	@Override
	public Image uplaodImagePlant(MultipartFile file, Long idPlant) throws IOException {
		plante p = new plante(); 
		  p.setIdPlante(idPlant); 
		  return imageRepository.save(Image.builder() 
		                .name(file.getOriginalFilename()) 
		                .type(file.getContentType()) 
		                .image(file.getBytes()) 
		                .plantee(p).build() );
	}

	@Override
	public List<Image> getImagesParPlant(Long plantId) {
		plante p = planteRepository.findById(plantId).get(); 
		  return p.getImages(); 
	}
	
}
