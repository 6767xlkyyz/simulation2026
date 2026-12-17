// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.ctre.phoenix6.hardware.TalonFX;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.TalonIntakeConfig;
import frc.robot.Constants.DeviceID;
import frc.robot.Constants.IntakeConstant;

public class Intake extends SubsystemBase {
  /** Creates a new Intake. */
  private TalonFX IntakeIn = new TalonFX(DeviceID.IntakeIn_ID);
  private TalonFX IntakeMove = new TalonFX(DeviceID.IntakeMove_ID);

  public Intake() {
    IntakeIn.getConfigurator().apply(TalonIntakeConfig.intakeConfig(true,false)); 
    IntakeMove.getConfigurator().apply(TalonIntakeConfig.intakeConfig(true,true));
  }

  public void runIn() {
    IntakeIn.setVoltage(IntakeConstant.ROLLING_VOLTAGE_IN);
  }

  public void MoveRunForward() {
    IntakeMove.setVoltage(IntakeConstant.MOVE_FORWARD_VOLTAGE);
  }

  public void MoveRunRear() {
    IntakeMove.setVoltage(IntakeConstant.MOVE_FORWARD_VOLTAGE);
  }

  public void stopRollerIn() {
    IntakeIn.stopMotor();
  }

  public void stopRollerMove() {
    IntakeMove.stopMotor();
 }
  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }
}
