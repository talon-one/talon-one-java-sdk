

# WithinCheckAttributeBlock

Variant of `CheckAttributeBlock` for the `within` and `not(within)` operators, which require both a start and end value.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**operator** | [**OperatorEnum**](#OperatorEnum) | The range comparison operator. Must be &#x60;within&#x60; or &#x60;not(within)&#x60;. |  [optional] |
|**start** | [**WithinCheckAttributeBlockStart**](WithinCheckAttributeBlockStart.md) |  |  |
|**end** | [**WithinCheckAttributeBlockEnd**](WithinCheckAttributeBlockEnd.md) |  |  |
|**startInclusive** | **Boolean** | Whether the range for &#x60;within&#x60; and &#x60;not(within)&#x60; includes &#x60;start&#x60;. Must be &#x60;true&#x60; for &#x60;MaskedTime&#x60; bounds and &#x60;false&#x60; otherwise. Defaults to the required value. |  [optional] |
|**endInclusive** | **Boolean** | Whether the range for &#x60;within&#x60; and &#x60;not(within)&#x60; includes &#x60;end&#x60;. Must be &#x60;true&#x60; for &#x60;MaskedTime&#x60; bounds and &#x60;false&#x60; otherwise. Defaults to the required value. |  [optional] |
|**timezoneInsensitive** | **Boolean** | Only &#x60;false&#x60; is valid for &#x60;within&#x60; and &#x60;not(within)&#x60;. Omitting it has the same effect. |  [optional] |



## Enum: OperatorEnum

| Name | Value |
|---- | -----|
| WITHIN | &quot;within&quot; |
| NOT_WITHIN_ | &quot;not(within)&quot; |



