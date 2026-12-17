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
  private SparkMax Leader_TransferMotor_Left = new SparkMax(DeviceID.Transfer_Leader_ID, MotorType.kBrushed);
  private SparkMax Follower_TransferMotor_Right = new SparkMax(DeviceID.Transfer_Follower_ID, MotorType.kBrushed);
  /** Creates a new Trainlate. */
  public Transfer() {
    Leader_TransferMotor_Left.configure(TransferConfig.leader_config(), ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
    Follower_TransferMotor_Right.configure(TransferConfig.follower_config(), ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);

  }

  public void run() {
    Leader_TransferMotor_Left.setVoltage(TransferConstant.ROLLING_VOLTAGE);
    Follower_TransferMotor_Right.setVoltage(TransferConstant.ROLLING_VOLTAGE);

  }

  public void stop() {
    Leader_TransferMotor_Left.stopMotor();
    Follower_TransferMotor_Right.stopMotor();
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }
}
