package p_0011;

import p_0018.O_0041;
import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import android.util.Log;
import com.bumptech.glide.O_0008;
import com.bumptech.glide.load.data.O_0005;
import com.bumptech.glide.load.data.O_0007;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class O_0002 implements O_0005 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f207O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final Comparable f208O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final Object f209O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public Object f210O_0006;

    public /* synthetic */ O_0002(int i, Comparable comparable, Object obj) {
        this.f207O_0001 = i;
        this.f208O_0002 = comparable;
        this.f209O_0003 = obj;
    }

    public static O_0002 O_0003(Context context, Uri uri, O_0003 o_0003) {
        return new O_0002(0, uri, new O_0006(com.bumptech.glide.O_0002.O_0002(context).f2834O_0003.O_0002().O_0009(), o_0003, com.bumptech.glide.O_0002.O_0002(context).f2835O_0006, context.getContentResolver()));
    }

    @Override // com.bumptech.glide.load.data.O_0005
    public final Class O_0001() {
        switch (this.f207O_0001) {
            case 0:
                return InputStream.class;
            case 1:
                ((O_0041) this.f209O_0003).getClass();
                return InputStream.class;
            default:
                return ((O_0041) this.f209O_0003).O_0003();
        }
    }

    @Override // com.bumptech.glide.load.data.O_0005
    public final void O_0002() {
        switch (this.f207O_0001) {
            case 0:
                InputStream inputStream = (InputStream) this.f210O_0006;
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException unused) {
                        return;
                    }
                }
                break;
            case 1:
                try {
                    ((ByteArrayInputStream) this.f210O_0006).close();
                } catch (IOException unused2) {
                    return;
                }
                break;
            default:
                Object obj = this.f210O_0006;
                if (obj != null) {
                    try {
                        switch (((O_0041) this.f209O_0003).f540O_0001) {
                            case 8:
                                ((ParcelFileDescriptor) obj).close();
                                break;
                            default:
                                ((InputStream) obj).close();
                                break;
                        }
                    } catch (IOException unused3) {
                        return;
                    }
                }
                break;
        }
    }

    @Override // com.bumptech.glide.load.data.O_0005
    public final void O_0006(O_0008 o_0008, com.bumptech.glide.load.data.O_0006 o_0006) throws Throwable {
        Object objOpen;
        switch (this.f207O_0001) {
            case 0:
                try {
                    InputStream inputStreamO_0010 = O_0010();
                    this.f210O_0006 = inputStreamO_0010;
                    o_0006.O_0009(inputStreamO_0010);
                } catch (FileNotFoundException e) {
                    if (Log.isLoggable("MediaStoreThumbFetcher", 3)) {
                        Log.d("MediaStoreThumbFetcher", "Failed to find thumbnail file", e);
                    }
                    o_0006.O_0003(e);
                    return;
                }
                break;
            case 1:
                try {
                    ByteArrayInputStream byteArrayInputStreamO_0002 = O_0041.O_0002((String) this.f208O_0002);
                    this.f210O_0006 = byteArrayInputStreamO_0002;
                    o_0006.O_0009(byteArrayInputStreamO_0002);
                } catch (IllegalArgumentException e2) {
                    o_0006.O_0003(e2);
                }
                break;
            default:
                try {
                    O_0041 o_0041 = (O_0041) this.f209O_0003;
                    File file = (File) this.f208O_0002;
                    switch (o_0041.f540O_0001) {
                        case 8:
                            objOpen = ParcelFileDescriptor.open(file, 268435456);
                            break;
                        default:
                            objOpen = new FileInputStream(file);
                            break;
                    }
                    this.f210O_0006 = objOpen;
                    o_0006.O_0009(objOpen);
                } catch (FileNotFoundException e3) {
                    if (Log.isLoggable("FileLoader", 3)) {
                        Log.d("FileLoader", "Failed to open file", e3);
                    }
                    o_0006.O_0003(e3);
                    return;
                }
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0057  */
    /* JADX WARN: Code duplicated, block: B:28:0x0059  */
    /* JADX WARN: Code duplicated, block: B:30:0x0064  */
    /* JADX WARN: Code duplicated, block: B:40:0x009d  */
    /* JADX WARN: Code duplicated, block: B:61:0x00db  */
    /* JADX WARN: Code duplicated, block: B:63:0x00de  */
    /* JADX WARN: Code duplicated, block: B:66:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:75:0x00ad A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0026: MOVE (r5 I:??[OBJECT, ARRAY]) = (r6 I:??[OBJECT, ARRAY]) (LINE:39), block:B:10:0x0026 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.IOException, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r5v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r6v1 */
    public InputStream O_0010() throws Throwable {
        Cursor cursorO_0001;
        Object r6 = null;
        String string;
        boolean zIsEmpty;
        ContentResolver contentResolver;
        File file;
        InputStream inputStreamOpenInputStream;
        int iO_0013;
        Uri uri = (Uri) this.f208O_0002;
        O_0006 o_0006 = (O_0006) this.f209O_0003;
        var r5 = 0;
        InputStream inputStreamOpenInputStream2 = null;
        try {
            try {
                cursorO_0001 = o_0006.f211O_0001.O_0001(uri);
                if (cursorO_0001 != null) {
                    try {
                        if (cursorO_0001.moveToFirst()) {
                            string = cursorO_0001.getString(0);
                            cursorO_0001.close();
                        }
                    } catch (SecurityException e) {
                        e = e;
                        if (Log.isLoggable("ThumbStreamOpener", 3)) {
                            Log.d("ThumbStreamOpener", "Failed to query for thumbnail for Uri: " + uri, e);
                        }
                        if (cursorO_0001 != null) {
                        }
                        string = null;
                        zIsEmpty = TextUtils.isEmpty(string);
                        contentResolver = o_0006.f213O_0003;
                        if (zIsEmpty) {
                            inputStreamOpenInputStream = null;
                        } else {
                            file = new File(string);
                            if (file.exists()) {
                                inputStreamOpenInputStream = null;
                            } else {
                                inputStreamOpenInputStream = null;
                            }
                        }
                        if (inputStreamOpenInputStream != null) {
                            try {
                                try {
                                    inputStreamOpenInputStream2 = contentResolver.openInputStream(uri);
                                    iO_0013 = p_0050.O_0003.O_0013(o_0006.f214O_0006, inputStreamOpenInputStream2, o_0006.f212O_0002);
                                    if (inputStreamOpenInputStream2 != null) {
                                        try {
                                            inputStreamOpenInputStream2.close();
                                        } catch (IOException unused) {
                                        }
                                    }
                                } catch (IOException | NullPointerException e2) {
                                    if (Log.isLoggable("ThumbStreamOpener", 3)) {
                                        Log.d("ThumbStreamOpener", "Failed to open uri: " + uri, e2);
                                    }
                                    if (inputStreamOpenInputStream2 != null) {
                                        try {
                                            inputStreamOpenInputStream2.close();
                                        } catch (IOException unused2) {
                                        }
                                    }
                                    iO_0013 = -1;
                                }
                            } catch (Throwable th) {
                                if (0 != 0) {
                                    try {
                                        r5.close();
                                    } catch (IOException unused3) {
                                    }
                                }
                                throw th;
                            }
                        } else {
                            iO_0013 = -1;
                        }
                        if (iO_0013 != -1) {
                            return new O_0007(inputStreamOpenInputStream, iO_0013);
                        }
                        return inputStreamOpenInputStream;
                    }
                    zIsEmpty = TextUtils.isEmpty(string);
                    contentResolver = o_0006.f213O_0003;
                    if (zIsEmpty) {
                        inputStreamOpenInputStream = null;
                    } else {
                        file = new File(string);
                        if (file.exists() || 0 >= file.length()) {
                            inputStreamOpenInputStream = null;
                        } else {
                            Uri uriFromFile = Uri.fromFile(file);
                            try {
                                inputStreamOpenInputStream = contentResolver.openInputStream(uriFromFile);
                            } catch (NullPointerException e3) {
                                throw ((FileNotFoundException) new FileNotFoundException("NPE opening uri: " + uri + " -> " + uriFromFile).initCause(e3));
                            }
                        }
                    }
                    if (inputStreamOpenInputStream != null) {
                        inputStreamOpenInputStream2 = contentResolver.openInputStream(uri);
                        iO_0013 = p_0050.O_0003.O_0013(o_0006.f214O_0006, inputStreamOpenInputStream2, o_0006.f212O_0002);
                        if (inputStreamOpenInputStream2 != null) {
                            inputStreamOpenInputStream2.close();
                        }
                    } else {
                        iO_0013 = -1;
                    }
                    if (iO_0013 != -1) {
                        return new O_0007(inputStreamOpenInputStream, iO_0013);
                    }
                    return inputStreamOpenInputStream;
                }
                if (cursorO_0001 != null) {
                    cursorO_0001.close();
                }
            } catch (SecurityException e4) {
                e = e4;
                cursorO_0001 = null;
            } catch (Throwable th2) {
                th = th2;
                if (r5 != 0) {
                    r5.close();
                }
                throw th;
            }
            string = null;
            zIsEmpty = TextUtils.isEmpty(string);
            contentResolver = o_0006.f213O_0003;
            if (zIsEmpty) {
                inputStreamOpenInputStream = null;
            } else {
                file = new File(string);
                if (file.exists()) {
                    inputStreamOpenInputStream = null;
                } else {
                    inputStreamOpenInputStream = null;
                }
            }
            if (inputStreamOpenInputStream != null) {
                inputStreamOpenInputStream2 = contentResolver.openInputStream(uri);
                iO_0013 = p_0050.O_0003.O_0013(o_0006.f214O_0006, inputStreamOpenInputStream2, o_0006.f212O_0002);
                if (inputStreamOpenInputStream2 != null) {
                    inputStreamOpenInputStream2.close();
                }
            } else {
                iO_0013 = -1;
            }
            if (iO_0013 != -1) {
                return new O_0007(inputStreamOpenInputStream, iO_0013);
            }
            return inputStreamOpenInputStream;
        } catch (Throwable th3) {
            th = th3;
            r5 = r6;
            if (r5 != 0) {
                r5.close();
            }
            throw th;
        }
    }

    @Override // com.bumptech.glide.load.data.O_0005
    public final void cancel() {
        int i = this.f207O_0001;
    }

    @Override // com.bumptech.glide.load.data.O_0005
    public final p_0004.O_0001 getDataSource() {
        switch (this.f207O_0001) {
            case 0:
                break;
            case 1:
                break;
        }
        return p_0004.O_0001.LOCAL;
    }

    private final void O_0005() {
    }

    private final void O_0009() {
    }

    private final void O_0008() {
    }
}
