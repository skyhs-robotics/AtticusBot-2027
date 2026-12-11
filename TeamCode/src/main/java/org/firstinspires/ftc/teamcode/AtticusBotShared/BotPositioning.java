package org.firstinspires.ftc.teamcode.AtticusBotShared;

import com.qualcomm.hardware.limelightvision.LLResult;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.robotcore.external.navigation.Pose3D;

public class BotPositioning {
    // singleton variables
    private static BotPositioning single_instance = null;
    private BotPositioning(LinearOpMode providedOp) {
        op = providedOp;
        components = Components.getInstance(providedOp);
    }
    final private LinearOpMode op;
    final private Components components;








    public BotPosition getPosition()
    {
        // check for cached position if it fails (?) or in a cooldown (?)


        // THIS USES THE RESULT!!!!  plz pull request future me
        // lets imageine i use the dedicated result class here

        LLResult result = null; // TODO!!!!!!!!

        Pose3D botPose = result.getBotpose();


        // TODO finish
        // more here https://docs.limelightvision.io/docs/docs-limelight/apis/ftc-programming#5-wheres-my-robot-megatag-1
//        botPose.

        return new BotPosition(1, 1, 1);
    }






    /// Returns the BotPositioning singleton
    public static synchronized BotPositioning getInstance(LinearOpMode providedOp)
    {
        if (single_instance == null) {
            if (providedOp == null) {
                throw new java.lang.Error("Tried to getInstance before LinearOpMode was provided");
            }

            single_instance = new BotPositioning(providedOp);
        }

        return single_instance;
    }


    public static class BotPosition {
        final double x;
        final double y;
        final double z;

        public BotPosition(double xA, double yA, double zA)
        {
            x = xA;
            y = yA;
            z = zA;
        }
    }
}
