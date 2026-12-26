package org.fourthline.cling.transport.impl;

import p_0065.O_0001;
import p_0065.O_0003;
import p_0104.O_0002;
import p_0087.O_0007;
import p_0087.O_0015;
import p_0087.O_0017;
import p_0087.O_0022;
import com.tencent.smtt.sdk.TbsListener;
import java.io.IOException;
import java.net.URI;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.eclipse.jetty.http.O_0009;
import org.fourthline.cling.model.message.Connection;
import org.fourthline.cling.model.message.StreamRequestMessage;
import org.fourthline.cling.model.message.StreamResponseMessage;
import org.fourthline.cling.model.message.UpnpHeaders;
import org.fourthline.cling.model.message.UpnpMessage;
import org.fourthline.cling.model.message.UpnpRequest;
import org.fourthline.cling.protocol.ProtocolFactory;
import org.fourthline.cling.transport.spi.UpnpStream;

/* JADX INFO: loaded from: classes2.dex */
public abstract class AsyncServletUpnpStream extends UpnpStream implements O_0003 {
    private static final Logger log = Logger.getLogger(UpnpStream.class.getName());
    protected final O_0001 asyncContext;
    protected final O_0002 request;
    protected StreamResponseMessage responseMessage;

    public AsyncServletUpnpStream(ProtocolFactory protocolFactory, O_0001 o_0001, O_0002 o_0002) {
        super(protocolFactory);
        this.asyncContext = o_0001;
        this.request = o_0002;
        ((O_0007) o_0001).O_0001(this);
    }

    public void complete() {
        try {
            ((O_0007) this.asyncContext).O_0003();
        } catch (IllegalStateException e) {
            log.info("Error calling servlet container's AsyncContext#complete() method: " + e);
        }
    }

    public abstract Connection createConnection();

    public O_0002 getRequest() {
        return this.request;
    }

    public p_0104.O_0003 getResponse() {
        O_0022 o_0022 = ((O_0007) this.asyncContext).f1893O_0001.f1877O_0011;
        if (o_0022 != null) {
            return o_0022;
        }
        throw new IllegalStateException("Couldn't get response from asynchronous context, already timed out");
    }

    @Override // p_0065.O_0003
    public void onComplete(p_0065.O_0002 o_0002) {
        Logger logger = log;
        if (logger.isLoggable(Level.FINER)) {
            logger.finer("Completed asynchronous processing of HTTP request: " + o_0002.f1670O_0001);
        }
        responseSent(this.responseMessage);
    }

    @Override // p_0065.O_0003
    public void onError(p_0065.O_0002 o_0002) {
        Logger logger = log;
        if (logger.isLoggable(Level.FINER)) {
            o_0002.getClass();
            logger.finer("Asynchronous processing of HTTP request error: null");
        }
        o_0002.getClass();
        responseException(null);
    }

    @Override // p_0065.O_0003
    public void onTimeout(p_0065.O_0002 o_0002) {
        Logger logger = log;
        if (logger.isLoggable(Level.FINER)) {
            logger.finer("Asynchronous processing of HTTP request timed out: " + o_0002.f1670O_0001);
        }
        responseException(new Exception("Asynchronous request timed out"));
    }

