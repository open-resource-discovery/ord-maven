package org.openresourcediscovery.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.util.List;

/**
 * Capability Definition
 * <p>
 * Link and categorization of a machine-readable capability definition.
 *
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({"type", "customType", "mediaType", "url", "accessStrategies", "visibility", "purpose"})
public class CapabilityDefinition {

  /**
   * Type of the capability resource definition
   * (Required)
   *
   */
  @JsonProperty("type")
  @JsonPropertyDescription("Type of the capability resource definition")
  private String type;
  /**
   * If the fixed `type` enum values need to be extended, an arbitrary `customType` can be provided.
   *
   * MUST be a valid [Specification ID](../concepts/identifiers.md#specification-id).
   *
   * MUST only be provided if `type` is set to `custom`.
   *
   */
  @JsonProperty("customType")
  @JsonPropertyDescription(
      "If the fixed `type` enum values need to be extended, an arbitrary `customType` can be provided.\n\nMUST be a valid [Specification ID](../concepts/identifiers.md#specification-id).\n\nMUST only be provided if `type` is set to `custom`.")
  private String customType;
  /**
   * The [Media Type](https://www.iana.org/assignments/media-types/media-types.xhtml) of the definition serialization format.
   * A consuming application can use this information to know which file format parser it needs to use.
   * The same definition can be published in several serializations, with one definition entry per `mediaType`.
   *
   * The `mediaType` MUST match the definition `type`:
   * `rdf-v1.1`, `rdfs-v1.1`, `owl-v2`, and `shacl-v1.0` MUST use an RDF 1.1 serialization, which SHOULD be `text/turtle`, `application/ld+json`, or `application/rdf+xml`.
   * `linkml` and `ossie-ontology` MUST use `application/yaml` or `application/json`.
   * `sap-csn-interop-effective-v1` and `sap.mdo:mdi-capability-definition:v1` MUST use `application/json`.
   * `arazzo-v1` MUST use `application/json` or `application/yaml`.
   * `agent-skill-zip` and `agent-plugin-zip` MUST use `application/zip`.
   *
   * If no Media Type is registered for the referenced file,
   * `text/plain` MAY be used for arbitrary plain-text and `application/octet-stream` for arbitrary binary data.
   *
   * (Required)
   *
   */
  @JsonProperty("mediaType")
  @JsonPropertyDescription(
      "The [Media Type](https://www.iana.org/assignments/media-types/media-types.xhtml) of the definition serialization format.\nA consuming application can use this information to know which file format parser it needs to use.\nThe same definition can be published in several serializations, with one definition entry per `mediaType`.\n\nThe `mediaType` MUST match the definition `type`:\n`rdf-v1.1`, `rdfs-v1.1`, `owl-v2`, and `shacl-v1.0` MUST use an RDF 1.1 serialization, which SHOULD be `text/turtle`, `application/ld+json`, or `application/rdf+xml`.\n`linkml` and `ossie-ontology` MUST use `application/yaml` or `application/json`.\n`sap-csn-interop-effective-v1` and `sap.mdo:mdi-capability-definition:v1` MUST use `application/json`.\n`arazzo-v1` MUST use `application/json` or `application/yaml`.\n`agent-skill-zip` and `agent-plugin-zip` MUST use `application/zip`.\n\nIf no Media Type is registered for the referenced file,\n`text/plain` MAY be used for arbitrary plain-text and `application/octet-stream` for arbitrary binary data.\n")
  private String mediaType;
  /**
   * [URL reference](https://tools.ietf.org/html/rfc3986#section-4.1) (URL or relative reference) to the resource definition file.
   *
   * It is RECOMMENDED to provide a relative URL.
   * If relative, it is resolved against the ORD Document's root [`baseUrl`](#ord-document_baseurl) (the ORD provider base URL).
   * (Required)
   *
   */
  @JsonProperty("url")
  @JsonPropertyDescription(
      "[URL reference](https://tools.ietf.org/html/rfc3986#section-4.1) (URL or relative reference) to the resource definition file.\n\nIt is RECOMMENDED to provide a relative URL.\nIf relative, it is resolved against the ORD Document's root [`baseUrl`](#ord-document_baseurl) (the ORD provider base URL).")
  private String url;
  /**
   * List of supported access strategies for retrieving metadata from the ORD provider.
   * An ORD Consumer/ORD Aggregator MAY choose any of the strategies.
   *
   * The access strategies only apply to the metadata access and not the actual API access.
   * The actual access to the APIs for clients is described via Consumption Bundles.
   *
   * If this property is not provided, the definition URL will be available through the same access strategy as this ORD document.
   * It is RECOMMENDED anyway that the attached metadata definitions are available with the same access strategies, to simplify the aggregator crawling process.
   *
   */
  @JsonProperty("accessStrategies")
  @JsonPropertyDescription(
      "List of supported access strategies for retrieving metadata from the ORD provider.\nAn ORD Consumer/ORD Aggregator MAY choose any of the strategies.\n\nThe access strategies only apply to the metadata access and not the actual API access.\nThe actual access to the APIs for clients is described via Consumption Bundles.\n\nIf this property is not provided, the definition URL will be available through the same access strategy as this ORD document.\nIt is RECOMMENDED anyway that the attached metadata definitions are available with the same access strategies, to simplify the aggregator crawling process.")
  private List<AccessStrategy> accessStrategies;
  /**
   * The visibility states who is allowed to "see" and access the resource definition, in case it differs from the resource visibility.
   *
   * If not given, the resource definition has the same visibility as the resource it describes.
   * The visibility of a resource definition MUST be lower (more restrictive) than the visibility of the resource it describes.
   * E.g. a public resource can have metadata definitions that are internal only. An internal resource can't declare to have a public metadata definition.
   *
   * This makes it also possible to provide both a public and an internal metadata description of the resource,
   * in case that some metadata must only be made accessible to internal consumers.
   *
   */
  @JsonProperty("visibility")
  @JsonPropertyDescription(
      "The visibility states who is allowed to \"see\" and access the resource definition, in case it differs from the resource visibility.\n\nIf not given, the resource definition has the same visibility as the resource it describes.\nThe visibility of a resource definition MUST be lower (more restrictive) than the visibility of the resource it describes.\nE.g. a public resource can have metadata definitions that are internal only. An internal resource can't declare to have a public metadata definition.\n\nThis makes it also possible to provide both a public and an internal metadata description of the resource,\nin case that some metadata must only be made accessible to internal consumers.")
  private String visibility;
  /**
   * Marks a resource definition as a *complementary* variant of the resource's default definition,
   * for example an overlay, an AI-enriched variant, or an agent-security-permissions view.
   * All entries in the definitions list, with or without `purpose`, MUST describe the same
   * underlying resource; see the list property for the full modelling rules.
   *
   * Together with `type` (or `customType`), `mediaType`, and `visibility`, `purpose` forms the
   * uniqueness key for entries in the definitions list.
   *
   * MUST be a valid [Concept ID](../concepts/identifiers.md#concept-id). The `ord:` namespace is reserved for
   * values standardized by the ORD specification itself; custom values MUST use a vendor- or
   * product-specific namespace prefix (e.g. `foo.bar:my-purpose`).
   *
   */
  @JsonProperty("purpose")
  @JsonPropertyDescription(
      "Marks a resource definition as a *complementary* variant of the resource's default definition,\nfor example an overlay, an AI-enriched variant, or an agent-security-permissions view.\nAll entries in the definitions list, with or without `purpose`, MUST describe the same\nunderlying resource; see the list property for the full modelling rules.\n\nTogether with `type` (or `customType`), `mediaType`, and `visibility`, `purpose` forms the\nuniqueness key for entries in the definitions list.\n\nMUST be a valid [Concept ID](../concepts/identifiers.md#concept-id). The `ord:` namespace is reserved for\nvalues standardized by the ORD specification itself; custom values MUST use a vendor- or\nproduct-specific namespace prefix (e.g. `foo.bar:my-purpose`).")
  private String purpose;

  /**
   * Type of the capability resource definition
   * (Required)
   *
   */
  @JsonProperty("type")
  public String getType() {
    return type;
  }

  /**
   * Type of the capability resource definition
   * (Required)
   *
   */
  @JsonProperty("type")
  public void setType(String type) {
    this.type = type;
  }

  public CapabilityDefinition withType(String type) {
    this.type = type;
    return this;
  }

  /**
   * If the fixed `type` enum values need to be extended, an arbitrary `customType` can be provided.
   *
   * MUST be a valid [Specification ID](../concepts/identifiers.md#specification-id).
   *
   * MUST only be provided if `type` is set to `custom`.
   *
   */
  @JsonProperty("customType")
  public String getCustomType() {
    return customType;
  }

  /**
   * If the fixed `type` enum values need to be extended, an arbitrary `customType` can be provided.
   *
   * MUST be a valid [Specification ID](../concepts/identifiers.md#specification-id).
   *
   * MUST only be provided if `type` is set to `custom`.
   *
   */
  @JsonProperty("customType")
  public void setCustomType(String customType) {
    this.customType = customType;
  }

  public CapabilityDefinition withCustomType(String customType) {
    this.customType = customType;
    return this;
  }

  /**
   * The [Media Type](https://www.iana.org/assignments/media-types/media-types.xhtml) of the definition serialization format.
   * A consuming application can use this information to know which file format parser it needs to use.
   * The same definition can be published in several serializations, with one definition entry per `mediaType`.
   *
   * The `mediaType` MUST match the definition `type`:
   * `rdf-v1.1`, `rdfs-v1.1`, `owl-v2`, and `shacl-v1.0` MUST use an RDF 1.1 serialization, which SHOULD be `text/turtle`, `application/ld+json`, or `application/rdf+xml`.
   * `linkml` and `ossie-ontology` MUST use `application/yaml` or `application/json`.
   * `sap-csn-interop-effective-v1` and `sap.mdo:mdi-capability-definition:v1` MUST use `application/json`.
   * `arazzo-v1` MUST use `application/json` or `application/yaml`.
   * `agent-skill-zip` and `agent-plugin-zip` MUST use `application/zip`.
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
   * The same definition can be published in several serializations, with one definition entry per `mediaType`.
   *
   * The `mediaType` MUST match the definition `type`:
   * `rdf-v1.1`, `rdfs-v1.1`, `owl-v2`, and `shacl-v1.0` MUST use an RDF 1.1 serialization, which SHOULD be `text/turtle`, `application/ld+json`, or `application/rdf+xml`.
   * `linkml` and `ossie-ontology` MUST use `application/yaml` or `application/json`.
   * `sap-csn-interop-effective-v1` and `sap.mdo:mdi-capability-definition:v1` MUST use `application/json`.
   * `arazzo-v1` MUST use `application/json` or `application/yaml`.
   * `agent-skill-zip` and `agent-plugin-zip` MUST use `application/zip`.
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

  public CapabilityDefinition withMediaType(String mediaType) {
    this.mediaType = mediaType;
    return this;
  }

  /**
   * [URL reference](https://tools.ietf.org/html/rfc3986#section-4.1) (URL or relative reference) to the resource definition file.
   *
   * It is RECOMMENDED to provide a relative URL.
   * If relative, it is resolved against the ORD Document's root [`baseUrl`](#ord-document_baseurl) (the ORD provider base URL).
   * (Required)
   *
   */
  @JsonProperty("url")
  public String getUrl() {
    return url;
  }

  /**
   * [URL reference](https://tools.ietf.org/html/rfc3986#section-4.1) (URL or relative reference) to the resource definition file.
   *
   * It is RECOMMENDED to provide a relative URL.
   * If relative, it is resolved against the ORD Document's root [`baseUrl`](#ord-document_baseurl) (the ORD provider base URL).
   * (Required)
   *
   */
  @JsonProperty("url")
  public void setUrl(String url) {
    this.url = url;
  }

  public CapabilityDefinition withUrl(String url) {
    this.url = url;
    return this;
  }

  /**
   * List of supported access strategies for retrieving metadata from the ORD provider.
   * An ORD Consumer/ORD Aggregator MAY choose any of the strategies.
   *
   * The access strategies only apply to the metadata access and not the actual API access.
   * The actual access to the APIs for clients is described via Consumption Bundles.
   *
   * If this property is not provided, the definition URL will be available through the same access strategy as this ORD document.
   * It is RECOMMENDED anyway that the attached metadata definitions are available with the same access strategies, to simplify the aggregator crawling process.
   *
   */
  @JsonProperty("accessStrategies")
  public List<AccessStrategy> getAccessStrategies() {
    return accessStrategies;
  }

  /**
   * List of supported access strategies for retrieving metadata from the ORD provider.
   * An ORD Consumer/ORD Aggregator MAY choose any of the strategies.
   *
   * The access strategies only apply to the metadata access and not the actual API access.
   * The actual access to the APIs for clients is described via Consumption Bundles.
   *
   * If this property is not provided, the definition URL will be available through the same access strategy as this ORD document.
   * It is RECOMMENDED anyway that the attached metadata definitions are available with the same access strategies, to simplify the aggregator crawling process.
   *
   */
  @JsonProperty("accessStrategies")
  public void setAccessStrategies(List<AccessStrategy> accessStrategies) {
    this.accessStrategies = accessStrategies;
  }

  public CapabilityDefinition withAccessStrategies(List<AccessStrategy> accessStrategies) {
    this.accessStrategies = accessStrategies;
    return this;
  }

  /**
   * The visibility states who is allowed to "see" and access the resource definition, in case it differs from the resource visibility.
   *
   * If not given, the resource definition has the same visibility as the resource it describes.
   * The visibility of a resource definition MUST be lower (more restrictive) than the visibility of the resource it describes.
   * E.g. a public resource can have metadata definitions that are internal only. An internal resource can't declare to have a public metadata definition.
   *
   * This makes it also possible to provide both a public and an internal metadata description of the resource,
   * in case that some metadata must only be made accessible to internal consumers.
   *
   */
  @JsonProperty("visibility")
  public String getVisibility() {
    return visibility;
  }

  /**
   * The visibility states who is allowed to "see" and access the resource definition, in case it differs from the resource visibility.
   *
   * If not given, the resource definition has the same visibility as the resource it describes.
   * The visibility of a resource definition MUST be lower (more restrictive) than the visibility of the resource it describes.
   * E.g. a public resource can have metadata definitions that are internal only. An internal resource can't declare to have a public metadata definition.
   *
   * This makes it also possible to provide both a public and an internal metadata description of the resource,
   * in case that some metadata must only be made accessible to internal consumers.
   *
   */
  @JsonProperty("visibility")
  public void setVisibility(String visibility) {
    this.visibility = visibility;
  }

  public CapabilityDefinition withVisibility(String visibility) {
    this.visibility = visibility;
    return this;
  }

  /**
   * Marks a resource definition as a *complementary* variant of the resource's default definition,
   * for example an overlay, an AI-enriched variant, or an agent-security-permissions view.
   * All entries in the definitions list, with or without `purpose`, MUST describe the same
   * underlying resource; see the list property for the full modelling rules.
   *
   * Together with `type` (or `customType`), `mediaType`, and `visibility`, `purpose` forms the
   * uniqueness key for entries in the definitions list.
   *
   * MUST be a valid [Concept ID](../concepts/identifiers.md#concept-id). The `ord:` namespace is reserved for
   * values standardized by the ORD specification itself; custom values MUST use a vendor- or
   * product-specific namespace prefix (e.g. `foo.bar:my-purpose`).
   *
   */
  @JsonProperty("purpose")
  public String getPurpose() {
    return purpose;
  }

  /**
   * Marks a resource definition as a *complementary* variant of the resource's default definition,
   * for example an overlay, an AI-enriched variant, or an agent-security-permissions view.
   * All entries in the definitions list, with or without `purpose`, MUST describe the same
   * underlying resource; see the list property for the full modelling rules.
   *
   * Together with `type` (or `customType`), `mediaType`, and `visibility`, `purpose` forms the
   * uniqueness key for entries in the definitions list.
   *
   * MUST be a valid [Concept ID](../concepts/identifiers.md#concept-id). The `ord:` namespace is reserved for
   * values standardized by the ORD specification itself; custom values MUST use a vendor- or
   * product-specific namespace prefix (e.g. `foo.bar:my-purpose`).
   *
   */
  @JsonProperty("purpose")
  public void setPurpose(String purpose) {
    this.purpose = purpose;
  }

  public CapabilityDefinition withPurpose(String purpose) {
    this.purpose = purpose;
    return this;
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append(CapabilityDefinition.class.getName())
        .append('@')
        .append(Integer.toHexString(System.identityHashCode(this)))
        .append('[');
    sb.append("type");
    sb.append('=');
    sb.append(((this.type == null) ? "<null>" : this.type));
    sb.append(',');
    sb.append("customType");
    sb.append('=');
    sb.append(((this.customType == null) ? "<null>" : this.customType));
    sb.append(',');
    sb.append("mediaType");
    sb.append('=');
    sb.append(((this.mediaType == null) ? "<null>" : this.mediaType));
    sb.append(',');
    sb.append("url");
    sb.append('=');
    sb.append(((this.url == null) ? "<null>" : this.url));
    sb.append(',');
    sb.append("accessStrategies");
    sb.append('=');
    sb.append(((this.accessStrategies == null) ? "<null>" : this.accessStrategies));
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
    result = ((result * 31) + ((this.accessStrategies == null) ? 0 : this.accessStrategies.hashCode()));
    result = ((result * 31) + ((this.customType == null) ? 0 : this.customType.hashCode()));
    result = ((result * 31) + ((this.visibility == null) ? 0 : this.visibility.hashCode()));
    result = ((result * 31) + ((this.purpose == null) ? 0 : this.purpose.hashCode()));
    result = ((result * 31) + ((this.mediaType == null) ? 0 : this.mediaType.hashCode()));
    result = ((result * 31) + ((this.type == null) ? 0 : this.type.hashCode()));
    result = ((result * 31) + ((this.url == null) ? 0 : this.url.hashCode()));
    return result;
  }

  @Override
  public boolean equals(Object other) {
    if (other == this) {
      return true;
    }
    if ((other instanceof CapabilityDefinition) == false) {
      return false;
    }
    CapabilityDefinition rhs = ((CapabilityDefinition) other);
    return ((((((((this.accessStrategies == rhs.accessStrategies)
                                || ((this.accessStrategies != null)
                                    && this.accessStrategies.equals(
                                        rhs.accessStrategies)))
                            && ((this.customType == rhs.customType)
                                || ((this.customType != null)
                                    && this.customType.equals(rhs.customType))))
                        && ((this.visibility == rhs.visibility)
                            || ((this.visibility != null)
                                && this.visibility.equals(rhs.visibility))))
                    && ((this.purpose == rhs.purpose)
                        || ((this.purpose != null) && this.purpose.equals(rhs.purpose))))
                && ((this.mediaType == rhs.mediaType)
                    || ((this.mediaType != null) && this.mediaType.equals(rhs.mediaType))))
            && ((this.type == rhs.type) || ((this.type != null) && this.type.equals(rhs.type))))
        && ((this.url == rhs.url) || ((this.url != null) && this.url.equals(rhs.url))));
  }
}
