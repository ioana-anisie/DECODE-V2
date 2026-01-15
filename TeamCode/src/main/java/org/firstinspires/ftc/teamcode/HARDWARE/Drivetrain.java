package org.firstinspires.ftc.teamcode.HARDWARE;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Drivetrain {

    public DcMotorEx LeftBack;
    public DcMotorEx RightBack;
    public DcMotorEx RightFront;
    public DcMotorEx LeftFront;

    public void initDrivetrain(HardwareMap hardwareMap){

        LeftFront = hardwareMap.get(DcMotorEx.class, "LF");
        LeftBack = hardwareMap.get(DcMotorEx.class, "LB");
        RightBack = hardwareMap.get(DcMotorEx.class, "RB");
        RightFront = hardwareMap.get(DcMotorEx.class, "RF");

        LeftFront.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);
        LeftBack.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);
        RightBack.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);
        RightFront.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);

        LeftFront.setMode(DcMotorEx.RunMode.RUN_WITHOUT_ENCODER);
        LeftBack.setMode(DcMotorEx.RunMode.RUN_WITHOUT_ENCODER);
        RightBack.setMode(DcMotorEx.RunMode.RUN_WITHOUT_ENCODER);
        RightFront.setMode(DcMotorEx.RunMode.RUN_WITHOUT_ENCODER);

        LeftBack.setDirection(DcMotorSimple.Direction.REVERSE);
        LeftFront.setDirection(DcMotorSimple.Direction.REVERSE);
    }

    public void move(){
        LeftFront.setPower(0.7);
        LeftBack.setPower(0.7);
        RightFront.setPower(0.7);
        RightBack.setPower(0.7);
    }

    public void stop(){
        LeftFront.setPower(0);
        LeftBack.setPower(0);
        RightFront.setPower(0);
        RightBack.setPower(0);
    }
}