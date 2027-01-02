package org.openresourcediscovery.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

public interface Ord {

  String VERSION = "1.18.0";

  @Target(ElementType.TYPE)
  @Retention(RetentionPolicy.RUNTIME)
  @interface Documents {
    Document[] value();
  }

  @Target(ElementType.TYPE)
  @Repeatable(Documents.class)
  @Retention(RetentionPolicy.RUNTIME)
  @interface Document {

    String name() default "ord-document";

    String baseUrl() default "";

    String description() default "";

    String perspective() default "system-instance";

    String[] policyLevels() default {};

    AccessStrategy[] accessStrategies() default {@AccessStrategy(type = "open")};

    Group[] groups() default {};

    Vendor[] vendors() default {};

    Product[] products() default {};

    Package[] packages() default {};

    GroupType[] groupTypes() default {};

    Tombstone[] tombstones() default {};

    ConsumptionBundle[] consumptionBundles() default {};

    SystemType describedSystemType() default @SystemType;

    SystemVersion describedSystemVersion() default @SystemVersion;

    SystemInstance describedSystemInstance() default @SystemInstance;
  }

  @Target(ElementType.TYPE)
  @Retention(RetentionPolicy.RUNTIME)
  @interface DocumentReference {
    String name();
  }

  @Target(ElementType.TYPE)
  @Retention(RetentionPolicy.RUNTIME)
  @interface Package {
    DocumentReference partOfDocument() default @DocumentReference(name = "ord-document");

    String[] requiredFields() default {"ordId", "title", "shortDescription", "description", "version", "vendor"};

    /** The ORD ID is a stable, globally unique ID for ORD resources or taxonomy.  It MUST be a valid [ORD ID](../concepts/identifiers.md#ord-id) of the appropriate ORD type. */
    String ordId() default "";

    /** The locally unique ID under which this resource can be looked up / resolved in the described system itself. Unlike the ORD ID it's not globally unique, but it may be useful to document the original ID / technical name.  It MAY also be used as the `<resourceName>` fragment in the ORD ID, IF it can fulfill the charset and length limitations within the ORD ID. But since this is not always possible, no assumptions MUST be made about the local ID being the same as the `<resourceName>` fragment in the ORD ID.  The local ID is defined by the described system. It MUST NOT contain line breaks or exceed 4096 characters. */
    String localId() default "";

    /** Correlation IDs can be used to create a reference to related data in other repositories (especially to the system of record).  They express an "identity" / "equals" / "mappable" relationship to the target ID.  If a "part of" relationship needs to be expressed, use the `partOfGroups` assignment instead.  MUST be a valid [Correlation ID](../concepts/identifiers.md#correlation-id). */
    String[] correlationIds() default {};

    /** Human-readable title.  MUST NOT exceed 255 chars. MUST NOT contain line breaks. */
    String title() default "";

    /** Plain text short description.  MUST NOT exceed 255 chars. MUST NOT contain line breaks. */
    String shortDescription() default "";

    /** Full description, notated in [CommonMark](https://spec.commonmark.org/) (Markdown).  The description SHOULD not be excessive in length and is not meant to provide full documentation. Detailed documentation SHOULD be attached as (typed) links. */
    String description() default "";

    /** The complete [SemVer](https://semver.org/) version string.  It MUST follow the [Semantic Versioning 2.0.0](https://semver.org/) standard. It SHOULD be changed if the ORD information or referenced resource definitions changed. It SHOULD express minor and patch changes that don't lead to incompatible changes.  When the `version` major version changes, the [ORD ID](../concepts/identifiers.md#ord-id) `<majorVersion>` fragment SHOULD be updated to be identical. If a resource definition file also contains a version number (e.g. [OpenAPI `info.version`](https://spec.openapis.org/oas/v3.1.1.html#info-object)), it SHOULD match the resource `version` whenever possible. If the native version does not follow SemVer, it MUST be converted to valid SemVer for ORD, preserving its ordering and compatibility semantics as closely as possible.  If the resource has been extended by the user, the change MUST be indicated via `lastUpdate`. The `version` MUST not be bumped for changes in extensions.  The general [Version and Lifecycle](../concepts/versioning-and-lifecycle.md) flow MUST be followed.  Note: A change is only relevant for a version increment, if it affects the ORD resource or ORD taxonomy directly. For example: If a resource within a `Package` changes, but the Package itself did not, the Package version does not need to be incremented. */
    String version() default "";

    /** The [policy level](../../spec-extensions/policy-levels/) (aka. compliance level) that the described resources need to be compliant with. Depending on the chosen policy level, additional expectations and validations rules will be applied.  The policy level can be defined on ORD Document level, but also be overwritten on an individual package or resource level.  */
    String policyLevel() default "none";

    /** If the fixed `policyLevel` values need to be extended, an arbitrary `customPolicyLevel` can be provided. The policy level is inherited from packages to resources they contain, but can be overwritten at resource level.  MUST only be provided if `policyLevel` is set to `custom`. MUST be a valid [Specification ID](../concepts/identifiers.md#specification-id). */
    String customPolicyLevel() default "";

    /** A list of [policy levels](../../spec-extensions/policy-levels/) that the described resources need to be compliant with. For each chosen policy level, additional expectations and validations rules will be applied.  Policy levels can be defined on ORD Document level, but also be overwritten on an individual package or resource level.  A policy level MUST be a valid [Specification ID](../concepts/identifiers.md#specification-id). */
    String[] policyLevels() default {};

    /** Links with semantic meaning that are specific to Packages. */
    PackageLink[] packageLinks() default {};

    /** Generic links with arbitrary meaning and content.  `packageLinks` MUST be preferred if applicable. */
    Link[] links() default {};

    /** Generic list of files with arbitrary meaning and content. Meant to be used for linking PDFs, Word or similar content. This option MUST NOT be used for linking the actual metadata files like OpenAPI, AsyncAPI, CSN, etc. */
    File[] files() default {};

    /** Standardized identifier for the license. It MUST conform to the [SPDX License List](https://spdx.org/licenses). */
    String licenseType() default "";

    /** Optional information that should be provided when creating a support ticket for the resources bundled in this Package. This can for example be a "component" name that needs to be chosen in the support portal.  Notated in [CommonMark](https://spec.commonmark.org/) (Markdown).  Please also note that if you want to provide link(s) where you can find support information, you can use `packageLinks` with a link of type `support`. */
    String supportInfo() default "";

    /** Vendor / organization to which ownership of the resources in the `Package` is currently attributed. This value is authoritative for current ownership attribution and is independent of the namespaces of the resource ORD IDs. It MUST NOT be derived from those namespaces.  MUST be a valid reference to a [Vendor](#vendor) ORD ID.  MUST be set to `customer:vendor:Customer:` if ownership of the Package contents is attributed to the customer / user.  MUST be set to a registered partner vendor if ownership of the Package contents is attributed to a partner / third party. */
    String vendor() default "";

    /** List of products this package and its resources are a part of.  MUST be a valid reference to a [Product](#product) ORD ID.  `partOfProducts` assigned to a `Package` are inherited by all ORD resources it contains. Resource-level `partOfProducts` assignments MUST be merged with the inherited Package assignments without duplicates.  Every ORD resource SHOULD be assigned to at least one product, either directly or inherited from its package. Setting `partOfProducts` on the package is the preferred approach, as it propagates automatically to all contained resources. */
    String[] partOfProducts() default {};

    /** List of countries that the Package resources are applicable to.  MUST be expressed as an array of country codes according to [IES ISO-3166 ALPHA-2](https://en.wikipedia.org/wiki/ISO_3166-1_alpha-2).  `countries` that are assigned to a `Package` are inherited to all of the ORD resources it contains. */
    String[] countries() default {};

    /** List of line of business tags. No special characters are allowed except `-`, `_`, `.`, `/` and ` `.  `lineOfBusiness` that are assigned to a `Package` are inherited to all of the ORD resources it contains. */
    String[] lineOfBusiness() default {};

    /** List of industry tags. No special characters are allowed except `-`, `_`, `.`, `/` and ` `.  `industry` that are assigned to a `Package` are inherited to all of the ORD resources it contains. */
    String[] industry() default {};

    /** If provided, all resources that are part of this Package can only run on the listed runtime.  MUST be a valid [system namespace](../concepts/identifiers.md#system-namespace). */
    String runtimeRestriction() default "";

    /** List of free text style tags. No special characters are allowed except `-`, `_`, `.`, `/` and ` `.  Tags that are assigned to a `Package` are inherited to all of the ORD resources it contains. */
    String[] tags() default {};

    /**  */
    Labels labels() default @Labels;

    /**  */
    DocumentationLabels documentationLabels() default @DocumentationLabels;
  }

  @Target(ElementType.TYPE)
  @Retention(RetentionPolicy.RUNTIME)
  @interface ConsumptionBundle {
    DocumentReference partOfDocument() default @DocumentReference(name = "ord-document");

    String[] requiredFields() default {"ordId", "title"};

    /** The ORD ID is a stable, globally unique ID for ORD resources or taxonomy.  It MUST be a valid [ORD ID](../concepts/identifiers.md#ord-id) of the appropriate ORD type. */
    String ordId() default "";

    /** The locally unique ID under which this resource can be looked up / resolved in the described system itself. Unlike the ORD ID it's not globally unique, but it may be useful to document the original ID / technical name.  It MAY also be used as the `<resourceName>` fragment in the ORD ID, IF it can fulfill the charset and length limitations within the ORD ID. But since this is not always possible, no assumptions MUST be made about the local ID being the same as the `<resourceName>` fragment in the ORD ID.  The local ID is defined by the described system. It MUST NOT contain line breaks or exceed 4096 characters. */
    String localId() default "";

    /** Correlation IDs can be used to create a reference to related data in other repositories (especially to the system of record).  They express an "identity" / "equals" / "mappable" relationship to the target ID.  If a "part of" relationship needs to be expressed, use the `partOfGroups` assignment instead.  MUST be a valid [Correlation ID](../concepts/identifiers.md#correlation-id). */
    String[] correlationIds() default {};

    /** Human-readable title.  MUST NOT exceed 255 chars. MUST NOT contain line breaks. */
    String title() default "";

    /** Plain text short description.  MUST NOT exceed 255 chars. MUST NOT contain line breaks. */
    String shortDescription() default "";

    /** Full description, notated in [CommonMark](https://spec.commonmark.org/) (Markdown).  The description SHOULD not be excessive in length and is not meant to provide full documentation. Detailed documentation SHOULD be attached as (typed) links. */
    String description() default "";

    /** The complete [SemVer](https://semver.org/) version string.  It MUST follow the [Semantic Versioning 2.0.0](https://semver.org/) standard. It SHOULD be changed if the ORD information or referenced resource definitions changed. It SHOULD express minor and patch changes that don't lead to incompatible changes.  When the `version` major version changes, the [ORD ID](../concepts/identifiers.md#ord-id) `<majorVersion>` fragment SHOULD be updated to be identical. If a resource definition file also contains a version number (e.g. [OpenAPI `info.version`](https://spec.openapis.org/oas/v3.1.1.html#info-object)), it SHOULD match the resource `version` whenever possible. If the native version does not follow SemVer, it MUST be converted to valid SemVer for ORD, preserving its ordering and compatibility semantics as closely as possible.  If the resource has been extended by the user, the change MUST be indicated via `lastUpdate`. The `version` MUST not be bumped for changes in extensions.  The general [Version and Lifecycle](../concepts/versioning-and-lifecycle.md) flow MUST be followed.  Note: A change is only relevant for a version increment, if it affects the ORD resource or ORD taxonomy directly. For example: If a resource within a `Package` changes, but the Package itself did not, the Package version does not need to be incremented. */
    String version() default "";

    /** Optional, but RECOMMENDED indicator when (date-time) the last change to the resource (including its definitions) happened.  The date format MUST comply with [RFC 3339, section 5.6](https://tools.ietf.org/html/rfc3339#section-5.6).  When retrieved from an ORD aggregator, `lastUpdate` will be reliable there and reflect either the provider based update time or the aggregator processing time. Therefore consumers MAY rely on it to detect changes to the metadata and the attached resource definition files.  If the resource has attached definitions, either the `version` or `lastUpdate` property MUST be defined and updated to let the ORD aggregator know that they need to be fetched again.  Together with `perspectives`, this property SHOULD be used to optimize the metadata crawling process of the ORD aggregators. */
    String lastUpdate() default "";

    /** Defines metadata access control - which categories of consumers are allowed to discover and access the resource and its metadata.  This controls who can see that the resource exists and retrieve its metadata level information. It does NOT control runtime access to the resource itself - that is managed separately through authentication and authorization mechanisms.  Use this to prevent exposing internal implementation details to inappropriate consumer audiences. */
    String visibility() default "";

    /** Defines the supported strategies for how the consumption credentials can be exchanged.  Ideally, the system type supports a strategy that can automate the exchange. */
    CredentialExchangeStrategy[] credentialExchangeStrategies() default {};

    /** Generic links with arbitrary meaning and content. */
    Link[] links() default {};

    /** List of free text style tags. No special characters are allowed except `-`, `_`, `.`, `/` and ` `.  Tags that are assigned to a `Package` are inherited to all of the ORD resources it contains. */
    String[] tags() default {};

    /**  */
    Labels labels() default @Labels;

    /**  */
    DocumentationLabels documentationLabels() default @DocumentationLabels;
  }

  @Target(ElementType.TYPE)
  @Retention(RetentionPolicy.RUNTIME)
  @interface ConsumptionBundleReference {

    String[] requiredFields() default {"ordId"};

    /** The Consumption Bundle ORD ID (`ConsumptionBundle.ordId`) this reference points to. */
    String ordId() default "";

    /** In case that an API Resource has multiple entry points, this will indicate which entry point should be used by default when discovering this resource from the context of the referenced Consumption Bundle.  MUST NOT be provided for Event Resources, as they don't have entry points. MUST only be provided if the resource has more than one entry point. MUST be in the list of `entryPoints` of the affected resource. */
    String defaultEntryPoint() default "";
  }

  @Target(ElementType.TYPE)
  @Retention(RetentionPolicy.RUNTIME)
  @interface ApiResource {
    DocumentReference partOfDocument() default @DocumentReference(name = "ord-document");

    String[] requiredFields() default {
      "ordId",
      "title",
      "shortDescription",
      "description",
      "version",
      "releaseStatus",
      "apiProtocol",
      "visibility",
      "partOfPackage"
    };

    /** The ORD ID is a stable, globally unique ID for ORD resources or taxonomy.  It MUST be a valid [ORD ID](../concepts/identifiers.md#ord-id) of the appropriate ORD type. */
    String ordId() default "";

    /** The locally unique ID under which this resource can be looked up / resolved in the described system itself. Unlike the ORD ID it's not globally unique, but it may be useful to document the original ID / technical name.  It MAY also be used as the `<resourceName>` fragment in the ORD ID, IF it can fulfill the charset and length limitations within the ORD ID. But since this is not always possible, no assumptions MUST be made about the local ID being the same as the `<resourceName>` fragment in the ORD ID.  The local ID is defined by the described system. It MUST NOT contain line breaks or exceed 4096 characters. */
    String localId() default "";

    /** Correlation IDs can be used to create a reference to related data in other repositories (especially to the system of record).  They express an "identity" / "equals" / "mappable" relationship to the target ID.  If a "part of" relationship needs to be expressed, use the `partOfGroups` assignment instead.  MUST be a valid [Correlation ID](../concepts/identifiers.md#correlation-id). */
    String[] correlationIds() default {};

    /** Human-readable title.  MUST NOT exceed 255 chars. MUST NOT contain line breaks. */
    String title() default "";

    /** Plain text short description.  MUST NOT exceed 255 chars. MUST NOT contain line breaks. */
    String shortDescription() default "";

    /** Full description, notated in [CommonMark](https://spec.commonmark.org/) (Markdown).  The description SHOULD not be excessive in length and is not meant to provide full documentation. Detailed documentation SHOULD be attached as (typed) links. */
    String description() default "";

    /** Hint for AI consumers (LLMs, agent orchestrators) on how to use or interpret this resource. Intentionally separate from human-facing `description` so both can evolve independently. SHOULD be written in [CommonMark](https://spec.commonmark.org/) (Markdown).  For guidance and best practices, see [AI Agents and Protocols](../concepts/ai-agents-and-protocols#ai-hints-on-ord-resources). */
    String aiHint() default "";

    /** Defines which Package the resource is part of.  MUST be a valid reference to a [Package](#package) ORD ID.  Every resource MUST be part of one package. */
    String partOfPackage() default "";

    /** Defines which groups the resource is assigned to.  The property is optional, but if given the value MUST be an array of valid Group IDs.  Groups are a lightweight custom taxonomy concept. They express a "part of" relationship to the chosen group concept. If an "identity / equals" relationship needs to be expressed, use the `correlationIds` instead.  All resources that share the same group ID assignment are effectively grouped together.  **Visibility:** Groups and Group Types may carry a `visibility`. Aggregators and consumers MUST NOT expose group assignments to audiences whose access level exceeds the referenced Group's (or Group Type's) visibility. See [Visibility of Groups and Group Types](../concepts/grouping-and-bundling#visibility-of-groups-and-group-types). */
    String[] partOfGroups() default {};

    /** List of references to the Consumption Bundles in this resource belongs to.  MUST be a valid reference to a [Consumption Bundle](#consumption-bundle) ORD ID.  An API resource SHOULD be associated to one or multiple Consumption Bundles, if it is of direction `inbound` or `mixed`. Some ORD consumer use cases MAY depend on an association to a Consumption Bundle. If none is given, the resource may not appear as it's unknown how it can be consumed.  If a resource has no direct incoming consumption characteristics: - MUST NOT assign Consumption Bundle to API or Event resources with `direction`: `outbound` (no inbound consumption) - MUST NOT assign Consumption Bundle if resource is not accessible directly, but only via intermediaries like event brokers or gateways.   - In this case the intermediary SHOULD describe the Consumption Bundle instead (potentially also re-describing the resources as well). */
    ConsumptionBundleReference[] partOfConsumptionBundles() default {};

    /** References the default Consumption Bundle to use for this resource.  MUST be a valid reference to a [Consumption Bundle](#consumption-bundle) ORD ID.  Can be used by clients to make a deterministic and preferred choice when multiple options are available.  The value MUST be an existing option in the corresponding `partOfConsumptionBundles` array. */
    String defaultConsumptionBundle() default "";

    /** List of products this package and its resources are a part of.  MUST be a valid reference to a [Product](#product) ORD ID.  `partOfProducts` assigned to a `Package` are inherited by all ORD resources it contains. Resource-level `partOfProducts` assignments MUST be merged with the inherited Package assignments without duplicates.  Every ORD resource SHOULD be assigned to at least one product, either directly or inherited from its package. Setting `partOfProducts` on the package is the preferred approach, as it propagates automatically to all contained resources. */
    String[] partOfProducts() default {};

    /** The complete [SemVer](https://semver.org/) version string.  It MUST follow the [Semantic Versioning 2.0.0](https://semver.org/) standard. It SHOULD be changed if the ORD information or referenced resource definitions changed. It SHOULD express minor and patch changes that don't lead to incompatible changes.  When the `version` major version changes, the [ORD ID](../concepts/identifiers.md#ord-id) `<majorVersion>` fragment SHOULD be updated to be identical. If a resource definition file also contains a version number (e.g. [OpenAPI `info.version`](https://spec.openapis.org/oas/v3.1.1.html#info-object)), it SHOULD match the resource `version` whenever possible. If the native version does not follow SemVer, it MUST be converted to valid SemVer for ORD, preserving its ordering and compatibility semantics as closely as possible.  If the resource has been extended by the user, the change MUST be indicated via `lastUpdate`. The `version` MUST not be bumped for changes in extensions.  The general [Version and Lifecycle](../concepts/versioning-and-lifecycle.md) flow MUST be followed.  Note: A change is only relevant for a version increment, if it affects the ORD resource or ORD taxonomy directly. For example: If a resource within a `Package` changes, but the Package itself did not, the Package version does not need to be incremented. */
    String version() default "";

    /** Optional, but RECOMMENDED indicator when (date-time) the last change to the resource (including its definitions) happened.  The date format MUST comply with [RFC 3339, section 5.6](https://tools.ietf.org/html/rfc3339#section-5.6).  When retrieved from an ORD aggregator, `lastUpdate` will be reliable there and reflect either the provider based update time or the aggregator processing time. Therefore consumers MAY rely on it to detect changes to the metadata and the attached resource definition files.  If the resource has attached definitions, either the `version` or `lastUpdate` property MUST be defined and updated to let the ORD aggregator know that they need to be fetched again.  Together with `perspectives`, this property SHOULD be used to optimize the metadata crawling process of the ORD aggregators. */
    String lastUpdate() default "";

    /** Indicates that the resource serves as interface only and cannot be called directly, similar to the abstract keyword in programming languages like Java.  Abstract resources define contracts that other resources can declare compatibility with through the `compatibleWith` property. Abstract resources can be system-owned, authority-owned or system-independent, depending on who governs the interface contract.  More details can be found in [Compatibility](../concepts/versioning-and-lifecycle.md#compatibility). See also [Shared Taxonomy, Resources and Contracts](../concepts/shared-resources#abstract-resources-and-compatiblewith) for how abstract contracts relate to shared ORD IDs. */
    boolean _abstract() default false;

    /** Defines metadata access control - which categories of consumers are allowed to discover and access the resource and its metadata.  This controls who can see that the resource exists and retrieve its metadata level information. It does NOT control runtime access to the resource itself - that is managed separately through authentication and authorization mechanisms.  Use this to prevent exposing internal implementation details to inappropriate consumer audiences. */
    String visibility() default "";

