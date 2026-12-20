package frc.robot.subsystems;

import com.ctre.phoenix6.controls.Follower;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.MotorAlignmentValue;
import com.revrobotics.spark.SparkBase.PersistMode;
import com.revrobotics.spark.SparkBase.ResetMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.config.SparkMaxConfig;
import edu.wpi.first.wpilibj2.command.SubsystemBase;
import frc.robot.Constants.DeviceIDs;
import frc.robot.Constants.ShooterConstants;

public class ShooterSubsystem extends SubsystemBase {
  private final TalonFX leader_leftShooterMotor;
  private final TalonFX follower_rightShooterMotor;
  private final SparkMax angleMotor; // motor: neo
  private final SparkMax feederMotor; // motor: red line

  @SuppressWarnings("removal")
  public ShooterSubsystem() {
    leader_leftShooterMotor = new TalonFX(DeviceIDs.leader_leftShooterMotorID);
    follower_rightShooterMotor = new TalonFX(DeviceIDs.follower_rightShooterMotorID);

    leader_leftShooterMotor
        .getConfigurator()
        .apply(ShooterConstants.ShooterConfig(ShooterConstants.left));
    follower_rightShooterMotor
        .getConfigurator()
        .apply(ShooterConstants.ShooterConfig(null));

    follower_rightShooterMotor.setControl(
        new Follower(DeviceIDs.leader_leftShooterMotorID, MotorAlignmentValue.Opposed));

    angleMotor = new SparkMax(DeviceIDs.angleMotorID, MotorType.kBrushless);
    feederMotor = new SparkMax(DeviceIDs.feederMotorID, MotorType.kBrushed); 

    SparkMaxConfig angleConfig = new SparkMaxConfig();
    angleConfig.smartCurrentLimit(ShooterConstants.ANGLE_CURRENT_LIMIT_AMPS);
    angleConfig.idleMode(IdleMode.kBrake);
    angleConfig.inverted(false);

    SparkMaxConfig feederConfig = new SparkMaxConfig();
    feederConfig.idleMode(IdleMode.kCoast);
    feederConfig.inverted(true);

    angleMotor.configure(
        angleConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
    feederMotor.configure(
        feederConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
  }

  // shooter methods
  public void runShooter() {
    leader_leftShooterMotor.setVoltage(ShooterConstants.SHOOTER_VOLTAGE);
    follower_rightShooterMotor.setVoltage(ShooterConstants.SHOOTER_VOLTAGE);
  }

  public void stopShooter() {
    leader_leftShooterMotor.set(0.0);
    follower_rightShooterMotor.set(0.0);
  }

  // angle methods
  public void moveAngleUp() {
    angleMotor.setVoltage(ShooterConstants.ANGLE_VOLTAGE);
  }

  public void moveAngleDown() {
    angleMotor.setVoltage(-ShooterConstants.ANGLE_VOLTAGE);
  }

  public void stopAngle() {
    angleMotor.stopMotor();
  }

  // feeder methods
  public void runFeeder(){
    feederMotor.setVoltage(ShooterConstants.FEEDER_VOLTAGE);
  }

  public void stopFeeder(){
    feederMotor.stopMotor();
  }


  @Override
  public void periodic() {}
}