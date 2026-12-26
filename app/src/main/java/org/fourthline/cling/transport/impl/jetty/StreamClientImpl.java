package org.fourthline.cling.transport.impl.jetty;

import p_0008.O_0001;
import p_0024.O_0004;
import com.bumptech.glide.O_0003;
import java.io.UnsupportedEncodingException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.eclipse.jetty.client.O_0008;
import org.eclipse.jetty.client.O_0014;
import org.eclipse.jetty.client.O_0013;
import org.eclipse.jetty.http.O_0007;
import org.eclipse.jetty.http.O_0012;
import org.eclipse.jetty.http.O_0016;
import org.fourthline.cling.model.message.StreamRequestMessage;
import org.fourthline.cling.model.message.StreamResponseMessage;
import org.fourthline.cling.model.message.UpnpHeaders;
import org.fourthline.cling.model.message.UpnpMessage;
import org.fourthline.cling.model.message.UpnpRequest;
import org.fourthline.cling.model.message.UpnpResponse;
import org.fourthline.cling.model.message.header.ContentTypeHeader;
import org.fourthline.cling.model.message.header.UpnpHeader;
import org.fourthline.cling.transport.spi.AbstractStreamClient;
import org.fourthline.cling.transport.spi.InitializationException;
import org.fourthline.cling.transport.spi.StreamClient;
import org.seamless.util.O_0002;

/* JADX INFO: loaded from: classes2.dex */
public class StreamClientImpl extends AbstractStreamClient<StreamClientConfigurationImpl, StreamClientImpl.HttpContentExchange> {
    private static final Logger log = Logger.getLogger(StreamClient.class.getName());
    protected final O_0014 client;
    protected final StreamClientConfigurationImpl configuration;

    public static class HttpContentExchange extends O_0008 {
        protected final O_0014 client;
        protected final StreamClientConfigurationImpl configuration;
        protected Throwable exception;
        protected final StreamRequestMessage requestMessage;

        public HttpContentExchange(StreamClientConfigurationImpl streamClientConfigurationImpl, O_0014 o_0014, StreamRequestMessage streamRequestMessage) {
            super(0);
            this.configuration = streamClientConfigurationImpl;
            this.client = o_0014;
            this.requestMessage = streamRequestMessage;
            applyRequestURLMethod();
            applyRequestHeaders();
            applyRequestBody();
        }

        public void applyRequestBody() {
            if (getRequestMessage().hasBody()) {
                if (getRequestMessage().getBodyType() == UpnpMessage.BodyType.STRING) {
                    if (StreamClientImpl.log.isLoggable(Level.FINE)) {
                        StreamClientImpl.log.fine("Writing textual request body: " + getRequestMessage());
                    }
                    O_0002 value = getRequestMessage().getContentTypeHeader() != null ? getRequestMessage().getContentTypeHeader().getValue() : ContentTypeHeader.DEFAULT_CONTENT_TYPE_UTF8;
                    String contentTypeCharset = getRequestMessage().getContentTypeCharset() != null ? getRequestMessage().getContentTypeCharset() : "UTF-8";
                    setRequestContentType(value.toString());
                    try {
                        O_0004 o_0004 = new O_0004(getRequestMessage().getBodyString(), contentTypeCharset);
                        setRequestHeader("Content-Length", String.valueOf(o_0004.O_0020()));
                        setRequestContent(o_0004);
                        return;
                    } catch (UnsupportedEncodingException e) {
                        throw new RuntimeException(O_0001.O_0029("Unsupported character encoding: ", contentTypeCharset), e);
                    }
                }
                if (StreamClientImpl.log.isLoggable(Level.FINE)) {
                    StreamClientImpl.log.fine("Writing binary request body: " + getRequestMessage());
                }
                if (getRequestMessage().getContentTypeHeader() == null) {
                    throw new RuntimeException("Missing content type header in request message: " + this.requestMessage);
                }
                setRequestContentType(getRequestMessage().getContentTypeHeader().getValue().toString());
                O_0004 o_00042 = new O_0004(getRequestMessage().getBodyBytes());
                setRequestHeader("Content-Length", String.valueOf(o_00042.O_0020()));
                setRequestContent(o_00042);
            }
        }

