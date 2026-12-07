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

@Autonomous(name = "SoloTwoTipFarPark")
public class SoloTwoTipFarPark extends OpMode {
    private Follower follower;

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(57, 3, 270);
    private final Pose point1 = poseFactory.of(57, 3, 270);
    private final Pose point2Start = poseFactory.of(57, 3, 270);
    private final Pose point2 = poseFactory.of(57, 9, 270);

    // ---- New section: other-side shot (starts at 57,9 and ends at 23.31,45.48) ----
    private final Pose new1Start = poseFactory.of(57, 9, 270);
    private final Pose new1 = poseFactory.of(3.50, 4.50, 270);
    private final Pose new1Control1 = poseFactory.of(28.75, 22.75, 0);
    private final Pose new2Start = poseFactory.of(3.50, 4.50, 270);
    private final Pose new2 = poseFactory.of(2.00, 9.00, 270);
    private final Pose new3Start = poseFactory.of(2.00, 9.00, 270);
    private final Pose new3 = poseFactory.of(1.50, 4.50, 270);
    private final Pose new4Start = poseFactory.of(1.50, 4.50, 270);
    private final Pose new4 = poseFactory.of(54.75, 126.75, 90);
    private final Pose new4Control1 = poseFactory.of(40.75, 141.5, 0);
    private final Pose new4Control2 = poseFactory.of(0, 90.00, 0);
    private final Pose new5Start = poseFactory.of(54.75, 126.75, 90);
    private final Pose new5 = poseFactory.of(58.00, 136.3, 90);
    private final Pose new6Start = poseFactory.of(58.00, 136.3, 90);
    private final Pose new6 = poseFactory.of(17.00, 45.48, 180);
    private final Pose new6Control1 = poseFactory.of(2.00, 56.75, 0);
    private final Pose new6Control2 = poseFactory.of(8.00, 124.75, 0);
    // -------------------------------------------------------------------------------

    private final Pose point4Start = poseFactory.of(17.0, 44.5, 180);
    private final Pose point4 = poseFactory.of(2, 44.5, 180);
    private final Pose point5Start = poseFactory.of(2, 44.5, 180);
    private final Pose point5 = poseFactory.of(8, 44.5, 180);
    private final Pose point6Start = poseFactory.of(8, 44.5, 180);
    private final Pose point6 = poseFactory.of(2, 44.5, 180);
    private final Pose point7Start = poseFactory.of(2, 44.5, 180);
    private final Pose point7 = poseFactory.of(17.00, 44.5, 180);
    private final Pose point8Start = poseFactory.of(17.00, 44.5, 180);
    private final Pose point8 = poseFactory.of(60.75, 136.3, 90);
    private final Pose point8Control1 = poseFactory.of(10.75, 92.75, 0);
    private final Pose point8Control2 = poseFactory.of(25.75, 109.75, 0);
    private final Pose point9Start = poseFactory.of(60.75, 136.3, 90);
    private final Pose point9 = poseFactory.of(43, 118.19, 90);
    private final Pose point10Start = poseFactory.of(46.48, 118.19, 90);
    private final Pose point10 = poseFactory.of(43, 136.25, 90);
    private final Pose point11Start = poseFactory.of(43, 136.25, 90);
    private final Pose point11 = poseFactory.of(43, 126.50, 90);
    private final Pose point12Start = poseFactory.of(43, 126.50, 90);
    private final Pose point12 = poseFactory.of(43, 136.25, 90);
    private final Pose point13Start = poseFactory.of(43, 136.25, 90);
    private final Pose point13 = poseFactory.of(43.98, 118.19, 90);
    private final Pose point14Start = poseFactory.of(43.98, 118.19, 90);
    private final Pose point14 = poseFactory.of(60, 136.3, 90);
    private final Pose point15Start = poseFactory.of(60, 136.3, 90);
    private final Pose point15 = poseFactory.of(8.75, 121.75, 0);
    private final Pose point15Control1 = poseFactory.of(42.75, 111.75, 0);

