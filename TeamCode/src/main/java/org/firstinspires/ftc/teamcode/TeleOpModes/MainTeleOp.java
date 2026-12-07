package org.firstinspires.ftc.teamcode.TeleOpModes;
import com.pedropathing.follower.Follower;
import com.qualcomm.hardware.rev.RevHubOrientationOnRobot;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.IMU;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.teamcode.AutonomousOpModes.StorageVariables;
import org.firstinspires.ftc.teamcode.Mechanisms.AdjustableHood;
import org.firstinspires.ftc.teamcode.Mechanisms.FlowerRamp;
import org.firstinspires.ftc.teamcode.Mechanisms.Goal;
import org.firstinspires.ftc.teamcode.Mechanisms.IntakeTransfer;
import org.firstinspires.ftc.teamcode.Mechanisms.TransferStopper;
import org.firstinspires.ftc.teamcode.Mechanisms.Outtake;

@TeleOp(name = "MainTeleOp")
public class MainTeleOp extends OpMode {
    FlowerRamp flowerRamp = new FlowerRamp();
    IntakeTransfer intakeTransfer = new IntakeTransfer();
    TransferStopper transferStopper = new TransferStopper();
    Outtake outtake = new Outtake();
    AdjustableHood adjustableHood = new AdjustableHood();

    public static Follower follower;

    private DcMotor frontLeftMotor, backLeftMotor, frontRightMotor, backRightMotor;
    private IMU imu;

    @Override
    public void init() {
        imu = hardwareMap.get(IMU.class, "imu");
        IMU.Parameters parameters = new IMU.Parameters(
                new RevHubOrientationOnRobot(
                        RevHubOrientationOnRobot.LogoFacingDirection.BACKWARD,
                        RevHubOrientationOnRobot.UsbFacingDirection.LEFT
                )
        );
        imu.initialize(parameters);

        frontLeftMotor = hardwareMap.get(DcMotor.class, "lf");
        backLeftMotor = hardwareMap.get(DcMotor.class, "lr");
        frontRightMotor = hardwareMap.get(DcMotor.class, "rf");
        backRightMotor = hardwareMap.get(DcMotor.class, "rr");

        frontLeftMotor.setDirection(DcMotor.Direction.REVERSE);
        backLeftMotor.setDirection(DcMotor.Direction.REVERSE);
        frontRightMotor.setDirection(DcMotor.Direction.REVERSE);
        backRightMotor.setDirection(DcMotorSimple.Direction.FORWARD);

        frontLeftMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        backLeftMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        frontRightMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        backRightMotor.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        frontLeftMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        backLeftMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        frontRightMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        backRightMotor.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        flowerRamp.initFlowerRamp(hardwareMap);
        intakeTransfer.initTransfer(hardwareMap);
        transferStopper.initTransferStopper(hardwareMap);
        outtake.initOuttake(hardwareMap);
        adjustableHood.initHoodServo(hardwareMap);

        //Follower init
        follower.setPose(StorageVariables.getPose().pose());
        follower.update();
    }

    @Override
    public void loop() {
        double y = -gamepad1.left_stick_y;
        double x = gamepad1.left_stick_x;
        double rx;
        double kP = 1.0;

        if (gamepad1.left_bumper) {
            double error = Goal.AngleError(follower.pose().x(), follower.pose().y(), follower.pose().heading(), true);
            double power = kP * error;

            if (power > 1.0) {
                power = 1.0;
            } else if (power < 0.0) {
                power = 0.0;
            }

            rx = power;
        } else {
            rx = gamepad1.right_stick_x;
        }

        if (gamepad1.back) {
            imu.resetYaw();
        }

        double botHeading = imu.getRobotYawPitchRollAngles().getYaw(AngleUnit.RADIANS);

        double rotX = x * Math.cos(-botHeading) - y * Math.sin(-botHeading);
        double rotY = x * Math.sin(-botHeading) + y * Math.cos(-botHeading);

        rotX = rotX * 1.1;

        double denominator = Math.max(Math.abs(rotY) + Math.abs(rotX) + Math.abs(rx), 1);
        double frontLeftPower = (rotY + rotX + rx) / denominator;
        double backLeftPower = (rotY - rotX + rx) / denominator;
        double frontRightPower = (rotY - rotX - rx) / denominator;
        double backRightPower = (rotY + rotX - rx) / denominator;

        frontLeftMotor.setPower(frontLeftPower);
        backLeftMotor.setPower(backLeftPower);
        frontRightMotor.setPower(frontRightPower);
        backRightMotor.setPower(backRightPower);

        if (gamepad1.a) {
            flowerRamp.setPosition(0.45);
        }
        else {
            flowerRamp.setPosition(0);
        }

        if (gamepad1.right_bumper) {
            intakeTransfer.setTransferVelocity(2788);
        }
        else if (gamepad1.right_trigger > 0) {
            intakeTransfer.setTransferVelocity(-2788);
        }
        else if (gamepad2.a) {
            intakeTransfer.setTransferVelocity(2788);
        }
        else {
            intakeTransfer.setTransferVelocity(0);
        }

        if (gamepad2.x) {
            transferStopper.setPosition(0.5);
        }
        else {
            transferStopper.setPosition(0.25);
        }

        if (gamepad2.left_bumper) {
            outtake.setOuttakesVelocity(1020);
            adjustableHood.setPosition(0.95);
        }
        else if (gamepad2.right_bumper) {
            outtake.setOuttakesVelocity(950);
            adjustableHood.setPosition(0.7);
        }
        else {
            outtake.setOuttakesVelocity(0);
            adjustableHood.setPosition(0.7);
        }

        telemetry.addData("RPM", outtake.getRPM());
        follower.update();
    }
}