        public void applyRequestHeaders() {
            UpnpHeaders headers = getRequestMessage().getHeaders();
            if (StreamClientImpl.log.isLoggable(Level.FINE)) {
                StreamClientImpl.log.fine("Writing headers on HttpContentExchange: " + headers.size());
            }
            UpnpHeader.Type type = UpnpHeader.Type.USER_AGENT;
            if (!headers.containsKey(type)) {
                setRequestHeader(type.getHttpName(), getConfiguration().getUserAgentValue(getRequestMessage().getUdaMajorVersion(), getRequestMessage().getUdaMinorVersion()));
            }
            for (Map.Entry<String, List<String>> entry : headers.entrySet()) {
                for (String str : entry.getValue()) {
                    String key = entry.getKey();
                    if (StreamClientImpl.log.isLoggable(Level.FINE)) {
                        StreamClientImpl.log.fine("Setting header '" + key + "': " + str);
                    }
                    addRequestHeader(key, str);
                }
            }
        }

        public void applyRequestURLMethod() {
            UpnpRequest operation = getRequestMessage().getOperation();
            if (StreamClientImpl.log.isLoggable(Level.FINE)) {
                StreamClientImpl.log.fine("Preparing HTTP request message with method '" + operation.getHttpMethodName() + "': " + getRequestMessage());
            }
            setURL(operation.getURI().toString());
            setMethod(operation.getHttpMethodName());
        }

        public StreamResponseMessage createResponse() {
            ArrayList arrayList;
            UpnpResponse upnpResponse = new UpnpResponse(getResponseStatus(), UpnpResponse.Status.getByStatusCode(getResponseStatus()).getStatusMsg());
            if (StreamClientImpl.log.isLoggable(Level.FINE)) {
                StreamClientImpl.log.fine("Received response: " + upnpResponse);
            }
            StreamResponseMessage streamResponseMessage = new StreamResponseMessage(upnpResponse);
            UpnpHeaders upnpHeaders = new UpnpHeaders();
            O_0012 responseFields = getResponseFields();
            responseFields.getClass();
            ArrayList<O_0007> arrayList2 = responseFields.f4315O_0001;
            ArrayList<String> arrayList3 = new ArrayList(arrayList2.size());
            for (O_0007 o_0007 : arrayList2) {
                if (o_0007 != null) {
                    arrayList3.add(p_0024.O_0012.O_0003(o_0007.f4303O_0001));
                }
            }
            for (String str : arrayList3) {
                O_0007 o_0007O_0005 = responseFields.O_0005(str);
                if (o_0007O_0005 == null) {
                    arrayList = null;
                } else {
                    ArrayList arrayList4 = new ArrayList();
                    while (o_0007O_0005 != null) {
                        arrayList4.add(p_0024.O_0012.O_0003(o_0007O_0005.f4304O_0002));
                        o_0007O_0005 = o_0007O_0005.f4305O_0003;
                    }
                    arrayList = arrayList4;
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    upnpHeaders.add(str, (String) it.next());
                }
            }
            streamResponseMessage.setHeaders(upnpHeaders);
            byte[] responseContentBytes = getResponseContentBytes();
            if (responseContentBytes != null && responseContentBytes.length > 0 && streamResponseMessage.isContentTypeMissingOrText()) {
                if (StreamClientImpl.log.isLoggable(Level.FINE)) {
                    StreamClientImpl.log.fine("Response contains textual entity body, converting then setting string on message");
                }
                try {
                    streamResponseMessage.setBodyCharacters(responseContentBytes);
                } catch (UnsupportedEncodingException e) {
                    throw new RuntimeException("Unsupported character encoding: " + e, e);
                }
            } else if (responseContentBytes != null && responseContentBytes.length > 0) {
                if (StreamClientImpl.log.isLoggable(Level.FINE)) {
                    StreamClientImpl.log.fine("Response contains binary entity body, setting bytes on message");
                }
                streamResponseMessage.setBody(UpnpMessage.BodyType.BYTES, responseContentBytes);
            } else if (StreamClientImpl.log.isLoggable(Level.FINE)) {
                StreamClientImpl.log.fine("Response did not contain entity body");
            }
            if (StreamClientImpl.log.isLoggable(Level.FINE)) {
                StreamClientImpl.log.fine("Response message complete: " + streamResponseMessage);
            }
            return streamResponseMessage;
        }

        public StreamClientConfigurationImpl getConfiguration() {
            return this.configuration;
        }

        public StreamRequestMessage getRequestMessage() {
            return this.requestMessage;
        }

        @Override // org.eclipse.jetty.client.O_0016
        public void onConnectionFailed(Throwable th) {
            StreamClientImpl.log.log(Level.WARNING, "HTTP connection failed: " + this.requestMessage, O_0003.O_0018(th));
        }

        @Override // org.eclipse.jetty.client.O_0016
        public void onException(Throwable th) {
            StreamClientImpl.log.log(Level.WARNING, "HTTP request failed: " + this.requestMessage, O_0003.O_0018(th));
        }
    }

