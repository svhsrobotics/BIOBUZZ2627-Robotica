package org.firstinspires.ftc.teamcode.autoBot;
import com.acmerobotics.roadrunner.Action;
import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.Vector2d;

import org.firstinspires.ftc.teamcode.MecanumDrive;

public class AutoPaths {
   private final MecanumDrive drive;
    public AutoPaths(MecanumDrive drive){
        this.drive = drive;
    }

    public Action babysFirstRRMovement(Pose2d startPos){
        return drive.actionBuilder(startPos)
                .strafeTo(new Vector2d(5,5))
                .build();
                //movements go here, before the semicolon




    }

    public Action drivePathA(Pose2d startPos, Vector2d position){
        return  drive.actionBuilder(startPos).strafeTo(position).build();
    }
   
                            



    //other paths here!
}
