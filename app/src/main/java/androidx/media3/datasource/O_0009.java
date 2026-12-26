package androidx.media3.datasource;

import com.google.common.base.O_0021;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0009 implements O_0021 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2326O_0001;

    public /* synthetic */ O_0009(int i) {
        this.f2326O_0001 = i;
    }

    @Override // com.google.common.base.O_0021
    public final boolean apply(Object obj) {
        switch (this.f2326O_0001) {
            case 0:
                return DefaultHttpDataSource.NullFilteringHeadersMap.lambda$entrySet$1((Map.Entry) obj);
            case 1:
                return DefaultHttpDataSource.NullFilteringHeadersMap.lambda$keySet$0((String) obj);
            default:
                return O_0008.O_0001((String) obj);
        }
    }
}
