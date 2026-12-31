

# DigitalPassTemplate


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**templateId** | **UUID** | The ID of the digital pass template. |  |
|**loyaltyProgramId** | **Long** | The ID of the loyalty program the digital pass template belongs to. |  |
|**name** | **String** | The name of the digital pass template. |  |
|**platform** | [**PlatformEnum**](#PlatformEnum) | The wallet platform of the digital pass template. |  |
|**status** | [**StatusEnum**](#StatusEnum) | The status of the digital pass template.  An archived template cannot be used to generate new digital passes.  |  |
|**body** | **Map&lt;String, Object&gt;** | The digital pass template configuration, including its version, variables, assets, and platform-specific payload.  |  |
|**createdAt** | **OffsetDateTime** | The date and time the digital pass template was created. |  |
|**updatedAt** | **OffsetDateTime** | The date and time the digital pass template was last updated. |  |



## Enum: PlatformEnum

| Name | Value |
|---- | -----|
| APPLE | &quot;apple&quot; |
| GOOGLE | &quot;google&quot; |



## Enum: StatusEnum

| Name | Value |
|---- | -----|
| ACTIVE | &quot;active&quot; |
| ARCHIVED | &quot;archived&quot; |



