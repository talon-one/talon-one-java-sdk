

# Application


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **Long** | The internal ID of this entity. |  |
|**created** | **OffsetDateTime** | The time this entity was created. |  |
|**modified** | **OffsetDateTime** | The time this entity was last modified. |  |
|**accountId** | **Long** | The ID of the account that owns this entity. |  |
|**name** | **String** | The name of this application. |  |
|**description** | **String** | A longer description of the application. |  [optional] |
|**timezone** | **String** | A string containing an IANA timezone descriptor. |  |
|**currency** | **String** | The default currency for new customer sessions. |  |
|**caseSensitivity** | [**CaseSensitivityEnum**](#CaseSensitivityEnum) | The case sensitivity behavior to check coupon codes in the campaigns of this Application. |  [optional] |
|**attributes** | **Object** | Arbitrary properties associated with this campaign. |  [optional] |
|**limits** | [**List&lt;LimitConfig&gt;**](LimitConfig.md) | Default limits for campaigns created in this application. |  [optional] |
|**defaultDiscountScope** | [**DefaultDiscountScopeEnum**](#DefaultDiscountScopeEnum) | The default scope to apply &#x60;setDiscount&#x60; effects on if no scope was provided with the effect.  |  [optional] |
|**enableCascadingDiscounts** | **Boolean** | Indicates if discounts should cascade for this Application. |  [optional] |
|**enableFlattenedCartItems** | **Boolean** | Indicates if cart items of quantity larger than one should be separated into different items of quantity one.  |  [optional] |
|**attributesSettings** | [**AttributesSettings**](AttributesSettings.md) |  |  [optional] |
|**sandbox** | **Boolean** | Indicates if this is a live or sandbox Application. |  [optional] |
|**enablePartialDiscounts** | **Boolean** | Indicates if this Application supports partial discounts. |  [optional] |
|**enablePartialDiscountsForCascadingDiscounts** | **Boolean** | Indicates whether the Application supports partial discounts when cascading discounts are enabled. Has no effect unless both &#x60;enablePartialDiscounts&#x60; and &#x60;enableCascadingDiscounts&#x60; are set to &#x60;true&#x60;.  |  [optional] |
|**defaultDiscountAdditionalCostPerItemScope** | [**DefaultDiscountAdditionalCostPerItemScopeEnum**](#DefaultDiscountAdditionalCostPerItemScopeEnum) | The default scope to apply &#x60;setDiscountPerItem&#x60; effects on if no scope was provided with the effect.  |  [optional] |
|**defaultEvaluationGroupId** | **Long** | The ID of the default campaign evaluation group to which new campaigns will be added unless a different group is selected when creating the campaign. |  [optional] |
|**defaultCartItemFilterId** | **Long** | The ID of the default Cart-Item-Filter for this application. |  [optional] |
|**enableCampaignStateManagement** | **Boolean** | Indicates whether the campaign staging and revisions feature is enabled for the Application.  **Important:** After this feature is enabled, it cannot be disabled.  |  [optional] |
|**bestPriorPriceSettings** | [**BestPriorPriceSettings**](BestPriorPriceSettings.md) |  |  [optional] |
|**loyaltyPrograms** | [**List&lt;LoyaltyProgram&gt;**](LoyaltyProgram.md) | An array containing all the loyalty programs to which this application is subscribed. |  |



## Enum: CaseSensitivityEnum

| Name | Value |
|---- | -----|
| SENSITIVE | &quot;sensitive&quot; |
| INSENSITIVE_UPPERCASE | &quot;insensitive-uppercase&quot; |
| INSENSITIVE_LOWERCASE | &quot;insensitive-lowercase&quot; |



## Enum: DefaultDiscountScopeEnum

| Name | Value |
|---- | -----|
| SESSION_TOTAL | &quot;sessionTotal&quot; |
| CART_ITEMS | &quot;cartItems&quot; |
| ADDITIONAL_COSTS | &quot;additionalCosts&quot; |



## Enum: DefaultDiscountAdditionalCostPerItemScopeEnum

| Name | Value |
|---- | -----|
| PRICE | &quot;price&quot; |
| ITEM_TOTAL | &quot;itemTotal&quot; |
| ADDITIONAL_COSTS | &quot;additionalCosts&quot; |



