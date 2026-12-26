package p_0126;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes2.dex */
public final class O_0003 extends SQLiteOpenHelper {
    static {
        new ReentrantLock();
    }

    public O_0003(android.content.Context context) {
        super(context, null, null, 1);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        throw null;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        try {
            onDowngradeImpl(sQLiteDatabase, i, i2);
        } catch (RuntimeException | Error e) {
            throw e;
        } catch (Throwable th) {
            throw new RuntimeException(th);
        }
    }

    private void onDowngradeImpl(SQLiteDatabase sQLiteDatabase, int i, int i2) throws Throwable {
        p_0047.O_0001.O_0022(sQLiteDatabase, null);
        throw null;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        try {
            onUpgradeImpl(sQLiteDatabase, i, i2);
        } catch (RuntimeException | Error e) {
            throw e;
        } catch (Throwable th) {
            throw new RuntimeException(th);
        }
    }

    private void onUpgradeImpl(SQLiteDatabase sQLiteDatabase, int i, int i2) throws Throwable {
        p_0047.O_0001.O_0022(sQLiteDatabase, null);
        throw null;
    }
}
