package simplexity.basicWarps;

public enum LocaleMessage {
    ERROR_MUST_BE_PLAYER("error.must-be-player", "<red>Sorry! You must be a player to run this command!</red>");

    private final String path;
    private String message;

    LocaleMessage(String path, String message) {
        this.path = path;
        this.message = message;
    }

    public String getPath() {
        return path;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
