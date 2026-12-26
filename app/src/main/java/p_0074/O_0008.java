package p_0074;

import android.content.ContentValues;
import android.database.Cursor;
import android.os.SystemClock;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0008 implements Serializable {
    public static final String CURRENT_SIZE = "currentSize";
    public static final String DATE = "date";
    public static final int ERROR = 4;
    public static final String EXTRA1 = "extra1";
    public static final String EXTRA2 = "extra2";
    public static final String EXTRA3 = "extra3";
    public static final String FILE_NAME = "fileName";
    public static final String FILE_PATH = "filePath";
    public static final int FINISH = 5;
    public static final String FOLDER = "folder";
    public static final String FRACTION = "fraction";
    public static final int LOADING = 2;
    public static final int NONE = 0;
    public static final int PAUSE = 3;
    public static final String PRIORITY = "priority";
    public static final String REQUEST = "request";
    public static final String STATUS = "status";
    public static final String TAG = "tag";
    public static final String TOTAL_SIZE = "totalSize";
    public static final String URL = "url";
    public static final int WAITING = 1;
    private static final long serialVersionUID = 6353658567594109891L;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public transient long f1636O_0001;
    public long currentSize;
    public Throwable exception;
    public Serializable extra1;
    public Serializable extra2;
    public Serializable extra3;
    public String fileName;
    public String filePath;
    public String folder;
    public float fraction;
    public com.lzy.okgo.request.base.O_0005 request;
    public transient long speed;
    public int status;
    public String tag;
    public String url;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public transient long f1637O_0002 = SystemClock.elapsedRealtime();
    public long totalSize = -1;
    public int priority = 0;
    public long date = System.currentTimeMillis();

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final transient ArrayList f1638O_0003 = new ArrayList();

    public static ContentValues buildContentValues(O_0008 o_0008) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(TAG, o_0008.tag);
        contentValues.put("url", o_0008.url);
        contentValues.put(FOLDER, o_0008.folder);
        contentValues.put("filePath", o_0008.filePath);
        contentValues.put(FILE_NAME, o_0008.fileName);
        contentValues.put(FRACTION, Float.valueOf(o_0008.fraction));
        contentValues.put(TOTAL_SIZE, Long.valueOf(o_0008.totalSize));
        contentValues.put(CURRENT_SIZE, Long.valueOf(o_0008.currentSize));
        contentValues.put("status", Integer.valueOf(o_0008.status));
        contentValues.put(PRIORITY, Integer.valueOf(o_0008.priority));
        contentValues.put(DATE, Long.valueOf(o_0008.date));
        try { contentValues.put(REQUEST, com.bumptech.glide.O_0006.O_0004(o_0008.request)); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
        try { contentValues.put(EXTRA1, com.bumptech.glide.O_0006.O_0004(o_0008.extra1)); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
        try { contentValues.put(EXTRA2, com.bumptech.glide.O_0006.O_0004(o_0008.extra2)); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
        try { contentValues.put(EXTRA3, com.bumptech.glide.O_0006.O_0004(o_0008.extra3)); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
        return contentValues;
    }

    public static ContentValues buildUpdateContentValues(O_0008 o_0008) {
        ContentValues contentValues = new ContentValues();
        contentValues.put(FRACTION, Float.valueOf(o_0008.fraction));
        contentValues.put(TOTAL_SIZE, Long.valueOf(o_0008.totalSize));
        contentValues.put(CURRENT_SIZE, Long.valueOf(o_0008.currentSize));
        contentValues.put("status", Integer.valueOf(o_0008.status));
        contentValues.put(PRIORITY, Integer.valueOf(o_0008.priority));
        contentValues.put(DATE, Long.valueOf(o_0008.date));
        return contentValues;
    }

    public static O_0008 changeProgress(O_0008 o_0008, long j, O_0009 o_0009) {
        return changeProgress(o_0008, j, o_0008.totalSize, o_0009);
    }

    public static O_0008 parseCursorToBean(Cursor cursor) {
        O_0008 o_0008 = new O_0008();
        o_0008.tag = cursor.getString(cursor.getColumnIndex(TAG));
        o_0008.url = cursor.getString(cursor.getColumnIndex("url"));
        o_0008.folder = cursor.getString(cursor.getColumnIndex(FOLDER));
        o_0008.filePath = cursor.getString(cursor.getColumnIndex("filePath"));
        o_0008.fileName = cursor.getString(cursor.getColumnIndex(FILE_NAME));
        o_0008.fraction = cursor.getFloat(cursor.getColumnIndex(FRACTION));
        o_0008.totalSize = cursor.getLong(cursor.getColumnIndex(TOTAL_SIZE));
        o_0008.currentSize = cursor.getLong(cursor.getColumnIndex(CURRENT_SIZE));
        o_0008.status = cursor.getInt(cursor.getColumnIndex("status"));
        o_0008.priority = cursor.getInt(cursor.getColumnIndex(PRIORITY));
        o_0008.date = cursor.getLong(cursor.getColumnIndex(DATE));
        try { o_0008.request = (com.lzy.okgo.request.base.O_0005) com.bumptech.glide.O_0006.O_0011(cursor.getBlob(cursor.getColumnIndex(REQUEST))); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
        try { o_0008.extra1 = (Serializable) com.bumptech.glide.O_0006.O_0011(cursor.getBlob(cursor.getColumnIndex(EXTRA1))); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
        try { o_0008.extra2 = (Serializable) com.bumptech.glide.O_0006.O_0011(cursor.getBlob(cursor.getColumnIndex(EXTRA2))); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
        try { o_0008.extra3 = (Serializable) com.bumptech.glide.O_0006.O_0011(cursor.getBlob(cursor.getColumnIndex(EXTRA3))); } catch (Throwable __wrapE) { throw new RuntimeException(__wrapE); }
        return o_0008;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || O_0008.class != obj.getClass()) {
            return false;
        }
        String str = this.tag;
        String str2 = ((O_0008) obj).tag;
        if (str != null) {
            return str.equals(str2);
        }
        return str2 == null;
    }

    public void from(O_0008 o_0008) {
        this.totalSize = o_0008.totalSize;
        this.currentSize = o_0008.currentSize;
        this.fraction = o_0008.fraction;
        this.speed = o_0008.speed;
        this.f1637O_0002 = o_0008.f1637O_0002;
        this.f1636O_0001 = o_0008.f1636O_0001;
    }

    public int hashCode() {
        String str = this.tag;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public String toString() {
        return "Progress{fraction=" + this.fraction + ", totalSize=" + this.totalSize + ", currentSize=" + this.currentSize + ", speed=" + this.speed + ", status=" + this.status + ", priority=" + this.priority + ", folder=" + this.folder + ", filePath=" + this.filePath + ", fileName=" + this.fileName + ", tag=" + this.tag + ", url=" + this.url + '}';
    }

    public static O_0008 changeProgress(O_0008 o_0008, long j, long j2, O_0009 o_0009) {
        o_0008.totalSize = j2;
        o_0008.currentSize += j;
        o_0008.f1636O_0001 += j;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j3 = jElapsedRealtime - o_0008.f1637O_0002;
        if (j3 >= 300 || o_0008.currentSize == j2) {
            if (j3 == 0) {
                j3 = 1;
            }
            o_0008.fraction = (o_0008.currentSize * 1.0f) / j2;
            long j4 = (o_0008.f1636O_0001 * 1000) / j3;
            ArrayList arrayList = o_0008.f1638O_0003;
            arrayList.add(Long.valueOf(j4));
            if (arrayList.size() > 10) {
                arrayList.remove(0);
            }
            Iterator it = arrayList.iterator();
            long jLongValue = 0;
            while (it.hasNext()) {
                jLongValue = (long) (jLongValue + ((Long) it.next()).longValue());
            }
            o_0008.speed = jLongValue / ((long) arrayList.size());
            o_0008.f1637O_0002 = jElapsedRealtime;
            o_0008.f1636O_0001 = 0L;
            if (o_0009 != null) {
                com.lzy.okgo.request.base.O_0002 o_0002 = (com.lzy.okgo.request.base.O_0002) ((p_0042.O_0001) o_0009).f1055O_0002;
                o_0002.f3790O_0002.getClass();
                com.lzy.okgo.request.base.O_0006 o_0006 = o_0002.f3790O_0002;
                o_0006.getClass();
                p_0064.O_0001.f1615O_0001.f1616O_0001.post(new p_0015.O_0001(o_0006, o_0008));
            }
        }
        return o_0008;
    }
}
