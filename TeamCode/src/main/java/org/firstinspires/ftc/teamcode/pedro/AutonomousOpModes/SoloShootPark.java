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

@Autonomous(name = "SoloShootPark")
public class SoloShootPark extends OpMode {
    private Follower follower;

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(30, 138.5, 90);
    private final Pose point1 = poseFactory.of(30, 132.5, 125);
    private final Pose point2Start = poseFactory.of(30, 132.5, 125);
    private final Pose point2 = poseFactory.of(8.75, 105.75, 0);

    public Path path1() {
        return line(start, point1).linear(start, point1);
    }
    // Path 2 has no control points in the planner, so it is a straight line
    public Path path2() {
        return line(point2Start, point2).linear(point2Start, point2);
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
    public Command backOuttakeOn = instant(() -> outtake.setOuttakesVelocity(1015));
    public Command outtakeOff = instant(() -> outtake.setOuttakesVelocity(0));
    public Command openTS = instant(() -> transferStopper.setPosition(0.5));
    public Command closeTS = instant(() -> transferStopper.setPosition(0.25));

    private Command autoRoutine() {
        return sequential(
                // Preload: shooter on + stopper open while moving, intake on when stopped

                waitMs(5000),
                parallel(backOuttakeOn, openTS, backHood),

                follow(follower, path1()),
                waitMs(500),
                intakeOn,
                waitMs(1500),
                parallel(outtakeOff, closeTS, intakeOff),

                // Park
                follow(follower, path2())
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