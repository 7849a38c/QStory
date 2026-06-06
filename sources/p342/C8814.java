package p342;

import android.location.Location;
import android.location.LocationListener;
import android.os.Bundle;
import com.bumptech.glide.AbstractC3056;
import java.util.concurrent.CountDownLatch;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: renamed from: 飘花落叶言苏哲世子楪兰.飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C8814 implements LocationListener {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final /* synthetic */ CountDownLatch f24801;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ Ref$ObjectRef f24802;

    public C8814(Ref$ObjectRef ref$ObjectRef, CountDownLatch countDownLatch) {
        this.f24802 = ref$ObjectRef;
        this.f24801 = countDownLatch;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.location.LocationListener
    public final void onLocationChanged(Location location) {
        AbstractC3056.m6668(-3540416486116183731L);
        location.getClass();
        this.f24802.element = location;
        this.f24801.countDown();
    }

    @Override // android.location.LocationListener
    public final void onProviderDisabled(String str) {
        AbstractC3056.m6668(-3540719057972252339L);
        str.getClass();
    }

    @Override // android.location.LocationListener
    public final void onProviderEnabled(String str) {
        AbstractC3056.m6668(-3540719057972252339L);
        str.getClass();
    }

    @Override // android.location.LocationListener
    public final void onStatusChanged(String str, int i, Bundle bundle) {
    }
}
