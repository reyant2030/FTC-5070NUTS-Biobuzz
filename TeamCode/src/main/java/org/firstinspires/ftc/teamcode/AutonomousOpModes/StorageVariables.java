package org.firstinspires.ftc.teamcode.AutonomousOpModes;

import com.pedropathing.math.Pose;

import com.pedropathing.follower.Follower;

public class StorageVariables {
    private static Follower follower;
    public static void setPose(Follower f) {
        follower = f;
    }

    public static Follower getPose() {
        return follower;
    }

}