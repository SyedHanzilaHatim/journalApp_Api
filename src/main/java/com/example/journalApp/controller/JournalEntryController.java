package com.example.journalApp.controller;

import com.example.journalApp.entity.JournalEntryEntity;
import com.example.journalApp.services.JournalEntryService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/journal")
public class JournalEntryController {


@Autowired
private JournalEntryService journalEntryService;

@GetMapping
public List<JournalEntryEntity> getAll() {
    return journalEntryService.getAllEntries();
}
@PostMapping
public JournalEntryEntity createEntry(@RequestBody JournalEntryEntity myEntry){
    myEntry.setDate(new Date());
    journalEntryService.saveEntry(myEntry);
    return myEntry;
}

@GetMapping("id/{myId}")
public JournalEntryEntity getJournalEntryById(@PathVariable String myId){
    try {
        ObjectId objectId = new ObjectId(myId);
        return journalEntryService.findById(myId)
                .orElseThrow(()-> new RuntimeException("Entry not Found with id "+ myId));

    } catch (IllegalArgumentException e) {
        throw new RuntimeException("Invalid ObjectIf format :" + myId);
    }

}
@DeleteMapping("id/{myId}")
public boolean  deleteJournalEntryById(@PathVariable String myId){
     journalEntryService.deleteById(myId);
     return true;
}
@PutMapping("/id/{id}")
public JournalEntryEntity updateJournalById(@PathVariable String id, @RequestBody JournalEntryEntity newEntry){
    JournalEntryEntity old = journalEntryService.findById(id).orElse(null);
    if(old != null){
        old.setTitle(newEntry.getTitle()!= null && !newEntry.getTitle().equals("") ? newEntry.getTitle() : old.getTitle() );
        old.setContent(newEntry.getContent()!=null && !newEntry.getContent().equals("")? newEntry.getContent() : old.getContent());
    }
    journalEntryService.saveEntry(newEntry);
    return newEntry;

}
    }