package org.firstinspires.ftc.teamcode.Mechanisms;

import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class TransferStopper {
    Servo stopperServo;

    public void initTransferStopper(HardwareMap hwMap) {
        stopperServo = hwMap.get(Servo.class, "TransferStopper");
    }

    public void setPosition(double position) {
        stopperServo.setPosition(position);
    }

    public Command startTransferStopper = Command.build()
            .setStart(() -> stopperServo.setPosition(0.0))
            .requiring(stopperServo);

    public Command useTransferStopper = Command.build()
            .setStart(() -> stopperServo.setPosition(0.25))
            .requiring(stopperServo);
}
