package org.firstinspires.ftc.teamcode.hardwaresubsystems;

import static org.firstinspires.ftc.robotcore.external.BlocksOpModeCompanion.hardwareMap;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.util.Range;

import org.firstinspires.ftc.teamcode.RobotParent;
import org.firstinspires.ftc.teamcode.commands.ControlIntake;
import org.firstinspires.ftc.teamcode.hardwaresubsystems.HardwareSubsystem;

public class Intake extends HardwareSubsystem {
    private Servo picker = null;
    private DcMotorEx intakeSpinny = null;

    // target RPM * ticks per revolution / 60 (ticks per minute / 60 = ticks per second)
    private final int INTAKE_SPEED = 6000*28/60; //don't know rpm's from this
    private final double PICKER_UP = .92;
    private final double PICKER_DOWN = .375;
    

    @Override
    public void init(RobotParent robotParent) {
        super.init(robotParent);
        intakeSpinny = robot.hardwareMap.get(DcMotorEx.class, "intake spinny");
        intakeSpinny.setDirection(DcMotor.Direction.REVERSE);
        picker = robot.hardwareMap.get(Servo.class, "picker");
        pickerUp();
    }

    public void pickerUp() {
        picker.setPosition(PICKER_UP);
    }

    public void pickerDown() { picker.setPosition(PICKER_DOWN);
    }

    public boolean isPickerDown() {
        return (picker.getPosition() == PICKER_DOWN);
    }

    public void setIntakeSpeed(double speed) {
        speed = Range.clip(speed,-1,1);
        intakeSpinny.setVelocity(speed * INTAKE_SPEED);
    }

    public ControlIntake intakeOn(double speed, boolean forward) {
        return ControlIntake.intakeOn(robot,speed,forward);
    }

    public void intakeOn(boolean forward) {
        if (forward){
            setIntakeSpeed(0.75);
        }
        else{
            setIntakeSpeed(-0.75);
        }
    }


    public ControlIntake intakeOff() {
        return ControlIntake.intakeOff(robot);
    }

    public void setIntakeOff(){
        setIntakeSpeed(0);
    }

    public double getIntakeSpeed() {
        return intakeSpinny.getVelocity();
    }

    @Override
    public void loop() {

    }

    @Override
    public void end() {

    }

}