    /** Defines the maturity level and stability commitment for the resource's API contract (interface, behavior, data models).  This indicates whether the resource may undergo backward-incompatible changes. It helps consumers understand the risk of depending on the resource and whether it's suitable for production use.  Note: This is independent of `visibility` and does not imply availability guarantees or SLAs - it concerns only the API contract stability.  See [Lifecycle](../concepts/versioning-and-lifecycle.md#lifecycle) and [Compatibility](../concepts/versioning-and-lifecycle.md#compatibility) for more details. */
    String releaseStatus() default "";

    /** Indicates that this resource is currently not available for consumption at runtime, but could be configured to be so. This can happen either because it has not been setup for use or disabled by an admin / user.  If the resource is not available in principle for a particular system instance, e.g. due to lack of entitlement, it MUST not be described in the system-instance-aware perspective.  This property can only reflect the knowledge of the described system instance itself. Outside factors for availability can't need to be considered (e.g. network connectivity, middlewares).  A disabled resource MAY skip describing its resource definitions.  */
    boolean disabled() default false;

    /** The resource has been introduced in the given [system version](../index.md#system-version). This implies that the resource is only available if the system instance is of at least that system version.  It MUST follow the [Semantic Versioning 2.0.0](https://semver.org/) standard. */
    String minSystemVersion() default "";

    /** Optional list of related API Resources.  Use this to indicate which APIs implement, expose, or are otherwise related to this entity. */
    RelatedApiResource[] relatedApiResources() default {};

    /** Optional list of related Event Resources.  Use this to indicate which events are emitted, consumed, or otherwise related to this entity. */
    RelatedEventResource[] relatedEventResources() default {};

    /** The deprecation date defines when the resource has been set as deprecated. This is not to be confused with the `sunsetDate` which defines when the resource will be actually sunset, aka. decommissioned / removed / archived.  The date format MUST comply with [RFC 3339, section 5.6](https://tools.ietf.org/html/rfc3339#section-5.6). */
    String deprecationDate() default "";

    /** The sunset date defines when the resource is scheduled to be decommissioned / removed / archived.  If the `releaseStatus` is set to `deprecated`, the `sunsetDate` SHOULD be provided (if already known). Once the sunset date is known and ready to be communicated externally, it MUST be provided here.  The date format MUST comply with [RFC 3339, section 5.6](https://tools.ietf.org/html/rfc3339#section-5.6). */
    String sunsetDate() default "";

    /** The successor resource(s).  MUST be a valid reference to an ORD ID.  If the `releaseStatus` is set to `deprecated`, `successors` MUST be provided if one exists. If `successors` is given, the described resource SHOULD set its `releaseStatus` to `deprecated`. */
    String[] successors() default {};

    /** Contains changelog entries that summarize changes with special regards to version and releaseStatus */
    ChangelogEntry[] changelogEntries() default {};

    /** List of [URL reference](https://tools.ietf.org/html/rfc3986#section-4.1) (URL or relative reference) to the target host.  If the API resource can be accessed through an entry point, it MUST be described here.  The list of entry points MUST not include duplicates. If multiple entry points are provided they MUST be arbitrarily exchangeable without effects. This means that the URLs are just an alias to each other and the `resourceDefinitions` apply to all entry points equally. In case of multiple entry points it is RECOMMENDED to provide a `defaultEntryPoint` through `partOfConsumptionBundles`. The entry point URLs SHOULD match with the target host(s) in the resource definition files (e.g. OpenAPI `servers`). If there is no match, the information in ORD takes precedence.  **Provider View:** Relative entry point URLs are resolved against `describedSystemInstance`.`baseUrl` (the described system's base URL). It is RECOMMENDED to use relative references and (if known) to provide `describedSystemInstance`.`baseUrl`. If the URL is not relative to the described system instance [base URL](../index.md#base-url), a full URL MUST be provided. If the entry points are rewritten by middleware - incl. the special case of client/consumer specific entry points - it is RECOMMENDED to provide relative URLs, so only the `describedSystemInstance`.`baseUrl` has to be rewritten. The provider should not have to describe all middleware or consumer specific entry points. If they are enriched later by the aggregator, it MAY omit the entry points.  Note: this is distinct from relative resource definition URLs, which resolve against the document root `baseUrl`. See [Relative URL Resolution](../index.md#relative-url-resolution) for full rules including the aggregator-override behavior.  **Consumer View**: When fetching the information from an ORD Aggregator, the consumer MAY rely on receiving full URLs. */
    String[] entryPoints() default {};

    /** Direction of the API Resource consumption. If not provided, "inbound" is assumed.  In case of SOAP APIs, the direction is already indicated through the `apiProtocol`, making this property redundant and optional. But if it is provided, it MUST not be in contradiction with the `apiProtocol` direction. */
    String direction() default "inbound";

    /** API Protocol including the protocol version if applicable */
    String apiProtocol() default "";

    /** List of available machine-readable definitions, which describe the resource in detail. See also [Resource Definitions](../index.md#resource-definitions) for more context.  Every entry MUST describe the *same* underlying resource. Allowed variations are alternative representations and complementary artifacts. Each entry's role MUST be identified by its `type` and, if the type alone is not sufficient, by its `purpose` (e.g. overlays, AI-enriched variants, agent-security-permissions views). This list MUST NOT be used to bundle multiple distinct resources under a single ORD resource. Model those as separate ORD resources instead.  The entry without a `purpose` value is the primary/default definition for its `(type, mediaType, visibility)`; consumers that don't filter by `purpose` MUST fall back to it. There SHOULD be exactly one such default per `(type, mediaType, visibility)` combination.  The combination of `type` (or `customType` for `type: "custom"`), `mediaType`, `purpose`, and `visibility` MUST be unique within the list.  It is RECOMMENDED to provide the definitions as they enable machine-readable use cases. If the definitions are added or changed, the `version` MUST be incremented. An ORD aggregator MAY only (re)fetch the definitions again when the `version` was incremented. */
    ApiResourceDefinition[] resourceDefinitions() default {};

    /** Declares this API to be a valid implementation of an externally standardized API contract, sub-protocol or protocol variant.  All APIs that share the same implementation standard MAY be treated the same or similar by a consumer client. */
    String implementationStandard() default "";

    /** If the fixed `implementationStandard` values need to be extended, an arbitrary `customImplementationStandard` can be provided.  MUST be a valid [Specification ID](../concepts/identifiers.md#specification-id).  MUST only be provided if `implementationStandard` is set to `custom`. */
    String customImplementationStandard() default "";

    /** Full description of the custom implementation standard, notated in [CommonMark](https://spec.commonmark.org/) (Markdown).  MUST only be provided if `implementationStandard` is set to `custom`.  SHOULD contain documentation and links that describe the used standard. */
    String customImplementationStandardDescription() default "";

    /** A reference to the interface (API contract) and its maximum version that this API implements. Even if the interface contract evolves compatible, this resource will not be compatible with versions beyond the specified one. It does not imply the same endpoints, security or tenant specific configuration is used.  Serves as a declaration of compatible implementation of API contract, effectively functioning as an "implementationOf" relationship. The data that compatible APIs return follow the same schema, but itself can be different. This means that if one API is returning 1 record for a dedicated request, a compatible API could return multiple and different records, as long as they adhere to the same schema.  MUST be a valid reference to an (usually external) [API Resource](#api-resource) ORD ID.  All APIs that share the same `compatibleWith` value MAY be treated the same or similar by a consumer client.  More details can be found in [Compatibility](../concepts/versioning-and-lifecycle.md#compatibility). */
    ApiCompatibility[] compatibleWith() default {};

    /** Contains typically the organization that is responsible in the sense of RACI matrix for this ORD resource. This includes support and feature requests. It is maintained as correlation id to for example support components. */
    String responsible() default "";

    /** List of use cases (types) how the resource is meant to be used for.  This helps consumers better to understand which use cases had been in mind by the provider and are therefore explicitly supported. This is obviously described from a provider perspective, but stating what consumer use cases it potentially supports. As it's not possible to create a list of options that are mutually exclusive, all options that apply should be provided.  If no array is defined, it is assumed that this information is not provided. */
    String[] supportedUseCases() default {};

    /** Define from where the API resource can be used and accessed */
    String usage() default "external";

    /** Describes mappings between the API Models of the described resource to the underlying, conceptual entity types. */
    EntityTypeMapping[] entityTypeMappings() default {};

    /** Optional list of [entity types](#entity-type) that are exposed by the resource.  This replaces `entityTypeMappings`. If both is given, the `exposedEntityTypes` wins.  MUST be a valid reference to an [EntityType](#entity-type) ORD ID. */
    ExposedEntityType[] exposedEntityTypes() default {};

    /** Links with semantic meaning that are specific to API Resources. */
    APIEventResourceLink[] apiResourceLinks() default {};

    /** Generic Links with arbitrary meaning and content.  If applicable, `apiResourceLinks` MUST be used instead of generic `links`. */
    Link[] links() default {};

    /**  */
    Extensible extensible() default @Extensible;

    /** List of countries that the Package resources are applicable to.  MUST be expressed as an array of country codes according to [IES ISO-3166 ALPHA-2](https://en.wikipedia.org/wiki/ISO_3166-1_alpha-2).  `countries` that are assigned to a `Package` are inherited to all of the ORD resources it contains. */
    String[] countries() default {};

    /** List of line of business tags. No special characters are allowed except `-`, `_`, `.`, `/` and ` `.  `lineOfBusiness` that are assigned to a `Package` are inherited to all of the ORD resources it contains. */
    String[] lineOfBusiness() default {};

    /** List of industry tags. No special characters are allowed except `-`, `_`, `.`, `/` and ` `.  `industry` that are assigned to a `Package` are inherited to all of the ORD resources it contains. */
    String[] industry() default {};

    /** List of free text style tags. No special characters are allowed except `-`, `_`, `.`, `/` and ` `.  Tags that are assigned to a `Package` are inherited to all of the ORD resources it contains. */
    String[] tags() default {};

    /**  */
    Labels labels() default @Labels;

    /**  */
    DocumentationLabels documentationLabels() default @DocumentationLabels;

    /** The [policy level](../../spec-extensions/policy-levels/) (aka. compliance level) that the described resources need to be compliant with. Depending on the chosen policy level, additional expectations and validations rules will be applied.  The policy level can be defined on ORD Document level, but also be overwritten on an individual package or resource level.  */
    String policyLevel() default "none";

    /** If the fixed `policyLevel` values need to be extended, an arbitrary `customPolicyLevel` can be provided. The policy level is inherited from packages to resources they contain, but can be overwritten at resource level.  MUST only be provided if `policyLevel` is set to `custom`. MUST be a valid [Specification ID](../concepts/identifiers.md#specification-id). */
    String customPolicyLevel() default "";

    /** A list of [policy levels](../../spec-extensions/policy-levels/) that the described resources need to be compliant with. For each chosen policy level, additional expectations and validations rules will be applied.  Policy levels can be defined on ORD Document level, but also be overwritten on an individual package or resource level.  A policy level MUST be a valid [Specification ID](../concepts/identifiers.md#specification-id). */
    String[] policyLevels() default {};

    /** Defines whether this ORD resource is **system-instance-aware**. This is the case when the referenced resource definitions are potentially different between **system instances**.  If this behavior applies, `systemInstanceAware` MUST be set to true. An ORD aggregator MUST then fetch the referenced resource definitions for _each_ **system instance** individually.  This concept is now **deprecated** in favor of the more explicit `perspective` attribute. All resources that are system-instance-aware should ideally be put into a dedicated ORD document with `perspective`: `system-instance`.  For more details, see [perspectives concept page](../concepts/perspectives.md) or the [specification section](../index.md#perspectives). */
    boolean systemInstanceAware() default false;
  }

  @Target(ElementType.TYPE)
  @Retention(RetentionPolicy.RUNTIME)
  @interface EventResource {
    DocumentReference partOfDocument() default @DocumentReference(name = "ord-document");

    String[] requiredFields() default {
      "ordId",
      "title",
      "shortDescription",
      "description",
      "version",
      "visibility",
      "partOfPackage",
      "releaseStatus"
    };

    /** The ORD ID is a stable, globally unique ID for ORD resources or taxonomy.  It MUST be a valid [ORD ID](../concepts/identifiers.md#ord-id) of the appropriate ORD type. */
    String ordId() default "";

    /** The locally unique ID under which this resource can be looked up / resolved in the described system itself. Unlike the ORD ID it's not globally unique, but it may be useful to document the original ID / technical name.  It MAY also be used as the `<resourceName>` fragment in the ORD ID, IF it can fulfill the charset and length limitations within the ORD ID. But since this is not always possible, no assumptions MUST be made about the local ID being the same as the `<resourceName>` fragment in the ORD ID.  The local ID is defined by the described system. It MUST NOT contain line breaks or exceed 4096 characters. */
    String localId() default "";

    /** Correlation IDs can be used to create a reference to related data in other repositories (especially to the system of record).  They express an "identity" / "equals" / "mappable" relationship to the target ID.  If a "part of" relationship needs to be expressed, use the `partOfGroups` assignment instead.  MUST be a valid [Correlation ID](../concepts/identifiers.md#correlation-id). */
    String[] correlationIds() default {};

    /** Human-readable title.  MUST NOT exceed 255 chars. MUST NOT contain line breaks. */
    String title() default "";

    /** Plain text short description.  MUST NOT exceed 255 chars. MUST NOT contain line breaks. */
    String shortDescription() default "";

    /** Full description, notated in [CommonMark](https://spec.commonmark.org/) (Markdown).  The description SHOULD not be excessive in length and is not meant to provide full documentation. Detailed documentation SHOULD be attached as (typed) links. */
    String description() default "";

    /** Hint for AI consumers (LLMs, agent orchestrators) on how to use or interpret this resource. Intentionally separate from human-facing `description` so both can evolve independently. SHOULD be written in [CommonMark](https://spec.commonmark.org/) (Markdown).  For guidance and best practices, see [AI Agents and Protocols](../concepts/ai-agents-and-protocols#ai-hints-on-ord-resources). */
    String aiHint() default "";

    /** Defines which Package the resource is part of.  MUST be a valid reference to a [Package](#package) ORD ID.  Every resource MUST be part of one package. */
    String partOfPackage() default "";

    /** Defines which groups the resource is assigned to.  The property is optional, but if given the value MUST be an array of valid Group IDs.  Groups are a lightweight custom taxonomy concept. They express a "part of" relationship to the chosen group concept. If an "identity / equals" relationship needs to be expressed, use the `correlationIds` instead.  All resources that share the same group ID assignment are effectively grouped together.  **Visibility:** Groups and Group Types may carry a `visibility`. Aggregators and consumers MUST NOT expose group assignments to audiences whose access level exceeds the referenced Group's (or Group Type's) visibility. See [Visibility of Groups and Group Types](../concepts/grouping-and-bundling#visibility-of-groups-and-group-types). */
    String[] partOfGroups() default {};

    /** List of references to the Consumption Bundles in this resource belongs to.  MUST be a valid reference to a [Consumption Bundle](#consumption-bundle) ORD ID.  An API resource SHOULD be associated to one or multiple Consumption Bundles, if it is of direction `inbound` or `mixed`. Some ORD consumer use cases MAY depend on an association to a Consumption Bundle. If none is given, the resource may not appear as it's unknown how it can be consumed.  If a resource has no direct incoming consumption characteristics: - MUST NOT assign Consumption Bundle to API or Event resources with `direction`: `outbound` (no inbound consumption) - MUST NOT assign Consumption Bundle if resource is not accessible directly, but only via intermediaries like event brokers or gateways.   - In this case the intermediary SHOULD describe the Consumption Bundle instead (potentially also re-describing the resources as well). */
    ConsumptionBundleReference[] partOfConsumptionBundles() default {};

    /** References the default Consumption Bundle to use for this resource.  MUST be a valid reference to a [Consumption Bundle](#consumption-bundle) ORD ID.  Can be used by clients to make a deterministic and preferred choice when multiple options are available.  The value MUST be an existing option in the corresponding `partOfConsumptionBundles` array. */
    String defaultConsumptionBundle() default "";

    /** List of products this package and its resources are a part of.  MUST be a valid reference to a [Product](#product) ORD ID.  `partOfProducts` assigned to a `Package` are inherited by all ORD resources it contains. Resource-level `partOfProducts` assignments MUST be merged with the inherited Package assignments without duplicates.  Every ORD resource SHOULD be assigned to at least one product, either directly or inherited from its package. Setting `partOfProducts` on the package is the preferred approach, as it propagates automatically to all contained resources. */
    String[] partOfProducts() default {};

    /** The complete [SemVer](https://semver.org/) version string.  It MUST follow the [Semantic Versioning 2.0.0](https://semver.org/) standard. It SHOULD be changed if the ORD information or referenced resource definitions changed. It SHOULD express minor and patch changes that don't lead to incompatible changes.  When the `version` major version changes, the [ORD ID](../concepts/identifiers.md#ord-id) `<majorVersion>` fragment SHOULD be updated to be identical. If a resource definition file also contains a version number (e.g. [OpenAPI `info.version`](https://spec.openapis.org/oas/v3.1.1.html#info-object)), it SHOULD match the resource `version` whenever possible. If the native version does not follow SemVer, it MUST be converted to valid SemVer for ORD, preserving its ordering and compatibility semantics as closely as possible.  If the resource has been extended by the user, the change MUST be indicated via `lastUpdate`. The `version` MUST not be bumped for changes in extensions.  The general [Version and Lifecycle](../concepts/versioning-and-lifecycle.md) flow MUST be followed.  Note: A change is only relevant for a version increment, if it affects the ORD resource or ORD taxonomy directly. For example: If a resource within a `Package` changes, but the Package itself did not, the Package version does not need to be incremented. */
    String version() default "";

    /** Optional, but RECOMMENDED indicator when (date-time) the last change to the resource (including its definitions) happened.  The date format MUST comply with [RFC 3339, section 5.6](https://tools.ietf.org/html/rfc3339#section-5.6).  When retrieved from an ORD aggregator, `lastUpdate` will be reliable there and reflect either the provider based update time or the aggregator processing time. Therefore consumers MAY rely on it to detect changes to the metadata and the attached resource definition files.  If the resource has attached definitions, either the `version` or `lastUpdate` property MUST be defined and updated to let the ORD aggregator know that they need to be fetched again.  Together with `perspectives`, this property SHOULD be used to optimize the metadata crawling process of the ORD aggregators. */
    String lastUpdate() default "";

    /** Indicates that the resource serves as interface only and cannot be called directly, similar to the abstract keyword in programming languages like Java.  Abstract resources define contracts that other resources can declare compatibility with through the `compatibleWith` property. Abstract resources can be system-owned, authority-owned or system-independent, depending on who governs the interface contract.  More details can be found in [Compatibility](../concepts/versioning-and-lifecycle.md#compatibility). See also [Shared Taxonomy, Resources and Contracts](../concepts/shared-resources#abstract-resources-and-compatiblewith) for how abstract contracts relate to shared ORD IDs. */
    boolean _abstract() default false;

    /** Defines metadata access control - which categories of consumers are allowed to discover and access the resource and its metadata.  This controls who can see that the resource exists and retrieve its metadata level information. It does NOT control runtime access to the resource itself - that is managed separately through authentication and authorization mechanisms.  Use this to prevent exposing internal implementation details to inappropriate consumer audiences. */
    String visibility() default "";

    /** Defines the maturity level and stability commitment for the resource's API contract (interface, behavior, data models).  This indicates whether the resource may undergo backward-incompatible changes. It helps consumers understand the risk of depending on the resource and whether it's suitable for production use.  Note: This is independent of `visibility` and does not imply availability guarantees or SLAs - it concerns only the API contract stability.  See [Lifecycle](../concepts/versioning-and-lifecycle.md#lifecycle) and [Compatibility](../concepts/versioning-and-lifecycle.md#compatibility) for more details. */
    String releaseStatus() default "";

    /** Indicates that this resource is currently not available for consumption at runtime, but could be configured to be so. This can happen either because it has not been setup for use or disabled by an admin / user.  If the resource is not available in principle for a particular system instance, e.g. due to lack of entitlement, it MUST not be described in the system-instance-aware perspective.  This property can only reflect the knowledge of the described system instance itself. Outside factors for availability can't need to be considered (e.g. network connectivity, middlewares).  A disabled resource MAY skip describing its resource definitions.  */
    boolean disabled() default false;

    /** The resource has been introduced in the given [system version](../index.md#system-version). This implies that the resource is only available if the system instance is of at least that system version.  It MUST follow the [Semantic Versioning 2.0.0](https://semver.org/) standard. */
    String minSystemVersion() default "";

    /** Optional list of related API Resources.  Use this to indicate which APIs implement, expose, or are otherwise related to this entity. */
    RelatedApiResource[] relatedApiResources() default {};

    /** Optional list of related Event Resources.  Use this to indicate which events are emitted, consumed, or otherwise related to this entity. */
    RelatedEventResource[] relatedEventResources() default {};

    /** The deprecation date defines when the resource has been set as deprecated. This is not to be confused with the `sunsetDate` which defines when the resource will be actually sunset, aka. decommissioned / removed / archived.  The date format MUST comply with [RFC 3339, section 5.6](https://tools.ietf.org/html/rfc3339#section-5.6). */
    String deprecationDate() default "";

    /** The sunset date defines when the resource is scheduled to be decommissioned / removed / archived.  If the `releaseStatus` is set to `deprecated`, the `sunsetDate` SHOULD be provided (if already known). Once the sunset date is known and ready to be communicated externally, it MUST be provided here.  The date format MUST comply with [RFC 3339, section 5.6](https://tools.ietf.org/html/rfc3339#section-5.6). */
    String sunsetDate() default "";

