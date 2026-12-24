package com.studybag.backend.repository;

import com.studybag.backend.entity.Document;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DocumentRepository extends JpaRepository<Document, Integer> {
}

// jpa repository provide ready made code of opration like
// - save() – insert or update a document.
// - findAll() – get all documents.
// - findById() – get one document.
// - deleteById() – delete a document.