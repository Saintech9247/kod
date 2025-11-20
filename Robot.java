// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.wpilibj.TimedRobot;
import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj.drive.DifferentialDrive;
import edu.wpi.first.wpilibj.motorcontrol.MotorController;

public class Robot extends TimedRobot { 
 
  // ==== CAN Spark Max Motors (BRUSHED) ====
  private final CANSparkMax m_LUMotor = new CANSparkMax(33, MotorType.kBrushed);
  private final CANSparkMax m_LDMotor = new CANSparkMax(20, MotorType.kBrushed);
  private final CANSparkMax m_RUMotor = new CANSparkMax(18, MotorType.kBrushed);
  private final CANSparkMax m_RDMotor = new CANSparkMax(17, MotorType.kBrushed);
  private MotorController m_rightGroup;
  private MotorController m_leftGroup;


    
  
     // Method to set the right side motors
      public void setRightMotorSpeed(double speed) {
        m_RUMotor.set(speed);
        m_RDMotor.set(speed);
    }
  
    // Method to set the left side motors
    public void setLeftMotorSpeed(double speed) {
        m_LDMotor.set(speed);
        m_LUMotor.set(speed);
    }

    @Override
  public void robotInit() {
    // BURASI ÇOK ÖNEMLİ
    m_driverController = new XboxController(0);  // 0 = Driver Station'daki ilk gamepad

    
  }
    
    private final DifferentialDrive m_robotDrive =
    new DifferentialDrive(m_leftGroup, m_rightGroup);
        private XboxController m_driverController;
    

       
      @Override
      public void teleopPeriodic() {
        
        double leftSpeed = -m_driverController.getLeftY();
    double rightSpeed = -m_driverController.getRightY();
    m_robotDrive.tankDrive(leftSpeed, rightSpeed);
  }//teleop periodic

 

  
}