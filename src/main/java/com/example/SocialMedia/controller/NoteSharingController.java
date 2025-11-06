package com.example.SocialMedia.controller;

import com.example.SocialMedia.entity.NoteSharing;
import com.example.SocialMedia.service.NoteSharingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class NoteSharingController {

    @Autowired
    NoteSharingService noteSharingService;

    @PostMapping("/create")
    private String create(@RequestBody NoteSharing noteSharing){
        noteSharingService.create(noteSharing);
        return "success";
    }

    @GetMapping("/byId")
    private NoteSharing findById(@RequestParam Long id){
        NoteSharing note= noteSharingService.findById(id);
        return note;
    }

    @GetMapping("/getAll")
    private List<NoteSharing> findAll(){
        return noteSharingService.getEverything();
    }

    @DeleteMapping("delete")
  public String delete(@RequestParam  Long id)
  {
      noteSharingService.delete(id);
      return "deleted successfully";
  }

}
