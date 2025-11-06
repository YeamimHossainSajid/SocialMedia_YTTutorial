package com.example.SocialMedia.service;

import com.example.SocialMedia.entity.NoteSharing;
import com.example.SocialMedia.repository.NoteSharingRepository;
import org.aspectj.weaver.ast.Not;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Service
public class NoteSharingService {
    @Autowired
   private NoteSharingRepository noteSharingRepository;

    public String create(NoteSharing noteSharing) {
        noteSharingRepository.save(noteSharing);
        return "note sharing saved successfully";
    }

    public NoteSharing findById(Long id) {
       NoteSharing note= noteSharingRepository.findById(id).get();
       return note;
    }

    public List<NoteSharing> getEverything() {
        return noteSharingRepository.findAll();
    }

    public String delete(Long id) {
        noteSharingRepository.deleteById(id);
        return "note sharing deleted successfully";
    }
}
