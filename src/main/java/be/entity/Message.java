package be.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "messages")
public class Message {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int messageId;

    private String subject;
    private String content;

    @ManyToOne
    @JoinColumn(name = "FromUserId")
    private User fromUser;

    @ManyToOne
    @JoinColumn(name = "ToUserId")
    private User toUser;

    public Message() {
    }

    public Message(String subject, String content, User fromUser, User toUser) {
        this.subject = subject;
        this.content = content;
        this.fromUser = fromUser;
        this.toUser = toUser;
    }

    public int getMessageId() {
        return messageId;
    }

    public void setMessageId(int messageId) {
        this.messageId = messageId;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public User getFromUser() {
        return fromUser;
    }

    public void setFromUser(User fromUser) {
        this.fromUser = fromUser;
    }

    public User getToUser() {
        return toUser;
    }

    public void setToUser(User toUser) {
        this.toUser = toUser;
    }
}
