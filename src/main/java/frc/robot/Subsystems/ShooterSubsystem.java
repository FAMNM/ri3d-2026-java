// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.Subsystems;

import com.ctre.phoenix6.configs.Slot0Configs;
import com.ctre.phoenix6.controls.Follower;
import com.ctre.phoenix6.controls.VelocityVoltage;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.MotorArrangementValue;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants;

public class ShooterSubsystem extends SubsystemBase {
  SparkMax indexMotor;
  TalonFX shootMotor;
  TalonFX followShootMotor;
  VelocityVoltage request = new VelocityVoltage(0).withSlot(0);

  public ShooterSubsystem() {
    indexMotor = new SparkMax(Constants.indexMotorID, MotorType.kBrushless);
    shootMotor = new TalonFX(Constants.shootMotorID);
    followShootMotor = new TalonFX(Constants.followShootMotor);

    followShootMotor.setControl(new Follower(Constants.shootMotorID, true));

    Slot0Configs configs = new Slot0Configs();
    configs.kS = 0.1;
    configs.kV = 0.12;
    configs.kP = 0.11;
    shootMotor.getConfigurator().apply(configs);
  }

  public void shoot(){
    if(Constants.shootSpeed - shootMotor.getVelocity().getValueAsDouble() < Constants.shootTolerance){
      indexMotor.set(Constants.indexSpeed);
    }else{
      shootMotor.setControl(request.withVelocity(Constants.shootSpeed).withFeedForward(0.5));
      indexMotor.set(0);
    }
  }

  public void endShoot(){
    shootMotor.setControl(request.withVelocity(0));
    indexMotor.set(0);
  }
}
