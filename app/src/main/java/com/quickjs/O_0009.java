package com.quickjs;

import androidx.media3.common.util.ListenerSet;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import com.tencent.smtt.sdk.TbsVideoCacheTask;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class O_0009 implements O_0011, ListenerSet.Event {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f3810O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ Object f3811O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ long f3812O_0003;

    /* JADX INFO: renamed from: O_0006, reason: collision with root package name */
    public final /* synthetic */ Object f3813O_0006;

    public /* synthetic */ O_0009(AnalyticsListener.EventTime eventTime, Object obj, long j) {
        this.f3810O_0001 = 2;
        this.f3811O_0002 = eventTime;
        this.f3813O_0006 = obj;
        this.f3812O_0003 = j;
    }

    @Override // androidx.media3.common.util.ListenerSet.Event
    public void invoke(Object obj) {
        ((AnalyticsListener) obj).onRenderedFirstFrame((AnalyticsListener.EventTime) this.f3811O_0002, this.f3813O_0006, this.f3812O_0003);
    }

    @Override // com.quickjs.O_0011
    public Object run() {
        switch (this.f3810O_0001) {
            case 0:
                return Boolean.valueOf(((O_0015) this.f3811O_0002).f3849O_0002._contains(this.f3812O_0003, (JSObject) this.f3813O_0006, TbsVideoCacheTask.KEY_VIDEO_CACHE_PARAM_FILENAME));
            default:
                return ((O_0015) this.f3811O_0002).f3849O_0002._getKeys(this.f3812O_0003, (JSObject) this.f3813O_0006);
        }
    }

    public /* synthetic */ O_0009(O_0015 o_0015, long j, JSObject jSObject, int i) {
        this.f3810O_0001 = i;
        this.f3811O_0002 = o_0015;
        this.f3812O_0003 = j;
        this.f3813O_0006 = jSObject;
    }
}
