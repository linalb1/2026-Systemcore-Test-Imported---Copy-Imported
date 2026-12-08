package frc.robot;

import com.pathplanner.lib.auto.AutoBuilder;

import edu.wpi.first.epilogue.Logged;
import edu.wpi.first.math.geometry.Pose2d;
import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.wpilibj.GenericHID;
import edu.wpi.first.wpilibj.XboxController;
import edu.wpi.first.wpilibj2.command.Command;
import edu.wpi.first.wpilibj2.command.Commands;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;
import edu.wpi.first.wpilibj2.command.sysid.SysIdRoutine;
import frc.robot.commands.DriveCommands;
import frc.robot.subsystems.drive.Drive;
import frc.robot.subsystems.drive.GyroIO;
import frc.robot.subsystems.drive.GyroIOPigeon2;
import frc.robot.subsystems.drive.ModuleIO;
import frc.robot.subsystems.drive.ModuleIOSim;
import frc.robot.subsystems.drive.ModuleIOSpark;
import org.littletonrobotics.junction.networktables.LoggedDashboardChooser;

public class RobotContainer
{
	private final Drive drive;

	private final CommandXboxController controller = new CommandXboxController(0);
	
	private final LoggedDashboardChooser<Command> autoChooser;

	public RobotContainer()
	{
		switch (Constants.currentMode) 
		{
			case REAL:
				drive = new Drive(
					new GyroIOPigeon2(),
					new ModuleIOSpark(0),
					new ModuleIOSpark(1),
					new ModuleIOSpark(2),
					new ModuleIOSpark(3));
				break;
			
			case SIM:
        		drive = new Drive(
					new GyroIO() {},
					new ModuleIOSim(),
					new ModuleIOSim(),
					new ModuleIOSim(),
					new ModuleIOSim());
        		break;
			
			default:
        		drive = new Drive(
					new GyroIO() {},
					new ModuleIO() {},
					new ModuleIO() {},
					new ModuleIO() {},
					new ModuleIO() {});
        		break;
		}


		autoChooser = new LoggedDashboardChooser<>("Auto Choices", AutoBuilder.buildAutoChooser());

		// autoChooser.addOption(
        // 	"Drive Wheel Radius Characterization", DriveCommands.wheelRadiusCharacterization(drive));
    	// autoChooser.addOption(
        // 	"Drive Simple FF Characterization", DriveCommands.feedforwardCharacterization(drive));
    	// autoChooser.addOption(
        // 	"Drive SysId (Quasistatic Forward)",
        // 	drive.sysIdQuasistatic(SysIdRoutine.Direction.kForward));
    	// autoChooser.addOption(
        // 	"Drive SysId (Quasista tic Reverse)",
        // 	drive.sysIdQuasistatic(SysIdRoutine.Direction.kReverse));
    	// autoChooser.addOption(
        // 	"Drive SysId (Dynamic Forward)", drive.sysIdDynamic(SysIdRoutine.Direction.kForward));
    	// autoChooser.addOption(
        // 	"Drive SysId (Dynamic Reverse)", drive.sysIdDynamic(SysIdRoutine.Direction.kReverse));

		configureButtonBindings();
	}

	/**
	 * Use this method to define your button->command mappings. Buttons can be created by
	 * instantiating a {@link GenericHID} or one of its subclasses ({@link
	 * edu.wpi.first.wpilibj.Joystick} or {@link XboxController}), and then passing it to a {@link
	 * edu.wpi.first.wpilibj2.command.button.JoystickButton}.
	 */
	private void configureButtonBindings() 
	{
		drive.setDefaultCommand(
			DriveCommands.joystickDrive(drive,
				() -> -controller.getLeftY(),
				() -> -controller.getLeftX(),
				() -> -controller.getRightX()));
		
		controller.a().whileTrue(
            DriveCommands.joystickDriveAtAngle(
                drive,
                () -> -controller.getLeftY(),
                () -> -controller.getLeftX(),
                () -> Rotation2d.kZero));

    	controller.x().onTrue(Commands.runOnce(drive::stopWithX, drive));

		controller.start().onTrue(
            Commands.runOnce(() -> drive.setPose(new Pose2d(drive.getPose().getTranslation(), Rotation2d.kZero)),drive)
            	.ignoringDisable(true));
	}

	/**
	 * Use this to pass the autonomous command to the main {@link Robot} class.
	 *
	 * @return the command to run in autonomous
	 */
	public Command getAutonomousCommand() {
		return autoChooser.get();
	}
}
