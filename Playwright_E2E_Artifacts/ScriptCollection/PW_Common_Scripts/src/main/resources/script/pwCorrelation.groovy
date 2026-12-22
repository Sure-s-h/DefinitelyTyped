import com.sap.gateway.ip.core.customdev.util.Message

/* Playwright E2E shared script: copies a correlation id into a header and logs the payload size */
def Message processData(Message message) {
    def body = message.getBody(String) ?: ''
    def corr = message.getHeaders().get('X-Correlation-ID') ?: UUID.randomUUID().toString()
    message.setHeader('X-Correlation-ID', corr)
    message.setProperty('pwPayloadLength', body.length())
    def log = messageLogFactory.getMessageLog(message)
    log?.setStringProperty('PW-Correlation', corr)
    return message
}
