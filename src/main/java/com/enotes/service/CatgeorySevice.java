package com.enotes.service;

import com.enotes.entity.Category;

import java.util.List;

public interface CatgeorySevice {

    public  Boolean savecatgeory(Category catgeory);
    public List<Category> getALlcatgeory();

}
