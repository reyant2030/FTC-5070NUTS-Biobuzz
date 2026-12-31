package org.firstinspires.ftc.teamcode.Mechanisms;

import static com.pedropathing.ivy.commands.Commands.instant;

import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Outtake {
    private DcMotorEx outtakeMotor1, outtakeMotor2;
    final double encoderCPM = 28;

    public void initOuttake(HardwareMap hwMap) {
        outtakeMotor1 = hwMap.get(DcMotorEx.class, "OuttakeMotor1");
        outtakeMotor1.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        outtakeMotor1.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.FLOAT);
        outtakeMotor1.setVelocityPIDFCoefficients(60, 0, 0, 13);
        outtakeMotor1.setDirection(DcMotorEx.Direction.REVERSE);

        outtakeMotor2 = hwMap.get(DcMotorEx.class, "OuttakeMotor2");
        outtakeMotor2.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        outtakeMotor2.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.FLOAT);
        outtakeMotor2.setVelocityPIDFCoefficients(60, 0, 0, 13);
    }

    public void setOuttakesVelocity(double velocity) {
        outtakeMotor1.setVelocity(velocity);
        outtakeMotor2.setVelocity(velocity);
    }

    public double getTicksPerSec() {
        return outtakeMotor1.getVelocity();
    }
    public double getRPM() {
        return ((getTicksPerSec() / encoderCPM) * 60);
    }
}
