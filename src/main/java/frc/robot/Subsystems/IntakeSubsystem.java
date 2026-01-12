// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.Subsystems;

import com.revrobotics.spark.ClosedLoopSlot;
import com.revrobotics.spark.SparkClosedLoopController;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkBase.ControlType;
import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.config.SparkMaxConfig;
import com.revrobotics.spark.config.ClosedLoopConfig.FeedbackSensor;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;

public class IntakeSubsystem extends SubsystemBase {
  SparkMax extMotor;
  SparkMax intMotor;
  SparkClosedLoopController controller;

  //Unnecessary enum
  public enum intakeState {
    IN,
    OUT
  };

  intakeState currState = intakeState.IN;

  public IntakeSubsystem() {
    extMotor = new SparkMax(Constants.extMotorID, MotorType.kBrushless);
    intMotor = new SparkMax(Constants.intMotorID, MotorType.kBrushless);

    SparkMaxConfig motorConfig = new SparkMaxConfig();
    motorConfig.closedLoop
      .feedbackSensor(FeedbackSensor.kPrimaryEncoder)
      .p(0.3).i(0).d(3)
      .outputRange(-1, 1);
      extMotor.configure(motorConfig, ResetMode.kResetSafeParameters, PersistMode.kNoPersistParameters);

    controller = extMotor.getClosedLoopController();
  }

  public void intake(){
    if(currState == intakeState.IN){
      setExt(intakeState.OUT);
    }else{
      intMotor.set(Constants.intakeSpeed);
    }
  }

  public void stopIntake(){
    intMotor.set(0);
  }

  public void setExt(intakeState state){
    switch(state){
      case IN:
        controller.setReference(Constants.intakeInEncoder, ControlType.kPosition, ClosedLoopSlot.kSlot0);
        currState = intakeState.IN;
        break;
      case OUT:
        controller.setReference(Constants.intakeOutEncoder, ControlType.kPosition, ClosedLoopSlot.kSlot0);
        currState = intakeState.OUT;
        break;
    }
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }
}
