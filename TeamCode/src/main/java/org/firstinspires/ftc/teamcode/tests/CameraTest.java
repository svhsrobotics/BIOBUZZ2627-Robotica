package org.firstinspires.ftc.teamcode.tests;
  import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
  import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

  import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;
  import org.firstinspires.ftc.teamcode.autoBot.Camera;
import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.robotcore.external.navigation.Position;
import org.firstinspires.ftc.robotcore.external.navigation.YawPitchRollAngles;
@TeleOp(group="TEST")
public class CameraTest extends LinearOpMode {


    @Override
    public void runOpMode() throws InterruptedException {
        Camera cameraTest = new Camera(hardwareMap, new Position(DistanceUnit.CM,0.0,0.0,0.0, 0), new YawPitchRollAngles(AngleUnit.RADIANS,0,0, Math.toRadians(90), 0));

        waitForStart();
        while(opModeIsActive()){
            Position robotPos = cameraTest.getPos();
            if(robotPos != null) {
                telemetry.addData("x", robotPos.x);
                telemetry.addData("y", robotPos.y);
                telemetry.addData("z", robotPos.z); //z is up
            }
            else{
                telemetry.addLine("Pos is null");
            }
            telemetry.update();

        }
    }
}
