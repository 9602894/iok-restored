package androidx.media3.extractor.text;

import androidx.media3.common.text.Cue;
import com.google.common.base.O_0004;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0001 implements O_0004 {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f2753O_0001;

    public /* synthetic */ O_0001(int i) {
        this.f2753O_0001 = i;
    }

    @Override // com.google.common.base.O_0004
    public final Object apply(Object obj) {
        switch (this.f2753O_0001) {
            case 0:
                return CuesWithTimingSubtitle.lambda$static$0((CuesWithTiming) obj);
            default:
                return ((Cue) obj).toSerializableBundle();
        }
    }
}
