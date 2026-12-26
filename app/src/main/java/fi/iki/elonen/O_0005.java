package fi.iki.elonen;

import com.google.common.collect.O_0185;
import com.tencent.smtt.sdk.TbsVideoCacheTask;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataOutput;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.net.InetAddress;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.StringTokenizer;
import java.util.logging.Level;
import java.util.regex.Matcher;
import javax.net.ssl.SSLException;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0005 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final p_0007.O_0009 f3965O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final OutputStream f3966O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final BufferedInputStream f3967O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public int f3968O_0006;

    /* JADX INFO: renamed from: O_0005, reason: collision with root package name */
    public int f3969O_0005;

    /* JADX INFO: renamed from: O_0009, reason: collision with root package name */
    public String f3970O_0009;

    /* JADX INFO: renamed from: O_0008, reason: collision with root package name */
    public O_0009 f3971O_0008;

    /* JADX INFO: renamed from: O_0010, reason: collision with root package name */
    public HashMap f3972O_0010;

    /* JADX INFO: renamed from: O_0007, reason: collision with root package name */
    public HashMap f3973O_0007;

    /* JADX INFO: renamed from: O_0012, reason: collision with root package name */
    public O_0185 f3974O_0012;

    /* JADX INFO: renamed from: O_0014, reason: collision with root package name */
    public String f3975O_0014;

    /* JADX INFO: renamed from: O_0013, reason: collision with root package name */
    public final String f3976O_0013;

    /* JADX INFO: renamed from: O_0004, reason: collision with root package name */
    public String f3977O_0004;

    /* JADX INFO: renamed from: O_0011, reason: collision with root package name */
    public final /* synthetic */ p_0042.O_0005 f3978O_0011;

    public O_0005(p_0042.O_0005 o_0005, p_0007.O_0009 o_0009, InputStream inputStream, OutputStream outputStream, InetAddress inetAddress) {
        this.f3978O_0011 = o_0005;
        this.f3965O_0001 = o_0009;
        this.f3967O_0003 = new BufferedInputStream(inputStream, 8192);
        this.f3966O_0002 = outputStream;
        this.f3976O_0013 = (inetAddress.isLoopbackAddress() || inetAddress.isAnyLocalAddress()) ? "127.0.0.1" : inetAddress.getHostAddress().toString();
        if (!inetAddress.isLoopbackAddress() && !inetAddress.isAnyLocalAddress()) {
            inetAddress.getHostName().getClass();
        }
        this.f3973O_0007 = new HashMap();
    }

    public static int O_0005(byte[] bArr, int i) {
        int i2;
        int i3 = 0;
        while (true) {
            int i4 = i3 + 1;
            if (i4 >= i) {
                return 0;
            }
            byte b = bArr[i3];
            if (b == 13 && bArr[i4] == 10 && (i2 = i3 + 3) < i && bArr[i3 + 2] == 13 && bArr[i2] == 10) {
                return i3 + 4;
            }
            if (b == 10 && bArr[i4] == 10) {
                return i3 + 2;
            }
            i3 = i4;
        }
    }

    public static int[] O_0009(ByteBuffer byteBuffer, byte[] bArr) {
        int[] iArr = new int[0];
        if (byteBuffer.remaining() < bArr.length) {
            return iArr;
        }
        int length = bArr.length + 4096;
        byte[] bArr2 = new byte[length];
        int iRemaining = byteBuffer.remaining() < length ? byteBuffer.remaining() : length;
        byteBuffer.get(bArr2, 0, iRemaining);
        int length2 = iRemaining - bArr.length;
        int i = 0;
        do {
            for (int i2 = 0; i2 < length2; i2++) {
                for (int i3 = 0; i3 < bArr.length && bArr2[i2 + i3] == bArr[i3]; i3++) {
                    if (i3 == bArr.length - 1) {
                        int[] iArr2 = new int[iArr.length + 1];
                        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                        iArr2[iArr.length] = i + i2;
                        iArr = iArr2;
                    }
                }
            }
            i += length2;
            System.arraycopy(bArr2, length - bArr.length, bArr2, 0, bArr.length);
            length2 = length - bArr.length;
            if (byteBuffer.remaining() < length2) {
                length2 = byteBuffer.remaining();
            }
            byteBuffer.get(bArr2, bArr.length, length2);
        } while (length2 > 0);
        return iArr;
    }

    public final void O_0001(BufferedReader bufferedReader, HashMap map, HashMap map2, HashMap map3) throws O_0014 {
        String strO_0002;
        try {
            String line = bufferedReader.readLine();
            if (line == null) {
                return;
            }
            StringTokenizer stringTokenizer = new StringTokenizer(line);
            if (!stringTokenizer.hasMoreTokens()) {
                throw new O_0014(O_0007.BAD_REQUEST, "BAD REQUEST: Syntax error. Usage: GET /example/file.html");
            }
            map.put("method", stringTokenizer.nextToken());
            if (!stringTokenizer.hasMoreTokens()) {
                throw new O_0014(O_0007.BAD_REQUEST, "BAD REQUEST: Missing URI. Usage: GET /example/file.html");
            }
            String strNextToken = stringTokenizer.nextToken();
            int iIndexOf = strNextToken.indexOf(63);
            if (iIndexOf >= 0) {
                O_0003(strNextToken.substring(iIndexOf + 1), map2);
                strO_0002 = O_0004.O_0002(strNextToken.substring(0, iIndexOf));
            } else {
                strO_0002 = O_0004.O_0002(strNextToken);
            }
            if (stringTokenizer.hasMoreTokens()) {
                this.f3977O_0004 = stringTokenizer.nextToken();
            } else {
                this.f3977O_0004 = "HTTP/1.1";
                O_0004.f3997O_0010.log(Level.FINE, "no protocol version specified, strange. Assuming HTTP/1.1.");
            }
            String line2 = bufferedReader.readLine();
            while (line2 != null && !line2.trim().isEmpty()) {
                int iIndexOf2 = line2.indexOf(58);
                if (iIndexOf2 >= 0) {
                    map3.put(line2.substring(0, iIndexOf2).trim().toLowerCase(Locale.US), line2.substring(iIndexOf2 + 1).trim());
                }
                line2 = bufferedReader.readLine();
            }
            map.put("uri", strO_0002);
        } catch (IOException e) {
            throw new O_0014(O_0007.INTERNAL_ERROR, "SERVER INTERNAL ERROR: IOException: " + e.getMessage(), e);
        }
    }

    public final void O_0002(O_0002 o_0002, ByteBuffer byteBuffer, HashMap map, HashMap map2) throws Throwable {
        String strGroup;
        String str = o_0002.f3960O_0006;
        try {
            int[] iArrO_0009 = O_0009(byteBuffer, str.getBytes());
            int i = 2;
            try {
                if (iArrO_0009.length < 2) {
                    throw new O_0014(O_0007.BAD_REQUEST, "BAD REQUEST: Content type is multipart/form-data but contains less than two boundary strings.");
                }
                int i2 = 1024;
                byte[] bArr = new byte[1024];
                int i3 = 0;
                int i4 = 0;
                int i5 = 0;
                while (i4 < iArrO_0009.length - 1) {
                    byteBuffer.position(iArrO_0009[i4]);
                    int iRemaining = byteBuffer.remaining() < i2 ? byteBuffer.remaining() : 1024;
                    byteBuffer.get(bArr, i3, iRemaining);
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(bArr, i3, iRemaining), Charset.forName(o_0002.O_0001())), iRemaining);
                    String line = bufferedReader.readLine();
                    if (line == null || !line.contains(str)) {
                        throw new O_0014(O_0007.BAD_REQUEST, "BAD REQUEST: Content type is multipart/form-data but chunk does not start with boundary.");
                    }
                    String line2 = bufferedReader.readLine();
                    String str2 = null;
                    String strTrim = null;
                    int i6 = i5;
                    int i7 = 2;
                    String strGroup2 = null;
                    while (line2 != null && line2.trim().length() > 0) {
                        Matcher matcher = O_0004.f3994O_0005.matcher(line2);
                        if (matcher.matches()) {
                            Matcher matcher2 = O_0004.f3996O_0008.matcher(matcher.group(i));
                            while (matcher2.find()) {
                                String strGroup3 = matcher2.group(1);
                                if ("name".equalsIgnoreCase(strGroup3)) {
                                    strGroup = matcher2.group(2);
                                } else if (TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_FILENAME.equalsIgnoreCase(strGroup3)) {
                                    strGroup2 = matcher2.group(2);
                                    if (!strGroup2.isEmpty()) {
                                        if (i6 > 0) {
                                            strGroup = str2 + String.valueOf(i6);
                                            i6++;
                                        } else {
                                            i6++;
                                        }
                                    }
                                }
                                str2 = strGroup;
                            }
                        }
                        Matcher matcher3 = O_0004.f3995O_0009.matcher(line2);
                        if (matcher3.matches()) {
                            strTrim = matcher3.group(2).trim();
                        }
                        line2 = bufferedReader.readLine();
                        i7++;
                        i = 2;
                    }
                    int i8 = 0;
                    while (true) {
                        int i9 = i7 - 1;
                        if (i7 <= 0) {
                            break;
                        }
                        while (bArr[i8] != 10) {
                            i8++;
                        }
                        i8++;
                        i7 = i9;
                    }
                    if (i8 >= iRemaining - 4) {
                        throw new O_0014(O_0007.INTERNAL_ERROR, "Multipart header size exceeds MAX_HEADER_SIZE.");
                    }
                    int i10 = iArrO_0009[i4] + i8;
                    i4++;
                    int i11 = iArrO_0009[i4] - 4;
                    byteBuffer.position(i10);
                    List arrayList = (List) map.get(str2);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        map.put(str2, arrayList);
                    }
                    if (strTrim == null) {
                        byte[] bArr2 = new byte[i11 - i10];
                        byteBuffer.get(bArr2);
                        arrayList.add(new String(bArr2, o_0002.O_0001()));
                    } else {
                        String strO_0007 = O_0007(byteBuffer, i10, i11 - i10);
                        if (map2.containsKey(str2)) {
                            int i12 = 2;
                            while (true) {
                                if (!map2.containsKey(str2 + i12)) {
                                    break;
                                } else {
                                    i12++;
                                }
                            }
                            map2.put(str2 + i12, strO_0007);
                        } else {
                            map2.put(str2, strO_0007);
                        }
                        arrayList.add(strGroup2);
                    }
                    i5 = i6;
                    i2 = 1024;
                    i = 2;
                    i3 = 0;
                }
            } catch (O_0014 e) {
                throw e;
            } catch (Exception e2) {
                e = e2;
                throw new O_0014(O_0007.INTERNAL_ERROR, e.toString());
            }
        } catch (O_0014 e3) {
            throw e3;
        } catch (Exception e4) {
            e = e4;
        }
    }

    public final void O_0003(String str, HashMap map) {
        String strTrim;
        String strO_0002;
        if (str == null) {
            this.f3975O_0014 = "";
            return;
        }
        this.f3975O_0014 = str;
        StringTokenizer stringTokenizer = new StringTokenizer(str, "&");
        while (stringTokenizer.hasMoreTokens()) {
            String strNextToken = stringTokenizer.nextToken();
            int iIndexOf = strNextToken.indexOf(61);
            if (iIndexOf >= 0) {
                strTrim = O_0004.O_0002(strNextToken.substring(0, iIndexOf)).trim();
                strO_0002 = O_0004.O_0002(strNextToken.substring(iIndexOf + 1));
            } else {
                strTrim = O_0004.O_0002(strNextToken).trim();
                strO_0002 = "";
            }
            List arrayList = (List) map.get(strTrim);
            if (arrayList == null) {
                arrayList = new ArrayList();
                map.put(strTrim, arrayList);
            }
            arrayList.add(strO_0002);
        }
    }

    public final void O_0006() {
        p_0042.O_0005 o_0005 = this.f3978O_0011;
        p_0007.O_0009 o_0009 = this.f3965O_0001;
        OutputStream outputStream = this.f3966O_0002;
        O_0012 O_00122 = null;
        try {
            try {
                try {
                    try {
                        byte[] bArr = new byte[8192];
                        boolean z = false;
                        this.f3968O_0006 = 0;
                        this.f3969O_0005 = 0;
                        BufferedInputStream bufferedInputStream = this.f3967O_0003;
                        bufferedInputStream.mark(8192);
                        try {
                            int i = bufferedInputStream.read(bArr, 0, 8192);
                            if (i == -1) {
                                O_0004.O_0006(bufferedInputStream);
                                O_0004.O_0006(outputStream);
                                throw new SocketException("NanoHttpd Shutdown");
                            }
                            while (i > 0) {
                                int i2 = this.f3969O_0005 + i;
                                this.f3969O_0005 = i2;
                                int iO_0005 = O_0005(bArr, i2);
                                this.f3968O_0006 = iO_0005;
                                if (iO_0005 > 0) {
                                    break;
                                }
                                int i3 = this.f3969O_0005;
                                i = bufferedInputStream.read(bArr, i3, 8192 - i3);
                            }
                            if (this.f3968O_0006 < this.f3969O_0005) {
                                bufferedInputStream.reset();
                                bufferedInputStream.skip(this.f3968O_0006);
                            }
                            this.f3972O_0010 = new HashMap();
                            HashMap map = this.f3973O_0007;
                            if (map == null) {
                                this.f3973O_0007 = new HashMap();
                            } else {
                                map.clear();
                            }
                            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(bArr, 0, this.f3969O_0005)));
                            HashMap map2 = new HashMap();
                            O_0001(bufferedReader, map2, this.f3972O_0010, this.f3973O_0007);
                            String str = this.f3976O_0013;
                            if (str != null) {
                                this.f3973O_0007.put("remote-addr", str);
                                this.f3973O_0007.put("http-client-ip", str);
                            }
                            O_0009 o_0009Lookup = O_0009.lookup((String) map2.get("method"));
                            this.f3971O_0008 = o_0009Lookup;
                            if (o_0009Lookup == null) {
                                throw new O_0014(O_0007.BAD_REQUEST, "BAD REQUEST: Syntax error. HTTP verb " + ((String) map2.get("method")) + " unhandled.");
                            }
                            this.f3970O_0009 = (String) map2.get("uri");
                            this.f3974O_0012 = new O_0185(this.f3973O_0007);
                            String str2 = (String) this.f3973O_0007.get("connection");
                            boolean z2 = "HTTP/1.1".equals(this.f3977O_0004) && (str2 == null || !str2.matches("(?i).*close.*"));
                            O_00122 = o_0005.O_0012(this);
                            String str3 = (String) this.f3973O_0007.get("accept-encoding");
                            this.f3974O_0012.O_0001();
                            O_00122.O_0007(this.f3971O_0008);
                            if (O_0004.O_0009(O_00122) && str3 != null && str3.contains("gzip")) {
                                z = true;
                            }
                            O_00122.O_0008(z);
                            O_00122.O_0010(z2);
                            O_00122.O_0006(outputStream);
                            if (!z2 || O_00122.O_0002()) {
                                throw new SocketException("NanoHttpd Shutdown");
                            }
                            O_0004.O_0006(O_00122);
                            o_0009.O_0013();
                        } catch (SSLException e) {
                            throw e;
                        } catch (IOException unused) {
                            O_0004.O_0006(bufferedInputStream);
                            O_0004.O_0006(outputStream);
                            throw new SocketException("NanoHttpd Shutdown");
                        }
                    } catch (SocketTimeoutException e2) {
                        throw e2;
                    } catch (IOException e3) {
                        O_0004.O_0003(O_0007.INTERNAL_ERROR, "text/plain", "SERVER INTERNAL ERROR: IOException: " + e3.getMessage()).O_0006(outputStream);
                        O_0004.O_0006(outputStream);
                    }
                } catch (SocketException e4) {
                    throw e4;
                } catch (SSLException e5) {
                    O_0004.O_0003(O_0007.INTERNAL_ERROR, "text/plain", "SSL PROTOCOL FAILURE: " + e5.getMessage()).O_0006(outputStream);
                    O_0004.O_0006(outputStream);
                }
            } catch (O_0014 e6) {
                O_0004.O_0003(e6.getStatus(), "text/plain", e6.getMessage()).O_0006(outputStream);
                O_0004.O_0006(outputStream);
            }
        } catch (Throwable th) {
            O_0004.O_0006(null);
            o_0009.O_0013();
            throw th;
        }
    }

    public final HashMap O_0008() {
        HashMap map = new HashMap();
        for (String str : this.f3972O_0010.keySet()) {
            map.put(str, ((List) this.f3972O_0010.get(str)).get(0));
        }
        return map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void O_0010(HashMap map) {
        long j;
        DataOutput randomAccessFile;
        ByteArrayOutputStream byteArrayOutputStream;
        ByteBuffer map2;
        RandomAccessFile randomAccessFile2 = 0;
        try {
            if (this.f3973O_0007.containsKey("content-length")) {
                j = Long.parseLong((String) this.f3973O_0007.get("content-length"));
            } else {
                int i = this.f3968O_0006;
                int i2 = this.f3969O_0005;
                j = i < i2 ? i2 - i : 0L;
            }
            if (j < 1024) {
                byteArrayOutputStream = new ByteArrayOutputStream();
                randomAccessFile = new DataOutputStream(byteArrayOutputStream);
            } else {
                try {
                    p_0007.O_0009 o_0009 = this.f3965O_0001;
                    O_0006 o_0006 = new O_0006((File) o_0009.f82O_0002);
                    ((ArrayList) o_0009.f83O_0003).add(o_0006);
                    randomAccessFile = new RandomAccessFile(o_0006.f3963O_0001.getAbsolutePath(), "rw");
                    byteArrayOutputStream = null;
                    randomAccessFile2 = randomAccessFile;
                } catch (Exception e) {
                    throw new Error(e);
                }
            }
            byte[] bArr = new byte[512];
            while (this.f3969O_0005 >= 0 && j > 0) {
                int i3 = this.f3967O_0003.read(bArr, 0, (int) Math.min(j, 512L));
                this.f3969O_0005 = i3;
                j -= (long) i3;
                if (i3 > 0) {
                    randomAccessFile.write(bArr, 0, i3);
                }
            }
            if (byteArrayOutputStream != null) {
                map2 = ByteBuffer.wrap(byteArrayOutputStream.toByteArray(), 0, byteArrayOutputStream.size());
            } else {
                map2 = randomAccessFile2.getChannel().map(FileChannel.MapMode.READ_ONLY, 0L, randomAccessFile2.length());
                randomAccessFile2.seek(0L);
            }
            if (O_0009.POST.equals(this.f3971O_0008)) {
                O_0002 o_0002 = new O_0002((String) this.f3973O_0007.get("content-type"));
                String str = o_0002.f3958O_0002;
                if (!"multipart/form-data".equalsIgnoreCase(str)) {
                    byte[] bArr2 = new byte[map2.remaining()];
                    map2.get(bArr2);
                    String strTrim = new String(bArr2, o_0002.O_0001()).trim();
                    if ("application/x-www-form-urlencoded".equalsIgnoreCase(str)) {
                        O_0003(strTrim, this.f3972O_0010);
                    } else if (strTrim.length() != 0) {
                        map.put("postData", strTrim);
                    }
                } else {
                    if (o_0002.f3960O_0006 == null) {
                        throw new O_0014(O_0007.BAD_REQUEST, "BAD REQUEST: Content type is multipart/form-data but boundary missing. Usage: GET /example/file.html");
                    }
                    O_0002(o_0002, map2, this.f3972O_0010, map);
                }
            } else if (O_0009.PUT.equals(this.f3971O_0008)) {
                map.put("content", O_0007(map2, 0, map2.limit()));
            }
            O_0004.O_0006(randomAccessFile2);
        } catch (Throwable th) {
            O_0004.O_0006(null);
            throw th;
        }
    }

    public final String O_0007(ByteBuffer byteBuffer, int i, int i2) throws Throwable {
        if (i2 <= 0) {
            return "";
        }
        FileOutputStream fileOutputStream = null;
        try {
            try {
                p_0007.O_0009 o_0009 = this.f3965O_0001;
                O_0006 o_0006 = new O_0006((File) o_0009.f82O_0002);
                ((ArrayList) o_0009.f83O_0003).add(o_0006);
                File file = o_0006.f3963O_0001;
                ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
                FileOutputStream fileOutputStream2 = new FileOutputStream(file.getAbsolutePath());
                try {
                    FileChannel channel = fileOutputStream2.getChannel();
                    byteBufferDuplicate.position(i).limit(i + i2);
                    channel.write(byteBufferDuplicate.slice());
                    String absolutePath = file.getAbsolutePath();
                    O_0004.O_0006(fileOutputStream2);
                    return absolutePath;
                } catch (Exception e) {
                    e = e;
                    fileOutputStream = fileOutputStream2;
                    throw new Error(e);
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    O_0004.O_0006(fileOutputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }
}
