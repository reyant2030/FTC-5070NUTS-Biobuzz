package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.algorithm.Foresight;
import com.pedropathing.algorithm.ForesightConfig;
import com.pedropathing.controllers.Controller;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Matrix;
import com.pedropathing.math.Vector2D;
import com.pedropathing.revhub.drivetrains.Mecanum;
import com.pedropathing.revhub.drivetrains.MecanumConfig;
import com.pedropathing.revhub.localizers.Encoder;
import com.pedropathing.revhub.localizers.ThreeWheelConfig;
import com.pedropathing.revhub.localizers.ThreeWheelLocalizer;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Constants {
    public static MecanumConfig drivetrainConfig = new MecanumConfig(c -> {
        c.frontLeftName.set("lf");
        c.frontRightName.set("rf");
        c.backLeftName.set("lr");
        c.backRightName.set("rr");
        c.frontLeftDirection.set(DcMotor.Direction.REVERSE);
        c.frontRightDirection.set(DcMotor.Direction.FORWARD);
        c.backLeftDirection.set(DcMotor.Direction.REVERSE);
        c.backRightDirection.set(DcMotor.Direction.FORWARD);
    });
    public static ThreeWheelConfig localizerConfig = new ThreeWheelConfig(c -> {
        c.leftEncoderName.set("lf");
        c.rightEncoderName.set("rr");
        c.strafeEncoderName.set("lr");
        c.leftPodY.set(4.464750687907767);
        c.rightPodY.set(-5.010547541069389);
        c.strafePodX.set(-3.396822757117706);
        c.forwardTicksToInches.set(0.0029717008392460015);
        c.strafeTicksToInches.set(0.0029871180533947352);
        c.turnTicksToRadians.set(0.0029523954680612864);
        c.leftEncoderDirection.set(Encoder.FORWARD);
        c.rightEncoderDirection.set(Encoder.FORWARD);
        c.strafeEncoderDirection.set(Encoder.FORWARD);
    });
    public static ForesightConfig foresightConfig = new ForesightConfig(
            c -> {
                Controller primaryTranslationalForward = Controller.proportional(0.43258706646425826);
                Controller secondaryTranslationalForward = Controller.proportional(0.15982936211924348);
                Controller primaryTranslationalLateral = Controller.proportional(1.4758354263311022);
                Controller secondaryTranslationalLateral = Controller.proportional(0.545281754980465);

                c.forwardTranslational.set(Controller.piecewise(secondaryTranslationalForward).put(2.5, primaryTranslationalForward));
                c.strafeTranslational.set(Controller.piecewise(secondaryTranslationalLateral).put(2.5, primaryTranslationalLateral));

                c.coast.set(Controller.proportionalFeedforward(0.013749033531401778));
                c.brake.set(Controller.proportionalFeedforward(0.01168667850169151));

                c.headingFeedback.set(Controller.proportional(12.361124594351532 - 9));
                c.headingBrakeCoefficients.set(Vector2D.cartesian(0.05367195473481677, 0.0026659206247869422));

                c.linearBrakeCoefficients.set(Matrix.diag(0.0725639507221204, 0.02964652474716777));
                c.quadraticBrakeCoefficients.set(Matrix.diag(0.0011244114973732555, 0.0019466807800375512));

                c.maxAchievableForwardVelocity.set(76.98016690659877);
                c.maxAchievableStrafeVelocity.set(53.551415939427976);
                c.naturalForwardDeceleration.set(55.9593925670229);
                c.naturalStrafeDeceleration.set(97.68646762271771);
            }
    );
    public static Follower create(HardwareMap h) {
        return new Follower(
                new ThreeWheelLocalizer(h, localizerConfig),
                new Mecanum(h, drivetrainConfig),
                new Foresight(foresightConfig)
        );
    }
}
