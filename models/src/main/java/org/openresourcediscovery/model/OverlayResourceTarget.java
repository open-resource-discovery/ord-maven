package org.openresourcediscovery.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

/**
 * Overlay Resource Target
 * <p>
 * Selects one ORD resource and one concrete input resource definition in the aggregation context.
 * Consumers MUST resolve exactly one input definition; zero or multiple matches MUST report an error.
 * This selection does not change the target resource's identity or the overlay's output visibility and purpose.
 *
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({"ordId", "resourceDefinition"})
public class OverlayResourceTarget {

  /**
   * ORD ID of the resource whose definition is patched.
   * (Required)
   *
   */
  @JsonProperty("ordId")
  @JsonPropertyDescription("ORD ID of the resource whose definition is patched.")
  private String ordId;
  /**
   * Overlay Target Resource Definition
   * <p>
   * Exact matching criteria for the input definition, independent of the overlay's output visibility and purpose.
   * `type`, `mediaType`, and effective `visibility` MUST match the input definition.
   * Effective visibility includes visibility inherited from the target resource.
   * If `purpose` is omitted, select the primary definition without a purpose; omission is not a wildcard.
   * For legacy input definitions with `type: custom`, match `type` against the input's `customType`.
   * (Required)
   *
   */
  @JsonProperty("resourceDefinition")
  @JsonPropertyDescription(
      "Exact matching criteria for the input definition, independent of the overlay's output visibility and purpose.\n`type`, `mediaType`, and effective `visibility` MUST match the input definition.\nEffective visibility includes visibility inherited from the target resource.\nIf `purpose` is omitted, select the primary definition without a purpose; omission is not a wildcard.\nFor legacy input definitions with `type: custom`, match `type` against the input's `customType`.")
  private OverlayTargetResourceDefinition resourceDefinition;

  /**
   * ORD ID of the resource whose definition is patched.
   * (Required)
   *
   */
  @JsonProperty("ordId")
  public String getOrdId() {
    return ordId;
  }

  /**
   * ORD ID of the resource whose definition is patched.
   * (Required)
   *
   */
  @JsonProperty("ordId")
  public void setOrdId(String ordId) {
    this.ordId = ordId;
  }

  public OverlayResourceTarget withOrdId(String ordId) {
    this.ordId = ordId;
    return this;
  }

  /**
   * Overlay Target Resource Definition
   * <p>
   * Exact matching criteria for the input definition, independent of the overlay's output visibility and purpose.
   * `type`, `mediaType`, and effective `visibility` MUST match the input definition.
   * Effective visibility includes visibility inherited from the target resource.
   * If `purpose` is omitted, select the primary definition without a purpose; omission is not a wildcard.
   * For legacy input definitions with `type: custom`, match `type` against the input's `customType`.
   * (Required)
   *
   */
  @JsonProperty("resourceDefinition")
  public OverlayTargetResourceDefinition getResourceDefinition() {
    return resourceDefinition;
  }

  /**
   * Overlay Target Resource Definition
   * <p>
   * Exact matching criteria for the input definition, independent of the overlay's output visibility and purpose.
   * `type`, `mediaType`, and effective `visibility` MUST match the input definition.
   * Effective visibility includes visibility inherited from the target resource.
   * If `purpose` is omitted, select the primary definition without a purpose; omission is not a wildcard.
   * For legacy input definitions with `type: custom`, match `type` against the input's `customType`.
   * (Required)
   *
   */
  @JsonProperty("resourceDefinition")
  public void setResourceDefinition(OverlayTargetResourceDefinition resourceDefinition) {
    this.resourceDefinition = resourceDefinition;
  }

  public OverlayResourceTarget withResourceDefinition(OverlayTargetResourceDefinition resourceDefinition) {
    this.resourceDefinition = resourceDefinition;
    return this;
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append(OverlayResourceTarget.class.getName())
        .append('@')
        .append(Integer.toHexString(System.identityHashCode(this)))
        .append('[');
    sb.append("ordId");
    sb.append('=');
    sb.append(((this.ordId == null) ? "<null>" : this.ordId));
    sb.append(',');
    sb.append("resourceDefinition");
    sb.append('=');
    sb.append(((this.resourceDefinition == null) ? "<null>" : this.resourceDefinition));
    sb.append(',');
    if (sb.charAt((sb.length() - 1)) == ',') {
      sb.setCharAt((sb.length() - 1), ']');
    } else {
      sb.append(']');
    }
    return sb.toString();
  }

  @Override
  public int hashCode() {
    int result = 1;
    result = ((result * 31) + ((this.ordId == null) ? 0 : this.ordId.hashCode()));
    result = ((result * 31) + ((this.resourceDefinition == null) ? 0 : this.resourceDefinition.hashCode()));
    return result;
  }

  @Override
  public boolean equals(Object other) {
    if (other == this) {
      return true;
    }
    if ((other instanceof OverlayResourceTarget) == false) {
      return false;
    }
    OverlayResourceTarget rhs = ((OverlayResourceTarget) other);
    return (((this.ordId == rhs.ordId) || ((this.ordId != null) && this.ordId.equals(rhs.ordId)))
        && ((this.resourceDefinition == rhs.resourceDefinition)
            || ((this.resourceDefinition != null)
                && this.resourceDefinition.equals(rhs.resourceDefinition))));
  }
}
