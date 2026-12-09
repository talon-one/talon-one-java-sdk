

# WithinCheckAttributeBlock1Start

The start of the range for `within` and `not(within)`. A time (RFC3339 timestamp, attribute reference, or relative or rounded time object) or a `MaskedTime` object. The values for `start` and `end` must both be times, or both be `MaskedTime` objects with the same `components`, either `[\"month\", \"day\"]` or `[\"hour\", \"minute\"]`. With `[\"hour\", \"minute\"]`, `time` must be an RFC3339 timestamp.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**time** | **Object** | The time to compare. |  |
|**components** | **List&lt;String&gt;** | The parts of &#x60;time&#x60; to compare: &#x60;year&#x60;, &#x60;month&#x60;, &#x60;day&#x60;, &#x60;hour&#x60; or &#x60;minute&#x60;. &#x60;equals&#x60; and &#x60;not(equals)&#x60; also accept &#x60;second&#x60; unless &#x60;timezoneInsensitive&#x60; is &#x60;true&#x60;. A day-of-week &#x60;attribute&#x60; uses &#x60;dayOfWeek&#x60;. |  |



