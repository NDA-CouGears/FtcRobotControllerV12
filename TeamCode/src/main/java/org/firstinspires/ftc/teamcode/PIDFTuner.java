package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.PIDFCoefficients;
import com.qualcomm.robotcore.hardware.Servo;

import java.util.Locale;

@TeleOp(name = "PIDF Tuner", group = "test")
public class PIDFTuner extends OpMode {
    private DcMotorEx shooter = null;
    private Servo kicker = null;

    public double p = 0;
    public double i = 0;
    public double d = 0;
    public double f = 0;

    double[] deltas = {10, 1, .1, .01, .001};
    int curDelta = 0;

    private static final double maxSpeed = 6000*28/60;
    double [] speeds = {0.0d, maxSpeed*.44, maxSpeed*.6, maxSpeed*.44};
    int curSpeed = 0;

    @Override
    public void init() {
        shooter = hardwareMap.get(DcMotorEx.class, "shoot");
        shooter.setDirection(DcMotor.Direction.REVERSE);
        kicker = hardwareMap.get(Servo.class, "kicker");
        kicker.setPosition(0);

        PIDFCoefficients coefficients = shooter.getPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER);
        p = coefficients.p;
        i = coefficients.i;
        d = coefficients.d;
        f = coefficients.f;
    }

    @Override
    public void loop() {
        // use bumpers to push balls into shooter
        if (gamepad1.leftBumperWasPressed()) kicker.setPosition(.5);
        if (gamepad1.rightBumperWasPressed()) kicker.setPosition(0);

        // If b is pressed cycle through available speeds
        if (gamepad1.bWasPressed()) {
            curSpeed++;
            curSpeed = curSpeed%speeds.length;
        }

        // If y is pressed cycle through available deltas
        if (gamepad1.yWasPressed()) {
            curDelta++;
            curDelta = curDelta%deltas.length;
        }

        // Use dpad up and down to adjust the p value
        if (gamepad1.dpadUpWasPressed()) {
            p += deltas[curDelta];
        }
        else if (gamepad1.dpadDownWasPressed()) {
            p -= deltas[curDelta];
        }

        // Use dpad left/right to adjust f value
        if (gamepad1.dpadRightWasPressed()) {
            f += deltas[curDelta];
        }
        else if (gamepad1.dpadLeftWasPressed()) {
            f -= deltas[curDelta];
        }

        // Update the coefficients
        PIDFCoefficients coefficients = new PIDFCoefficients(p, i, d, f);
        shooter.setPIDFCoefficients(DcMotor.RunMode.RUN_USING_ENCODER, coefficients);

        // Set the current target speed
        shooter.setVelocity(speeds[curSpeed]);

        double readV = shooter.getVelocity();
        telemetry.addLine(String.format(Locale.US, "P: %.2f I:%.2f D:%.2f F:%.2f", p,i,d,f));
        telemetry.addLine(String.format(Locale.US, "Target Speed: %.2f", speeds[curSpeed]));
        telemetry.addLine(String.format(Locale.US, "Actual Speed: %.2f", readV));
        telemetry.addLine(String.format(Locale.US, "Error Speed: %.2f", (speeds[curSpeed]-readV)));
        telemetry.addLine(String.format(Locale.US, "Delta: %f", deltas[curDelta]));
        telemetry.addLine("left bumper to raise kicker, right bumper to lower");
        telemetry.addLine("b = cycle speed 0->low->high->low->0");
        telemetry.addLine("y = cycle increment 10->1->.1->.01->.001");
        telemetry.addLine("dpad up/down = adjust P");
        telemetry.addLine("dpad left/right = adjust F");
    }
}
