package org.firstinspires.ftc.teamcode.autoBot;
import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.Vector2d;

import org.firstinspires.ftc.teamcode.MecanumDrive;

public class AutoActions {
   private final MecanumDrive drive;
    public AutoActions(MecanumDrive drive){
        this.drive = drive;
    }

    public Action babysFirstRRMovement(Pose2d startPos){
        return drive.actionBuilder(startPos)
                .strafeTo(new Vector2d(5,5))
                .build();
                //movements go here, before the semicolon




    }

    //other actions here!
}
