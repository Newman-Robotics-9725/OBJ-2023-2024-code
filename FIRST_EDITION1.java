// package org.firstinspires.ftc.teamcode.2023;
// 
// import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
// import com.qualcomm.robotcore.eventloop.opmode.Disabled;
// import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// import com.qualcomm.robotcore.hardware.DcMotor;
// import com.qualcomm.robotcore.util.ElapsedTime;
// 
// /*
//  * This OpMode illustrates the concept of driving a path based on time.
//  * The code is structured as a LinearOpMode
//  *
//  * The code assumes that you do NOT have encoders on the wheels,
//  *   otherwise you would use: RobotAutoDriveByEncoder;
//  *
//  *   The desired path in this example is:
//  *   - Drive forward for 3 seconds
//  *   - Spin right for 1.3 seconds
//  *   - Drive Backward for 1 Second
//  *
//  *  The code is written in a simple form with no optimizations.
//  *  However, there are several ways that this type of sequence could be streamlined,
//  *
//  * Use Android Studio to Copy this Class, and Paste it into your team's code folder with a new name.
//  * Remove or comment out the @Disabled line to add this OpMode to the Driver Station OpMode list
//  */
// 
// @Autonomous(name="Julian_Auto_Drivebytime", group="Test Robot")
// @Disabled
// public class Cooke_test1_AutoDrive extends LinearOpMode {
// 
//     /* Declare OpMode members. */
//     // Robot name is powerClaw
//     Julian_Bot_Hardware  powerClaw = new Julian_Bot_Hardware(this); // use hardware file
// 
//     private ElapsedTime     runtime = new ElapsedTime();
// 
// 
//     static final double     FORWARD_SPEED = 0.5;
//     static final double     TURN_SPEED    = 0.5;
// 
//     @Override
//     public void runOpMode() {
// 
//         // Initialize the drive system variables.
//         // The init() method of the hardware file does it all here
//         powerClaw.init();
// 
//         // Send telemetry message to signify robot waiting;
//         telemetry.addData("Status", "Ready to run");    //
//         telemetry.update();
// 
//         // Wait for the game to start (driver presses PLAY)
//         waitForStart();
// 
//         // Step through each leg of the path, ensuring that the Auto mode has not been stopped along the way
// 
//         // Step 1:  Drive forward for 3 seconds
//         powerClaw.driveRobot(FORWARD_SPEED, 0, 0); // set drive in axial direction at 0.5 power
//         runtime.reset();
//         while (opModeIsActive() && (runtime.seconds() < 2.3)) {
//             telemetry.addData("Path", "Leg 1: %4.1f S Elapsed", runtime.seconds());
//             telemetry.update();
//         }
// 
//         // Step 2:  Spin right for 1.6 seconds
//         powerClaw.driveRobot(0, 0, TURN_SPEED); // note: turn CLOCKWISE
//         //powerClaw.driveRobot(0, 0, -TURN_SPEED); // note: turn Counter-CLOCKWISE
//         runtime.reset();
//         while (opModeIsActive() && (runtime.seconds() < 0.75)) {
//             telemetry.addData("Path", "Leg 2: %4.1f S Elapsed", runtime.seconds());
//             telemetry.update();
//         }
//         
//         // Step 3:  After Turning,  Drive forward for 3 seconds
//         powerClaw.driveRobot(FORWARD_SPEED, 0, 0); // set drive in axial direction at 0.5 power
//         runtime.reset();
//         while (opModeIsActive() && (runtime.seconds() < 2.5)) {
//             telemetry.addData("Path", "Leg 1: %4.1f S Elapsed", runtime.seconds());
//             telemetry.update();
//         }
// 
//         // // Step 3:  Drive Backward for 1 Second
//         // leftDrive.setPower(-FORWARD_SPEED);
//         // rightDrive.setPower(-FORWARD_SPEED);
//         // runtime.reset();
//         // while (opModeIsActive() && (runtime.seconds() < 1.0)) {
//         //     telemetry.addData("Path", "Leg 3: %4.1f S Elapsed", runtime.seconds());
//         //     telemetry.update();
//         // }
// 
//         // Step 4:  Stop
//         powerClaw.driveRobot(0, 0, 0);
// 
//         telemetry.addData("Path", "Complete");
//         telemetry.update();
//         sleep(1000);
//     }
// }
// 