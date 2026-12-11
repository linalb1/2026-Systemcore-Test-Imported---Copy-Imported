// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import edu.wpi.first.math.geometry.Rotation2d;
import edu.wpi.first.math.geometry.Translation2d;
import edu.wpi.first.math.system.plant.DCMotor;
import edu.wpi.first.math.util.Units;
import edu.wpi.first.wpilibj.RobotBase;

import com.pathplanner.lib.config.ModuleConfig;
import com.pathplanner.lib.config.RobotConfig;


public final class Constants 
{
	public static final Mode simMode = Mode.SIM;
	public static final Mode currentMode = RobotBase.isReal() ? Mode.REAL : simMode;

	public static enum Mode {
		/** Running on a real robot. */
		REAL,

		/** Running a physics simulator. */
		SIM,

		/** Replaying from a log file. */
		REPLAY
	}


	public static final class Ports
	{
		public static final int frontLeftDrive = 1;
		public static final int frontLeftTurn = 2;
		public static final int frontRightDrive = 4;
		public static final int frontRightTurn = 3;

		public static final int backLeftDrive = 8;
		public static final int backLeftTurn = 7;
		public static final int backRightDrive = 6;
		public static final int backRightTurn = 5;

		public static final int pivotL = 10;
		public static final int pivotR = 9;

		public static final int elevatorL = 11;
		public static final int elevatorR = 12;

		public static final int tilt = 13;
		public static final int claw = 14;
	}

	public class DriveConstants {
		public static final double maxSpeedMetersPerSec = 4.8;
		public static final double odometryFrequency = 100.0; // Hz
		public static final double trackWidth = Units.inchesToMeters(26.5);
		public static final double wheelBase = Units.inchesToMeters(26.5);
		public static final double driveBaseRadius = Math.hypot(trackWidth / 2.0, wheelBase / 2.0);
		public static final Translation2d[] moduleTranslations =
			new Translation2d[] {
				new Translation2d(trackWidth / 2.0, wheelBase / 2.0),
				new Translation2d(trackWidth / 2.0, -wheelBase / 2.0),
				new Translation2d(-trackWidth / 2.0, wheelBase / 2.0),
				new Translation2d(-trackWidth / 2.0, -wheelBase / 2.0)
			};

		// Zeroed rotation values for each module, see setup instructions
		public static final Rotation2d frontLeftZeroRotation = new Rotation2d(-Math.PI/4);
		public static final Rotation2d frontRightZeroRotation = new Rotation2d(Math.PI/4);
		public static final Rotation2d backLeftZeroRotation = new Rotation2d(5*Math.PI/4);
		public static final Rotation2d backRightZeroRotation = new Rotation2d(3*Math.PI/4);

	// Device CAN IDs
		public static final int pigeonCanId = 22;

		public static final int frontLeftDriveCanId = 1;
		public static final int frontLeftTurnCanId = 2;
		
		public static final int frontRightDriveCanId = 4;
		public static final int frontRightTurnCanId = 3;
		public static final int backLeftDriveCanId = 8;
		public static final int backLeftTurnCanId = 7;
		public static final int backRightDriveCanId = 6;
		public static final int backRightTurnCanId = 5;

		// Drive motor configuration
		public static final int driveMotorCurrentLimit = 50;
		public static final double wheelRadiusMeters = Units.inchesToMeters(2);
		public static final double driveMotorReduction = 6.03; 
		//r1 7.03
		//r2 6.03
		//r3 5.27
		public static final DCMotor driveGearbox = DCMotor.getNeoVortex(1);

		// Drive encoder configuration
		public static final double driveEncoderPositionFactor =
			2 * Math.PI / driveMotorReduction; // Rotor Rotations ->
		// Wheel Radians
		public static final double driveEncoderVelocityFactor =
			(2 * Math.PI) / 60.0 / driveMotorReduction; // Rotor RPM ->
		// Wheel Rad/Sec

		// Drive PID configuration
		public static final double driveKp = 0.0;
		public static final double driveKd = 0.0;
		public static final double driveKs = 0.0;
		public static final double driveKv = 0.1;
		public static final double driveSimP = 0.05;
		public static final double driveSimD = 0.0;
		public static final double driveSimKs = 0.0;
		public static final double driveSimKv = 0.0789;

		// Turn motor configuration
		public static final boolean turnInverted = false;
		public static final int turnMotorCurrentLimit = 20;
		public static final double turnMotorReduction = 9424.0 / 203.0; // 26
		public static final DCMotor turnGearbox = DCMotor.getNeoVortex(1);

		// Turn encoder configuration
		public static final boolean turnEncoderInverted = false;
		public static final double turnEncoderPositionFactor = 2 * Math.PI; // Rotations -> Radians
		public static final double turnEncoderVelocityFactor = (2 * Math.PI) / 60.0; // RPM -> Rad/Sec

		// Turn PID configuration
		public static final double turnKp = 1.5;
		public static final double turnKd = 0.0;
		public static final double turnSimP = 8.0;
		public static final double turnSimD = 0.0;
		public static final double turnPIDMinInput = 0; // Radians
		public static final double turnPIDMaxInput = 2 * Math.PI; // Radians

		// PathPlanner configuration
		public static final double robotMassKg = 48.813;
		public static final double robotMOI = 4.39;
		public static final double wheelCOF = 1.2;
		public static final RobotConfig ppConfig =
			new RobotConfig(
				robotMassKg,
				robotMOI,
				new ModuleConfig(
					wheelRadiusMeters,
					maxSpeedMetersPerSec,
					wheelCOF,
					driveGearbox.withReduction(driveMotorReduction),
					driveMotorCurrentLimit,
					1),
				moduleTranslations);
	}
}
