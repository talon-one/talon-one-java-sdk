

# LimitCounter


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**campaignId** | **Long** | The ID of the campaign that owns this entity. |  |
|**applicationId** | **Long** | The ID of the Application that owns this entity. |  |
|**accountId** | **Long** | The ID of the account that owns this entity. |  |
|**id** | **Long** | Unique ID for this entity. |  |
|**action** | **String** | The limitable action of the limit counter. For example: - &#x60;setDiscount&#x60; - &#x60;setDiscountEffect&#x60; - &#x60;createCoupon&#x60; - &#x60;redeemCoupon&#x60; - &#x60;createReferral&#x60; - &#x60;redeemReferral&#x60; - &#x60;createLoyaltyPoints&#x60; - &#x60;createLoyaltyPointsEffect&#x60; - &#x60;redeemLoyaltyPoints&#x60; - &#x60;redeemLoyaltyPointsEffect&#x60; - &#x60;awardGiveaway&#x60; - &#x60;customEffect&#x60; - &#x60;callApi&#x60; - &#x60;addFreeItemEffect&#x60;  |  |
|**profileId** | **Long** | The profile ID for which this limit counter is used. |  [optional] |
|**profileIntegrationId** | **String** | The profile integration ID for which this limit counter is used. |  [optional] |
|**couponId** | **Long** | The internal coupon ID for which this limit counter is used. |  [optional] |
|**couponValue** | **String** | The coupon value for which this limit counter is used. |  [optional] |
|**referralId** | **Long** | The referral ID for which this limit counter is used. |  [optional] |
|**referralValue** | **String** | The referral value for which this limit counter is used. |  [optional] |
|**identifier** | **String** | The arbitrary identifier for which this limit counter is used. |  [optional] |
|**period** | **String** | The time period for which this limit counter is used. |  [optional] |
|**limit** | **BigDecimal** | The highest possible value for this limit counter. |  |
|**counter** | **BigDecimal** | The current value for this limit counter. |  |



