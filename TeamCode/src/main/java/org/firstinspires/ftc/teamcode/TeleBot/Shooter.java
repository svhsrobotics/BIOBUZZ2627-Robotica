package org.firstinspires.ftc.teamcode.TeleBot;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Shooter {
    private final DcMotor shoot1;
    private final DcMotor shoot2;
    public Shooter(HardwareMap hardwareMap){
        shoot1 = hardwareMap.get(DcMotor.class, "shoot1");
        shoot2 = hardwareMap.get(DcMotor.class, "shoot2");
        shoot2.setDirection(DcMotorSimple.Direction.REVERSE);

    }

    public void setPower(double power){
        shoot1.setPower(power);
        shoot2.setPower(power);
    }
}
