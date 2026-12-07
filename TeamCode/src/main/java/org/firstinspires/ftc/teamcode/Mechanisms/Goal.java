package org.firstinspires.ftc.teamcode.Mechanisms;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;

public class Goal {
    public static double RED_UPWARDS_GOAL_X = 57.75;
    public static double RED_UPWARDS_GOAL_Y = 88.5;

    public static double RED_DOWNWARDS_GOAL_X = 57.75;
    public static double RED_DOWNWARDS_GOAL_Y = -88.5;

    public static double BLUE_UPWARDS_GOAL_X = -57.75;
    public static double BLUE_UPWARDS_GOAL_Y = 88.5;

    public static double BLUE_DOWNWARDS_GOAL_X = -57.75;
    public static double BLUE_DOWNWARDS_GOAL_Y = -88.5;
    public static double Distance(double x, double y, boolean isRed) {
        double targetX = 0.0;
        double targetY = 0.0;

        if (isRed) {
            if (y > 0.0) {
                targetX = RED_UPWARDS_GOAL_X;
                targetY = RED_UPWARDS_GOAL_Y;
            }
            else {
                targetX = RED_DOWNWARDS_GOAL_X;
                targetY = RED_DOWNWARDS_GOAL_Y;
            }
        }
        else {
            if (y > 0.0) {
                targetX = BLUE_UPWARDS_GOAL_X;
                targetY = BLUE_UPWARDS_GOAL_Y;
            }
            else {
                targetX = BLUE_DOWNWARDS_GOAL_X;
                targetY = BLUE_DOWNWARDS_GOAL_Y;
            }
        }


        //x/y offsets from goal
        double xOffset = targetX - x;
        double yOffset = targetY - y;

        //Returning the distance
        return Math.hypot(xOffset, yOffset);

    }

    public static double AngleError(double x, double y, double botAngle, boolean isRed) {
        double targetX = 0.0;
        double targetY = 0.0;

        if (isRed) {
            if (y > 0.0) {
                targetX = RED_UPWARDS_GOAL_X;
                targetY = RED_UPWARDS_GOAL_Y;
            }
            else {
                targetX = RED_DOWNWARDS_GOAL_X;
                targetY = RED_DOWNWARDS_GOAL_Y;
            }
        }
        else {
            if (y > 0.0) {
                targetX = BLUE_UPWARDS_GOAL_X;
                targetY = BLUE_UPWARDS_GOAL_Y;
            }
            else {
                targetX = BLUE_DOWNWARDS_GOAL_X;
                targetY = BLUE_DOWNWARDS_GOAL_Y;
            }
        }
        //goal position

        //x/y offsets from goal
        double xOffset = targetX - x;
        double yOffset = targetY - y;

        //Returning the angle
        return AngleUnit.normalizeRadians(botAngle - Math.atan2(yOffset, xOffset));
    }
}

