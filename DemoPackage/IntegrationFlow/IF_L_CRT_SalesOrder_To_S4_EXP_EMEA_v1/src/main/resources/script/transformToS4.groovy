import com.sap.gateway.ip.core.customdev.util.Message
import groovy.json.JsonSlurper
import groovy.json.JsonOutput

def Message processData(Message message) {

    def reader = message.getBody(java.io.Reader.class)
    def json = new JsonSlurper().parse(reader)

    // The sales organisation comes from the order channel (header SalesOrg)
    def salesOrg = message.getHeaders().get("SalesOrg")
    if (!salesOrg) {
        throw new IllegalStateException("Header SalesOrg is not set; cannot map EMEA sales order " + json.orderId + " to S/4HANA")
    }

    def target = [
        SalesOrderType: "OR",
        SalesOrganization: salesOrg,
        DistributionChannel: json.distributionChannel ?: "10",
        OrganizationDivision: json.division ?: "00",
        SoldToParty: json.customerId,
        PurchaseOrderByCustomer: json.orderId,
        to_Item: json.items.collect { item ->
            [
                SalesOrderItem: item.itemNo ?: "",
                Material: item.materialCode,
                RequestedQuantity: String.valueOf(item.quantity),
                RequestedQuantityUnit: item.uom ?: "EA",
                Plant: item.plant
            ]
        }
    ]

    message.setBody(JsonOutput.toJson(target))
    return message
}
