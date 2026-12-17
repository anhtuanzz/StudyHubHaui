package vn.edu.haui.studyhub.model;

public class ChatMessage {
    public String maChat;
    public String sender; // "user" or "bot"
    public String message;
    public String time;
    public int recommendedPackageId; // >0 if bot attaches a package card
}
