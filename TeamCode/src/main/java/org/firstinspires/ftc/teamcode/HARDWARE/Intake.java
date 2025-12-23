package org.firstinspires.ftc.teamcode.HARDWARE;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Intake {

    public DcMotorEx Collect; //motorul de la intake

    public void initIntake(HardwareMap hardwareMap) {

        Collect = hardwareMap.get(DcMotorEx.class, "Intake");

        Collect.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.BRAKE);

        Collect.setMode(DcMotor.RunMode.STOP_AND_RESET_ENCODER);
        Collect.setMode(DcMotor.RunMode.RUN_USING_ENCODER);

    }
}