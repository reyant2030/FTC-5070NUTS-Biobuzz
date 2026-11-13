package org.firstinspires.ftc.teamcode.Mechanisms;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class AdjustableHood {
    Servo hoodServo;

    public void initHoodServo(HardwareMap hwMap) {
        hoodServo = hwMap.get(Servo.class, "HoodServo");
    }

    public void setPostion(double position) {
        hoodServo.setPosition(position);
    }
}
