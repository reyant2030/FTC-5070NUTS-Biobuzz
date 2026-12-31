package org.firstinspires.ftc.teamcode.pedro.AutonomousOpModes;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;

import com.pedropathing.follower.Follower;

import org.firstinspires.ftc.teamcode.Mechanisms.FlowerRamp;
import org.firstinspires.ftc.teamcode.Mechanisms.Intake;
import org.firstinspires.ftc.teamcode.Mechanisms.Transfer;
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

@Autonomous(name = "ThreeTipAuto")
public class ThreeTipAuto extends OpMode {
    private Follower follower;

    private final PoseFactory poseFactory = PoseFactory.degrees();

    private final Pose start = poseFactory.of(55.5, 8, 270);
    private final Pose point1 = poseFactory.of(55.5, 12, 270);
    private final Pose point2 = poseFactory.of(9, 9, 270);
    private final Pose point2Control1 = poseFactory.of(6.6834, 22.8359, 0);
    private final Pose point3 = poseFactory.of(9, 14, 270);
    private final Pose point4 = poseFactory.of(9, 9, 270);
    private final Pose point5Start = poseFactory.of(9, 9, 270);
    private final Pose point5 = poseFactory.of(58.68, 37.79, 90);
    private final Pose point6 = poseFactory.of(58.68, 129.28, 90);
    private final Pose point7 = poseFactory.of(44.5, 124.29, 90);
    private final Pose point7Control1 = poseFactory.of(54.6263, 90.9655, 0);
    private final Pose point8 = poseFactory.of(58.68, 129.28, 90);
    private final Pose point8Control1 = poseFactory.of(54.8141, 90.1597, 0);
    private final Pose point9Start = poseFactory.of(58.68, 129.28, 90);
    private final Pose point9 = poseFactory.of(22.4042, 70.759, 180);
    private final Pose point9Control1 = poseFactory.of(43.027, 118.468, 0);
    private final Pose point10 = poseFactory.of(7.5, 70.76, 180);
    private final Pose point11Start = poseFactory.of(7.5, 70.76, 180);
    private final Pose point11 = poseFactory.of(56, 10.6143, 270);
    private final Pose point12Start = poseFactory.of(56, 10.6143, 270);
    private final Pose point12 = poseFactory.of(12.3, 46.9636, 180);
    private final Pose point12Control1 = poseFactory.of(43.2991, 52.6652, 0);
    private final Pose point13Start = poseFactory.of(12.3, 46.9636, 180);
    private final Pose point13 = poseFactory.of(57.6621, 10.8078, 270);
    private final Pose point13Control1 = poseFactory.of(37.1378, 53.1908, 0);
    private final Pose point14 = poseFactory.of(8.9446, 89.1329, 270);

    public Path path1() {
        return line(start, point1).constant(point1);
    }

    public Path path2() {
        return curve(point1, point2Control1, point2).constant(point2);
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
        return line(point5, point6).tangent();
    }

    public Path path7() {
        return curve(point6, point7Control1, point7).constant(point7);
    }

    public Path path8() {
        return curve(point7, point8Control1, point8).constant(point8);
    }

    public Path path9() {
        return curve(point9Start, point9Control1, point9).linear(point9Start, point9);
    }

    public Path path10() {
        return line(point9, point10).constant(point10);
    }

    public Path path11() {
        return line(point11Start, point11).linear(point11Start, point11);
    }

    public Path path12() {
        return curve(point12Start, point12Control1, point12).linear(point12Start, point12);
    }

    public Path path13() {
        return curve(point13Start, point13Control1, point13).linear(point13Start, point13);
    }

    public Path path14() {
        return line(point13, point14).constant(point14);
    }

    FlowerRamp fr = new FlowerRamp();
    public Command frDown1 = instant(() -> fr.setPosition1(0.42));
    public Command frDown2 = instant(() -> fr.setPosition2(0.57));
    public Command frUp1 = instant(() -> fr.setPosition1(0));
    public Command frUp2 = instant(() -> fr.setPosition2(1));

    Intake it = new Intake();
    public Command itOn = instant(() -> it.setIntakePower(1));
    public Command itOff = instant(() -> it.setIntakePower(0));

    Transfer tf = new Transfer();
    public Command tfOn = instant(() -> tf.setTransferVelocity(2788));
    public Command tfOff = instant(() -> tf.setTransferVelocity(0));

    TransferStopper ts = new TransferStopper();
    public Command openTs = instant(() -> ts.setPosition(0));
    public Command closeTs = instant(() -> ts.setPosition(0.25));

    Outtake ot = new Outtake();
    public Command otOn = instant(() -> ot.setOuttakesVelocity(1500));
    public Command otOff = instant(() -> ot.setOuttakesVelocity(0));

    private Command autoRoutine() {
        return sequential(
                // First shooting section
                parallel(frUp1, frUp2, openTs, otOn),
                follow(follower, path1()),
                waitMs(1000),
                tfOn,
                waitMs(500),

                // Garden intake
                parallel(itOn, closeTs, otOff),
                follow(follower, path2()),
                waitMs(500),
                follow(follower, path3()),
                follow(follower, path4()),
                waitMs(1000),

                // Second shooting section
                parallel(itOff, tfOff),
                follow(follower, path5()),
                parallel(openTs, otOn),
                follow(follower, path6()),
                tfOn,
                waitMs(500),

                // Far flower intake
                parallel(frDown1, frDown2, itOn, closeTs, otOff),
                follow(follower, path7()),
                waitMs(1000),

                // Third shooting section
                parallel(frUp1, frUp2, itOff, tfOff, openTs, otOn),
                follow(follower, path8()),
                tfOn,
                waitMs(500),

                // Alliance intake
                parallel(tfOff, closeTs, otOff),
                follow(follower, path9()),
                parallel(itOn, tfOn),
                follow(follower, path10()),
                waitMs(1000),

                // Fourth shooting section
                parallel(itOff, tfOff, openTs, otOn),
                follow(follower, path11()),
                tfOn,
                waitMs(500),

                // Close flower intake
                parallel(frDown1, frDown2, itOn, closeTs, otOff),
                follow(follower, path12()),
                waitMs(1000),

                // Fifth shooting section
                parallel(frUp1, frUp2, itOff, tfOff, openTs, otOn),
                follow(follower, path13()),
                tfOn,
                waitMs(1000),

                // Park
                parallel(tfOff, closeTs, otOff),
                follow(follower, path14())
        );
    }

    @Override
    public void init() {
        fr.initFlowerRamp(hardwareMap);
        it.initIntake(hardwareMap);
        tf.initTransfer(hardwareMap);
        ts.initTransferStopper(hardwareMap);
        ot.initOuttake(hardwareMap);

        Scheduler.reset();

        follower = Constants.create(hardwareMap);
        follower.setPose(start);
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