package org.firstinspires.ftc.teamcode.Mechanisms;

import static com.pedropathing.ivy.commands.Commands.instant;

import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class FlowerRamp {
    Servo flowerRamp;

    public void initFlowerRamp(HardwareMap hwMap) {
        flowerRamp = hwMap.get(Servo.class, "FlowerServo");
    }

    public void setPosition(double position) {
        flowerRamp.setPosition(position);
    }
}
