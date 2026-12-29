package org.openresourcediscovery.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.util.Date;
import java.util.List;

/**
 * Consumption Bundle
 * <p>
 * A [**Consumption Bundle**](../concepts/grouping-and-bundling#consumption-bundle) groups APIs and Events together that can be consumed with the same credentials and auth mechanism.
 * Ideally it also includes instructions and details on how to request access and credentials for resources.
 *
 * For more documentation and guidance on how to use this correctly, see [Consumption Bundle](../concepts/grouping-and-bundling#consumption-bundle).
 *
 * A Consumption Bundle SHOULD have at least one association with a resource (0..n). Avoid empty Consumption Bundles.
 * A Consumption Bundle MUST NOT contain APIs and Events that are NOT defined in the ORD document(s) returned
 * by the system instance that defines the Consumption Bundle.
 *
 * Please note that some ORD consumer use cases MAY depend on Consumption Bundle assignments to work with the resources.
 *
 * To learn more about the concept, see [Consumption Bundle](../concepts/grouping-and-bundling#consumption-bundle).
 *
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
  "ordId",
  "localId",
  "correlationIds",
  "title",
  "shortDescription",
  "description",
  "version",
  "lastUpdate",
  "visibility",
  "credentialExchangeStrategies",
  "links",
  "tags",
  "labels",
  "documentationLabels"
})
public class ConsumptionBundle {

  /**
   * The ORD ID is a stable, globally unique ID for ORD resources or taxonomy.
   *
   * It MUST be a valid [ORD ID](../concepts/identifiers.md#ord-id) of the appropriate ORD type.
   * (Required)
   *
   */
  @JsonProperty("ordId")
  @JsonPropertyDescription(
      "The ORD ID is a stable, globally unique ID for ORD resources or taxonomy.\n\nIt MUST be a valid [ORD ID](../concepts/identifiers.md#ord-id) of the appropriate ORD type.")
  private String ordId;
  /**
   * The locally unique ID under which this resource can be looked up / resolved in the described system itself.
   * Unlike the ORD ID it's not globally unique, but it may be useful to document the original ID / technical name.
   *
   * It MAY also be used as the `<resourceName>` fragment in the ORD ID, IF it can fulfill the charset and length limitations within the ORD ID.
   * But since this is not always possible, no assumptions MUST be made about the local ID being the same as the `<resourceName>` fragment in the ORD ID.
   *
   * The local ID is defined by the described system.
   * It MUST NOT contain line breaks or exceed 4096 characters.
   *
   */
  @JsonProperty("localId")
  @JsonPropertyDescription(
      "The locally unique ID under which this resource can be looked up / resolved in the described system itself.\nUnlike the ORD ID it's not globally unique, but it may be useful to document the original ID / technical name.\n\nIt MAY also be used as the `<resourceName>` fragment in the ORD ID, IF it can fulfill the charset and length limitations within the ORD ID.\nBut since this is not always possible, no assumptions MUST be made about the local ID being the same as the `<resourceName>` fragment in the ORD ID.\n\nThe local ID is defined by the described system.\nIt MUST NOT contain line breaks or exceed 4096 characters.")
  private String localId;
  /**
   * Correlation IDs can be used to create a reference to related data in other repositories (especially to the system of record).
   *
   * They express an "identity" / "equals" / "mappable" relationship to the target ID.
   *
   * If a "part of" relationship needs to be expressed, use the `partOfGroups` assignment instead.
   *
   * MUST be a valid [Correlation ID](../concepts/identifiers.md#correlation-id).
   *
   */
  @JsonProperty("correlationIds")
  @JsonPropertyDescription(
      "Correlation IDs can be used to create a reference to related data in other repositories (especially to the system of record).\n\nThey express an \"identity\" / \"equals\" / \"mappable\" relationship to the target ID.\n\nIf a \"part of\" relationship needs to be expressed, use the `partOfGroups` assignment instead.\n\nMUST be a valid [Correlation ID](../concepts/identifiers.md#correlation-id).")
  private List<String> correlationIds;
  /**
   * Human-readable title.
   *
   * MUST NOT exceed 255 chars.
   * MUST NOT contain line breaks.
   * (Required)
   *
   */
  @JsonProperty("title")
  @JsonPropertyDescription("Human-readable title.\n\nMUST NOT exceed 255 chars.\nMUST NOT contain line breaks.")
  private String title;
  /**
   * Plain text short description.
   *
   * MUST NOT exceed 255 chars.
   * MUST NOT contain line breaks.
   *
   */
  @JsonProperty("shortDescription")
  @JsonPropertyDescription(
      "Plain text short description.\n\nMUST NOT exceed 255 chars.\nMUST NOT contain line breaks.")
  private String shortDescription;
  /**
   * Full description, notated in [CommonMark](https://spec.commonmark.org/) (Markdown).
   *
   * The description SHOULD not be excessive in length and is not meant to provide full documentation.
   * Detailed documentation SHOULD be attached as (typed) links.
   *
   */
  @JsonProperty("description")
  @JsonPropertyDescription(
      "Full description, notated in [CommonMark](https://spec.commonmark.org/) (Markdown).\n\nThe description SHOULD not be excessive in length and is not meant to provide full documentation.\nDetailed documentation SHOULD be attached as (typed) links.")
  private String description;
  /**
   * The complete [SemVer](https://semver.org/) version string.
   *
   * It MUST follow the [Semantic Versioning 2.0.0](https://semver.org/) standard.
   * It SHOULD be changed if the ORD information or referenced resource definitions changed.
   * It SHOULD express minor and patch changes that don't lead to incompatible changes.
   *
   * When the `version` major version changes, the [ORD ID](../concepts/identifiers.md#ord-id) `<majorVersion>` fragment SHOULD be updated to be identical.
   * If a resource definition file also contains a version number (e.g. [OpenAPI `info.version`](https://spec.openapis.org/oas/v3.1.1.html#info-object)), it SHOULD match the resource `version` whenever possible.
   * If the native version does not follow SemVer, it MUST be converted to valid SemVer for ORD, preserving its ordering and compatibility semantics as closely as possible.
   *
   * If the resource has been extended by the user, the change MUST be indicated via `lastUpdate`.
   * The `version` MUST not be bumped for changes in extensions.
   *
   * The general [Version and Lifecycle](../concepts/versioning-and-lifecycle.md) flow MUST be followed.
   *
   * Note: A change is only relevant for a version increment, if it affects the ORD resource or ORD taxonomy directly.
   * For example: If a resource within a `Package` changes, but the Package itself did not, the Package version does not need to be incremented.
   *
   */
  @JsonProperty("version")
  @JsonPropertyDescription(
      "The complete [SemVer](https://semver.org/) version string.\n\nIt MUST follow the [Semantic Versioning 2.0.0](https://semver.org/) standard.\nIt SHOULD be changed if the ORD information or referenced resource definitions changed.\nIt SHOULD express minor and patch changes that don't lead to incompatible changes.\n\nWhen the `version` major version changes, the [ORD ID](../concepts/identifiers.md#ord-id) `<majorVersion>` fragment SHOULD be updated to be identical.\nIf a resource definition file also contains a version number (e.g. [OpenAPI `info.version`](https://spec.openapis.org/oas/v3.1.1.html#info-object)), it SHOULD match the resource `version` whenever possible.\nIf the native version does not follow SemVer, it MUST be converted to valid SemVer for ORD, preserving its ordering and compatibility semantics as closely as possible.\n\nIf the resource has been extended by the user, the change MUST be indicated via `lastUpdate`.\nThe `version` MUST not be bumped for changes in extensions.\n\nThe general [Version and Lifecycle](../concepts/versioning-and-lifecycle.md) flow MUST be followed.\n\nNote: A change is only relevant for a version increment, if it affects the ORD resource or ORD taxonomy directly.\nFor example: If a resource within a `Package` changes, but the Package itself did not, the Package version does not need to be incremented.")
  private String version;
  /**
   * Optional, but RECOMMENDED indicator when (date-time) the last change to the resource (including its definitions) happened.
   *
   * The date format MUST comply with [RFC 3339, section 5.6](https://tools.ietf.org/html/rfc3339#section-5.6).
   *
   * When retrieved from an ORD aggregator, `lastUpdate` will be reliable there and reflect either the provider based update time or the aggregator processing time.
   * Therefore consumers MAY rely on it to detect changes to the metadata and the attached resource definition files.
   *
   * If the resource has attached definitions, either the `version` or `lastUpdate` property MUST be defined and updated to let the ORD aggregator know that they need to be fetched again.
   *
   * Together with `perspectives`, this property SHOULD be used to optimize the metadata crawling process of the ORD aggregators.
   *
   */
  @JsonProperty("lastUpdate")
  @JsonPropertyDescription(
      "Optional, but RECOMMENDED indicator when (date-time) the last change to the resource (including its definitions) happened.\n\nThe date format MUST comply with [RFC 3339, section 5.6](https://tools.ietf.org/html/rfc3339#section-5.6).\n\nWhen retrieved from an ORD aggregator, `lastUpdate` will be reliable there and reflect either the provider based update time or the aggregator processing time.\nTherefore consumers MAY rely on it to detect changes to the metadata and the attached resource definition files.\n\nIf the resource has attached definitions, either the `version` or `lastUpdate` property MUST be defined and updated to let the ORD aggregator know that they need to be fetched again.\n\nTogether with `perspectives`, this property SHOULD be used to optimize the metadata crawling process of the ORD aggregators.")
  private Date lastUpdate;
  /**
   * Defines metadata access control - which categories of consumers are allowed to discover and access the resource and its metadata.
   *
   * This controls who can see that the resource exists and retrieve its metadata level information.
   * It does NOT control runtime access to the resource itself - that is managed separately through authentication and authorization mechanisms.
   *
   * Use this to prevent exposing internal implementation details to inappropriate consumer audiences.
   *
   */
  @JsonProperty("visibility")
  @JsonPropertyDescription(
      "Defines metadata access control - which categories of consumers are allowed to discover and access the resource and its metadata.\n\nThis controls who can see that the resource exists and retrieve its metadata level information.\nIt does NOT control runtime access to the resource itself - that is managed separately through authentication and authorization mechanisms.\n\nUse this to prevent exposing internal implementation details to inappropriate consumer audiences.")
  private String visibility;
  /**
   * Defines the supported strategies for how the consumption credentials can be exchanged.
   *
   * Ideally, the system type supports a strategy that can automate the exchange.
   *
   */
  @JsonProperty("credentialExchangeStrategies")
  @JsonPropertyDescription(
      "Defines the supported strategies for how the consumption credentials can be exchanged.\n\nIdeally, the system type supports a strategy that can automate the exchange.")
  private List<CredentialExchangeStrategy> credentialExchangeStrategies;
  /**
   * Generic links with arbitrary meaning and content.
   *
   */
  @JsonProperty("links")
  @JsonPropertyDescription("Generic links with arbitrary meaning and content.")
  private List<Link> links;
  /**
   * List of free text style tags.
   * No special characters are allowed except `-`, `_`, `.`, `/` and ` `.
   *
   * Tags that are assigned to a `Package` are inherited to all of the ORD resources it contains.
   *
   */
  @JsonProperty("tags")
  @JsonPropertyDescription(
      "List of free text style tags.\nNo special characters are allowed except `-`, `_`, `.`, `/` and ` `.\n\nTags that are assigned to a `Package` are inherited to all of the ORD resources it contains.")
  private List<String> tags;
  /**
   * Labels
   * <p>
   * Generic key-value labels that can be applied to most ORD information.
   * They are defined as an object that may have arbitrary keys.
   * The value of a key is an array of strings.
   *
   * Labels can be used to attach technical information that cannot be expressed natively in ORD.
   * An ORD aggregator should allow to categorize and query information based on the labels provided.
   *
   * To learn more about the concept, see [Labels](../concepts/grouping-and-bundling#labels).
   *
   * If multiple parties rely on the existence of certain label information,
   * standardization through ORD SHOULD be preferred.
   *
   * Labels apply only to the ORD object on which they are published.
   * An ORD aggregator MUST NOT inherit labels attached to a `Package` to the resources it contains.
   * To apply a label to a resource, the provider must publish it directly on that resource.
   *
   * **RECOMMENDATION**: Use a [Concept ID](../concepts/identifiers.md#concept-id) as the label key to indicate ownership and avoid naming conflicts.
   * The namespace in the Concept ID clearly identifies who owns and defines the label's semantics.
   *
   */
  @JsonProperty("labels")
  @JsonPropertyDescription(
      "Generic key-value labels that can be applied to most ORD information.\nThey are defined as an object that may have arbitrary keys.\nThe value of a key is an array of strings.\n\nLabels can be used to attach technical information that cannot be expressed natively in ORD.\nAn ORD aggregator should allow to categorize and query information based on the labels provided.\n\nTo learn more about the concept, see [Labels](../concepts/grouping-and-bundling#labels).\n\nIf multiple parties rely on the existence of certain label information,\nstandardization through ORD SHOULD be preferred.\n\nLabels apply only to the ORD object on which they are published.\nAn ORD aggregator MUST NOT inherit labels attached to a `Package` to the resources it contains.\nTo apply a label to a resource, the provider must publish it directly on that resource.\n\n**RECOMMENDATION**: Use a [Concept ID](../concepts/identifiers.md#concept-id) as the label key to indicate ownership and avoid naming conflicts.\nThe namespace in the Concept ID clearly identifies who owns and defines the label's semantics.")
  private Labels labels;
  /**
   * Documentation Labels
   * <p>
   * Generic documentation labels that can be applied to most ORD information.
   * They are defined as an object that may have arbitrary keys.
   * The value of a key is an array of [CommonMark](https://spec.commonmark.org/) (Markdown) text.
   *
   * Documentation Labels can be used to attach human readable documentation that cannot be expressed natively in ORD.
   * A documentation tool (like an API Catalog) can use the documentation labels to provide generic documentation "snippets".
   * Due to the given structure they can be displayed e.g. as tables.
   *
   * The key of the documentation Label is plain-text (MUST not contain line breaks) and denotes the subject matter that is described.
   * The values (multiple can be provided for the same key) are [CommonMark](https://spec.commonmark.org/) (Markdown) text
   * which describes the subject matter or lists options for the key.
   *
   * In contrast to regular labels, documentation labels are not meant to be used to categorize or query information.
   *
   */
  @JsonProperty("documentationLabels")
  @JsonPropertyDescription(
      "Generic documentation labels that can be applied to most ORD information.\nThey are defined as an object that may have arbitrary keys.\nThe value of a key is an array of [CommonMark](https://spec.commonmark.org/) (Markdown) text.\n\nDocumentation Labels can be used to attach human readable documentation that cannot be expressed natively in ORD.\nA documentation tool (like an API Catalog) can use the documentation labels to provide generic documentation \"snippets\".\nDue to the given structure they can be displayed e.g. as tables.\n\nThe key of the documentation Label is plain-text (MUST not contain line breaks) and denotes the subject matter that is described.\nThe values (multiple can be provided for the same key) are [CommonMark](https://spec.commonmark.org/) (Markdown) text\nwhich describes the subject matter or lists options for the key.\n\nIn contrast to regular labels, documentation labels are not meant to be used to categorize or query information.")
  private DocumentationLabels documentationLabels;

  /**
   * The ORD ID is a stable, globally unique ID for ORD resources or taxonomy.
   *
   * It MUST be a valid [ORD ID](../concepts/identifiers.md#ord-id) of the appropriate ORD type.
   * (Required)
   *
   */
  @JsonProperty("ordId")
  public String getOrdId() {
    return ordId;
  }

  /**
   * The ORD ID is a stable, globally unique ID for ORD resources or taxonomy.
   *
   * It MUST be a valid [ORD ID](../concepts/identifiers.md#ord-id) of the appropriate ORD type.
   * (Required)
   *
   */
  @JsonProperty("ordId")
  public void setOrdId(String ordId) {
    this.ordId = ordId;
  }

  public ConsumptionBundle withOrdId(String ordId) {
    this.ordId = ordId;
    return this;
  }

  /**
   * The locally unique ID under which this resource can be looked up / resolved in the described system itself.
   * Unlike the ORD ID it's not globally unique, but it may be useful to document the original ID / technical name.
   *
   * It MAY also be used as the `<resourceName>` fragment in the ORD ID, IF it can fulfill the charset and length limitations within the ORD ID.
   * But since this is not always possible, no assumptions MUST be made about the local ID being the same as the `<resourceName>` fragment in the ORD ID.
   *
   * The local ID is defined by the described system.
   * It MUST NOT contain line breaks or exceed 4096 characters.
   *
   */
  @JsonProperty("localId")
  public String getLocalId() {
    return localId;
  }

  /**
   * The locally unique ID under which this resource can be looked up / resolved in the described system itself.
   * Unlike the ORD ID it's not globally unique, but it may be useful to document the original ID / technical name.
   *
   * It MAY also be used as the `<resourceName>` fragment in the ORD ID, IF it can fulfill the charset and length limitations within the ORD ID.
   * But since this is not always possible, no assumptions MUST be made about the local ID being the same as the `<resourceName>` fragment in the ORD ID.
   *
   * The local ID is defined by the described system.
   * It MUST NOT contain line breaks or exceed 4096 characters.
   *
   */
  @JsonProperty("localId")
  public void setLocalId(String localId) {
    this.localId = localId;
  }

  public ConsumptionBundle withLocalId(String localId) {
    this.localId = localId;
    return this;
  }

  /**
   * Correlation IDs can be used to create a reference to related data in other repositories (especially to the system of record).
   *
   * They express an "identity" / "equals" / "mappable" relationship to the target ID.
   *
   * If a "part of" relationship needs to be expressed, use the `partOfGroups` assignment instead.
   *
   * MUST be a valid [Correlation ID](../concepts/identifiers.md#correlation-id).
   *
   */
  @JsonProperty("correlationIds")
  public List<String> getCorrelationIds() {
    return correlationIds;
  }

  /**
   * Correlation IDs can be used to create a reference to related data in other repositories (especially to the system of record).
   *
   * They express an "identity" / "equals" / "mappable" relationship to the target ID.
   *
   * If a "part of" relationship needs to be expressed, use the `partOfGroups` assignment instead.
   *
   * MUST be a valid [Correlation ID](../concepts/identifiers.md#correlation-id).
   *
   */
  @JsonProperty("correlationIds")
  public void setCorrelationIds(List<String> correlationIds) {
    this.correlationIds = correlationIds;
  }

  public ConsumptionBundle withCorrelationIds(List<String> correlationIds) {
    this.correlationIds = correlationIds;
    return this;
  }

  /**
   * Human-readable title.
   *
   * MUST NOT exceed 255 chars.
   * MUST NOT contain line breaks.
   * (Required)
   *
   */
  @JsonProperty("title")
  public String getTitle() {
    return title;
  }

  /**
   * Human-readable title.
   *
   * MUST NOT exceed 255 chars.
   * MUST NOT contain line breaks.
   * (Required)
   *
   */
  @JsonProperty("title")
  public void setTitle(String title) {
    this.title = title;
  }

  public ConsumptionBundle withTitle(String title) {
    this.title = title;
    return this;
  }

  /**
   * Plain text short description.
   *
   * MUST NOT exceed 255 chars.
   * MUST NOT contain line breaks.
   *
   */
  @JsonProperty("shortDescription")
  public String getShortDescription() {
    return shortDescription;
  }

  /**
   * Plain text short description.
   *
   * MUST NOT exceed 255 chars.
   * MUST NOT contain line breaks.
   *
   */
  @JsonProperty("shortDescription")
  public void setShortDescription(String shortDescription) {
    this.shortDescription = shortDescription;
  }

  public ConsumptionBundle withShortDescription(String shortDescription) {
    this.shortDescription = shortDescription;
    return this;
  }

  /**
   * Full description, notated in [CommonMark](https://spec.commonmark.org/) (Markdown).
   *
   * The description SHOULD not be excessive in length and is not meant to provide full documentation.
   * Detailed documentation SHOULD be attached as (typed) links.
   *
   */
  @JsonProperty("description")
  public String getDescription() {
    return description;
  }

  /**
   * Full description, notated in [CommonMark](https://spec.commonmark.org/) (Markdown).
   *
   * The description SHOULD not be excessive in length and is not meant to provide full documentation.
   * Detailed documentation SHOULD be attached as (typed) links.
   *
   */
  @JsonProperty("description")
  public void setDescription(String description) {
    this.description = description;
  }

  public ConsumptionBundle withDescription(String description) {
    this.description = description;
    return this;
  }

  /**
   * The complete [SemVer](https://semver.org/) version string.
   *
   * It MUST follow the [Semantic Versioning 2.0.0](https://semver.org/) standard.
   * It SHOULD be changed if the ORD information or referenced resource definitions changed.
   * It SHOULD express minor and patch changes that don't lead to incompatible changes.
   *
   * When the `version` major version changes, the [ORD ID](../concepts/identifiers.md#ord-id) `<majorVersion>` fragment SHOULD be updated to be identical.
   * If a resource definition file also contains a version number (e.g. [OpenAPI `info.version`](https://spec.openapis.org/oas/v3.1.1.html#info-object)), it SHOULD match the resource `version` whenever possible.
   * If the native version does not follow SemVer, it MUST be converted to valid SemVer for ORD, preserving its ordering and compatibility semantics as closely as possible.
   *
   * If the resource has been extended by the user, the change MUST be indicated via `lastUpdate`.
   * The `version` MUST not be bumped for changes in extensions.
   *
   * The general [Version and Lifecycle](../concepts/versioning-and-lifecycle.md) flow MUST be followed.
   *
   * Note: A change is only relevant for a version increment, if it affects the ORD resource or ORD taxonomy directly.
   * For example: If a resource within a `Package` changes, but the Package itself did not, the Package version does not need to be incremented.
   *
   */
  @JsonProperty("version")
  public String getVersion() {
    return version;
  }

  /**
   * The complete [SemVer](https://semver.org/) version string.
   *
   * It MUST follow the [Semantic Versioning 2.0.0](https://semver.org/) standard.
   * It SHOULD be changed if the ORD information or referenced resource definitions changed.
   * It SHOULD express minor and patch changes that don't lead to incompatible changes.
   *
   * When the `version` major version changes, the [ORD ID](../concepts/identifiers.md#ord-id) `<majorVersion>` fragment SHOULD be updated to be identical.
   * If a resource definition file also contains a version number (e.g. [OpenAPI `info.version`](https://spec.openapis.org/oas/v3.1.1.html#info-object)), it SHOULD match the resource `version` whenever possible.
   * If the native version does not follow SemVer, it MUST be converted to valid SemVer for ORD, preserving its ordering and compatibility semantics as closely as possible.
   *
   * If the resource has been extended by the user, the change MUST be indicated via `lastUpdate`.
   * The `version` MUST not be bumped for changes in extensions.
   *
   * The general [Version and Lifecycle](../concepts/versioning-and-lifecycle.md) flow MUST be followed.
   *
   * Note: A change is only relevant for a version increment, if it affects the ORD resource or ORD taxonomy directly.
   * For example: If a resource within a `Package` changes, but the Package itself did not, the Package version does not need to be incremented.
   *
   */
  @JsonProperty("version")
  public void setVersion(String version) {
    this.version = version;
  }

  public ConsumptionBundle withVersion(String version) {
    this.version = version;
    return this;
  }

  /**
   * Optional, but RECOMMENDED indicator when (date-time) the last change to the resource (including its definitions) happened.
   *
   * The date format MUST comply with [RFC 3339, section 5.6](https://tools.ietf.org/html/rfc3339#section-5.6).
   *
   * When retrieved from an ORD aggregator, `lastUpdate` will be reliable there and reflect either the provider based update time or the aggregator processing time.
   * Therefore consumers MAY rely on it to detect changes to the metadata and the attached resource definition files.
   *
   * If the resource has attached definitions, either the `version` or `lastUpdate` property MUST be defined and updated to let the ORD aggregator know that they need to be fetched again.
   *
   * Together with `perspectives`, this property SHOULD be used to optimize the metadata crawling process of the ORD aggregators.
   *
   */
  @JsonProperty("lastUpdate")
  public Date getLastUpdate() {
    return lastUpdate;
  }

  /**
   * Optional, but RECOMMENDED indicator when (date-time) the last change to the resource (including its definitions) happened.
   *
   * The date format MUST comply with [RFC 3339, section 5.6](https://tools.ietf.org/html/rfc3339#section-5.6).
   *
   * When retrieved from an ORD aggregator, `lastUpdate` will be reliable there and reflect either the provider based update time or the aggregator processing time.
   * Therefore consumers MAY rely on it to detect changes to the metadata and the attached resource definition files.
   *
   * If the resource has attached definitions, either the `version` or `lastUpdate` property MUST be defined and updated to let the ORD aggregator know that they need to be fetched again.
   *
   * Together with `perspectives`, this property SHOULD be used to optimize the metadata crawling process of the ORD aggregators.
   *
   */
  @JsonProperty("lastUpdate")
  public void setLastUpdate(Date lastUpdate) {
    this.lastUpdate = lastUpdate;
  }

  public ConsumptionBundle withLastUpdate(Date lastUpdate) {
    this.lastUpdate = lastUpdate;
    return this;
  }

  /**
   * Defines metadata access control - which categories of consumers are allowed to discover and access the resource and its metadata.
   *
   * This controls who can see that the resource exists and retrieve its metadata level information.
   * It does NOT control runtime access to the resource itself - that is managed separately through authentication and authorization mechanisms.
   *
   * Use this to prevent exposing internal implementation details to inappropriate consumer audiences.
   *
   */
  @JsonProperty("visibility")
  public String getVisibility() {
    return visibility;
  }

  /**
   * Defines metadata access control - which categories of consumers are allowed to discover and access the resource and its metadata.
   *
   * This controls who can see that the resource exists and retrieve its metadata level information.
   * It does NOT control runtime access to the resource itself - that is managed separately through authentication and authorization mechanisms.
   *
   * Use this to prevent exposing internal implementation details to inappropriate consumer audiences.
   *
   */
  @JsonProperty("visibility")
  public void setVisibility(String visibility) {
    this.visibility = visibility;
  }

  public ConsumptionBundle withVisibility(String visibility) {
    this.visibility = visibility;
    return this;
  }

  /**
   * Defines the supported strategies for how the consumption credentials can be exchanged.
   *
   * Ideally, the system type supports a strategy that can automate the exchange.
   *
   */
  @JsonProperty("credentialExchangeStrategies")
  public List<CredentialExchangeStrategy> getCredentialExchangeStrategies() {
    return credentialExchangeStrategies;
  }

  /**
   * Defines the supported strategies for how the consumption credentials can be exchanged.
   *
   * Ideally, the system type supports a strategy that can automate the exchange.
   *
   */
  @JsonProperty("credentialExchangeStrategies")
  public void setCredentialExchangeStrategies(List<CredentialExchangeStrategy> credentialExchangeStrategies) {
    this.credentialExchangeStrategies = credentialExchangeStrategies;
  }

  public ConsumptionBundle withCredentialExchangeStrategies(
      List<CredentialExchangeStrategy> credentialExchangeStrategies) {
    this.credentialExchangeStrategies = credentialExchangeStrategies;
    return this;
  }

  /**
   * Generic links with arbitrary meaning and content.
   *
   */
  @JsonProperty("links")
  public List<Link> getLinks() {
    return links;
  }

  /**
   * Generic links with arbitrary meaning and content.
   *
   */
  @JsonProperty("links")
  public void setLinks(List<Link> links) {
    this.links = links;
  }

  public ConsumptionBundle withLinks(List<Link> links) {
    this.links = links;
    return this;
  }

  /**
   * List of free text style tags.
   * No special characters are allowed except `-`, `_`, `.`, `/` and ` `.
   *
   * Tags that are assigned to a `Package` are inherited to all of the ORD resources it contains.
   *
   */
  @JsonProperty("tags")
  public List<String> getTags() {
    return tags;
  }

  /**
   * List of free text style tags.
   * No special characters are allowed except `-`, `_`, `.`, `/` and ` `.
   *
   * Tags that are assigned to a `Package` are inherited to all of the ORD resources it contains.
   *
   */
  @JsonProperty("tags")
  public void setTags(List<String> tags) {
    this.tags = tags;
  }

  public ConsumptionBundle withTags(List<String> tags) {
    this.tags = tags;
    return this;
  }

  /**
   * Labels
   * <p>
   * Generic key-value labels that can be applied to most ORD information.
   * They are defined as an object that may have arbitrary keys.
   * The value of a key is an array of strings.
   *
   * Labels can be used to attach technical information that cannot be expressed natively in ORD.
   * An ORD aggregator should allow to categorize and query information based on the labels provided.
   *
   * To learn more about the concept, see [Labels](../concepts/grouping-and-bundling#labels).
   *
   * If multiple parties rely on the existence of certain label information,
   * standardization through ORD SHOULD be preferred.
   *
   * Labels apply only to the ORD object on which they are published.
   * An ORD aggregator MUST NOT inherit labels attached to a `Package` to the resources it contains.
   * To apply a label to a resource, the provider must publish it directly on that resource.
   *
   * **RECOMMENDATION**: Use a [Concept ID](../concepts/identifiers.md#concept-id) as the label key to indicate ownership and avoid naming conflicts.
   * The namespace in the Concept ID clearly identifies who owns and defines the label's semantics.
   *
   */
  @JsonProperty("labels")
  public Labels getLabels() {
    return labels;
  }

  /**
   * Labels
   * <p>
   * Generic key-value labels that can be applied to most ORD information.
   * They are defined as an object that may have arbitrary keys.
   * The value of a key is an array of strings.
   *
   * Labels can be used to attach technical information that cannot be expressed natively in ORD.
   * An ORD aggregator should allow to categorize and query information based on the labels provided.
   *
   * To learn more about the concept, see [Labels](../concepts/grouping-and-bundling#labels).
   *
   * If multiple parties rely on the existence of certain label information,
   * standardization through ORD SHOULD be preferred.
   *
   * Labels apply only to the ORD object on which they are published.
   * An ORD aggregator MUST NOT inherit labels attached to a `Package` to the resources it contains.
   * To apply a label to a resource, the provider must publish it directly on that resource.
   *
   * **RECOMMENDATION**: Use a [Concept ID](../concepts/identifiers.md#concept-id) as the label key to indicate ownership and avoid naming conflicts.
   * The namespace in the Concept ID clearly identifies who owns and defines the label's semantics.
   *
   */
  @JsonProperty("labels")
  public void setLabels(Labels labels) {
    this.labels = labels;
  }

  public ConsumptionBundle withLabels(Labels labels) {
    this.labels = labels;
    return this;
  }

  /**
   * Documentation Labels
   * <p>
   * Generic documentation labels that can be applied to most ORD information.
   * They are defined as an object that may have arbitrary keys.
   * The value of a key is an array of [CommonMark](https://spec.commonmark.org/) (Markdown) text.
   *
   * Documentation Labels can be used to attach human readable documentation that cannot be expressed natively in ORD.
   * A documentation tool (like an API Catalog) can use the documentation labels to provide generic documentation "snippets".
   * Due to the given structure they can be displayed e.g. as tables.
   *
   * The key of the documentation Label is plain-text (MUST not contain line breaks) and denotes the subject matter that is described.
   * The values (multiple can be provided for the same key) are [CommonMark](https://spec.commonmark.org/) (Markdown) text
   * which describes the subject matter or lists options for the key.
   *
   * In contrast to regular labels, documentation labels are not meant to be used to categorize or query information.
   *
   */
  @JsonProperty("documentationLabels")
  public DocumentationLabels getDocumentationLabels() {
    return documentationLabels;
  }

  /**
   * Documentation Labels
   * <p>
   * Generic documentation labels that can be applied to most ORD information.
   * They are defined as an object that may have arbitrary keys.
   * The value of a key is an array of [CommonMark](https://spec.commonmark.org/) (Markdown) text.
   *
   * Documentation Labels can be used to attach human readable documentation that cannot be expressed natively in ORD.
   * A documentation tool (like an API Catalog) can use the documentation labels to provide generic documentation "snippets".
   * Due to the given structure they can be displayed e.g. as tables.
   *
   * The key of the documentation Label is plain-text (MUST not contain line breaks) and denotes the subject matter that is described.
   * The values (multiple can be provided for the same key) are [CommonMark](https://spec.commonmark.org/) (Markdown) text
   * which describes the subject matter or lists options for the key.
   *
   * In contrast to regular labels, documentation labels are not meant to be used to categorize or query information.
   *
   */
  @JsonProperty("documentationLabels")
  public void setDocumentationLabels(DocumentationLabels documentationLabels) {
    this.documentationLabels = documentationLabels;
  }

  public ConsumptionBundle withDocumentationLabels(DocumentationLabels documentationLabels) {
    this.documentationLabels = documentationLabels;
    return this;
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append(ConsumptionBundle.class.getName())
        .append('@')
        .append(Integer.toHexString(System.identityHashCode(this)))
        .append('[');
    sb.append("ordId");
    sb.append('=');
    sb.append(((this.ordId == null) ? "<null>" : this.ordId));
    sb.append(',');
    sb.append("localId");
    sb.append('=');
    sb.append(((this.localId == null) ? "<null>" : this.localId));
    sb.append(',');
    sb.append("correlationIds");
    sb.append('=');
    sb.append(((this.correlationIds == null) ? "<null>" : this.correlationIds));
    sb.append(',');
    sb.append("title");
    sb.append('=');
    sb.append(((this.title == null) ? "<null>" : this.title));
    sb.append(',');
    sb.append("shortDescription");
    sb.append('=');
    sb.append(((this.shortDescription == null) ? "<null>" : this.shortDescription));
    sb.append(',');
    sb.append("description");
    sb.append('=');
    sb.append(((this.description == null) ? "<null>" : this.description));
    sb.append(',');
    sb.append("version");
    sb.append('=');
    sb.append(((this.version == null) ? "<null>" : this.version));
    sb.append(',');
    sb.append("lastUpdate");
    sb.append('=');
    sb.append(((this.lastUpdate == null) ? "<null>" : this.lastUpdate));
    sb.append(',');
    sb.append("visibility");
    sb.append('=');
    sb.append(((this.visibility == null) ? "<null>" : this.visibility));
    sb.append(',');
    sb.append("credentialExchangeStrategies");
    sb.append('=');
    sb.append(((this.credentialExchangeStrategies == null) ? "<null>" : this.credentialExchangeStrategies));
    sb.append(',');
    sb.append("links");
    sb.append('=');
    sb.append(((this.links == null) ? "<null>" : this.links));
    sb.append(',');
    sb.append("tags");
    sb.append('=');
    sb.append(((this.tags == null) ? "<null>" : this.tags));
    sb.append(',');
    sb.append("labels");
    sb.append('=');
    sb.append(((this.labels == null) ? "<null>" : this.labels));
    sb.append(',');
    sb.append("documentationLabels");
    sb.append('=');
    sb.append(((this.documentationLabels == null) ? "<null>" : this.documentationLabels));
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
    result = ((result * 31) + ((this.visibility == null) ? 0 : this.visibility.hashCode()));
    result = ((result * 31)
        + ((this.credentialExchangeStrategies == null) ? 0 : this.credentialExchangeStrategies.hashCode()));
    result = ((result * 31) + ((this.description == null) ? 0 : this.description.hashCode()));
    result = ((result * 31) + ((this.shortDescription == null) ? 0 : this.shortDescription.hashCode()));
    result = ((result * 31) + ((this.title == null) ? 0 : this.title.hashCode()));
    result = ((result * 31) + ((this.ordId == null) ? 0 : this.ordId.hashCode()));
    result = ((result * 31) + ((this.localId == null) ? 0 : this.localId.hashCode()));
    result = ((result * 31) + ((this.version == null) ? 0 : this.version.hashCode()));
    result = ((result * 31) + ((this.tags == null) ? 0 : this.tags.hashCode()));
    result = ((result * 31) + ((this.labels == null) ? 0 : this.labels.hashCode()));
    result = ((result * 31) + ((this.documentationLabels == null) ? 0 : this.documentationLabels.hashCode()));
    result = ((result * 31) + ((this.correlationIds == null) ? 0 : this.correlationIds.hashCode()));
    result = ((result * 31) + ((this.lastUpdate == null) ? 0 : this.lastUpdate.hashCode()));
    result = ((result * 31) + ((this.links == null) ? 0 : this.links.hashCode()));
    return result;
  }

  @Override
  public boolean equals(Object other) {
    if (other == this) {
      return true;
    }
    if ((other instanceof ConsumptionBundle) == false) {
      return false;
    }
    ConsumptionBundle rhs = ((ConsumptionBundle) other);
    return (((((((((((((((this.visibility == rhs.visibility)
                                                            || ((this
                                                                        .visibility
                                                                    != null)
                                                                && this
                                                                    .visibility
                                                                    .equals(
                                                                        rhs.visibility)))
                                                        && ((this
                                                                    .credentialExchangeStrategies
                                                                == rhs.credentialExchangeStrategies)
                                                            || ((this
                                                                        .credentialExchangeStrategies
                                                                    != null)
                                                                && this
                                                                    .credentialExchangeStrategies
                                                                    .equals(
                                                                        rhs.credentialExchangeStrategies))))
                                                    && ((this
                                                                .description
                                                            == rhs.description)
                                                        || ((this
                                                                    .description
                                                                != null)
                                                            && this
                                                                .description
                                                                .equals(
                                                                    rhs.description))))
                                                && ((this
                                                            .shortDescription
                                                        == rhs.shortDescription)
                                                    || ((this
                                                                .shortDescription
                                                            != null)
                                                        && this
                                                            .shortDescription
                                                            .equals(
                                                                rhs.shortDescription))))
                                            && ((this.title == rhs.title)
                                                || ((this.title != null)
                                                    && this.title
                                                        .equals(
                                                            rhs.title))))
                                        && ((this.ordId == rhs.ordId)
                                            || ((this.ordId != null)
                                                && this.ordId.equals(
                                                    rhs.ordId))))
                                    && ((this.localId == rhs.localId)
                                        || ((this.localId != null)
                                            && this.localId.equals(
                                                rhs.localId))))
                                && ((this.version == rhs.version)
                                    || ((this.version != null)
                                        && this.version.equals(rhs.version))))
                            && ((this.tags == rhs.tags)
                                || ((this.tags != null) && this.tags.equals(rhs.tags))))
                        && ((this.labels == rhs.labels)
                            || ((this.labels != null) && this.labels.equals(rhs.labels))))
                    && ((this.documentationLabels == rhs.documentationLabels)
                        || ((this.documentationLabels != null)
                            && this.documentationLabels.equals(rhs.documentationLabels))))
                && ((this.correlationIds == rhs.correlationIds)
                    || ((this.correlationIds != null)
                        && this.correlationIds.equals(rhs.correlationIds))))
            && ((this.lastUpdate == rhs.lastUpdate)
                || ((this.lastUpdate != null) && this.lastUpdate.equals(rhs.lastUpdate))))
        && ((this.links == rhs.links) || ((this.links != null) && this.links.equals(rhs.links))));
  }
}
