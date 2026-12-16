package frc.robot.subsystems;

import com.ctre.phoenix6.controls.Follower;
import com.ctre.phoenix6.hardware.TalonFX;
import com.ctre.phoenix6.signals.InvertedValue;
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
  private final SparkMax angleMotor;
  private  final SparkMax feederMotor;



  @SuppressWarnings("removal")
  public ShooterSubsystem() {
    leader_leftShooterMotor = new TalonFX(DeviceIDs.leader_leftShooterMotorID);
    follower_rightShooterMotor = new TalonFX(DeviceIDs.follower_rightShooterMotorID);

    leader_leftShooterMotor.getConfigurator().apply(
        ShooterConstants.ShooterConfig(ShooterConstants.left)); 
    follower_rightShooterMotor.getConfigurator().apply(
        ShooterConstants.ShooterConfig(null)); // just follow the leader
    
    follower_rightShooterMotor.setControl(new Follower(DeviceIDs.leader_leftShooterMotorID, MotorAlignmentValue.Opposed));

    angleMotor = new SparkMax(DeviceIDs.angleMotorID, MotorType.kBrushed);
    feederMotor = new SparkMax(DeviceIDs.feederMotorID, MotorType.kBrushless);

    SparkMaxConfig AngleMotorConfig = new SparkMaxConfig();
    AngleMotorConfig.smartCurrentLimit(ShooterConstants.ANGLE_CURRENT_LIMIT_AMPS);
    AngleMotorConfig.idleMode(IdleMode.kBrake);
    AngleMotorConfig.inverted(ShooterConstants.angleInverted);

    SparkMaxConfig FeederMotorConfig = new SparkMaxConfig();
    FeederMotorConfig.smartCurrentLimit(ShooterConstants.ANGLE_CURRENT_LIMIT_AMPS);
    FeederMotorConfig.idleMode(IdleMode.kCoast);
    FeederMotorConfig.inverted(ShooterConstants.feederInverted);

    angleMotor.configure(
        AngleMotorConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
    feederMotor.configure(
        FeederMotorConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
  }

  public void runShooter() {
    leader_leftShooterMotor.setVoltage(ShooterConstants.SHOOTER_VOLTAGE);
    follower_rightShooterMotor.setVoltage(ShooterConstants.SHOOTER_VOLTAGE);
  }

  public void stopShooter() {
    leader_leftShooterMotor.set(0.0);
    follower_rightShooterMotor.set(0.0);
  }

  public void moveAngleUp() {
    
  }

  public void moveAngleDown() {
    
  }

  public void stopAngle() {
    
  }

  @Override
  public void periodic() {}
}

