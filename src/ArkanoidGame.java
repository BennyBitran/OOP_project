import biuoop.GUI;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Main entrypoint for the multi-level Arkanoid OOP game.
 */
public class ArkanoidGame {
    public static void main(String[] args) {
        List<LevelInformation> levels = parseLevels(args);
        GUI gui = new GUI("Arkanoid", 800, 600);
        AnimationRunner runner = new AnimationRunner(gui, 60);
        GameFlow flow = new GameFlow(runner, gui.getKeyboardSensor(), 3);
        flow.runLevels(levels);
        gui.close();
    }

    static List<LevelInformation> parseLevels(String[] args) {
        List<LevelInformation> all = Arrays.asList(
                new DirectHitLevel(),
                new WideEasyLevel(),
                new Green3Level(),
                new FinalFourLevel()
        );
        if (args == null || args.length == 0) {
            return all;
        }
        List<LevelInformation> selected = new ArrayList<>();
        for (String arg : args) {
            try {
                int idx = Integer.parseInt(arg.trim());
                if (idx >= 1 && idx <= all.size()) {
                    selected.add(all.get(idx - 1));
                }
            } catch (NumberFormatException ignored) {
                // Ignore non-numeric command-line tokens
            }
        }
        return selected.isEmpty() ? all : selected;
    }
}
