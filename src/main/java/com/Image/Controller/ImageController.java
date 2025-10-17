package com.Image.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.Image.Service.ImageService;

@RestController
@RequestMapping("/image/api")
public class ImageController {
	@Autowired 
	ImageService is;
	
	@PostMapping("/upload")
    public String uploadImage(@RequestParam MultipartFile file) {
        return is.saveImage(file);
    }
	

}
