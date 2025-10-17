package com.Image.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.Image.Entity.Image;
import com.Image.Repository.ImageRepository;

@Service
public class ImageService {
	
	@Autowired ImageRepository ir;

	public String saveImage(MultipartFile file) {
		 try {
	            Image image = new Image();
	            image.setName(file.getOriginalFilename());
	            image.setType(file.getContentType());      
	            image.setSize(file.getBytes());           
	            ir.save(image); 
	            return "Image saved successfully!";
	        } catch (Exception e) {
	            e.printStackTrace();
	            return "Failed to save image: " + e.getMessage();
	        }
	    }
	
	

}
