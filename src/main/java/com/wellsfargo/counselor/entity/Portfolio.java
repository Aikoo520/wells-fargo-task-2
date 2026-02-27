package com.wellsfargo.counselor.entity;

import jakarta.persistence.*;

@Entity
public class Portfolio {

    @Id
    @GeneratedValue
    private long portfolioId;

    // Связь с Client: Портфолио принадлежит конкретному клиенту
    @ManyToOne
    @JoinColumn(name = "clientId")
    private Client client;

    @Column(nullable = false)
    private String name; // Например, "Пенсионный фонд" или "Агрессивный рост"

    @Column(nullable = false)
    private String creationDate;

    // Пустой конструктор для JPA
    protected Portfolio() {
    }

    // Конструктор со всеми параметрами
    public Portfolio(Client client, String name, String creationDate) {
        this.client = client;
        this.name = name;
        this.creationDate = creationDate;
    }

    // Геттеры и сеттеры (без сеттера для ID)
    public long getPortfolioId() {
        return portfolioId;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(String creationDate) {
        this.creationDate = creationDate;
    }
}
