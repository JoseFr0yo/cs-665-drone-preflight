/*
 * Name: Jose Andres Leal
 * Course: CS-665 Software Designs & Patterns
 * Date: 12/05/2026
 * File Name: DroneType.java
 * Description: DroneType enumerates the types of drones being supported
 * by the pre-flight program.
 */

package edu.bu.met.cs665.drone;

/**
 * Drone types supported by the pre-flight check program.
 *
 * <p>Drone types is being implemented because FPV and Cinematic drones
 * have different requirements. For example, cinematic drones rely on GPS,
 * while FPV drones don't.
 */
public enum DroneType {
  FPV,
  CINEMATIC
}
