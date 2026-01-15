package org.firstinspires.ftc.teamcode.OPMODES;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.HARDWARE.Assortment;
import org.firstinspires.ftc.teamcode.HARDWARE.Drivetrain;
import org.firstinspires.ftc.teamcode.HARDWARE.Intake;
import org.firstinspires.ftc.teamcode.HARDWARE.Outtake;

@Autonomous(name = "APROAPE")
public class AutoAproapeTimp extends LinearOpMode {

    Assortment assort = new Assortment();
    Drivetrain drive = new Drivetrain();
    Intake in = new Intake();
    Outtake out = new Outtake();

    public void runOpMode(){

        assort.initAssortment(hardwareMap);
        drive.initDrivetrain(hardwareMap);
        in.initIntake(hardwareMap);
        out.initOuttake(hardwareMap);

        waitForStart();
        while (opModeIsActive()){
            drive.move();
            sleep(500);
            drive.stop();
            out.AOuttake.setPosition(0.8);
            sleep(100);
            out.MOuttake1.setPower(0.9);
            out.MOuttake2.setPower(0.9);
            sleep(100);
            assort.Up.setPosition(0.7);
            sleep(100);
            assort.Up.setPosition(0.02);
            sleep(100);
            assort.Assortment1.setPosition(0.1);
            assort.Assortment2.setPosition(0.1);
            sleep(100);
            assort.Up.setPosition(0.7);
            sleep(100);
            assort.Up.setPosition(0.02);
            sleep(100);
            assort.Assortment1.setPosition(0.2);
            assort.Assortment2.setPosition(0.2);
            sleep(100);
            assort.Up.setPosition(0.7);
            sleep(100);
            assort.Up.setPosition(0.02);
            sleep(100);
            out.MOuttake1.setPower(0);
            out.MOuttake2.setPower(0);
            sleep(2000000000);
        }
    }

}
