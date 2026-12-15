package org.firstinspires.ftc.teamcode.commands;

import com.pedropathing.api.Paths;
import com.pedropathing.ivy.Command;
import com.pedropathing.ivy.behaviors.BlockedBehavior;
import com.pedropathing.ivy.behaviors.ConflictBehavior;
import com.pedropathing.ivy.behaviors.EndCondition;
import com.pedropathing.ivy.behaviors.InterruptedBehavior;
import com.pedropathing.math.Pose;
import com.pedropathing.paths.Path;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.RobotParent;
import org.firstinspires.ftc.teamcode.hardwaresubsystems.DriveTrain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;

public class DriveTo implements Command {
    private final RobotParent robot;
    private Path path;
    private ElapsedTime timer;
    private double timeout;

    private DriveTo(RobotParent robot, Path path, double timeout) {
        this.robot = robot;
        this.path = path;
        this.timeout = timeout;
    }



    /**
     * @param heading1 should be in degrees
     */
    public static DriveTo line(RobotParent robot, double x1, double y1, double heading1, double x2, double y2, double heading2, double timeout) {
        Pose start = DriveTrain.createPose(x1, y1, heading1);
        Pose end = DriveTrain.createPose(x2, y2, heading2);
        Path path  = Paths.line(start, end).linear(start, end);
        return new DriveTo(robot, path, timeout);
    }

    public static DriveTo curve(RobotParent robot, double x1, double y1, double heading1,
                                double xC, double yC, double headingC,
                                double x2, double y2, double heading2,
                                double timeout) {
        Pose start = DriveTrain.createPose(x1, y1, heading1);
        Pose control = DriveTrain.createPose(xC, yC, headingC);
        Pose end = DriveTrain.createPose(x2, y2, heading2);
        Path path  = Paths.curve(start, control, end).linear(start, end);
        return new DriveTo(robot, path, timeout);
    }

    public static DriveTo curve(RobotParent robot, double x1, double y1, double heading1,
                                double[] controlPoints,
                                double x2, double y2, double heading2,
                                double timeout) {
        ArrayList<Pose> points = new ArrayList<Pose>();

        Pose start = DriveTrain.createPose(x1, y1, heading1);
        points.add(start);

        for (int i = 0; i < controlPoints.length/3; i+=3) {
            double x = controlPoints[i];
            double y = controlPoints[i+1];
            double heading = controlPoints[i+2];
            Pose newCont = DriveTrain.createPose(x,y,heading);
            points.add(newCont);
        }

        Pose end = DriveTrain.createPose(x2, y2, heading2);
        points.add(end);
        Path path  = Paths.curve(points.toArray(new Pose[0])).linear(start, end);

        return new DriveTo(robot, path, timeout);
    }

    @Override
    public Set<Object> requirements() {
        return Collections.singleton(robot.drive);
    }

    @Override
    public int priority() {
        return 10;
    }

    @Override
    public InterruptedBehavior interruptedBehavior() {
        return InterruptedBehavior.END;
    }

    @Override
    public ConflictBehavior conflictBehavior() {
        return ConflictBehavior.OVERRIDE;
    }

    @Override
    public BlockedBehavior blockedBehavior() {
        return BlockedBehavior.QUEUE;
    }

    @Override
    public void start() {
        robot.drive.driveToPath(path);
        timer = new ElapsedTime();
    }

    @Override
    public boolean done() {
        // it's done if drive isn't busy (sri's second comment of the season)
        return (!robot.drive.isBusy() || timer.seconds() >= timeout);
    }

    @Override
    public void execute() {
    }

    @Override
    public void end(EndCondition endCondition) {
        // If we were cut short (driver took over, or another command interrupted us)
        // the path may still be running, so stop it.
        if (robot.drive.isBusy()) {
            robot.drive.stop();
        }
    }
}
