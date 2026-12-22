import com.sap.gateway.ip.core.customdev.util.Message

/* Playwright E2E: stamps order headers and returns an acknowledgement */
def Message processData(Message message) {
    def body = message.getBody(String) ?: ''
    message.setHeader('PW-Flow', 'PW_Order_Inbound')
    message.setHeader('PW-ReceivedAt', new Date().format("yyyy-MM-dd'T'HH:mm:ss'Z'", TimeZone.getTimeZone('UTC')))
    message.setHeader('Content-Type', 'application/json')
    message.setBody('{"status":"RECEIVED","flow":"PW_Order_Inbound","payloadLength":' + body.length() + '}')
    return message
}
