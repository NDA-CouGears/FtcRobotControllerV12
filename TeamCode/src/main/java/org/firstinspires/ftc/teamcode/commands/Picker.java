package org.firstinspires.ftc.teamcode.commands;

import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.behaviors.BlockedBehavior;
import com.pedropathing.ivy.behaviors.ConflictBehavior;
import com.pedropathing.ivy.behaviors.EndCondition;
import com.pedropathing.ivy.behaviors.InterruptedBehavior;

import org.firstinspires.ftc.teamcode.RobotParent;

import java.util.Collections;
import java.util.Set;

public class Picker implements Command {
    private RobotParent robot;
    private boolean pickerDown;

    public Picker(RobotParent robot, boolean pickerDown){
        this.pickerDown = pickerDown;
        this.robot = robot;
    }

    public static Picker pickerDown(RobotParent robot){
        robot.intake.pickerDown();
        return new Picker(robot, true);
    }

    public static Picker pickerUp(RobotParent robot){
        robot.intake.pickerUp();
        return new Picker(robot, false);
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
        if (pickerDown){
            robot.intake.pickerDown();
        }
        else{
            robot.intake.pickerUp();
        }
    }

    @Override
    public boolean done() {
        return false;
    }

    @Override
    public void execute() {

    }

    @Override
    public void end(EndCondition endCondition) {

    }
}
