package p_0023;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;
import android.util.LruCache;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.github.tvbox.osc.bean.XmlTv;
import com.github.tvbox.osc.ui.activity.LoginActivity;
import com.orhanobut.hawk.Hawk;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import org.fourthline.cling.model.ServiceReference;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import java.util.Map.Entry;

/* JADX INFO: loaded from: classes.dex */
public final class O_0008 extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public static volatile O_0008 f1380O_0003;

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final ReentrantLock f1381O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final LruCache f1382O_0002;

    public O_0008(Context context) {
        super(context, O_0008DbPath(), (SQLiteDatabase.CursorFactory) null, 1);
        this.f1381O_0001 = new ReentrantLock();
        this.f1382O_0002 = new LruCache((int) ((Runtime.getRuntime().maxMemory() / 8) / 1024));
    }

    private static String O_0008DbPath() {
        String strO_0015;
        if (((Boolean) Hawk.get("EPG缓存路径", Boolean.valueOf(O_0018.O_0004().f1491O_0042))).booleanValue()) {
            String str = O_0001.f1327O_0003;
            File file = new File(str);
            if (file.canRead() && file.canWrite()) {
                StringBuilder sb = new StringBuilder();
                sb.append(O_0001.f1327O_0003);
                sb.append(ServiceReference.DELIMITER);
                strO_0015 = p_0008.O_0001.O_0015(sb, O_0001.f1336O_0013, "/epgCache/tv_epg.db");
                File parentFile = new File(strO_0015).getParentFile();
                if (parentFile != null && !parentFile.exists()) {
                    parentFile.mkdirs();
                }
            } else {
                strO_0015 = "tv_epg.db";
            }
        } else {
            strO_0015 = "tv_epg.db";
        }
        return strO_0015;
    }

    public static JSONObject O_0002(String str, String str2, ArrayList arrayList) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("channel_name", str);
        jSONObject.put(p_0074.O_0008.DATE, str2);
        JSONArray jSONArray = new JSONArray();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            XmlTv xmlTv = (XmlTv) it.next();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(TtmlNode.START, xmlTv.getStartTime());
            jSONObject2.put(TtmlNode.END, xmlTv.getEndTime());
            jSONObject2.put("title", xmlTv.getTitle());
            jSONObject2.put("desc", xmlTv.getDesc());
            jSONArray.put(jSONObject2);
        }
        jSONObject.put("epg_data", jSONArray);
        return jSONObject;
    }

    public static Set O_0003(String str, HashMap map) {
        Set set = (Set) map.get(str);
        if (set != null && !set.isEmpty()) {
            return set;
        }
        for (Map.Entry entry : (Iterable<Map.Entry>) (Iterable) (map.entrySet())) {
            String str2 = (String) entry.getKey();
            if (str.contains(str2) || str2.contains(str)) {
                return (Set) entry.getValue();
            }
        }
        for (Map.Entry entry2 : (Iterable<Map.Entry>) (Iterable) (map.entrySet())) {
            for (String str3 : (Iterable<String>) (Iterable) ((Set) entry2.getValue())) {
                if (str.contains(str3) || str3.contains(str)) {
                    return (Set) entry2.getValue();
                }
            }
        }
        return null;
    }

    public static String O_0006(String str, String str2) {
        return str.toLowerCase() + "_" + str2;
    }

    public static O_0008 O_0005(Context context) {
        if (f1380O_0003 == null) {
            synchronized (O_0008.class) {
                try {
                    if (f1380O_0003 == null) {
                        f1380O_0003 = new O_0008(context.getApplicationContext());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f1380O_0003;
    }

    public final int O_0001(HashMap map, HashMap map2) throws Throwable {
        SQLiteDatabase writableDatabase;
        if (map2 == null || map2.isEmpty()) {
            return 0;
        }
        ReentrantLock reentrantLock = this.f1381O_0001;
        reentrantLock.lock();
        try {
            writableDatabase = getWritableDatabase();
            if (writableDatabase == null) {
                if (writableDatabase != null && writableDatabase.inTransaction()) {
                    writableDatabase.endTransaction();
                }
                reentrantLock.unlock();
                return 0;
            }
            try {
                writableDatabase.beginTransaction();
                int i = 0;
                for (Map.Entry entry : (Iterable<Map.Entry>) (Iterable) (map2.entrySet())) {
                    String[] strArrSplit = ((String) entry.getKey()).split("_");
                    if (strArrSplit.length >= 2) {
                        String str = strArrSplit[0];
                        String str2 = strArrSplit[1];
                        ArrayList arrayList = (ArrayList) entry.getValue();
                        Set setO_0003 = (Set) map.get(str);
                        if (setO_0003 == null || setO_0003.isEmpty()) {
                            setO_0003 = O_0003(str, map);
                            if (setO_0003 != null && !setO_0003.isEmpty()) {
                            }
                        }
                        Iterator it = setO_0003.iterator();
                        while (it.hasNext()) {
                            String lowerCase = ((String) it.next()).toLowerCase();
                            try {
                                if (O_0009(writableDatabase, lowerCase, str2, O_0002(lowerCase, str2, arrayList).toString())) {
                                    i++;
                                }
                            } catch (JSONException unused) {
                            }
                        }
                    }
                }
                writableDatabase.setTransactionSuccessful();
                if (writableDatabase.inTransaction()) {
                    writableDatabase.endTransaction();
                }
                reentrantLock.unlock();
                return i;
            } catch (Throwable th) {
                if (writableDatabase != null && writableDatabase.inTransaction()) {
                    writableDatabase.endTransaction();
                }
                reentrantLock.unlock();
                throw th;
            }
        } catch (Throwable th2) {
            writableDatabase = null;
        }
        return 0;
    }

    public final boolean O_0009(SQLiteDatabase sQLiteDatabase, String str, String str2, String str3) {
        String strO_0006 = O_0006(str, str2);
        ContentValues contentValues = new ContentValues();
        contentValues.put("channel_key", strO_0006);
        contentValues.put("channel_name", str.toLowerCase());
        contentValues.put(p_0074.O_0008.DATE, str2);
        contentValues.put("json_data", str3);
        contentValues.put("last_update", Long.valueOf(System.currentTimeMillis()));
        try {
            boolean z = sQLiteDatabase.insertWithOnConflict("epg_data", null, contentValues, 5) != -1;
            if (z) {
                this.f1382O_0002.remove(strO_0006);
            }
            return z;
        } catch (Exception unused) {
            return false;
        }
    }

    public final void O_0008(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        ReentrantLock reentrantLock = this.f1381O_0001;
        reentrantLock.lock();
        try {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            if (writableDatabase == null) {
                return;
            }
            String strO_0006 = O_0006(str, str2);
            ContentValues contentValues = new ContentValues();
            contentValues.put("channel_key", strO_0006);
            contentValues.put("channel_name", str.toLowerCase());
            contentValues.put(p_0074.O_0008.DATE, str2);
            contentValues.put("json_data", str3);
            contentValues.put("last_update", Long.valueOf(System.currentTimeMillis()));
            if (writableDatabase.insertWithOnConflict("epg_data", null, contentValues, 5) != -1) {
                this.f1382O_0002.remove(strO_0006);
            }
            return;
        } catch (Exception e) {
            e.printStackTrace();
            return;
        } finally {
            reentrantLock.unlock();
        }
        reentrantLock.unlock();
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final SQLiteDatabase getReadableDatabase() {
        try {
            return super.getReadableDatabase();
        } catch (SQLiteException e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final SQLiteDatabase getWritableDatabase() {
        try {
            return super.getWritableDatabase();
        } catch (SQLiteException e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE epg_data (_id INTEGER PRIMARY KEY AUTOINCREMENT,channel_key TEXT UNIQUE,channel_name TEXT NOT NULL,date TEXT NOT NULL,json_data TEXT,last_update INTEGER DEFAULT 0)");
        sQLiteDatabase.execSQL("CREATE INDEX idx_channel_key ON epg_data(channel_key)");
        sQLiteDatabase.execSQL("CREATE INDEX idx_channel_date ON epg_data(channel_name, date)");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        onUpgrade(sQLiteDatabase, i, i2);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS epg_data");
        onCreate(sQLiteDatabase);
        this.f1382O_0002.evictAll();
    }
}
