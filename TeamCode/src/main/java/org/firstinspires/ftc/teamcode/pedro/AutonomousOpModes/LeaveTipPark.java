package org.firstinspires.ftc.teamcode.pedro.AutonomousOpModes;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import com.pedropathing.follower.Follower;

import org.firstinspires.ftc.teamcode.Mechanisms.IntakeTransfer;
import org.firstinspires.ftc.teamcode.Mechanisms.Outtake;
import org.firstinspires.ftc.teamcode.Mechanisms.TransferStopper;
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

@Autonomous(name = "LeaveTipPark")
public class LeaveTipPark extends OpMode {
    private Follower follower;

    private final PoseFactory poseFactory = PoseFactory.degrees();
    private final Pose startPose = poseFactory.of(58.9, 8, 270);
    private final Pose shoot = poseFactory.of(58.9, 12, 270);
    private final Pose pause = poseFactory.of(18, 12, 0);
    private final Pose pauseToPark = poseFactory.of(28.58, 105.22, 0);

    private Path startToScore() {
        return line(startPose, shoot).linear(startPose, shoot);
    }
    private Path shootToPause() {
        return line(shoot, pause).linear(shoot, pause);
    }
    private Path pauseToPark() {
        return line(pause, pauseToPark).linear(pause, pauseToPark);
    }

    IntakeTransfer intakeTransfer = new IntakeTransfer();
    TransferStopper transferStopper = new TransferStopper();
    Outtake outtake = new Outtake();

    public Command intakeOn = instant(() -> intakeTransfer.setTransferVelocity(2788));
    public Command useTS = instant(() -> transferStopper.setPosition(0));
    public Command shooterOn = instant(() -> outtake.setOuttakeVelocity(1477));
    public Command shooter2On = instant(() -> outtake.setOuttakeVelocity2(1477));
    public Command intakeOff = instant(() -> intakeTransfer.setTransferVelocity(0));
    public Command stopTS = instant(() -> transferStopper.setPosition(0.25));
    public Command shooterOff = instant(() -> outtake.setOuttakeVelocity(0));
    public Command shooter2Off = instant(() -> outtake.setOuttakeVelocity2(0));

    private Command autoRoutine() {
        return sequential(
                follow(follower, startToScore()),
                parallel(shooterOn, shooter2On, useTS),
                waitMs(3000),
                intakeOn,
                waitMs(1000),
                follow(follower, shootToPause()),
                follow(follower, pauseToPark()),
                intakeOff,
                stopTS,
                shooterOff,
                shooter2Off
        );
    }

    @Override
    public void init() {
        intakeTransfer.initTransfer(hardwareMap);
        transferStopper.initTransferStopper(hardwareMap);
        outtake.initOuttake(hardwareMap);
        outtake.initOuttake2(hardwareMap);

        Scheduler.reset();

        follower = Constants.create(hardwareMap);
        follower.setPose(startPose);
        follower.update();
    }

    @Override
    public void start() {
        schedule(autoRoutine());
        stop();
    }

    @Override
    public void loop() {
        follower.update();
        Scheduler.execute();
    }
}