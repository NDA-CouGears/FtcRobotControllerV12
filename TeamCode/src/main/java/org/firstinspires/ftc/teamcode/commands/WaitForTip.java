package org.firstinspires.ftc.teamcode.commands;

import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.behaviors.BlockedBehavior;
import com.pedropathing.ivy.behaviors.ConflictBehavior;
import com.pedropathing.ivy.behaviors.EndCondition;
import com.pedropathing.ivy.behaviors.InterruptedBehavior;

import org.firstinspires.ftc.teamcode.RobotParent;

import java.util.Collections;
import java.util.Set;

public class WaitForTip implements Command {
    private RobotParent robot;
    private boolean red;
    private boolean audience;

    public WaitForTip(RobotParent robot, boolean red, boolean audience) {
        this.robot = robot;
        this.red = red;
        this.audience = audience;
    }

    @Override
    public Set<Object> requirements() {
        return Collections.singleton(robot.vision);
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

    }

    @Override
    public boolean done() {
        return robot.vision.isHiveUp(red, audience);
    }

    @Override
    public void execute() {

    }

    @Override
    public void end(EndCondition endCondition) {

    }
}