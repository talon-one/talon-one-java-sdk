

# IntegrationHubMarketplaceConfigVariable


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**id** | **String** | The ID of the instance configuration variable. |  |
|**key** | **String** | The key of the configuration variable, used by page elements and when saving values. |  |
|**dataType** | **String** | The data type of the configuration variable, for example &#x60;STRING&#x60;, &#x60;BOOLEAN&#x60;, &#x60;PICKLIST&#x60; or &#x60;CONNECTION&#x60;. |  |
|**description** | **String** | The help text of the configuration variable. |  [optional] |
|**header** | **String** | The heading shown above the configuration variable. |  [optional] |
|**defaultValue** | **String** | The default value of the configuration variable. |  [optional] |
|**collectionType** | **String** | The collection type of the configuration variable, if it holds several values. |  [optional] |
|**orgOnly** | **Boolean** | Indicates whether only the organization can set the configuration variable. |  [optional] |
|**pickList** | **List&lt;String&gt;** | The allowed values of a &#x60;PICKLIST&#x60; configuration variable. |  [optional] |
|**meta** | **Object** | Additional display settings of the configuration variable, as defined in the Integration Hub. |  [optional] |
|**value** | **String** | The current value of the configuration variable. |  [optional] |
|**status** | **String** | The status of a &#x60;CONNECTION&#x60; configuration variable, for example &#x60;PENDING&#x60; or &#x60;ACTIVE&#x60;. |  [optional] |
|**authorizeUrl** | **String** | The URL to open to authorize an OAuth 2.0 connection. |  [optional] |
|**inputs** | [**List&lt;IntegrationHubMarketplaceInput&gt;**](IntegrationHubMarketplaceInput.md) | The current values of the inputs of a &#x60;CONNECTION&#x60; configuration variable. |  [optional] |
|**connection** | [**IntegrationHubMarketplaceConnection**](IntegrationHubMarketplaceConnection.md) |  |  [optional] |
|**customerConnectionId** | **String** | The ID of the customer connection linked to the configuration variable. |  [optional] |
|**dataSourceId** | **String** | The ID of the data source that provides the options of the configuration variable. |  [optional] |
|**dataSourceType** | **String** | The type of content that the data source returns, for example &#x60;picklist&#x60; or &#x60;jsonForm&#x60;. |  [optional] |



