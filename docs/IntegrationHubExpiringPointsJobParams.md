

# IntegrationHubExpiringPointsJobParams

The parameters of an `expiring_points` job. The job processes the events in the window `(after, before]`: `after` is exclusive and `before` is inclusive. 

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**loyaltyProgramId** | **Long** | The ID of the loyalty program the job runs for. |  |
|**subledgerId** | **String** | The ID of the subledger the job runs for. When not set, the job runs for all subledgers. An empty string selects the main ledger.  |  [optional] |
|**minimumPoints** | **BigDecimal** | Only ledger entries with more than this number of points are included. Defaults to 0.  |  [optional] |
|**after** | **OffsetDateTime** | The exclusive lower bound of the event window. |  |
|**before** | **OffsetDateTime** | The inclusive upper bound of the event window. Must be later than &#x60;after&#x60;.  |  |



