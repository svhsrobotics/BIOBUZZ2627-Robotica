package org.firstinspires.ftc.teamcode.OpModes;

import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.Rotation2d;
import com.acmerobotics.roadrunner.SequentialAction;
import com.acmerobotics.roadrunner.Vector2d;
import com.acmerobotics.roadrunner.ftc.Actions;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Position;
import org.firstinspires.ftc.robotcore.external.navigation.YawPitchRollAngles;
import org.firstinspires.ftc.teamcode.MecanumDrive;
import org.firstinspires.ftc.teamcode.autoBot.AutoPaths;
import org.firstinspires.ftc.teamcode.autoBot.Camera;
import org.firstinspires.ftc.teamcode.autoBot.Intake;
import org.firstinspires.ftc.teamcode.autoBot.Shooter;
@Autonomous
public class Auto extends LinearOpMode {
    private Pose2d startPose;
    private final Vector2d[] positions = {
            new Vector2d(60, -10),
            new Vector2d(60,-60),
            new Vector2d(-15, -60)

    };
    @Override
    public void runOpMode() throws InterruptedException {
        Position cameraPos = new Position(DistanceUnit.CM, 0, 0, 0, 0);//TODO: update values; aquisition time is still 0
        YawPitchRollAngles cameraAngle = new YawPitchRollAngles(AngleUnit.DEGREES, 0, 0, 0, 0);
        Camera camera = new Camera(hardwareMap, cameraPos, cameraAngle);
        Shooter shooter = new Shooter(hardwareMap);
        Intake intake = new Intake(hardwareMap);
        while(opModeInInit()) {
            if(camera.getPos() != null) {
                startPose = new Pose2d(new Vector2d(camera.getPos().x, camera.getPos().y), Rotation2d.exp(camera.getAngle().getYaw())); //update the robot angle while it's init
            }
        }
            MecanumDrive drive = new MecanumDrive(hardwareMap, startPose);
            AutoPaths actions = new AutoPaths(drive);



        waitForStart();
        Actions.runBlocking(new SequentialAction(
               actions.drivePathA(drive.localizer.getPose(), positions[0]),
                shooter.doShootGood(),
            //TODO:Add the action for liam's rampy thing 
                actions.drivePathA(drive.localizer.getPose(), positions[1]),
            actions.drivePathA(drive.localizer.getPose(), positions[2]



                //all your actions go here


        ));

    }
}
