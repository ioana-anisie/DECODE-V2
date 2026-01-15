package org.firstinspires.ftc.teamcode.OPMODES;

import com.acmerobotics.dashboard.FtcDashboard;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.HARDWARE.Assortment;
import org.firstinspires.ftc.teamcode.HARDWARE.Drivetrain;
import org.firstinspires.ftc.teamcode.HARDWARE.Intake;
import org.firstinspires.ftc.teamcode.HARDWARE.Outtake;

@TeleOp
public class TeleOpAutomatizat extends LinearOpMode {

    FtcDashboard dash = FtcDashboard.getInstance();

    Drivetrain drive = new Drivetrain();
    Intake in = new Intake();
    Outtake out = new Outtake();
    Assortment assortment = new Assortment();

    double forward, strafe, rotate;

    enum CollectState { Collect_START,
        Collect_NEXT,
        Collect_STOP
    }

    enum ScoreState { Score_START,
        Score_NEXT,
        Score_STOP
    }

    public void runOpMode(){

        drive.initDrivetrain(hardwareMap);
        in.initIntake(hardwareMap);
        out.initOuttake(hardwareMap);
        assortment.initAssortment(hardwareMap);
        CollectState collectState = CollectState.Collect_START;
        ScoreState scoreState = ScoreState.Score_START;

        waitForStart();
        while (opModeIsActive() && !isStopRequested()){

            forward = gamepad1.right_stick_y;
            rotate = gamepad1.right_stick_x;
            strafe = gamepad1.left_stick_x;

            drive.LeftBack.setPower(-forward - strafe + rotate);
            drive.RightBack.setPower(-forward + strafe - rotate);
            drive.RightFront.setPower(-forward - strafe - rotate);
            drive.LeftFront.setPower(-forward + strafe + rotate);

            int green = assortment.Sensor1.green();
            int red = assortment.Sensor1.red();
            int blue = assortment.Sensor1.blue();

            switch (collectState){ case Collect_START: if(gamepad2.right_trigger > 0){ in.Collect.setPower(0.6);}
                                                       if(green > 90 || blue > 89 && red > 54){ assortment.Assortment1.setPosition(0.3);
                                                             assortment.Assortment2.setPosition(0.3);
                                                             collectState = CollectState.Collect_NEXT;}
                                    break;

                case Collect_NEXT: if(green > 90 || blue > 89 && red > 54){ assortment.Assortment1.setPosition(0.6);
                                         assortment.Assortment2.setPosition(0.6);
                                         collectState = CollectState.Collect_STOP;}
                break;

                case Collect_STOP: if(green > 90 || blue > 89 && red > 54){ in.Collect.setPower(0);
                                         collectState = CollectState.Collect_START;}
                break;

            }

            switch (scoreState){ case Score_START: if(gamepad2.y){ assortment.Assortment1.setPosition(0);
                                                                   assortment.Assortment2.setPosition(0);
                                                                   sleep(1000);
                                                                   assortment.Up.setPosition(1);
                                                                   sleep(1000);
                                                                   out.MOuttake1.setPower(1);
                                                                   out.MOuttake2.setPower(1);
                                                                   scoreState = ScoreState.Score_NEXT;
            }
            break;
                case Score_NEXT: assortment.Up.setPosition(0);
                                 sleep(1000);
                                 assortment.Assortment1.setPosition(0.3);
                                 assortment.Assortment2.setPosition(0.3);
                                 sleep(1000);
                                 assortment.Up.setPosition(1);
                                 sleep (2000);
                                 out.MOuttake1.setPower(0);
                                 out.MOuttake2.setPower(0);
                                 scoreState = ScoreState.Score_STOP;
            break;
                case Score_STOP: assortment.Up.setPosition(0);
                    sleep(1000);
                    assortment.Assortment1.setPosition(0.3);
                    assortment.Assortment2.setPosition(0.3);
                    sleep(1000);
                    assortment.Up.setPosition(1);
                    scoreState = ScoreState.Score_START;
            break;
            }

            if(gamepad2.dpad_down) {
                in.Collect.setPower(0);
            }

            if(gamepad2.dpad_up) {
                out.MOuttake1.setPower(0);
                out.MOuttake2.setPower(0);
            }


        }
    }
}