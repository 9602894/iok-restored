package p_0011;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.provider.MediaStore;

/* JADX INFO: loaded from: classes.dex */
public final class O_0001 implements O_0003 {

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public static final String[] f203O_0003 = {"_data"};

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public static final String[] f204O_0006 = {"_data"};

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f205O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final ContentResolver f206O_0002;

    public /* synthetic */ O_0001(ContentResolver contentResolver, int i) {
        this.f205O_0001 = i;
        this.f206O_0002 = contentResolver;
    }

    @Override // p_0011.O_0003
    public final Cursor O_0001(Uri uri) {
        switch (this.f205O_0001) {
            case 0:
                String lastPathSegment = uri.getLastPathSegment();
                return this.f206O_0002.query(MediaStore.Images.Thumbnails.EXTERNAL_CONTENT_URI, f203O_0003, "kind = 1 AND image_id = ?", new String[]{lastPathSegment}, null);
            default:
                String lastPathSegment2 = uri.getLastPathSegment();
                return this.f206O_0002.query(MediaStore.Video.Thumbnails.EXTERNAL_CONTENT_URI, f204O_0006, "kind = 1 AND video_id = ?", new String[]{lastPathSegment2}, null);
        }
    }
}
