package br.com.cci.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;

// Mapeado para a coleção 'logs_auditoria' no MongoDB
@Document(collection = "logs_auditoria")
public class LogAuditoria {
    @Id
    private String id; // ObjectId do MongoDB
    private String userId; // ID do usuário do MySQL
    private String userEmail;
    private String eventType;
    private LocalDateTime timestamp = LocalDateTime.now();
    private Object details; // Map<String, Object> para conteúdo flexível

    public LogAuditoria() {}

    // Getters e Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }
    public String getUserEmail() { return userEmail; }
    public void setUserEmail(String userEmail) { this.userEmail = userEmail; }
    public String getEventType() { return eventType; }
    public void setEventType(String eventType) { this.eventType = eventType; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
    public Object getDetails() { return details; }
    public void setDetails(Object details) { this.details = details; }
}