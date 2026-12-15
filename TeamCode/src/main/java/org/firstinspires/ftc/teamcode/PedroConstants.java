package org.firstinspires.ftc.teamcode;

import com.pedropathing.algorithm.Foresight;
import com.pedropathing.algorithm.ForesightConfig;
import com.pedropathing.controllers.Controller;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Matrix;
import com.pedropathing.math.Vector2D;
import com.pedropathing.revhub.drivetrains.Mecanum;
import com.pedropathing.revhub.drivetrains.MecanumConfig;
import com.pedropathing.revhub.localizers.PinpointConfig;
import com.pedropathing.revhub.localizers.PinpointLocalizer;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;

public class PedroConstants {

    public static MecanumConfig drivetrainConfig = new MecanumConfig(c -> {
        c.frontLeftName.set("lf_drive");
        c.frontRightName.set("rf_drive");
        c.backLeftName.set("lb_drive");
        c.backRightName.set("rb_drive");
        c.frontLeftDirection.set(DcMotorSimple.Direction.FORWARD);
        c.frontRightDirection.set(DcMotorSimple.Direction.REVERSE);
        c.backLeftDirection.set(DcMotorSimple.Direction.FORWARD);
        c.backRightDirection.set(DcMotorSimple.Direction.REVERSE);
    });

    public static PinpointConfig localizerConfig = new PinpointConfig(c -> {
        c.name.set("odo");
        c.podType.set(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_4_BAR_POD);
        c.xPodOffset.set(7.0022985503429505);
        c.yPodOffset.set(-2.0812156256728285);
        c.xPodDirection.set(GoBildaPinpointDriver.EncoderDirection.FORWARD);
        c.yPodDirection.set(GoBildaPinpointDriver.EncoderDirection.FORWARD);
        c.globalDistanceUnit.set(DistanceUnit.INCH);
        c.offsetUnits.set(DistanceUnit.INCH);
    });
    
    public static ForesightConfig foresightConfig = new ForesightConfig(
            c -> {
                Controller primaryTranslationalForward = Controller.proportional(0.2798872849362662);
                Controller secondaryTranslationalForward = Controller.proportional(0.10341087305795918);
                Controller primaryTranslationalLateral = Controller.proportional(0.25974267809626417);
                Controller secondaryTranslationalLateral = Controller.proportional(0.09596797910438672);

                c.forwardTranslational.set(Controller.piecewise(secondaryTranslationalForward).put(2.5, primaryTranslationalForward));
                c.strafeTranslational.set(Controller.piecewise(secondaryTranslationalLateral).put(2.5, primaryTranslationalLateral));

                c.coast.set(Controller.proportionalFeedforward(0.016478405486530165));
                c.brake.set(Controller.proportionalFeedforward(0.01400664466355064));

                c.headingConstraint.set(0.007);
                c.headingFeedback.set(Controller.proportional(4.7057475740170585));
                c.headingBrakeCoefficients.set(Vector2D.cartesian(0.04468290697126152, 0.008304159988827874));

                c.linearBrakeCoefficients.set(Matrix.diag(0.06124943029928426, 0.07097751135624128));
                c.quadraticBrakeCoefficients.set(Matrix.diag(0.001343407878938757, 0.001242294625290794));

                c.maxAchievableForwardVelocity.set(63.431500261988994);
                c.maxAchievableStrafeVelocity.set(52.207471888687095);
                c.naturalForwardDeceleration.set(32.50459264390932);
                c.naturalStrafeDeceleration.set(58.66255034446816);
                c.timeoutConstraint.set(100.);
            }
    );

    public static Follower create(HardwareMap h) {
        return new Follower(
                new PinpointLocalizer(h, localizerConfig),
                new Mecanum(h, drivetrainConfig),
                new Foresight(foresightConfig)
        );
    }

}