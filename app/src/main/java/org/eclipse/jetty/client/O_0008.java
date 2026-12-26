package org.eclipse.jetty.client;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;

/* JADX INFO: loaded from: classes2.dex */
public abstract class O_0008 extends O_0009 {
    private int _bufferSize;
    private String _encoding;
    private File _fileForUpload;
    private ByteArrayOutputStream _responseContent;

    public O_0008(int i) {
        super(true);
        this._bufferSize = 4096;
        this._encoding = "utf-8";
    }

    public final synchronized FileInputStream O_0006() {
        try { return new FileInputStream(this._fileForUpload); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
    }

    public synchronized File getFileForUpload() {
        return this._fileForUpload;
    }

    public synchronized String getResponseContent() {
        ByteArrayOutputStream byteArrayOutputStream = this._responseContent;
        if (byteArrayOutputStream == null) {
            return null;
        }
        try { return byteArrayOutputStream.toString(this._encoding); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
    }

    public synchronized byte[] getResponseContentBytes() {
        ByteArrayOutputStream byteArrayOutputStream = this._responseContent;
        if (byteArrayOutputStream == null) {
            return null;
        }
        return byteArrayOutputStream.toByteArray();
    }

    @Override // org.eclipse.jetty.client.O_0016
    public synchronized void onResponseContent(p_0024.O_0008 o_0008) {
        try {
            if (this._responseContent == null) {
                this._responseContent = new ByteArrayOutputStream(this._bufferSize);
            }
            o_0008.O_0003(this._responseContent);
        } catch (Throwable th) {
            try { throw th; } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
        }
    }

    @Override // org.eclipse.jetty.client.O_0009, org.eclipse.jetty.client.O_0016
    public synchronized void onResponseHeader(p_0024.O_0008 o_0008, p_0024.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001) {
        String strO_0002;
        int iIndexOf;
        try {
            super.onResponseHeader(o_0008, o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001);
            int iO_0017 = org.eclipse.jetty.http.O_0004.f4332O_0005.O_0017(o_0008);
            if (iO_0017 == 12) {
                this._bufferSize = p_0024.O_0012.O_0006(o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001);
            } else if (iO_0017 == 16 && (iIndexOf = (strO_0002 = org.eclipse.jetty.util.O_0022.O_0002(o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001.toString())).indexOf("charset=")) > 0) {
                String strSubstring = strO_0002.substring(iIndexOf + 8);
                this._encoding = strSubstring;
                int iIndexOf2 = strSubstring.indexOf(59);
                if (iIndexOf2 > 0) {
                    this._encoding = this._encoding.substring(0, iIndexOf2);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // org.eclipse.jetty.client.O_0009, org.eclipse.jetty.client.O_0016
    public synchronized void onResponseStatus(p_0024.O_0008 o_0008, int i, p_0024.O_0008 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = this._responseContent;
            if (byteArrayOutputStream != null) {
                byteArrayOutputStream.reset();
            }
            super.onResponseStatus(o_0008, i, o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // org.eclipse.jetty.client.O_0016
    public synchronized void onRetry() {
        try {
            if (this._fileForUpload != null) {
                setRequestContent(null);
                setRequestContentSource(O_0006());
            } else {
                super.onRetry();
            }
        } catch (Throwable th) {
            try { throw th; } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
        }
    }

    public synchronized void setFileForUpload(File file) {
        this._fileForUpload = file;
        setRequestContentSource(O_0006());
    }
}
