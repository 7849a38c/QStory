package p192;

import android.view.View;
import android.view.animation.Interpolator;
import androidx.appcompat.widget.C0157;
import androidx.core.view.C2282;
import androidx.core.view.InterfaceC2283;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世.飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7813 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public boolean f21334;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public InterfaceC2283 f21335;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public Interpolator f21336;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public long f21337 = -1;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final C0157 f21333 = new C0157(this);

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final ArrayList f21338 = new ArrayList();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final void m13139() {
        View view;
        if (this.f21334) {
            return;
        }
        for (C2282 c2282 : this.f21338) {
            long j = this.f21337;
            if (j >= 0) {
                c2282.m4260(j);
            }
            Interpolator interpolator = this.f21336;
            if (interpolator != null && (view = (View) c2282.f6629.get()) != null) {
                view.animate().setInterpolator(interpolator);
            }
            if (this.f21335 != null) {
                c2282.m4259(this.f21333);
            }
            View view2 = (View) c2282.f6629.get();
            if (view2 != null) {
                view2.animate().start();
            }
        }
        this.f21334 = true;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final void m13140() {
        if (this.f21334) {
            Iterator it = this.f21338.iterator();
            while (it.hasNext()) {
                ((C2282) it.next()).m4261();
            }
            this.f21334 = false;
        }
    }
}
