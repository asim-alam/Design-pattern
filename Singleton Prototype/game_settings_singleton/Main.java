public class Main {
    public static void main(String[] args) {
        MainMenuScreen mainMenu = new MainMenuScreen();
        SettingsScreen settingsScreen = new SettingsScreen();
        GameplayScreen gameplayScreen = new GameplayScreen();

        mainMenu.showSettingsPreview();
        System.out.println();

        settingsScreen.changeVolume(45);
        settingsScreen.changeDifficulty("Hard");
        System.out.println();

        gameplayScreen.applyGameSettings();
    }
}
