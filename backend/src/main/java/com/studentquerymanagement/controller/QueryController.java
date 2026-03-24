package com.studentquerymanagement.controller;

import com.studentquerymanagement.dto.QueryCreateRequest;
import com.studentquerymanagement.model.Query;
import com.studentquerymanagement.repository.QueryRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/queries")
public class QueryController {

    private final QueryRepository queryRepository;

    public QueryController(QueryRepository queryRepository) {
        this.queryRepository = queryRepository;
    }

    @GetMapping
    public List<Query> getAllQueries() {
        return queryRepository.findAll()
                .stream()
                .sorted(Comparator.comparing(Query::getCreatedAt, Comparator.nullsLast(Comparator.reverseOrder())))
                .toList();
    }

    @PostMapping
    public ResponseEntity<Query> createQuery(@Valid @RequestBody QueryCreateRequest request) {
        Query query = new Query();
        query.setStudentName(request.getStudentName());
        query.setQuestion(request.getQuestion());
        query.setCategory(request.getCategory());
        query.setStatus("Pending");
        query.setResponse("");
        query.setCreatedAt(Instant.now());

        Query saved = queryRepository.save(query);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteQuery(@PathVariable String id) {
        if (!queryRepository.existsById(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", "Query not found"));
        }

        queryRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
