// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot.subsystems;

import com.ctre.phoenix6.hardware.TalonFX;
import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkMax;

import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.DeviceIDs;
import frc.robot.Constants.IntakeConfig;
import frc.robot.Constants.IntakeConstant;

public class Intake extends SubsystemBase {
  /** Creates a new Intake. */
  private SparkMax leader_IntakeMove_Left = new SparkMax(DeviceIDs.Leader_IntakeMove_Left_ID, SparkMax.MotorType.kBrushless);
  private SparkMax follower_IntakeMove_Right = new SparkMax(DeviceIDs.Follower_IntakeMove_Right_ID, SparkMax.MotorType.kBrushless);
  private TalonFX IntakeIn = new TalonFX(DeviceIDs.IntakeMove_ID);

  public Intake() {
    IntakeIn.getConfigurator().apply(IntakeConfig.Talon_intakeConfig(IntakeConstant.INTAKE_IN_isInverted, false));
    leader_IntakeMove_Left.configure(
      IntakeConfig.Spark_intakeConfig(IntakeConstant.INTAKE_MOVE_Left_isInverted, false), 
      ResetMode.kResetSafeParameters, 
      PersistMode.kPersistParameters
    );
    follower_IntakeMove_Right.configure(
      IntakeConfig.Spark_intakeConfig(IntakeConstant.INTAKE_MOVE_Right_isInverted, true), 
      ResetMode.kResetSafeParameters, 
      PersistMode.kPersistParameters
    );
  }

  // TODO: test the intake proper voltage
  public void runIn() {
    IntakeIn.setVoltage(IntakeConstant.ROLLING_VOLTAGE_IN);
  }

  public void stopRollerIn() {
    IntakeIn.stopMotor();
  }

  // TODO: test the intake move proper voltage
  public void MoveRunForward() {
    leader_IntakeMove_Left.setVoltage(IntakeConstant.MOVE_FORWARD_VOLTAGE);
    follower_IntakeMove_Right.setVoltage(IntakeConstant.MOVE_FORWARD_VOLTAGE);
  }

  public void stopRollerMove() {
    leader_IntakeMove_Left.stopMotor();
    follower_IntakeMove_Right.stopMotor();
 }
  @Override
  public void periodic() {
    // This method will be called once per scheduler run
  }
}