package Assignment4.domain;

public class ImageMessage extends Message {
    private String imageUrl;

    public ImageMessage(Long id, User sender, Chat chat, String imageUrl) {
        super(id, sender, chat);
        this.imageUrl = imageUrl;
    }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    @Override
    public String getContentSummary() {
        return "[image] " + imageUrl;
    }
}
