package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp
public class IfPractice extends OpMode {

    public void init() {

    }

    public void loop() {
        boolean aButton = gamepad1.a;

        if (aButton) {
            telemetry.addData("A button", "Pressed!");
        }
        telemetry.addData("A button State", aButton);
    }
}