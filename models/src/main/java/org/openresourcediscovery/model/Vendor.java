package org.openresourcediscovery.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyDescription;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import java.util.List;
import java.util.Set;

/**
 * Vendor
 * <p>
 * The vendor of a product or a package, usually a corporation or a customer / user.
 *
 * The vendor of a `Package` is the authoritative statement of the current ownership attribution for the content of the Package.
 * It is independent of the namespaces of the resource ORD IDs and MUST NOT be derived from them.
 * The vendor of a `Product` is the owner of the product.
 *
 * If ownership of the Package contents is attributed to the customer / user of the described system, `customer:vendor:Customer:` MUST be used as vendor.
 *
 * A Vendor can be registered either under its [vendor namespace](../concepts/identifiers.md#vendor-namespace)
 * or under an [authority namespace](../concepts/identifiers.md#authority-namespace).
 * The namespace of the Vendor ORD ID identifies the authority that registers the Vendor entity.
 * A vendor namespace acts as its own authority when it is used as the namespace of a Vendor ORD ID.
 *
 * A Vendor MAY declare multiple vendor namespaces for which it is responsible through `vendorNamespaces`.
 * A Vendor registered under a vendor namespace implies that vendor namespace;
 * if it declares `vendorNamespaces`, the array MUST include the namespace of its ORD ID.
 *
 * Each declared or implied vendor namespace MUST resolve to exactly one Vendor entity in an ORD aggregate.
 * The authority that registers the Vendor entity is responsible for ensuring this uniqueness.
 *
 * For example, the SAP Vendor is `sap:vendor:SAP:`. An authority-registered partner Vendor can use
 * `example.partners:vendor:partner-123:`.
 *
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonPropertyOrder({
  "ordId",
  "vendorNamespaces",
  "title",
  "correlationIds",
  "partners",
  "tags",
  "labels",
  "documentationLabels"
})
public class Vendor {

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
   * Optional list of top-level vendor namespaces for which this Vendor is responsible.
   *
   * Each entry MUST be a valid [vendor namespace](../concepts/identifiers.md#vendor-namespace).
   * When provided, the list MUST be non-empty and MUST NOT contain duplicate entries.
   * When the Vendor ORD ID uses a vendor namespace, this list, if provided, MUST include that namespace.
   * When the Vendor ORD ID uses an authority namespace, this list identifies the vendor namespaces independently
   * of the authority namespace.
   *
   * If this property is absent, an authority-registered Vendor makes no vendor namespace claim.
   * The Vendor remains globally identified by its ORD ID and its ownership attribution is expressed through
   * references from `Package.vendor` or `Product.vendor`.
   *
   */
  @JsonProperty("vendorNamespaces")
  @JsonDeserialize(as = java.util.LinkedHashSet.class)
  @JsonPropertyDescription(
      "Optional list of top-level vendor namespaces for which this Vendor is responsible.\n\nEach entry MUST be a valid [vendor namespace](../concepts/identifiers.md#vendor-namespace).\nWhen provided, the list MUST be non-empty and MUST NOT contain duplicate entries.\nWhen the Vendor ORD ID uses a vendor namespace, this list, if provided, MUST include that namespace.\nWhen the Vendor ORD ID uses an authority namespace, this list identifies the vendor namespaces independently\nof the authority namespace.\n\nIf this property is absent, an authority-registered Vendor makes no vendor namespace claim.\nThe Vendor remains globally identified by its ORD ID and its ownership attribution is expressed through\nreferences from `Package.vendor` or `Product.vendor`.")
  private Set<String> vendorNamespaces;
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
   * Optional list of partner vendors, referenced through their ORD ID.
   *
   * MUST be a valid reference to a [Vendor](#vendor) ORD ID.
   *
   * This property can be used to indicate partnership relations between vendors.
   *
   */
  @JsonProperty("partners")
  @JsonPropertyDescription(
      "Optional list of partner vendors, referenced through their ORD ID.\n\nMUST be a valid reference to a [Vendor](#vendor) ORD ID.\n\nThis property can be used to indicate partnership relations between vendors.")
  private List<String> partners;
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

  public Vendor withOrdId(String ordId) {
    this.ordId = ordId;
    return this;
  }

  /**
   * Optional list of top-level vendor namespaces for which this Vendor is responsible.
   *
   * Each entry MUST be a valid [vendor namespace](../concepts/identifiers.md#vendor-namespace).
   * When provided, the list MUST be non-empty and MUST NOT contain duplicate entries.
   * When the Vendor ORD ID uses a vendor namespace, this list, if provided, MUST include that namespace.
   * When the Vendor ORD ID uses an authority namespace, this list identifies the vendor namespaces independently
   * of the authority namespace.
   *
   * If this property is absent, an authority-registered Vendor makes no vendor namespace claim.
   * The Vendor remains globally identified by its ORD ID and its ownership attribution is expressed through
   * references from `Package.vendor` or `Product.vendor`.
   *
   */
  @JsonProperty("vendorNamespaces")
  public Set<String> getVendorNamespaces() {
    return vendorNamespaces;
  }

  /**
   * Optional list of top-level vendor namespaces for which this Vendor is responsible.
   *
   * Each entry MUST be a valid [vendor namespace](../concepts/identifiers.md#vendor-namespace).
   * When provided, the list MUST be non-empty and MUST NOT contain duplicate entries.
   * When the Vendor ORD ID uses a vendor namespace, this list, if provided, MUST include that namespace.
   * When the Vendor ORD ID uses an authority namespace, this list identifies the vendor namespaces independently
   * of the authority namespace.
   *
   * If this property is absent, an authority-registered Vendor makes no vendor namespace claim.
   * The Vendor remains globally identified by its ORD ID and its ownership attribution is expressed through
   * references from `Package.vendor` or `Product.vendor`.
   *
   */
  @JsonProperty("vendorNamespaces")
  public void setVendorNamespaces(Set<String> vendorNamespaces) {
    this.vendorNamespaces = vendorNamespaces;
  }

  public Vendor withVendorNamespaces(Set<String> vendorNamespaces) {
    this.vendorNamespaces = vendorNamespaces;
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

  public Vendor withTitle(String title) {
    this.title = title;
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

  public Vendor withCorrelationIds(List<String> correlationIds) {
    this.correlationIds = correlationIds;
    return this;
  }

  /**
   * Optional list of partner vendors, referenced through their ORD ID.
   *
   * MUST be a valid reference to a [Vendor](#vendor) ORD ID.
   *
   * This property can be used to indicate partnership relations between vendors.
   *
   */
  @JsonProperty("partners")
  public List<String> getPartners() {
    return partners;
  }

  /**
   * Optional list of partner vendors, referenced through their ORD ID.
   *
   * MUST be a valid reference to a [Vendor](#vendor) ORD ID.
   *
   * This property can be used to indicate partnership relations between vendors.
   *
   */
  @JsonProperty("partners")
  public void setPartners(List<String> partners) {
    this.partners = partners;
  }

  public Vendor withPartners(List<String> partners) {
    this.partners = partners;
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

  public Vendor withTags(List<String> tags) {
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

  public Vendor withLabels(Labels labels) {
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

  public Vendor withDocumentationLabels(DocumentationLabels documentationLabels) {
    this.documentationLabels = documentationLabels;
    return this;
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append(Vendor.class.getName())
        .append('@')
        .append(Integer.toHexString(System.identityHashCode(this)))
        .append('[');
    sb.append("ordId");
    sb.append('=');
    sb.append(((this.ordId == null) ? "<null>" : this.ordId));
    sb.append(',');
    sb.append("vendorNamespaces");
    sb.append('=');
    sb.append(((this.vendorNamespaces == null) ? "<null>" : this.vendorNamespaces));
    sb.append(',');
    sb.append("title");
    sb.append('=');
    sb.append(((this.title == null) ? "<null>" : this.title));
    sb.append(',');
    sb.append("correlationIds");
    sb.append('=');
    sb.append(((this.correlationIds == null) ? "<null>" : this.correlationIds));
    sb.append(',');
    sb.append("partners");
    sb.append('=');
    sb.append(((this.partners == null) ? "<null>" : this.partners));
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
    result = ((result * 31) + ((this.documentationLabels == null) ? 0 : this.documentationLabels.hashCode()));
    result = ((result * 31) + ((this.partners == null) ? 0 : this.partners.hashCode()));
    result = ((result * 31) + ((this.correlationIds == null) ? 0 : this.correlationIds.hashCode()));
    result = ((result * 31) + ((this.title == null) ? 0 : this.title.hashCode()));
    result = ((result * 31) + ((this.ordId == null) ? 0 : this.ordId.hashCode()));
    result = ((result * 31) + ((this.vendorNamespaces == null) ? 0 : this.vendorNamespaces.hashCode()));
    result = ((result * 31) + ((this.tags == null) ? 0 : this.tags.hashCode()));
    result = ((result * 31) + ((this.labels == null) ? 0 : this.labels.hashCode()));
    return result;
  }

  @Override
  public boolean equals(Object other) {
    if (other == this) {
      return true;
    }
    if ((other instanceof Vendor) == false) {
      return false;
    }
    Vendor rhs = ((Vendor) other);
    return (((((((((this.documentationLabels == rhs.documentationLabels)
                                    || ((this.documentationLabels != null)
                                        && this.documentationLabels.equals(
                                            rhs.documentationLabels)))
                                && ((this.partners == rhs.partners)
                                    || ((this.partners != null)
                                        && this.partners.equals(rhs.partners))))
                            && ((this.correlationIds == rhs.correlationIds)
                                || ((this.correlationIds != null)
                                    && this.correlationIds.equals(
                                        rhs.correlationIds))))
                        && ((this.title == rhs.title)
                            || ((this.title != null) && this.title.equals(rhs.title))))
                    && ((this.ordId == rhs.ordId)
                        || ((this.ordId != null) && this.ordId.equals(rhs.ordId))))
                && ((this.vendorNamespaces == rhs.vendorNamespaces)
                    || ((this.vendorNamespaces != null)
                        && this.vendorNamespaces.equals(rhs.vendorNamespaces))))
            && ((this.tags == rhs.tags) || ((this.tags != null) && this.tags.equals(rhs.tags))))
        && ((this.labels == rhs.labels) || ((this.labels != null) && this.labels.equals(rhs.labels))));
  }
}
