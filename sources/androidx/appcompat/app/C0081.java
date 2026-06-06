package androidx.appcompat.app;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import p320.C8709;
import p320.RunnableC8710;

/* JADX INFO: renamed from: androidx.appcompat.app.飘花落叶言子世苏哲楪兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C0081 extends BroadcastReceiver {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final /* synthetic */ Object f234;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ int f235;

    public /* synthetic */ C0081(Object obj, int i) {
        this.f235 = i;
        this.f234 = obj;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        int i = this.f235;
        Object obj = this.f234;
        switch (i) {
            case 0:
                ((AbstractC0080) obj).mo313();
                break;
            default:
                C8709 c8709 = (C8709) obj;
                c8709.f24572.execute(new RunnableC8710(c8709, 1));
                C8709.m14387(context);
                break;
        }
    }
}
