package br.com.cci.repository;

import br.com.cci.model.LogAuditoria;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LogAuditoriaRepository extends MongoRepository<LogAuditoria, String> {
    // CRUD e consultas básicas fornecidas pelo Spring Data
}