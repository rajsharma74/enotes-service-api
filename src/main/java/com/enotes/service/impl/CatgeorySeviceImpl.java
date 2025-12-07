package com.enotes.service.impl;

import com.enotes.entity.Category;
import com.enotes.repository.CatgeoryRepository;
import com.enotes.service.CatgeorySevice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

@Service
public class CatgeorySeviceImpl implements CatgeorySevice {

    @Autowired
    private CatgeoryRepository catgeoryRepo;

    @Override
    public Boolean savecatgeory(Category catgeory) {
        catgeory.setIsDeleted(false);
        catgeory.setCreatedBy(1);
        catgeory.setCreatedOn(Date.valueOf(LocalDate.now()));
        Category saveCatgeory  =catgeoryRepo.save(catgeory);
        if(ObjectUtils.isEmpty(saveCatgeory)){
            return false;
        }
        return true;
    }

    @Override
    public List<Category> getALlcatgeory() {
        List<Category> catgeories = catgeoryRepo.findAll();
        return catgeories;
    }
}
