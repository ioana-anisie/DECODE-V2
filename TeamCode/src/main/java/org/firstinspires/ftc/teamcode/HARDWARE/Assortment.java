package org.firstinspires.ftc.teamcode.HARDWARE;

import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;
import com.qualcomm.robotcore.hardware.ColorSensor;

public class Assortment {

    public Servo Assortment1; // servo sistem de sortare dreapta
    public Servo Assortment2; // servo sistem de sortare stanga
    public Servo Up; // servo care ridica mingea la outtake

    public ColorSensor Sensor1; // senzor culore sistem de sortare
    public ColorSensor Sensor2; // senzor culore sistem de sortare

    public void initAssortment(HardwareMap hardwareMap){

        Up = hardwareMap.get(Servo.class, "Palmuta");
        Assortment1 = hardwareMap.get(Servo.class, "A1");
        Assortment2 = hardwareMap.get(Servo.class, "A2");

        Sensor1 = hardwareMap.get(ColorSensor.class, "S1");
        Sensor2 = hardwareMap.get(ColorSensor.class, "S2");

        Assortment1.setPosition(0.02);
        Assortment2.setPosition(0.02);
        Up.setPosition(0.02);

    }
}