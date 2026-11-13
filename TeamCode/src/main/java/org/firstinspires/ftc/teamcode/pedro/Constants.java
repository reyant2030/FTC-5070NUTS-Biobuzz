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
    public static Follower create(HardwareMap hwMap) {
        return new Follower (
                new ThreeWheelLocalizer(hwMap, localizerConfig),
                new Mecanum(hwMap, drivetrainConfig),
                new Foresight(foresightConfig)
        );
    }

    public static MecanumConfig drivetrainConfig = new MecanumConfig(c -> {
        c.frontLeftName.set("lf");
        c.frontRightName.set("rf");
        c.backLeftName.set("lr");
        c.backRightName.set("rr");
        c.frontLeftDirection.set(DcMotor.Direction.REVERSE);
        c.frontRightDirection.set(DcMotor.Direction.REVERSE);
        c.backLeftDirection.set(DcMotor.Direction.REVERSE);
        c.backRightDirection.set(DcMotor.Direction.FORWARD);
    });

    public static ThreeWheelConfig localizerConfig = new ThreeWheelConfig(c -> {
        c.leftEncoderName.set("lf");
        c.rightEncoderName.set("rr");
        c.strafeEncoderName.set("lr");
        c.leftPodY.set(5.082616140390446);
        c.rightPodY.set(-4.708388956499954);
        c.strafePodX.set(-3.13254066173677);
        c.forwardTicksToInches.set(0.0029991565604183903);
        c.strafeTicksToInches.set(0.0035195776506819184);
        c.turnTicksToRadians.set(0.002991572620467891);
        c.leftEncoderDirection.set(Encoder.FORWARD);
        c.rightEncoderDirection.set(Encoder.FORWARD);
        c.strafeEncoderDirection.set(Encoder.FORWARD);
    });

    public static ForesightConfig foresightConfig = new ForesightConfig(
            c -> {
                Controller primaryTranslationalForward = Controller.proportional(0.3841781961890339 * 0.5);
                Controller secondaryTranslationalForward = Controller.proportional(0.14194357806138475 * 0.5);
                Controller primaryTranslationalLateral = Controller.proportional(1.160634451390334 * 0.5);
                Controller secondaryTranslationalLateral = Controller.proportional(0.42882341706501764 * 0.5);

                c.forwardTranslational.set(Controller.piecewise(secondaryTranslationalForward).put(2.5, primaryTranslationalForward));
                c.strafeTranslational.set(Controller.piecewise(secondaryTranslationalLateral).put(2.5, primaryTranslationalLateral));

                c.coast.set(Controller.proportionalFeedforward(0.012710437963663728));
                c.brake.set(Controller.proportionalFeedforward(0.01080387226911417));

                c.headingFeedback.set(Controller.proportional(21.392792508383078 - 18));
                c.headingBrakeCoefficients.set(Vector2D.cartesian(0.054020831426662475, 0.003686186675048259));

                c.linearBrakeCoefficients.set(Matrix.diag(0.044620751110780434, 0.0541852278290062));
                c.quadraticBrakeCoefficients.set(Matrix.diag(0.00192299609612903, 8.310610780518285E-4));

                c.maxAchievableForwardVelocity.set(66.93157586678456);
                c.maxAchievableStrafeVelocity.set(62.74022377030802);
                c.naturalForwardDeceleration.set(44.88521739705584);
                c.naturalStrafeDeceleration.set(56.21753562287483);
            }
    );
}
