package org.openresourcediscovery.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;

/**
 * Overlay Target Resource Definition
 * <p>
 * Exact matching criteria for the input definition, independent of the overlay's output visibility and purpose.
 * `type`, `mediaType`, and effective `visibility` MUST match the input definition.
 * Effective visibility includes visibility inherited from the target resource.
 * If `purpose` is omitted, select the primary definition without a purpose; omission is not a wildcard.
 * For legacy input definitions with `type: custom`, match `type` against the input's `customType`.
 *
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({"type", "mediaType", "visibility", "purpose"})
public class OverlayTargetResourceDefinition {

  /**
   * Type of the input resource definition, using its resource-definition type vocabulary.
   * (Required)
   *
   */
  @JsonProperty("type")
  @JsonPropertyDescription("Type of the input resource definition, using its resource-definition type vocabulary.")
  private String type;
  /**
   * The [Media Type](https://www.iana.org/assignments/media-types/media-types.xhtml) of the definition serialization format.
   * A consuming application can use this information to know which file format parser it needs to use.
   * For example, for OpenAPI 3, it's valid to express the same definition in both YAML and JSON.
   *
   * If no Media Type is registered for the referenced file,
   * `text/plain` MAY be used for arbitrary plain-text and `application/octet-stream` for arbitrary binary data.
   *
   * (Required)
   *
   */
  @JsonProperty("mediaType")
  @JsonPropertyDescription(
      "The [Media Type](https://www.iana.org/assignments/media-types/media-types.xhtml) of the definition serialization format.\nA consuming application can use this information to know which file format parser it needs to use.\nFor example, for OpenAPI 3, it's valid to express the same definition in both YAML and JSON.\n\nIf no Media Type is registered for the referenced file,\n`text/plain` MAY be used for arbitrary plain-text and `application/octet-stream` for arbitrary binary data.\n")
  private String mediaType;
  /**
   * Required effective visibility of the input definition, including inheritance from its resource.
   * MUST be provided explicitly; there is no default visibility for target selection.
   * (Required)
   *
   */
  @JsonProperty("visibility")
  @JsonPropertyDescription(
      "Required effective visibility of the input definition, including inheritance from its resource.\nMUST be provided explicitly; there is no default visibility for target selection.")
  private String visibility;
  /**
   * Optional purpose of the input definition; omit to select a definition without a purpose.
   *
   */
  @JsonProperty("purpose")
  @JsonPropertyDescription("Optional purpose of the input definition; omit to select a definition without a purpose.")
  private String purpose;

  /**
   * Type of the input resource definition, using its resource-definition type vocabulary.
   * (Required)
   *
   */
  @JsonProperty("type")
  public String getType() {
    return type;
  }

  /**
   * Type of the input resource definition, using its resource-definition type vocabulary.
   * (Required)
   *
   */
  @JsonProperty("type")
  public void setType(String type) {
    this.type = type;
  }

  public OverlayTargetResourceDefinition withType(String type) {
    this.type = type;
    return this;
  }

  /**
   * The [Media Type](https://www.iana.org/assignments/media-types/media-types.xhtml) of the definition serialization format.
   * A consuming application can use this information to know which file format parser it needs to use.
   * For example, for OpenAPI 3, it's valid to express the same definition in both YAML and JSON.
   *
   * If no Media Type is registered for the referenced file,
   * `text/plain` MAY be used for arbitrary plain-text and `application/octet-stream` for arbitrary binary data.
   *
   * (Required)
   *
   */
  @JsonProperty("mediaType")
  public String getMediaType() {
    return mediaType;
  }

  /**
   * The [Media Type](https://www.iana.org/assignments/media-types/media-types.xhtml) of the definition serialization format.
   * A consuming application can use this information to know which file format parser it needs to use.
   * For example, for OpenAPI 3, it's valid to express the same definition in both YAML and JSON.
   *
   * If no Media Type is registered for the referenced file,
   * `text/plain` MAY be used for arbitrary plain-text and `application/octet-stream` for arbitrary binary data.
   *
   * (Required)
   *
   */
  @JsonProperty("mediaType")
  public void setMediaType(String mediaType) {
    this.mediaType = mediaType;
  }

  public OverlayTargetResourceDefinition withMediaType(String mediaType) {
    this.mediaType = mediaType;
    return this;
  }

  /**
   * Required effective visibility of the input definition, including inheritance from its resource.
   * MUST be provided explicitly; there is no default visibility for target selection.
   * (Required)
   *
   */
  @JsonProperty("visibility")
  public String getVisibility() {
    return visibility;
  }

  /**
   * Required effective visibility of the input definition, including inheritance from its resource.
   * MUST be provided explicitly; there is no default visibility for target selection.
   * (Required)
   *
   */
  @JsonProperty("visibility")
  public void setVisibility(String visibility) {
    this.visibility = visibility;
  }

  public OverlayTargetResourceDefinition withVisibility(String visibility) {
    this.visibility = visibility;
    return this;
  }

  /**
   * Optional purpose of the input definition; omit to select a definition without a purpose.
   *
   */
  @JsonProperty("purpose")
  public String getPurpose() {
    return purpose;
  }

  /**
   * Optional purpose of the input definition; omit to select a definition without a purpose.
   *
   */
  @JsonProperty("purpose")
  public void setPurpose(String purpose) {
    this.purpose = purpose;
  }

  public OverlayTargetResourceDefinition withPurpose(String purpose) {
    this.purpose = purpose;
    return this;
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append(OverlayTargetResourceDefinition.class.getName())
        .append('@')
        .append(Integer.toHexString(System.identityHashCode(this)))
        .append('[');
    sb.append("type");
    sb.append('=');
    sb.append(((this.type == null) ? "<null>" : this.type));
    sb.append(',');
    sb.append("mediaType");
    sb.append('=');
    sb.append(((this.mediaType == null) ? "<null>" : this.mediaType));
    sb.append(',');
    sb.append("visibility");
    sb.append('=');
    sb.append(((this.visibility == null) ? "<null>" : this.visibility));
    sb.append(',');
    sb.append("purpose");
    sb.append('=');
    sb.append(((this.purpose == null) ? "<null>" : this.purpose));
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
    result = ((result * 31) + ((this.mediaType == null) ? 0 : this.mediaType.hashCode()));
    result = ((result * 31) + ((this.type == null) ? 0 : this.type.hashCode()));
    result = ((result * 31) + ((this.visibility == null) ? 0 : this.visibility.hashCode()));
    result = ((result * 31) + ((this.purpose == null) ? 0 : this.purpose.hashCode()));
    return result;
  }

  @Override
  public boolean equals(Object other) {
    if (other == this) {
      return true;
    }
    if ((other instanceof OverlayTargetResourceDefinition) == false) {
      return false;
    }
    OverlayTargetResourceDefinition rhs = ((OverlayTargetResourceDefinition) other);
    return (((((this.mediaType == rhs.mediaType)
                    || ((this.mediaType != null) && this.mediaType.equals(rhs.mediaType)))
                && ((this.type == rhs.type) || ((this.type != null) && this.type.equals(rhs.type))))
            && ((this.visibility == rhs.visibility)
                || ((this.visibility != null) && this.visibility.equals(rhs.visibility))))
        && ((this.purpose == rhs.purpose) || ((this.purpose != null) && this.purpose.equals(rhs.purpose))));
  }
}
