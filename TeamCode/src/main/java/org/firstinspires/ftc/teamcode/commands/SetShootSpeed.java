package org.firstinspires.ftc.teamcode.commands;

import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.behaviors.BlockedBehavior;
import com.pedropathing.ivy.behaviors.ConflictBehavior;
import com.pedropathing.ivy.behaviors.EndCondition;
import com.pedropathing.ivy.behaviors.InterruptedBehavior;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.Autonomous;
import org.firstinspires.ftc.teamcode.RobotParent;
import org.firstinspires.ftc.teamcode.hardwaresubsystems.Shoot;

import java.util.Collections;
import java.util.Set;

public class SetShootSpeed implements Command {

    public RobotParent robot;
    public double multiplier;
    public boolean wait;
    private ElapsedTime timer;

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
        return Collections.emptySet();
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
        if (wait) timer = new ElapsedTime();
    }

    @Override
    public boolean done() {
        return !wait || ((timer.milliseconds() >= 300) && (robot.shoot.getSpeed() >= Shoot.MAX_SHOOT_SPEED*multiplier));
    }

    @Override
    public void execute() {

    }

    @Override
    public void end(EndCondition endCondition) {

    }
}
