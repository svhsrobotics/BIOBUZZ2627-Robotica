package org.firstinspires.ftc.teamcode;

import com.acmerobotics.roadrunner.Line;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.TeleBot.DriveTrain;
import org.firstinspires.ftc.teamcode.TeleBot.Intake;
import org.firstinspires.ftc.teamcode.TeleBot.Shooter;
@TeleOp
public class PowerFinder extends LinearOpMode {
    @Override
    public void runOpMode() throws InterruptedException {
        Shooter shooter = new Shooter(hardwareMap);
        Debouncer debouncer = new Debouncer();
        double power = 1;
        double lowerBound = 0;
        double upperBound = 1;
        double mid = 0.5;
        waitForStart();
        while (opModeIsActive()){

            shooter.setPower(mid);
            if(debouncer.update(gamepad1.dpad_down)){
                mid += 0.01;
            }
            if(gamepad1.a){
               upperBound = mid;
               mid = (upperBound + lowerBound)/2;
            } else if(gamepad1.b){
                lowerBound = mid;
                mid = (upperBound + lowerBound)/2;
            }
            telemetry.addData("testing point", mid);
            telemetry.update();

        }
    }
}
