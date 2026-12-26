package com.example.miniProject.Controller;

import com.example.miniProject.Service.service;
import com.example.miniProject.UserEntity.Entity;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/sql")
public class controller {

    @Autowired
    public service service;

    @GetMapping
    public List <Entity> getAll(){
        return service.getAll();
    }

    @GetMapping("/session")
    public String getSessionId(HttpSession session){
        return "This is your session id: " + session.getId();
    }

    @GetMapping("/csrf")
    public CsrfToken getCsrftoken(HttpServletRequest request){

        return (CsrfToken) request.getAttribute("_csrf");
    }

    @PostMapping
    public String save(@RequestBody Entity e){
        service.save(e);
                                                              //Easy mind trick of annotation in methods, if we write id
        //(findById, getById, anything where we identify from their id, then use for id -> "@PathVariable" and for model class
        // write "@RequestBody"..
        return "Data Inserted";
    }

    @GetMapping("/{id}")
    public Entity getById(@PathVariable int id){
        return service.getById(id);
    }

    @DeleteMapping("/{id}")
    public String deleteById(@PathVariable int id){
        service.deleteById(id);
        return "Deleted Successfully";
    }


    @PutMapping("/{id}")
    public String updateRecord(@PathVariable int id, @RequestBody Entity fil){

        service.updateRecord(id, fil);

        return "Updated Successfully";
    }

    @PatchMapping("/{id}")
    public String patchUpdate(@PathVariable int id, @RequestBody Entity fil){

        service.patchUpdate(id, fil);

        return "Patch Update Successful";
    }

}
