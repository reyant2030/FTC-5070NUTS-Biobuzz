package org.firstinspires.ftc.teamcode.pedro.AutonomousOpModes;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import com.pedropathing.follower.Follower;

import org.firstinspires.ftc.teamcode.AutonomousOpModes.StorageVariables;
import org.firstinspires.ftc.teamcode.Mechanisms.FlowerRamp;
import org.firstinspires.ftc.teamcode.Mechanisms.IntakeTransfer;
import org.firstinspires.ftc.teamcode.Mechanisms.AdjustableHood;
import org.firstinspires.ftc.teamcode.Mechanisms.TransferStopper;
import org.firstinspires.ftc.teamcode.Mechanisms.Outtake;

import org.firstinspires.ftc.teamcode.pedro.Constants;

import com.pedropathing.api.PoseFactory;
import com.pedropathing.math.Pose;

import static com.pedropathing.api.Paths.*;
import com.pedropathing.paths.Path;

import com.pedropathing.ivy.Scheduler;

import static com.pedropathing.ivy.Scheduler.schedule;
import static com.pedropathing.ivy.groups.Groups.parallel;
import static com.pedropathing.ivy.pedro.PedroCommands.follow;

import com.pedropathing.ivy.Command;
import static com.pedropathing.ivy.commands.Commands.*;
import static com.pedropathing.ivy.groups.Groups.sequential;

@Autonomous(name = "TwoTipAuto")
public class TwoTipAuto extends OpMode {
    private Follower follower;

    private final PoseFactory poseFactory = PoseFactory.degrees();
    private final Pose start = poseFactory.of(58.5, 8, 270);
    private final Pose point1 = poseFactory.of(58.5, 10.5, 270);
    private final Pose point2Start = poseFactory.of(58.5, 9, 270);
    private final Pose point2 = poseFactory.of(22, 49, 180);
    private final Pose point3 = poseFactory.of(10, 49, 180);
    private final Pose point4 = poseFactory.of(18, 49, 180);
    private final Pose point5Start = poseFactory.of(18, 49, 180);
    private final Pose point5 = poseFactory.of(33, 127, 90);
    private final Pose point6 = poseFactory.of(48.5, 132, 90);

    public Path path1() {
        return line(start, point1).constant(point1);
    }
    public Path path2() {
        return line(point2Start, point2).linear(point2Start, point2);
    }
    public Path path3() {
        return line(point2, point3).constant(point3);
    }
    public Path path4() {
        return line(point3, point4).constant(point4);
    }
    public Path path5() {
        return line(point5Start, point5).linear(point5Start, point5);
    }
    public Path path6() {
        return line(point5, point6).constant(point6);
    }

    FlowerRamp flowerRamp = new FlowerRamp();
    IntakeTransfer intakeTransfer = new IntakeTransfer();
    TransferStopper transferStopper = new TransferStopper();
    AdjustableHood adjustableHood = new AdjustableHood();
    Outtake outtake = new Outtake();

    public Command backHood = instant(() -> adjustableHood.setPosition(0.95));
    public Command rampDown = instant(() -> flowerRamp.setPosition(0.43));
    public Command rampDownMore = instant(() -> flowerRamp.setPosition(0.45));
    public Command rampUp = instant(() -> flowerRamp.setPosition(0));
    public Command intakeOn = instant(() -> intakeTransfer.setTransferVelocity(2788));
    public Command intakeOff = instant(() -> intakeTransfer.setTransferVelocity(0));
    public Command backOuttakeOn = instant(() -> outtake.setOuttakesVelocity(940));
    public Command outtakeOff = instant(() -> outtake.setOuttakesVelocity(0));
    public Command openTS = instant(() -> transferStopper.setPosition(0.5));
    public Command closeTS = instant(() -> transferStopper.setPosition(0.25));

    private Command autoRoutine() {
        return sequential(
                parallel(backOuttakeOn, openTS, backHood),
                follow(follower, path1()),
                waitMs(1500),
                intakeOn,
                waitMs(1500),
                parallel(outtakeOff, closeTS, intakeOff),
                follow(follower, path2()),
                parallel(rampDown, intakeOn),
                waitMs(1000),
                follow(follower, path3()),
                waitMs(2000),
                follow(follower, path4()),
                waitMs(2000),
                follow(follower, path3()),
                waitMs(2000),
                follow(follower, path4()),
                parallel(intakeOff, rampUp),
                waitMs(1),
                parallel(backOuttakeOn, openTS),
                follow(follower, path5()),
                waitMs(1000),
                follow(follower, path6()),
                intakeOn,
                waitMs(1500)
        );
    }

    @Override
    public void init() {
        flowerRamp.initFlowerRamp(hardwareMap);
        intakeTransfer.initTransfer(hardwareMap);
        adjustableHood.initHoodServo(hardwareMap);
        transferStopper.initTransferStopper(hardwareMap);
        outtake.initOuttake(hardwareMap);

        Scheduler.reset();

        follower = Constants.create(hardwareMap);
        follower.setPose(start);
        follower.update();
    }

    @Override
    public void start() {
        schedule(autoRoutine());
    }

    @Override
    public void loop() {
        follower.update();
        Scheduler.execute();
    }


    @Override
    public void stop() {
        StorageVariables.setPose(follower);
    }

}