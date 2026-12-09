// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class LaunchSubSystem extends SubsystemBase {

  private SparkMax motor = new SparkMax(1, MotorType.kBrushless);

  private double speed = 0.5; // Example speed value

  /** Creates a new LaunchSubSystem. */
  public LaunchSubSystem() {}

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
    motor.set(speed); // Example usage - replace with actual logic
  }

  public void setMotorSpeed(double newSpeed) {
    speed = newSpeed;
  }
}
