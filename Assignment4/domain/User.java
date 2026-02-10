package Assignment4.domain;

public class User {
    private Long id;
    private String username;
    private String profileInfo;
    private boolean online;

    public User(Long id, String username) {
        this.id = id;
        this.username = username;
        this.online = false;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getProfileInfo() {
        return profileInfo;
    }

    public void setProfileInfo(String profileInfo) {
        this.profileInfo = profileInfo;
    }

    public boolean isOnline() {
        return online;
    }

    public void setOnline(boolean online) {
        this.online = online;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", username='" + username + '\'' +
                ", profileInfo='" + profileInfo + '\'' +
                ", online=" + online +
                '}';
    }
}