    public StreamClientImpl(StreamClientConfigurationImpl streamClientConfigurationImpl) {
        this.configuration = streamClientConfigurationImpl;
        log.info("Starting Jetty HttpClient...");
        O_0014 o_0014 = new O_0014();
        this.client = o_0014;
        p_0102.O_0001 o_0001 = new p_0102.O_0001(getConfiguration().getRequestExecutorService()) { // from class: org.fourthline.cling.transport.impl.jetty.StreamClientImpl.1
            @Override // org.eclipse.jetty.util.component.O_0001
            public void doStop() {
            }
        };
        o_0014.O_0004(o_0014.f4231O_0007);
        o_0014.f4231O_0007 = o_0001;
        o_0014.O_0014(o_0001);
        o_0014.f4234O_0013 = (streamClientConfigurationImpl.getTimeoutSeconds() + 5) * 1000;
        o_0014.f4235O_0004 = (streamClientConfigurationImpl.getTimeoutSeconds() + 5) * 1000;
        streamClientConfigurationImpl.getRequestRetryCount();
        try {
            o_0014.start();
        } catch (Exception e) {
            throw new InitializationException(androidx.media3.common.O_0003.O_0003("Could not start Jetty HTTP client: ", e), e);
        }
    }

    @Override // org.fourthline.cling.transport.spi.AbstractStreamClient
    public boolean logExecutionException(Throwable th) {
        return false;
    }

    @Override // org.fourthline.cling.transport.spi.StreamClient
    public void stop() {
        try {
            this.client.stop();
        } catch (Exception e) {
            log.info("Error stopping HTTP client: " + e);
        }
    }

    @Override // org.fourthline.cling.transport.spi.AbstractStreamClient
    public void abort(HttpContentExchange httpContentExchange) {
        httpContentExchange.cancel();
    }

    @Override // org.fourthline.cling.transport.spi.AbstractStreamClient
    public Callable<StreamResponseMessage> createCallable(final StreamRequestMessage streamRequestMessage, final HttpContentExchange httpContentExchange) {
        return new Callable<StreamResponseMessage>() { // from class: org.fourthline.cling.transport.impl.jetty.StreamClientImpl.2
            @Override // java.util.concurrent.Callable
            public StreamResponseMessage call() throws UnknownHostException {
                if (StreamClientImpl.log.isLoggable(Level.FINE)) {
                    StreamClientImpl.log.fine("Sending HTTP request: " + streamRequestMessage);
                }
                O_0014 o_0014 = StreamClientImpl.this.client;
                HttpContentExchange httpContentExchange2 = httpContentExchange;
                o_0014.getClass();
                boolean zO_0006 = O_0016.f4363O_0002.O_0006(httpContentExchange2.getScheme());
                org.eclipse.jetty.client.O_0003 address = httpContentExchange2.getAddress();
                if (address == null) {
                    throw new UnknownHostException("Remote socket address cannot be null.");
                }
                ConcurrentHashMap concurrentHashMap = o_0014.f4230O_0010;
                O_0013 o_0013 = (O_0013) concurrentHashMap.get(address);
                if (o_0013 == null) {
                    o_0013 = new O_0013(o_0014, address, zO_0006, o_0014.f4238O_0016);
                    O_0013 o_00132 = (O_0013) concurrentHashMap.putIfAbsent(address, o_0013);
                    if (o_00132 != null) {
                        o_0013 = o_00132;
                    }
                }
                o_0013.O_0008(httpContentExchange2);
                int iWaitForDone = httpContentExchange.waitForDone();
                if (iWaitForDone == 7) {
                    try {
                        return httpContentExchange.createResponse();
                    } catch (Throwable th) {
                        StreamClientImpl.log.log(Level.WARNING, "Error reading response: " + streamRequestMessage, O_0003.O_0018(th));
                        return null;
                    }
                }
                if (iWaitForDone == 11 || iWaitForDone == 9) {
                    return null;
                }
                StreamClientImpl.log.warning("Unhandled HTTP exchange status: " + iWaitForDone);
                return null;
            }
        };
    }

    @Override // org.fourthline.cling.transport.spi.AbstractStreamClient
    public HttpContentExchange createRequest(StreamRequestMessage streamRequestMessage) {
        return new HttpContentExchange(getConfiguration(), this.client, streamRequestMessage);
    }

    @Override // org.fourthline.cling.transport.spi.StreamClient
    public StreamClientConfigurationImpl getConfiguration() {
        return this.configuration;
    }
}
