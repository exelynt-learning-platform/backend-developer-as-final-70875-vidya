package com.booking.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.booking.entity.Resource;
import com.booking.repository.ResourceRepository;

@Service
public class ResourceService {

    private final ResourceRepository repo;

    public ResourceService(ResourceRepository repo){
        this.repo=repo;
    }

    public List<Resource> getAll(){
        return repo.findAll();
    }

    public Resource save(Resource resource){
        return repo.save(resource);
    }

    public Resource update(Long id,Resource resource){
        resource.setId(id);
        return repo.save(resource);
    }

    public void delete(Long id){
        repo.deleteById(id);
    }
}