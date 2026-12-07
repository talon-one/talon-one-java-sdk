

# MaskedTime

A time and the parts of it to compare. Use it as the `value` of `equals` or `not(equals)`, as list items with the same components for `oneOf` or `not(oneOf)`, or as both bounds of `within` or `not(within)`. For a day-of-week check, use it as the `attribute` of `oneOf` or `not(oneOf)`.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**time** | **Object** | The time to compare. |  |
|**components** | **List&lt;String&gt;** | The parts of &#x60;time&#x60; to compare: &#x60;year&#x60;, &#x60;month&#x60;, &#x60;day&#x60;, &#x60;hour&#x60; or &#x60;minute&#x60;. &#x60;equals&#x60; and &#x60;not(equals)&#x60; also accept &#x60;second&#x60; unless &#x60;timezoneInsensitive&#x60; is &#x60;true&#x60;. A day-of-week &#x60;attribute&#x60; uses &#x60;dayOfWeek&#x60;. |  |



