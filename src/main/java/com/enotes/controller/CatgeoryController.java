package com.enotes.controller;

import com.enotes.entity.Category;
import com.enotes.service.CatgeorySevice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.util.CollectionUtils;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/catgeory")
public class CatgeoryController {

    @Autowired
    private CatgeorySevice catgeorySevice;

    @PostMapping("/save-cateory")
    public ResponseEntity<?> saveCateory(@RequestBody Category catgeory){
        Boolean savecateory = catgeorySevice.savecatgeory(catgeory);
        if(savecateory){
            return new ResponseEntity<>("saved successfully" ,HttpStatus.CREATED);
        }else{
            return new ResponseEntity<>("not saved" , HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/get-cateory")
    public ResponseEntity<?> getAllCateory(){
        List<Category> aLlcatgeory = catgeorySevice.getALlcatgeory();

        if(CollectionUtils.isEmpty(aLlcatgeory)){
            return ResponseEntity.noContent().build();
        }else{    
            return new ResponseEntity<>(aLlcatgeory , HttpStatus.OK);
        }
    }
}
