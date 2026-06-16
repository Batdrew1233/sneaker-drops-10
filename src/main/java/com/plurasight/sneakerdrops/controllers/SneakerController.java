package com.plurasight.sneakerdrops.controllers;

import com.plurasight.sneakerdrops.models.Sneaker;
import com.plurasight.sneakerdrops.service.DropService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping
@CrossOrigin
public class SneakerController {
    private final DropService dropService;

    public SneakerController(DropService dropService) {
        this.dropService = dropService;
    }

    @GetMapping
    public List<Sneaker> getAll(){
        return dropService.allSneakers();
    }
}
