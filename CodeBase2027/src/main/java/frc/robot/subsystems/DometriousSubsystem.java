// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

//NOTES
  // private is an access modifier, access modifiers are public, private or protected
 //private = no touch, public = touch, protected = helpers no touch
 // motor type is configuration, there are multiple ID's and thus it assigns a number for each ID
 // yellow lines are codes or whatever that are wasting space, not used
 //Im doing INTAke, hurray 
// creatimg a motor, motors (how robots will do something), neumatics is what we use, use 
//whatever motors
//periodic is continous running
//dots functianality of an object, motor is sparkmax, motor is the obect, parlmax is the name
//name will have many inputs like speed or velocity, period is access modifier.
//reset = get the example of the lift back to its netural, calls the recent function to reset
//WARNING motors dont have limits and will overwork themselves into breaking itself or others, add limits
//config files, config values = uppercase, screaming snakes
//variables = ykkkkkkk = variability
//


package frc.robot.subsystems;

import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;

import edu.wpi.first.wpilibj2.command.SubsystemBase;

public class DometriousSubsystem extends SubsystemBase {

  private SparkMax motor = new SparkMax(1, MotorType.kBrushless);
  // new variable under here
  private double speed = 0.5;

  /** Creates a new DometriousSubsystem. */
  public DometriousSubsystem() {}
//
  @Override
  public void periodic() {
    motor.set(speed);
    // This method will be called once per scheduler run
  }  

public void setMotorSpeed(double newSpeed) {
  speed = newSpeed;
  // made to change continously so when the configuration of speed occurs then it can change propiately
  //plan for future, variable
}


}



