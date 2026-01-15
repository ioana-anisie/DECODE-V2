package org.firstinspires.ftc.teamcode.HARDWARE;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

public class Outtake {

    public Servo AOuttake; // servoul de la outtake pt unghi
    public Servo TOuttake; // servoul de la outtake pt tureta
    public DcMotorEx MOuttake1; // motorul de la outtake dreapta
    public DcMotorEx MOuttake2; // motorul de la outtake stanga

    public void initOuttake(HardwareMap hardwareMap){

        AOuttake = hardwareMap.get(Servo.class, "Reglaj");
        TOuttake = hardwareMap.get(Servo.class, "GearOut");
        MOuttake1 = hardwareMap.get(DcMotorEx.class, "Outtake1");
        MOuttake2 = hardwareMap.get(DcMotorEx.class, "Outtake2");

        MOuttake1.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        MOuttake1.setDirection(DcMotorSimple.Direction.FORWARD);
        MOuttake1.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        MOuttake2.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);
        MOuttake2.setDirection(DcMotorSimple.Direction.REVERSE);
        MOuttake2.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);

        AOuttake.setPosition(0.02);
        TOuttake.setPosition(0.5);
    }
}