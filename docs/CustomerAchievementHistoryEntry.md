

# CustomerAchievementHistoryEntry


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**status** | [**StatusEnum**](#StatusEnum) | The status of the customer&#39;s progress in the achievement:  - &#x60;inprogress&#x60;: The customer has started the achievement and has not yet   reached the target. - &#x60;completed&#x60;: The customer has reached the target. - &#x60;expired&#x60;: The period ended before the customer reached the target. - &#x60;not_started&#x60;: The customer has not started the achievement yet, or the previous period of a recurring achievement has ended and they have not made progress in the new period yet.  |  |
|**progress** | **BigDecimal** | The current progress of the customer in the achievement. |  |
|**startDate** | **OffsetDateTime** | Timestamp at which the customer started the achievement. |  [optional] |
|**completionDate** | **OffsetDateTime** | Timestamp at which point the customer completed the achievement. |  [optional] |
|**endDate** | **OffsetDateTime** | Timestamp at which point the achievement ends and resets for the customer. |  [optional] |
|**progressTrackerId** | **Long** | The ID of the customer&#39;s progress tracker for this achievement. |  |



## Enum: StatusEnum

| Name | Value |
|---- | -----|
| INPROGRESS | &quot;inprogress&quot; |
| COMPLETED | &quot;completed&quot; |
| EXPIRED | &quot;expired&quot; |
| NOT_STARTED | &quot;not_started&quot; |



