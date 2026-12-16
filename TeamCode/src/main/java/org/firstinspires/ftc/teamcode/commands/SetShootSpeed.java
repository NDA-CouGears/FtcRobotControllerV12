package org.firstinspires.ftc.teamcode.commands;

import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.behaviors.BlockedBehavior;
import com.pedropathing.ivy.behaviors.ConflictBehavior;
import com.pedropathing.ivy.behaviors.EndCondition;
import com.pedropathing.ivy.behaviors.InterruptedBehavior;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.RobotParent;
import org.firstinspires.ftc.teamcode.hardwaresubsystems.Shoot;

import java.util.Collections;
import java.util.Set;

public class SetShootSpeed implements Command {

    public RobotParent robot;
    public double multiplier;
    public boolean wait;
    private ElapsedTime minTimer;
    private ElapsedTime overshootTimer;

    public SetShootSpeed(RobotParent robot, double multiplier, boolean wait) {
        this.robot = robot;
        this.multiplier = multiplier;
        this.wait = wait;
    }

    public static SetShootSpeed setShootSpeed(RobotParent robot, double multiplier, boolean wait) {
        return new SetShootSpeed(robot, multiplier, wait);
    }

    @Override
    public Set<Object> requirements() {
        return Collections.singleton(robot.shoot);
    }

    @Override
    public int priority() {
        return 0;
    }

    @Override
    public InterruptedBehavior interruptedBehavior() {
        return null;
    }

    @Override
    public ConflictBehavior conflictBehavior() {
        return null;
    }

    @Override
    public BlockedBehavior blockedBehavior() {
        return null;
    }

    @Override
    public void start() {
        robot.shoot.setShooter(multiplier);
        if (wait) minTimer = new ElapsedTime();
    }

    @Override
    public boolean done() {
        if (!wait) return true;
        // wait a minimum of .3 seconds to process and see if it's spun up
        else if (minTimer != null && overshootTimer == null && minTimer.milliseconds()>=300 && (Math.abs(robot.shoot.getSpeed() - Shoot.MAX_SHOOT_SPEED*multiplier)<=20)) {
            overshootTimer = new ElapsedTime();
        }
        // .1 seconds after spin-up, NOW return done if it's at target speed again
        // shoutout Mr. Bianchi and the MVT
        return overshootTimer!=null && overshootTimer.milliseconds()>=100 && (Math.abs(robot.shoot.getSpeed() - Shoot.MAX_SHOOT_SPEED*multiplier)<=20);
    }

    @Override
    public void execute() {

    }

    @Override
    public void end(EndCondition endCondition) {

    }
}
