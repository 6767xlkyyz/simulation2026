// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.SparkLowLevel.MotorType;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.DeviceID;
import frc.robot.Constants.TransferConfig;
import frc.robot.Constants.TransferConstant;

public class Transfer extends SubsystemBase {
  private SparkMax TransferMotor_L = new SparkMax(DeviceID.TransferID, MotorType.kBrushed);
  private SparkMax TransferMotor_R = new SparkMax(DeviceID.TransferID, MotorType.kBrushed);

  /** Creates a new Trainlate. */
  public Transfer() {
    TransferMotor_L.configure(TransferConfig.config(true), ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
    TransferMotor_R.configure(TransferConfig.config(true), ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);

  }

  public void run() {
    TransferMotor_L.setVoltage(TransferConstant.ROLLING_VOLTAGE);
    TransferMotor_R.setVoltage(TransferConstant.ROLLING_VOLTAGE);
  }

  public void stop() {
    TransferMotor_L.stopMotor();
    TransferMotor_R.stopMotor();

  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }
}
