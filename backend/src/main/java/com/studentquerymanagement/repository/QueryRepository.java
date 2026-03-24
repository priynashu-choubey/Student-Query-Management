package com.studentquerymanagement.repository;

import com.studentquerymanagement.model.Query;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface QueryRepository extends MongoRepository<Query, String> {
}
