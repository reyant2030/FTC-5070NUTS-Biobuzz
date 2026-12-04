package org.firstinspires.ftc.teamcode.Mechanisms;

import static com.pedropathing.ivy.commands.Commands.instant;

import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class AdjustableHood {
    Servo hoodServo;

    public void initHoodServo(HardwareMap hwMap) {
        hoodServo = hwMap.get(Servo.class, "HoodServo");
    }

    public void setPosition(double position) {
        hoodServo.setPosition(position);
    }
}
