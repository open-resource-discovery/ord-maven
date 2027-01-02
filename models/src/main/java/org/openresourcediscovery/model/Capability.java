package org.openresourcediscovery.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import java.util.Date;
import java.util.List;

/**
 * Capability
 * <p>
 * Capabilities can be used to describe use case specific capabilities, most notably supported features or additional information (like configuration) that needs to be understood from outside.
 * This is a generic ORD concept that aims to cover many different capability discovery use cases that would otherwise need be implemented as individual service provider interfaces (SPIs).
 * To avoid accidental ORD ID collisions between capabilities of different types, publishers are RECOMMENDED to include the capability type in the ORD ID.
 * The type can be represented either as a sub-context namespace, for example `foo.bar.skill:capability:disputeSummarization:v1`, or as a suffix in the local identifier, for example `foo.bar:capability:disputeSummarizationSkill:v1`.
 *
 * If a capability needs to expose more information than possible with generic capability properties, a custom capability definition can be defined and referenced in ORD.
 * This is the same idea and mechanism as with API resources and their resource definition formats.
 *
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
  "ordId",
  "localId",
  "correlationIds",
  "type",
  "customType",
  "title",
  "shortDescription",
  "description",
  "aiHint",
  "partOfPackage",
  "partOfGroups",
  "partOfProducts",
  "version",
  "lastUpdate",
  "visibility",
  "releaseStatus",
  "disabled",
  "minSystemVersion",
  "responsible",
  "deprecationDate",
  "sunsetDate",
  "successors",
  "changelogEntries",
  "relatedEntityTypes",
  "relatedApiResources",
  "relatedEventResources",
  "relatedCapabilities",
  "integrationDependencies",
  "definitions",
  "links",
  "extensible",
  "countries",
  "lineOfBusiness",
  "industry",
  "tags",
  "labels",
  "documentationLabels",
  "policyLevels",
  "systemInstanceAware"
})
public class Capability {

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
   * Type of the Capability
   * (Required)
   *
   */
  @JsonProperty("type")
  @JsonPropertyDescription("Type of the Capability")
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
   * Hint for AI consumers (LLMs, agent orchestrators) on how to use or interpret this resource.
   * Intentionally separate from human-facing `description` so both can evolve independently.
   * SHOULD be written in [CommonMark](https://spec.commonmark.org/) (Markdown).
   *
   * For guidance and best practices, see [AI Agents and Protocols](../concepts/ai-agents-and-protocols#ai-hints-on-ord-resources).
   *
   */
  @JsonProperty("aiHint")
  @JsonPropertyDescription(
      "Hint for AI consumers (LLMs, agent orchestrators) on how to use or interpret this resource.\nIntentionally separate from human-facing `description` so both can evolve independently.\nSHOULD be written in [CommonMark](https://spec.commonmark.org/) (Markdown).\n\nFor guidance and best practices, see [AI Agents and Protocols](../concepts/ai-agents-and-protocols#ai-hints-on-ord-resources).")
  private String aiHint;
  /**
   * Defines which Package the resource is part of.
   *
   * MUST be a valid reference to a [Package](#package) ORD ID.
   *
   * Every resource MUST be part of one package.
   * (Required)
   *
   */
  @JsonProperty("partOfPackage")
  @JsonPropertyDescription(
      "Defines which Package the resource is part of.\n\nMUST be a valid reference to a [Package](#package) ORD ID.\n\nEvery resource MUST be part of one package.")
  private String partOfPackage;
  /**
   * Defines which groups the resource is assigned to.
   *
   * The property is optional, but if given the value MUST be an array of valid Group IDs.
   *
   * Groups are a lightweight custom taxonomy concept.
   * They express a "part of" relationship to the chosen group concept.
   * If an "identity / equals" relationship needs to be expressed, use the `correlationIds` instead.
   *
   * All resources that share the same group ID assignment are effectively grouped together.
   *
   * **Visibility:** Groups and Group Types may carry a `visibility`. Aggregators and consumers MUST NOT expose
   * group assignments to audiences whose access level exceeds the referenced Group's (or Group Type's) visibility.
   * See [Visibility of Groups and Group Types](../concepts/grouping-and-bundling#visibility-of-groups-and-group-types).
   *
   */
  @JsonProperty("partOfGroups")
  @JsonPropertyDescription(
      "Defines which groups the resource is assigned to.\n\nThe property is optional, but if given the value MUST be an array of valid Group IDs.\n\nGroups are a lightweight custom taxonomy concept.\nThey express a \"part of\" relationship to the chosen group concept.\nIf an \"identity / equals\" relationship needs to be expressed, use the `correlationIds` instead.\n\nAll resources that share the same group ID assignment are effectively grouped together.\n\n**Visibility:** Groups and Group Types may carry a `visibility`. Aggregators and consumers MUST NOT expose\ngroup assignments to audiences whose access level exceeds the referenced Group's (or Group Type's) visibility.\nSee [Visibility of Groups and Group Types](../concepts/grouping-and-bundling#visibility-of-groups-and-group-types).")
  private List<String> partOfGroups;
  /**
   * List of products this package and its resources are a part of.
   *
   * MUST be a valid reference to a [Product](#product) ORD ID.
   *
   * `partOfProducts` assigned to a `Package` are inherited by all ORD resources it contains.
   * Resource-level `partOfProducts` assignments MUST be merged with the inherited Package assignments without duplicates.
   *
   * Every ORD resource SHOULD be assigned to at least one product, either directly or inherited from its package.
   * Setting `partOfProducts` on the package is the preferred approach, as it propagates automatically to all contained resources.
   *
   */
  @JsonProperty("partOfProducts")
  @JsonPropertyDescription(
      "List of products this package and its resources are a part of.\n\nMUST be a valid reference to a [Product](#product) ORD ID.\n\n`partOfProducts` assigned to a `Package` are inherited by all ORD resources it contains.\nResource-level `partOfProducts` assignments MUST be merged with the inherited Package assignments without duplicates.\n\nEvery ORD resource SHOULD be assigned to at least one product, either directly or inherited from its package.\nSetting `partOfProducts` on the package is the preferred approach, as it propagates automatically to all contained resources.")
  private List<String> partOfProducts;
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
   * (Required)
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
   * (Required)
   *
   */
  @JsonProperty("visibility")
  @JsonPropertyDescription(
      "Defines metadata access control - which categories of consumers are allowed to discover and access the resource and its metadata.\n\nThis controls who can see that the resource exists and retrieve its metadata level information.\nIt does NOT control runtime access to the resource itself - that is managed separately through authentication and authorization mechanisms.\n\nUse this to prevent exposing internal implementation details to inappropriate consumer audiences.")
  private String visibility;
  /**
   * Defines the maturity level and stability commitment for the resource's API contract (interface, behavior, data models).
   *
   * This indicates whether the resource may undergo backward-incompatible changes. It helps consumers understand the risk
   * of depending on the resource and whether it's suitable for production use.
   *
   * Note: This is independent of `visibility` and does not imply availability guarantees or SLAs - it concerns only the API contract stability.
   *
   * See [Lifecycle](../concepts/versioning-and-lifecycle.md#lifecycle) and [Compatibility](../concepts/versioning-and-lifecycle.md#compatibility) for more details.
   * (Required)
   *
   */
  @JsonProperty("releaseStatus")
  @JsonPropertyDescription(
      "Defines the maturity level and stability commitment for the resource's API contract (interface, behavior, data models).\n\nThis indicates whether the resource may undergo backward-incompatible changes. It helps consumers understand the risk\nof depending on the resource and whether it's suitable for production use.\n\nNote: This is independent of `visibility` and does not imply availability guarantees or SLAs - it concerns only the API contract stability.\n\nSee [Lifecycle](../concepts/versioning-and-lifecycle.md#lifecycle) and [Compatibility](../concepts/versioning-and-lifecycle.md#compatibility) for more details.")
  private String releaseStatus;
  /**
   * Indicates that this resource is currently not available for consumption at runtime, but could be configured to be so.
   * This can happen either because it has not been setup for use or disabled by an admin / user.
   *
   * If the resource is not available in principle for a particular system instance, e.g. due to lack of entitlement, it MUST not be described in the system-instance-aware perspective.
   *
   * This property can only reflect the knowledge of the described system instance itself.
   * Outside factors for availability can't need to be considered (e.g. network connectivity, middlewares).
   *
   * A disabled resource MAY skip describing its resource definitions.
   *
   *
   */
  @JsonProperty("disabled")
  @JsonPropertyDescription(
      "Indicates that this resource is currently not available for consumption at runtime, but could be configured to be so.\nThis can happen either because it has not been setup for use or disabled by an admin / user.\n\nIf the resource is not available in principle for a particular system instance, e.g. due to lack of entitlement, it MUST not be described in the system-instance-aware perspective.\n\nThis property can only reflect the knowledge of the described system instance itself.\nOutside factors for availability can't need to be considered (e.g. network connectivity, middlewares).\n\nA disabled resource MAY skip describing its resource definitions.\n")
  private Boolean disabled = false;
  /**
   * The resource has been introduced in the given [system version](../index.md#system-version).
   * This implies that the resource is only available if the system instance is of at least that system version.
   *
   * It MUST follow the [Semantic Versioning 2.0.0](https://semver.org/) standard.
   *
   */
  @JsonProperty("minSystemVersion")
  @JsonPropertyDescription(
      "The resource has been introduced in the given [system version](../index.md#system-version).\nThis implies that the resource is only available if the system instance is of at least that system version.\n\nIt MUST follow the [Semantic Versioning 2.0.0](https://semver.org/) standard.")
  private String minSystemVersion;
  /**
   * Contains typically the organization that is responsible in the sense of RACI matrix for this ORD resource. This includes support and feature requests. It is maintained as correlation id to for example support components.
   *
   */
  @JsonProperty("responsible")
  @JsonPropertyDescription(
      "Contains typically the organization that is responsible in the sense of RACI matrix for this ORD resource. This includes support and feature requests. It is maintained as correlation id to for example support components.")
  private String responsible;
  /**
   * The deprecation date defines when the resource has been set as deprecated.
   * This is not to be confused with the `sunsetDate` which defines when the resource will be actually sunset, aka. decommissioned / removed / archived.
   *
   * The date format MUST comply with [RFC 3339, section 5.6](https://tools.ietf.org/html/rfc3339#section-5.6).
   *
   */
  @JsonProperty("deprecationDate")
  @JsonPropertyDescription(
      "The deprecation date defines when the resource has been set as deprecated.\nThis is not to be confused with the `sunsetDate` which defines when the resource will be actually sunset, aka. decommissioned / removed / archived.\n\nThe date format MUST comply with [RFC 3339, section 5.6](https://tools.ietf.org/html/rfc3339#section-5.6).")
  private Date deprecationDate;
  /**
   * The sunset date defines when the resource is scheduled to be decommissioned / removed / archived.
   *
   * If the `releaseStatus` is set to `deprecated`, the `sunsetDate` SHOULD be provided (if already known).
   * Once the sunset date is known and ready to be communicated externally, it MUST be provided here.
   *
   * The date format MUST comply with [RFC 3339, section 5.6](https://tools.ietf.org/html/rfc3339#section-5.6).
   *
   */
  @JsonProperty("sunsetDate")
  @JsonPropertyDescription(
      "The sunset date defines when the resource is scheduled to be decommissioned / removed / archived.\n\nIf the `releaseStatus` is set to `deprecated`, the `sunsetDate` SHOULD be provided (if already known).\nOnce the sunset date is known and ready to be communicated externally, it MUST be provided here.\n\nThe date format MUST comply with [RFC 3339, section 5.6](https://tools.ietf.org/html/rfc3339#section-5.6).")
  private Date sunsetDate;
  /**
   * The successor resource(s).
   *
   * MUST be a valid reference to an ORD ID.
   *
   * If the `releaseStatus` is set to `deprecated`, `successors` MUST be provided if one exists.
   * If `successors` is given, the described resource SHOULD set its `releaseStatus` to `deprecated`.
   *
   */
  @JsonProperty("successors")
  @JsonPropertyDescription(
      "The successor resource(s).\n\nMUST be a valid reference to an ORD ID.\n\nIf the `releaseStatus` is set to `deprecated`, `successors` MUST be provided if one exists.\nIf `successors` is given, the described resource SHOULD set its `releaseStatus` to `deprecated`.")
  private List<String> successors;
  /**
   * Contains changelog entries that summarize changes with special regards to version and releaseStatus
   *
   */
  @JsonProperty("changelogEntries")
  @JsonPropertyDescription(
      "Contains changelog entries that summarize changes with special regards to version and releaseStatus")
  private List<ChangelogEntry> changelogEntries;
  /**
   * Optional list of related EntityType Resources.
   * MUST be a valid reference to an [EntityType Resource](#entity-type) ORD ID.
   *
   */
  @JsonProperty("relatedEntityTypes")
  @JsonPropertyDescription(
      "Optional list of related EntityType Resources.\nMUST be a valid reference to an [EntityType Resource](#entity-type) ORD ID.")
  private List<String> relatedEntityTypes;
  /**
   * Optional list of related API Resources.
   *
   * Use this to indicate which APIs implement, expose, or are otherwise related to this entity.
   *
   */
  @JsonProperty("relatedApiResources")
  @JsonPropertyDescription(
      "Optional list of related API Resources.\n\nUse this to indicate which APIs implement, expose, or are otherwise related to this entity.")
  private List<RelatedApiResource> relatedApiResources;
  /**
   * Optional list of related Event Resources.
   *
   * Use this to indicate which events are emitted, consumed, or otherwise related to this entity.
   *
   */
  @JsonProperty("relatedEventResources")
  @JsonPropertyDescription(
      "Optional list of related Event Resources.\n\nUse this to indicate which events are emitted, consumed, or otherwise related to this entity.")
  private List<RelatedEventResource> relatedEventResources;
  /**
   * Optional list of related Capabilities.
   *
   * Use this to indicate dependencies, extensions, or other relationships between capabilities.
   *
   */
  @JsonProperty("relatedCapabilities")
  @JsonPropertyDescription(
      "Optional list of related Capabilities.\n\nUse this to indicate dependencies, extensions, or other relationships between capabilities.")
  private List<RelatedCapability> relatedCapabilities;
  /**
   * Optional list of integration dependencies that the capability relies on.
   *
   * This is particularly useful for capabilities of type `agent-skill` or `agent-plugin`, which may require access to API Resources, Event Resources, or other Capabilities to function.
   * The mechanism is the same as for [Agents](#agent), and the direct analogue of `inputPorts` on [Data Products](#data-product): the artifact itself declares what it needs to run.
   * Runtime-specific connector configuration, credentials, guardrails, provisioning, and activation behavior remain outside this definition.
   *
   * MUST be a valid reference to an [Integration Dependency](#integration-dependency) ORD ID.
   *
   */
  @JsonProperty("integrationDependencies")
  @JsonPropertyDescription(
      "Optional list of integration dependencies that the capability relies on.\n\nThis is particularly useful for capabilities of type `agent-skill` or `agent-plugin`, which may require access to API Resources, Event Resources, or other Capabilities to function.\nThe mechanism is the same as for [Agents](#agent), and the direct analogue of `inputPorts` on [Data Products](#data-product): the artifact itself declares what it needs to run.\nRuntime-specific connector configuration, credentials, guardrails, provisioning, and activation behavior remain outside this definition.\n\nMUST be a valid reference to an [Integration Dependency](#integration-dependency) ORD ID.")
  private List<String> integrationDependencies;
  /**
   * List of available machine-readable definitions, which describe the resource in detail.
   * See also [Resource Definitions](../index.md#resource-definitions) for more context.
   *
   * Every entry MUST describe the *same* underlying resource.
   * Allowed variations are alternative representations and complementary artifacts.
   * Each entry's role MUST be identified by its `type` and, if the type alone is not sufficient, by its `purpose` (e.g. overlays, AI-enriched variants, agent-security-permissions views).
   * This list MUST NOT be used to bundle multiple distinct resources under a single ORD resource.
   * Model those as separate ORD resources instead.
   *
   * The entry without a `purpose` value is the primary/default definition for its `(type, mediaType, visibility)`;
   * consumers that don't filter by `purpose` MUST fall back to it. There SHOULD be exactly one such
   * default per `(type, mediaType, visibility)` combination.
   *
   * The combination of `type` (or `customType` for `type: "custom"`), `mediaType`, `purpose`, and
   * `visibility` MUST be unique within the list.
   *
   * It is RECOMMENDED to provide the definitions as they enable machine-readable use cases.
   * If the definitions are added or changed, the `version` MUST be incremented.
   * An ORD aggregator MAY only (re)fetch the definitions again when the `version` was incremented.
   *
   */
  @JsonProperty("definitions")
  @JsonPropertyDescription(
      "List of available machine-readable definitions, which describe the resource in detail.\nSee also [Resource Definitions](../index.md#resource-definitions) for more context.\n\nEvery entry MUST describe the *same* underlying resource.\nAllowed variations are alternative representations and complementary artifacts.\nEach entry's role MUST be identified by its `type` and, if the type alone is not sufficient, by its `purpose` (e.g. overlays, AI-enriched variants, agent-security-permissions views).\nThis list MUST NOT be used to bundle multiple distinct resources under a single ORD resource.\nModel those as separate ORD resources instead.\n\nThe entry without a `purpose` value is the primary/default definition for its `(type, mediaType, visibility)`;\nconsumers that don't filter by `purpose` MUST fall back to it. There SHOULD be exactly one such\ndefault per `(type, mediaType, visibility)` combination.\n\nThe combination of `type` (or `customType` for `type: \"custom\"`), `mediaType`, `purpose`, and\n`visibility` MUST be unique within the list.\n\nIt is RECOMMENDED to provide the definitions as they enable machine-readable use cases.\nIf the definitions are added or changed, the `version` MUST be incremented.\nAn ORD aggregator MAY only (re)fetch the definitions again when the `version` was incremented.")
  private List<CapabilityDefinition> definitions;
  /**
   * Generic Links with arbitrary meaning and content.
   *
   */
  @JsonProperty("links")
  @JsonPropertyDescription("Generic Links with arbitrary meaning and content.")
  private List<Link> links;
  /**
   * Extensible
   * <p>
   * Contains information about the extensibility of this resource.
   *
   * If applicable, a description and further resources about extending this resource are provided.
   *
   */
  @JsonProperty("extensible")
  @JsonPropertyDescription(
      "Contains information about the extensibility of this resource.\n\nIf applicable, a description and further resources about extending this resource are provided.")
  private Extensible extensible;
  /**
   * List of countries that the Package resources are applicable to.
   *
   * MUST be expressed as an array of country codes according to [IES ISO-3166 ALPHA-2](https://en.wikipedia.org/wiki/ISO_3166-1_alpha-2).
   *
   * `countries` that are assigned to a `Package` are inherited to all of the ORD resources it contains.
   *
   */
  @JsonProperty("countries")
  @JsonPropertyDescription(
      "List of countries that the Package resources are applicable to.\n\nMUST be expressed as an array of country codes according to [IES ISO-3166 ALPHA-2](https://en.wikipedia.org/wiki/ISO_3166-1_alpha-2).\n\n`countries` that are assigned to a `Package` are inherited to all of the ORD resources it contains.")
  private List<String> countries;
  /**
   * List of line of business tags.
   * No special characters are allowed except `-`, `_`, `.`, `/` and ` `.
   *
   * `lineOfBusiness` that are assigned to a `Package` are inherited to all of the ORD resources it contains.
   *
   */
  @JsonProperty("lineOfBusiness")
  @JsonPropertyDescription(
      "List of line of business tags.\nNo special characters are allowed except `-`, `_`, `.`, `/` and ` `.\n\n`lineOfBusiness` that are assigned to a `Package` are inherited to all of the ORD resources it contains.")
  private List<String> lineOfBusiness;
  /**
   * List of industry tags.
   * No special characters are allowed except `-`, `_`, `.`, `/` and ` `.
   *
   * `industry` that are assigned to a `Package` are inherited to all of the ORD resources it contains.
   *
   */
  @JsonProperty("industry")
  @JsonPropertyDescription(
      "List of industry tags.\nNo special characters are allowed except `-`, `_`, `.`, `/` and ` `.\n\n`industry` that are assigned to a `Package` are inherited to all of the ORD resources it contains.")
  private List<String> industry;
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
   * A list of [policy levels](../../spec-extensions/policy-levels/) that the described resources need to be compliant with.
   * For each chosen policy level, additional expectations and validations rules will be applied.
   *
   * Policy levels can be defined on ORD Document level, but also be overwritten on an individual package or resource level.
   *
   * A policy level MUST be a valid [Specification ID](../concepts/identifiers.md#specification-id).
   *
   */
  @JsonProperty("policyLevels")
  @JsonPropertyDescription(
      "A list of [policy levels](../../spec-extensions/policy-levels/) that the described resources need to be compliant with.\nFor each chosen policy level, additional expectations and validations rules will be applied.\n\nPolicy levels can be defined on ORD Document level, but also be overwritten on an individual package or resource level.\n\nA policy level MUST be a valid [Specification ID](../concepts/identifiers.md#specification-id).")
  private List<String> policyLevels;
  /**
   * Defines whether this ORD resource is **system-instance-aware**.
   * This is the case when the referenced resource definitions are potentially different between **system instances**.
   *
   * If this behavior applies, `systemInstanceAware` MUST be set to true.
   * An ORD aggregator MUST then fetch the referenced resource definitions for _each_ **system instance** individually.
   *
   * This concept is now **deprecated** in favor of the more explicit `perspective` attribute.
   * All resources that are system-instance-aware should ideally be put into a dedicated ORD document with `perspective`: `system-instance`.
   *
   * For more details, see [perspectives concept page](../concepts/perspectives.md) or the [specification section](../index.md#perspectives).
   *
   */
  @JsonProperty("systemInstanceAware")
  @JsonPropertyDescription(
      "Defines whether this ORD resource is **system-instance-aware**.\nThis is the case when the referenced resource definitions are potentially different between **system instances**.\n\nIf this behavior applies, `systemInstanceAware` MUST be set to true.\nAn ORD aggregator MUST then fetch the referenced resource definitions for _each_ **system instance** individually.\n\nThis concept is now **deprecated** in favor of the more explicit `perspective` attribute.\nAll resources that are system-instance-aware should ideally be put into a dedicated ORD document with `perspective`: `system-instance`.\n\nFor more details, see [perspectives concept page](../concepts/perspectives.md) or the [specification section](../index.md#perspectives).")
  private Boolean systemInstanceAware = false;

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

  public Capability withOrdId(String ordId) {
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

  public Capability withLocalId(String localId) {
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

  public Capability withCorrelationIds(List<String> correlationIds) {
    this.correlationIds = correlationIds;
    return this;
  }

  /**
   * Type of the Capability
   * (Required)
   *
   */
  @JsonProperty("type")
  public String getType() {
    return type;
  }

  /**
   * Type of the Capability
   * (Required)
   *
   */
  @JsonProperty("type")
  public void setType(String type) {
    this.type = type;
  }

  public Capability withType(String type) {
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

  public Capability withCustomType(String customType) {
    this.customType = customType;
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

  public Capability withTitle(String title) {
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

  public Capability withShortDescription(String shortDescription) {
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

  public Capability withDescription(String description) {
    this.description = description;
    return this;
  }

  /**
   * Hint for AI consumers (LLMs, agent orchestrators) on how to use or interpret this resource.
   * Intentionally separate from human-facing `description` so both can evolve independently.
   * SHOULD be written in [CommonMark](https://spec.commonmark.org/) (Markdown).
   *
   * For guidance and best practices, see [AI Agents and Protocols](../concepts/ai-agents-and-protocols#ai-hints-on-ord-resources).
   *
   */
  @JsonProperty("aiHint")
  public String getAiHint() {
    return aiHint;
  }

  /**
   * Hint for AI consumers (LLMs, agent orchestrators) on how to use or interpret this resource.
   * Intentionally separate from human-facing `description` so both can evolve independently.
   * SHOULD be written in [CommonMark](https://spec.commonmark.org/) (Markdown).
   *
   * For guidance and best practices, see [AI Agents and Protocols](../concepts/ai-agents-and-protocols#ai-hints-on-ord-resources).
   *
   */
  @JsonProperty("aiHint")
  public void setAiHint(String aiHint) {
    this.aiHint = aiHint;
  }

  public Capability withAiHint(String aiHint) {
    this.aiHint = aiHint;
    return this;
  }

  /**
   * Defines which Package the resource is part of.
   *
   * MUST be a valid reference to a [Package](#package) ORD ID.
   *
   * Every resource MUST be part of one package.
   * (Required)
   *
   */
  @JsonProperty("partOfPackage")
  public String getPartOfPackage() {
    return partOfPackage;
  }

  /**
   * Defines which Package the resource is part of.
   *
   * MUST be a valid reference to a [Package](#package) ORD ID.
   *
   * Every resource MUST be part of one package.
   * (Required)
   *
   */
  @JsonProperty("partOfPackage")
  public void setPartOfPackage(String partOfPackage) {
    this.partOfPackage = partOfPackage;
  }

  public Capability withPartOfPackage(String partOfPackage) {
    this.partOfPackage = partOfPackage;
    return this;
  }

  /**
   * Defines which groups the resource is assigned to.
   *
   * The property is optional, but if given the value MUST be an array of valid Group IDs.
   *
   * Groups are a lightweight custom taxonomy concept.
   * They express a "part of" relationship to the chosen group concept.
   * If an "identity / equals" relationship needs to be expressed, use the `correlationIds` instead.
   *
   * All resources that share the same group ID assignment are effectively grouped together.
   *
   * **Visibility:** Groups and Group Types may carry a `visibility`. Aggregators and consumers MUST NOT expose
   * group assignments to audiences whose access level exceeds the referenced Group's (or Group Type's) visibility.
   * See [Visibility of Groups and Group Types](../concepts/grouping-and-bundling#visibility-of-groups-and-group-types).
   *
   */
  @JsonProperty("partOfGroups")
  public List<String> getPartOfGroups() {
    return partOfGroups;
  }

  /**
   * Defines which groups the resource is assigned to.
   *
   * The property is optional, but if given the value MUST be an array of valid Group IDs.
   *
   * Groups are a lightweight custom taxonomy concept.
   * They express a "part of" relationship to the chosen group concept.
   * If an "identity / equals" relationship needs to be expressed, use the `correlationIds` instead.
   *
   * All resources that share the same group ID assignment are effectively grouped together.
   *
   * **Visibility:** Groups and Group Types may carry a `visibility`. Aggregators and consumers MUST NOT expose
   * group assignments to audiences whose access level exceeds the referenced Group's (or Group Type's) visibility.
   * See [Visibility of Groups and Group Types](../concepts/grouping-and-bundling#visibility-of-groups-and-group-types).
   *
   */
  @JsonProperty("partOfGroups")
  public void setPartOfGroups(List<String> partOfGroups) {
    this.partOfGroups = partOfGroups;
  }

  public Capability withPartOfGroups(List<String> partOfGroups) {
    this.partOfGroups = partOfGroups;
    return this;
  }

  /**
   * List of products this package and its resources are a part of.
   *
   * MUST be a valid reference to a [Product](#product) ORD ID.
   *
   * `partOfProducts` assigned to a `Package` are inherited by all ORD resources it contains.
   * Resource-level `partOfProducts` assignments MUST be merged with the inherited Package assignments without duplicates.
   *
   * Every ORD resource SHOULD be assigned to at least one product, either directly or inherited from its package.
   * Setting `partOfProducts` on the package is the preferred approach, as it propagates automatically to all contained resources.
   *
   */
  @JsonProperty("partOfProducts")
  public List<String> getPartOfProducts() {
    return partOfProducts;
  }

  /**
   * List of products this package and its resources are a part of.
   *
   * MUST be a valid reference to a [Product](#product) ORD ID.
   *
   * `partOfProducts` assigned to a `Package` are inherited by all ORD resources it contains.
   * Resource-level `partOfProducts` assignments MUST be merged with the inherited Package assignments without duplicates.
   *
   * Every ORD resource SHOULD be assigned to at least one product, either directly or inherited from its package.
   * Setting `partOfProducts` on the package is the preferred approach, as it propagates automatically to all contained resources.
   *
   */
  @JsonProperty("partOfProducts")
  public void setPartOfProducts(List<String> partOfProducts) {
    this.partOfProducts = partOfProducts;
  }

  public Capability withPartOfProducts(List<String> partOfProducts) {
    this.partOfProducts = partOfProducts;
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
   * (Required)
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
   * (Required)
   *
   */
  @JsonProperty("version")
  public void setVersion(String version) {
    this.version = version;
  }

  public Capability withVersion(String version) {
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

  public Capability withLastUpdate(Date lastUpdate) {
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
   * (Required)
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
   * (Required)
   *
   */
  @JsonProperty("visibility")
  public void setVisibility(String visibility) {
    this.visibility = visibility;
  }

  public Capability withVisibility(String visibility) {
    this.visibility = visibility;
    return this;
  }

  /**
   * Defines the maturity level and stability commitment for the resource's API contract (interface, behavior, data models).
   *
   * This indicates whether the resource may undergo backward-incompatible changes. It helps consumers understand the risk
   * of depending on the resource and whether it's suitable for production use.
   *
   * Note: This is independent of `visibility` and does not imply availability guarantees or SLAs - it concerns only the API contract stability.
   *
   * See [Lifecycle](../concepts/versioning-and-lifecycle.md#lifecycle) and [Compatibility](../concepts/versioning-and-lifecycle.md#compatibility) for more details.
   * (Required)
   *
   */
  @JsonProperty("releaseStatus")
  public String getReleaseStatus() {
    return releaseStatus;
  }

  /**
   * Defines the maturity level and stability commitment for the resource's API contract (interface, behavior, data models).
   *
   * This indicates whether the resource may undergo backward-incompatible changes. It helps consumers understand the risk
   * of depending on the resource and whether it's suitable for production use.
   *
   * Note: This is independent of `visibility` and does not imply availability guarantees or SLAs - it concerns only the API contract stability.
   *
   * See [Lifecycle](../concepts/versioning-and-lifecycle.md#lifecycle) and [Compatibility](../concepts/versioning-and-lifecycle.md#compatibility) for more details.
   * (Required)
   *
   */
  @JsonProperty("releaseStatus")
  public void setReleaseStatus(String releaseStatus) {
    this.releaseStatus = releaseStatus;
  }

  public Capability withReleaseStatus(String releaseStatus) {
    this.releaseStatus = releaseStatus;
    return this;
  }

  /**
   * Indicates that this resource is currently not available for consumption at runtime, but could be configured to be so.
   * This can happen either because it has not been setup for use or disabled by an admin / user.
   *
   * If the resource is not available in principle for a particular system instance, e.g. due to lack of entitlement, it MUST not be described in the system-instance-aware perspective.
   *
   * This property can only reflect the knowledge of the described system instance itself.
   * Outside factors for availability can't need to be considered (e.g. network connectivity, middlewares).
   *
   * A disabled resource MAY skip describing its resource definitions.
   *
   *
   */
  @JsonProperty("disabled")
  public Boolean getDisabled() {
    return disabled;
  }

  /**
   * Indicates that this resource is currently not available for consumption at runtime, but could be configured to be so.
   * This can happen either because it has not been setup for use or disabled by an admin / user.
   *
   * If the resource is not available in principle for a particular system instance, e.g. due to lack of entitlement, it MUST not be described in the system-instance-aware perspective.
   *
   * This property can only reflect the knowledge of the described system instance itself.
   * Outside factors for availability can't need to be considered (e.g. network connectivity, middlewares).
   *
   * A disabled resource MAY skip describing its resource definitions.
   *
   *
   */
  @JsonProperty("disabled")
  public void setDisabled(Boolean disabled) {
    this.disabled = disabled;
  }

  public Capability withDisabled(Boolean disabled) {
    this.disabled = disabled;
    return this;
  }

  /**
   * The resource has been introduced in the given [system version](../index.md#system-version).
   * This implies that the resource is only available if the system instance is of at least that system version.
   *
   * It MUST follow the [Semantic Versioning 2.0.0](https://semver.org/) standard.
   *
   */
  @JsonProperty("minSystemVersion")
  public String getMinSystemVersion() {
    return minSystemVersion;
  }

  /**
   * The resource has been introduced in the given [system version](../index.md#system-version).
   * This implies that the resource is only available if the system instance is of at least that system version.
   *
   * It MUST follow the [Semantic Versioning 2.0.0](https://semver.org/) standard.
   *
   */
  @JsonProperty("minSystemVersion")
  public void setMinSystemVersion(String minSystemVersion) {
    this.minSystemVersion = minSystemVersion;
  }

  public Capability withMinSystemVersion(String minSystemVersion) {
    this.minSystemVersion = minSystemVersion;
    return this;
  }

  /**
   * Contains typically the organization that is responsible in the sense of RACI matrix for this ORD resource. This includes support and feature requests. It is maintained as correlation id to for example support components.
   *
   */
  @JsonProperty("responsible")
  public String getResponsible() {
    return responsible;
  }

  /**
   * Contains typically the organization that is responsible in the sense of RACI matrix for this ORD resource. This includes support and feature requests. It is maintained as correlation id to for example support components.
   *
   */
  @JsonProperty("responsible")
  public void setResponsible(String responsible) {
    this.responsible = responsible;
  }

  public Capability withResponsible(String responsible) {
    this.responsible = responsible;
    return this;
  }

  /**
   * The deprecation date defines when the resource has been set as deprecated.
   * This is not to be confused with the `sunsetDate` which defines when the resource will be actually sunset, aka. decommissioned / removed / archived.
   *
   * The date format MUST comply with [RFC 3339, section 5.6](https://tools.ietf.org/html/rfc3339#section-5.6).
   *
   */
  @JsonProperty("deprecationDate")
  public Date getDeprecationDate() {
    return deprecationDate;
  }

  /**
   * The deprecation date defines when the resource has been set as deprecated.
   * This is not to be confused with the `sunsetDate` which defines when the resource will be actually sunset, aka. decommissioned / removed / archived.
   *
   * The date format MUST comply with [RFC 3339, section 5.6](https://tools.ietf.org/html/rfc3339#section-5.6).
   *
   */
  @JsonProperty("deprecationDate")
  public void setDeprecationDate(Date deprecationDate) {
    this.deprecationDate = deprecationDate;
  }

  public Capability withDeprecationDate(Date deprecationDate) {
    this.deprecationDate = deprecationDate;
    return this;
  }

  /**
   * The sunset date defines when the resource is scheduled to be decommissioned / removed / archived.
   *
   * If the `releaseStatus` is set to `deprecated`, the `sunsetDate` SHOULD be provided (if already known).
   * Once the sunset date is known and ready to be communicated externally, it MUST be provided here.
   *
   * The date format MUST comply with [RFC 3339, section 5.6](https://tools.ietf.org/html/rfc3339#section-5.6).
   *
   */
  @JsonProperty("sunsetDate")
  public Date getSunsetDate() {
    return sunsetDate;
  }

  /**
   * The sunset date defines when the resource is scheduled to be decommissioned / removed / archived.
   *
   * If the `releaseStatus` is set to `deprecated`, the `sunsetDate` SHOULD be provided (if already known).
   * Once the sunset date is known and ready to be communicated externally, it MUST be provided here.
   *
   * The date format MUST comply with [RFC 3339, section 5.6](https://tools.ietf.org/html/rfc3339#section-5.6).
   *
   */
  @JsonProperty("sunsetDate")
  public void setSunsetDate(Date sunsetDate) {
    this.sunsetDate = sunsetDate;
  }

  public Capability withSunsetDate(Date sunsetDate) {
    this.sunsetDate = sunsetDate;
    return this;
  }

  /**
   * The successor resource(s).
   *
   * MUST be a valid reference to an ORD ID.
   *
   * If the `releaseStatus` is set to `deprecated`, `successors` MUST be provided if one exists.
   * If `successors` is given, the described resource SHOULD set its `releaseStatus` to `deprecated`.
   *
   */
  @JsonProperty("successors")
  public List<String> getSuccessors() {
    return successors;
  }

  /**
   * The successor resource(s).
   *
   * MUST be a valid reference to an ORD ID.
   *
   * If the `releaseStatus` is set to `deprecated`, `successors` MUST be provided if one exists.
   * If `successors` is given, the described resource SHOULD set its `releaseStatus` to `deprecated`.
   *
   */
  @JsonProperty("successors")
  public void setSuccessors(List<String> successors) {
    this.successors = successors;
  }

  public Capability withSuccessors(List<String> successors) {
    this.successors = successors;
    return this;
  }

  /**
   * Contains changelog entries that summarize changes with special regards to version and releaseStatus
   *
   */
  @JsonProperty("changelogEntries")
  public List<ChangelogEntry> getChangelogEntries() {
    return changelogEntries;
  }

  /**
   * Contains changelog entries that summarize changes with special regards to version and releaseStatus
   *
   */
  @JsonProperty("changelogEntries")
  public void setChangelogEntries(List<ChangelogEntry> changelogEntries) {
    this.changelogEntries = changelogEntries;
  }

  public Capability withChangelogEntries(List<ChangelogEntry> changelogEntries) {
    this.changelogEntries = changelogEntries;
    return this;
  }

  /**
   * Optional list of related EntityType Resources.
   * MUST be a valid reference to an [EntityType Resource](#entity-type) ORD ID.
   *
   */
  @JsonProperty("relatedEntityTypes")
  public List<String> getRelatedEntityTypes() {
    return relatedEntityTypes;
  }

  /**
   * Optional list of related EntityType Resources.
   * MUST be a valid reference to an [EntityType Resource](#entity-type) ORD ID.
   *
   */
  @JsonProperty("relatedEntityTypes")
  public void setRelatedEntityTypes(List<String> relatedEntityTypes) {
    this.relatedEntityTypes = relatedEntityTypes;
  }

  public Capability withRelatedEntityTypes(List<String> relatedEntityTypes) {
    this.relatedEntityTypes = relatedEntityTypes;
    return this;
  }

  /**
   * Optional list of related API Resources.
   *
   * Use this to indicate which APIs implement, expose, or are otherwise related to this entity.
   *
   */
  @JsonProperty("relatedApiResources")
  public List<RelatedApiResource> getRelatedApiResources() {
    return relatedApiResources;
  }

  /**
   * Optional list of related API Resources.
   *
   * Use this to indicate which APIs implement, expose, or are otherwise related to this entity.
   *
   */
  @JsonProperty("relatedApiResources")
  public void setRelatedApiResources(List<RelatedApiResource> relatedApiResources) {
    this.relatedApiResources = relatedApiResources;
  }

  public Capability withRelatedApiResources(List<RelatedApiResource> relatedApiResources) {
    this.relatedApiResources = relatedApiResources;
    return this;
  }

  /**
   * Optional list of related Event Resources.
   *
   * Use this to indicate which events are emitted, consumed, or otherwise related to this entity.
   *
   */
  @JsonProperty("relatedEventResources")
  public List<RelatedEventResource> getRelatedEventResources() {
    return relatedEventResources;
  }

  /**
   * Optional list of related Event Resources.
   *
   * Use this to indicate which events are emitted, consumed, or otherwise related to this entity.
   *
   */
  @JsonProperty("relatedEventResources")
  public void setRelatedEventResources(List<RelatedEventResource> relatedEventResources) {
    this.relatedEventResources = relatedEventResources;
  }

  public Capability withRelatedEventResources(List<RelatedEventResource> relatedEventResources) {
    this.relatedEventResources = relatedEventResources;
    return this;
  }

  /**
   * Optional list of related Capabilities.
   *
   * Use this to indicate dependencies, extensions, or other relationships between capabilities.
   *
   */
  @JsonProperty("relatedCapabilities")
  public List<RelatedCapability> getRelatedCapabilities() {
    return relatedCapabilities;
  }

  /**
   * Optional list of related Capabilities.
   *
   * Use this to indicate dependencies, extensions, or other relationships between capabilities.
   *
   */
  @JsonProperty("relatedCapabilities")
  public void setRelatedCapabilities(List<RelatedCapability> relatedCapabilities) {
    this.relatedCapabilities = relatedCapabilities;
  }

  public Capability withRelatedCapabilities(List<RelatedCapability> relatedCapabilities) {
    this.relatedCapabilities = relatedCapabilities;
    return this;
  }

  /**
   * Optional list of integration dependencies that the capability relies on.
   *
   * This is particularly useful for capabilities of type `agent-skill` or `agent-plugin`, which may require access to API Resources, Event Resources, or other Capabilities to function.
   * The mechanism is the same as for [Agents](#agent), and the direct analogue of `inputPorts` on [Data Products](#data-product): the artifact itself declares what it needs to run.
   * Runtime-specific connector configuration, credentials, guardrails, provisioning, and activation behavior remain outside this definition.
   *
   * MUST be a valid reference to an [Integration Dependency](#integration-dependency) ORD ID.
   *
   */
  @JsonProperty("integrationDependencies")
  public List<String> getIntegrationDependencies() {
    return integrationDependencies;
  }

  /**
   * Optional list of integration dependencies that the capability relies on.
   *
   * This is particularly useful for capabilities of type `agent-skill` or `agent-plugin`, which may require access to API Resources, Event Resources, or other Capabilities to function.
   * The mechanism is the same as for [Agents](#agent), and the direct analogue of `inputPorts` on [Data Products](#data-product): the artifact itself declares what it needs to run.
   * Runtime-specific connector configuration, credentials, guardrails, provisioning, and activation behavior remain outside this definition.
   *
   * MUST be a valid reference to an [Integration Dependency](#integration-dependency) ORD ID.
   *
   */
  @JsonProperty("integrationDependencies")
  public void setIntegrationDependencies(List<String> integrationDependencies) {
    this.integrationDependencies = integrationDependencies;
  }

  public Capability withIntegrationDependencies(List<String> integrationDependencies) {
    this.integrationDependencies = integrationDependencies;
    return this;
  }

  /**
   * List of available machine-readable definitions, which describe the resource in detail.
   * See also [Resource Definitions](../index.md#resource-definitions) for more context.
   *
   * Every entry MUST describe the *same* underlying resource.
   * Allowed variations are alternative representations and complementary artifacts.
   * Each entry's role MUST be identified by its `type` and, if the type alone is not sufficient, by its `purpose` (e.g. overlays, AI-enriched variants, agent-security-permissions views).
   * This list MUST NOT be used to bundle multiple distinct resources under a single ORD resource.
   * Model those as separate ORD resources instead.
   *
   * The entry without a `purpose` value is the primary/default definition for its `(type, mediaType, visibility)`;
   * consumers that don't filter by `purpose` MUST fall back to it. There SHOULD be exactly one such
   * default per `(type, mediaType, visibility)` combination.
   *
   * The combination of `type` (or `customType` for `type: "custom"`), `mediaType`, `purpose`, and
   * `visibility` MUST be unique within the list.
   *
   * It is RECOMMENDED to provide the definitions as they enable machine-readable use cases.
   * If the definitions are added or changed, the `version` MUST be incremented.
   * An ORD aggregator MAY only (re)fetch the definitions again when the `version` was incremented.
   *
   */
  @JsonProperty("definitions")
  public List<CapabilityDefinition> getDefinitions() {
    return definitions;
  }

  /**
   * List of available machine-readable definitions, which describe the resource in detail.
   * See also [Resource Definitions](../index.md#resource-definitions) for more context.
   *
   * Every entry MUST describe the *same* underlying resource.
   * Allowed variations are alternative representations and complementary artifacts.
   * Each entry's role MUST be identified by its `type` and, if the type alone is not sufficient, by its `purpose` (e.g. overlays, AI-enriched variants, agent-security-permissions views).
   * This list MUST NOT be used to bundle multiple distinct resources under a single ORD resource.
   * Model those as separate ORD resources instead.
   *
   * The entry without a `purpose` value is the primary/default definition for its `(type, mediaType, visibility)`;
   * consumers that don't filter by `purpose` MUST fall back to it. There SHOULD be exactly one such
   * default per `(type, mediaType, visibility)` combination.
   *
   * The combination of `type` (or `customType` for `type: "custom"`), `mediaType`, `purpose`, and
   * `visibility` MUST be unique within the list.
   *
   * It is RECOMMENDED to provide the definitions as they enable machine-readable use cases.
   * If the definitions are added or changed, the `version` MUST be incremented.
   * An ORD aggregator MAY only (re)fetch the definitions again when the `version` was incremented.
   *
   */
  @JsonProperty("definitions")
  public void setDefinitions(List<CapabilityDefinition> definitions) {
    this.definitions = definitions;
  }

  public Capability withDefinitions(List<CapabilityDefinition> definitions) {
    this.definitions = definitions;
    return this;
  }

  /**
   * Generic Links with arbitrary meaning and content.
   *
   */
  @JsonProperty("links")
  public List<Link> getLinks() {
    return links;
  }

  /**
   * Generic Links with arbitrary meaning and content.
   *
   */
  @JsonProperty("links")
  public void setLinks(List<Link> links) {
    this.links = links;
  }

  public Capability withLinks(List<Link> links) {
    this.links = links;
    return this;
  }

  /**
   * Extensible
   * <p>
   * Contains information about the extensibility of this resource.
   *
   * If applicable, a description and further resources about extending this resource are provided.
   *
   */
  @JsonProperty("extensible")
  public Extensible getExtensible() {
    return extensible;
  }

  /**
   * Extensible
   * <p>
   * Contains information about the extensibility of this resource.
   *
   * If applicable, a description and further resources about extending this resource are provided.
   *
   */
  @JsonProperty("extensible")
  public void setExtensible(Extensible extensible) {
    this.extensible = extensible;
  }

  public Capability withExtensible(Extensible extensible) {
    this.extensible = extensible;
    return this;
  }

  /**
   * List of countries that the Package resources are applicable to.
   *
   * MUST be expressed as an array of country codes according to [IES ISO-3166 ALPHA-2](https://en.wikipedia.org/wiki/ISO_3166-1_alpha-2).
   *
   * `countries` that are assigned to a `Package` are inherited to all of the ORD resources it contains.
   *
   */
  @JsonProperty("countries")
  public List<String> getCountries() {
    return countries;
  }

  /**
   * List of countries that the Package resources are applicable to.
   *
   * MUST be expressed as an array of country codes according to [IES ISO-3166 ALPHA-2](https://en.wikipedia.org/wiki/ISO_3166-1_alpha-2).
   *
   * `countries` that are assigned to a `Package` are inherited to all of the ORD resources it contains.
   *
   */
  @JsonProperty("countries")
  public void setCountries(List<String> countries) {
    this.countries = countries;
  }

  public Capability withCountries(List<String> countries) {
    this.countries = countries;
    return this;
  }

  /**
   * List of line of business tags.
   * No special characters are allowed except `-`, `_`, `.`, `/` and ` `.
   *
   * `lineOfBusiness` that are assigned to a `Package` are inherited to all of the ORD resources it contains.
   *
   */
  @JsonProperty("lineOfBusiness")
  public List<String> getLineOfBusiness() {
    return lineOfBusiness;
  }

  /**
   * List of line of business tags.
   * No special characters are allowed except `-`, `_`, `.`, `/` and ` `.
   *
   * `lineOfBusiness` that are assigned to a `Package` are inherited to all of the ORD resources it contains.
   *
   */
  @JsonProperty("lineOfBusiness")
  public void setLineOfBusiness(List<String> lineOfBusiness) {
    this.lineOfBusiness = lineOfBusiness;
  }

  public Capability withLineOfBusiness(List<String> lineOfBusiness) {
    this.lineOfBusiness = lineOfBusiness;
    return this;
  }

  /**
   * List of industry tags.
   * No special characters are allowed except `-`, `_`, `.`, `/` and ` `.
   *
   * `industry` that are assigned to a `Package` are inherited to all of the ORD resources it contains.
   *
   */
  @JsonProperty("industry")
  public List<String> getIndustry() {
    return industry;
  }

  /**
   * List of industry tags.
   * No special characters are allowed except `-`, `_`, `.`, `/` and ` `.
   *
   * `industry` that are assigned to a `Package` are inherited to all of the ORD resources it contains.
   *
   */
  @JsonProperty("industry")
  public void setIndustry(List<String> industry) {
    this.industry = industry;
  }

  public Capability withIndustry(List<String> industry) {
    this.industry = industry;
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

  public Capability withTags(List<String> tags) {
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

  public Capability withLabels(Labels labels) {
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

  public Capability withDocumentationLabels(DocumentationLabels documentationLabels) {
    this.documentationLabels = documentationLabels;
    return this;
  }

  /**
   * A list of [policy levels](../../spec-extensions/policy-levels/) that the described resources need to be compliant with.
   * For each chosen policy level, additional expectations and validations rules will be applied.
   *
   * Policy levels can be defined on ORD Document level, but also be overwritten on an individual package or resource level.
   *
   * A policy level MUST be a valid [Specification ID](../concepts/identifiers.md#specification-id).
   *
   */
  @JsonProperty("policyLevels")
  public List<String> getPolicyLevels() {
    return policyLevels;
  }

  /**
   * A list of [policy levels](../../spec-extensions/policy-levels/) that the described resources need to be compliant with.
   * For each chosen policy level, additional expectations and validations rules will be applied.
   *
   * Policy levels can be defined on ORD Document level, but also be overwritten on an individual package or resource level.
   *
   * A policy level MUST be a valid [Specification ID](../concepts/identifiers.md#specification-id).
   *
   */
  @JsonProperty("policyLevels")
  public void setPolicyLevels(List<String> policyLevels) {
    this.policyLevels = policyLevels;
  }

  public Capability withPolicyLevels(List<String> policyLevels) {
    this.policyLevels = policyLevels;
    return this;
  }

  /**
   * Defines whether this ORD resource is **system-instance-aware**.
   * This is the case when the referenced resource definitions are potentially different between **system instances**.
   *
   * If this behavior applies, `systemInstanceAware` MUST be set to true.
   * An ORD aggregator MUST then fetch the referenced resource definitions for _each_ **system instance** individually.
   *
   * This concept is now **deprecated** in favor of the more explicit `perspective` attribute.
   * All resources that are system-instance-aware should ideally be put into a dedicated ORD document with `perspective`: `system-instance`.
   *
   * For more details, see [perspectives concept page](../concepts/perspectives.md) or the [specification section](../index.md#perspectives).
   *
   */
  @JsonProperty("systemInstanceAware")
  public Boolean getSystemInstanceAware() {
    return systemInstanceAware;
  }

  /**
   * Defines whether this ORD resource is **system-instance-aware**.
   * This is the case when the referenced resource definitions are potentially different between **system instances**.
   *
   * If this behavior applies, `systemInstanceAware` MUST be set to true.
   * An ORD aggregator MUST then fetch the referenced resource definitions for _each_ **system instance** individually.
   *
   * This concept is now **deprecated** in favor of the more explicit `perspective` attribute.
   * All resources that are system-instance-aware should ideally be put into a dedicated ORD document with `perspective`: `system-instance`.
   *
   * For more details, see [perspectives concept page](../concepts/perspectives.md) or the [specification section](../index.md#perspectives).
   *
   */
  @JsonProperty("systemInstanceAware")
  public void setSystemInstanceAware(Boolean systemInstanceAware) {
    this.systemInstanceAware = systemInstanceAware;
  }

  public Capability withSystemInstanceAware(Boolean systemInstanceAware) {
    this.systemInstanceAware = systemInstanceAware;
    return this;
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append(Capability.class.getName())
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
    sb.append("type");
    sb.append('=');
    sb.append(((this.type == null) ? "<null>" : this.type));
    sb.append(',');
    sb.append("customType");
    sb.append('=');
    sb.append(((this.customType == null) ? "<null>" : this.customType));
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
    sb.append("aiHint");
    sb.append('=');
    sb.append(((this.aiHint == null) ? "<null>" : this.aiHint));
    sb.append(',');
    sb.append("partOfPackage");
    sb.append('=');
    sb.append(((this.partOfPackage == null) ? "<null>" : this.partOfPackage));
    sb.append(',');
    sb.append("partOfGroups");
    sb.append('=');
    sb.append(((this.partOfGroups == null) ? "<null>" : this.partOfGroups));
    sb.append(',');
    sb.append("partOfProducts");
    sb.append('=');
    sb.append(((this.partOfProducts == null) ? "<null>" : this.partOfProducts));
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
    sb.append("releaseStatus");
    sb.append('=');
    sb.append(((this.releaseStatus == null) ? "<null>" : this.releaseStatus));
    sb.append(',');
    sb.append("disabled");
    sb.append('=');
    sb.append(((this.disabled == null) ? "<null>" : this.disabled));
    sb.append(',');
    sb.append("minSystemVersion");
    sb.append('=');
    sb.append(((this.minSystemVersion == null) ? "<null>" : this.minSystemVersion));
    sb.append(',');
    sb.append("responsible");
    sb.append('=');
    sb.append(((this.responsible == null) ? "<null>" : this.responsible));
    sb.append(',');
    sb.append("deprecationDate");
    sb.append('=');
    sb.append(((this.deprecationDate == null) ? "<null>" : this.deprecationDate));
    sb.append(',');
    sb.append("sunsetDate");
    sb.append('=');
    sb.append(((this.sunsetDate == null) ? "<null>" : this.sunsetDate));
    sb.append(',');
    sb.append("successors");
    sb.append('=');
    sb.append(((this.successors == null) ? "<null>" : this.successors));
    sb.append(',');
    sb.append("changelogEntries");
    sb.append('=');
    sb.append(((this.changelogEntries == null) ? "<null>" : this.changelogEntries));
    sb.append(',');
    sb.append("relatedEntityTypes");
    sb.append('=');
    sb.append(((this.relatedEntityTypes == null) ? "<null>" : this.relatedEntityTypes));
    sb.append(',');
    sb.append("relatedApiResources");
    sb.append('=');
    sb.append(((this.relatedApiResources == null) ? "<null>" : this.relatedApiResources));
    sb.append(',');
    sb.append("relatedEventResources");
    sb.append('=');
    sb.append(((this.relatedEventResources == null) ? "<null>" : this.relatedEventResources));
    sb.append(',');
    sb.append("relatedCapabilities");
    sb.append('=');
    sb.append(((this.relatedCapabilities == null) ? "<null>" : this.relatedCapabilities));
    sb.append(',');
    sb.append("integrationDependencies");
    sb.append('=');
    sb.append(((this.integrationDependencies == null) ? "<null>" : this.integrationDependencies));
    sb.append(',');
    sb.append("definitions");
    sb.append('=');
    sb.append(((this.definitions == null) ? "<null>" : this.definitions));
    sb.append(',');
    sb.append("links");
    sb.append('=');
    sb.append(((this.links == null) ? "<null>" : this.links));
    sb.append(',');
    sb.append("extensible");
    sb.append('=');
    sb.append(((this.extensible == null) ? "<null>" : this.extensible));
    sb.append(',');
    sb.append("countries");
    sb.append('=');
    sb.append(((this.countries == null) ? "<null>" : this.countries));
    sb.append(',');
    sb.append("lineOfBusiness");
    sb.append('=');
    sb.append(((this.lineOfBusiness == null) ? "<null>" : this.lineOfBusiness));
    sb.append(',');
    sb.append("industry");
    sb.append('=');
    sb.append(((this.industry == null) ? "<null>" : this.industry));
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
    sb.append("policyLevels");
    sb.append('=');
    sb.append(((this.policyLevels == null) ? "<null>" : this.policyLevels));
    sb.append(',');
    sb.append("systemInstanceAware");
    sb.append('=');
    sb.append(((this.systemInstanceAware == null) ? "<null>" : this.systemInstanceAware));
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
    result = ((result * 31) + ((this.deprecationDate == null) ? 0 : this.deprecationDate.hashCode()));
    result = ((result * 31) + ((this.lineOfBusiness == null) ? 0 : this.lineOfBusiness.hashCode()));
    result = ((result * 31) + ((this.successors == null) ? 0 : this.successors.hashCode()));
    result = ((result * 31) + ((this.description == null) ? 0 : this.description.hashCode()));
    result = ((result * 31) + ((this.partOfPackage == null) ? 0 : this.partOfPackage.hashCode()));
    result = ((result * 31) + ((this.relatedApiResources == null) ? 0 : this.relatedApiResources.hashCode()));
    result = ((result * 31) + ((this.industry == null) ? 0 : this.industry.hashCode()));
    result = ((result * 31) + ((this.type == null) ? 0 : this.type.hashCode()));
    result = ((result * 31) + ((this.title == null) ? 0 : this.title.hashCode()));
    result = ((result * 31) + ((this.ordId == null) ? 0 : this.ordId.hashCode()));
    result = ((result * 31) + ((this.localId == null) ? 0 : this.localId.hashCode()));
    result = ((result * 31) + ((this.policyLevels == null) ? 0 : this.policyLevels.hashCode()));
    result = ((result * 31) + ((this.relatedEventResources == null) ? 0 : this.relatedEventResources.hashCode()));
    result = ((result * 31) + ((this.correlationIds == null) ? 0 : this.correlationIds.hashCode()));
    result = ((result * 31) + ((this.responsible == null) ? 0 : this.responsible.hashCode()));
    result = ((result * 31) + ((this.releaseStatus == null) ? 0 : this.releaseStatus.hashCode()));
    result = ((result * 31) + ((this.relatedEntityTypes == null) ? 0 : this.relatedEntityTypes.hashCode()));
    result = ((result * 31) + ((this.relatedCapabilities == null) ? 0 : this.relatedCapabilities.hashCode()));
    result = ((result * 31) + ((this.disabled == null) ? 0 : this.disabled.hashCode()));
    result = ((result * 31) + ((this.links == null) ? 0 : this.links.hashCode()));
    result = ((result * 31) + ((this.minSystemVersion == null) ? 0 : this.minSystemVersion.hashCode()));
    result = ((result * 31) + ((this.definitions == null) ? 0 : this.definitions.hashCode()));
    result = ((result * 31) + ((this.extensible == null) ? 0 : this.extensible.hashCode()));
    result = ((result * 31) + ((this.visibility == null) ? 0 : this.visibility.hashCode()));
    result = ((result * 31)
        + ((this.integrationDependencies == null) ? 0 : this.integrationDependencies.hashCode()));
    result = ((result * 31) + ((this.sunsetDate == null) ? 0 : this.sunsetDate.hashCode()));
    result = ((result * 31) + ((this.shortDescription == null) ? 0 : this.shortDescription.hashCode()));
    result = ((result * 31) + ((this.countries == null) ? 0 : this.countries.hashCode()));
    result = ((result * 31) + ((this.version == null) ? 0 : this.version.hashCode()));
    result = ((result * 31) + ((this.systemInstanceAware == null) ? 0 : this.systemInstanceAware.hashCode()));
    result = ((result * 31) + ((this.changelogEntries == null) ? 0 : this.changelogEntries.hashCode()));
    result = ((result * 31) + ((this.partOfGroups == null) ? 0 : this.partOfGroups.hashCode()));
    result = ((result * 31) + ((this.tags == null) ? 0 : this.tags.hashCode()));
    result = ((result * 31) + ((this.labels == null) ? 0 : this.labels.hashCode()));
    result = ((result * 31) + ((this.partOfProducts == null) ? 0 : this.partOfProducts.hashCode()));
    result = ((result * 31) + ((this.documentationLabels == null) ? 0 : this.documentationLabels.hashCode()));
    result = ((result * 31) + ((this.customType == null) ? 0 : this.customType.hashCode()));
    result = ((result * 31) + ((this.lastUpdate == null) ? 0 : this.lastUpdate.hashCode()));
    result = ((result * 31) + ((this.aiHint == null) ? 0 : this.aiHint.hashCode()));
    return result;
  }

  @Override
  public boolean equals(Object other) {
    if (other == this) {
      return true;
    }
    if ((other instanceof Capability) == false) {
      return false;
    }
    Capability rhs = ((Capability) other);
    return ((((((((((((((((((((((((((((((((((((((((this.deprecationDate == rhs.deprecationDate)
                                                                                                                                                                || ((this
                                                                                                                                                                            .deprecationDate
                                                                                                                                                                        != null)
                                                                                                                                                                    && this
                                                                                                                                                                        .deprecationDate
                                                                                                                                                                        .equals(
                                                                                                                                                                            rhs.deprecationDate)))
                                                                                                                                                            && ((this
                                                                                                                                                                        .lineOfBusiness
                                                                                                                                                                    == rhs.lineOfBusiness)
                                                                                                                                                                || ((this
                                                                                                                                                                            .lineOfBusiness
                                                                                                                                                                        != null)
                                                                                                                                                                    && this
                                                                                                                                                                        .lineOfBusiness
                                                                                                                                                                        .equals(
                                                                                                                                                                            rhs.lineOfBusiness))))
                                                                                                                                                        && ((this
                                                                                                                                                                    .successors
                                                                                                                                                                == rhs.successors)
                                                                                                                                                            || ((this
                                                                                                                                                                        .successors
                                                                                                                                                                    != null)
                                                                                                                                                                && this
                                                                                                                                                                    .successors
                                                                                                                                                                    .equals(
                                                                                                                                                                        rhs.successors))))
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
                                                                                                                                                            .partOfPackage
                                                                                                                                                        == rhs.partOfPackage)
                                                                                                                                                    || ((this
                                                                                                                                                                .partOfPackage
                                                                                                                                                            != null)
                                                                                                                                                        && this
                                                                                                                                                            .partOfPackage
                                                                                                                                                            .equals(
                                                                                                                                                                rhs.partOfPackage))))
                                                                                                                                            && ((this
                                                                                                                                                        .relatedApiResources
                                                                                                                                                    == rhs.relatedApiResources)
                                                                                                                                                || ((this
                                                                                                                                                            .relatedApiResources
                                                                                                                                                        != null)
                                                                                                                                                    && this
                                                                                                                                                        .relatedApiResources
                                                                                                                                                        .equals(
                                                                                                                                                            rhs.relatedApiResources))))
                                                                                                                                        && ((this
                                                                                                                                                    .industry
                                                                                                                                                == rhs.industry)
                                                                                                                                            || ((this
                                                                                                                                                        .industry
                                                                                                                                                    != null)
                                                                                                                                                && this
                                                                                                                                                    .industry
                                                                                                                                                    .equals(
                                                                                                                                                        rhs.industry))))
                                                                                                                                    && ((this
                                                                                                                                                .type
                                                                                                                                            == rhs.type)
                                                                                                                                        || ((this
                                                                                                                                                    .type
                                                                                                                                                != null)
                                                                                                                                            && this
                                                                                                                                                .type
                                                                                                                                                .equals(
                                                                                                                                                    rhs.type))))
                                                                                                                                && ((this
                                                                                                                                            .title
                                                                                                                                        == rhs.title)
                                                                                                                                    || ((this
                                                                                                                                                .title
                                                                                                                                            != null)
                                                                                                                                        && this
                                                                                                                                            .title
                                                                                                                                            .equals(
                                                                                                                                                rhs.title))))
                                                                                                                            && ((this
                                                                                                                                        .ordId
                                                                                                                                    == rhs.ordId)
                                                                                                                                || ((this
                                                                                                                                            .ordId
                                                                                                                                        != null)
                                                                                                                                    && this
                                                                                                                                        .ordId
                                                                                                                                        .equals(
                                                                                                                                            rhs.ordId))))
                                                                                                                        && ((this
                                                                                                                                    .localId
                                                                                                                                == rhs.localId)
                                                                                                                            || ((this
                                                                                                                                        .localId
                                                                                                                                    != null)
                                                                                                                                && this
                                                                                                                                    .localId
                                                                                                                                    .equals(
                                                                                                                                        rhs.localId))))
                                                                                                                    && ((this
                                                                                                                                .policyLevels
                                                                                                                            == rhs.policyLevels)
                                                                                                                        || ((this
                                                                                                                                    .policyLevels
                                                                                                                                != null)
                                                                                                                            && this
                                                                                                                                .policyLevels
                                                                                                                                .equals(
                                                                                                                                    rhs.policyLevels))))
                                                                                                                && ((this
                                                                                                                            .relatedEventResources
                                                                                                                        == rhs.relatedEventResources)
                                                                                                                    || ((this
                                                                                                                                .relatedEventResources
                                                                                                                            != null)
                                                                                                                        && this
                                                                                                                            .relatedEventResources
                                                                                                                            .equals(
                                                                                                                                rhs.relatedEventResources))))
                                                                                                            && ((this
                                                                                                                        .correlationIds
                                                                                                                    == rhs.correlationIds)
                                                                                                                || ((this
                                                                                                                            .correlationIds
                                                                                                                        != null)
                                                                                                                    && this
                                                                                                                        .correlationIds
                                                                                                                        .equals(
                                                                                                                            rhs.correlationIds))))
                                                                                                        && ((this
                                                                                                                    .responsible
                                                                                                                == rhs.responsible)
                                                                                                            || ((this
                                                                                                                        .responsible
                                                                                                                    != null)
                                                                                                                && this
                                                                                                                    .responsible
                                                                                                                    .equals(
                                                                                                                        rhs.responsible))))
                                                                                                    && ((this
                                                                                                                .releaseStatus
                                                                                                            == rhs.releaseStatus)
                                                                                                        || ((this
                                                                                                                    .releaseStatus
                                                                                                                != null)
                                                                                                            && this
                                                                                                                .releaseStatus
                                                                                                                .equals(
                                                                                                                    rhs.releaseStatus))))
                                                                                                && ((this
                                                                                                            .relatedEntityTypes
                                                                                                        == rhs.relatedEntityTypes)
                                                                                                    || ((this
                                                                                                                .relatedEntityTypes
                                                                                                            != null)
                                                                                                        && this
                                                                                                            .relatedEntityTypes
                                                                                                            .equals(
                                                                                                                rhs.relatedEntityTypes))))
                                                                                            && ((this
                                                                                                        .relatedCapabilities
                                                                                                    == rhs.relatedCapabilities)
                                                                                                || ((this
                                                                                                            .relatedCapabilities
                                                                                                        != null)
                                                                                                    && this
                                                                                                        .relatedCapabilities
                                                                                                        .equals(
                                                                                                            rhs.relatedCapabilities))))
                                                                                        && ((this
                                                                                                    .disabled
                                                                                                == rhs.disabled)
                                                                                            || ((this
                                                                                                        .disabled
                                                                                                    != null)
                                                                                                && this
                                                                                                    .disabled
                                                                                                    .equals(
                                                                                                        rhs.disabled))))
                                                                                    && ((this
                                                                                                .links
                                                                                            == rhs.links)
                                                                                        || ((this
                                                                                                    .links
                                                                                                != null)
                                                                                            && this
                                                                                                .links
                                                                                                .equals(
                                                                                                    rhs.links))))
                                                                                && ((this
                                                                                            .minSystemVersion
                                                                                        == rhs.minSystemVersion)
                                                                                    || ((this
                                                                                                .minSystemVersion
                                                                                            != null)
                                                                                        && this
                                                                                            .minSystemVersion
                                                                                            .equals(
                                                                                                rhs.minSystemVersion))))
                                                                            && ((this
                                                                                        .definitions
                                                                                    == rhs.definitions)
                                                                                || ((this
                                                                                            .definitions
                                                                                        != null)
                                                                                    && this
                                                                                        .definitions
                                                                                        .equals(
                                                                                            rhs.definitions))))
                                                                        && ((this
                                                                                    .extensible
                                                                                == rhs.extensible)
                                                                            || ((this
                                                                                        .extensible
                                                                                    != null)
                                                                                && this
                                                                                    .extensible
                                                                                    .equals(
                                                                                        rhs.extensible))))
                                                                    && ((this
                                                                                .visibility
                                                                            == rhs.visibility)
                                                                        || ((this
                                                                                    .visibility
                                                                                != null)
                                                                            && this
                                                                                .visibility
                                                                                .equals(
                                                                                    rhs.visibility))))
                                                                && ((this
                                                                            .integrationDependencies
                                                                        == rhs.integrationDependencies)
                                                                    || ((this
                                                                                .integrationDependencies
                                                                            != null)
                                                                        && this
                                                                            .integrationDependencies
                                                                            .equals(
                                                                                rhs.integrationDependencies))))
                                                            && ((this
                                                                        .sunsetDate
                                                                    == rhs.sunsetDate)
                                                                || ((this
                                                                            .sunsetDate
                                                                        != null)
                                                                    && this
                                                                        .sunsetDate
                                                                        .equals(
                                                                            rhs.sunsetDate))))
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
                                                    && ((this
                                                                .countries
                                                            == rhs.countries)
                                                        || ((this
                                                                    .countries
                                                                != null)
                                                            && this
                                                                .countries
                                                                .equals(
                                                                    rhs.countries))))
                                                && ((this.version
                                                        == rhs.version)
                                                    || ((this
                                                                .version
                                                            != null)
                                                        && this
                                                            .version
                                                            .equals(
                                                                rhs.version))))
                                            && ((this.systemInstanceAware
                                                    == rhs.systemInstanceAware)
                                                || ((this
                                                            .systemInstanceAware
                                                        != null)
                                                    && this
                                                        .systemInstanceAware
                                                        .equals(
                                                            rhs.systemInstanceAware))))
                                        && ((this.changelogEntries
                                                == rhs.changelogEntries)
                                            || ((this.changelogEntries
                                                    != null)
                                                && this.changelogEntries
                                                    .equals(
                                                        rhs.changelogEntries))))
                                    && ((this.partOfGroups == rhs.partOfGroups)
                                        || ((this.partOfGroups != null)
                                            && this.partOfGroups.equals(
                                                rhs.partOfGroups))))
                                && ((this.tags == rhs.tags)
                                    || ((this.tags != null)
                                        && this.tags.equals(rhs.tags))))
                            && ((this.labels == rhs.labels)
                                || ((this.labels != null)
                                    && this.labels.equals(rhs.labels))))
                        && ((this.partOfProducts == rhs.partOfProducts)
                            || ((this.partOfProducts != null)
                                && this.partOfProducts.equals(rhs.partOfProducts))))
                    && ((this.documentationLabels == rhs.documentationLabels)
                        || ((this.documentationLabels != null)
                            && this.documentationLabels.equals(rhs.documentationLabels))))
                && ((this.customType == rhs.customType)
                    || ((this.customType != null) && this.customType.equals(rhs.customType))))
            && ((this.lastUpdate == rhs.lastUpdate)
                || ((this.lastUpdate != null) && this.lastUpdate.equals(rhs.lastUpdate))))
        && ((this.aiHint == rhs.aiHint) || ((this.aiHint != null) && this.aiHint.equals(rhs.aiHint))));
  }
}
