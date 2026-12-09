package frc.robot.subsystems;

import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.InvertedValue;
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
  
  private final TalonFX leftShooterMotor;
  private final TalonFX rightShooterMotor;

  private final SparkMax leftAngleMotor;
  private final SparkMax rightAngleMotor;


  @SuppressWarnings("removal")
  public ShooterSubsystem() {
    leftShooterMotor = new TalonFX(DeviceIDs.leftShooterMotorID);
    rightShooterMotor = new TalonFX(DeviceIDs.rightShooterMotorID);

    leftShooterMotor.getConfigurator().apply(
        ShooterConstants.ShooterConfig(InvertedValue.CounterClockwise_Positive));//ni
    rightShooterMotor.getConfigurator().apply(
        ShooterConstants.ShooterConfig(InvertedValue.Clockwise_Positive));//shun

    leftAngleMotor = new SparkMax(DeviceIDs.leftAngleMotorID, MotorType.kBrushless);
    rightAngleMotor = new SparkMax(DeviceIDs.rightAngleMotorID, MotorType.kBrushless);

    SparkMaxConfig leftAngleConfig = new SparkMaxConfig();
    leftAngleConfig.smartCurrentLimit(ShooterConstants.ANGLE_CURRENT_LIMIT_AMPS);
    leftAngleConfig.idleMode(IdleMode.kBrake);
    leftAngleConfig.inverted(false);//direction

    SparkMaxConfig rightAngleConfig = new SparkMaxConfig();
    rightAngleConfig.smartCurrentLimit(ShooterConstants.ANGLE_CURRENT_LIMIT_AMPS);
    rightAngleConfig.idleMode(IdleMode.kBrake);
    rightAngleConfig.inverted(true);//direction

    leftAngleMotor.configure(
        leftAngleConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
    rightAngleMotor.configure(
        rightAngleConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
  }

  public void runShooter() {
    leftShooterMotor.setVoltage(ShooterConstants.SHOOTER_VOLTAGE);
    rightShooterMotor.setVoltage(ShooterConstants.SHOOTER_VOLTAGE);
  }

  public void stopShooter() {
    leftShooterMotor.set(0.0);
    rightShooterMotor.set(0.0);
  }

  public void moveAngleUp() {
    leftAngleMotor.setVoltage(ShooterConstants.ANGLE_VOLTAGE);
    rightAngleMotor.setVoltage(ShooterConstants.ANGLE_VOLTAGE);
  }

  public void moveAngleDown() {
    leftAngleMotor.setVoltage(-ShooterConstants.ANGLE_VOLTAGE);
    rightAngleMotor.setVoltage(-ShooterConstants.ANGLE_VOLTAGE);
    //if direction differ,change one -
  }

  public void stopAngle() {
    leftAngleMotor.set(0.0);
    rightAngleMotor.set(0.0);
  }

  @Override
  public void periodic() {}
}

