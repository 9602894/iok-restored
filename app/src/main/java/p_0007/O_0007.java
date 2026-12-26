package p_0007;

import org.fourthline.cling.model.gena.GENASubscription;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O_0007 implements Runnable {

    /* JADX INFO: renamed from: O_0001, reason: collision with root package name */
    public final /* synthetic */ int f87O_0001;

    /* JADX INFO: renamed from: O_0002, reason: collision with root package name */
    public final /* synthetic */ O_0014 f88O_0002;

    /* JADX INFO: renamed from: O_0003, reason: collision with root package name */
    public final /* synthetic */ GENASubscription f89O_0003;

    public /* synthetic */ O_0007(O_0014 o_0014, GENASubscription gENASubscription, int i) {
        this.f87O_0001 = i;
        this.f88O_0002 = o_0014;
        this.f89O_0003 = gENASubscription;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f87O_0001) {
            case 0:
                O_0014 this$0 = this.f88O_0002;
                kotlin.jvm.internal.O_0007.O_0005(this$0, "this$0");
                GENASubscription subscription = this.f89O_0003;
                kotlin.jvm.internal.O_0007.O_0005(subscription, "$subscription");
                subscription.getSubscriptionId();
                this$0.f95O_0002.O_0006();
                break;
            case 1:
                O_0014 this$1 = this.f88O_0002;
                kotlin.jvm.internal.O_0007.O_0005(this$1, "this$0");
                GENASubscription subscription2 = this.f89O_0003;
                kotlin.jvm.internal.O_0007.O_0005(subscription2, "$subscription");
                subscription2.getSubscriptionId();
                this$1.f95O_0002.O_0005();
                break;
            default:
                O_0014 this$2 = this.f88O_0002;
                kotlin.jvm.internal.O_0007.O_0005(this$2, "this$0");
                GENASubscription subscription3 = this.f89O_0003;
                kotlin.jvm.internal.O_0007.O_0005(subscription3, "$subscription");
                subscription3.getSubscriptionId();
                this$2.f95O_0002.O_0010();
                break;
        }
    }
}
