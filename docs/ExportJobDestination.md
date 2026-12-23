

# ExportJobDestination

Identifies where an export job writes its output. The `type` field selects the destination.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**type** | [**TypeEnum**](#TypeEnum) | Identifies a local file destination. |  |
|**compression** | **ExportJobDestinationCompression** |  |  [optional] |
|**path** | **String** | Directory on the exporter host where the file is written. |  |
|**bucket** | **String** | Amazon S3 bucket where the export is written. |  |



## Enum: TypeEnum

| Name | Value |
|---- | -----|
| FILE | &quot;file&quot; |
| GCS | &quot;gcs&quot; |
| S3 | &quot;s3&quot; |



