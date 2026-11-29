package org.firstinspires.ftc.teamcode;

import static com.pedropathing.ivy.groups.Groups.sequential;

import static org.firstinspires.ftc.teamcode.commands.ControlIntake.intakeOff;
import static org.firstinspires.ftc.teamcode.commands.ControlIntake.intakeOn;

import com.pedropathing.ivy.Scheduler;

import org.firstinspires.ftc.teamcode.commands.ControlIntake;
import org.firstinspires.ftc.teamcode.commands.SetShootSpeed;
import org.firstinspires.ftc.teamcode.commands.Launch;
import org.firstinspires.ftc.teamcode.commands.Wait;
import org.firstinspires.ftc.teamcode.hardwaresubsystems.DriveTrain;

@com.qualcomm.robotcore.eventloop.opmode.Autonomous(name = "auto")
public class Autonomous extends RobotParent{

    @Override
    public void init() {
        super.init();
    }

    @Override
    public void start() {
        super.start();
        drive.mirror();
        drive.setPos(DriveTrain.createPose(56,8.5,90));
        //ATTENTION
        //FORWARD IS THE DIRECTION OF THE INTAKE
        //path 1
        //shoot and park
        /*
        Scheduler.schedule(
                sequential(
                        // shoot UNTESTED !!!!!!!!!!!!!!!
                        new SetShootSpeed(this,.5),
                        new Launch(this,4),
                        // park
                        drive.curve(56,8.5,-90,24,37,-90,9,100,-90)
                ));

         */

        //path 2
        //shoot, pickup line, park
        Scheduler.schedule(
                sequential(
                        new SetShootSpeed(this,.5),
                        new Launch(this,4),
                        intakeOn(this, 0.5, true),
                        drive.curve(56, 8.5, -90, 24, 37.07, -90, 9, 9, -90),
                        new Wait(this, 4),
                        intakeOff(this),

                        
                        drive.curve(9,9,-90,24,37,-90,9,100,-90)
                ));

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
