package org.firstinspires.ftc.teamcode.Mechanisms;

import static com.pedropathing.ivy.commands.Commands.instant;

import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Outtake {
    private DcMotorEx outtakeMotor, outtakeMotor2, counterRollerMotor;
    private double encoderCPM = 28;

    public void initOuttake(HardwareMap hwMap) {
        counterRollerMotor = hwMap.get(DcMotorEx.class, "CounterRollerMotor");
        counterRollerMotor.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        counterRollerMotor.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.FLOAT);
        counterRollerMotor.setDirection(DcMotorEx.Direction.REVERSE);
        counterRollerMotor.setVelocityPIDFCoefficients(5, 0, 0, 11.0104);

        outtakeMotor = hwMap.get(DcMotorEx.class, "OuttakeMotor");
        outtakeMotor.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        outtakeMotor.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.FLOAT);
        outtakeMotor.setVelocityPIDFCoefficients(80, 0, 0, 17.869);

        outtakeMotor2 = hwMap.get(DcMotorEx.class, "OuttakeMotor2");
        outtakeMotor2.setMode(DcMotorEx.RunMode.RUN_USING_ENCODER);
        outtakeMotor2.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.FLOAT);
        outtakeMotor2.setVelocityPIDFCoefficients(80, 0, 0, 17.869);
    }

    public void setOuttakesVelocity(double velocity) {
        outtakeMotor.setVelocity(velocity);
        outtakeMotor2.setVelocity(velocity);
        counterRollerMotor.setVelocity(velocity);
    }
    public void setRollerVelocity(double velocity) {
        counterRollerMotor.setVelocity(velocity);
    }

    public double getTicksPerSec() {
        return outtakeMotor.getVelocity();
    }

    public double getRPM() {
        return ((getTicksPerSec() / encoderCPM) * 60);
    }
}
