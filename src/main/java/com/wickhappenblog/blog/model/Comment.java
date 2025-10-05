package com.wickhappenblog.blog.model;
import java.time.Instant;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Data @Entity @Table(name="comments")
public class Comment {
@Id @GeneratedValue(strategy = GenerationType.IDENTITY)
private long id;
private String commentBody;

@ManyToOne
@JoinColumn(name="user_id")
private User author;

@ManyToOne
@JoinColumn(name="post_id")
private Post post;


@Column(name = "created_at", nullable = false)
private Instant createdAt;

@Column(name = "updated_at")
private Instant updatedAt;

// Setter and getter
public Long getId(){
    return this.id;
}

public String getTitle(){ return this.commentBody;}


public Comment commentBody(String body){
    this.commentBody=body;
        return this;
}

public void setCommentBody(String body){
    this.commentBody=body;
}

public Instant getCreatedAt() {
        return this.createdAt;
    }

public Comment createdAt(Instant createdAt) {
    this.setCreatedAt(createdAt);
    return this;
}

    public void setCreatedAt(Instant createdAt) {
    this.createdAt = createdAt;
}

public User getUser() {
    return this.author;
}

}
