package p_0050;

import p_0018.O_0021;
import p_0018.O_0019;
import p_0018.O_0029;
import p_0018.O_0041;
import p_0018.O_0055;
import p_0018.O_0043;
import p_0018.O_0032;
import p_0020.O_0013;
import p_0020.O_0004;
import p_0037.O_0018;
import android.content.ContentResolver;
import android.content.res.Resources;
import android.net.Uri;
import android.util.Log;
import com.bumptech.glide.load.data.O_0005;
import com.bumptech.glide.load.data.O_0008;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class O_0001 implements O_0019, p_0004.O_0006, O_0043, O_0004, O_0008, O_0018 {

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public static O_0001 f839O_0003;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f840O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final Object f841O_0002;

    public /* synthetic */ O_0001(Object obj, int i) {
        this.f840O_0001 = i;
        this.f841O_0002 = obj;
    }

    @Override // p_0020.O_0004
    public int O_0003() {
        try { return (O_0009() << 8) | O_0009(); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
    }

    @Override // com.bumptech.glide.load.data.O_0008
    public Object O_0006() {
        ByteBuffer byteBuffer = (ByteBuffer) this.f841O_0002;
        byteBuffer.position(0);
        return byteBuffer;
    }

    @Override // p_0018.O_0043
    public O_0005 O_0005(Uri uri) {
        return new com.bumptech.glide.load.data.O_0004(1, uri, (ContentResolver) this.f841O_0002);
    }

    @Override // p_0020.O_0004
    public short O_0009() throws IOException {
        int i = ((InputStream) this.f841O_0002).read();
        if (i != -1) {
            return (short) i;
        }
        throw new O_0013();
    }

    public p_0017.O_0002 O_0008() {
        p_0017.O_0002 o_0002;
        synchronized (((ArrayDeque) this.f841O_0002)) {
            o_0002 = (p_0017.O_0002) ((ArrayDeque) this.f841O_0002).poll();
        }
        return o_0002 == null ? new p_0017.O_0002() : o_0002;
    }

    public void O_0010(p_0017.O_0002 o_0002) {
        synchronized (((ArrayDeque) this.f841O_0002)) {
            if (((ArrayDeque) this.f841O_0002).size() < 10) {
                ((ArrayDeque) this.f841O_0002).offer(o_0002);
            }
        }
    }

    @Override // p_0004.O_0006
    public boolean O_0012(Object obj, File file, p_0004.O_0013 o_0013) throws Throwable {
        InputStream inputStream = (InputStream) obj;
        p_0016.O_0008 o_0008 = (p_0016.O_0008) this.f841O_0002;
        byte[] bArr = (byte[]) o_0008.O_0006(65536, byte[].class);
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                while (true) {
                    try {
                        int i = inputStream.read(bArr);
                        if (i == -1) {
                            break;
                        }
                        fileOutputStream2.write(bArr, 0, i);
                    } catch (IOException e) {
                        
                        fileOutputStream = fileOutputStream2;
                        if (Log.isLoggable("StreamEncoder", 3)) {
                            Log.d("StreamEncoder", "Failed to encode data onto the OutputStream", e);
                        }
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException unused) {
                            }
                        }
                        o_0008.O_0010(bArr);
                        return false;
                    } catch (Throwable th) {
                        
                        fileOutputStream = fileOutputStream2;
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException unused2) {
                            }
                        }
                        o_0008.O_0010(bArr);
                        throw th;
                    }
                }
                fileOutputStream2.close();
                try {
                    fileOutputStream2.close();
                } catch (IOException unused3) {
                }
                o_0008.O_0010(bArr);
                return true;
            } catch (Throwable th2) {
            }
        } catch (Exception e2) {
        }
        return false;
    }

    @Override // p_0018.O_0019
    public O_0021 O_0011(O_0029 o_0029) {
        switch (this.f840O_0001) {
            case 3:
                return new p_0018.O_0003((O_0041) this.f841O_0002, 1);
            case 4:
            default:
                return new O_0032(this);
            case 5:
                return new p_0018.O_0002((Resources) this.f841O_0002, O_0055.f541O_0002);
        }
    }

    @Override // p_0020.O_0004
    public int read(byte[] bArr, int i) throws O_0013 {
        int i2 = 0;
        int i3 = 0;
        try {
            while (i2 < i && (i3 = ((InputStream) this.f841O_0002).read(bArr, i2, i - i2)) != -1) {
                i2 += i3;
            }
        } catch (IOException e) {
            throw new O_0013();
        }
        if (i2 == 0 && i3 == -1) {
            throw new O_0013();
        }
        return i2;
    }

    @Override // p_0020.O_0004
    public long skip(long j) throws IOException {
        if (j < 0) {
            return 0L;
        }
        long j2 = j;
        while (j2 > 0) {
            InputStream inputStream = (InputStream) this.f841O_0002;
            long jSkip = inputStream.skip(j2);
            if (jSkip > 0) {
                j2 -= jSkip;
            } else {
                if (inputStream.read() == -1) {
                    break;
                }
                j2--;
            }
        }
        return j - j2;
    }

    public O_0001(int i) {
        this.f840O_0001 = i;
        switch (i) {
            case 1:
                this.f841O_0002 = new ArrayDeque();
                break;
            case 2:
            default:
                p_0070.O_0002 o_0002 = new p_0070.O_0002();
                o_0002.f869O_0001 = true;
                o_0002.f870O_0002 = false;
                o_0002.f871O_0003 = null;
                new O_0002();
                this.f841O_0002 = o_0002;
                break;
            case 3:
                this.f841O_0002 = new O_0041(7);
                break;
            case 4:
                this.f841O_0002 = new HashMap();
                break;
        }
    }

    public O_0001(Field field) {
        this.f840O_0001 = 12;
        this.f841O_0002 = field;
        field.setAccessible(true);
    }

    @Override // com.bumptech.glide.load.data.O_0008
    public void O_0002() {
    }
}
