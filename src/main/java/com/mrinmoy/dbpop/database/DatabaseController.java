package com.mrinmoy.dbpop.database;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/databases")
public class DatabaseController {

    final DatabaseService databaseService;

    @PostMapping
    public DatabaseEntity createDatabase(@RequestBody DatabaseRequest databaseRequest) {

        return databaseService.createDatabase(databaseRequest.getName());
    }

    @GetMapping
    public List<DatabaseEntity> getAllDatabases() {

        return databaseService.getAllDatabases();
    }

    @DeleteMapping("/{name}")
    public DatabaseEntity deleteDatabase(@PathVariable String name) {

        return databaseService.deleteDatabase(name);
    }

}
