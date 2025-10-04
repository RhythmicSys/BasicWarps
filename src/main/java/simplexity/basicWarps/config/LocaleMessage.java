package simplexity.basicWarps.config;

public enum LocaleMessage {
    TELEPORTING_TO_WARP("warp.teleporting", "<yellow>Teleporting to warp <green><name></green>!</yellow>"),
    WARP_CREATED("warp.created", "<green>Successfully created warp <yellow><name></yellow>!</green>"),
    WARP_DELETED("warp.deleted", "<gray>Successfully deleted warp <yellow><name></yellow>!</gray>"),
    ERROR_MUST_BE_PLAYER("error.must-be-player", "<red>Sorry! You must be a player to run this command!</red>"),
    ERROR_WARP_ALREADY_EXISTS("error.warp-already-exists", "<red>A warp by this name already exists! Please delete that warp to set it again</red>"),
    ERROR_NO_WARP_BY_NAME("error.no-warp-by-that-name", "<red>No warps found under the name of <gray><name></gray>!</red>")

    ;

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