    /** The successor resource(s).  MUST be a valid reference to an ORD ID.  If the `releaseStatus` is set to `deprecated`, `successors` MUST be provided if one exists. If `successors` is given, the described resource SHOULD set its `releaseStatus` to `deprecated`. */
    String[] successors() default {};

    /** Contains changelog entries that summarize changes with special regards to version and releaseStatus */
    ChangelogEntry[] changelogEntries() default {};

    /** List of available machine-readable definitions, which describe the resource in detail. See also [Resource Definitions](../index.md#resource-definitions) for more context.  Every entry MUST describe the *same* underlying resource. Allowed variations are alternative representations and complementary artifacts. Each entry's role MUST be identified by its `type` and, if the type alone is not sufficient, by its `purpose` (e.g. overlays, AI-enriched variants, agent-security-permissions views). This list MUST NOT be used to bundle multiple distinct resources under a single ORD resource. Model those as separate ORD resources instead.  The entry without a `purpose` value is the primary/default definition for its `(type, mediaType, visibility)`; consumers that don't filter by `purpose` MUST fall back to it. There SHOULD be exactly one such default per `(type, mediaType, visibility)` combination.  The combination of `type` (or `customType` for `type: "custom"`), `mediaType`, `purpose`, and `visibility` MUST be unique within the list.  It is RECOMMENDED to provide the definitions as they enable machine-readable use cases. If the definitions are added or changed, the `version` MUST be incremented. An ORD aggregator MAY only (re)fetch the definitions again when the `version` was incremented. */
    EventResourceDefinition[] resourceDefinitions() default {};

    /** Declares this EventResource to be a valid implementation of a standardized or shared contract.  All implementations of the same implementation standard MAY be treated the same by a consumer. However, there MAY be differences in the access strategy, and compatible customizations by the implementer. The implementation standard MAY define the role of the implementor (producer, consumer, both) and how it is determined.  As of now, only custom implementation standards are supported. */
    String implementationStandard() default "";

    /** If the fixed `implementationStandard` values need to be extended, an arbitrary `customImplementationStandard` can be provided.  MUST be a valid [Specification ID](../concepts/identifiers.md#specification-id).  MUST only be provided if `implementationStandard` is set to `custom`. */
    String customImplementationStandard() default "";

    /** Full description of the custom implementation standard, notated in [CommonMark](https://spec.commonmark.org/) (Markdown).  MUST only be provided if `implementationStandard` is set to `custom`.  SHOULD contain documentation and links that describe the used standard. */
    String customImplementationStandardDescription() default "";

    /** A reference to the interface (event contract) and its maximum version that this event implements. Even if the interface contract evolves compatible, this resource will not be compatible with versions beyond the specified one.  Serves as a declaration of compatible implementation of event contract, effectively functioning as an "implementationOf" relationship. The data that compatible events return follow the same schema, but itself can be different. This means that if one event is returning 1 record for a dedicated request, a compatible event could return multiple and different records, as long as they adhere to the same schema.  All events that share the same `compatibleWith` value MAY be treated the same or similar by a consumer client.  More details can be found in [Compatibility](../concepts/versioning-and-lifecycle.md#compatibility). */
    EventCompatibility[] compatibleWith() default {};

    /** Contains typically the organization that is responsible in the sense of RACI matrix for this ORD resource. This includes support and feature requests. It is maintained as correlation id to for example support components. */
    String responsible() default "";

    /** Describes mappings between the API Models of the described resource to the underlying, conceptual entity types. */
    EntityTypeMapping[] entityTypeMappings() default {};

    /** Optional list of [entity types](#entity-type) that are exposed by the resource.  This replaces `entityTypeMappings`. If both is given, the `exposedEntityTypes` wins.  MUST be a valid reference to an [EntityType](#entity-type) ORD ID. */
    ExposedEntityType[] exposedEntityTypes() default {};

    /** Links with semantic meaning that are specific to event resources.  If applicable, `eventResourceLinks` MUST be used instead of generic `links`. */
    APIEventResourceLink[] eventResourceLinks() default {};

    /** Generic Links with arbitrary meaning and content. */
    Link[] links() default {};

    /**  */
    Extensible extensible() default @Extensible;

    /** List of countries that the Package resources are applicable to.  MUST be expressed as an array of country codes according to [IES ISO-3166 ALPHA-2](https://en.wikipedia.org/wiki/ISO_3166-1_alpha-2).  `countries` that are assigned to a `Package` are inherited to all of the ORD resources it contains. */
    String[] countries() default {};

    /** List of line of business tags. No special characters are allowed except `-`, `_`, `.`, `/` and ` `.  `lineOfBusiness` that are assigned to a `Package` are inherited to all of the ORD resources it contains. */
    String[] lineOfBusiness() default {};

    /** List of industry tags. No special characters are allowed except `-`, `_`, `.`, `/` and ` `.  `industry` that are assigned to a `Package` are inherited to all of the ORD resources it contains. */
    String[] industry() default {};

    /** List of free text style tags. No special characters are allowed except `-`, `_`, `.`, `/` and ` `.  Tags that are assigned to a `Package` are inherited to all of the ORD resources it contains. */
    String[] tags() default {};

    /**  */
    Labels labels() default @Labels;

    /**  */
    DocumentationLabels documentationLabels() default @DocumentationLabels;

    /** The [policy level](../../spec-extensions/policy-levels/) (aka. compliance level) that the described resources need to be compliant with. Depending on the chosen policy level, additional expectations and validations rules will be applied.  The policy level can be defined on ORD Document level, but also be overwritten on an individual package or resource level.  */
    String policyLevel() default "none";

    /** If the fixed `policyLevel` values need to be extended, an arbitrary `customPolicyLevel` can be provided. The policy level is inherited from packages to resources they contain, but can be overwritten at resource level.  MUST only be provided if `policyLevel` is set to `custom`. MUST be a valid [Specification ID](../concepts/identifiers.md#specification-id). */
    String customPolicyLevel() default "";

    /** A list of [policy levels](../../spec-extensions/policy-levels/) that the described resources need to be compliant with. For each chosen policy level, additional expectations and validations rules will be applied.  Policy levels can be defined on ORD Document level, but also be overwritten on an individual package or resource level.  A policy level MUST be a valid [Specification ID](../concepts/identifiers.md#specification-id). */
    String[] policyLevels() default {};

    /** Defines whether this ORD resource is **system-instance-aware**. This is the case when the referenced resource definitions are potentially different between **system instances**.  If this behavior applies, `systemInstanceAware` MUST be set to true. An ORD aggregator MUST then fetch the referenced resource definitions for _each_ **system instance** individually.  This concept is now **deprecated** in favor of the more explicit `perspective` attribute. All resources that are system-instance-aware should ideally be put into a dedicated ORD document with `perspective`: `system-instance`.  For more details, see [perspectives concept page](../concepts/perspectives.md) or the [specification section](../index.md#perspectives). */
    boolean systemInstanceAware() default false;
  }

  @Target(ElementType.TYPE)
  @Retention(RetentionPolicy.RUNTIME)
  @interface EntityType {
    DocumentReference partOfDocument() default @DocumentReference(name = "ord-document");

    String[] requiredFields() default {
      "ordId", "localId", "level", "title", "version", "visibility", "partOfPackage", "releaseStatus"
    };

    /** The ORD ID is a stable, globally unique ID for ORD resources or taxonomy.  It MUST be a valid [ORD ID](../concepts/identifiers.md#ord-id) of the appropriate ORD type. */
    String ordId() default "";

    /** The locally unique ID under which this resource can be looked up / resolved in the described system itself. Unlike the ORD ID it's not globally unique, but it may be useful to document the original ID / technical name.  It MAY also be used as the `<resourceName>` fragment in the ORD ID, IF it can fulfill the charset and length limitations within the ORD ID. But since this is not always possible, no assumptions MUST be made about the local ID being the same as the `<resourceName>` fragment in the ORD ID.  The local ID is defined by the described system. It MUST NOT contain line breaks or exceed 4096 characters. */
    String localId() default "";

    /** Correlation IDs can be used to create a reference to related data in other repositories (especially to the system of record).  They express an "identity" / "equals" / "mappable" relationship to the target ID.  If a "part of" relationship needs to be expressed, use the `partOfGroups` assignment instead.  MUST be a valid [Correlation ID](../concepts/identifiers.md#correlation-id). */
    String[] correlationIds() default {};

    /** Human-readable title.  MUST NOT exceed 255 chars. MUST NOT contain line breaks. */
    String title() default "";

    /** Plain text short description.  MUST NOT exceed 255 chars. MUST NOT contain line breaks. */
    String shortDescription() default "";

    /** Full description, notated in [CommonMark](https://spec.commonmark.org/) (Markdown).  The description SHOULD not be excessive in length and is not meant to provide full documentation. Detailed documentation SHOULD be attached as (typed) links. */
    String description() default "";

    /** Hint for AI consumers (LLMs, agent orchestrators) on how to use or interpret this resource. Intentionally separate from human-facing `description` so both can evolve independently. SHOULD be written in [CommonMark](https://spec.commonmark.org/) (Markdown).  For guidance and best practices, see [AI Agents and Protocols](../concepts/ai-agents-and-protocols#ai-hints-on-ord-resources). */
    String aiHint() default "";

    /** Defines which Package the resource is part of.  MUST be a valid reference to a [Package](#package) ORD ID.  Every resource MUST be part of one package. */
    String partOfPackage() default "";

    /** Defines which groups the resource is assigned to.  The property is optional, but if given the value MUST be an array of valid Group IDs.  Groups are a lightweight custom taxonomy concept. They express a "part of" relationship to the chosen group concept. If an "identity / equals" relationship needs to be expressed, use the `correlationIds` instead.  All resources that share the same group ID assignment are effectively grouped together.  **Visibility:** Groups and Group Types may carry a `visibility`. Aggregators and consumers MUST NOT expose group assignments to audiences whose access level exceeds the referenced Group's (or Group Type's) visibility. See [Visibility of Groups and Group Types](../concepts/grouping-and-bundling#visibility-of-groups-and-group-types). */
    String[] partOfGroups() default {};

    /** List of products this package and its resources are a part of.  MUST be a valid reference to a [Product](#product) ORD ID.  `partOfProducts` assigned to a `Package` are inherited by all ORD resources it contains. Resource-level `partOfProducts` assignments MUST be merged with the inherited Package assignments without duplicates.  Every ORD resource SHOULD be assigned to at least one product, either directly or inherited from its package. Setting `partOfProducts` on the package is the preferred approach, as it propagates automatically to all contained resources. */
    String[] partOfProducts() default {};

    /** The complete [SemVer](https://semver.org/) version string.  It MUST follow the [Semantic Versioning 2.0.0](https://semver.org/) standard. It SHOULD be changed if the ORD information or referenced resource definitions changed. It SHOULD express minor and patch changes that don't lead to incompatible changes.  When the `version` major version changes, the [ORD ID](../concepts/identifiers.md#ord-id) `<majorVersion>` fragment SHOULD be updated to be identical. If a resource definition file also contains a version number (e.g. [OpenAPI `info.version`](https://spec.openapis.org/oas/v3.1.1.html#info-object)), it SHOULD match the resource `version` whenever possible. If the native version does not follow SemVer, it MUST be converted to valid SemVer for ORD, preserving its ordering and compatibility semantics as closely as possible.  If the resource has been extended by the user, the change MUST be indicated via `lastUpdate`. The `version` MUST not be bumped for changes in extensions.  The general [Version and Lifecycle](../concepts/versioning-and-lifecycle.md) flow MUST be followed.  Note: A change is only relevant for a version increment, if it affects the ORD resource or ORD taxonomy directly. For example: If a resource within a `Package` changes, but the Package itself did not, the Package version does not need to be incremented. */
    String version() default "";

    /** Optional, but RECOMMENDED indicator when (date-time) the last change to the resource (including its definitions) happened.  The date format MUST comply with [RFC 3339, section 5.6](https://tools.ietf.org/html/rfc3339#section-5.6).  When retrieved from an ORD aggregator, `lastUpdate` will be reliable there and reflect either the provider based update time or the aggregator processing time. Therefore consumers MAY rely on it to detect changes to the metadata and the attached resource definition files.  If the resource has attached definitions, either the `version` or `lastUpdate` property MUST be defined and updated to let the ORD aggregator know that they need to be fetched again.  Together with `perspectives`, this property SHOULD be used to optimize the metadata crawling process of the ORD aggregators. */
    String lastUpdate() default "";

    /** Defines metadata access control - which categories of consumers are allowed to discover and access the resource and its metadata.  This controls who can see that the resource exists and retrieve its metadata level information. It does NOT control runtime access to the resource itself - that is managed separately through authentication and authorization mechanisms.  Use this to prevent exposing internal implementation details to inappropriate consumer audiences. */
    String visibility() default "";

    /** Defines the maturity level and stability commitment for the resource's API contract (interface, behavior, data models).  This indicates whether the resource may undergo backward-incompatible changes. It helps consumers understand the risk of depending on the resource and whether it's suitable for production use.  Note: This is independent of `visibility` and does not imply availability guarantees or SLAs - it concerns only the API contract stability.  See [Lifecycle](../concepts/versioning-and-lifecycle.md#lifecycle) and [Compatibility](../concepts/versioning-and-lifecycle.md#compatibility) for more details. */
    String releaseStatus() default "";

    /** The deprecation date defines when the resource has been set as deprecated. This is not to be confused with the `sunsetDate` which defines when the resource will be actually sunset, aka. decommissioned / removed / archived.  The date format MUST comply with [RFC 3339, section 5.6](https://tools.ietf.org/html/rfc3339#section-5.6). */
    String deprecationDate() default "";

    /** The sunset date defines when the resource is scheduled to be decommissioned / removed / archived.  If the `releaseStatus` is set to `deprecated`, the `sunsetDate` SHOULD be provided (if already known). Once the sunset date is known and ready to be communicated externally, it MUST be provided here.  The date format MUST comply with [RFC 3339, section 5.6](https://tools.ietf.org/html/rfc3339#section-5.6). */
    String sunsetDate() default "";

    /** The successor resource(s).  MUST be a valid reference to an ORD ID.  If the `releaseStatus` is set to `deprecated`, `successors` MUST be provided if one exists. If `successors` is given, the described resource SHOULD set its `releaseStatus` to `deprecated`. */
    String[] successors() default {};

    /** Contains changelog entries that summarize changes with special regards to version and releaseStatus */
    ChangelogEntry[] changelogEntries() default {};

    /** Defining the abstraction level of the entity type using the DDD terminology.  In Domain-Driven Design, there is a concept of domain entities and aggregates. There are root entities which may contain further sub entities by composition. The complete "package" is then called an aggregate, which gets its name and identity from the root entity. An aggregate is a cluster of domain objects that can be treated as a single unit. The root is the entity that is referenced from outside the aggregate. There must be only one root per aggregate. The root ensures the integrity of the aggregate. A sub entity is any other non-root entity in the aggregate.  Source, see [Martin Fowler on DDD Aggregate](https://martinfowler.com/bliki/DDD_Aggregate.html) */
    String level() default "";

    /** States that this Entity Type is related to another Entity Type.  Usually this happens if there are similar conceptual entity types across different namespaces. */
    RelatedEntityType[] relatedEntityTypes() default {};

    /** List of available machine-readable definitions that describe the entity type's internal model in detail. */
    EntityTypeDefinition[] definitions() default {};

    /** Generic Links with arbitrary meaning and content. */
    Link[] links() default {};

    /**  */
    Extensible extensible() default @Extensible;

    /** List of free text style tags. No special characters are allowed except `-`, `_`, `.`, `/` and ` `.  Tags that are assigned to a `Package` are inherited to all of the ORD resources it contains. */
    String[] tags() default {};

    /**  */
    Labels labels() default @Labels;

    /**  */
    DocumentationLabels documentationLabels() default @DocumentationLabels;

    /** The [policy level](../../spec-extensions/policy-levels/) (aka. compliance level) that the described resources need to be compliant with. Depending on the chosen policy level, additional expectations and validations rules will be applied.  The policy level can be defined on ORD Document level, but also be overwritten on an individual package or resource level.  */
    String policyLevel() default "none";

    /** If the fixed `policyLevel` values need to be extended, an arbitrary `customPolicyLevel` can be provided. The policy level is inherited from packages to resources they contain, but can be overwritten at resource level.  MUST only be provided if `policyLevel` is set to `custom`. MUST be a valid [Specification ID](../concepts/identifiers.md#specification-id). */
    String customPolicyLevel() default "";

    /** A list of [policy levels](../../spec-extensions/policy-levels/) that the described resources need to be compliant with. For each chosen policy level, additional expectations and validations rules will be applied.  Policy levels can be defined on ORD Document level, but also be overwritten on an individual package or resource level.  A policy level MUST be a valid [Specification ID](../concepts/identifiers.md#specification-id). */
    String[] policyLevels() default {};

    /** Defines whether this ORD resource is **system-instance-aware**. This is the case when the referenced resource definitions are potentially different between **system instances**.  If this behavior applies, `systemInstanceAware` MUST be set to true. An ORD aggregator MUST then fetch the referenced resource definitions for _each_ **system instance** individually.  This concept is now **deprecated** in favor of the more explicit `perspective` attribute. All resources that are system-instance-aware should ideally be put into a dedicated ORD document with `perspective`: `system-instance`.  For more details, see [perspectives concept page](../concepts/perspectives.md) or the [specification section](../index.md#perspectives). */
    boolean systemInstanceAware() default false;
  }

  @Target(ElementType.TYPE)
  @Retention(RetentionPolicy.RUNTIME)
  @interface EntityTypeDefinition {

    String[] requiredFields() default {"type", "mediaType", "url", "visibility"};

    /** Type of the entity type resource definition.  MUST be either: - any valid [Specification ID](../concepts/identifiers.md#specification-id), or - one of the pre-defined values listed below. */
    String type() default "";

    /** [Media Type](https://www.iana.org/assignments/media-types/media-types.xhtml) that describes the format of the definition.  Media Types under `application/*` and `text/*` are allowed. If no Media Type is registered for the referenced file, `text/plain` MAY be used for arbitrary plain-text and `application/octet-stream` for arbitrary binary data. */
    String mediaType() default "";

    /** [URL reference](https://tools.ietf.org/html/rfc3986#section-4.1) (URL or relative reference) to the resource definition file.  It is RECOMMENDED to provide a relative URL (to base URL). */
    String url() default "";

    /** List of supported access strategies for retrieving metadata from the ORD provider. An ORD Consumer/ORD Aggregator MAY choose any of the strategies.  The access strategies only apply to the metadata access and not the actual API access. The actual access to the APIs for clients is described via Consumption Bundles.  If this property is not provided, the definition URL will be available through the same access strategy as this ORD document. It is RECOMMENDED anyway that the attached metadata definitions are available with the same access strategies, to simplify the aggregator crawling process. */
    AccessStrategy[] accessStrategies() default {};

    /** Who is allowed to access the entity type definition. Defaults to `private`.  Entity Type definitions are internal implementation details and SHOULD remain `private` by default. Consumers interact with the data through related API Resources, not the internal model directly.  The visibility MUST be equal to or more restrictive than the Entity Type resource's visibility.  Only use `public` visibility when the internal model definition itself needs open access for standardization or documentation purposes. */
    String visibility() default "private";
  }

  @Target(ElementType.TYPE)
  @Retention(RetentionPolicy.RUNTIME)
  @interface DataProduct {
    DocumentReference partOfDocument() default @DocumentReference(name = "ord-document");

    String[] requiredFields() default {
      "ordId",
      "type",
      "category",
      "title",
      "shortDescription",
      "description",
      "version",
      "releaseStatus",
      "visibility",
      "partOfPackage",
      "responsible",
      "outputPorts"
    };

    /** The ORD ID is a stable, globally unique ID for ORD resources or taxonomy.  It MUST be a valid [ORD ID](../concepts/identifiers.md#ord-id) of the appropriate ORD type. */
    String ordId() default "";

    /** The locally unique ID under which this resource can be looked up / resolved in the described system itself. Unlike the ORD ID it's not globally unique, but it may be useful to document the original ID / technical name.  It MAY also be used as the `<resourceName>` fragment in the ORD ID, IF it can fulfill the charset and length limitations within the ORD ID. But since this is not always possible, no assumptions MUST be made about the local ID being the same as the `<resourceName>` fragment in the ORD ID.  The local ID is defined by the described system. It MUST NOT contain line breaks or exceed 4096 characters. */
    String localId() default "";

    /** Correlation IDs can be used to create a reference to related data in other repositories (especially to the system of record).  They express an "identity" / "equals" / "mappable" relationship to the target ID.  If a "part of" relationship needs to be expressed, use the `partOfGroups` assignment instead.  MUST be a valid [Correlation ID](../concepts/identifiers.md#correlation-id). */
    String[] correlationIds() default {};

    /** Human-readable title.  MUST NOT exceed 255 chars. MUST NOT contain line breaks. */
    String title() default "";

    /** Plain text short description.  MUST NOT exceed 255 chars. MUST NOT contain line breaks. */
    String shortDescription() default "";

    /** Full description, notated in [CommonMark](https://spec.commonmark.org/) (Markdown).  The description SHOULD not be excessive in length and is not meant to provide full documentation. Detailed documentation SHOULD be attached as (typed) links. */
    String description() default "";

    /** Hint for AI consumers (LLMs, agent orchestrators) on how to use or interpret this resource. Intentionally separate from human-facing `description` so both can evolve independently. SHOULD be written in [CommonMark](https://spec.commonmark.org/) (Markdown).  For guidance and best practices, see [AI Agents and Protocols](../concepts/ai-agents-and-protocols#ai-hints-on-ord-resources). */
    String aiHint() default "";

    /** Defines which Package the resource is part of.  MUST be a valid reference to a [Package](#package) ORD ID.  Every resource MUST be part of one package. */
    String partOfPackage() default "";

