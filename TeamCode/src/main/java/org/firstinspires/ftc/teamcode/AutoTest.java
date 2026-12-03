package org.firstinspires.ftc.teamcode;

import com.acmerobotics.roadrunner.Pose2d;
import com.acmerobotics.roadrunner.SequentialAction;
import com.acmerobotics.roadrunner.Trajectory;
import com.acmerobotics.roadrunner.ftc.Actions;
import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Pose2D;
import org.firstinspires.ftc.teamcode.autoBot.AutoActions;
import org.firstinspires.ftc.teamcode.autoBot.Intake;
import org.firstinspires.ftc.teamcode.autoBot.Shooter;
@Autonomous
public class AutoTest extends LinearOpMode {
    private Pose2d startPose = new Pose2d(0,0,90);
    @Override
    public void runOpMode() throws InterruptedException {
        Shooter shooter = new Shooter(hardwareMap);
        Intake intake = new Intake(hardwareMap);
        MecanumDrive drive = new MecanumDrive(hardwareMap, startPose);
        AutoActions actions = new AutoActions(drive);

        waitForStart();
        Actions.runBlocking(new SequentialAction(
                actions.babysFirstRRMovement(drive.localizer.getPose()),
                intake.SpinIn(),
                shooter.doShootGood()

                //all your actions go here

                )
        );

    }
}
