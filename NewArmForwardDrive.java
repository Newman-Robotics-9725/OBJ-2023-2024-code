// /*yright (c) 2021 FIRST. All rights reserved.
//import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
//import com.qualcomm.robotcore.eventloop.opmode.Disabled;
//import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
//import com.qualcomm.robotcore.util.ElapsedTime;
//import com.qualcomm.robotcore.hardware.DcMotor;
//import com.qualcomm.robotcore.hardware.Servo;
// import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// import com.qualcomm.robotcore.eventloop.opmode.Disabled;
// import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// import com.qualcomm.robotcore.util.ElapsedTime;
// import com.qualcomm.robotcore.hardware.DcMotor;
// import com.qualcomm.robotcore.hardware.Servo;
// import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// import com.qualcomm.robotcore.eventloop.opmode.Disabled;
// import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// import com.qualcomm.robotcore.util.ElapsedTime;
// import com.qualcomm.robotcore.hardware.DcMotor;
// import com.qualcomm.robotcore.hardware.Servo;
// import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// import com.qualcomm.robotcore.eventloop.opmode.Disabled;
// import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// import com.qualcomm.robotcore.util.ElapsedTime;
// import com.qualcomm.robotcore.hardware.DcMotor;
// import com.qualcomm.robotcore.hardware.Servo;
// import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// import com.qualcomm.robotcore.eventloop.opmode.Disabled;
// import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// import com.qualcomm.robotcore.util.ElapsedTime;
// import com.qualcomm.robotcore.hardware.DcMotor;
// import com.qualcomm.robotcore.hardware.Servo;
// import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
// import com.qualcomm.robotcore.eventloop.opmode.Disabled;
// import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// import com.qualcomm.robotcore.util.ElapsedTime;
// import com.qualcomm.robotcore.hardware.DcMotor;
// import com.qualcomm.robotcore.hardware.Servo;
// import com.qualcomm.robotcore.eventloop.opmode.Disabled;
// import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
// import com.qualcomm.robotcore.util.ElapsedTime;
// import com.qualcomm.robotcore.hardware.DcMotor;
// import com.qualcomm.robotcore.hardware.Servo;
// 
// 
// istribution and use in source and binary forms, with or without modification,
//  permitted (subject to the limitations in the disclaimer below) provided that
//  following conditions are met:
// 
// istributions of source code must retain the above copyright notice, this list
// conditions and the following disclaimer.
// 
// istributions in binary form must reproduce the above copyright notice, this
// t of conditions and the following disclaimer in the documentation and/or
// er materials provided with the distribution.
// 
// ther the name of FIRST nor the names of its contributors may be used to endorse or
// mote products derived from this software without specific prior written permission.
// 
// EXPRESS OR IMPLIED LICENSES TO ANY PARTY'S PATENT RIGHTS ARE GRANTED BY THIS
// ENSE. THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS
//  IS" AND ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO,
//  IMPLIED WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE
//  DISCLAIMED. IN NO EVENT SHALL THE COPYRIGHT OWNER OR CONTRIBUTORS BE LIABLE
//  ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR CONSEQUENTIAL
// AGES (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF SUBSTITUTE GOODS OR
// VICES; LOSS OF USE, DATA, OR PROFITS; OR BUSINESS INTERRUPTION) HOWEVER
// SED AND ON ANY THEORY OF LIABILITY, WHETHER IN CONTRACT, STRICT LIABILITY,
// TORT (INCLUDING NEGLIGENCE OR OTHERWISE) ARISING IN ANY WAY OUT OF THE USE
// THIS SOFTWARE, EVEN IF ADVISED OF THE POSSIBILITY OF SUCH DAMAGE.
// 
// 
// e org.firstinspires.ftc.teamcode;
// 
//  com.qualcomm.robotcore.eventloop.opmode.Disabled;
//  com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;
//  com.qualcomm.robotcore.eventloop.opmode.TeleOp;
//  com.qualcomm.robotcore.hardware.DcMotor;
//  com.qualcomm.robotcore.util.ElapsedTime;
//  com.qualcomm.robotcore.hardware.Servo;
// 
// 
// s file contains an example of a Linear "OpMode".
// OpMode is a 'program' that runs in either the autonomous or the teleop period of an FTC match.
//  names of OpModes appear on the menu of the FTC Driver Station.
// n a selection is made from the menu, the corresponding OpMode is executed.
// 
// s particular OpMode illustrates driving a 4-motor Omni-Directional (or Holonomic) robot.
// s code will work with either a Mecanum-Drive or an X-Drive train.
// h of these drives are illustrated at https://gm0.org/en/latest/docs/robot-design/drivetrains/holonomic.html
// e that a Mecanum drive must display an X roller-pattern when viewed from above.
// 
// o note that it is critical to set the correct rotation direction for each motor.  See details below.
// 
// onomic drives provide the ability for the robot to move in three axes (directions) simultaneously.
// h motion axis is controlled by one Joystick axis.
// 
// Axial:    Driving forward and backward               Left-joystick Forward/Backward
// Lateral:  Strafing right and left                     Left-joystick Right and Left
// Yaw:      Rotating Clockwise and counter clockwise    Right-joystick Right and Left
// 
// s code is written assuming that the right-side motors need to be reversed for the robot to drive forward.
// n you first test your robot, if it moves backward when you push the left stick forward, then you must flip
//  direction of all 4 motors (see code below).
// 
//  Android Studio to Copy this Class, and Paste it into your team's code folder with a new name.
// ove or comment out the @Disabled line to add this OpMode to the Driver Station OpMode list
// */
// 
// @TeleOp(name="Slower_Julian_FIRST_EDITION!", group="Linear OpMode")
// @Disabled
//  class FIRST_EDITION1_slower extends LinearOpMode {
// 
//  Declare OpMode members for each of the 4 motors.
// ivate ElapsedTime runtime = new ElapsedTime();
// ivate DcMotor leftFrontDrive = null;
// ivate DcMotor leftBackDrive = null;
// ivate DcMotor rightFrontDrive = null;
// ivate DcMotor rightBackDrive = null;
// ivate DcMotor rightarm = null; 
// ivate DcMotor leftarm = null;
// atic final double INCREMENT   = 0.05;     // amount to slew servo each CYCLE_MS cycle
// atic final int    CYCLE_MS    =   50;     // period of each cycle
// atic final double MAX_POS     =  0.5;     // Maximum rotational position
// atic final double MIN_POS     =  0.0;     // Minimum rotational position
// atic final double MAX_POS3     =  0.4;     // Maximum rotational position
// atic final double MIN_POS3     =  0.0;     // Minimum rotational position
// atic final double MAX_POS2     =  1.0;     // Maximum rotational position
// atic final double MIN_POS2     =  0.0;     // Minimum rotational position
// atic final double INCREMENT2   = 0.05;     // amount to slew servo each CYCLE_MS cycle
// 
//  Define class members
// rvo   servo;
// rvo   servo2;
// rvo   servo3;
// uble  position = (MAX_POS - MIN_POS) / 2; // Start at halfway position
// uble  position2 = (MAX_POS2 - MIN_POS2) / 2;
// uble  position3 = (MAX_POS3 - MIN_POS3) / 2;
// double powermotor = .6;
// double powermoter2 = -.6;
//  boolean rampUp = gamepad1.left_trigger > 0.8;
//  boolean rampDown = gamepad1.right_trigger > 0.8;
// 
// verride
// blic void runOpMode() {
//   
//   // Initialize the hardware variables. Note that the strings used here must correspond
//   // to the names assigned during the robot configuration step on the DS or RC devices.
//   leftFrontDrive  = hardwareMap.get(DcMotor.class, "drivefl");
//   leftBackDrive  = hardwareMap.get(DcMotor.class, "drivebl");
//   rightFrontDrive = hardwareMap.get(DcMotor.class, "drivefr");
//   rightBackDrive = hardwareMap.get(DcMotor.class, "drivebr");
//   leftarm = hardwareMap.get(DcMotor.class, "armbl");
//   rightarm = hardwareMap.get(DcMotor.class, "armbr");
//   // Connect to servo (Assume Robot Left Hand)
//   // Change the text in quotes to match any servo name on your robot.
//   servo = hardwareMap.get(Servo.class, "rclaw");
//   servo2 = hardwareMap.get(Servo.class, "lclaw");
//   servo3 = hardwareMap.get(Servo.class, "yuta");
// 
//   // ########################################################################################
//   // !!!            IMPORTANT Drive Information. Test your motor directions.            !!!!!
//   // ########################################################################################
//   // Most robots need the motors on one side to be reversed to drive forward.
//   // The motor reversals shown here are for a "direct drive" robot (the wheels turn the same direction as the motor shaft)
//   // If your robot has additional gear reductions or uses a right-angled drive, it's important to ensure
//   // that your motors are turning in the correct direction.  So, start out with the reversals here, BUT
//   // when you first test your robot, push the left joystick forward and observe the direction the wheels turn.
//   // Reverse the direction (flip FORWARD <-> REVERSE ) of any wheel that runs backward
//   // Keep testing until ALL the wheels move the robot forward when you push the left joystick forward.
//   leftFrontDrive.setDirection(DcMotor.Direction.REVERSE);
//   leftBackDrive.setDirection(DcMotor.Direction.REVERSE);
//   rightFrontDrive.setDirection(DcMotor.Direction.FORWARD);
//   rightBackDrive.setDirection(DcMotor.Direction.FORWARD);
//   rightarm.setDirection(DcMotor.Direction.REVERSE);
//   leftarm.setDirection(DcMotor.Direction.REVERSE);
//   
// 
//   // Wait for the game to start (driver presses PLAY)
//   telemetry.addData("Status", "Initialized");
//   telemetry.addData(">", "Press Start to scan Servo." );
//   telemetry.update();
//   
//   waitForStart();
//   runtime.reset();
// 
//   // Scan servo till stop pressed.
//   while(opModeIsActive()){
//       
//       boolean rampLunch = gamepad1.left_bumper;
//       boolean rampUp = gamepad1.right_bumper;
//       //boolean rampDown = gamepad1.right_bumber;
// 
//       // slew the servo, according to the rampUp (direction) variable.
//       if (rampUp) {
//           // Keep stepping up until we hit the max value.
//           position += INCREMENT ;
//           if (position >= MAX_POS ) {
//               position = MAX_POS;
//               rampUp = !rampUp;   // Switch ramp direction
//           }
//       } else {
//           // Keep stepping down until we hit the min value.
//           position -= INCREMENT ;
//           if (position <= MIN_POS ) {
//               position = MIN_POS;
//               rampUp = !rampUp;  // Switch ramp direction
//           }
//       }
//       
//       if (rampLunch) {
//           // Keep stepping up until we hit the max value.
//           position2 += INCREMENT2 ;
//           if (position2 >= MAX_POS2 ) {
//               position2 = MAX_POS2;
//               rampUp = !rampUp;   // Switch ramp direction
//           }
//       } 
//       else {
//           // Keep stepping down until we hit the min value.
//           position2 -= INCREMENT2 ;
//           if (position2 <= MIN_POS2 ) {
//               position2 = MIN_POS2;
//               rampUp = !rampUp;  // Switch ramp direction
//           }
//       }
//   
//       double max;
// 
//       // POV Mode uses left joystick to go forward & strafe, and right joystick to rotate.
//       double axial   = -gamepad1.left_stick_y;  // Note: pushing stick forward gives negative value
//       double lateral =  gamepad1.left_stick_x;
//       double yaw     =  gamepad1.right_stick_x;
//       //changes powe
//       boolean up_pow  =  gamepad1.dpad_up;
//       boolean down_pow = gamepad1.dpad_down;
//       boolean arm_control = gamepad1.dpad_right;
//       boolean no_arm_control = gamepad1.dpad_right;
//       boolean slow   =  gamepad1.a;
//       boolean arm    =  gamepad1.right_trigger > 0.8; 
//       boolean arm2    =  gamepad1.left_trigger > 0.8;
//       
//       if (arm_control){
//           boolean X = true;
//       }
// 
//       // Combine the joystick requests for each axis-motion to determine each wheel's power.
//       // Set up a variable for each drive wheel to save the power level for telemetry.
//       double leftFrontPower  = axial + lateral + yaw;
//       double rightFrontPower = axial - lateral - yaw;
//       double leftBackPower   = axial - lateral + yaw;
//       double rightBackPower  = axial + lateral - yaw;
//       
// 
//       // Normalize the values so no wheel power exceeds 100%
//       // This ensures that the robot maintains the desired motion.
//       max = Math.max(Math.abs(leftFrontPower), Math.abs(rightFrontPower));
//       max = Math.max(max, Math.abs(leftBackPower));
//       max = Math.max(max, Math.abs(rightBackPower));
// 
//       if (max > 1.0) {
//           leftFrontPower  = leftFrontPower/max;
//           rightFrontPower /= max;
//           leftBackPower   /= max;
//           rightBackPower  /= max;
//       }
// 
//       // This is test code:
//       //
//       // Uncomment the following code to test your motor directions.
//       // Each button should make the corresponding motor run FORWARD.
//       //   1) First get all the motors to take to correct positions on the robot
//       //      by adjusting your Robot Configuration if necessary.
//       //   2) Then make sure they run in the correct direction by modifying the
//       //      the setDirection() calls above.
//       // Once the correct motors move in the correct direction re-comment this code.
// 
//       /*
//       leftFrontPower  = gamepad1.x ? 1.0 : 0.0;  // X gamepad
//       leftBackPower   = gamepad1.a ? 1.0 : 0.0;  // A gamepad
//       rightFrontPower = gamepad1.y ? 1.0 : 0.0;  // Y gamepad
//       rightBackPower  = gamepad1.b ? 1.0 : 0.0;  // B gamepad
//       */
// 
//       // Send calculated power to wheels
//       if (slow) {
//           leftFrontDrive.setPower(leftFrontPower/4);
//           rightFrontDrive.setPower(rightFrontPower/4);
//           leftBackDrive.setPower(leftBackPower/4);
//           rightBackDrive.setPower(-rightBackPower/4);
//           
//       }
//       
//       else {
//           leftFrontDrive.setPower(leftFrontPower/2);
//           rightFrontDrive.setPower(rightFrontPower/2);
//           leftBackDrive.setPower(leftBackPower/2);
//           rightBackDrive.setPower(-rightBackPower/2);
//       }
//       
//       double powermotor = .6;
//       double powermoter2 = -.6;
//       
//       if(up_pow ){
//       powermotor += .1;
//       powermoter2 += .1;
//       }
//       
//       if(down_pow ){
//       powermotor -= .1;
//       powermoter2 -= .1;
//       }
//       
//       if (arm) {
//           leftarm.setPower(powermotor);
//           rightarm.setPower(powermoter2);
//       } 
//       else if (arm2) {
//           leftarm.setPower(powermoter2);
//           rightarm.setPower(powermotor);
//       }
//       
//       else {
//           leftarm.setPower(0.2);
//           rightarm.setPower(0.2);
//           
//           //if (arm_control) {
//              // leftarm.setPower(0.2);
//              // rightarm.setPower(0.2);
//          // }
//           //else {
//              // leftarm.setPower(0);
//              // rightarm.setPower(0);
//          // }
//       }
// 
//       // Show the elapsed game time and wheel power.
//       telemetry.addData("Status", "Run Time: " + runtime.toString());
//       telemetry.addData("Front left/Right", "%4.2f, %4.2f", leftFrontPower, rightFrontPower);
//       telemetry.addData("Back  left/Right", "%4.2f, %4.2f", leftBackPower, rightBackPower);
//       telemetry.addData("slow", slow);
//       // Display the current value
//       telemetry.addData("Servo Position", "%5.2f", position);
//       telemetry.addData("Arm true", arm);
//       telemetry.addData("Arm2 true", arm2);
//       telemetry.addData(">", "Press Stop to end test." );
// 
//       // Set the servo to the new position and pause;
//       servo.setPosition(0.2-position);
//       servo2.setPosition(position);
//       servo3.setPosition(position2);
//       sleep(CYCLE_MS);
//       idle();
//   }
// 
//   //Signal done;
//   telemetry.addData(">", "Done");
//   telemetry.update();
//   }
// 
// 
