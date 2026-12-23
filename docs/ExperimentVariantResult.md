

# ExperimentVariantResult


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**variantId** | **Long** | The ID of the variant. |  [optional] |
|**variantName** | **String** | The name of the variant. |  [optional] |
|**variantWeight** | **Long** | The weight of the variant. |  [optional] |
|**order** | **Long** | The position of this variant in the experiment. The variant with &#x60;order: 0&#x60; is the baseline (primary) variant. |  [optional] |
|**isWinner** | **Boolean** | Calculated flag if the variant is the winner. |  [optional] |
|**confidence** | [**ExperimentVariantResultConfidence**](ExperimentVariantResultConfidence.md) | The statistical confidence of this variant&#39;s performance relative to the baseline variant (&#x60;order: 0&#x60;). Absent for the baseline variant itself. |  [optional] |
|**totalRevenue** | **BigDecimal** | The total, pre-discount value of all items purchased in a customer session. |  [optional] |
|**sessionsCount** | **BigDecimal** | The number of all closed sessions. |  [optional] |
|**avgItemsPerSession** | **BigDecimal** | The number of items from sessions divided by the number of sessions. |  [optional] |
|**avgSessionValue** | **BigDecimal** | The gross average order value (AOV), calculated by dividing the revenue value by the number of sessions. |  [optional] |
|**avgDiscountedSessionValue** | **BigDecimal** | The net average order value (AOV), calculated by dividing the discounted revenue value by the number of sessions. |  [optional] |
|**totalDiscounts** | **BigDecimal** | The total value of discounts given for cart items in sessions. |  [optional] |
|**couponsCount** | **BigDecimal** | The number of times a coupon was successfully redeemed in sessions. |  [optional] |



