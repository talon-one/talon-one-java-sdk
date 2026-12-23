

# RuleFailureReason

Details about why a rule failed.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**campaignID** | **Long** | The ID of the campaign that contains the rule that failed. |  |
|**campaignName** | **String** | The name of the campaign that contains the rule that failed. |  |
|**rulesetID** | **Long** | The ID of the ruleset that contains the rule that failed. |  |
|**couponID** | **Long** | The ID of the coupon that was being evaluated at the time of the rule failure. |  [optional] |
|**couponValue** | **String** | The code of the coupon that was being evaluated at the time of the rule failure. |  [optional] |
|**referralID** | **Long** | The ID of the referral that was being evaluated at the time of the rule failure. |  [optional] |
|**referralValue** | **String** | The code of the referral that was being evaluated at the time of the rule failure. |  [optional] |
|**rewardId** | **Long** | The ID of the reward that was being evaluated at the time of the rule failure. |  [optional] |
|**rewardIntegrationId** | **String** | The integration ID of the reward that was being evaluated at the time of the rule failure. |  [optional] |
|**ruleIndex** | **Long** | The index of the rule that failed within the ruleset. |  |
|**ruleName** | **String** | The name of the rule that failed within the ruleset. |  |
|**conditionIndex** | **Long** | The index of the condition that failed. |  [optional] |
|**effectIndex** | **Long** | The index of the effect that failed. |  [optional] |
|**details** | **String** | More details about the failure. |  [optional] |
|**evaluationGroupID** | **Long** | The ID of the evaluation group. For more information, see [Managing campaign evaluation](https://docs.talon.one/docs/product/applications/managing-campaign-evaluation). |  [optional] |
|**evaluationGroupMode** | **String** | The evaluation mode of the evaluation group. For more information, see [Managing campaign evaluation](https://docs.talon.one/docs/product/applications/managing-campaign-evaluation). |  [optional] |
|**budgetAction** | **String** | The limitable action of the budget limit that was reached. For example: - &#x60;setDiscount&#x60; - &#x60;setDiscountEffect&#x60; - &#x60;createCoupon&#x60; - &#x60;redeemCoupon&#x60; - &#x60;createReferral&#x60; - &#x60;redeemReferral&#x60; - &#x60;createLoyaltyPoints&#x60; - &#x60;createLoyaltyPointsEffect&#x60; - &#x60;redeemLoyaltyPoints&#x60; - &#x60;redeemLoyaltyPointsEffect&#x60; - &#x60;awardGiveaway&#x60; - &#x60;customEffect&#x60; - &#x60;callApi&#x60; - &#x60;addFreeItemEffect&#x60;  |  [optional] |
|**budgetLimit** | **BigDecimal** | The configured budget limit that was reached. |  [optional] |
|**budgetCounter** | **BigDecimal** | The value of the budget counter at the time the limit was reached. |  [optional] |
|**budgetDelta** | **BigDecimal** | The value that the budget counter was about to be increased by when the budget limit was reached. Adding this value to &#x60;budgetCounter&#x60; will exceed &#x60;budgetLimit&#x60;. |  [optional] |
|**budgetEntities** | [**List&lt;BudgetEntitiesEnum&gt;**](#List&lt;BudgetEntitiesEnum&gt;) | The entities that the reached budget limit applies to. |  [optional] |



## Enum: List&lt;BudgetEntitiesEnum&gt;

| Name | Value |
|---- | -----|
| CAMPAIGN | &quot;Campaign&quot; |
| COUPON | &quot;Coupon&quot; |
| REFERRAL | &quot;Referral&quot; |
| PROFILE | &quot;Profile&quot; |
| IDENTIFIER | &quot;Identifier&quot; |
| STORE | &quot;Store&quot; |
| SESSION | &quot;Session&quot; |



