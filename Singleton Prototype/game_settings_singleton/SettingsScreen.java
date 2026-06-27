public class SettingsScreen {
    public void changeVolume(int volume) {
        GameSettingsManager settings = GameSettingsManager.getInstance();
        settings.setVolume(volume);
        settings.saveSettings();
    }

    public void changeDifficulty(String difficulty) {
        GameSettingsManager settings = GameSettingsManager.getInstance();
        settings.updateDifficulty(difficulty);
        settings.saveSettings();
    }
}
