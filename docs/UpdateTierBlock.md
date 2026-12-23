

# UpdateTierBlock


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** | Unique identifier for this block. |  [optional] [readonly] |
|**type** | **String** | Identifies the block variant and determines which additional properties are present in it. |  |
|**tags** | **List&lt;String&gt;** | Semantic labels attached to this block. |  [optional] [readonly] |
|**operator** | [**OperatorEnum**](#OperatorEnum) | The action to perform. |  |
|**program** | [**UpdateTierBlock1Program**](UpdateTierBlock1Program.md) |  |  [optional] |
|**subledger** | **String** | The name of the subledger to update the tier in, if subledgers are enabled for the loyalty program. Can be empty if this block boosts the tier in the loyalty program&#39;s main ledger instead of a subledger. |  |
|**tier** | [**TierBlockReference**](TierBlockReference.md) | The tier to update. |  |
|**reason** | **String** | The reason for the tier update.  |  |
|**expiryDate** | **Object** | Expiration date of the loyalty tier boost. |  |



## Enum: OperatorEnum

| Name | Value |
|---- | -----|
| BOOST | &quot;boost&quot; |