    /** Defines which groups the resource is assigned to.  The property is optional, but if given the value MUST be an array of valid Group IDs.  Groups are a lightweight custom taxonomy concept. They express a "part of" relationship to the chosen group concept. If an "identity / equals" relationship needs to be expressed, use the `correlationIds` instead.  All resources that share the same group ID assignment are effectively grouped together.  **Visibility:** Groups and Group Types may carry a `visibility`. Aggregators and consumers MUST NOT expose group assignments to audiences whose access level exceeds the referenced Group's (or Group Type's) visibility. See [Visibility of Groups and Group Types](../concepts/grouping-and-bundling#visibility-of-groups-and-group-types). */
    String[] partOfGroups() default {};

    /** List of products this Data Product is a part of or is related to, its e.g. data source systems.  MUST be a valid reference to a [Product](#product) ORD ID.  `partOfProducts` assigned to a `Package` are inherited by all ORD resources it contains. Resource-level `partOfProducts` assignments MUST be merged with the inherited Package assignments without duplicates.  Every ORD resource SHOULD be assigned to at least one product, either directly or inherited from its package. Setting `partOfProducts` on the package is the preferred approach, as it propagates automatically to all contained resources. */
    String[] partOfProducts() default {};

    /** The complete [SemVer](https://semver.org/) version string.  It MUST follow the [Semantic Versioning 2.0.0](https://semver.org/) standard. It SHOULD be changed if the ORD information or referenced resource definitions changed. It SHOULD express minor and patch changes that don't lead to incompatible changes.  When the `version` major version changes, the [ORD ID](../concepts/identifiers.md#ord-id) `<majorVersion>` fragment SHOULD be updated to be identical. If a resource definition file also contains a version number (e.g. [OpenAPI `info.version`](https://spec.openapis.org/oas/v3.1.1.html#info-object)), it SHOULD match the resource `version` whenever possible. If the native version does not follow SemVer, it MUST be converted to valid SemVer for ORD, preserving its ordering and compatibility semantics as closely as possible.  If the resource has been extended by the user, the change MUST be indicated via `lastUpdate`. The `version` MUST not be bumped for changes in extensions.  The general [Version and Lifecycle](../concepts/versioning-and-lifecycle.md) flow MUST be followed.  Note: A change is only relevant for a version increment, if it affects the ORD resource or ORD taxonomy directly. For example: If a resource within a `Package` changes, but the Package itself did not, the Package version does not need to be incremented. */
    String version() default "";

    /** Optional, but RECOMMENDED indicator when (date-time) the last change to the resource (including its definitions) happened.  The date format MUST comply with [RFC 3339, section 5.6](https://tools.ietf.org/html/rfc3339#section-5.6).  When retrieved from an ORD aggregator, `lastUpdate` will be reliable there and reflect either the provider based update time or the aggregator processing time. Therefore consumers MAY rely on it to detect changes to the metadata and the attached resource definition files.  If the resource has attached definitions, either the `version` or `lastUpdate` property MUST be defined and updated to let the ORD aggregator know that they need to be fetched again.  Together with `perspectives`, this property SHOULD be used to optimize the metadata crawling process of the ORD aggregators. */
    String lastUpdate() default "";

    /** The visibility/exposure of the data product. A public data product might have private APIs for trusted consumers therefore the having the property on data product */
    String visibility() default "";

    /** The `releaseStatus` specifies the stability towards incompatible changes in the future. In the context of data products, it it covers only properties on the data product level. APIs that are part of the input and output ports have their own independent `releaseStatus` and `version`. */
    String releaseStatus() default "";

    /** Indicates that this resource is currently not available for consumption at runtime, but could be configured to be so. This can happen either because it has not been setup for use or disabled by an admin / user.  If the resource is not available in principle for a particular system instance, e.g. due to lack of entitlement, it MUST not be described in the system-instance-aware perspective.  This property can only reflect the knowledge of the described system instance itself. Outside factors for availability can't need to be considered (e.g. network connectivity, middlewares).  A disabled resource MAY skip describing its resource definitions.  */
    boolean disabled() default false;

    /** Indicates that the data product serves as interface only. All output ports MUST be marked as abstract.  Implementations of this data product MUST declare compatible with on their specific output port resources as consumption of data products happens through the output ports. */
    boolean _abstract() default false;

    /** The resource has been introduced in the given [system version](../index.md#system-version). This implies that the resource is only available if the system instance is of at least that system version.  It MUST follow the [Semantic Versioning 2.0.0](https://semver.org/) standard. */
    String minSystemVersion() default "";

    /** Lifecycle status of the Data Product as a whole.  MUST be provided when describing the system-instance-aware (run-time) perspective. SHOULD NOT be provided in static (design-time) perspective. Static aggregators MUST ignore this property. */
    String lifecycleStatus() default "";

    /** The deprecation date defines when the resource has been set as deprecated. This is not to be confused with the `sunsetDate` which defines when the resource will be actually sunset, aka. decommissioned / removed / archived.  The date format MUST comply with [RFC 3339, section 5.6](https://tools.ietf.org/html/rfc3339#section-5.6). */
    String deprecationDate() default "";

    /** The sunset date defines when the resource is scheduled to be decommissioned / removed / archived.  If the `releaseStatus` is set to `deprecated`, the `sunsetDate` SHOULD be provided (if already known). Once the sunset date is known and ready to be communicated externally, it MUST be provided here.  The date format MUST comply with [RFC 3339, section 5.6](https://tools.ietf.org/html/rfc3339#section-5.6). */
    String sunsetDate() default "";

    /** The successor resource(s).  MUST be a valid reference to an ORD ID.  If the `releaseStatus` is set to `deprecated`, `successors` MUST be provided if one exists. If `successors` is given, the described resource SHOULD set its `releaseStatus` to `deprecated`. */
    String[] successors() default {};

    /** Contains changelog entries that summarize changes with special regards to version and releaseStatus */
    ChangelogEntry[] changelogEntries() default {};

    /** Type of the data product. Based on the type some properties of a data product may become optional/mandatory. */
    String type() default "";

    /** Category of the data-set within data product. Based on its definition, a data product is a "data set" - which can include on the values below. Based on the type some properties of a data product may become optional/mandatory. Consumers might still do analytics on business object like data products. */
    String category() default "";

    /** Aggregated list of entity types that are at least partially exposed by the data product. Detailed mapping can be found on the output port schema level. */
    String[] entityTypes() default {};

    /** Optional list of related Data Products.  Use this to indicate which other Data Products are associated with this Data Product. The optional `relationType` on each reference can express the semantics of the relationship. */
    RelatedDataProduct[] relatedDataProducts() default {};

    /** The input ports of a data product indicate the data inputs for lineage purposes.  It is a list of Integration Dependencies, whose aspects will form the actual input ports.  Input ports can also be understood as the public interface to ingest data into the data product. Data products of type `derived` consume data through the input ports. Different input ports allowing ingestion of different sub-sets building up the data-set for the data product. Data products of type `base` might not have any input ports. Their data sets are typically based directly on the applications / services own data. */
    DataProductInputPort[] inputPorts() default {};

    /** Output ports are the interface (APIs and Events) through which the data of the data product can be accessed.  Output ports of the same data product might produce different facets of the data set with different qualities. A data set can also be made available via different protocols, which also results in different ports.  As long as different output ports are accessing the same model beneath, they should belong to the same data product. If the above criteria cannot be reasonably met, consider splitting the data product into multiple smaller data products. */
    DataProductOutputPort[] outputPorts() default {};

    /** Contains typically the organization that is responsible in the sense of RACI matrix for this ORD resource. This includes support and feature requests. It is maintained as correlation id to for example support components. */
    String responsible() default "";

    /** Links with semantic meaning that are specific to Data Product Resources. */
    DataProductLink[] dataProductLinks() default {};

    /** Generic Links with arbitrary meaning and content. */
    Link[] links() default {};

    /** List of industry tags. No special characters are allowed except `-`, `_`, `.`, `/` and ` `.  `industry` that are assigned to a `Package` are inherited to all of the ORD resources it contains. */
    String[] industry() default {};

    /** List of line of business tags. No special characters are allowed except `-`, `_`, `.`, `/` and ` `.  `lineOfBusiness` that are assigned to a `Package` are inherited to all of the ORD resources it contains. */
    String[] lineOfBusiness() default {};

    /** List of countries that the Package resources are applicable to.  MUST be expressed as an array of country codes according to [IES ISO-3166 ALPHA-2](https://en.wikipedia.org/wiki/ISO_3166-1_alpha-2).  `countries` that are assigned to a `Package` are inherited to all of the ORD resources it contains. */
    String[] countries() default {};

    /** List of free text style tags. No special characters are allowed except `-`, `_`, `.`, `/` and ` `.  Tags that are assigned to a `Package` are inherited to all of the ORD resources it contains. */
    String[] tags() default {};

    /**  */
    Labels labels() default @Labels;

    /**  */
    DocumentationLabels documentationLabels() default @DocumentationLabels;

    /** The [policy level](../../spec-extensions/policy-levels/) (aka. compliance level) that the described resources need to be compliant with. Depending on the chosen policy level, additional expectations and validations rules will be applied.  The policy level can be defined on ORD Document level, but also be overwritten on an individual package or resource level.  */
    String policyLevel() default "none";

    /** If the fixed `policyLevel` values need to be extended, an arbitrary `customPolicyLevel` can be provided. The policy level is inherited from packages to resources they contain, but can be overwritten at resource level.  MUST only be provided if `policyLevel` is set to `custom`. MUST be a valid [Specification ID](../concepts/identifiers.md#specification-id). */
    String customPolicyLevel() default "";

    /** A list of [policy levels](../../spec-extensions/policy-levels/) that the described resources need to be compliant with. For each chosen policy level, additional expectations and validations rules will be applied.  Policy levels can be defined on ORD Document level, but also be overwritten on an individual package or resource level.  A policy level MUST be a valid [Specification ID](../concepts/identifiers.md#specification-id). */
    String[] policyLevels() default {};

    /** Defines whether this ORD resource is **system-instance-aware**. This is the case when the referenced resource definitions are potentially different between **system instances**.  If this behavior applies, `systemInstanceAware` MUST be set to true. An ORD aggregator MUST then fetch the referenced resource definitions for _each_ **system instance** individually.  This concept is now **deprecated** in favor of the more explicit `perspective` attribute. All resources that are system-instance-aware should ideally be put into a dedicated ORD document with `perspective`: `system-instance`.  For more details, see [perspectives concept page](../concepts/perspectives.md) or the [specification section](../index.md#perspectives). */
    boolean systemInstanceAware() default false;
  }

  @Target(ElementType.TYPE)
  @Retention(RetentionPolicy.RUNTIME)
  @interface DataProductInputPort {

    String[] requiredFields() default {"ordId"};

    /** The ORD ID is a stable, globally unique ID for ORD resources or taxonomy.  It MUST be a valid [ORD ID](../concepts/identifiers.md#ord-id) of the appropriate ORD type. */
    String ordId() default "";
  }

  @Target(ElementType.TYPE)
  @Retention(RetentionPolicy.RUNTIME)
  @interface DataProductOutputPort {

    String[] requiredFields() default {"ordId"};

    /** The ORD ID is a stable, globally unique ID for ORD resources or taxonomy.  It MUST be a valid [ORD ID](../concepts/identifiers.md#ord-id) of the appropriate ORD type. */
    String ordId() default "";
  }

  @Target(ElementType.TYPE)
  @Retention(RetentionPolicy.RUNTIME)
  @interface ApiResourceDefinition {

    String[] requiredFields() default {"type", "mediaType", "url"};

    /** Type of the API Resource Definition If "custom" is chosen, a customType MUST be provided */
    String type() default "";

    /** If the fixed `type` enum values need to be extended, an arbitrary `customType` can be provided.  MUST be a valid [Specification ID](../concepts/identifiers.md#specification-id).  MUST only be provided if `type` is set to `custom`. */
    String customType() default "";

    /** The [Media Type](https://www.iana.org/assignments/media-types/media-types.xhtml) of the definition serialization format. A consuming application can use this information to know which file format parser it needs to use. For example, for OpenAPI 3, it's valid to express the same definition in both YAML and JSON.  If no Media Type is registered for the referenced file, `text/plain` MAY be used for arbitrary plain-text and `application/octet-stream` for arbitrary binary data.  */
    String mediaType() default "";

    /** [URL reference](https://tools.ietf.org/html/rfc3986#section-4.1) (URL or relative reference) to the resource definition file.  It is RECOMMENDED to provide a relative URL. If relative, it is resolved against the ORD Document's root [`baseUrl`](#ord-document_baseurl) (the ORD provider base URL). */
    String url() default "";

    /** The visibility states who is allowed to "see" and access the resource definition, in case it differs from the resource visibility.  If not given, the resource definition has the same visibility as the resource it describes. The visibility of a resource definition MUST be lower (more restrictive) than the visibility of the resource it describes. E.g. a public resource can have metadata definitions that are internal only. An internal resource can't declare to have a public metadata definition.  This makes it also possible to provide both a public and an internal metadata description of the resource, in case that some metadata must only be made accessible to internal consumers. */
    String visibility() default "";

    /** List of supported access strategies for retrieving metadata from the ORD provider. An ORD Consumer/ORD Aggregator MAY choose any of the strategies.  The access strategies only apply to the metadata access and not the actual API access. The actual access to the APIs for clients is described via Consumption Bundles.  If this property is not provided, the definition URL will be available through the same access strategy as this ORD document. It is RECOMMENDED anyway that the attached metadata definitions are available with the same access strategies, to simplify the aggregator crawling process. */
    AccessStrategy[] accessStrategies() default {};

    /** Marks a resource definition as a *complementary* variant of the resource's default definition, for example an overlay, an AI-enriched variant, or an agent-security-permissions view. All entries in the definitions list, with or without `purpose`, MUST describe the same underlying resource; see the list property for the full modelling rules.  Together with `type` (or `customType`), `mediaType`, and `visibility`, `purpose` forms the uniqueness key for entries in the definitions list.  MUST be a valid [Concept ID](../concepts/identifiers.md#concept-id). The `ord:` namespace is reserved for values standardized by the ORD specification itself; custom values MUST use a vendor- or product-specific namespace prefix (e.g. `foo.bar:my-purpose`). */
    String purpose() default "";
  }

  @Target(ElementType.TYPE)
  @Retention(RetentionPolicy.RUNTIME)
  @interface EventResourceDefinition {

    String[] requiredFields() default {"type", "mediaType", "url"};

    /** Type of the event resource definition */
    String type() default "";

    /** If the fixed `type` enum values need to be extended, an arbitrary `customType` can be provided.  MUST be a valid [Specification ID](../concepts/identifiers.md#specification-id).  MUST only be provided if `type` is set to `custom`. */
    String customType() default "";

    /** The [Media Type](https://www.iana.org/assignments/media-types/media-types.xhtml) of the definition serialization format. A consuming application can use this information to know which file format parser it needs to use. For example, for OpenAPI 3, it's valid to express the same definition in both YAML and JSON.  If no Media Type is registered for the referenced file, `text/plain` MAY be used for arbitrary plain-text and `application/octet-stream` for arbitrary binary data.  */
    String mediaType() default "";

    /** [URL reference](https://tools.ietf.org/html/rfc3986#section-4.1) (URL or relative reference) to the resource definition file.  It is RECOMMENDED to provide a relative URL. If relative, it is resolved against the ORD Document's root [`baseUrl`](#ord-document_baseurl) (the ORD provider base URL). */
    String url() default "";

    /** List of supported access strategies for retrieving metadata from the ORD provider. An ORD Consumer/ORD Aggregator MAY choose any of the strategies.  The access strategies only apply to the metadata access and not the actual API access. The actual access to the APIs for clients is described via Consumption Bundles.  If this property is not provided, the definition URL will be available through the same access strategy as this ORD document. It is RECOMMENDED anyway that the attached metadata definitions are available with the same access strategies, to simplify the aggregator crawling process. */
    AccessStrategy[] accessStrategies() default {};

    /** The visibility states who is allowed to "see" and access the resource definition, in case it differs from the resource visibility.  If not given, the resource definition has the same visibility as the resource it describes. The visibility of a resource definition MUST be lower (more restrictive) than the visibility of the resource it describes. E.g. a public resource can have metadata definitions that are internal only. An internal resource can't declare to have a public metadata definition.  This makes it also possible to provide both a public and an internal metadata description of the resource, in case that some metadata must only be made accessible to internal consumers. */
    String visibility() default "";

    /** Marks a resource definition as a *complementary* variant of the resource's default definition, for example an overlay, an AI-enriched variant, or an agent-security-permissions view. All entries in the definitions list, with or without `purpose`, MUST describe the same underlying resource; see the list property for the full modelling rules.  Together with `type` (or `customType`), `mediaType`, and `visibility`, `purpose` forms the uniqueness key for entries in the definitions list.  MUST be a valid [Concept ID](../concepts/identifiers.md#concept-id). The `ord:` namespace is reserved for values standardized by the ORD specification itself; custom values MUST use a vendor- or product-specific namespace prefix (e.g. `foo.bar:my-purpose`). */
    String purpose() default "";
  }

  @Target(ElementType.TYPE)
  @Retention(RetentionPolicy.RUNTIME)
  @interface Agent {
    DocumentReference partOfDocument() default @DocumentReference(name = "ord-document");

    String[] requiredFields() default {"ordId", "title", "version", "releaseStatus", "visibility", "partOfPackage"};

    /** The ORD ID is a stable, globally unique ID for ORD resources or taxonomy.  It MUST be a valid [ORD ID](../concepts/identifiers.md#ord-id) of the appropriate ORD type. */
    String ordId() default "";

    /** The locally unique ID under which this resource can be looked up / resolved in the described system itself. Unlike the ORD ID it's not globally unique, but it may be useful to document the original ID / technical name.  It MAY also be used as the `<resourceName>` fragment in the ORD ID, IF it can fulfill the charset and length limitations within the ORD ID. But since this is not always possible, no assumptions MUST be made about the local ID being the same as the `<resourceName>` fragment in the ORD ID.  The local ID is defined by the described system. It MUST NOT contain line breaks or exceed 4096 characters. */
    String localId() default "";

    /** Correlation IDs can be used to create a reference to related data in other repositories (especially to the system of record).  They express an "identity" / "equals" / "mappable" relationship to the target ID.  If a "part of" relationship needs to be expressed, use the `partOfGroups` assignment instead.  MUST be a valid [Correlation ID](../concepts/identifiers.md#correlation-id). */
    String[] correlationIds() default {};

    /** Human-readable title.  MUST NOT exceed 255 chars. MUST NOT contain line breaks. */
    String title() default "";

    /** Plain text short description.  MUST NOT exceed 255 chars. MUST NOT contain line breaks. */
    String shortDescription() default "";

    /** Full description, notated in [CommonMark](https://spec.commonmark.org/) (Markdown).  The description SHOULD not be excessive in length and is not meant to provide full documentation. Detailed documentation SHOULD be attached as (typed) links. */
    String description() default "";

    /** Hint for AI consumers (LLMs, agent orchestrators) on how to use or interpret this resource. Intentionally separate from human-facing `description` so both can evolve independently. SHOULD be written in [CommonMark](https://spec.commonmark.org/) (Markdown).  For guidance and best practices, see [AI Agents and Protocols](../concepts/ai-agents-and-protocols#ai-hints-on-ord-resources). */
    String aiHint() default "";

    /** Defines which Package the resource is part of.  MUST be a valid reference to a [Package](#package) ORD ID.  Every resource MUST be part of one package. */
    String partOfPackage() default "";

    /** Defines which groups the resource is assigned to.  The property is optional, but if given the value MUST be an array of valid Group IDs.  Groups are a lightweight custom taxonomy concept. They express a "part of" relationship to the chosen group concept. If an "identity / equals" relationship needs to be expressed, use the `correlationIds` instead.  All resources that share the same group ID assignment are effectively grouped together.  **Visibility:** Groups and Group Types may carry a `visibility`. Aggregators and consumers MUST NOT expose group assignments to audiences whose access level exceeds the referenced Group's (or Group Type's) visibility. See [Visibility of Groups and Group Types](../concepts/grouping-and-bundling#visibility-of-groups-and-group-types). */
    String[] partOfGroups() default {};

    /** The complete [SemVer](https://semver.org/) version string.  It MUST follow the [Semantic Versioning 2.0.0](https://semver.org/) standard. It SHOULD be changed if the ORD information or referenced resource definitions changed. It SHOULD express minor and patch changes that don't lead to incompatible changes.  When the `version` major version changes, the [ORD ID](../concepts/identifiers.md#ord-id) `<majorVersion>` fragment SHOULD be updated to be identical. If a resource definition file also contains a version number (e.g. [OpenAPI `info.version`](https://spec.openapis.org/oas/v3.1.1.html#info-object)), it SHOULD match the resource `version` whenever possible. If the native version does not follow SemVer, it MUST be converted to valid SemVer for ORD, preserving its ordering and compatibility semantics as closely as possible.  If the resource has been extended by the user, the change MUST be indicated via `lastUpdate`. The `version` MUST not be bumped for changes in extensions.  The general [Version and Lifecycle](../concepts/versioning-and-lifecycle.md) flow MUST be followed.  Note: A change is only relevant for a version increment, if it affects the ORD resource or ORD taxonomy directly. For example: If a resource within a `Package` changes, but the Package itself did not, the Package version does not need to be incremented. */
    String version() default "";

