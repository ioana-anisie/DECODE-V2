package org.firstinspires.ftc.teamcode.OPMODES;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.HARDWARE.Drivetrain;
import org.firstinspires.ftc.teamcode.HARDWARE.Intake;
import org.firstinspires.ftc.teamcode.HARDWARE.Outtake;
import org.firstinspires.ftc.teamcode.HARDWARE.Assortment;

@TeleOp (name = "TELEOP😘") // primitiv
public class Teleop extends LinearOpMode{

    Drivetrain drivetrain = new Drivetrain();
    Intake intake = new Intake();
    Outtake outtake = new Outtake();
    Assortment assortment = new Assortment();

    int a = 0;

    double forward, strafe, rotate;

    public void runOpMode(){

        drivetrain.initDrivetrain(hardwareMap);
        intake.initIntake(hardwareMap);
        outtake.initOuttake(hardwareMap);
        assortment.initAssortment(hardwareMap);

        waitForStart();
        while (opModeIsActive() && !isStopRequested()) {

            forward = gamepad1.right_stick_y;
            rotate = gamepad1.right_stick_x;
            strafe = gamepad1.left_stick_x;

            drivetrain.LeftBack.setPower(-forward - strafe + rotate);
            drivetrain.RightBack.setPower(-forward + strafe - rotate);
            drivetrain.RightFront.setPower(-forward - strafe - rotate);
            drivetrain.LeftFront.setPower(-forward + strafe + rotate);

            if(gamepad2.right_trigger > 0){
                intake.Collect.setPower(0.05);
            }

            if(gamepad2.left_trigger > 0){
                intake.Collect.setPower(-0.05);
            }

            if(gamepad2.y){
                outtake.MOuttake1.setPower(1);
                outtake.MOuttake2.setPower(1);
            }

            if(gamepad2.right_bumper){
                a++;
            }

            if(a==3){
                a=0;
            }

            if(a==0){
                assortment.Assortment1.setPosition(0);
                assortment.Assortment2.setPosition(0);
            }

            if(a==1){
                assortment.Assortment1.setPosition(0.3);
                assortment.Assortment2.setPosition(0.3);
            }

            if(a==2){
                assortment.Assortment1.setPosition(0.6);
                assortment.Assortment2.setPosition(0.6);
            }

            if(gamepad2.left_stick_button) {
                assortment.Assortment1.setPosition(0);
                assortment.Assortment2.setPosition(0);
            }
            if(gamepad2.right_stick_button) {
                assortment.Assortment1.setPosition(0.3);
                assortment.Assortment2.setPosition(0.3);
            }

            if(gamepad2.touchpad){
                intake.Collect.setPower(0);
            }

            if(gamepad2.touchpad_finger_2){
                outtake.MOuttake1.setPower(0);
                outtake.MOuttake2.setPower(0);
            }

            if(gamepad2.dpad_up){
                assortment.Up.setPosition(1);
            }

            if(gamepad2.dpad_down){
                assortment.Up.setPosition(0);
            }

        }
    }
}