    public StreamRequestMessage readRequestMessage() throws IOException {
        Enumeration enumeration;
        String str = ((O_0017) getRequest()).f1918O_0013;
        String strO_0008 = ((O_0017) getRequest()).O_0008();
        Logger logger = log;
        if (logger.isLoggable(Level.FINER)) {
            logger.finer("Processing HTTP request: " + str + " " + strO_0008);
        }
        try {
            StreamRequestMessage streamRequestMessage = new StreamRequestMessage(UpnpRequest.Method.getByHttpName(str), URI.create(strO_0008));
            if (((UpnpRequest) streamRequestMessage.getOperation()).getMethod().equals(UpnpRequest.Method.UNKNOWN)) {
                throw new RuntimeException(p_0008.O_0001.O_0029("Method not supported: ", str));
            }
            streamRequestMessage.setConnection(createConnection());
            UpnpHeaders upnpHeaders = new UpnpHeaders();
            Enumeration enumeration2 = Collections.enumeration(((O_0017) getRequest()).f1910O_0006.f1872O_0007.f4316O_0002.keySet());
            while (enumeration2.hasMoreElements()) {
                String string = enumeration2.nextElement().toString();
                org.eclipse.jetty.http.O_0007 o_0007O_0005 = ((O_0017) getRequest()).f1910O_0006.f1872O_0007.O_0005(string);
                if (o_0007O_0005 == null) {
                    enumeration = Collections.enumeration(Collections.emptyList());
                } else {
                    O_0009 o_0009 = new O_0009();
                    o_0009.f4299O_0001 = o_0007O_0005;
                    enumeration = o_0009;
                }
                if (enumeration == null) {
                    enumeration = Collections.enumeration(Collections.EMPTY_LIST);
                }
                while (enumeration.hasMoreElements()) {
                    upnpHeaders.add(string, (String) enumeration.nextElement());
                }
            }
            streamRequestMessage.setHeaders(upnpHeaders);
            O_0015 o_0015O_0006 = null;
            try {
                o_0015O_0006 = ((O_0017) getRequest()).O_0006();
                byte[] bArrO_0001 = p_0168.O_0003.O_0001(o_0015O_0006);
                o_0015O_0006.close();
                Logger logger2 = log;
                Level level = Level.FINER;
                if (logger2.isLoggable(level)) {
                    logger2.finer("Reading request body bytes: " + bArrO_0001.length);
                }
                if (bArrO_0001.length > 0 && streamRequestMessage.isContentTypeMissingOrText()) {
                    if (logger2.isLoggable(level)) {
                        logger2.finer("Request contains textual entity body, converting then setting string on message");
                    }
                    streamRequestMessage.setBodyCharacters(bArrO_0001);
                } else if (bArrO_0001.length > 0) {
                    if (logger2.isLoggable(level)) {
                        logger2.finer("Request contains binary entity body, setting bytes on message");
                    }
                    streamRequestMessage.setBody(UpnpMessage.BodyType.BYTES, bArrO_0001);
                } else if (logger2.isLoggable(level)) {
                    logger2.finer("Request did not contain entity body");
                }
                return streamRequestMessage;
            } catch (Throwable th) {
                if (o_0015O_0006 != null) {
                    o_0015O_0006.close();
                }
                throw th;
            }
        } catch (IllegalArgumentException e) {
            throw new RuntimeException(p_0008.O_0001.O_0029("Invalid request URI: ", strO_0008), e);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            StreamRequestMessage requestMessage = readRequestMessage();
            Logger logger = log;
            Level level = Level.FINER;
            if (logger.isLoggable(level)) {
                logger.finer("Processing new request message: " + requestMessage);
            }
            StreamResponseMessage streamResponseMessageProcess = process(requestMessage);
            this.responseMessage = streamResponseMessageProcess;
            if (streamResponseMessageProcess != null) {
                if (logger.isLoggable(level)) {
                    logger.finer("Preparing HTTP response message: " + this.responseMessage);
                }
                writeResponseMessage(this.responseMessage);
            } else {
                if (logger.isLoggable(level)) {
                    logger.finer("Sending HTTP response status: 404");
                }
                getResponse().O_0014(TbsListener.ErrorCode.INFO_CORE_NOT_EXIST);
            }
        } catch (Throwable th) {
            try {
                Logger logger2 = log;
                logger2.info("Exception occurred during UPnP stream processing: " + th);
                Level level2 = Level.FINER;
                if (logger2.isLoggable(level2)) {
                    logger2.log(level2, "Cause: " + com.bumptech.glide.O_0003.O_0018(th), com.bumptech.glide.O_0003.O_0018(th));
                }
                if (getResponse().O_0012()) {
                    logger2.info("Could not return INTERNAL SERVER ERROR to client, response was already committed");
                } else {
                    logger2.finer("Response hasn't been committed, returning INTERNAL SERVER ERROR to client");
                    getResponse().O_0014(TbsListener.ErrorCode.INFO_CODE_MINIQB);
                }
                responseException(th);
            } finally {
                complete();
            }
        }
    }

    public void writeResponseMessage(StreamResponseMessage streamResponseMessage) throws IOException {
        Logger logger = log;
        if (logger.isLoggable(Level.FINER)) {
            logger.finer("Sending HTTP response status: " + streamResponseMessage.getOperation().getStatusCode());
        }
        getResponse().O_0014(streamResponseMessage.getOperation().getStatusCode());
        for (Map.Entry<String, List<String>> entry : streamResponseMessage.getHeaders().entrySet()) {
            Iterator<String> it = entry.getValue().iterator();
            while (it.hasNext()) {
                getResponse().O_0005(entry.getKey(), it.next());
            }
        }
        getResponse().O_0001("Date", System.currentTimeMillis());
        byte[] bodyBytes = streamResponseMessage.hasBody() ? streamResponseMessage.getBodyBytes() : null;
        int length = bodyBytes != null ? bodyBytes.length : -1;
        if (length > 0) {
            getResponse().O_0010(length);
            log.finer("Response message has body, writing bytes to stream...");
            p_0168.O_0003.O_0003(getResponse().O_0006(), bodyBytes);
        }
    }

    @Override // p_0065.O_0003
    public void onStartAsync(p_0065.O_0002 o_0002) {
    }
}
