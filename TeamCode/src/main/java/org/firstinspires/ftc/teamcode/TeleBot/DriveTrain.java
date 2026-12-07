package org.firstinspires.ftc.teamcode.TeleBot;


import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class DriveTrain {
    private final DcMotor fL;
    private final DcMotor fR;
    private final DcMotor bL;
    private final DcMotor bR;
    public enum MOTORS{
        FrontLeft, FrontRight, BackLeft, BackRight

    }

    /**
     * constructor for the drive train
     * @param hardwareMap
     */
    public DriveTrain(HardwareMap hardwareMap){
        fL = hardwareMap.get(DcMotor.class, "frontLeft");
        fR = hardwareMap.get(DcMotor.class, "frontRight");
        bL = hardwareMap.get(DcMotor.class, "backLeft");
        bR = hardwareMap.get(DcMotor.class, "backRight");
        bL.setDirection(DcMotorSimple.Direction.REVERSE);
        // bR.setDirection(DcMotorSimple.Direction.REVERSE);
        fL.setDirection(DcMotorSimple.Direction.REVERSE);
        //fR.setDirection(DcMotorSimple.Direction.REVERSE);
    }

    /**
     * the mecanum drive code
     * @param gamepad1
     */
    public void mecanumDrive(Gamepad gamepad1){
        double y = -gamepad1.left_stick_y; // Remember, Y stick value is reversed
        double x = gamepad1.left_stick_x;// * 1.1; // Counteract imperfect strafing
        double rx = gamepad1.right_stick_x;

        // Denominator is the largest motor power (absolute value) or 1
        // This ensures all the powers maintain the same ratio,
        // but only if at least one is out of the range [-1, 1]
        double denominator = 1;//Math.max(Math.abs(y) + Math.abs(x) + Math.abs(rx), 1);
        double frontLeftPower = (y + x + rx) / denominator;
        double backLeftPower = (y - x + rx) / denominator;
        double frontRightPower = (y - x - rx) / denominator;
        double backRightPower = (y + x - rx) / denominator;
        fL.setPower(frontLeftPower);
        bL.setPower(backLeftPower);
        fR.setPower(frontRightPower);
        bR.setPower(backRightPower);

    }
    public void setBrakingMode(DcMotor.ZeroPowerBehavior zeroPowerBehavior){
        fL.setZeroPowerBehavior(zeroPowerBehavior);
        bL.setZeroPowerBehavior(zeroPowerBehavior);
        fR.setZeroPowerBehavior(zeroPowerBehavior);
        bR.setZeroPowerBehavior(zeroPowerBehavior);
    }

    /**
     * @return whether any of the motors have any power
     */
    public boolean isRunning(){
        if(fL.getPower() != 0 || fR.getPower() != 0 || bR.getPower() != 0 || bL.getPower() != 0){
            return true;
        }else{
            return false;
        }
    }

    public String toString()
    { //called whenever you try to convert the drivetrain to string
        return ("Front left power: " + fL.getPower()) + " Front right power: " + fR.getPower() + " Back left power: " + bL.getPower() + " Back right power: " + bR.getPower();
    }

    /**
     *  used to access an individual motor rather than just mecanumDrive
     * @param motor
     * @return the motor referenced by the motor enum
     * @throws IllegalArgumentException
     */
    public DcMotor getMotor(MOTORS motor) throws IllegalAccessException {
        switch (motor){
            case FrontLeft: return fL;
            case BackLeft: return bL;
            case FrontRight: return fR;
            case BackRight: return bR;

            default: throw new IllegalArgumentException("Motor does not exist: " + motor);
        }
        
    }
}
