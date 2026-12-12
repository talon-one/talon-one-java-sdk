

# OfTypeCheckEventBlock


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** | Unique identifier for this block. |  [optional] [readonly] |
|**type** | [**TypeEnum**](#TypeEnum) | A block discriminator of type &#x60;checkEvent&#x60;. |  |
|**tags** | **List&lt;String&gt;** | Semantic labels attached to this block. |  [optional] [readonly] |
|**operator** | [**OperatorEnum**](#OperatorEnum) | The operator applied to the event. Must be &#x60;ofType&#x60;. |  |
|**eventType** | **String** | The event type to check against. |  |
|**matchers** | [**List&lt;Block&gt;**](Block.md) | Conditions on the event&#39;s attributes. All must pass. A bare &#x60;attribute&#x60; name refers to an event attribute. In requests, each must be a &#x60;checkAttribute&#x60; block without &#x60;onFailure&#x60;. |  [optional] |
|**onFailure** | [**List&lt;Block&gt;**](Block.md) | Promotion blocks evaluated when this block fails or returns false. |  [optional] |



## Enum: TypeEnum

| Name | Value |
|---- | -----|
| CHECK_EVENT | &quot;checkEvent&quot; |



## Enum: OperatorEnum

| Name | Value |
|---- | -----|
| OF_TYPE | &quot;ofType&quot; |



