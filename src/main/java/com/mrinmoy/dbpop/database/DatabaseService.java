package com.mrinmoy.dbpop.database;

import com.mrinmoy.dbpop.common.DuplicateResourceException;
import com.mrinmoy.dbpop.common.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Service
public class DatabaseService {

    final DatabaseRepository databaseRepository;

    public DatabaseEntity createDatabase(String name) {

        Optional<DatabaseEntity> oldDatabaseEntityOptional = databaseRepository.findByName(name);
        if (oldDatabaseEntityOptional.isPresent()) {
            throw new DuplicateResourceException("Another database with this name already exists.");
        } else {
            DatabaseEntity newDatabaseEntity = new DatabaseEntity();
            newDatabaseEntity.setName(name);
            return databaseRepository.save(newDatabaseEntity);
        }
    }

    public List<DatabaseEntity> getAllDatabases() {

        return databaseRepository.findAll();
    }

    public DatabaseEntity deleteDatabase(String name) {

        Optional<DatabaseEntity> oldDatabaseEntityOptional = databaseRepository.findByName(name);
        if (oldDatabaseEntityOptional.isEmpty()) {
            throw new ResourceNotFoundException("No database with that name was found.");
        }
        databaseRepository.delete(oldDatabaseEntityOptional.get());
        return oldDatabaseEntityOptional.get();
    }

}
