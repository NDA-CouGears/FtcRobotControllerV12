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

        if ((config.startPos.equals("AUDIENCE") && !config.blueAlliance) ||
            (config.startPos.equals("SCORING") && config.blueAlliance)) {
            drive.setPos(DriveTrain.createPose(59, 9, 90));
            commands.add(new SetShootSpeed(this, .44));
            commands.add(new Wait(this,2));
            commands.add(new Launch(this, 4));
            /*
            commands.add(intakeOn(this, 0.5, true));
            commands.add(drive.curve(59, 9, 90, 24, 37.07, 90, 9, 9, 90));
            commands.add(new Wait(this, 4));
            commands.add(intakeOff(this));
            commands.add(drive.curve(9, 9, 90, 24, 37, 90, 9, 100, 90));
             */
        }
        else if ((config.startPos.equals("SCORING") && !config.blueAlliance) ||
                (config.startPos.equals("AUDIENCE") && config.blueAlliance)) {
            // JUST TESTING RANDOMLY
            drive.setPos(DriveTrain.createPose(59,133,270));
            commands.add(new WaitForTip(this,!config.blueAlliance, config.startPos.equals("AUDIENCE")));
            commands.add(drive.line(59,133,270,59,123,270));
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
