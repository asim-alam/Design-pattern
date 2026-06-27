public class MainMenuScreen {
    public void showSettingsPreview() {
        GameSettingsManager settings = GameSettingsManager.getInstance();
        System.out.println("Main menu settings preview:");
        settings.displayCurrentSettings();
    }
}
