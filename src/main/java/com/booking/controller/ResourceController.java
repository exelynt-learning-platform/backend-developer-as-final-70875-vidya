package com.booking.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.booking.entity.Resource;
import com.booking.service.ResourceService;

@RestController
@RequestMapping("/resources")
public class ResourceController {

    private final ResourceService service;

    public ResourceController(ResourceService service){
        this.service=service;
    }

    @GetMapping
    public List<Resource> getAll(){
        return service.getAll();
    }

    @PostMapping
    public Resource save(@RequestBody Resource resource){
        return service.save(resource);
    }

    @PutMapping("/{id}")
    public Resource update(
            @PathVariable Long id,
            @RequestBody Resource resource){

        return service.update(id,resource);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        service.delete(id);
    }
}