    /** Optional, but RECOMMENDED indicator when (date-time) the last change to the resource (including its definitions) happened.  The date format MUST comply with [RFC 3339, section 5.6](https://tools.ietf.org/html/rfc3339#section-5.6).  When retrieved from an ORD aggregator, `lastUpdate` will be reliable there and reflect either the provider based update time or the aggregator processing time. Therefore consumers MAY rely on it to detect changes to the metadata and the attached resource definition files.  If the resource has attached definitions, either the `version` or `lastUpdate` property MUST be defined and updated to let the ORD aggregator know that they need to be fetched again.  Together with `perspectives`, this property SHOULD be used to optimize the metadata crawling process of the ORD aggregators. */
    String lastUpdate() default "";

    /** Defines metadata access control - which categories of consumers are allowed to discover and access the resource and its metadata.  This controls who can see that the resource exists and retrieve its metadata level information. It does NOT control runtime access to the resource itself - that is managed separately through authentication and authorization mechanisms.  Use this to prevent exposing internal implementation details to inappropriate consumer audiences. */
    String visibility() default "";

    /** Defines the maturity level and stability commitment for the resource's API contract (interface, behavior, data models).  This indicates whether the resource may undergo backward-incompatible changes. It helps consumers understand the risk of depending on the resource and whether it's suitable for production use.  Note: This is independent of `visibility` and does not imply availability guarantees or SLAs - it concerns only the API contract stability.  See [Lifecycle](../concepts/versioning-and-lifecycle.md#lifecycle) and [Compatibility](../concepts/versioning-and-lifecycle.md#compatibility) for more details. */
    String releaseStatus() default "";

    /** Indicates that this resource is currently not available for consumption at runtime, but could be configured to be so. This can happen either because it has not been setup for use or disabled by an admin / user.  If the resource is not available in principle for a particular system instance, e.g. due to lack of entitlement, it MUST not be described in the system-instance-aware perspective.  This property can only reflect the knowledge of the described system instance itself. Outside factors for availability can't need to be considered (e.g. network connectivity, middlewares).  A disabled resource MAY skip describing its resource definitions.  */
    boolean disabled() default false;

    /** The resource has been introduced in the given [system version](../index.md#system-version). This implies that the resource is only available if the system instance is of at least that system version.  It MUST follow the [Semantic Versioning 2.0.0](https://semver.org/) standard. */
    String minSystemVersion() default "";

    /** List of products this package and its resources are a part of.  MUST be a valid reference to a [Product](#product) ORD ID.  `partOfProducts` assigned to a `Package` are inherited by all ORD resources it contains. Resource-level `partOfProducts` assignments MUST be merged with the inherited Package assignments without duplicates.  Every ORD resource SHOULD be assigned to at least one product, either directly or inherited from its package. Setting `partOfProducts` on the package is the preferred approach, as it propagates automatically to all contained resources. */
    String[] partOfProducts() default {};

    /** Contains typically the organization that is responsible in the sense of RACI matrix for this ORD resource. This includes support and feature requests. It is maintained as correlation id to for example support components. */
    String responsible() default "";

    /** The deprecation date defines when the resource has been set as deprecated. This is not to be confused with the `sunsetDate` which defines when the resource will be actually sunset, aka. decommissioned / removed / archived.  The date format MUST comply with [RFC 3339, section 5.6](https://tools.ietf.org/html/rfc3339#section-5.6). */
    String deprecationDate() default "";

    /** The sunset date defines when the resource is scheduled to be decommissioned / removed / archived.  If the `releaseStatus` is set to `deprecated`, the `sunsetDate` SHOULD be provided (if already known). Once the sunset date is known and ready to be communicated externally, it MUST be provided here.  The date format MUST comply with [RFC 3339, section 5.6](https://tools.ietf.org/html/rfc3339#section-5.6). */
    String sunsetDate() default "";

    /** The successor resource(s).  MUST be a valid reference to an ORD ID.  If the `releaseStatus` is set to `deprecated`, `successors` MUST be provided if one exists. If `successors` is given, the described resource SHOULD set its `releaseStatus` to `deprecated`. */
    String[] successors() default {};

    /** Contains changelog entries that summarize changes with special regards to version and releaseStatus */
    ChangelogEntry[] changelogEntries() default {};

    /** A list of [policy levels](../../spec-extensions/policy-levels/) that the described resources need to be compliant with. For each chosen policy level, additional expectations and validations rules will be applied.  Policy levels can be defined on ORD Document level, but also be overwritten on an individual package or resource level.  A policy level MUST be a valid [Specification ID](../concepts/identifiers.md#specification-id). */
    String[] policyLevels() default {};

    /** List of countries that the Package resources are applicable to.  MUST be expressed as an array of country codes according to [IES ISO-3166 ALPHA-2](https://en.wikipedia.org/wiki/ISO_3166-1_alpha-2).  `countries` that are assigned to a `Package` are inherited to all of the ORD resources it contains. */
    String[] countries() default {};

    /** List of line of business tags. No special characters are allowed except `-`, `_`, `.`, `/` and ` `.  `lineOfBusiness` that are assigned to a `Package` are inherited to all of the ORD resources it contains. */
    String[] lineOfBusiness() default {};

    /** List of industry tags. No special characters are allowed except `-`, `_`, `.`, `/` and ` `.  `industry` that are assigned to a `Package` are inherited to all of the ORD resources it contains. */
    String[] industry() default {};

    /** Optional list of related EntityType Resources.  MUST be a valid reference to an [EntityType Resource](#entity-type) ORD ID. */
    String[] relatedEntityTypes() default {};

    /** Optional list of API Resources that expose the functionality of the agent. Typically using the A2A protocol, but other protocols are possible as well.  MUST be a valid reference to an [API Resource](#api-resource) ORD ID. */
    ExposedApiResourcesTarget[] exposedApiResources() default {};

    /** Optional list of integration dependencies that the agent relies on.  MUST be a valid reference to an [Integration Dependency](#integration-dependency) ORD ID. */
    String[] integrationDependencies() default {};

    /** Optional list of machine-readable definitions that describe the Agent itself, independently of its exposed API protocols. All entries MUST describe the same Agent; different types MAY provide complementary information.  The entry without a `purpose` value is the primary/default definition for its `type`, `mediaType`, and effective `visibility`; consumers that don't filter by `purpose` MUST fall back to it. There SHOULD be exactly one such default per `type`, `mediaType`, and effective `visibility` combination. The combination of `type`, `mediaType`, `purpose`, and effective `visibility` MUST be unique within the list.  A2A Agent Cards MUST be provided through the exposed API Resource's `resourceDefinitions`.  Changes to pre-delivered definitions MUST increment the Agent's `version`. Runtime customizations follow [Versioning and Lifecycle](../concepts/versioning-and-lifecycle.md#the-version-field). */
    AgentDefinition[] definitions() default {};

    /** Generic Links with arbitrary meaning and content. */
    Link[] links() default {};

    /** List of free text style tags. No special characters are allowed except `-`, `_`, `.`, `/` and ` `.  Tags that are assigned to a `Package` are inherited to all of the ORD resources it contains. */
    String[] tags() default {};

    /**  */
    Labels labels() default @Labels;

    /**  */
    DocumentationLabels documentationLabels() default @DocumentationLabels;
  }

  @Target(ElementType.TYPE)
  @Retention(RetentionPolicy.RUNTIME)
  @interface AgentDefinition {

    String[] requiredFields() default {"type", "mediaType", "url"};

    /** MUST be a valid [Specification ID](../concepts/identifiers.md#specification-id) identifying the Agent definition format. */
    String type() default "";

    /** The [Media Type](https://www.iana.org/assignments/media-types/media-types.xhtml) of the definition serialization format. A consuming application can use this information to know which file format parser it needs to use. For example, for OpenAPI 3, it's valid to express the same definition in both YAML and JSON.  If no Media Type is registered for the referenced file, `text/plain` MAY be used for arbitrary plain-text and `application/octet-stream` for arbitrary binary data.  */
    String mediaType() default "";

    /** [URL reference](https://tools.ietf.org/html/rfc3986#section-4.1) (URL or relative reference) to the resource definition file.  It is RECOMMENDED to provide a relative URL. If relative, it is resolved against the ORD Document's root [`baseUrl`](#ord-document_baseurl) (the ORD provider base URL). */
    String url() default "";

    /** List of supported access strategies for retrieving metadata from the ORD provider. An ORD Consumer/ORD Aggregator MAY choose any of the strategies.  The access strategies only apply to the metadata access and not the actual API access. The actual access to the APIs for clients is described via Consumption Bundles.  If this property is not provided, the definition URL will be available through the same access strategy as this ORD document. It is RECOMMENDED anyway that the attached metadata definitions are available with the same access strategies, to simplify the aggregator crawling process. */
    AccessStrategy[] accessStrategies() default {};

    /** The visibility states who is allowed to "see" and access the resource definition, in case it differs from the resource visibility.  If not given, the resource definition has the same visibility as the resource it describes. The visibility of a resource definition MUST be lower (more restrictive) than the visibility of the resource it describes. E.g. a public resource can have metadata definitions that are internal only. An internal resource can't declare to have a public metadata definition.  This makes it also possible to provide both a public and an internal metadata description of the resource, in case that some metadata must only be made accessible to internal consumers. */
    String visibility() default "";

    /** Marks a resource definition as a *complementary* variant of the resource's default definition, for example an overlay, an AI-enriched variant, or an agent-security-permissions view. All entries in the definitions list, with or without `purpose`, MUST describe the same underlying resource; see the list property for the full modelling rules.  Together with `type` (or `customType`), `mediaType`, and `visibility`, `purpose` forms the uniqueness key for entries in the definitions list.  MUST be a valid [Concept ID](../concepts/identifiers.md#concept-id). The `ord:` namespace is reserved for values standardized by the ORD specification itself; custom values MUST use a vendor- or product-specific namespace prefix (e.g. `foo.bar:my-purpose`). */
    String purpose() default "";
  }

  @Target(ElementType.TYPE)
  @Retention(RetentionPolicy.RUNTIME)
  @interface Overlay {
    DocumentReference partOfDocument() default @DocumentReference(name = "ord-document");

    String[] requiredFields() default {"ordId", "version", "releaseStatus", "visibility", "targets"};

    /** The ORD ID is a stable, globally unique ID for ORD resources or taxonomy.  It MUST be a valid [ORD ID](../concepts/identifiers.md#ord-id) of the appropriate ORD type. */
    String ordId() default "";

    /** Human-readable title.  MUST NOT exceed 255 chars. MUST NOT contain line breaks. */
    String title() default "";

    /** Full description, notated in [CommonMark](https://spec.commonmark.org/) (Markdown).  The description SHOULD not be excessive in length and is not meant to provide full documentation. Detailed documentation SHOULD be attached as (typed) links. */
    String description() default "";

    /** The complete [SemVer](https://semver.org/) version string.  It MUST follow the [Semantic Versioning 2.0.0](https://semver.org/) standard. It SHOULD be changed if the ORD information or referenced resource definitions changed. It SHOULD express minor and patch changes that don't lead to incompatible changes.  When the `version` major version changes, the [ORD ID](../concepts/identifiers.md#ord-id) `<majorVersion>` fragment SHOULD be updated to be identical. If a resource definition file also contains a version number (e.g. [OpenAPI `info.version`](https://spec.openapis.org/oas/v3.1.1.html#info-object)), it SHOULD match the resource `version` whenever possible. If the native version does not follow SemVer, it MUST be converted to valid SemVer for ORD, preserving its ordering and compatibility semantics as closely as possible.  If the resource has been extended by the user, the change MUST be indicated via `lastUpdate`. The `version` MUST not be bumped for changes in extensions.  The general [Version and Lifecycle](../concepts/versioning-and-lifecycle.md) flow MUST be followed.  Note: A change is only relevant for a version increment, if it affects the ORD resource or ORD taxonomy directly. For example: If a resource within a `Package` changes, but the Package itself did not, the Package version does not need to be incremented. */
    String version() default "";

    /** Optional, but RECOMMENDED indicator when (date-time) the last change to the resource (including its definitions) happened.  The date format MUST comply with [RFC 3339, section 5.6](https://tools.ietf.org/html/rfc3339#section-5.6).  When retrieved from an ORD aggregator, `lastUpdate` will be reliable there and reflect either the provider based update time or the aggregator processing time. Therefore consumers MAY rely on it to detect changes to the metadata and the attached resource definition files.  If the resource has attached definitions, either the `version` or `lastUpdate` property MUST be defined and updated to let the ORD aggregator know that they need to be fetched again.  Together with `perspectives`, this property SHOULD be used to optimize the metadata crawling process of the ORD aggregators. */
    String lastUpdate() default "";

    /** Defines metadata access control - which categories of consumers are allowed to discover and access the resource and its metadata.  This controls who can see that the resource exists and retrieve its metadata level information. It does NOT control runtime access to the resource itself - that is managed separately through authentication and authorization mechanisms.  Use this to prevent exposing internal implementation details to inappropriate consumer audiences. */
    String visibility() default "";

    /** Optional purpose of the resource definition produced by applying this overlay. This describes the output; `targets[].resourceDefinition.purpose` selects the input. If omitted, the output definition has no purpose. */
    String purpose() default "";

    /** Defines the maturity level and stability commitment for the resource's API contract (interface, behavior, data models).  This indicates whether the resource may undergo backward-incompatible changes. It helps consumers understand the risk of depending on the resource and whether it's suitable for production use.  Note: This is independent of `visibility` and does not imply availability guarantees or SLAs - it concerns only the API contract stability.  See [Lifecycle](../concepts/versioning-and-lifecycle.md#lifecycle) and [Compatibility](../concepts/versioning-and-lifecycle.md#compatibility) for more details. */
    String releaseStatus() default "";

    /** Required explicit selection of the input resource definition patched by the referenced overlay files. MUST contain exactly one target so consumers can resolve the input from the ORD Document. If an overlay file also provides target metadata, it MUST identify the same input. */
    OverlayResourceTarget[] targets() default {};

    /** Optional legacy list of API Resources whose definition files this overlay patches. Consumers use the required `targets` entry for input-definition selection. Existing related-resource lists remain valid but do not replace that selection. Use `relationType: ord:patches` to express the patching relationship. */
    RelatedApiResource[] relatedApiResources() default {};

    /** Optional legacy list of Event Resources whose definition files this overlay patches. Consumers use the required `targets` entry for input-definition selection. Existing related-resource lists remain valid but do not replace that selection. Use `relationType: ord:patches` to express the patching relationship. */
    RelatedEventResource[] relatedEventResources() default {};

    /** List of overlay definition files referenced by this ORD Overlay Resource. Each entry points to an overlay document that contains the actual patches. */
    OverlayDefinition[] definitions() default {};

    /** List of free text style tags. No special characters are allowed except `-`, `_`, `.`, `/` and ` `.  Tags that are assigned to a `Package` are inherited to all of the ORD resources it contains. */
    String[] tags() default {};

    /**  */
    Labels labels() default @Labels;
  }

  @Target(ElementType.TYPE)
  @Retention(RetentionPolicy.RUNTIME)
  @interface OverlayDefinition {

    String[] requiredFields() default {"type", "mediaType", "url"};

    /** Type of the overlay definition */
    String type() default "";

    /** The [Media Type](https://www.iana.org/assignments/media-types/media-types.xhtml) of the definition serialization format. A consuming application can use this information to know which file format parser it needs to use. For example, for OpenAPI 3, it's valid to express the same definition in both YAML and JSON.  If no Media Type is registered for the referenced file, `text/plain` MAY be used for arbitrary plain-text and `application/octet-stream` for arbitrary binary data.  */
    String mediaType() default "";

    /** [URL reference](https://tools.ietf.org/html/rfc3986#section-4.1) (URL or relative reference) to the resource definition file.  It is RECOMMENDED to provide a relative URL. If relative, it is resolved against the ORD Document's root [`baseUrl`](#ord-document_baseurl) (the ORD provider base URL). */
    String url() default "";

    /** List of supported access strategies for retrieving metadata from the ORD provider. An ORD Consumer/ORD Aggregator MAY choose any of the strategies.  The access strategies only apply to the metadata access and not the actual API access. The actual access to the APIs for clients is described via Consumption Bundles.  If this property is not provided, the definition URL will be available through the same access strategy as this ORD document. It is RECOMMENDED anyway that the attached metadata definitions are available with the same access strategies, to simplify the aggregator crawling process. */
    AccessStrategy[] accessStrategies() default {};

    /** The visibility states who is allowed to "see" and access the resource definition, in case it differs from the resource visibility.  If not given, the resource definition has the same visibility as the resource it describes. The visibility of a resource definition MUST be lower (more restrictive) than the visibility of the resource it describes. E.g. a public resource can have metadata definitions that are internal only. An internal resource can't declare to have a public metadata definition.  This makes it also possible to provide both a public and an internal metadata description of the resource, in case that some metadata must only be made accessible to internal consumers. */
    String visibility() default "";
  }

  @Target(ElementType.TYPE)
  @Retention(RetentionPolicy.RUNTIME)
  @interface OverlayResourceTarget {

    String[] requiredFields() default {"ordId", "resourceDefinition"};

    /** ORD ID of the resource whose definition is patched. */
    String ordId() default "";

    /**  */
    OverlayTargetResourceDefinition resourceDefinition() default @OverlayTargetResourceDefinition;
  }

  @Target(ElementType.TYPE)
  @Retention(RetentionPolicy.RUNTIME)
  @interface OverlayTargetResourceDefinition {

    String[] requiredFields() default {"type", "mediaType", "visibility"};

    /** Type of the input resource definition, using its resource-definition type vocabulary. */
    String type() default "";

    /** The [Media Type](https://www.iana.org/assignments/media-types/media-types.xhtml) of the definition serialization format. A consuming application can use this information to know which file format parser it needs to use. For example, for OpenAPI 3, it's valid to express the same definition in both YAML and JSON.  If no Media Type is registered for the referenced file, `text/plain` MAY be used for arbitrary plain-text and `application/octet-stream` for arbitrary binary data.  */
    String mediaType() default "";

    /** Required effective visibility of the input definition, including inheritance from its resource. MUST be provided explicitly; there is no default visibility for target selection. */
    String visibility() default "";

    /** Optional purpose of the input definition; omit to select a definition without a purpose. */
    String purpose() default "";
  }

  @Target(ElementType.TYPE)
  @Retention(RetentionPolicy.RUNTIME)
  @interface Product {
    DocumentReference partOfDocument() default @DocumentReference(name = "ord-document");

    String[] requiredFields() default {"ordId", "title", "shortDescription", "vendor"};

    /** The ORD ID is a stable, globally unique ID for ORD resources or taxonomy.  It MUST be a valid [ORD ID](../concepts/identifiers.md#ord-id) of the appropriate ORD type. */
    String ordId() default "";

    /** Correlation IDs can be used to create a reference to related data in other repositories (especially to the system of record).  They express an "identity" / "equals" / "mappable" relationship to the target ID.  If a "part of" relationship needs to be expressed, use the `partOfGroups` assignment instead.  MUST be a valid [Correlation ID](../concepts/identifiers.md#correlation-id). */
    String[] correlationIds() default {};

    /** Human-readable title.  MUST NOT exceed 255 chars. MUST NOT contain line breaks. */
    String title() default "";

    /** Plain text short description.  MUST NOT exceed 255 chars. MUST NOT contain line breaks. */
    String shortDescription() default "";

    /** Full description, notated in [CommonMark](https://spec.commonmark.org/) (Markdown).  The description SHOULD not be excessive in length and is not meant to provide full documentation. Detailed documentation SHOULD be attached as (typed) links. */
    String description() default "";

    /** Vendor / organization that is responsible for the Product.  MUST be a valid reference to a [Vendor](#vendor) ORD ID. */
    String vendor() default "";

    /** Optional product parent ORD ID, if a hierarchical product structure needs to be expressed.  MUST be a valid reference to a [Product](#product) ORD ID. */
    String parent() default "";

    /** List of free text style tags. No special characters are allowed except `-`, `_`, `.`, `/` and ` `.  Tags that are assigned to a `Package` are inherited to all of the ORD resources it contains. */
    String[] tags() default {};

    /**  */
    Labels labels() default @Labels;

    /**  */
    DocumentationLabels documentationLabels() default @DocumentationLabels;
  }

  @Target(ElementType.TYPE)
  @Retention(RetentionPolicy.RUNTIME)
  @interface Capability {
    DocumentReference partOfDocument() default @DocumentReference(name = "ord-document");

    String[] requiredFields() default {
      "ordId", "type", "title", "version", "releaseStatus", "visibility", "partOfPackage"
    };

    /** The ORD ID is a stable, globally unique ID for ORD resources or taxonomy.  It MUST be a valid [ORD ID](../concepts/identifiers.md#ord-id) of the appropriate ORD type. */
    String ordId() default "";

    /** The locally unique ID under which this resource can be looked up / resolved in the described system itself. Unlike the ORD ID it's not globally unique, but it may be useful to document the original ID / technical name.  It MAY also be used as the `<resourceName>` fragment in the ORD ID, IF it can fulfill the charset and length limitations within the ORD ID. But since this is not always possible, no assumptions MUST be made about the local ID being the same as the `<resourceName>` fragment in the ORD ID.  The local ID is defined by the described system. It MUST NOT contain line breaks or exceed 4096 characters. */
    String localId() default "";

    /** Correlation IDs can be used to create a reference to related data in other repositories (especially to the system of record).  They express an "identity" / "equals" / "mappable" relationship to the target ID.  If a "part of" relationship needs to be expressed, use the `partOfGroups` assignment instead.  MUST be a valid [Correlation ID](../concepts/identifiers.md#correlation-id). */
    String[] correlationIds() default {};

    /** Type of the Capability */
    String type() default "";

    /** If the fixed `type` enum values need to be extended, an arbitrary `customType` can be provided.  MUST be a valid [Specification ID](../concepts/identifiers.md#specification-id).  MUST only be provided if `type` is set to `custom`. */
    String customType() default "";

