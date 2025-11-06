package com.pm.urlshortner;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface UrlRepo extends MongoRepository<URLObject, String> {
}