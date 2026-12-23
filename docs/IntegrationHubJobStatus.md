

# IntegrationHubJobStatus


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**status** | [**StatusEnum**](#StatusEnum) | The status of the job. |  |
|**eventCount** | **Long** | The number of events the job emitted. Only set when &#x60;status&#x60; is &#x60;done&#x60;, and &#x60;0&#x60; when the job found no events.  |  [optional] |



## Enum: StatusEnum

| Name | Value |
|---- | -----|
| QUEUED | &quot;queued&quot; |
| IN_PROGRESS | &quot;in_progress&quot; |
| DONE | &quot;done&quot; |
| FAILED | &quot;failed&quot; |



