package com.shivam.journalApp.repository;

import com.shivam.journalApp.entity.JournalEntry;
import com.shivam.journalApp.entity.UserEntry;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface UserRepository extends MongoRepository<UserEntry, ObjectId> {
    Optional<UserEntry> findByUserName(String userName);
}
