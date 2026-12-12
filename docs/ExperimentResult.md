

# ExperimentResult


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**variants** | [**List&lt;ExperimentVariantResult&gt;**](ExperimentVariantResult.md) |  |  |
|**confidence** | [**ExperimentVariantResultConfidence**](ExperimentVariantResultConfidence.md) | **Deprecated.** Use the &#x60;confidence&#x60; property of each &#x60;ExperimentVariantResult&#x60; instead. Still returned for backwards compatibility, but only contains the confidence of the variant with &#x60;order: 1&#x60; relative to the baseline variant (&#x60;order: 0&#x60;). Confidence for any other variants is not included. |  |
|**experimentId** | **Long** |  |  |



