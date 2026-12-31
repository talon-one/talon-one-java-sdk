

# IntegrationHubMarketplaceInstance


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** | The ID of the instance in the Integration Hub. |  |
|**name** | **String** | The name of the instance. |  |
|**enabled** | **Boolean** | Indicates whether the instance is enabled. |  |
|**configState** | [**ConfigStateEnum**](#ConfigStateEnum) | The configuration progress of the instance. |  |
|**createdAt** | **OffsetDateTime** | Time when the instance was created. |  [optional] |
|**lastDeployedAt** | **OffsetDateTime** | Time when the instance was last deployed. Absent if it was never deployed. |  [optional] |
|**integrationId** | **String** | The ID of the integration version that the instance runs. |  |
|**integrationVersionNumber** | **Long** | The version number of the integration that the instance runs. |  |



## Enum: ConfigStateEnum

| Name | Value |
|---- | -----|
| NEEDS_INSTANCE_CONFIGURATION | &quot;NEEDS_INSTANCE_CONFIGURATION&quot; |
| NEEDS_USER_LEVEL_CONFIGURATION | &quot;NEEDS_USER_LEVEL_CONFIGURATION&quot; |
| FULLY_CONFIGURED | &quot;FULLY_CONFIGURED&quot; |



