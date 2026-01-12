// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import com.ctre.phoenix6.swerve.SwerveRequest;

import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.wpilibj.RobotController;
import edu.wpi.first.wpilibj.TimedRobot;
import edu.wpi.first.wpilibj.Timer;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.CommandScheduler;
import frc.robot.Subsystems.ShooterSubsystem;
import frc.robot.Subsystems.Swerve.CommandSwerveDrivetrain;

public class Robot extends TimedRobot {
  private Command m_autonomousCommand;

  private final RobotContainer m_robotContainer;
  private Timer timerTime = new Timer();

  public Robot() {
    m_robotContainer = new RobotContainer();
  }

  @Override
  public void robotPeriodic() {
    CommandScheduler.getInstance().run(); 
  }

  @Override
  public void disabledInit() {}

  @Override
  public void disabledPeriodic() {}

  @Override
  public void disabledExit() {}

  @Override
  public void autonomousInit() {
    CommandSwerveDrivetrain m_drivetrain = m_robotContainer.drivetrain;
    m_autonomousCommand = (m_drivetrain.applyRequest(() ->
      m_robotContainer.drive.withVelocityX(1 * 10) // Drive forward with negative Y (forward)
          .withVelocityY(0 * 10) // Drive left with negative X (left)
    )).withTimeout(0.1);

    if (m_autonomousCommand != null) {
      m_autonomousCommand.schedule();
    }

    timerTime.restart();
    timerTime.stop();
  }

  private boolean t = false;
  private boolean a = false;
  private static double microTime(double seconds) {
      return seconds * 1000000;
  }
  
  long initTime = 0;
  @Override
  public void autonomousPeriodic() {
    if (initTime == 0) {
      initTime = RobotController.getFPGATime();
    }
    CommandSwerveDrivetrain m_drivetrain = m_robotContainer.drivetrain;
    //ShooterSubsystem m_Subsystem = m_robotContainer.shooter;
    SwerveRequest.PointWheelsAt point = m_robotContainer.point;

    // double millisecondsToRun = microTime(2);

    // if (RobotController.getTime() - initTime <= millisecondsToRun){
    //   System.out.println(RobotController.getTime() - initTime);
      
    //   return;
    // }
  }

  @Override
  public void autonomousExit() {
    t = true;
    timerTime.restart();
    timerTime.stop();
  }

  @Override
  public void teleopInit() {
    if (m_autonomousCommand != null) {
      m_autonomousCommand.cancel();
    }
  }

  @Override
  public void teleopPeriodic() {}

  @Override
  public void teleopExit() {}

  @Override
  public void testInit() {
    CommandScheduler.getInstance().cancelAll();
  }

  @Override
  public void testPeriodic() {}

  @Override
  public void testExit() {}

  @Override
  public void simulationPeriodic() {}
}
