

# LoyaltyTransactionReference

An addition transaction referenced by a deduction, with the points taken from it.

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
|**transactionUUID** | **UUID** | The identifier of the addition transaction in the loyalty ledger. |  |
|**amount** | **BigDecimal** | The number of points deducted from this addition transaction. |  |
|**created** | **OffsetDateTime** | The timestamp when the addition transaction was created. |  |
|**expiryDate** | **OffsetDateTime** | The expiry date of the points in the addition transaction. This property is  returned only when the points have an expiry date.  |  [optional] |



