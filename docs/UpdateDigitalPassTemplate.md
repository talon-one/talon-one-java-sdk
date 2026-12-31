

# UpdateDigitalPassTemplate


## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**name** | **String** | The name of the digital pass template. |  |
|**body** | **Map&lt;String, Object&gt;** | The complete digital pass template configuration replacing the existing body. It contains the following required properties:  - &#x60;version&#x60;: The template format version. Currently only &#x60;1&#x60; is supported. - &#x60;variables&#x60;: The dynamic variables used in the template. - &#x60;assets&#x60;: The named static assets available to the template. - &#x60;payload&#x60;: The platform-specific pass configuration.  |  |



