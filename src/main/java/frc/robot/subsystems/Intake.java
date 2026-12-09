// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.ctre.phoenix6.hardware.TalonFX;
import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.TalonIntakeConfig;
import frc.robot.Constants.DeviceID;
import frc.robot.Constants.IntakeConstant;
import frc.robot.Constants.SparkMaxIntakeConfig;

public class Intake extends SubsystemBase {
  /** Creates a new Intake. */
  private TalonFX IntakeIn = new TalonFX(DeviceID.IntakeIn_ID);
  private SparkMax IntakeMove_A = new SparkMax(DeviceID.IntakeMove_A_ID, MotorType.kBrushed);
  private SparkMax IntakeMove_B = new SparkMax(DeviceID.IntakeMove_B_ID, MotorType.kBrushed);

  public Intake() {
    IntakeIn.getConfigurator().apply(TalonIntakeConfig.intakeConfig(true)); 
    IntakeMove_A.configure(SparkMaxIntakeConfig.config(true), ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
    IntakeMove_B.configure(SparkMaxIntakeConfig.config(true), ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);//turn IDK
  }

  public void runIn() {
    IntakeIn.setVoltage(IntakeConstant.ROLLING_VOLTAGE_IN);
  }

  public void MoveRunForward() {
    IntakeMove_A.setVoltage(IntakeConstant.MOVE_A_FORWARD_SPEED);
    IntakeMove_B.setVoltage(IntakeConstant.MOVE_A_REAR_SPEED);
  }

  public void MoveRunRear() {
    IntakeMove_A.setVoltage(IntakeConstant.MOVE_B_FORWARD_SPEED);
    IntakeMove_B.setVoltage(IntakeConstant.MOVE_B_REAR_SPEED);
  }


  public void stopRollerIn() {
    IntakeIn.stopMotor();
  }

  public void stopRollerMove() {
    IntakeMove_A.stopMotor();
    IntakeMove_B.stopMotor();
 }
  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }
}
