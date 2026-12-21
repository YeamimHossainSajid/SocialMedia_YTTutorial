package com.example.SocialMedia.service;

import com.example.SocialMedia.entity.Author;
import com.example.SocialMedia.entity.NoteSharing;
import com.example.SocialMedia.payload.request.NoteSharingRequest;
import com.example.SocialMedia.payload.response.NoteSharingResponse;
import com.example.SocialMedia.repository.AuthorRepository;
import com.example.SocialMedia.repository.NoteSharingRepository;
import org.aspectj.weaver.ast.Not;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Service
public class NoteSharingService {
    @Autowired
   private NoteSharingRepository noteSharingRepository;
    @Autowired
    private AuthorRepository authorRepository;

    public String create(NoteSharingRequest noteSharingRequest) {
        NoteSharing noteSharing=convertToRequest(noteSharingRequest);
       Author author= authorRepository.findById(noteSharingRequest.getAuthorId()).get();
        noteSharingRepository.save(noteSharing);
        return "note sharing saved successfully";
    }

    public NoteSharing convertToRequest(NoteSharingRequest noteSharingRequest) {
        NoteSharing noteSharing=new NoteSharing();
        Author author= authorRepository.findById(noteSharingRequest.getAuthorId()).get();
        noteSharing.setTitle(noteSharingRequest.getTitle());
        noteSharing.setContent(noteSharingRequest.getContent());
        noteSharing.setAuthor(author);
        return noteSharing;
    }

    public NoteSharingResponse convertToResponse(NoteSharing noteSharing) {
        NoteSharingResponse noteSharingResponse=new NoteSharingResponse();
        noteSharingResponse.setTitle(noteSharing.getTitle());
        noteSharingResponse.setContent(noteSharing.getContent());
        return noteSharingResponse;
    }

    public NoteSharingResponse findById(Long id) {
       NoteSharing note= noteSharingRepository.findById(id).get();
       NoteSharingResponse noteSharingResponse=convertToResponse(note);
       return noteSharingResponse;
    }

    public List<NoteSharingResponse> getEverything() {
        List<NoteSharing> noteSharing=noteSharingRepository.findAll();
        List<NoteSharingResponse> noteSharingResponses=new ArrayList<>();
        for(NoteSharing note:noteSharing){
            NoteSharingResponse noteSharingResponse=convertToResponse(note);
            noteSharingResponses.add(noteSharingResponse);
        }
        return noteSharingResponses;
    }

    public String delete(Long id) {
        noteSharingRepository.deleteById(id);
        return "note sharing deleted successfully";
    }
}
