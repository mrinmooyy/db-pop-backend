package com.mrinmoy.dbpop.database;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface DatabaseRepository extends JpaRepository<DatabaseEntity, UUID> {

    Optional<DatabaseEntity> findByName(String name);

}
