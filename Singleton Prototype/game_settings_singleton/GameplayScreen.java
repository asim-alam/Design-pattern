public class GameplayScreen {
    public void applyGameSettings() {
        GameSettingsManager settings = GameSettingsManager.getInstance();
        System.out.println("Gameplay screen is using volume " + settings.getVolume());
        settings.displayCurrentSettings();
    }
}