    /** Human-readable title.  MUST NOT exceed 255 chars. MUST NOT contain line breaks. */
    String title() default "";

    /** Plain text short description.  MUST NOT exceed 255 chars. MUST NOT contain line breaks. */
    String shortDescription() default "";

    /** Full description, notated in [CommonMark](https://spec.commonmark.org/) (Markdown).  The description SHOULD not be excessive in length and is not meant to provide full documentation. Detailed documentation SHOULD be attached as (typed) links. */
    String description() default "";

    /** Hint for AI consumers (LLMs, agent orchestrators) on how to use or interpret this resource. Intentionally separate from human-facing `description` so both can evolve independently. SHOULD be written in [CommonMark](https://spec.commonmark.org/) (Markdown).  For guidance and best practices, see [AI Agents and Protocols](../concepts/ai-agents-and-protocols#ai-hints-on-ord-resources). */
    String aiHint() default "";

    /** Defines which Package the resource is part of.  MUST be a valid reference to a [Package](#package) ORD ID.  Every resource MUST be part of one package. */
    String partOfPackage() default "";

    /** Defines which groups the resource is assigned to.  The property is optional, but if given the value MUST be an array of valid Group IDs.  Groups are a lightweight custom taxonomy concept. They express a "part of" relationship to the chosen group concept. If an "identity / equals" relationship needs to be expressed, use the `correlationIds` instead.  All resources that share the same group ID assignment are effectively grouped together.  **Visibility:** Groups and Group Types may carry a `visibility`. Aggregators and consumers MUST NOT expose group assignments to audiences whose access level exceeds the referenced Group's (or Group Type's) visibility. See [Visibility of Groups and Group Types](../concepts/grouping-and-bundling#visibility-of-groups-and-group-types). */
    String[] partOfGroups() default {};

    /** List of products this package and its resources are a part of.  MUST be a valid reference to a [Product](#product) ORD ID.  `partOfProducts` assigned to a `Package` are inherited by all ORD resources it contains. Resource-level `partOfProducts` assignments MUST be merged with the inherited Package assignments without duplicates.  Every ORD resource SHOULD be assigned to at least one product, either directly or inherited from its package. Setting `partOfProducts` on the package is the preferred approach, as it propagates automatically to all contained resources. */
    String[] partOfProducts() default {};

    /** The complete [SemVer](https://semver.org/) version string.  It MUST follow the [Semantic Versioning 2.0.0](https://semver.org/) standard. It SHOULD be changed if the ORD information or referenced resource definitions changed. It SHOULD express minor and patch changes that don't lead to incompatible changes.  When the `version` major version changes, the [ORD ID](../concepts/identifiers.md#ord-id) `<majorVersion>` fragment SHOULD be updated to be identical. If a resource definition file also contains a version number (e.g. [OpenAPI `info.version`](https://spec.openapis.org/oas/v3.1.1.html#info-object)), it SHOULD match the resource `version` whenever possible. If the native version does not follow SemVer, it MUST be converted to valid SemVer for ORD, preserving its ordering and compatibility semantics as closely as possible.  If the resource has been extended by the user, the change MUST be indicated via `lastUpdate`. The `version` MUST not be bumped for changes in extensions.  The general [Version and Lifecycle](../concepts/versioning-and-lifecycle.md) flow MUST be followed.  Note: A change is only relevant for a version increment, if it affects the ORD resource or ORD taxonomy directly. For example: If a resource within a `Package` changes, but the Package itself did not, the Package version does not need to be incremented. */
    String version() default "";

    /** Optional, but RECOMMENDED indicator when (date-time) the last change to the resource (including its definitions) happened.  The date format MUST comply with [RFC 3339, section 5.6](https://tools.ietf.org/html/rfc3339#section-5.6).  When retrieved from an ORD aggregator, `lastUpdate` will be reliable there and reflect either the provider based update time or the aggregator processing time. Therefore consumers MAY rely on it to detect changes to the metadata and the attached resource definition files.  If the resource has attached definitions, either the `version` or `lastUpdate` property MUST be defined and updated to let the ORD aggregator know that they need to be fetched again.  Together with `perspectives`, this property SHOULD be used to optimize the metadata crawling process of the ORD aggregators. */
    String lastUpdate() default "";

    /** Defines metadata access control - which categories of consumers are allowed to discover and access the resource and its metadata.  This controls who can see that the resource exists and retrieve its metadata level information. It does NOT control runtime access to the resource itself - that is managed separately through authentication and authorization mechanisms.  Use this to prevent exposing internal implementation details to inappropriate consumer audiences. */
    String visibility() default "";

    /** Defines the maturity level and stability commitment for the resource's API contract (interface, behavior, data models).  This indicates whether the resource may undergo backward-incompatible changes. It helps consumers understand the risk of depending on the resource and whether it's suitable for production use.  Note: This is independent of `visibility` and does not imply availability guarantees or SLAs - it concerns only the API contract stability.  See [Lifecycle](../concepts/versioning-and-lifecycle.md#lifecycle) and [Compatibility](../concepts/versioning-and-lifecycle.md#compatibility) for more details. */
    String releaseStatus() default "";

    /** Indicates that this resource is currently not available for consumption at runtime, but could be configured to be so. This can happen either because it has not been setup for use or disabled by an admin / user.  If the resource is not available in principle for a particular system instance, e.g. due to lack of entitlement, it MUST not be described in the system-instance-aware perspective.  This property can only reflect the knowledge of the described system instance itself. Outside factors for availability can't need to be considered (e.g. network connectivity, middlewares).  A disabled resource MAY skip describing its resource definitions.  */
    boolean disabled() default false;

    /** The resource has been introduced in the given [system version](../index.md#system-version). This implies that the resource is only available if the system instance is of at least that system version.  It MUST follow the [Semantic Versioning 2.0.0](https://semver.org/) standard. */
    String minSystemVersion() default "";

    /** Contains typically the organization that is responsible in the sense of RACI matrix for this ORD resource. This includes support and feature requests. It is maintained as correlation id to for example support components. */
    String responsible() default "";

    /** The deprecation date defines when the resource has been set as deprecated. This is not to be confused with the `sunsetDate` which defines when the resource will be actually sunset, aka. decommissioned / removed / archived.  The date format MUST comply with [RFC 3339, section 5.6](https://tools.ietf.org/html/rfc3339#section-5.6). */
    String deprecationDate() default "";

    /** The sunset date defines when the resource is scheduled to be decommissioned / removed / archived.  If the `releaseStatus` is set to `deprecated`, the `sunsetDate` SHOULD be provided (if already known). Once the sunset date is known and ready to be communicated externally, it MUST be provided here.  The date format MUST comply with [RFC 3339, section 5.6](https://tools.ietf.org/html/rfc3339#section-5.6). */
    String sunsetDate() default "";

    /** The successor resource(s).  MUST be a valid reference to an ORD ID.  If the `releaseStatus` is set to `deprecated`, `successors` MUST be provided if one exists. If `successors` is given, the described resource SHOULD set its `releaseStatus` to `deprecated`. */
    String[] successors() default {};

    /** Contains changelog entries that summarize changes with special regards to version and releaseStatus */
    ChangelogEntry[] changelogEntries() default {};

    /** Optional list of related EntityType Resources. MUST be a valid reference to an [EntityType Resource](#entity-type) ORD ID. */
    String[] relatedEntityTypes() default {};

    /** Optional list of related API Resources.  Use this to indicate which APIs implement, expose, or are otherwise related to this entity. */
    RelatedApiResource[] relatedApiResources() default {};

    /** Optional list of related Event Resources.  Use this to indicate which events are emitted, consumed, or otherwise related to this entity. */
    RelatedEventResource[] relatedEventResources() default {};

    /** Optional list of related Capabilities.  Use this to indicate dependencies, extensions, or other relationships between capabilities. */
    RelatedCapability[] relatedCapabilities() default {};

    /** Optional list of integration dependencies that the capability relies on.  This is particularly useful for capabilities of type `agent-skill` or `agent-plugin`, which may require access to API Resources, Event Resources, or other Capabilities to function. The mechanism is the same as for [Agents](#agent), and the direct analogue of `inputPorts` on [Data Products](#data-product): the artifact itself declares what it needs to run. Runtime-specific connector configuration, credentials, guardrails, provisioning, and activation behavior remain outside this definition.  MUST be a valid reference to an [Integration Dependency](#integration-dependency) ORD ID. */
    String[] integrationDependencies() default {};

    /** List of available machine-readable definitions, which describe the resource in detail. See also [Resource Definitions](../index.md#resource-definitions) for more context.  Every entry MUST describe the *same* underlying resource. Allowed variations are alternative representations and complementary artifacts. Each entry's role MUST be identified by its `type` and, if the type alone is not sufficient, by its `purpose` (e.g. overlays, AI-enriched variants, agent-security-permissions views). This list MUST NOT be used to bundle multiple distinct resources under a single ORD resource. Model those as separate ORD resources instead.  The entry without a `purpose` value is the primary/default definition for its `(type, mediaType, visibility)`; consumers that don't filter by `purpose` MUST fall back to it. There SHOULD be exactly one such default per `(type, mediaType, visibility)` combination.  The combination of `type` (or `customType` for `type: "custom"`), `mediaType`, `purpose`, and `visibility` MUST be unique within the list.  It is RECOMMENDED to provide the definitions as they enable machine-readable use cases. If the definitions are added or changed, the `version` MUST be incremented. An ORD aggregator MAY only (re)fetch the definitions again when the `version` was incremented. */
    CapabilityDefinition[] definitions() default {};

    /** Generic Links with arbitrary meaning and content. */
    Link[] links() default {};

    /**  */
    Extensible extensible() default @Extensible;

    /** List of countries that the Package resources are applicable to.  MUST be expressed as an array of country codes according to [IES ISO-3166 ALPHA-2](https://en.wikipedia.org/wiki/ISO_3166-1_alpha-2).  `countries` that are assigned to a `Package` are inherited to all of the ORD resources it contains. */
    String[] countries() default {};

    /** List of line of business tags. No special characters are allowed except `-`, `_`, `.`, `/` and ` `.  `lineOfBusiness` that are assigned to a `Package` are inherited to all of the ORD resources it contains. */
    String[] lineOfBusiness() default {};

    /** List of industry tags. No special characters are allowed except `-`, `_`, `.`, `/` and ` `.  `industry` that are assigned to a `Package` are inherited to all of the ORD resources it contains. */
    String[] industry() default {};

    /** List of free text style tags. No special characters are allowed except `-`, `_`, `.`, `/` and ` `.  Tags that are assigned to a `Package` are inherited to all of the ORD resources it contains. */
    String[] tags() default {};

    /**  */
    Labels labels() default @Labels;

    /**  */
    DocumentationLabels documentationLabels() default @DocumentationLabels;

    /** A list of [policy levels](../../spec-extensions/policy-levels/) that the described resources need to be compliant with. For each chosen policy level, additional expectations and validations rules will be applied.  Policy levels can be defined on ORD Document level, but also be overwritten on an individual package or resource level.  A policy level MUST be a valid [Specification ID](../concepts/identifiers.md#specification-id). */
    String[] policyLevels() default {};

    /** Defines whether this ORD resource is **system-instance-aware**. This is the case when the referenced resource definitions are potentially different between **system instances**.  If this behavior applies, `systemInstanceAware` MUST be set to true. An ORD aggregator MUST then fetch the referenced resource definitions for _each_ **system instance** individually.  This concept is now **deprecated** in favor of the more explicit `perspective` attribute. All resources that are system-instance-aware should ideally be put into a dedicated ORD document with `perspective`: `system-instance`.  For more details, see [perspectives concept page](../concepts/perspectives.md) or the [specification section](../index.md#perspectives). */
    boolean systemInstanceAware() default false;
  }

  @Target(ElementType.TYPE)
  @Retention(RetentionPolicy.RUNTIME)
  @interface CapabilityDefinition {

    String[] requiredFields() default {"type", "mediaType", "url"};

    /** Type of the capability resource definition */
    String type() default "";

    /** If the fixed `type` enum values need to be extended, an arbitrary `customType` can be provided.  MUST be a valid [Specification ID](../concepts/identifiers.md#specification-id).  MUST only be provided if `type` is set to `custom`. */
    String customType() default "";

    /** The [Media Type](https://www.iana.org/assignments/media-types/media-types.xhtml) of the definition serialization format. A consuming application can use this information to know which file format parser it needs to use. The same definition can be published in several serializations, with one definition entry per `mediaType`.  The `mediaType` MUST match the definition `type`: `rdf-v1.1`, `rdfs-v1.1`, `owl-v2`, and `shacl-v1.0` MUST use an RDF 1.1 serialization, which SHOULD be `text/turtle`, `application/ld+json`, or `application/rdf+xml`. `linkml` and `ossie-ontology` MUST use `application/yaml` or `application/json`. `sap-csn-interop-effective-v1` and `sap.mdo:mdi-capability-definition:v1` MUST use `application/json`. `arazzo-v1` MUST use `application/json` or `application/yaml`. `agent-skill-zip` and `agent-plugin-zip` MUST use `application/zip`.  If no Media Type is registered for the referenced file, `text/plain` MAY be used for arbitrary plain-text and `application/octet-stream` for arbitrary binary data.  */
    String mediaType() default "";

    /** [URL reference](https://tools.ietf.org/html/rfc3986#section-4.1) (URL or relative reference) to the resource definition file.  It is RECOMMENDED to provide a relative URL. If relative, it is resolved against the ORD Document's root [`baseUrl`](#ord-document_baseurl) (the ORD provider base URL). */
    String url() default "";

    /** List of supported access strategies for retrieving metadata from the ORD provider. An ORD Consumer/ORD Aggregator MAY choose any of the strategies.  The access strategies only apply to the metadata access and not the actual API access. The actual access to the APIs for clients is described via Consumption Bundles.  If this property is not provided, the definition URL will be available through the same access strategy as this ORD document. It is RECOMMENDED anyway that the attached metadata definitions are available with the same access strategies, to simplify the aggregator crawling process. */
    AccessStrategy[] accessStrategies() default {};

    /** The visibility states who is allowed to "see" and access the resource definition, in case it differs from the resource visibility.  If not given, the resource definition has the same visibility as the resource it describes. The visibility of a resource definition MUST be lower (more restrictive) than the visibility of the resource it describes. E.g. a public resource can have metadata definitions that are internal only. An internal resource can't declare to have a public metadata definition.  This makes it also possible to provide both a public and an internal metadata description of the resource, in case that some metadata must only be made accessible to internal consumers. */
    String visibility() default "";

    /** Marks a resource definition as a *complementary* variant of the resource's default definition, for example an overlay, an AI-enriched variant, or an agent-security-permissions view. All entries in the definitions list, with or without `purpose`, MUST describe the same underlying resource; see the list property for the full modelling rules.  Together with `type` (or `customType`), `mediaType`, and `visibility`, `purpose` forms the uniqueness key for entries in the definitions list.  MUST be a valid [Concept ID](../concepts/identifiers.md#concept-id). The `ord:` namespace is reserved for values standardized by the ORD specification itself; custom values MUST use a vendor- or product-specific namespace prefix (e.g. `foo.bar:my-purpose`). */
    String purpose() default "";
  }

  @Target(ElementType.TYPE)
  @Retention(RetentionPolicy.RUNTIME)
  @interface IntegrationDependency {
    DocumentReference partOfDocument() default @DocumentReference(name = "ord-document");

    String[] requiredFields() default {
      "ordId", "title", "version", "releaseStatus", "visibility", "partOfPackage", "mandatory"
    };

    /** The ORD ID is a stable, globally unique ID for ORD resources or taxonomy.  It MUST be a valid [ORD ID](../concepts/identifiers.md#ord-id) of the appropriate ORD type. */
    String ordId() default "";

    /** The locally unique ID under which this resource can be looked up / resolved in the described system itself. Unlike the ORD ID it's not globally unique, but it may be useful to document the original ID / technical name.  It MAY also be used as the `<resourceName>` fragment in the ORD ID, IF it can fulfill the charset and length limitations within the ORD ID. But since this is not always possible, no assumptions MUST be made about the local ID being the same as the `<resourceName>` fragment in the ORD ID.  The local ID is defined by the described system. It MUST NOT contain line breaks or exceed 4096 characters. */
    String localId() default "";

    /** Correlation IDs can be used to create a reference to related data in other repositories (especially to the system of record).  They express an "identity" / "equals" / "mappable" relationship to the target ID.  If a "part of" relationship needs to be expressed, use the `partOfGroups` assignment instead.  MUST be a valid [Correlation ID](../concepts/identifiers.md#correlation-id). */
    String[] correlationIds() default {};

    /** Human-readable title.  MUST NOT exceed 255 chars. MUST NOT contain line breaks. */
    String title() default "";

    /** Plain text short description.  MUST NOT exceed 255 chars. MUST NOT contain line breaks. */
    String shortDescription() default "";

    /** Full description, notated in [CommonMark](https://spec.commonmark.org/) (Markdown).  The description SHOULD not be excessive in length and is not meant to provide full documentation. Detailed documentation SHOULD be attached as (typed) links. */
    String description() default "";

    /** Defines which Package the resource is part of.  MUST be a valid reference to a [Package](#package) ORD ID.  Every resource MUST be part of one package. */
    String partOfPackage() default "";

    /** Defines which groups the resource is assigned to.  The property is optional, but if given the value MUST be an array of valid Group IDs.  Groups are a lightweight custom taxonomy concept. They express a "part of" relationship to the chosen group concept. If an "identity / equals" relationship needs to be expressed, use the `correlationIds` instead.  All resources that share the same group ID assignment are effectively grouped together.  **Visibility:** Groups and Group Types may carry a `visibility`. Aggregators and consumers MUST NOT expose group assignments to audiences whose access level exceeds the referenced Group's (or Group Type's) visibility. See [Visibility of Groups and Group Types](../concepts/grouping-and-bundling#visibility-of-groups-and-group-types). */
    String[] partOfGroups() default {};

    /** The complete [SemVer](https://semver.org/) version string.  It MUST follow the [Semantic Versioning 2.0.0](https://semver.org/) standard. It SHOULD be changed if the ORD information or referenced resource definitions changed. It SHOULD express minor and patch changes that don't lead to incompatible changes.  When the `version` major version changes, the [ORD ID](../concepts/identifiers.md#ord-id) `<majorVersion>` fragment SHOULD be updated to be identical. If a resource definition file also contains a version number (e.g. [OpenAPI `info.version`](https://spec.openapis.org/oas/v3.1.1.html#info-object)), it SHOULD match the resource `version` whenever possible. If the native version does not follow SemVer, it MUST be converted to valid SemVer for ORD, preserving its ordering and compatibility semantics as closely as possible.  If the resource has been extended by the user, the change MUST be indicated via `lastUpdate`. The `version` MUST not be bumped for changes in extensions.  The general [Version and Lifecycle](../concepts/versioning-and-lifecycle.md) flow MUST be followed.  Note: A change is only relevant for a version increment, if it affects the ORD resource or ORD taxonomy directly. For example: If a resource within a `Package` changes, but the Package itself did not, the Package version does not need to be incremented. */
    String version() default "";

    /** Optional, but RECOMMENDED indicator when (date-time) the last change to the resource (including its definitions) happened.  The date format MUST comply with [RFC 3339, section 5.6](https://tools.ietf.org/html/rfc3339#section-5.6).  When retrieved from an ORD aggregator, `lastUpdate` will be reliable there and reflect either the provider based update time or the aggregator processing time. Therefore consumers MAY rely on it to detect changes to the metadata and the attached resource definition files.  If the resource has attached definitions, either the `version` or `lastUpdate` property MUST be defined and updated to let the ORD aggregator know that they need to be fetched again.  Together with `perspectives`, this property SHOULD be used to optimize the metadata crawling process of the ORD aggregators. */
    String lastUpdate() default "";

    /** Defines metadata access control - which categories of consumers are allowed to discover and access the resource and its metadata.  This controls who can see that the resource exists and retrieve its metadata level information. It does NOT control runtime access to the resource itself - that is managed separately through authentication and authorization mechanisms.  Use this to prevent exposing internal implementation details to inappropriate consumer audiences. */
    String visibility() default "";

    /** Defines the maturity level and stability commitment for the resource's API contract (interface, behavior, data models).  This indicates whether the resource may undergo backward-incompatible changes. It helps consumers understand the risk of depending on the resource and whether it's suitable for production use.  Note: This is independent of `visibility` and does not imply availability guarantees or SLAs - it concerns only the API contract stability.  See [Lifecycle](../concepts/versioning-and-lifecycle.md#lifecycle) and [Compatibility](../concepts/versioning-and-lifecycle.md#compatibility) for more details. */
    String releaseStatus() default "";

    /** The sunset date defines when the resource is scheduled to be decommissioned / removed / archived.  If the `releaseStatus` is set to `deprecated`, the `sunsetDate` SHOULD be provided (if already known). Once the sunset date is known and ready to be communicated externally, it MUST be provided here.  The date format MUST comply with [RFC 3339, section 5.6](https://tools.ietf.org/html/rfc3339#section-5.6). */
    String sunsetDate() default "";

    /** The successor resource(s).  MUST be a valid reference to an ORD ID.  If the `releaseStatus` is set to `deprecated`, `successors` MUST be provided if one exists. If `successors` is given, the described resource SHOULD set its `releaseStatus` to `deprecated`. */
    String[] successors() default {};

    /** If true, the Integration Dependency is mandatory for the described system to function. */
    boolean mandatory() default false;

    /** List of integration aspects that make up the Integration Dependency.  Each mandatory aspect is a dedicated, constituent part that needs to be fulfilled (AND condition). System-type aspects can be combined with more detailed API-resource, event-resource or capability aspects. */
    IntegrationAspect[] aspects() default {};

