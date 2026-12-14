

# ScalarCheckAttributeBlock

Variant of `CheckAttributeBlock` for operators that compare an attribute against a single value.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**operator** | [**OperatorEnum**](#OperatorEnum) | The comparison operator applied to the attribute. |  [optional] |
|**value** | **Object** | The comparison value for this operator. To compare only some parts of a time, use a &#x60;MaskedTime&#x60; object with &#x60;equals&#x60; or &#x60;not(equals)&#x60;, or a list of them with &#x60;oneOf&#x60; or &#x60;not(oneOf)&#x60;. With &#x60;equals&#x60; or &#x60;not(equals)&#x60;, an RFC3339 timestamp matches on the date only. |  |



## Enum: OperatorEnum

| Name | Value |
|---- | -----|
| EQUALS | &quot;equals&quot; |
| NOT_EQUALS_ | &quot;not(equals)&quot; |
| LESS_THAN | &quot;lessThan&quot; |
| LESS_THAN_OR_EQUAL | &quot;lessThanOrEqual&quot; |
| GREATER_THAN | &quot;greaterThan&quot; |
| GREATER_THAN_OR_EQUAL | &quot;greaterThanOrEqual&quot; |
| CONTAINS | &quot;contains&quot; |
| NOT_CONTAINS_ | &quot;not(contains)&quot; |
| MATCHES_REGEXP | &quot;matchesRegexp&quot; |
| STARTS_WITH | &quot;startsWith&quot; |
| ENDS_WITH | &quot;endsWith&quot; |
| ONE_OF | &quot;oneOf&quot; |
| NOT_ONE_OF_ | &quot;not(oneOf)&quot; |
| IN_COLLECTION | &quot;inCollection&quot; |
| NOT_IN_COLLECTION_ | &quot;not(inCollection)&quot; |
| AFTER | &quot;after&quot; |
| BEFORE | &quot;before&quot; |



