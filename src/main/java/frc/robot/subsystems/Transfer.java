// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.ctre.phoenix.motorcontrol.ControlMode;
import com.ctre.phoenix.motorcontrol.FollowerType;
import com.ctre.phoenix.motorcontrol.NeutralMode;
import com.ctre.phoenix.motorcontrol.can.WPI_VictorSPX;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.DeviceIDs;
import frc.robot.Constants.TransferConstant;

public class Transfer extends SubsystemBase {
  private WPI_VictorSPX Leader_TransferMotor_Left = new WPI_VictorSPX(DeviceIDs.Transfer_Leader_ID);
  private WPI_VictorSPX Follower_TransferMotor_Right = new WPI_VictorSPX(DeviceIDs.Transfer_Follower_ID);
  /** Creates a new Trainlate. */
  public Transfer() {
    //Leader_TransferMotor_Left.
    Follower_TransferMotor_Right.follow(Leader_TransferMotor_Left, FollowerType.AuxOutput1);
    Leader_TransferMotor_Left.setNeutralMode(NeutralMode.Brake);
    Leader_TransferMotor_Left.setInverted(TransferConstant.INVERTED);
  }

  // TODO: test the transfer proper voltage
  public void run() {
    Leader_TransferMotor_Left.set(ControlMode.PercentOutput, TransferConstant.ROLLING_SPEED);
    Follower_TransferMotor_Right.set(ControlMode.Follower, DeviceIDs.Transfer_Follower_ID);

  }

  public void stop() {
    Leader_TransferMotor_Left.set(ControlMode.PercentOutput, TransferConstant.STOP_ROLLING);
    Follower_TransferMotor_Right.set(ControlMode.Follower, DeviceIDs.Transfer_Follower_ID);
  }

  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }
}