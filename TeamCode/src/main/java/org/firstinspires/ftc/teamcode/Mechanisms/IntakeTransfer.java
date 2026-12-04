package org.firstinspires.ftc.teamcode.Mechanisms;

import static com.pedropathing.ivy.commands.Commands.instant;

import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class IntakeTransfer {
    private DcMotorEx intakeTransfer;

    public void initTransfer(HardwareMap hwMap) {
        intakeTransfer = hwMap.get(DcMotorEx.class, "IntakeTransfer");
        intakeTransfer.setMode(DcMotorEx.RunMode.RUN_WITHOUT_ENCODER);
        intakeTransfer.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.FLOAT);
    }
    public void setTransferVelocity(double velocity) {
        intakeTransfer.setVelocity(velocity);
    }
}
