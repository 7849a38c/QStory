package p232;

import android.net.ConnectivityManager;
import android.net.Network;
import androidx.compose.foundation.lazy.layout.C0734;
import p222.AbstractC7984;

/* JADX INFO: renamed from: 飘花落叶言楪世苏兰哲子.飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8063 extends ConnectivityManager.NetworkCallback {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ C0734 f22251;

    public C8063(C0734 c0734) {
        this.f22251 = c0734;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        AbstractC7984.m13438().post(new RunnableC8062(this, true));
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        AbstractC7984.m13438().post(new RunnableC8062(this, false));
    }
}
