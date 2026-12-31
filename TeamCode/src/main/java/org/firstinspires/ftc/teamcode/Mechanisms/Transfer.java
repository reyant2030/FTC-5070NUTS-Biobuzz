package org.firstinspires.ftc.teamcode.Mechanisms;

import static com.pedropathing.ivy.commands.Commands.instant;

import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Transfer {
    private DcMotorEx transfer;

    public void initTransfer(HardwareMap hwMap) {
        transfer = hwMap.get(DcMotorEx.class, "Transfer");
        transfer.setMode(DcMotorEx.RunMode.RUN_WITHOUT_ENCODER);
        transfer.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.FLOAT);
    }
    public void setTransferVelocity(double velocity) {
        transfer.setVelocity(velocity);
    }
}
