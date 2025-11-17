package br.com.cci.repository;

import br.com.cci.model.LogAuditoria;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface LogAuditoriaRepository extends MongoRepository<LogAuditoria, String> {
    // CRUD e consultas básicas fornecidas pelo Spring Data
}

public interface UsuarioRepository extends MongoRepository<UsuarioRepository, String> {
    Optional<UsuarioRepository> findByEmail(String email);
}