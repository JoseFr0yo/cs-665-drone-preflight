/*
 * Name: Jose Andres Leal
 * Course: CS-665 Software Designs & Patterns
 * Date: 12/05/2026
 * File Name: Main.java
 * Description: Main.java contains a demo that runs through
 * several pre-flight checks on different drones.
 */

package edu.bu.met.cs665;

import edu.bu.met.cs665.drone.AirspaceCheck;
import edu.bu.met.cs665.drone.BatteryCheck;
import edu.bu.met.cs665.drone.CheckResult;
import edu.bu.met.cs665.drone.DroneStatus;
import edu.bu.met.cs665.drone.DroneType;
import edu.bu.met.cs665.drone.GpsCheck;
import edu.bu.met.cs665.drone.PreflightCheck;
import edu.bu.met.cs665.drone.WindCheck;

/**
 * Short demo showcasing the pre-flight program.
 *
 * <p>Drones are created using the DroneStatus.Builder and
 * tested against the pre-flight checks where they either
 * pass or fail the checks.
 */
public class Main {

  /**
   * Runs demo.
   */
  public static void main(String[] args) {
    System.out.println("Drone Pre-flight Safety Check");
    System.out.println("Chain: Battery, GPS, Wind Speed, Airspace");
    System.out.println();

    PreflightCheck preflight = PreflightCheck.chain(
        new BatteryCheck(), new GpsCheck(), new WindCheck(),
        new AirspaceCheck());

    runScenario(preflight, "Cinematic drone, good conditions",
        new DroneStatus.Builder(DroneType.CINEMATIC)
            .batteryPercent(90)
            .gpsSatellites(7)
            .windSpeedMph(5)
            .build());

    runScenario(preflight, "FPV drone, no GPS",
        new DroneStatus.Builder(DroneType.FPV)
            .batteryPercent(55)
            .gpsSatellites(0)
            .windSpeedMph(14)
            .build());

    runScenario(preflight, "Cinematic drone, insufficient GPS",
        new DroneStatus.Builder(DroneType.CINEMATIC)
            .batteryPercent(78)
            .gpsSatellites(1)
            .build());

    runScenario(preflight, "FPV done, low battery",
        new DroneStatus.Builder(DroneType.FPV)
            .batteryPercent(17)
            .build());

    runScenario(preflight, "FPV drone, strong winds inside a"
            + "no-fly zone",
        new DroneStatus.Builder(DroneType.FPV)
            .batteryPercent(100)
            .windSpeedMph(29)
            .inNoFlyZone(true)
            .build());
  }

  /**
   * Runs a drone through the chain and prints results.
   *
   * @param preflight is the first check in the chain
   * @param description short description
   * @param status the drone's condition
   */
  private static void runScenario(PreflightCheck preflight,
                                  String description, DroneStatus status) {
    CheckResult result = preflight.check(status);
    System.out.println("Scenario: " + description);
    System.out.println(" " + status);
    System.out.println(" " + result);
    System.out.println();
  }
}
