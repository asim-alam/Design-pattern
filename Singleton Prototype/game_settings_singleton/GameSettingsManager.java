public class GameSettingsManager {
    private static GameSettingsManager instance;

    private int volumeLevel;
    private String difficultyMode;
    private String language;
    private int brightness;
    private String resolution;

    private GameSettingsManager() {
        volumeLevel = 70;
        difficultyMode = "Normal";
        language = "English";
        brightness = 80;
        resolution = "1920x1080";
    }

    public static GameSettingsManager getInstance() {
        if (instance == null) {
            instance = new GameSettingsManager();
        }
        return instance;
    }

    public void setVolume(int volumeLevel) {
        if (volumeLevel < 0 || volumeLevel > 100) {
            System.out.println("Volume must be between 0 and 100.");
            return;
        }
        this.volumeLevel = volumeLevel;
    }

    public int getVolume() {
        return volumeLevel;
    }

    public void updateDifficulty(String difficultyMode) {
        this.difficultyMode = difficultyMode;
    }

    public void changeLanguage(String language) {
        this.language = language;
    }

    public void setBrightness(int brightness) {
        this.brightness = brightness;
    }

    public void saveSettings() {
        System.out.println("Settings saved.");
    }

    public void displayCurrentSettings() {
        System.out.println("Volume: " + volumeLevel);
        System.out.println("Difficulty: " + difficultyMode);
        System.out.println("Language: " + language);
        System.out.println("Brightness: " + brightness);
        System.out.println("Resolution: " + resolution);
    }
}