    /** If an Integration Dependency conceptually belongs or related to another Integration Dependency, this can be indicated here. One situation would be where two systems each have an Integration Dependency to describe a two-sided integration from each side. */
    String[] relatedIntegrationDependencies() default {};

    /** Generic Links with arbitrary meaning and content. */
    Link[] links() default {};

    /** List of free text style tags. No special characters are allowed except `-`, `_`, `.`, `/` and ` `.  Tags that are assigned to a `Package` are inherited to all of the ORD resources it contains. */
    String[] tags() default {};

    /**  */
    Labels labels() default @Labels;

    /**  */
    DocumentationLabels documentationLabels() default @DocumentationLabels;
  }

  @Target(ElementType.TYPE)
  @Retention(RetentionPolicy.RUNTIME)
  @interface IntegrationAspect {

    String[] requiredFields() default {"mandatory"};

    /** Human-readable title.  MUST NOT exceed 255 chars. MUST NOT contain line breaks. */
    String title() default "";

    /** Full description, notated in [CommonMark](https://spec.commonmark.org/) (Markdown).  The description SHOULD not be excessive in length and is not meant to provide full documentation. Detailed documentation SHOULD be attached as (typed) links. */
    String description() default "";

    /** If true, the aspect is mandatory to realize the Integration Dependency it contains. */
    boolean mandatory() default false;

    /** If true, the references resources can be provided by multiple system instances. If not, only one integration target is supported. */
    boolean supportMultipleProviders() default false;

    /** List of API Resource Dependencies. */
    ApiResourceIntegrationAspect[] apiResources() default {};

    /** List of Event Resource Dependencies. */
    EventResourceIntegrationAspect[] eventResources() default {};

    /** List of Capability Dependencies. */
    CapabilityIntegrationAspect[] capabilities() default {};

    /** List of alternative system types that can fulfill this aspect without requiring a specific API resource, event resource or capability (OR condition).  Each entry identifies a [system type](../index.md#system-type) by its system namespace and can optionally require a minimum system version. Use separate aspects when multiple system types are required (AND condition). System-type aspects can be combined with more detailed resource or capability aspects in the same Integration Dependency. */
    SystemTypeIntegrationAspect[] systemTypes() default {};

    /**  */
    Labels labels() default @Labels;
  }

  @Target(ElementType.TYPE)
  @Retention(RetentionPolicy.RUNTIME)
  @interface ApiResourceIntegrationAspect {

    String[] requiredFields() default {"ordId"};

    /** The ORD ID is a stable, globally unique ID for ORD resources or taxonomy.  It MUST be a valid [ORD ID](../concepts/identifiers.md#ord-id) of the appropriate ORD type. */
    String ordId() default "";

    /** Minimum version of the references resource that the integration requires.  */
    String minVersion() default "";

    /** Narrows the dependency to only the listed API operations (or MCP tools) that are required to achieve the aspect.  If `subset` is not provided, the dependency implies that all operations of the referenced resource may be used. If `subset` is provided, only the listed operations are required — consumers MUST NOT assume that other operations are available or permitted.  For more details and examples, see [Integration Dependency](../concepts/integration-dependency). */
    ApiResourceIntegrationAspectSubset[] subset() default {};

    /**  */
    Labels labels() default @Labels;
  }

  @Target(ElementType.TYPE)
  @Retention(RetentionPolicy.RUNTIME)
  @interface EventResourceIntegrationAspect {

    String[] requiredFields() default {"ordId"};

    /** The ORD ID is a stable, globally unique ID for ORD resources or taxonomy.  It MUST be a valid [ORD ID](../concepts/identifiers.md#ord-id) of the appropriate ORD type. */
    String ordId() default "";

    /** Minimum version of the references resource that the integration requires.  */
    String minVersion() default "";

    /** List of individual events or messages that are sufficient to achieve the aspect. */
    EventResourceIntegrationAspectSubset[] subset() default {};

    /** In case that the event subscriptions are limited to known [system types](../index.md#system-type), they can be listed here as [system namespaces](../concepts/identifiers.md#system-namespace).  If given, only system types of the defined namespaces are supported as integration partners. If not given, there is no restriction which system type provides the events. */
    String[] systemTypeRestriction() default {};

    /**  */
    Labels labels() default @Labels;
  }

  @Target(ElementType.TYPE)
  @Retention(RetentionPolicy.RUNTIME)
  @interface EventResourceIntegrationAspectSubset {

    String[] requiredFields() default {"eventType"};

    /** The type ID of the individual event or message.  This MUST be an ID that is understood by the used protocol and resource definition format. E.g. for CloudEvents, the [type](https://github.com/cloudevents/spec/blob/v1.0.2/cloudevents/spec.md#type) can be used. */
    String eventType() default "";
  }

  @Target(ElementType.TYPE)
  @Retention(RetentionPolicy.RUNTIME)
  @interface ApiResourceIntegrationAspectSubset {

    String[] requiredFields() default {"operationId"};

    /** The ID of the individual API operation or tool.  This MUST be an ID that is understood by the used protocol and resource definition format. E.g. for OpenAPI this is the `operationId`, for MCP this is the tool `name`. */
    String operationId() default "";
  }

  @Target(ElementType.TYPE)
  @Retention(RetentionPolicy.RUNTIME)
  @interface CapabilityIntegrationAspect {

    String[] requiredFields() default {"ordId"};

    /** The ORD ID is a stable, globally unique ID for ORD resources or taxonomy.  It MUST be a valid [ORD ID](../concepts/identifiers.md#ord-id) of the appropriate ORD type. */
    String ordId() default "";

    /** Minimum version of the references resource that the integration requires.  */
    String minVersion() default "";

    /** List of skills within the referenced capability that are required.  This is primarily intended for bundling capabilities such as `agent-plugin`, which package multiple agent skills. If `subset` is not provided, the dependency implies the whole capability (e.g. the consumer installs the entire plugin). If `subset` is provided, only the listed skills are required, letting consumers load only the minimal surface area into the harness / context. */
    CapabilityIntegrationAspectSubset[] subset() default {};

    /**  */
    Labels labels() default @Labels;
  }

  @Target(ElementType.TYPE)
  @Retention(RetentionPolicy.RUNTIME)
  @interface SystemTypeIntegrationAspect {

    String[] requiredFields() default {"systemNamespace"};

    /** The [system namespace](../concepts/identifiers.md#system-namespace) that identifies the required system type. */
    String systemNamespace() default "";

    /** Minimum [system version](../index.md#system-version) that the integration requires. The target system version MUST be greater than or equal to this value according to Semantic Versioning precedence. */
    String minSystemVersion() default "";
  }

  @Target(ElementType.TYPE)
  @Retention(RetentionPolicy.RUNTIME)
  @interface CapabilityIntegrationAspectSubset {

    String[] requiredFields() default {"skillName"};

    /** The name of the individual skill within the referenced capability.  This MUST be a name that is understood within the referenced capability's definition (e.g. the skill `name` inside an `agent-plugin` bundle). Where the referenced capability uses the Agent Skills format, `skillName` MUST match the `name` field in the referenced skill's `SKILL.md` frontmatter. */
    String skillName() default "";
  }

  @Target(ElementType.TYPE)
  @Retention(RetentionPolicy.RUNTIME)
  @interface Vendor {
    DocumentReference partOfDocument() default @DocumentReference(name = "ord-document");

    String[] requiredFields() default {"ordId", "title"};

    /** The ORD ID is a stable, globally unique ID for ORD resources or taxonomy.  It MUST be a valid [ORD ID](../concepts/identifiers.md#ord-id) of the appropriate ORD type. */
    String ordId() default "";

    /** Optional list of top-level vendor namespaces for which this Vendor is responsible.  Each entry MUST be a valid [vendor namespace](../concepts/identifiers.md#vendor-namespace). When provided, the list MUST be non-empty and MUST NOT contain duplicate entries. When the Vendor ORD ID uses a vendor namespace, this list, if provided, MUST include that namespace. When the Vendor ORD ID uses an authority namespace, this list identifies the vendor namespaces independently of the authority namespace.  If this property is absent, an authority-registered Vendor makes no vendor namespace claim. The Vendor remains globally identified by its ORD ID and its ownership attribution is expressed through references from `Package.vendor` or `Product.vendor`. */
    String[] vendorNamespaces() default {};

    /** Human-readable title.  MUST NOT exceed 255 chars. MUST NOT contain line breaks. */
    String title() default "";

    /** Correlation IDs can be used to create a reference to related data in other repositories (especially to the system of record).  They express an "identity" / "equals" / "mappable" relationship to the target ID.  If a "part of" relationship needs to be expressed, use the `partOfGroups` assignment instead.  MUST be a valid [Correlation ID](../concepts/identifiers.md#correlation-id). */
    String[] correlationIds() default {};

    /** Optional list of partner vendors, referenced through their ORD ID.  MUST be a valid reference to a [Vendor](#vendor) ORD ID.  This property can be used to indicate partnership relations between vendors. */
    String[] partners() default {};

    /** List of free text style tags. No special characters are allowed except `-`, `_`, `.`, `/` and ` `.  Tags that are assigned to a `Package` are inherited to all of the ORD resources it contains. */
    String[] tags() default {};

    /**  */
    Labels labels() default @Labels;

    /**  */
    DocumentationLabels documentationLabels() default @DocumentationLabels;
  }

  @Target(ElementType.TYPE)
  @Retention(RetentionPolicy.RUNTIME)
  @interface ChangelogEntry {

    String[] requiredFields() default {"version", "releaseStatus", "date"};

    /** Full version number that corresponds to the `version` that is described by the changelog entry.  Ideally it follows the [Semantic Versioning 2.0.0](https://semver.org/) standard, but since it should reflect the actual version string / scheme used, this is not a mandatory requirement. */
    String version() default "";

    /** Defines the maturity level and stability commitment for the resource's API contract (interface, behavior, data models).  This indicates whether the resource may undergo backward-incompatible changes. It helps consumers understand the risk of depending on the resource and whether it's suitable for production use.  Note: This is independent of `visibility` and does not imply availability guarantees or SLAs - it concerns only the API contract stability.  See [Lifecycle](../concepts/versioning-and-lifecycle.md#lifecycle) and [Compatibility](../concepts/versioning-and-lifecycle.md#compatibility) for more details. */
    String releaseStatus() default "";

    /** Date of change, without time or timezone information.  The date format MUST comply with [RFC 3339, section 5.6](https://tools.ietf.org/html/rfc3339#section-5.6). */
    String date() default "";

    /** Full description, notated in [CommonMark](https://spec.commonmark.org/) (Markdown).  The description SHOULD not be excessive in length and is not meant to provide full documentation. Detailed documentation SHOULD be attached as (typed) links. */
    String description() default "";

    /** Optional [URL](https://tools.ietf.org/html/rfc3986) that links to a more detailed changelog entry.  The link target MUST be absolute and SHOULD be openly accessible. */
    String url() default "";
  }

  @Target(ElementType.TYPE)
  @Retention(RetentionPolicy.RUNTIME)
  @interface Link {

    String[] requiredFields() default {"title", "url"};

    /** Human readable title of the link.  MUST be unique within the collection of links provided. */
    String title() default "";

    /** [URL](https://tools.ietf.org/html/rfc3986) of the link.  The link target MUST be absolute and SHOULD be openly accessible. */
    String url() default "";

    /** Full description, notated in [CommonMark](https://spec.commonmark.org/) (Markdown). */
    String description() default "";
  }

  @Target(ElementType.TYPE)
  @Retention(RetentionPolicy.RUNTIME)
  @interface File {

    String[] requiredFields() default {"title", "url", "mediaType"};

    /** Human readable title of the file.  MUST be unique within the collection of files provided. */
    String title() default "";

    /** [URL](https://tools.ietf.org/html/rfc3986) of the link.  The file target MAY be relative or absolute. If a relative URL is given, it is resolved against the ORD Document's root [`baseUrl`](#ord-document_baseurl) (the ORD provider base URL). If an absolute URL is given, then it MUST be openly accessible. */
    String url() default "";

    /** Full description, notated in [CommonMark](https://spec.commonmark.org/) (Markdown).  The description SHOULD not be excessive in length and is not meant to provide full documentation. Detailed documentation SHOULD be attached as (typed) links. */
    String description() default "";

    /** The [Media Type](https://www.iana.org/assignments/media-types/media-types.xhtml) of the definition serialization format. A consuming application can use this information to know which file format parser it needs to use.  If no Media Type is registered for the referenced file, `text/plain` MAY be used for arbitrary plain-text and `application/octet-stream` for arbitrary binary data.  */
    String mediaType() default "";
  }

  @Target(ElementType.TYPE)
  @Retention(RetentionPolicy.RUNTIME)
  @interface PackageLink {

    String[] requiredFields() default {"type", "url"};

    /**  */
    String type() default "";

    /** If the fixed `type` enum values need to be extended, an arbitrary `customType` can be provided.  MUST be a valid [Specification ID](../concepts/identifiers.md#specification-id).  MUST only be provided if `type` is set to `custom`. */
    String customType() default "";

    /** [URL](https://tools.ietf.org/html/rfc3986) to the PackageLink.  The link target MUST be absolute and SHOULD be openly accessible. */
    String url() default "";
  }

  @Target(ElementType.TYPE)
  @Retention(RetentionPolicy.RUNTIME)
  @interface APIEventResourceLink {

    String[] requiredFields() default {"url", "type"};

    /** See also: [WADG0001 WebAPI type extension](https://webapi-discovery.github.io/rfcs/rfc0001.html) */
    String type() default "";

    /** If the fixed `type` enum values need to be extended, an arbitrary `customType` can be provided.  MUST be a valid [Specification ID](../concepts/identifiers.md#specification-id).  MUST only be provided if `type` is set to `custom`. */
    String customType() default "";

    /** [URL reference](https://tools.ietf.org/html/rfc3986#section-4.1) (URL or relative reference) to the API or Event Resource Link.  The link target SHOULD be absolute and SHOULD be openly accessible. If a relative link is given, it is resolved against the ORD Document's root [`baseUrl`](#ord-document_baseurl) (the ORD provider base URL). */
    String url() default "";
  }

  @Target(ElementType.TYPE)
  @Retention(RetentionPolicy.RUNTIME)
  @interface DataProductLink {

    String[] requiredFields() default {"url", "type"};

    /**  */
    String type() default "";

    /** If the fixed `type` enum values need to be extended, an arbitrary `customType` can be provided.  MUST be a valid [Specification ID](../concepts/identifiers.md#specification-id).  MUST only be provided if `type` is set to `custom`. */
    String customType() default "";

    /** [URL reference](https://tools.ietf.org/html/rfc3986#section-4.1) (URL or relative reference) to the Data Product Link.  The link target SHOULD be absolute and SHOULD be openly accessible. If a relative link is given, it is resolved against the ORD Document's root [`baseUrl`](#ord-document_baseurl) (the ORD provider base URL). */
    String url() default "";
  }

  @Target(ElementType.TYPE)
  @Retention(RetentionPolicy.RUNTIME)
  @interface SystemInstance {
    DocumentReference partOfDocument() default @DocumentReference(name = "ord-document");

    String[] requiredFields() default {};

    /** Optional [base URL](../index.md#base-url) of the **described system instance**.  Used to resolve relative [entry point](../index.md#described-system-base-url-entry-points) URLs within this document. Relative URLs to metadata files (e.g., `resourceDefinitions[].url`) are resolved against the document root `baseUrl` instead — see [Relative URL Resolution](../index.md#relative-url-resolution).  ORD aggregators that hold authoritative knowledge of the described system's base URL (e.g., from landscape configuration or service discovery) MAY prefer that over this value.  The `baseUrl` MUST NOT contain a trailing slash.  MUST be provided if the base URL is not known to the ORD aggregators. MUST be provided when the document needs to be fully self contained, e.g. when used for manual imports. */
    String baseUrl() default "";

    /** Optional local ID for the system instance, as known by the described system.  In case of multi-tenant systems, it is equivalent to the local tenant id. This is the same identity that can be passed as the `Local-Tenant-Id` header in the [`open`](../../spec-extensions/access-strategies/open.md#local-tenant-id) and [`basic-auth`](../../spec-extensions/access-strategies/basic-auth.md#local-tenant-id) access strategies. */
    String localId() default "";

    /** Optional globally unique and stable ID of the system instance (tenant), assigned by the authority responsible for that tenant identity.  Unlike `localId`, which is only unique within the described system, `globalId` is intended for correlation across participating systems. It is the same identity that can be passed as the `Global-Tenant-Id` header in the [`open`](../../spec-extensions/access-strategies/open.md#global-tenant-id) and [`basic-auth`](../../spec-extensions/access-strategies/basic-auth.md#global-tenant-id) access strategies.  The provider MUST NOT invent this value. It MAY receive the value from an authoritative tenant or landscape service, including through aggregator onboarding, and include it when it can reliably correlate the described system instance with that authority's record. */
    String globalId() default "";

    /** Correlation IDs can be used to create a reference to related data in other repositories (especially to the system of record).  They express an "identity" / "equals" / "mappable" relationship to the target ID.  If a "part of" relationship needs to be expressed, use the `partOfGroups` assignment instead.  MUST be a valid [Correlation ID](../concepts/identifiers.md#correlation-id). */
    String[] correlationIds() default {};

    /**  */
    Labels labels() default @Labels;

    /**  */
    DocumentationLabels documentationLabels() default @DocumentationLabels;

    /** List of free text style tags. No special characters are allowed except `-`, `_`, `.`, `/` and ` `.  Tags that are assigned to a `Package` are inherited to all of the ORD resources it contains. */
    String[] tags() default {};
  }

  @Target(ElementType.TYPE)
  @Retention(RetentionPolicy.RUNTIME)
  @interface SystemType {
    DocumentReference partOfDocument() default @DocumentReference(name = "ord-document");

    String[] requiredFields() default {};

    /** The [system namespace](../concepts/identifiers.md#system-namespace) is a unique identifier for the system type. It is used to reference the system type in the ORD. */
    String systemNamespace() default "";

    /** Correlation IDs can be used to create a reference to related data in other repositories (especially to the system of record).  They express an "identity" / "equals" / "mappable" relationship to the target ID.  If a "part of" relationship needs to be expressed, use the `partOfGroups` assignment instead.  MUST be a valid [Correlation ID](../concepts/identifiers.md#correlation-id). */
    String[] correlationIds() default {};

    /**  */
    Labels labels() default @Labels;

    /**  */
    DocumentationLabels documentationLabels() default @DocumentationLabels;

    /** List of free text style tags. No special characters are allowed except `-`, `_`, `.`, `/` and ` `.  Tags that are assigned to a `Package` are inherited to all of the ORD resources it contains. */
    String[] tags() default {};
  }

  @Target(ElementType.TYPE)
  @Retention(RetentionPolicy.RUNTIME)
  @interface SystemVersion {
    DocumentReference partOfDocument() default @DocumentReference(name = "ord-document");

    String[] requiredFields() default {};

    /** The version of the system instance (run-time) or the version of the described system-version perspective.  It MUST follow the [Semantic Versioning 2.0.0](https://semver.org/) standard.  MUST be provided if the ORD document is `perspective`: `system-version`.  For continuous-delivery systems, the version MAY be fixed to the same value, e.g. `1.0.0`, but be aware that phased rollouts may benefit from a more precise versioning like adding a build number. */
    String version() default "";

    /** Human-readable title of the system version. */
    String title() default "";

    /** Correlation IDs can be used to create a reference to related data in other repositories (especially to the system of record).  They express an "identity" / "equals" / "mappable" relationship to the target ID.  If a "part of" relationship needs to be expressed, use the `partOfGroups` assignment instead.  MUST be a valid [Correlation ID](../concepts/identifiers.md#correlation-id). */
    String[] correlationIds() default {};

    /**  */
    Labels labels() default @Labels;

    /**  */
    DocumentationLabels documentationLabels() default @DocumentationLabels;

    /** List of free text style tags. No special characters are allowed except `-`, `_`, `.`, `/` and ` `.  Tags that are assigned to a `Package` are inherited to all of the ORD resources it contains. */
    String[] tags() default {};
  }

  @Target(ElementType.TYPE)
  @Retention(RetentionPolicy.RUNTIME)
  @interface AccessStrategy {

    String[] requiredFields() default {"type"};

    /** Defines the authentication/authorization strategy through which the referenced `resourceDefinitions` are accessible. */
    String type() default "";

    /** If the fixed `type` enum values need to be extended, an arbitrary `customType` can be provided.  MUST be a valid [Specification ID](../concepts/identifiers.md#specification-id).  MUST only be provided if `type` is set to `custom`. */
    String customType() default "";

    /** Human-readable description about how the access is set up, notated in [CommonMark](https://spec.commonmark.org/) (Markdown).  MUST only be provided if `type` is set to `custom`. */
    String customDescription() default "";
  }

  @Target(ElementType.TYPE)
  @Retention(RetentionPolicy.RUNTIME)
  @interface CredentialExchangeStrategy {

    String[] requiredFields() default {"type"};

    /** The type of credential exchange strategy. */
    String type() default "";

    /** If the fixed `type` enum values need to be extended, an arbitrary `customType` can be provided.  MUST be a valid [Specification ID](../concepts/identifiers.md#specification-id).  MUST only be provided if `type` is set to `custom`. */
    String customType() default "";

    /** Human-readable description about how the credential exchange is achieved, notated in [CommonMark](https://spec.commonmark.org/) (Markdown).  MUST only be provided if `type` is set to `custom`. */
    String customDescription() default "";

