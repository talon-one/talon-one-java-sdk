

# IntegrationHubMarketplaceCustomerConnection


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** | The ID of the customer connection. |  |
|**name** | **String** | The name of the customer connection. |  |
|**scopedConfigVariableId** | **String** | The ID of the customer connection type. |  |
|**scopedConfigVariableKey** | **String** | The name of the customer connection type. |  [optional] |
|**status** | **String** | The status of an OAuth 2.0 connection, for example &#x60;PENDING&#x60; or &#x60;ACTIVE&#x60;. |  [optional] |
|**authorizeUrl** | **String** | The URL to open to authorize an OAuth 2.0 connection. |  [optional] |
|**inputs** | [**List&lt;IntegrationHubMarketplaceInput&gt;**](IntegrationHubMarketplaceInput.md) | The current values of the inputs of the connection. Secret values are never returned. |  |



