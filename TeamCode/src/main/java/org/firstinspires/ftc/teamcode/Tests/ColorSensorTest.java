package org.firstinspires.ftc.teamcode.Tests;

import android.graphics.Color;

import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.hardware.ColorSensor;

import org.firstinspires.ftc.teamcode.HARDWARE.Assortment;
import org.firstinspires.ftc.teamcode.HARDWARE.Drivetrain;
import org.firstinspires.ftc.teamcode.HARDWARE.Intake;
import org.firstinspires.ftc.teamcode.HARDWARE.Outtake;

@TeleOp
public class ColorSensorTest extends LinearOpMode {


    Drivetrain drivetrain = new Drivetrain();
    Intake intake = new Intake();
    Outtake outtake = new Outtake();
    Assortment assortment = new Assortment();

    public void runOpMode(){

        drivetrain.initDrivetrain(hardwareMap);
        intake.initIntake(hardwareMap);
        outtake.initOuttake(hardwareMap);
        assortment.initAssortment(hardwareMap);

        waitForStart();
        while(opModeIsActive()){

            int green = assortment.Sensor1.green();
            int red = assortment.Sensor1.red();
            int blue = assortment.Sensor1.blue();

           telemetry.addData("Valoare verde", green);
           telemetry.addData("Valoare rosu", red);
           telemetry.addData("Valoare albastru", blue);

           telemetry.update();

                if(green > 90){
                    telemetry.addLine("Verde");
                }

                if(blue > 89 && red > 54){
                    telemetry.addLine("Mov");
                }





        }
    }
}
