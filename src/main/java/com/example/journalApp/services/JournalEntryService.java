package com.example.journalApp.services;

import com.example.journalApp.entity.JournalEntryEntity;
import com.example.journalApp.repository.JournalEntryRepository;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Component
@Service
public class JournalEntryService {
@Autowired
    private JournalEntryRepository journalEntryRepository;

    public void saveEntry(JournalEntryEntity journalEntryEntity){

        journalEntryRepository.save(journalEntryEntity);
    }
    public List<JournalEntryEntity> getAllEntries(){
        return journalEntryRepository.findAll();
    }

    public Optional<JournalEntryEntity>  findById(String id){
        return journalEntryRepository.findById(id);

    }
    public void deleteById(String id){
        journalEntryRepository.deleteById(id);
    }

}
