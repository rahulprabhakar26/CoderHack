package com.crio.coderhack.Entity;

import jakarta.annotation.Nonnull;
import lombok.*;
import java.util.List;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document("users")
public class User {

    @Id
    private String userId;

    @Nonnull
    private String name;

    
    private int score;

    private List<String> badges;

    public User() {}

    public User(String userId, String name, int score, List<String> badges) {
        this.userId = userId;
        this.name = name;
        this.score = score;
        this.badges = badges;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public List<String> getBadges() {
        return badges;
    }

    public void setBadges(List<String> badges) {
        this.badges = badges;
    }

    @Override
    public String toString() {
        return "User [badges=" + badges + ", name=" + name + ", score=" + score + ", userId="
                + userId + "]";
    }

    
    
    
}
