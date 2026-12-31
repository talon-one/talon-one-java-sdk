

# IntegrationHubMarketplaceConnection


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**key** | **String** | The key of the connection type. |  |
|**label** | **String** | The label of the connection type. |  |
|**oauth2Type** | **String** | The OAuth 2.0 grant type. Absent for connections that do not use OAuth 2.0. |  [optional] |
|**inputs** | [**List&lt;IntegrationHubMarketplaceConnectionInput&gt;**](IntegrationHubMarketplaceConnectionInput.md) | The inputs that the user fills in for the connection. |  |
|**scopedConfigVariableId** | **String** | The ID of the customer connection type. Set when the configuration variable takes a customer connection, which the customer creates once and links to any number of instances with &#x60;customerConnectionId&#x60;. |  [optional] |
|**scope** | **String** | The scope of a customer connection type, for example &#x60;CUSTOMER&#x60;. |  [optional] |
|**managedBy** | **String** | Who manages the connections of a customer connection type, for example &#x60;CUSTOMER&#x60; or &#x60;ORG&#x60;. |  [optional] |



