// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import edu.wpi.first.math.controller.PIDController;
import edu.wpi.first.wpilibj.ADXRS450_Gyro;
import edu.wpi.first.wpilibj.Encoder;
import edu.wpi.first.wpilibj.motorcontrol.Talon;
import edu.wpi.first.wpilibj.simulation.ADXRS450_GyroSim;
import edu.wpi.first.wpilibj.simulation.EncoderSim;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.StartEndCommand;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.RobotContainer;
import frc.robot.Constants.OperatorConstants;

public class DriveTrain extends SubsystemBase {
  /** Creates a new ExampleSubsystem. */
  public DriveTrain() {}

  public Talon FLMotor = new Talon(OperatorConstants.FL_PWM);
  public Talon FRMotor = new Talon(OperatorConstants.FR_PWM);
  public Talon BLMotor = new Talon(OperatorConstants.BL_PWM);
  public Talon BRMotor = new Talon(OperatorConstants.BR_PWM);


  public PIDController PID = new PIDController(0, 0, 0);
  public ADXRS450_Gyro gyro = new ADXRS450_Gyro(); 
  //is actual gyroscope but for sim
  //you need to use a different class
  public ADXRS450_GyroSim Gryo = new ADXRS450_GyroSim(gyro);

  public Encoder encoder = new Encoder(0, 1);
  public EncoderSim encoderSim = new EncoderSim(encoder);

  public double simulatedRotations = 0.0;

  // public void encoder(){
  //   rotations += Math.abs(FLMotor.get())*0.1;
  //   encoderSim.setCount((int) rotations);

    // rotations += Math.abs(FLMotor.get()) * 0.1;
    // encoderSim.setCount((int) (rotations * 360));

//  }

public double getSimulatedRotations() {
    return simulatedRotations;
}

public void updateEncoderSim() {
    simulatedRotations += Math.abs(FLMotor.get()) * 0.03;
}
  public void leader(){
    FLMotor.addFollower(BLMotor);
    FRMotor.addFollower(BRMotor);
  }

  public void drive(double driveSpeed, double rotationSpeed){
    FLMotor.set(driveSpeed + rotationSpeed);
    FRMotor.set(driveSpeed - rotationSpeed);
  }

  public void stop(){
    FLMotor.stopMotor();
    FRMotor.stopMotor();
  }



  public void telemetry(){
    SmartDashboard.putNumber("Telemetry/FRVoltage", FRMotor.getVoltage());
    SmartDashboard.putNumber("Telemetry/FLVoltage", FLMotor.getVoltage());
    SmartDashboard.putNumber("Telemetry/BRVoltage", BRMotor.getVoltage());
    SmartDashboard.putNumber("Telemetry/BLVoltage", BLMotor.getVoltage());
    SmartDashboard.putNumber("Telemetry/Robot Drive Speed", RobotContainer.speedY);
    SmartDashboard.putNumber("Telemetry/Robot Rotation Speed", RobotContainer.speedX);
    SmartDashboard.putBoolean("Telemetry/Task 2", true);
    SmartDashboard.putBoolean("Telemetry/E-Stop", RobotContainer.emergencyStop);
    SmartDashboard.putNumber("Telemetry/Encoder Rotations", encoderSim.getCount());
    SmartDashboard.putNumber("Telemetry/Simulated Rotations", getSimulatedRotations());

  }


  /**
   * Example command factory method.
   *
   * @return a command
   */
  public Command exampleMethodCommand() {
    // Inline construction of command goes here.
    // Subsystem::RunOnce implicitly requires `this` subsystem.
    return runOnce(
        () -> {
          /* one-time action goes here */
          new StartEndCommand(() -> {FLMotor.set(-12); FRMotor.set(-12);}, () -> {FLMotor.set(0); FRMotor.set(0);}, this).withTimeout(5);
        });
  }

  /**
   * An example method querying a boolean state of the subsystem (for example, a digital sensor).
   *
   * @return value of some boolean subsystem state, such as a digital sensor.
   */

      
  
  
  public boolean exampleCondition() {
    // Query some boolean state, such as a digital sensor.
    return false;
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }

  @Override
  public void simulationPeriodic() {
    // This method will be called once per scheduler run during simulation
  }
}
