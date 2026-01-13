// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.Subsystems;

import com.revrobotics.spark.SparkClosedLoopController;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkBase.ControlType;
import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.ClosedLoopConfig;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.config.ClosedLoopConfig.FeedbackSensor;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;

public class ClimbSubsystem extends SubsystemBase {
  SparkMax climbMotor;
  SparkClosedLoopController controller;
  public ClimbSubsystem() {
    climbMotor = new SparkMax(Constants.climbMotorID, MotorType.kBrushless);

    SparkMaxConfig motorConfig = new SparkMaxConfig();
    motorConfig.closedLoop.feedbackSensor(FeedbackSensor.kPrimaryEncoder)
               .p(0.5).i(0).d(4)
               .outputRange(-1, 1);
    climbMotor.configure(motorConfig, ResetMode.kResetSafeParameters, PersistMode.kNoPersistParameters);
    controller = climbMotor.getClosedLoopController();
  }

  public void retractClimber(){
    controller.setReference(Constants.retractClimber, ControlType.kPosition);
  }

  public void extendClimber(){
    controller.setReference(Constants.extendClimber, ControlType.kPosition);
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }
}

