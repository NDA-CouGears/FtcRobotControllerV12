package org.firstinspires.ftc.teamcode;

import static com.pedropathing.ivy.groups.Groups.parallel;
import static com.pedropathing.ivy.groups.Groups.sequential;

import static org.firstinspires.ftc.teamcode.commands.ControlIntake.intakeOff;
import static org.firstinspires.ftc.teamcode.commands.ControlIntake.intakeOn;
import static org.firstinspires.ftc.teamcode.commands.Picker.pickerDown;
import static org.firstinspires.ftc.teamcode.commands.Picker.pickerUp;



import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;

import org.firstinspires.ftc.teamcode.commands.ControlIntake;
import org.firstinspires.ftc.teamcode.commands.DriveTo;
import org.firstinspires.ftc.teamcode.commands.Picker;
import org.firstinspires.ftc.teamcode.commands.SetShootSpeed;
import org.firstinspires.ftc.teamcode.commands.Launch;
import org.firstinspires.ftc.teamcode.commands.Wait;
import org.firstinspires.ftc.teamcode.commands.WaitForTip;
import org.firstinspires.ftc.teamcode.commands.Picker;
import org.firstinspires.ftc.teamcode.hardwaresubsystems.DriveTrain;

import java.util.ArrayList;
import java.util.Arrays;

@com.qualcomm.robotcore.eventloop.opmode.Autonomous(name = "auto")
public class Autonomous extends RobotParent{

    @Override
    public void init() {
        super.init();
    }

    @Override
    public void start() {
        super.start();

        ArrayList<Command> commands = new ArrayList<Command>();

        if (config.blueAlliance) drive.mirror();

        //ATTENTION
        //FORWARD IS THE DIRECTION OF THE INTAKE

        // REMINDER: add delay from config
        if (config.delay > 0) commands.add(new Wait(this, config.delay));

        if (config.testMode) {
            drive.setPos(DriveTrain.createPose(55, 9, 270));
            commands.add(drive.line(55,9,270,55,9,180,2));
            commands.add(new Wait(this,2));
            commands.add(drive.line(55,9,180,55,9,90,2));
            commands.add(new Wait(this,2));
            commands.add(drive.line(55,9,90,55,9,0,2));

            /*
            commands.add(drive.line(55,9,270,27,37,270,3));
            commands.add(drive.line(27,37,270,11,11.5,270,3));
            commands.add(new Wait(this,1));
            commands.add(drive.line(11,11.5,270,64,131,90,4));

             */

        }
        else if ((config.startPos.equals("AUDIENCE") && !config.blueAlliance) ||
            (config.startPos.equals("SCORING") && config.blueAlliance)) {
            drive.setPos(DriveTrain.createPose(55, 9, 270));
            commands.add(new SetShootSpeed(this, .44, true));
            //commands.add(new Wait(this,2)); // make a wait for shoot speed
            commands.add(new Launch(this, 4));
            commands.add(intakeOn(this, 0.5, true));
            commands.add(drive.line(55, 9, 270, 24,48,180,2));
            commands.add(new Picker(this,true));
            commands.add(intakeOn(this, .5, true));
            commands.add(drive.line(24,48,180,10,48,180,2));
            commands.add(new Wait(this,2));
            commands.add(drive.line(10,48,180,24,48,180,2));
            commands.add(new Picker(this,false));
            commands.add(intakeOn(this,.5,false));
            commands.add(new SetShootSpeed(this, .44, true));
            // MAKE SURE THIS ARRAY'S LENGTH IS DIVISIBLE BY THREE
            double[] controlPoints = {43.95, 45.25, 180, 0, 138.47, 180, 58.31, 114.96, 180};
            commands.add(DriveTo.curve(this,24,48,180, controlPoints,
                    64,127.4,90, 4));
            commands.add(new WaitForTip(this, !config.blueAlliance, !config.startPos.equals("AUDIENCE")));
            commands.add(new Launch(this, 4));
            commands.add(drive.line(64, 127.4, 90, 10, 116, 90,2));
            commands.add(new SetShootSpeed(this,0, false));
        }

        else if ((config.startPos.equals("SCORING") && !config.blueAlliance) ||
                (config.startPos.equals("AUDIENCE") && config.blueAlliance)) {
            drive.setPos(DriveTrain.createPose(61, 131.5, 90));
            commands.add(new SetShootSpeed(this, .44, false));
            commands.add(new WaitForTip(this, !config.blueAlliance, config.startPos.equals("AUDIENCE")));
            commands.add(new Launch(this, 4));
            commands.add(
                    parallel(
                            (drive.curve(61, 131.5, 90, 55, 120, 90, 47, 125, 90, 2)),
                            sequential(
                                    new Wait(this, 0.5),
                                    pickerDown(this),
                                    intakeOn(this, 0.5, true))));
            commands.add(drive.line(47, 125, 90, 47, 129, 90, 0.5));
            commands.add(new Wait(this, 2));
            commands.add(drive.line(47,129,90,47, 125, 90, 1));
            commands.add(
                    parallel(
                        drive.curve(47,125,90,55, 115, 90, 61, 131.5, 90, 1.5),
                        sequential(
                                new Wait(this, 1),
                                intakeOff(this),
                                pickerUp(this))));
            commands.add(new Launch(this, 4));
            commands.add(parallel(
                            drive.curve(61, 131.5, 90, 55, 115, 90, 15, 120, 90, 1.5),
                            new SetShootSpeed(this, 0, false)));

        }

        Command autoRoutine = sequential(commands.toArray(new Command[0]));
        autoRoutine.schedule();
    }

    @Override
    public void loop() {
        super.loop();
    }

    @Override
    public void stop() {
        super.stop();
    }
}
