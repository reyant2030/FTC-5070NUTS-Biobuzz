package org.firstinspires.ftc.teamcode.Mechanisms;

import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Outtake {
    private DcMotorEx outtakeMotor, outtakeMotor2;
    private double encoderCPM = 28;

    public void initOuttake(HardwareMap hwMap) {
        outtakeMotor = hwMap.get(DcMotorEx.class, "OuttakeMotor");
        outtakeMotor.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        outtakeMotor.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.FLOAT);
        outtakeMotor.setVelocityPIDFCoefficients(250, 0, 0, 16.1986);

        outtakeMotor2 = hwMap.get(DcMotorEx.class, "OuttakeMotor2");
        outtakeMotor2.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        outtakeMotor2.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.FLOAT);
        outtakeMotor2.setVelocityPIDFCoefficients(250, 0, 0, 16.1986);
        outtakeMotor2.setDirection(DcMotor.Direction.REVERSE);
    }

    public void initOuttake2(HardwareMap hwMap) {
        outtakeMotor2 = hwMap.get(DcMotorEx.class, "OuttakeMotor2");
        outtakeMotor2.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        outtakeMotor2.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.FLOAT);
        outtakeMotor2.setVelocityPIDFCoefficients(250, 0, 0, 16.1986);
        outtakeMotor2.setDirection(DcMotor.Direction.REVERSE);
    }

    public void setOuttakeVelocity(double velocity) {
        outtakeMotor.setVelocity(velocity);
    }

    public void setOuttakeVelocity2(double velocity) {
        outtakeMotor2.setVelocity(velocity);
    }

    public double getTicksPerSec() {
        return outtakeMotor.getVelocity();
    }

    public double getRPM() {
        return ((getTicksPerSec() / encoderCPM) * 60);
    }
    public Command shooterOn = Command.build()
            .setStart(() -> outtakeMotor.setVelocity(1480))
            .setDone(() -> outtakeMotor.getVelocity() > 1470)
            .requiring(outtakeMotor);
    public Command shooterTwoOn = Command.build()
            .setStart(() -> outtakeMotor2.setVelocity(1480))
            .setDone(() -> outtakeMotor2.getVelocity() > 1470)
            .requiring(outtakeMotor2);
    public Command shooterOff = Command.build()
            .setStart(() -> outtakeMotor.setVelocity(0))
            .requiring(outtakeMotor);
    public Command shooterTwoOff = Command.build()
            .setStart(() -> outtakeMotor2.setVelocity(0))
            .requiring(outtakeMotor2);
}
