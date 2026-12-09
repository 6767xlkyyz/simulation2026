package frc.robot.commands;

import edu.wpi.first.math.MathUtil;
import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj2.command.Command;
import frc.robot.Constants.OperatorConstants;
import frc.robot.subsystems.SwerveSubsystem;

public class SwerveCommands extends Command {
    private final SwerveSubsystem mSwerve;
    private final XboxController mController;

    // 【修正】建構子名稱必須和類別名稱相同（原本寫成 ManualDrive，會編譯錯誤）
    public SwerveCommands(SwerveSubsystem drive, XboxController controller) {
        mSwerve = drive;
        mController = controller;

        // Adds the Swerve subsystem as a requirement to the command
        // 加入 swerve 為這條命令的必要條件
        addRequirements(mSwerve);
    }

    @Override
    public void execute() {
        // 【修正】Xbox 搖桿往前推 getLeftY() 是負值，往左推 getLeftX() 是負值，
        // 而 WPILib 座標系 +X = 前、+Y = 左、+Z = 逆時針，所以三軸都要取負號。
        // 另外加上 deadband，避免搖桿回中時的微小飄移讓機器人慢慢滑動。
        double xSpeed = -MathUtil.applyDeadband(mController.getLeftY(), OperatorConstants.kDeadband);
        double ySpeed = -MathUtil.applyDeadband(mController.getLeftX(), OperatorConstants.kDeadband);
        double zSpeed = -MathUtil.applyDeadband(mController.getRightX(), OperatorConstants.kDeadband);

        // Drives with XSpeed, YSpeed, zSpeed
        // True/false for field-oriented driving
        mSwerve.drive(xSpeed, ySpeed, zSpeed, true);
    }

    @Override
    public void end(boolean interrupted) {
        // 指令結束時停車
        mSwerve.drive(0, 0, 0, false);
    }
}
