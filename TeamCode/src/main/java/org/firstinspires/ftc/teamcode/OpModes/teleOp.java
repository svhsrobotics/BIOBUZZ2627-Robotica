package org.firstinspires.ftc.teamcode.OpModes;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.Debouncer;
import org.firstinspires.ftc.teamcode.TeleBot.DriveTrain;
import org.firstinspires.ftc.teamcode.TeleBot.Intake;
import org.firstinspires.ftc.teamcode.TeleBot.Lift;
import org.firstinspires.ftc.teamcode.TeleBot.Shooter;
@TeleOp
public class teleOp extends LinearOpMode {
    private Servo axon;
    private double bigBall = 0, smallBall = 0;
    @Override
    public void runOpMode() throws InterruptedException {
        axon = hardwareMap.get(Servo.class, "axon");
        Debouncer upbouncer = new Debouncer();
        Debouncer downbouncer = new Debouncer();
        Debouncer shootupbouncer = new Debouncer();
        Debouncer shootdownbouncer = new Debouncer();
        double shootPower = 0;
        double pistonPos = 0;
         Lift lift = new Lift(hardwareMap, 0.25);
         Shooter shooter = new Shooter(hardwareMap);
        DriveTrain driveTrain = new DriveTrain(hardwareMap);
        driveTrain.setBrakingMode(DcMotor.ZeroPowerBehavior.BRAKE);
        Intake intake = new Intake(hardwareMap);
        waitForStart();
        while(opModeIsActive()){
            driveTrain.mecanumDrive(gamepad1);
            if(upbouncer.update(gamepad1.dpad_up)) {
               shootPower += 0.01;
            }else if(downbouncer.update(gamepad1.dpad_down)){
                shootPower -= 0.01;
            }
            shooter.setPower(shootPower);
            if(shootupbouncer.update(gamepad1.left_trigger_pressed)){
                lift.increase();
            } else if(shootdownbouncer.update(gamepad1.right_trigger_pressed)){
                lift.decrease();
            }
            if(gamepad1.a){
                intake.zoom();
            }else{
                intake.setPower(0);
            }

            if(driveTrain.isRunning() && !intake.isRunning()){
                intake.zoom();
            }
            telemetry.addData("height", lift.getPos());
            telemetry.addData("shooter speed", shootPower);
            telemetry.update();
        }
    }
}