    public Path path1() {
        return line(start, point1).linear(start, point1);
    }
    public Path path2() {
        return line(point2Start, point2).linear(point2Start, point2);
    }

    // ---- New section paths ----
    public Path newPath1() {
        return curve(new1Start, new1Control1, new1).linear(new1Start, new1);
    }
    public Path newPath2() {
        return line(new2Start, new2).linear(new2Start, new2);
    }
    public Path newPath3() {
        return line(new3Start, new3).linear(new3Start, new3);
    }
    public Path newPath4() {
        return curve(new4Start, new4Control1, new4Control2, new4).linear(new4Start, new4);
    }
    public Path newPath5() {
        return line(new5Start, new5).linear(new5Start, new5);
    }
    public Path newPath6() {
        return curve(new6Start, new6Control1, new6Control2, new6).linear(new6Start, new6);
    }
    // ---------------------------

    public Path path4() {
        return line(point4Start, point4).linear(point4Start, point4);
    }
    public Path path5() {
        return line(point5Start, point5).linear(point5Start, point5);
    }
    public Path path6() {
        return line(point6Start, point6).linear(point6Start, point6);
    }
    public Path path7() {
        return line(point7Start, point7).linear(point7Start, point7);
    }
    public Path path8() {
        return curve(point8Start, point8Control1, point8Control2, point8).linear(point8Start, point8);
    }
    public Path path9() {
        return line(point9Start, point9).linear(point9Start, point9);
    }
    public Path path10() {
        return line(point10Start, point10).linear(point10Start, point10);
    }
    public Path path11() {
        return line(point11Start, point11).linear(point11Start, point11);
    }
    public Path path12() {
        return line(point12Start, point12).linear(point12Start, point12);
    }
    public Path path13() {
        return line(point13Start, point13).linear(point13Start, point13);
    }
    public Path path14() {
        return line(point14Start, point14).linear(point14Start, point14);
    }
    public Path path15() {
        return curve(point15Start, point15Control1, point15).linear(point15Start, point15);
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
                parallel(backOuttakeOn, openTS, backHood),

                follow(follower, path2()),
                waitMs(500),
                intakeOn,
                waitMs(1500),
                parallel(outtakeOff, closeTS, intakeOff),

                // New section: intake on while moving, stays on until stopped at shooting spot
                intakeOn,
                follow(follower, newPath1()),
                follow(follower, newPath2()),
                follow(follower, newPath3()),

                // Rev shooter while moving to the shooting spot, keep it running
                backOuttakeOn,
                follow(follower, newPath4()),
                follow(follower, newPath5()),

                // At shooting spot: intake off, stopper open, intake on, shoot
                intakeOff,
                openTS,
                intakeOn,
                waitMs(500),

                // Moving to the flower: intake on, stopper closed
                parallel(intakeOn, closeTS, outtakeOff),
                follow(follower, newPath6()),

                parallel(rampDown, intakeOn),
                waitMs(1100),

                // Intake first row

                follow(follower, path4()),
                waitMs(1000),
                follow(follower, path5()),
                follow(follower, path6()),
                waitMs(400),
                follow(follower, path7()),

                // Drive to shooting position and shoot
                parallel(backOuttakeOn),
                follow(follower, path8()),
                intakeOff,
                openTS,
                intakeOn,
                waitMs(700),
                parallel(outtakeOff, closeTS),

                // Intake second row
                follow(follower, path9()),
                parallel(rampDown, intakeOn),
                waitMs(750),
                follow(follower, path10()),
                waitMs(1000),
                follow(follower, path11()),
                follow(follower, path12()),
                waitMs(400),
                follow(follower, path13()),
                waitMs(400),
                parallel(rampUp),

                // Drive back to shooting position and shoot
                parallel(backOuttakeOn),
                follow(follower, path14()),
                intakeOff,
                openTS,
                intakeOn,
                waitMs(400),
                parallel(outtakeOff, closeTS, intakeOff),

                // Final move
                follow(follower, path15())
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