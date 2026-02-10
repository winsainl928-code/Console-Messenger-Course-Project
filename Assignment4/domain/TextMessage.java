package Assignment4.domain;

public class TextMessage extends Message {
    private String text;

    public TextMessage(Long id, User sender, Chat chat, String text) {
        super(id, sender, chat);
        this.text = text;
    }

    public String getText() { return text; }
    public void setText(String text) { this.text = text; }

    @Override
    public String getContentSummary() {
        return text;
    }
}
