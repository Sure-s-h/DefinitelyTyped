import com.sap.gateway.ip.core.customdev.util.Message

/* Playwright E2E: health/status endpoint */
def Message processData(Message message) {
    message.setHeader('Content-Type', 'application/json')
    message.setBody('{"status":"UP","flow":"PW_Status_Check","timestamp":"' + new Date().format("yyyy-MM-dd'T'HH:mm:ss'Z'", TimeZone.getTimeZone('UTC')) + '"}')
    return message
}
