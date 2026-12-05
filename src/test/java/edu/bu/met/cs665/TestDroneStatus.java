/*
 * Name: Jose Andres Leal
 * Course: CS-665 Software Designs & Patterns
 * Date: 12/05/2026
 * File Name: TestDroneStatus.java
 * Description: JUnit tests for DroneStatus and its Builder.
 */

package edu.bu.met.cs665;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import edu.bu.met.cs665.drone.DroneStatus;
import edu.bu.met.cs665.drone.DroneType;
import org.junit.Test;

/**
 * Tests that the DroneStatus.Builder sets values, applies defaults,
 * and validates them.
 */
public class TestDroneStatus {
  @Test
  public void testBuilderSetsAllFields() {
    // Given: a builder with all fields set
    DroneStatus status = new DroneStatus.Builder(DroneType.CINEMATIC)
        .batteryPercent(80)
        .gpsSatellites(6)
        .windSpeedMph(7)
        .inNoFlyZone(true)
        .build();

    // Then: every getter returns set value
    assertEquals(DroneType.CINEMATIC, status.getDroneType());
    assertEquals(80, status.getBatteryPercent());
    assertEquals(6, status.getGpsSatellites());
    assertEquals(7, status.getWindSpeedMph(), 0.001);
    assertTrue(status.isInNoFlyZone());
  }

  @Test
  public void testBuilderUsesDefaultsForOptionalFields() {
    // Given: a builder with only the required drone type
    DroneStatus status = new DroneStatus.Builder(DroneType.FPV).build();

    // Then: optional fields have default values
    assertEquals(100, status.getBatteryPercent());
    assertEquals(0, status.getGpsSatellites());
    assertEquals(0.0, status.getWindSpeedMph(), 0.001);
    assertFalse(status.isInNoFlyZone());
  }

  @Test(expected = IllegalArgumentException.class)
  public void testBuilderBatteryAboveOneHundred() {
    // When: the battery is set to above 100%, build() throws
    new DroneStatus.Builder(DroneType.FPV).batteryPercent(120).build();
  }

  @Test(expected = IllegalArgumentException.class)
  public void testBuilderNegativeWindSpeed() {
    // When: the wind speed is negative, the build() throws
    new DroneStatus.Builder(DroneType.CINEMATIC).windSpeedMph(-5).build();
  }

  @Test(expected = IllegalArgumentException.class)
  public void testBuilderRequiresDroneType() {
    // When: no drone type is given, builder throws this
    new DroneStatus.Builder(null);
  }
}
