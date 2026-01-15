package org.firstinspires.ftc.teamcode.HARDWARE;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Intake {

    public DcMotorEx Collect; //motorul de la intake

    public void initIntake(HardwareMap hardwareMap) {

        Collect = hardwareMap.get(DcMotorEx.class, "MIntake");
        Collect.setZeroPowerBehavior(DcMotorEx.ZeroPowerBehavior.BRAKE);
        Collect.setMode(DcMotorEx.RunMode.RUN_WITHOUT_ENCODER);

    }
}