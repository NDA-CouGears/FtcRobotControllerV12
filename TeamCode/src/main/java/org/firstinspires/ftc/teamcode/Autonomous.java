package org.firstinspires.ftc.teamcode;

import static com.pedropathing.ivy.groups.Groups.sequential;

import static org.firstinspires.ftc.teamcode.commands.ControlIntake.intakeOff;
import static org.firstinspires.ftc.teamcode.commands.ControlIntake.intakeOn;

import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.Scheduler;

import org.firstinspires.ftc.teamcode.commands.ControlIntake;
import org.firstinspires.ftc.teamcode.commands.SetShootSpeed;
import org.firstinspires.ftc.teamcode.commands.Launch;
import org.firstinspires.ftc.teamcode.commands.Wait;
import org.firstinspires.ftc.teamcode.commands.WaitForTip;
import org.firstinspires.ftc.teamcode.hardwaresubsystems.DriveTrain;

import java.util.ArrayList;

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

        if ((config.startPos.equals("AUDIENCE") && !config.blueAlliance) ||
            (config.startPos.equals("SCORING") && config.blueAlliance)) {
            drive.setPos(DriveTrain.createPose(57, 9, 270));
            commands.add(new SetShootSpeed(this, .44, true));
            //commands.add(new Wait(this,2)); // make a wait for shoot speed
            commands.add(new Launch(this, 4));
            commands.add(intakeOn(this, 0.5, true));
            commands.add(drive.curve(57, 9, 270, 27, 37.07, 270, 11, 11.5, 270,1));
            commands.add(new Wait(this, 4));
            commands.add(intakeOff(this));
            commands.add(drive.curve(11,11.5,270,24,96,0,57,132.5,90,2));
            commands.add(new SetShootSpeed(this, .44, true));
            //commands.add(new Wait(this,2));
            commands.add(new Launch(this, 4));
            commands.add(drive.line(57, 132.5, 90, 12, 95, 270,2));
            commands.add(new SetShootSpeed(this,0, false));
        }
        else if ((config.startPos.equals("SCORING") && !config.blueAlliance) ||
                (config.startPos.equals("AUDIENCE") && config.blueAlliance)) {
            // JUST TESTING RANDOMLY
            drive.setPos(DriveTrain.createPose(59,133,90));
            commands.add(new Wait(this,5));
            commands.add(drive.line(59,133,90,59,120,90,2));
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
