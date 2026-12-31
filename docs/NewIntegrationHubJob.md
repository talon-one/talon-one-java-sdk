

# NewIntegrationHubJob

The parameters of an asynchronous integration hub delivery job. The `type` field picks the job type and the shape of `params`. 

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**type** | [**TypeEnum**](#TypeEnum) | The type of integration hub job. |  |
|**batchSize** | **Long** | The number of events processed per batch. |  [optional] |
|**params** | [**IntegrationHubExpiringPointsJobParams**](IntegrationHubExpiringPointsJobParams.md) |  |  |



## Enum: TypeEnum

| Name | Value |
|---- | -----|
| EXPIRING_POINTS | &quot;expiring_points&quot; |