    /** [URL reference](https://tools.ietf.org/html/rfc3986#section-4.1) (URL or relative reference) to the credential exchange callback endpoint.  This allows requesting a set of credentials that can be used for consuming all the APIs and Events that are part of the bundle.  The interface contract/protocol is dependent and defined by the chosen `type`.  Whenever a client wants to consume a resource within a particular bundle, this endpoint can be called to obtain the credentials that this client can use.  The returned credentials MUST be valid for all resources that are part of the respective bundle. The endpoint SHOULD return a different set of credentials on each invocation. */
    String callbackUrl() default "";
  }

  @Target(ElementType.TYPE)
  @Retention(RetentionPolicy.RUNTIME)
  @interface Labels {

    String[] requiredFields() default {};

    LabelsEntry[] value() default {};
  }

  @Target(ElementType.TYPE)
  @Retention(RetentionPolicy.RUNTIME)
  @interface LabelsEntry {
    String key();

    String[] values();
  }

  @Target(ElementType.TYPE)
  @Retention(RetentionPolicy.RUNTIME)
  @interface GroupType {
    DocumentReference partOfDocument() default @DocumentReference(name = "ord-document");

    String[] requiredFields() default {"groupTypeId", "title"};

    /** GroupType ID, which MUST be a valid [Concept ID](../../spec-v1/#concept-id). */
    String groupTypeId() default "";

    /** Human readable title of the group type. */
    String title() default "";

    /** Full description, notated in [CommonMark](https://spec.commonmark.org/) (Markdown).  The description SHOULD not be excessive in length and is not meant to provide full documentation. Detailed documentation SHOULD be attached as (typed) links. */
    String description() default "";

    /**  */
    Labels labels() default @Labels;

    /** Correlation IDs can be used to create a reference to related data in other repositories (especially to the system of record).  They express an "identity" / "equals" / "mappable" relationship to the target ID.  If a "part of" relationship needs to be expressed, use the `partOfGroups` assignment instead.  MUST be a valid [Correlation ID](../concepts/identifiers.md#correlation-id). */
    String[] correlationIds() default {};

    /** A group type can logically be part of another group type, for example in hierarchical taxonomies or graph relationships. Assigning a group type to be part of another group type is a lightweight and flexible approach to express such relationships.  This relationship does not imply inheritance, but can be interpreted as such for specific group types and scenarios. */
    String[] partOfGroupTypes() default {};

    /** Defines who is allowed to discover and access this Group Type and its metadata. Defaults to `public` if not set. See [Visibility of Groups and Group Types](../concepts/grouping-and-bundling#visibility-of-groups-and-group-types). */
    String visibility() default "public";
  }

  @Target(ElementType.TYPE)
  @Retention(RetentionPolicy.RUNTIME)
  @interface Group {
    DocumentReference partOfDocument() default @DocumentReference(name = "ord-document");

    String[] requiredFields() default {"groupId", "groupTypeId", "title"};

    /** The Group ID consists of two [Concept IDs](../../spec-v1/#concept-id) separated by a `:`.  The first two fragments MUST be equal to the used Group Type ID (`groupTypeId`). The last two fragments MUST be a valid [Concept ID](../../spec-v1/#concept-id), indicating the group instance assignment.  The ID concept is a bit unusual, but it ensures globally unique and conflict-free group assignments. */
    String groupId() default "";

    /** Group Type ID.  MUST match with the first two fragments of the own `groupId`. */
    String groupTypeId() default "";

    /** Human readable title of the group assignment (for UI). */
    String title() default "";

    /** Full description, notated in [CommonMark](https://spec.commonmark.org/) (Markdown).  The description SHOULD not be excessive in length and is not meant to provide full documentation. Detailed documentation SHOULD be attached as (typed) links. */
    String description() default "";

    /**  */
    Labels labels() default @Labels;

    /** Correlation IDs can be used to create a reference to related data in other repositories (especially to the system of record).  They express an "identity" / "equals" / "mappable" relationship to the target ID.  If a "part of" relationship needs to be expressed, use the `partOfGroups` assignment instead.  MUST be a valid [Correlation ID](../concepts/identifiers.md#correlation-id). */
    String[] correlationIds() default {};

    /** A group (instance) can logically be part of another group, for example in hierarchical taxonomies or graph relationships. Assigning a group to be part of another group is a lightweight and flexible approach to express such relationships.  This relationship does not imply inheritance, but can be interpreted as such for specific group types and scenarios. */
    String[] partOfGroups() default {};

    /** Defines who is allowed to discover and access this Group and its metadata. Defaults to `public` if not set. See [Visibility of Groups and Group Types](../concepts/grouping-and-bundling#visibility-of-groups-and-group-types). */
    String visibility() default "public";
  }

  @Target(ElementType.TYPE)
  @Retention(RetentionPolicy.RUNTIME)
  @interface DocumentationLabels {

    String[] requiredFields() default {};

    DocumentationLabelsEntry[] value() default {};
  }

  @Target(ElementType.TYPE)
  @Retention(RetentionPolicy.RUNTIME)
  @interface DocumentationLabelsEntry {
    String key();

    String[] values();
  }

  @Target(ElementType.TYPE)
  @Retention(RetentionPolicy.RUNTIME)
  @interface Extensible {

    String[] requiredFields() default {"supported"};

    /** Defines whether and how the resource can be extended. */
    String supported() default "";

    /** A description about the extensibility capabilities of this resource, notated in [CommonMark](https://spec.commonmark.org/) (Markdown).  This description may contain detailed steps on how to extend the resource. Links to external resources can be provided within the description as markdown links.  This description MUST be provided if `supported` is set to `manual` or `automatic`. */
    String description() default "";
  }

  @Target(ElementType.TYPE)
  @Retention(RetentionPolicy.RUNTIME)
  @interface EntityTypeMapping {

    String[] requiredFields() default {"entityTypeTargets"};

    /** List of selectors for API models within an API Resource. If multiple selectors are given, every selected API model maps to the entity type target(s). If omitted, the complete API resource will be mapped to the `entityTypeTargets` (less specific).  Multiple selectors can be useful, e.g. with a CRUD REST API, to combine the similar API models.  Depending on the chosen API protocol and the available resource definition formats, different kind of selectors need to be used. */
    ApiModelSelectorOData[] apiModelSelectors() default {};

    /** List of entity types the ORD resource maps to. If `apiModelSelectors` are given, the mapping is more precise by also pointing to the specific model in the API.  If multiple entity types are defined as the mapping target, all of them can be at least partially mapped to the source API model(s).  Entity types can be referenced using either using an [ORD ID](../concepts/identifiers.md#ord-id) or a [Correlation ID](../concepts/identifiers.md#correlation-id). */
    EntityTypeOrdIdTarget[] entityTypeTargets() default {};
  }

  @Target(ElementType.TYPE)
  @Retention(RetentionPolicy.RUNTIME)
  @interface ApiCompatibility {

    String[] requiredFields() default {"ordId", "maxVersion"};

    /** ORD ID of the APIResource that serves as contract that this resource is compatible with.  MUST be a valid reference to an (usually external) [API Resource](#api-resource) ORD ID. */
    String ordId() default "";

    /** Specifies the maximum version of the interface contract that this resource is compatible with. This is the version, that the resource fully implements and supports.  Even if the interface contract evolves compatible, this resource will not be compatible with versions beyond the specified one. It is important to consider, given the example of an API version 1.0, that has the fields A and B. Being compatible with version 1.0 means to have exactly the fields A and B and potential tenant specific extensions in a dedicated namespace. If an API contract changes to version 1.1 compatible by adding field C, the API declaring compatibility towards 1.0, will miss field C. Only if adopting the contract of 1.1 with having fields A, B, and C, such an API is also compatible with version 1.1 of the contract. However, a client relying on version 1.0 of the contract, can still work with the API being compatible with version 1.1 of the contract.  Following the [Semantic Versioning 2.0.0](https://semver.org/) standard, patch versions (x.y.Z) must not have impact on the schema/contract. Therefore, the maxVersion are only the major.minor parts of a semantic version. */
    String maxVersion() default "";
  }

  @Target(ElementType.TYPE)
  @Retention(RetentionPolicy.RUNTIME)
  @interface EventCompatibility {

    String[] requiredFields() default {"ordId", "maxVersion"};

    /** ORD ID of the EventResource that serves as contract that this resource is compatible with.  MUST be a valid reference to an (usually external) [Event Resource](#event-resource) ORD ID. */
    String ordId() default "";

    /** Specifies the maximum version of the interface contract that this resource is compatible with. This is the version, that the resource fully implements and supports.  Even if the interface contract evolves compatible, this resource will not be compatible with versions beyond the specified one. It is important to consider, given the example of an event version 1.0, that has the fields A and B. Being compatible with version 1.0 means to have exactly the fields A and B and potential tenant specific extensions in a dedicated namespace. If an event contract changes to version 1.1 compatible by adding field C, the event declaring compatibility towards 1.0, will miss field C. Only if adopting the contract of 1.1 with having fields A, B, and C, such an event is also compatible with version 1.1 of the contract. However, a client relying on version 1.0 of the contract, can still work with the event being compatible with version 1.1 of the contract.  Following the [Semantic Versioning 2.0.0](https://semver.org/) standard, patch versions (x.y.Z) must not have impact on the schema/contract. Therefore, the maxVersion are only the major.minor parts of a semantic version. */
    String maxVersion() default "";
  }

  @Target(ElementType.TYPE)
  @Retention(RetentionPolicy.RUNTIME)
  @interface ApiModelSelectorOData {

    String[] requiredFields() default {"type", "entitySetName"};

    /** The type for OData selectors is fixed to `odata`. */
    String type() default "";

    /** OData entity set name.  As defined in the EDMX, e.g. `<EntitySet Name="AttachmentContent">`. */
    String entitySetName() default "";
  }

  @Target(ElementType.TYPE)
  @Retention(RetentionPolicy.RUNTIME)
  @interface ApiModelSelectorJsonPointer {

    String[] requiredFields() default {"type", "jsonPointer"};

    /** The type for generic JSON Pointer selectors is fixed to `json-pointer`. */
    String type() default "";

    /** JSON Pointer to the entity type schema / description within the resource definition format.  MUST be a valid JSON Pointer according to [RFC6901](https://datatracker.ietf.org/doc/html/rfc6901).  The JSON pointers MUST point to each instance of the mapped entity type in the resource definition file, BEFORE `$ref` JSON Schema References are resolved (dereferenced). */
    String jsonPointer() default "";
  }

  @Target(ElementType.TYPE)
  @Retention(RetentionPolicy.RUNTIME)
  @interface ExposedApiResourcesTarget {

    String[] requiredFields() default {"ordId"};

    /** The API Resource ORD ID that this reference points to.  MUST be a valid reference to an [API Resource](#api-resource) ORD ID. */
    String ordId() default "";
  }

  @Target(ElementType.TYPE)
  @Retention(RetentionPolicy.RUNTIME)
  @interface EntityTypeOrdIdTarget {

    String[] requiredFields() default {"ordId"};

    /** The ORD ID is a stable, globally unique ID for ORD resources or taxonomy.  It MUST be a valid [ORD ID](../concepts/identifiers.md#ord-id) of the appropriate ORD type. */
    String ordId() default "";
  }

  @Target(ElementType.TYPE)
  @Retention(RetentionPolicy.RUNTIME)
  @interface EntityTypeCorrelationIdTarget {

    String[] requiredFields() default {"correlationId"};

    /**  */
    String correlationId() default "";
  }

  @Target(ElementType.TYPE)
  @Retention(RetentionPolicy.RUNTIME)
  @interface RelatedEntityType {

    String[] requiredFields() default {"ordId"};

    /** The ORD ID is a stable, globally unique ID for ORD resources or taxonomy.  It MUST be a valid [ORD ID](../concepts/identifiers.md#ord-id) of the appropriate ORD type. */
    String ordId() default "";

    /** Optional type of the relationship, which defines a stricter semantic what the relationship implies.  If not provided, the relationship type has no semantics, it's "related somehow".  MUST be a valid [Concept ID](../concepts/identifiers.md#concept-id). */
    String relationType() default "";
  }

  @Target(ElementType.TYPE)
  @Retention(RetentionPolicy.RUNTIME)
  @interface RelatedApiResource {

    String[] requiredFields() default {"ordId"};

    /** The ORD ID is a stable, globally unique ID for ORD resources or taxonomy.  It MUST be a valid [ORD ID](../concepts/identifiers.md#ord-id) of the appropriate ORD type. */
    String ordId() default "";

    /** Optional type of the relationship as a [Concept ID](../concepts/identifiers.md#concept-id).  Defines the semantic meaning of the relationship. If not provided, the relationship has no specific semantics ("related somehow"). */
    String relationType() default "";
  }

  @Target(ElementType.TYPE)
  @Retention(RetentionPolicy.RUNTIME)
  @interface RelatedEventResource {

    String[] requiredFields() default {"ordId"};

    /** The ORD ID is a stable, globally unique ID for ORD resources or taxonomy.  It MUST be a valid [ORD ID](../concepts/identifiers.md#ord-id) of the appropriate ORD type. */
    String ordId() default "";

    /** Optional type of the relationship as a [Concept ID](../concepts/identifiers.md#concept-id).  Defines the semantic meaning of the relationship. If not provided, the relationship has no specific semantics ("related somehow"). */
    String relationType() default "";
  }

  @Target(ElementType.TYPE)
  @Retention(RetentionPolicy.RUNTIME)
  @interface RelatedDataProduct {

    String[] requiredFields() default {"ordId"};

    /** The ORD ID is a stable, globally unique ID for ORD resources or taxonomy.  It MUST be a valid [ORD ID](../concepts/identifiers.md#ord-id) of the appropriate ORD type. */
    String ordId() default "";

    /** Optional type of the relationship as a [Concept ID](../index.md#concept-id).  Defines the semantic meaning of the relationship. If not provided, the relationship has no specific semantics ("related somehow"). */
    String relationType() default "";
  }

  @Target(ElementType.TYPE)
  @Retention(RetentionPolicy.RUNTIME)
  @interface RelatedCapability {

    String[] requiredFields() default {"ordId"};

    /** The ORD ID is a stable, globally unique ID for ORD resources or taxonomy.  It MUST be a valid [ORD ID](../concepts/identifiers.md#ord-id) of the appropriate ORD type. */
    String ordId() default "";

    /** Optional type of the relationship as a [Concept ID](../concepts/identifiers.md#concept-id).  Defines the semantic meaning of the relationship. If not provided, the relationship has no specific semantics ("related somehow"). */
    String relationType() default "";
  }

  @Target(ElementType.TYPE)
  @Retention(RetentionPolicy.RUNTIME)
  @interface ExposedEntityType {

    String[] requiredFields() default {"ordId"};

    /** The ORD ID is a stable, globally unique ID for ORD resources or taxonomy.  It MUST be a valid [ORD ID](../concepts/identifiers.md#ord-id) of the appropriate ORD type. */
    String ordId() default "";
  }

  @Target(ElementType.TYPE)
  @Retention(RetentionPolicy.RUNTIME)
  @interface Tombstone {
    DocumentReference partOfDocument() default @DocumentReference(name = "ord-document");

    String[] requiredFields() default {"removalDate"};

    /** [ORD ID](../concepts/identifiers.md#ord-id) of the ORD resource/taxonomy that has been removed. */
    String ordId() default "";

    /** Group ID of the group that has been removed. */
    String groupId() default "";

    /** Group Type ID of the group type that has been removed. */
    String groupTypeId() default "";

    /** The date when the ORD resource/taxonomy was removed. This is related to the `sunsetDate` that can be set to announce a resource as deprecated *before* the removal and setting of a tombstone.  The date format MUST comply with [RFC 3339, section 5.6](https://tools.ietf.org/html/rfc3339#section-5.6). */
    String removalDate() default "";

    /** Optional description, notated in [CommonMark](https://spec.commonmark.org/) (Markdown).  The description of a Tombstone MAY be added to the changelog of the removed resource by an ORD aggregator. */
    String description() default "";
  }

  @Target(ElementType.TYPE)
  @Retention(RetentionPolicy.RUNTIME)
  @interface OrdResource {

    String[] requiredFields() default {
      "ordId", "title", "description", "version", "visibility", "releaseStatus", "partOfPackage"
    };

    /** The ORD ID is a stable, globally unique ID for ORD resources or taxonomy.  It MUST be a valid [ORD ID](../concepts/identifiers.md#ord-id) of the appropriate ORD type. */
    String ordId() default "";

    /** The locally unique ID under which this resource can be looked up / resolved in the described system itself. Unlike the ORD ID it's not globally unique, but it may be useful to document the original ID / technical name.  It MAY also be used as the `<resourceName>` fragment in the ORD ID, IF it can fulfill the charset and length limitations within the ORD ID. But since this is not always possible, no assumptions MUST be made about the local ID being the same as the `<resourceName>` fragment in the ORD ID.  The local ID is defined by the described system. It MUST NOT contain line breaks or exceed 4096 characters. */
    String localId() default "";

    /** Correlation IDs can be used to create a reference to related data in other repositories (especially to the system of record).  They express an "identity" / "equals" / "mappable" relationship to the target ID.  If a "part of" relationship needs to be expressed, use the `partOfGroups` assignment instead.  MUST be a valid [Correlation ID](../concepts/identifiers.md#correlation-id). */
    String[] correlationIds() default {};

    /** Human-readable title.  MUST NOT exceed 255 chars. MUST NOT contain line breaks. */
    String title() default "";

    /** Plain text short description.  MUST NOT exceed 255 chars. MUST NOT contain line breaks. */
    String shortDescription() default "";

    /** Full description, notated in [CommonMark](https://spec.commonmark.org/) (Markdown).  The description SHOULD not be excessive in length and is not meant to provide full documentation. Detailed documentation SHOULD be attached as (typed) links. */
    String description() default "";

    /** Defines which Package the resource is part of.  MUST be a valid reference to a [Package](#package) ORD ID.  Every resource MUST be part of one package. */
    String partOfPackage() default "";

    /** Defines which groups the resource is assigned to.  The property is optional, but if given the value MUST be an array of valid Group IDs.  Groups are a lightweight custom taxonomy concept. They express a "part of" relationship to the chosen group concept. If an "identity / equals" relationship needs to be expressed, use the `correlationIds` instead.  All resources that share the same group ID assignment are effectively grouped together.  **Visibility:** Groups and Group Types may carry a `visibility`. Aggregators and consumers MUST NOT expose group assignments to audiences whose access level exceeds the referenced Group's (or Group Type's) visibility. See [Visibility of Groups and Group Types](../concepts/grouping-and-bundling#visibility-of-groups-and-group-types). */
    String[] partOfGroups() default {};

    /** The complete [SemVer](https://semver.org/) version string.  It MUST follow the [Semantic Versioning 2.0.0](https://semver.org/) standard. It SHOULD be changed if the ORD information or referenced resource definitions changed. It SHOULD express minor and patch changes that don't lead to incompatible changes.  When the `version` major version changes, the [ORD ID](../concepts/identifiers.md#ord-id) `<majorVersion>` fragment SHOULD be updated to be identical. If a resource definition file also contains a version number (e.g. [OpenAPI `info.version`](https://spec.openapis.org/oas/v3.1.1.html#info-object)), it SHOULD match the resource `version` whenever possible. If the native version does not follow SemVer, it MUST be converted to valid SemVer for ORD, preserving its ordering and compatibility semantics as closely as possible.  If the resource has been extended by the user, the change MUST be indicated via `lastUpdate`. The `version` MUST not be bumped for changes in extensions.  The general [Version and Lifecycle](../concepts/versioning-and-lifecycle.md) flow MUST be followed.  Note: A change is only relevant for a version increment, if it affects the ORD resource or ORD taxonomy directly. For example: If a resource within a `Package` changes, but the Package itself did not, the Package version does not need to be incremented. */
    String version() default "";

    /** Optional, but RECOMMENDED indicator when (date-time) the last change to the resource (including its definitions) happened.  The date format MUST comply with [RFC 3339, section 5.6](https://tools.ietf.org/html/rfc3339#section-5.6).  When retrieved from an ORD aggregator, `lastUpdate` will be reliable there and reflect either the provider based update time or the aggregator processing time. Therefore consumers MAY rely on it to detect changes to the metadata and the attached resource definition files.  If the resource has attached definitions, either the `version` or `lastUpdate` property MUST be defined and updated to let the ORD aggregator know that they need to be fetched again.  Together with `perspectives`, this property SHOULD be used to optimize the metadata crawling process of the ORD aggregators. */
    String lastUpdate() default "";

    /** Defines metadata access control - which categories of consumers are allowed to discover and access the resource and its metadata.  This controls who can see that the resource exists and retrieve its metadata level information. It does NOT control runtime access to the resource itself - that is managed separately through authentication and authorization mechanisms.  Use this to prevent exposing internal implementation details to inappropriate consumer audiences. */
    String visibility() default "";

    /** Defines the maturity level and stability commitment for the resource's API contract (interface, behavior, data models).  This indicates whether the resource may undergo backward-incompatible changes. It helps consumers understand the risk of depending on the resource and whether it's suitable for production use.  Note: This is independent of `visibility` and does not imply availability guarantees or SLAs - it concerns only the API contract stability.  See [Lifecycle](../concepts/versioning-and-lifecycle.md#lifecycle) and [Compatibility](../concepts/versioning-and-lifecycle.md#compatibility) for more details. */
    String releaseStatus() default "";

    /** Generic links with arbitrary meaning and content.  `packageLinks` MUST be preferred if applicable. */
    Link[] links() default {};

    /** List of free text style tags. No special characters are allowed except `-`, `_`, `.`, `/` and ` `.  Tags that are assigned to a `Package` are inherited to all of the ORD resources it contains. */
    String[] tags() default {};

    /**  */
    Labels labels() default @Labels;

    /**  */
    DocumentationLabels documentationLabels() default @DocumentationLabels;
  }
}
