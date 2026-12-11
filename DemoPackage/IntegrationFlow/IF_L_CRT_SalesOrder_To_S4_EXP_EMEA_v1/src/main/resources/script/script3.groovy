import com.sap.gateway.ip.core.customdev.util.Message
import groovy.json.JsonOutput

// Builds the EMEA test sales order that the timer sends every 2 minutes
def Message processData(Message message) {
    def now = new Date()
    def order = [
        orderId    : "EMEA-" + now.format("yyyyMMddHHmmss"),
        customerId : "17100001",
        orderDate  : now.format("yyyy-MM-dd"),
        currency   : "EUR",
        // Sales organisation now travels in the order payload
        salesOrg   : "1010",
        // Online channel discount: the channel decides the extra discount in S/4HANA
        salesChannel: "ONLINE",
        // Volume discount: S/4HANA applies the volume tier for the ordered quantity
        volumePricing: true,
        // Loyalty discount: S/4HANA applies the customer's loyalty tier
        loyaltyTier: "GOLD",
        // Promotion discount: S/4HANA applies the campaign promotion code
        promoCode: "WINTER",
        // Bundle discount: S/4HANA applies the bundle discount for the item count
        bundleItems: 3,
        items      : [[itemNo: "10", materialCode: "TG11", quantity: 2, uom: "EA", plant: "1010"]]
    ]
    message.setBody(JsonOutput.toJson(order))

    // Sales organisation of the EMEA order channel, read by the S/4HANA mapping
    message.setHeader("SalesOrg", "1010")
    return message
}
