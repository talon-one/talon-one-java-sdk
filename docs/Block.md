

# Block

Describes a part of the logic of the rule.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** | Unique identifier for this block. |  [optional] [readonly] |
|**type** | **String** | Identifies the block variant and determines which additional properties are present in it. |  |
|**tags** | **List&lt;String&gt;** | Semantic labels attached to this block. |  [optional] [readonly] |
|**operator** | [**OperatorEnum**](#OperatorEnum) | An indicator of how the block compares its elements. |  |
|**blocks** | [**List&lt;Block&gt;**](Block.md) | Child blocks evaluated according to the operator. |  |
|**onFailure** | [**List&lt;Block&gt;**](Block.md) | Promotion blocks evaluated when this block fails or returns false. |  [optional] |
|**onError** | **Map&lt;String, List&lt;Block&gt;&gt;** | Named error handlers evaluated when a specific error occurs. |  [optional] |
|**name** | **String** | A custom description recorded as the reason for the point deduction. |  |
|**value** | [**RedeemLoyaltyPointsBlock1Value**](RedeemLoyaltyPointsBlock1Value.md) |  |  |
|**partial** | **Boolean** | When &#x60;true&#x60;, applies a partial points reward when the requested value exceeds the configured budget. |  |
|**scope** | [**ScopeEnum**](#ScopeEnum) | The scope the discount applies to. Determined by the &#x60;target&#x60;.   For a &#x60;cart&#x60; target, the discount applies to the whole session: - &#x60;item&#x60; applies to the cart items only. - &#x60;additionalCost&#x60; applies to the additional costs only. - &#x60;cart&#x60; applies to both cart items and additional costs.  For per-item targets (&#x60;allItems&#x60;, &#x60;selector&#x60;, &#x60;globalFilter&#x60;, and &#x60;bundle&#x60;), the discount applies to each matched item: - &#x60;item&#x60; applies to the item&#39;s price, excluding its additional costs. - &#x60;additionalCost&#x60; applies to the item&#39;s additional costs only. - &#x60;cart&#x60; applies to the item&#39;s price and its additional costs.   If omitted, the Application&#39;s default discount scope is used. Not supported for prorated targets or for the &#x60;additionalCost&#x60; target. |  [optional] |
|**target** | [**AwardLoyaltyPointsTarget**](AwardLoyaltyPointsTarget.md) |  |  |
|**excludedFromPriceHistory** | **Boolean** | When set to &#x60;true&#x60;, the applied discount is excluded from the item&#39;s [price history](https://docs.talon.one/docs/dev/integration-guides/best-prior-price#price-history). |  [optional] |
|**expression** | **List&lt;Object&gt;** | The raw Talang expression as an array. For a function call, the first element is the function name and subsequent elements are its arguments. For any other expression (for example a bare attribute path or a literal value), this is a single-element array containing that value. |  |
|**notificationType** | **String** | The type of notification to display. |  |
|**title** | **String** | The notification heading shown to the customer. |  |
|**body** | **String** | The notification body text. Supports template placeholders (e.g. \&quot;{{$Session.Total}}\&quot;) evaluated at rule execution time. |  |
|**sku** | **String** | The stock keeping unit of the item to award. |  |
|**quantity** | **String** | The number of items to award. Supports template placeholders (e.g. \&quot;{{$Session.Total / 2}}\&quot;) for dynamic quantities. |  |
|**giveawayPool** | [**GiveawayPoolBlockReference**](GiveawayPoolBlockReference.md) | The giveaway pool from which an item is awarded. |  |
|**profile** | [**ProfileEnum**](#ProfileEnum) | The customer profile to add or remove from the audience. &#x60;Current&#x60; targets the customer in the current session; &#x60;Advocate&#x60; targets the person who invited their friend via referral program. |  |
|**attribute** | [**AttributeBlockReference**](AttributeBlockReference.md) | The attribute being updated. |  |
|**min** | **Object** | The minimum value allowed for the &#x60;between&#x60; operator. |  |
|**max** | **Object** | The maximum value allowed for the &#x60;between&#x60; operator. |  |
|**start** | [**WithinCheckAttributeBlock1Start**](WithinCheckAttributeBlock1Start.md) |  |  |
|**end** | [**WithinCheckAttributeBlock1End**](WithinCheckAttributeBlock1End.md) |  |  |
|**startInclusive** | **Boolean** | Whether the range for &#x60;within&#x60; and &#x60;not(within)&#x60; includes &#x60;start&#x60;. Must be &#x60;true&#x60; for &#x60;MaskedTime&#x60; bounds and &#x60;false&#x60; otherwise. Defaults to the required value. |  [optional] |
|**endInclusive** | **Boolean** | Whether the range for &#x60;within&#x60; and &#x60;not(within)&#x60; includes &#x60;end&#x60;. Must be &#x60;true&#x60; for &#x60;MaskedTime&#x60; bounds and &#x60;false&#x60; otherwise. Defaults to the required value. |  [optional] |
|**timezoneInsensitive** | **Boolean** | Only &#x60;false&#x60; is valid for &#x60;within&#x60; and &#x60;not(within)&#x60;. Omitting it has the same effect. |  [optional] |
|**values** | [**LocationCheckAttributeBlock1Values**](LocationCheckAttributeBlock1Values.md) |  |  |
|**count** | **Object** | The count threshold for this operator. |  |
|**audience** | [**AudienceBlockReference**](AudienceBlockReference.md) | The audience to add the customer to or remove them from. |  |
|**program** | [**LoyaltyProgramBlockReference**](LoyaltyProgramBlockReference.md) | The loyalty program whose balance points are deducted from. |  |
|**subledger** | **String** | The name of the subledger to deduct points from. Can be empty if this block deducts from the loyalty program&#39;s main ledger instead of a subledger. |  |
|**balance** | [**BalanceEnum**](#BalanceEnum) | The type of balance to check:  - &#x60;current&#x60; is the sum of currently active points  - &#x60;pending&#x60; is the sum of pending points.  - &#x60;negative&#x60; is the sum of negative points. It cannot be used with a subledger.  - &#x60;tentativeCurrent&#x60; is the tentative points balance within the current open customer session. |  |
|**redeem** | **Boolean** | When &#x60;true&#x60;, the referral code is redeemed. |  |
|**achievement** | [**AchievementBlockReference**](AchievementBlockReference.md) | The achievement to check for. |  |
|**webhook** | [**WebhookBlockReference**](WebhookBlockReference.md) | The webhook to trigger. |  |
|**params** | **Map&lt;String, Object&gt;** | The custom effect&#39;s parameters, in configured order. Each property name is the parameter&#39;s title, lowercased with spaces replaced by underscores (for example, &#x60;Order ID&#x60; becomes &#x60;order_id&#x60;); falls back to &#x60;param_0&#x60;, &#x60;param_1&#x60;, and so on if a title is blank or collides with another. |  [optional] |
|**customEffect** | [**CustomEffectBlockReference**](CustomEffectBlockReference.md) | The custom effect to trigger. |  |
|**eventType** | **String** | The event type to check against. |  |
|**matchers** | [**List&lt;Block&gt;**](Block.md) | Conditions on the event&#39;s attributes. All must pass. A bare &#x60;attribute&#x60; name refers to an event attribute. In requests, each must be a &#x60;checkAttribute&#x60; block without &#x60;onFailure&#x60;. |  [optional] |
|**action** | [**ActionEnum**](#ActionEnum) | The limitable action to check. |  |
|**campaignId** | [**CreateReferralBlock1CampaignId**](CreateReferralBlock1CampaignId.md) |  |  |
|**recipientId** | **String** | The integration ID of the customer that is allowed to redeem this coupon. |  |
|**storeInSession** | **Boolean** | When &#x60;true&#x60;, the referral code is stored in the session. |  |
|**usageLimit** | [**CreateReferralBlock1UsageLimit**](CreateReferralBlock1UsageLimit.md) |  |  [optional] |
|**discountLimit** | [**CreateCouponBlock1DiscountLimit**](CreateCouponBlock1DiscountLimit.md) |  |  [optional] |
|**startDate** | **Object** | Timestamp at which the awarded points become active. Mutually exclusive with &#x60;awaitsActivation&#x60;. |  [optional] |
|**expiryDate** | **Object** | Timestamp at which the awarded points expire. Mutually exclusive with &#x60;validityDuration&#x60;. |  [optional] |
|**attributes** | **Object** | Custom attributes associated with this referral code. |  [optional] |
|**validCharacters** | **String** | Characters used to generate the random parts of a code. |  [optional] |
|**pattern** | **String** | The pattern used to generate codes, such as coupon codes, referral codes, and loyalty cards. The character &#x60;#&#x60; is a placeholder and is replaced by a random character from the &#x60;validCharacters&#x60; set.  |  [optional] |
|**friendId** | **String** | An optional integration ID of the friend&#39;s profile. |  |
|**recipient** | [**RecipientEnum**](#RecipientEnum) | The customer profile that receives the points. &#x60;Current&#x60; targets the customer in the current session; &#x60;Advocate&#x60; targets the person who invited their friend via referral program. |  |
|**joinDate** | **Object** | The date and time the customer joins the program. Cannot be in the future. Accepts one of: - An absolute timestamp in RFC 3339 format (e.g. &#x60;2026-01-15T10:00:00Z&#x60;). - A reference to a value, such as &#x60;{{$Now}}&#x60; or an attribute. - A relative time: an object with a &#x60;baseline&#x60; time, a &#x60;duration&#x60;, and an &#x60;operator&#x60;   that is &#x60;laterBy&#x60; or &#x60;earlierBy&#x60;. - A rounded time: an object with a &#x60;baseline&#x60; time, a &#x60;unit&#x60; (such as &#x60;day&#x60;, &#x60;hour&#x60; or   &#x60;month&#x60;), and a &#x60;direction&#x60; that is &#x60;start&#x60; or &#x60;end&#x60;. The baseline must be a relative   time whose duration uses the same unit.  See the examples for each form. |  |
|**tier** | [**TierBlockReference**](TierBlockReference.md) | The tier to check for. |  |
|**awaitsActivation** | **Boolean** | When &#x60;true&#x60;, the awarded points require manual or delayed activation before becoming active. Mutually exclusive with &#x60;startDate&#x60;. |  [optional] |
|**validityDuration** | **String** | Relative duration (e.g. &#x60;30D&#x60;) after which the awarded points expire. Mutually exclusive with &#x60;expiryDate&#x60;. |  [optional] |
|**pendingDuration** | **String** | Relative duration (e.g. &#x60;3D&#x60;) the awarded points remain pending before activation. |  [optional] |



## Enum: OperatorEnum

| Name | Value |
|---- | -----|
| MEMBER | &quot;member&quot; |
| NOT_MEMBER_ | &quot;not(member)&quot; |



## Enum: ScopeEnum

| Name | Value |
|---- | -----|
| ITEM | &quot;item&quot; |
| CART | &quot;cart&quot; |
| ADDITIONAL_COST | &quot;additionalCost&quot; |



## Enum: ProfileEnum

| Name | Value |
|---- | -----|
| CURRENT | &quot;Current&quot; |
| ADVOCATE | &quot;Advocate&quot; |



## Enum: BalanceEnum

| Name | Value |
|---- | -----|
| CURRENT | &quot;current&quot; |
| PENDING | &quot;pending&quot; |
| NEGATIVE | &quot;negative&quot; |
| TENTATIVE_CURRENT | &quot;tentativeCurrent&quot; |



## Enum: ActionEnum

| Name | Value |
|---- | -----|
| REDEEM_COUPON | &quot;redeemCoupon&quot; |
| REDEEM_REFERRAL | &quot;redeemReferral&quot; |
| SET_DISCOUNT | &quot;setDiscount&quot; |
| CREATE_COUPON | &quot;createCoupon&quot; |
| CREATE_REFERRAL | &quot;createReferral&quot; |
| SET_DISCOUNT_EFFECT | &quot;setDiscountEffect&quot; |
| CREATE_LOYALTY_POINTS | &quot;createLoyaltyPoints&quot; |
| CREATE_LOYALTY_POINTS_EFFECT | &quot;createLoyaltyPointsEffect&quot; |
| REDEEM_LOYALTY_POINTS | &quot;redeemLoyaltyPoints&quot; |
| REDEEM_LOYALTY_POINTS_EFFECT | &quot;redeemLoyaltyPointsEffect&quot; |
| AWARD_GIVEAWAY | &quot;awardGiveaway&quot; |
| ADD_FREE_ITEM_EFFECT | &quot;addFreeItemEffect&quot; |
| CUSTOM_EFFECT | &quot;customEffect&quot; |
| CALL_API | &quot;callApi&quot; |



## Enum: RecipientEnum

| Name | Value |
|---- | -----|
| CURRENT | &quot;Current&quot; |
| ADVOCATE | &quot;Advocate&quot; |



