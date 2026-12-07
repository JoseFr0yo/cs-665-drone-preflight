/*
 * Name: Jose Andres Leal
 * Course: CS-665 Software Designs & Patterns
 * Date: 12/05/2026
 * File Name: DroneStatus.java
 * Description: DroneStatus is an immutable snapshot, that relays a drone's
 * condition. DroneStatus uses a Builder pattern.
 */

package edu.bu.met.cs665.drone;

/**
 * DroneStatus is a snapshot of a drone's status before taking off.
 *
 * <p>A drone status has a number of fields and passing them
 * to one constructor would be messy and easy to make a mistake.
 * So I decided to use the Builder pattern.
 */
public final class DroneStatus {
  private final DroneType droneType;
  private final int batteryPercent;
  private final int gpsSatellites;
  private final double windSpeedMph;
  private final boolean inNoFlyZone;

  /**
   * It's a private class so that the builder is the only way a new
   * instance can be created.
   *
   * @param builder is the builder holding the validated values
   */
  private DroneStatus(Builder builder) {
    this.droneType = builder.droneType;
    this.batteryPercent = builder.batteryPercent;
    this.gpsSatellites = builder.gpsSatellites;
    this.windSpeedMph = builder.windSpeedMph;
    this.inNoFlyZone = builder.inNoFlyZone;
  }

  /**
   * Returns the type of drone.
   *
   * @return the drone type
   */
  public DroneType getDroneType() {
    return droneType;
  }

  /**
   * Returns current battery percentage.
   *
   * @return battery charge from 0-100 percent
   */
  public int getBatteryPercent() {
    return batteryPercent;
  }

  /**
   * Returns number of GPS satellites drone has available.
   *
   * @return number of GPS satellites
   */
  public int getGpsSatellites() {
    return gpsSatellites;
  }

  /**
   * Returns the current wind at takeoff location.
   *
   * @return wind speed in miles per hour
   */
  public double getWindSpeedMph() {
    return windSpeedMph;
  }

  /**
   * Returns if the takeoff location is inside a restricted no-fly zone.
   *
   * @return returns True if takeoff location is in a no-fly zone
   */
  public boolean isInNoFlyZone() {
    return inNoFlyZone;
  }

  @Override
  public String toString() {
    return String.format(
        "DroneStatus[type=%s, battery=%d%%, gpsSatellites=%d, "
            + "wind=%.1f mph, noFlyZone=%b]",
        droneType, batteryPercent, gpsSatellites, windSpeedMph, inNoFlyZone);
  }

  /**
   * Builds objects one at a time.
   *
   * <p>The drone type is passed to the constructor and required,
   * but the other fields are optional.
   * Fields start with a default 100% battery, 0 GPS satellites,
   * no wind, and not in a no-fly zone. The values are validated
   * when build() is called.
   */
  public static final class Builder {
    private final DroneType droneType;
    private int batteryPercent = 100;
    private int gpsSatellites = 0;
    private double windSpeedMph = 0.0;
    private boolean inNoFlyZone = false;

    /**
     * Builds a status for the type of drone.
     *
     * @param droneType the drone type cannot be null
     *
     * @throws IllegalArgumentException if drone type is null
     */
    public Builder(DroneType droneType) {
      if (droneType == null) {
        throw new IllegalArgumentException("Drone type is required.");
      }
      this.droneType = droneType;
    }

    /**
     * Sets the battery charge.
     *
     * @param batteryPercent battery percentage from 0-100
     * @return this builder, for the chaining pattern
     */
    public Builder batteryPercent(int batteryPercent) {
      this.batteryPercent = batteryPercent;
      return this;
    }

    /**
     * Sets the number of GPS satellites accessible to the drone.
     *
     * @param gpsSatellites number of satellites (cannot be negative)
     * @return this builder, for the chaining pattern
     */
    public Builder gpsSatellites(int gpsSatellites) {
      this.gpsSatellites = gpsSatellites;
      return this;
    }

    /**
     * Sets wind speed at takeoff location.
     *
     * @param windSpeedMph wind speed in mph (cannot be negative)
     * @return this builder, for the chaining pattern
     */
    public Builder windSpeedMph(double windSpeedMph) {
      this.windSpeedMph = windSpeedMph;
      return this;
    }

    /**
     * Sets if takeoff location is inside a no-fly zone.
     *
     * @param inNoFlyZone is True if the location is restricted
     * @return this builder, for the chaining pattern
     */
    public Builder inNoFlyZone(boolean inNoFlyZone) {
      this.inNoFlyZone = inNoFlyZone;
      return this;
    }

    /**
     * Checks the values and creates an immutable DroneStatus.
     *
     * @return a new drone status
     * @throws IllegalArgumentException if any value is not in range
     */
    public DroneStatus build() {
      if (batteryPercent < 0 || batteryPercent > 100) {
        throw new IllegalArgumentException(
            "Battery percent must be 0-100, but was " + batteryPercent + ".");
      }
      if (gpsSatellites < 0) {
        throw new IllegalArgumentException(
            "GPS satellites cannot be negative, but was " + gpsSatellites + ".");
      }
      if (windSpeedMph < 0) {
        throw new IllegalArgumentException(
            "Wind speed cannot be negative, but was " + windSpeedMph + ".");
      }
      return new DroneStatus(this);
    }
  }
}
