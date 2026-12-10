package org.firstinspires.ftc.teamcode.tests;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.DcMotor;

import org.firstinspires.ftc.teamcode.Debouncer;

@TeleOp(group="TEST")
public class MotorTest extends LinearOpMode {

    DcMotor frontLeft;
    DcMotor backLeft;
    DcMotor frontRight;
    DcMotor backRight;
    DcMotor shoot1;
    DcMotor shoot2;
    Debouncer debouncer = new Debouncer();
    Debouncer downbouncer = new Debouncer();


    @Override

    public void runOpMode() throws InterruptedException {
        frontLeft = hardwareMap.get(DcMotor.class, "frontLeft");
        backLeft = hardwareMap.get(DcMotor.class, "backLeft");
        frontRight = hardwareMap.get(DcMotor.class, "frontRight");
        backRight = hardwareMap.get(DcMotor.class, "backRight");
        shoot1 = hardwareMap.get(DcMotor.class, "shoot1");
        shoot2 = hardwareMap.get(DcMotor.class, "shoot2");

        DcMotor[] motorArray = {frontRight, frontLeft, backRight, backLeft, shoot1, shoot2};
        int arrayIndex = 0;
        waitForStart();
        while(opModeIsActive()){
            if(debouncer.update(gamepad1.dpad_up) && arrayIndex < motorArray.length -1){
                arrayIndex++;
            }else if(downbouncer.update(gamepad1.dpad_down) && arrayIndex > 0){
                arrayIndex--;
            }
            if(gamepad1.a){
                motorArray[arrayIndex].setPower(0.5);
            }
            else{
                motorArray[arrayIndex].setPower(0);
            }
            telemetry.addData("arrayIndex", arrayIndex);
            telemetry.addData("motor Name", motorArray[arrayIndex].getDeviceName());
            telemetry.addData("motor port", motorArray[arrayIndex].getPortNumber());
            telemetry.update();
        }
//fl is backwards
        //


    }
}
