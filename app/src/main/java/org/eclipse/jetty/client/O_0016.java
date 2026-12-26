package org.eclipse.jetty.client;

import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.util.Properties;
import java.util.concurrent.atomic.AtomicInteger;
import org.fourthline.cling.model.ServiceReference;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0016 {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    static final p_0034.O_0006 LOG;
    public static final int STATUS_CANCELLED = 11;
    public static final int STATUS_CANCELLING = 10;
    public static final int STATUS_COMPLETED = 7;
    public static final int STATUS_EXCEPTED = 9;
    public static final int STATUS_EXPIRED = 8;
    public static final int STATUS_PARSING_CONTENT = 6;
    public static final int STATUS_PARSING_HEADERS = 5;
    public static final int STATUS_SENDING_COMPLETED = 14;
    public static final int STATUS_SENDING_PARSING_CONTENT = 13;
    public static final int STATUS_SENDING_PARSING_HEADERS = 12;
    public static final int STATUS_SENDING_REQUEST = 3;
    public static final int STATUS_START = 0;
    public static final int STATUS_WAITING_FOR_COMMIT = 2;
    public static final int STATUS_WAITING_FOR_CONNECTION = 1;
    public static final int STATUS_WAITING_FOR_RESPONSE = 4;
    private O_0003 _address;
    private volatile O_0002 _connection;
    boolean _onDone;
    boolean _onRequestCompleteDone;
    boolean _onResponseCompleteDone;
    private p_0024.O_0008 _requestContent;
    private InputStream _requestContentSource;
    private volatile p_0102.O_0009 _timeoutTask;
    private String _uri;
    private String _method = "GET";
    private p_0024.O_0008 _scheme = org.eclipse.jetty.http.O_0016.f4362O_0001;
    private int _version = 11;
    private final org.eclipse.jetty.http.O_0012 _requestFields = new org.eclipse.jetty.http.O_0012();
    private AtomicInteger _status = new AtomicInteger(0);
    private boolean _retryStatus = false;
    private boolean _configureListeners = true;
    private O_0004 _listener = new O_0015(this);
    private O_0003 _localAddress = null;
    private long _timeout = -1;
    private long _lastStateChange = System.currentTimeMillis();
    private long _sent = -1;
    private int _lastState = -1;
    private int _lastStatePeriod = -1;

    static {
        Properties properties = p_0034.O_0003.f1983O_0001;
        LOG = p_0034.O_0003.O_0001(O_0016.class.getName());
    }

    public static String toState(int i) {
        switch (i) {
            case 0:
                return "START";
            case 1:
                return "CONNECTING";
            case 2:
                return "CONNECTED";
            case 3:
                return "SENDING";
            case 4:
                return "WAITING";
            case 5:
                return "HEADERS";
            case 6:
                return "CONTENT";
            case 7:
                return "COMPLETED";
            case 8:
                return "EXPIRED";
            case 9:
                return "EXCEPTED";
            case 10:
                return "CANCELLING";
            case 11:
                return "CANCELLED";
            case 12:
                return "SENDING+HEADERS";
            case 13:
                return "SENDING+CONTENT";
            case 14:
                return "SENDING+COMPLETED";
            default:
                return "UNKNOWN";
        }
    }

    public final void O_0001() {
        O_0002 o_0002 = this._connection;
        try {
            if (o_0002 != null) {
                try {
                    o_0002.O_0009();
                } catch (Exception e) {
                    ((p_0034.O_0005) LOG).O_0005(e);
                }
            }
        } finally {
            disassociate();
        }
    }

    public final void O_0002() {
        synchronized (this) {
            disassociate();
            this._onDone = true;
            notifyAll();
        }
    }

    public final boolean O_0003(int i, int i2) {
        boolean zCompareAndSet = this._status.compareAndSet(i2, i);
        if (zCompareAndSet) {
            getEventListener().O_0001();
        }
        return zCompareAndSet;
    }

    public void addRequestHeader(String str, String str2) {
        org.eclipse.jetty.http.O_0012 requestFields = getRequestFields();
        requestFields.getClass();
        if (str2 == null) {
            return;
        }
        requestFields.O_0001(org.eclipse.jetty.http.O_0004.f4332O_0005.O_0021(str), org.eclipse.jetty.http.O_0012.O_0002(str2));
    }

    public void associate(O_0002 o_0002) {
        if (o_0002.f1726O_0002.O_0009() != null) {
            this._localAddress = new O_0003(o_0002.f1726O_0002.O_0009(), o_0002.f1726O_0002.getLocalPort());
        }
        this._connection = o_0002;
        if (getStatus() == 10) {
            O_0001();
        }
    }

    public void cancel() {
        setStatus(10);
        O_0001();
    }

    public void cancelTimeout(O_0014 o_0014) {
        p_0102.O_0009 o_0009 = this._timeoutTask;
        if (o_0009 != null) {
            o_0014.getClass();
            o_0009.O_0001();
        }
        this._timeoutTask = null;
    }

    public boolean configureListeners() {
        return this._configureListeners;
    }

    public O_0002 disassociate() {
        O_0002 o_0002 = this._connection;
        this._connection = null;
        if (getStatus() == 10) {
            setStatus(11);
        }
        return o_0002;
    }

    public void expire(O_0013 o_0013) {
        O_0002 o_0002 = this._connection;
        int status = getStatus();
        if (status < 7 || status == 12 || status == 13 || status == 14) {
            setStatus(8);
        }
        synchronized (o_0013) {
            o_0013.f4241O_0001.remove(this);
        }
        if (o_0002 != null) {
            o_0002.O_0010(this);
        }
    }

    public O_0003 getAddress() {
        return this._address;
    }

    public O_0004 getEventListener() {
        return this._listener;
    }

    public O_0003 getLocalAddress() {
        return this._localAddress;
    }

    public String getMethod() {
        return this._method;
    }

    public p_0024.O_0008 getRequestContent() {
        return this._requestContent;
    }

    public p_0024.O_0008 getRequestContentChunk(p_0024.O_0008 o_0008) {
        synchronized (this) {
            try {
                if (this._requestContentSource != null) {
                    if (o_0008 == null) {
                        o_0008 = new p_0024.O_0004(8192);
                    }
                    int i = this._requestContentSource.read(o_0008.O_0010(), ((p_0024.O_0001) o_0008).f1711O_0006, o_0008.O_0016());
                    if (i >= 0) {
                        ((p_0024.O_0001) o_0008).O_0038(((p_0024.O_0001) o_0008).f1711O_0006 + i);
                        return o_0008;
                    }
                }
                return null;
            } catch (Throwable th) {
                try { throw th; } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
            }
        }
    }

    public InputStream getRequestContentSource() {
        return this._requestContentSource;
    }

    public org.eclipse.jetty.http.O_0012 getRequestFields() {
        return this._requestFields;
    }

    public String getRequestURI() {
        return this._uri;
    }

    public boolean getRetryStatus() {
        return this._retryStatus;
    }

    public p_0024.O_0008 getScheme() {
        return this._scheme;
    }

    public int getStatus() {
        return this._status.get();
    }

    public long getTimeout() {
        return this._timeout;
    }

    @Deprecated
    public String getURI() {
        return getRequestURI();
    }

    public int getVersion() {
        return this._version;
    }

    public boolean isAssociated() {
        return this._connection != null;
    }

    public boolean isDone() {
        boolean z;
        synchronized (this) {
            z = this._onDone;
        }
        return z;
    }

    public abstract void onConnectionFailed(Throwable th);

    public abstract void onException(Throwable th);

    public void onExpire() {
        ((p_0034.O_0005) LOG).O_0015("EXPIRED " + this, new Object[0]);
    }

    public void onRequestCommitted() {
    }

    public void onRequestComplete() {
    }

    public void onResponseComplete() {
    }

    public abstract void onResponseContent(p_0024.O_0008 o_0008);

    public abstract void onResponseHeader(p_0024.O_0008 o_0008, p_0024.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001);

    public void onResponseHeaderComplete() {
    }

    public abstract void onResponseStatus(p_0024.O_0008 o_0008, int i, p_0024.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001);

    public void onRetry() throws IOException {
        InputStream inputStream = this._requestContentSource;
        if (inputStream != null) {
            if (!inputStream.markSupported()) {
                throw new IOException("Unsupported retry attempt");
            }
            this._requestContent = null;
            this._requestContentSource.reset();
        }
    }

    public p_0024.O_0015 onSwitchProtocol(p_0024.O_0016 o_0016) {
        return null;
    }

    public void reset() {
        synchronized (this) {
            this._timeoutTask = null;
            this._onRequestCompleteDone = false;
            this._onResponseCompleteDone = false;
            this._onDone = false;
            setStatus(0);
        }
    }

    public void scheduleTimeout(O_0013 o_0013) {
        this._timeoutTask = new O_0011(this, o_0013);
        O_0014 o_0014 = o_0013.f4245O_0005;
        long timeout = getTimeout();
        if (timeout <= 0) {
            o_0014.f4236O_0011.O_0006(this._timeoutTask, 0L);
        } else {
            p_0102.O_0009 o_0009 = this._timeoutTask;
            p_0102.O_0008 o_0008 = o_0014.f4236O_0011;
            o_0008.O_0006(o_0009, timeout - o_0008.f2065O_0002);
        }
    }

    public void setAddress(O_0003 o_0003) {
        this._address = o_0003;
    }

    public void setConfigureListeners(boolean z) {
        this._configureListeners = z;
    }

    public void setEventListener(O_0004 o_0004) {
        this._listener = o_0004;
    }

    public void setMethod(String str) {
        this._method = str;
    }

    public void setRequestContent(p_0024.O_0008 o_0008) {
        this._requestContent = o_0008;
    }

    public void setRequestContentSource(InputStream inputStream) {
        this._requestContentSource = inputStream;
        if (inputStream == null || !inputStream.markSupported()) {
            return;
        }
        this._requestContentSource.mark(Integer.MAX_VALUE);
    }

    public void setRequestContentType(String str) {
        getRequestFields().O_0008(org.eclipse.jetty.http.O_0004.f4336O_0007, str);
    }

    public void setRequestHeader(String str, String str2) {
        org.eclipse.jetty.http.O_0012 requestFields = getRequestFields();
        requestFields.getClass();
        if (str2 == null) {
            requestFields.O_0010(org.eclipse.jetty.http.O_0004.f4332O_0005.O_0021(str));
        } else {
            requestFields.O_0009(org.eclipse.jetty.http.O_0004.f4332O_0005.O_0021(str), org.eclipse.jetty.http.O_0012.O_0002(str2));
        }
    }

    public void setRequestURI(String str) {
        this._uri = str;
    }

    public void setRetryStatus(boolean z) {
        this._retryStatus = z;
    }

    public void setScheme(p_0024.O_0008 o_0008) {
        this._scheme = o_0008;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0180 A[Catch: IOException -> 0x0020, TryCatch #2 {IOException -> 0x0020, blocks: (B:3:0x0003, B:5:0x000c, B:7:0x001d, B:11:0x0027, B:12:0x002a, B:13:0x0043, B:15:0x0046, B:17:0x004a, B:19:0x0053, B:20:0x0058, B:29:0x0072, B:30:0x0079, B:31:0x007e, B:35:0x0090, B:43:0x00a9, B:44:0x00b0, B:45:0x00b5, B:49:0x00c7, B:58:0x00e4, B:65:0x00f6, B:66:0x00fa, B:69:0x0106, B:71:0x010a, B:75:0x0110, B:76:0x0118, B:80:0x0122, B:81:0x0123, B:82:0x012b, B:84:0x0130, B:85:0x0138, B:86:0x013e, B:92:0x0154, B:93:0x015c, B:94:0x0162, B:101:0x017a, B:102:0x0180, B:105:0x018c, B:107:0x0191, B:108:0x0199, B:109:0x019f, B:110:0x01a9, B:117:0x01c1, B:118:0x01c7, B:120:0x01d1, B:122:0x01d6, B:123:0x01dc, B:127:0x01ea, B:129:0x01ef, B:130:0x01f5, B:72:0x010b, B:73:0x010d), top: B:144:0x0003, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:118:0x01c7 A[Catch: IOException -> 0x0020, TryCatch #2 {IOException -> 0x0020, blocks: (B:3:0x0003, B:5:0x000c, B:7:0x001d, B:11:0x0027, B:12:0x002a, B:13:0x0043, B:15:0x0046, B:17:0x004a, B:19:0x0053, B:20:0x0058, B:29:0x0072, B:30:0x0079, B:31:0x007e, B:35:0x0090, B:43:0x00a9, B:44:0x00b0, B:45:0x00b5, B:49:0x00c7, B:58:0x00e4, B:65:0x00f6, B:66:0x00fa, B:69:0x0106, B:71:0x010a, B:75:0x0110, B:76:0x0118, B:80:0x0122, B:81:0x0123, B:82:0x012b, B:84:0x0130, B:85:0x0138, B:86:0x013e, B:92:0x0154, B:93:0x015c, B:94:0x0162, B:101:0x017a, B:102:0x0180, B:105:0x018c, B:107:0x0191, B:108:0x0199, B:109:0x019f, B:110:0x01a9, B:117:0x01c1, B:118:0x01c7, B:120:0x01d1, B:122:0x01d6, B:123:0x01dc, B:127:0x01ea, B:129:0x01ef, B:130:0x01f5, B:72:0x010b, B:73:0x010d), top: B:144:0x0003, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:123:0x01dc A[Catch: IOException -> 0x0020, TryCatch #2 {IOException -> 0x0020, blocks: (B:3:0x0003, B:5:0x000c, B:7:0x001d, B:11:0x0027, B:12:0x002a, B:13:0x0043, B:15:0x0046, B:17:0x004a, B:19:0x0053, B:20:0x0058, B:29:0x0072, B:30:0x0079, B:31:0x007e, B:35:0x0090, B:43:0x00a9, B:44:0x00b0, B:45:0x00b5, B:49:0x00c7, B:58:0x00e4, B:65:0x00f6, B:66:0x00fa, B:69:0x0106, B:71:0x010a, B:75:0x0110, B:76:0x0118, B:80:0x0122, B:81:0x0123, B:82:0x012b, B:84:0x0130, B:85:0x0138, B:86:0x013e, B:92:0x0154, B:93:0x015c, B:94:0x0162, B:101:0x017a, B:102:0x0180, B:105:0x018c, B:107:0x0191, B:108:0x0199, B:109:0x019f, B:110:0x01a9, B:117:0x01c1, B:118:0x01c7, B:120:0x01d1, B:122:0x01d6, B:123:0x01dc, B:127:0x01ea, B:129:0x01ef, B:130:0x01f5, B:72:0x010b, B:73:0x010d), top: B:144:0x0003, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:130:0x01f5 A[Catch: IOException -> 0x0020, TRY_LEAVE, TryCatch #2 {IOException -> 0x0020, blocks: (B:3:0x0003, B:5:0x000c, B:7:0x001d, B:11:0x0027, B:12:0x002a, B:13:0x0043, B:15:0x0046, B:17:0x004a, B:19:0x0053, B:20:0x0058, B:29:0x0072, B:30:0x0079, B:31:0x007e, B:35:0x0090, B:43:0x00a9, B:44:0x00b0, B:45:0x00b5, B:49:0x00c7, B:58:0x00e4, B:65:0x00f6, B:66:0x00fa, B:69:0x0106, B:71:0x010a, B:75:0x0110, B:76:0x0118, B:80:0x0122, B:81:0x0123, B:82:0x012b, B:84:0x0130, B:85:0x0138, B:86:0x013e, B:92:0x0154, B:93:0x015c, B:94:0x0162, B:101:0x017a, B:102:0x0180, B:105:0x018c, B:107:0x0191, B:108:0x0199, B:109:0x019f, B:110:0x01a9, B:117:0x01c1, B:118:0x01c7, B:120:0x01d1, B:122:0x01d6, B:123:0x01dc, B:127:0x01ea, B:129:0x01ef, B:130:0x01f5, B:72:0x010b, B:73:0x010d), top: B:144:0x0003, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:133:0x01ff A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:42:0x00a7  */
    /* JADX WARN: Multi-variable type inference failed */
    public boolean setStatus(int i) {
        boolean zCompareAndSet;
        boolean z;
        boolean z2;
        char c = 0;
        try {
            int i2 = this._status.get();
            if (i2 != i) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                this._lastStatePeriod = (int) (jCurrentTimeMillis - this._lastStateChange);
                this._lastState = i2;
                this._lastStateChange = jCurrentTimeMillis;
                if (i == 3) {
                    this._sent = jCurrentTimeMillis;
                }
            }
            try {
                switch (i2) {
                    case 0:
                        if (i != 0 && i != 1 && i != 2) {
                            switch (i) {
                                case 8:
                                    zCompareAndSet = O_0003(i, i2);
                                    break;
                                case 9:
                                case 10:
                                    zCompareAndSet = this._status.compareAndSet(i2, i);
                                    break;
                                default:
                                    zCompareAndSet = false;
                                    break;
                            }
                        } else {
                            zCompareAndSet = this._status.compareAndSet(i2, i);
                        }
                        z2 = false;
                        if (!zCompareAndSet || z2) {
                            ((p_0034.O_0005) LOG).O_0006("setStatus {} {}", Integer.valueOf(i), this);
                            return zCompareAndSet;
                        }
                        throw new IllegalStateException(toState(i2) + " => " + toState(i));
                    case 1:
                        if (i != 2) {
                            switch (i) {
                                case 8:
                                    zCompareAndSet = O_0003(i, i2);
                                    break;
                                case 9:
                                case 10:
                                    zCompareAndSet = this._status.compareAndSet(i2, i);
                                    break;
                                default:
                                    zCompareAndSet = false;
                                    break;
                            }
                        } else {
                            zCompareAndSet = this._status.compareAndSet(i2, i);
                        }
                        z2 = false;
                        if (zCompareAndSet) {
                        }
                        ((p_0034.O_0005) LOG).O_0006("setStatus {} {}", Integer.valueOf(i), this);
                        return zCompareAndSet;
                    case 2:
                        if (i != 3) {
                            switch (i) {
                                case 8:
                                    zCompareAndSet = O_0003(i, i2);
                                    break;
                                case 9:
                                case 10:
                                    zCompareAndSet = this._status.compareAndSet(i2, i);
                                    break;
                                default:
                                    zCompareAndSet = false;
                                    break;
                            }
                        } else {
                            zCompareAndSet = this._status.compareAndSet(i2, i);
                        }
                        z2 = false;
                        if (zCompareAndSet) {
                        }
                        ((p_0034.O_0005) LOG).O_0006("setStatus {} {}", Integer.valueOf(i), this);
                        return zCompareAndSet;
                    case 3:
                        if (i == 4) {
                            zCompareAndSet = this._status.compareAndSet(i2, i);
                            if (zCompareAndSet) {
                                getEventListener().O_0003();
                            }
                        } else if (i != 5) {
                            switch (i) {
                                case 8:
                                    zCompareAndSet = O_0003(i, i2);
                                    break;
                                case 9:
                                case 10:
                                    zCompareAndSet = this._status.compareAndSet(i2, i);
                                    break;
                                default:
                                    zCompareAndSet = false;
                                    break;
                            }
                        } else {
                            zCompareAndSet = this._status.compareAndSet(i2, 12);
                        }
                        z2 = false;
                        if (zCompareAndSet) {
                        }
                        ((p_0034.O_0005) LOG).O_0006("setStatus {} {}", Integer.valueOf(i), this);
                        return zCompareAndSet;
                    case 4:
                        if (i != 5) {
                            switch (i) {
                                case 8:
                                    zCompareAndSet = O_0003(i, i2);
                                    break;
                                case 9:
                                case 10:
                                    zCompareAndSet = this._status.compareAndSet(i2, i);
                                    break;
                                default:
                                    zCompareAndSet = false;
                                    break;
                            }
                        } else {
                            zCompareAndSet = this._status.compareAndSet(i2, i);
                        }
                        z2 = false;
                        if (zCompareAndSet) {
                        }
                        ((p_0034.O_0005) LOG).O_0006("setStatus {} {}", Integer.valueOf(i), this);
                        return zCompareAndSet;
                    case 5:
                        switch (i) {
                            case 6:
                                zCompareAndSet = this._status.compareAndSet(i2, i);
                                if (zCompareAndSet) {
                                    getEventListener().O_0010();
                                }
                                break;
                            case 7:
                            default:
                                zCompareAndSet = false;
                                break;
                            case 8:
                                zCompareAndSet = O_0003(i, i2);
                                break;
                            case 9:
                            case 10:
                                zCompareAndSet = this._status.compareAndSet(i2, i);
                                break;
                        }
                        z2 = false;
                        if (zCompareAndSet) {
                        }
                        ((p_0034.O_0005) LOG).O_0006("setStatus {} {}", Integer.valueOf(i), this);
                        return zCompareAndSet;
                    case 6:
                        switch (i) {
                            case 7:
                                zCompareAndSet = this._status.compareAndSet(i2, i);
                                if (zCompareAndSet) {
                                    getEventListener().O_0006();
                                }
                                break;
                            case 8:
                                zCompareAndSet = O_0003(i, i2);
                                break;
                            case 9:
                            case 10:
                                zCompareAndSet = this._status.compareAndSet(i2, i);
                                break;
                            default:
                                zCompareAndSet = false;
                                break;
                        }
                        z2 = false;
                        if (zCompareAndSet) {
                        }
                        ((p_0034.O_0005) LOG).O_0006("setStatus {} {}", Integer.valueOf(i), this);
                        return zCompareAndSet = null;
                    case 7:
                        if (i != 0) {
                            if (i != 4) {
                                switch (i) {
                                    case 8:
                                    case 9:
                                    case 10:
                                        break;
                                    default:
                                        zCompareAndSet = false;
                                        break;
                                }
                                if (zCompareAndSet) {
                                }
                                ((p_0034.O_0005) LOG).O_0006("setStatus {} {}", Integer.valueOf(i), this);
                                return zCompareAndSet = null;
                            }
                            synchronized (this) {
                                z = this._onResponseCompleteDone;
                                break;
                            }
                            if (z) {
                                getEventListener().O_0003();
                            } else {
                                zCompareAndSet = this._status.compareAndSet(i2, i);
                            }
                            zCompareAndSet = false;
                            z2 = true;
                            if (zCompareAndSet) {
                            }
                            ((p_0034.O_0005) LOG).O_0006("setStatus {} {}", Integer.valueOf(i), this);
                            return zCompareAndSet;
                        }
                        zCompareAndSet = this._status.compareAndSet(i2, i);
                        z2 = false;
                        if (zCompareAndSet) {
                        }
                        ((p_0034.O_0005) LOG).O_0006("setStatus {} {}", Integer.valueOf(i), this);
                        return zCompareAndSet;
                    case 8:
                    case 9:
                    case 11:
                        if (i == 0) {
                            zCompareAndSet = this._status.compareAndSet(i2, i);
                            z2 = false;
                            if (zCompareAndSet) {
                            }
                            ((p_0034.O_0005) LOG).O_0006("setStatus {} {}", Integer.valueOf(i), this);
                            return zCompareAndSet;
                        }
                        if (i == 7) {
                            O_0002();
                        }
                        zCompareAndSet = false;
                        z2 = true;
                        if (zCompareAndSet) {
                        }
                        ((p_0034.O_0005) LOG).O_0006("setStatus {} {}", Integer.valueOf(i), this);
                        return zCompareAndSet;
                    case 10:
                        if (i == 9 || i == 11) {
                            zCompareAndSet = this._status.compareAndSet(i2, i);
                            if (zCompareAndSet) {
                                O_0002();
                            }
                            z2 = false;
                        } else {
                            zCompareAndSet = false;
                            z2 = true;
                        }
                        if (zCompareAndSet) {
                        }
                        ((p_0034.O_0005) LOG).O_0006("setStatus {} {}", Integer.valueOf(i), this);
                        return zCompareAndSet;
                    case 12:
                        if (i == 4) {
                            zCompareAndSet = this._status.compareAndSet(i2, 5);
                            if (zCompareAndSet) {
                                getEventListener().O_0003();
                            }
                        } else if (i != 6) {
                            switch (i) {
                                case 8:
                                    zCompareAndSet = O_0003(i, i2);
                                    break;
                                case 9:
                                case 10:
                                    zCompareAndSet = this._status.compareAndSet(i2, i);
                                    break;
                                default:
                                    zCompareAndSet = false;
                                    break;
                            }
                        } else {
                            zCompareAndSet = this._status.compareAndSet(i2, 13);
                            if (zCompareAndSet) {
                                getEventListener().O_0010();
                            }
                        }
                        z2 = false;
                        if (zCompareAndSet) {
                        }
                        ((p_0034.O_0005) LOG).O_0006("setStatus {} {}", Integer.valueOf(i), this);
                        return zCompareAndSet;
                    case 13:
                        if (i != 4) {
                            switch (i) {
                                case 7:
                                    zCompareAndSet = this._status.compareAndSet(i2, 14);
                                    if (zCompareAndSet) {
                                        getEventListener().O_0006();
                                    }
                                    break;
                                case 8:
                                    zCompareAndSet = O_0003(i, i2);
                                    break;
                                case 9:
                                case 10:
                                    zCompareAndSet = this._status.compareAndSet(i2, i);
                                    break;
                                default:
                                    zCompareAndSet = false;
                                    break;
                            }
                        } else {
                            zCompareAndSet = this._status.compareAndSet(i2, 6);
                            if (zCompareAndSet) {
                                getEventListener().O_0003();
                            }
                        }
                        z2 = false;
                        if (zCompareAndSet) {
                        }
                        ((p_0034.O_0005) LOG).O_0006("setStatus {} {}", Integer.valueOf(i), this);
                        return zCompareAndSet;
                    case 14:
                        if (i != 4) {
                            switch (i) {
                                case 8:
                                    zCompareAndSet = O_0003(i, i2);
                                    break;
                                case 9:
                                case 10:
                                    zCompareAndSet = this._status.compareAndSet(i2, i);
                                    break;
                                default:
                                    zCompareAndSet = false;
                                    break;
                            }
                        } else {
                            zCompareAndSet = this._status.compareAndSet(i2, 7);
                            if (zCompareAndSet) {
                                getEventListener().O_0003();
                            }
                        }
                        z2 = false;
                        if (zCompareAndSet) {
                        }
                        ((p_0034.O_0005) LOG).O_0006("setStatus {} {}", Integer.valueOf(i), this);
                        return zCompareAndSet;
                    default:
                        throw new AssertionError(i2 + " => " + i);
                }
            } catch (Exception e) {
                c = 3;
                ((p_0034.O_0005) LOG).O_0016(e);
                return (c != 0);
            }
        } catch (Exception e2) {
            ((p_0034.O_0005) LOG).O_0016(e2);
            return (c != 0);
        }
    }

    public void setTimeout(long j) {
        this._timeout = j;
    }

    @Deprecated
    public void setURI(String str) {
        setRequestURI(str);
    }

    public void setURL(String str) {
        setURI(URI.create(str));
    }

    public void setVersion(int i) {
        this._version = i;
    }

    public String toString() {
        int i;
        String str;
        String state = toState(getStatus());
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = jCurrentTimeMillis - this._lastStateChange;
        if (this._lastState >= 0) {
            str = String.format("%s@%x=%s//%s%s#%s(%dms)->%s(%dms)", getClass().getSimpleName(), Integer.valueOf(hashCode()), this._method, this._address, this._uri, toState(this._lastState), Integer.valueOf(this._lastStatePeriod), state, Long.valueOf(j));
            i = 3;
        } else {
            i = 3;
            str = String.format("%s@%x=%s//%s%s#%s(%dms)", getClass().getSimpleName(), Integer.valueOf(hashCode()), this._method, this._address, this._uri, state, Long.valueOf(j));
        }
        return (getStatus() < i || this._sent <= 0) ? str : p_0008.O_0001.O_0004(p_0008.O_0001.O_0025(str, "sent="), jCurrentTimeMillis - this._sent, "ms");
    }

    public int waitForDone() {
        int i;
        synchronized (this) {
            while (!isDone()) {
                try {
                    wait();
                } catch (Throwable th) {
                    try { throw th; } catch (Exception __wrapE) { throw new RuntimeException(__wrapE); }
                }
            }
            i = this._status.get();
        }
        return i;
    }

    @Deprecated
    public void waitForStatus(int i) {
        throw new UnsupportedOperationException();
    }

    public void setScheme(String str) {
        if (str != null) {
            if ("http".equalsIgnoreCase(str)) {
                setScheme(org.eclipse.jetty.http.O_0016.f4362O_0001);
            } else if ("https".equalsIgnoreCase(str)) {
                setScheme(org.eclipse.jetty.http.O_0016.f4363O_0002);
            } else {
                setScheme(new p_0024.O_0004(str));
            }
        }
    }

    public void setURI(URI uri) {
        if (!uri.isAbsolute()) {
            throw new IllegalArgumentException("!Absolute URI: " + uri);
        }
        if (uri.isOpaque()) {
            throw new IllegalArgumentException("Opaque URI: " + uri);
        }
        p_0034.O_0006 o_0006 = LOG;
        if (((p_0034.O_0005) o_0006).O_0004()) {
            ((p_0034.O_0005) o_0006).O_0006("URI = {}", uri.toASCIIString());
        }
        String scheme = uri.getScheme();
        int port = uri.getPort();
        if (port <= 0) {
            port = "https".equalsIgnoreCase(scheme) ? 443 : 80;
        }
        setScheme(scheme);
        setAddress(new O_0003(uri.getHost(), port));
        org.eclipse.jetty.http.O_0021 o_0021 = new org.eclipse.jetty.http.O_0021(uri);
        int i = o_0021.f4375O_0010;
        int i2 = o_0021.f4379O_0013;
        String strO_0012 = i == i2 ? null : o_0021.O_0012(i, i2 - i);
        if (strO_0012 == null) {
            strO_0012 = ServiceReference.DELIMITER;
        }
        setRequestURI(strO_0012);
    }

    public void setVersion(String str) {
        p_0024.O_0010 o_0010O_0011 = org.eclipse.jetty.http.O_0019.f4381O_0001.O_0011(str);
        if (o_0010O_0011 == null) {
            this._version = 10;
        } else {
            this._version = o_0010O_0011.f1727O_0011;
        }
    }

    @Deprecated
    public boolean isDone(int i) {
        return isDone();
    }

    public void addRequestHeader(p_0024.O_0008 o_0008, p_0024.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001) {
        getRequestFields().O_0001(o_0008, o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001);
    }

    public void setRequestHeader(p_0024.O_0008 o_0008, p_0024.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001) {
        getRequestFields().O_0009(o_0008, o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001);
    }
}
