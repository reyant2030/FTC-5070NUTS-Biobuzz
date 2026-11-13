package org.firstinspires.ftc.teamcode.TeleOpModes;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Mechanisms.AdjustableHood;
import org.firstinspires.ftc.teamcode.Mechanisms.Depollenator;
import org.firstinspires.ftc.teamcode.Mechanisms.Drivetrain;
import org.firstinspires.ftc.teamcode.Mechanisms.IntakeTransfer;
import org.firstinspires.ftc.teamcode.Mechanisms.TransferStopper;
import org.firstinspires.ftc.teamcode.Mechanisms.Outtake;

@TeleOp(name = "MainTeleOp")
public class MainTeleOp extends OpMode {
    Drivetrain drivetrain = new Drivetrain();
    double forward, strafe, rotate;
    Depollenator depollenator = new Depollenator();
    IntakeTransfer intakeTransfer = new IntakeTransfer();
    TransferStopper transferStopper = new TransferStopper();
    Outtake outtake = new Outtake();
    AdjustableHood adjustableHood = new AdjustableHood();


    @Override
    public void init() {
        drivetrain.initDrivetrain(hardwareMap);
        depollenator.initDepollenator(hardwareMap);
        intakeTransfer.initTransfer(hardwareMap);
        transferStopper.initTransferStopper(hardwareMap);
        outtake.initOuttake(hardwareMap);
        outtake.initOuttake2(hardwareMap);
        adjustableHood.initHoodServo(hardwareMap);
    }

    @Override
    public void loop() {
        forward = -gamepad1.left_stick_y;
        strafe = gamepad1.left_stick_x;
        rotate = gamepad1.right_stick_x;
        drivetrain.drive(forward, strafe, rotate);

        if (gamepad1.right_bumper) {
            intakeTransfer.setTransferVelocity(2788);
        }
        else if (gamepad2.a) {
            intakeTransfer.setTransferVelocity(2788);
        }
        else if (gamepad1.right_trigger > 0) {
            intakeTransfer.setTransferVelocity(-2788);
        }
        else {
            intakeTransfer.setTransferVelocity(0);
        }

        if (gamepad1.a) {
            depollenator.setPosition(0.995);
        }
        else {
            depollenator.setPosition(0.4);
        }

        if (gamepad2.x) {
            transferStopper.setPosition(0);
        }
        else {
            transferStopper.setPosition(0.25);
        }

        if (gamepad2.left_bumper) {
            outtake.setOuttakeVelocity(1470);
            outtake.setOuttakeVelocity2(1470);
        }
        else if (gamepad2.right_bumper){
            outtake.setOuttakeVelocity(1400);
            outtake.setOuttakeVelocity2(1400);
        }
        else if (gamepad2.right_trigger > 0) {
            outtake.setOuttakeVelocity(1600);
            outtake.setOuttakeVelocity2(1600);
        }
        else if (gamepad2.left_trigger > 0) {
            outtake.setOuttakeVelocity(1800);
            outtake.setOuttakeVelocity2(1800);
        }
        else {
            outtake.setOuttakeVelocity(0);
            outtake.setOuttakeVelocity2(0);
        }

        if (gamepad2.dpad_up) {
            adjustableHood.setPostion(0.5);
        }
        else {
            adjustableHood.setPostion(0);
        }

        telemetry.addData("RPM", outtake.getRPM());
    }
}
