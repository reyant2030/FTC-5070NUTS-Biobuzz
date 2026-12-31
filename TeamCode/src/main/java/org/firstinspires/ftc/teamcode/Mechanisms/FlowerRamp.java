package org.firstinspires.ftc.teamcode.Mechanisms;

import static com.pedropathing.ivy.commands.Commands.instant;

import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class FlowerRamp {
    Servo flowerServo1, flowerServo2;

    public void initFlowerRamp(HardwareMap hwMap) {
        flowerServo1 = hwMap.get(Servo.class, "FlowerServo1");
        flowerServo2 = hwMap.get(Servo.class, "FlowerServo2");
    }

    public void setPosition1(double position) {
        flowerServo1.setPosition(position);
    }
    public void setPosition2(double position) {
        flowerServo2.setPosition(position);
    }
}
