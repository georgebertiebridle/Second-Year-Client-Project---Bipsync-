package services;

public interface SimpleMailMessage {
    void setFrom(String s);

    void setText(Object msgBody);

    void setSubject(Object subject);
}
