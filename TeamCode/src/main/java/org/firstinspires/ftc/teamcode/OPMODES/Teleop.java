package org.firstinspires.ftc.teamcode.OPMODES;

import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.HARDWARE.Drivetrain;
import org.firstinspires.ftc.teamcode.HARDWARE.Intake;
import org.firstinspires.ftc.teamcode.HARDWARE.Outtake;
import org.firstinspires.ftc.teamcode.HARDWARE.Assortment;

@TeleOp (name = "TELEOP") // primitiv
public class Teleop extends LinearOpMode{

    Drivetrain drivetrain = new Drivetrain();
    Intake intake = new Intake();
    Outtake outtake = new Outtake();
    Assortment assortment = new Assortment();

    double CintegralSum = 0;
    double CkP = 0.15;
    double CkI = 0.05;
    double CkD = 0;
    private double ClastError = 0;
    ElapsedTime Ctimer = new ElapsedTime();

    double OintegralSum = 0;
    double OkP = 0.15;
    double OkI = 0.05;
    double OkD = 0;
    private double OlastError = 0;
    ElapsedTime Otimer = new ElapsedTime();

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

            if(gamepad1.right_trigger > 0 || gamepad2.right_trigger > 0){
                intake.Collect.setPower(CPIPIDController(20000, intake.Collect.getVelocity()));
            }

            if(gamepad1.left_trigger > 0 || gamepad2.left_trigger > 0){
                intake.Collect.setPower(-CPIPIDController(20000, intake.Collect.getVelocity()));
            }

            if(gamepad1.right_bumper || gamepad2.y){
                outtake.MOuttake1.setPower(OPIPIDController(20000, intake.Collect.getVelocity()));
                outtake.MOuttake2.setPower(OPIPIDController(20000, intake.Collect.getVelocity()));
            }

            if(gamepad1.triangle || gamepad2.right_bumper){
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
                assortment.Assortment1.setPosition(0.1);
                assortment.Assortment2.setPosition(0.1);
            }

            if(a==2){
                assortment.Assortment1.setPosition(0.4);
                assortment.Assortment2.setPosition(0.4);
            }

            if(gamepad1.touchpad || gamepad2.touchpad){
                intake.Collect.setPower(0);
            }

            if(gamepad1.touchpad_finger_2 || gamepad2.touchpad_finger_2){
                outtake.MOuttake1.setPower(0);
                outtake.MOuttake2.setPower(0);
            }

            if(gamepad1.circle || gamepad2.circle){
                assortment.Up.setPosition(1);
            }

            if(gamepad1.dpad_left || gamepad2.dpad_left){
                assortment.Up.setPosition(0);
            }

        }
    }

    public double CPIPIDController (double Creference, double Cstate){
        double Cerror = Creference - Cstate;
        CintegralSum+=Cerror * Ctimer.seconds();
        double Cderivative = (Cerror - ClastError) / Ctimer.seconds();
        ClastError = Cerror;
        Ctimer.reset();
        double Coutput = (Cerror * CkP) + (Cderivative * CkD) + (CintegralSum * CkI);
        return Coutput;
    }

    public double OPIPIDController (double Oreference, double Ostate){
        double Oerror = Oreference - Ostate;
        OintegralSum+=Oerror * Otimer.seconds();
        double Oderivative = (Oerror - OlastError) / Otimer.seconds();
        OlastError = Oerror;
        Otimer.reset();
        double Ooutput = (Oerror * OkP) + (Oderivative * OkD) + (OintegralSum * OkI);
        return Ooutput;
    }
}