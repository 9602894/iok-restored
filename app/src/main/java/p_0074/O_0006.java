package p_0074;

import java.io.File;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import okhttp3.MediaType;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0006 implements Serializable {
    private static final long serialVersionUID = -2356139899636767776L;
    public transient MediaType contentType;
    public File file;
    public String fileName;
    public long fileSize;

    public O_0006(File file, String str, MediaType mediaType) {
        this.file = file;
        this.fileName = str;
        this.contentType = mediaType;
        this.fileSize = file.length();
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.contentType = MediaType.parse((String) objectInputStream.readObject());
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeObject(this.contentType.toString());
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("FileWrapper{file=");
        sb.append(this.file);
        sb.append(", fileName=");
        sb.append(this.fileName);
        sb.append(", contentType=");
        sb.append(this.contentType);
        sb.append(", fileSize=");
        return p_0008.O_0001.O_0004(sb, this.fileSize, "}");
    }
}
