package com.example.demo.data;

import com.example.demo.models.Master;
import org.springframework.data.repository.CrudRepository;

public interface MasterRepository extends CrudRepository<Master, Long> {
}