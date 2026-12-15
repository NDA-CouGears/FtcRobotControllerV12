package org.firstinspires.ftc.teamcode.hardwaresubsystems;

import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.robot.Robot;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
import org.firstinspires.ftc.robotcore.internal.system.AppUtil;
import org.firstinspires.ftc.teamcode.RobotParent;
import org.json.JSONObject;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;

public class Config extends HardwareSubsystem {
    private static final File CONFIG_FILE = AppUtil.getInstance().getSettingsFile("robot_config.json");
    public boolean blueAlliance = false;
    public String startPos = "AUDIENCE";
    public int delay = 0;
    public boolean testMode = false;

    @Override
    public void init(RobotParent robotParent) {
        super.init(robotParent);
        load();
    }

    public void save() {
        try (FileWriter writer = new FileWriter(CONFIG_FILE)) {
            JSONObject json = new JSONObject();
            json.put("blueAlliance", blueAlliance);
            json.put("startPos", startPos);
            json.put("delay", delay);
            json.put("testMode", testMode);
            writer.write(json.toString());

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public void load() {
        if (!CONFIG_FILE.exists()) {
            return;
        }

        try (FileReader reader = new FileReader(CONFIG_FILE)) {
            if (CONFIG_FILE.length() == 0) return;

            char[] buffer = new char[(int) CONFIG_FILE.length()];
            reader.read(buffer);
            JSONObject json = new JSONObject(new String(buffer));

            if (json.has("blueAlliance")) blueAlliance = json.getBoolean("blueAlliance");
            if (json.has("startPos")) startPos = json.getString("startPos");
            if (json.has("delay")) delay = json.getInt("delay");
            if (json.has("testMode")) testMode = json.getBoolean("testMode");

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    int curMenu = 0;

    boolean dpadPressed = false;

    public void displayMenu(Telemetry telemetry, Gamepad gamepad) {
        boolean changed = false;

        // Display current menu state
        telemetry.addLine("dpad.y to select, dpad.x to change value");
        telemetry.addLine(String.format("%s alliance %s", curMenu == 0 ? "*" : "-", blueAlliance ? "BLUE" : "RED"));
        telemetry.addLine(String.format("%s start position %s", curMenu == 1 ? "*" : "-", startPos));
        telemetry.addLine(String.format("%s delay %s", curMenu == 2 ? "*" : "-", delay));
        telemetry.addLine(String.format("%s test mode %s", curMenu == 3 ? "*" : "-", testMode));


        // Do not allow another input after the dpad was pressed until it is released
        if (dpadPressed &&
                !gamepad.dpad_down &&
                !gamepad.dpad_up &&
                !gamepad.dpad_left &&
                !gamepad.dpad_right) {
            dpadPressed = false;
        }

        if (dpadPressed) {
            // We registered a press and it is still being held down, await a release
            return;
        }

        // Navigate between menu options
        if (gamepad.dpad_down && curMenu < 3) {
            curMenu++;
            dpadPressed = true;
        } else if (gamepad.dpad_up && curMenu > 0) {
            curMenu--;
            dpadPressed = true;
        }

            // Update selected value
            int delta = 0;
            if (gamepad.dpad_left) {
                delta = -1;
            } else if (gamepad.dpad_right) {
                delta = 1;
            }

            // Apply any changes
            if (delta != 0) {
                dpadPressed = true;
                changed = true;
                switch (curMenu) {
                    case 0:
                        blueAlliance = !blueAlliance;
                        break;
                    case 1:
                        switch (startPos) {
                            case "AUDIENCE":
                                startPos = "SCORING";
                                break;
                            case "SCORING":
                                startPos = "CORNER";
                                break;
                            case "CORNER":
                                startPos = "AUDIENCE";
                                break;
                        }
                        break;
                    case 2:
                        if (delay + delta >= 0) delay += delta;
                        break;
                    case 3:
                        testMode = !testMode;
                        break;
                }
            }

            if (changed) {
                save();
            }

    }

    @Override
    public void init_loop() {
        displayMenu(robot.telemetry, robot.gamepad1);
    }

    @Override
    public void loop() {

    }

    @Override
    public void end() {
        save();
    }
}