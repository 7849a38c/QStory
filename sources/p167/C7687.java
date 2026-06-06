package p167;

import android.os.Build;
import androidx.appcompat.app.C0108;
import androidx.compose.animation.core.C0325;
import androidx.viewpager2.widget.RunnableC2548;
import java.util.ArrayList;
import p251.AbstractC8170;
import p253.AbstractC8186;

/* JADX INFO: renamed from: 飘花落叶言子哲苏兰楪世.飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7687 extends AbstractC8170 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final /* synthetic */ C7686 f20879;

    public C7687(C7686 c7686) {
        this.f20879 = c7686;
    }

    @Override // p251.AbstractC8170
    /* JADX INFO: renamed from: 飘花落叶言子世楪苏兰哲, reason: contains not printable characters */
    public final void mo12948(C0325 c0325) {
        C7686 c7686 = this.f20879;
        c7686.f20876 = c0325;
        C0325 c03252 = c7686.f20876;
        C7708 c7708 = c7686.f20878;
        c7686.f20877 = new C0108(c03252, c7708.f20929, c7708.f20930, Build.VERSION.SDK_INT >= 34 ? AbstractC7698.m12959() : AbstractC8186.m13679());
        C7708 c77082 = c7686.f20878;
        ArrayList arrayList = new ArrayList();
        c77082.f20927.writeLock().lock();
        try {
            c77082.f20925 = 1;
            arrayList.addAll(c77082.f20926);
            c77082.f20926.clear();
            c77082.f20927.writeLock().unlock();
            c77082.f20924.post(new RunnableC2548(arrayList, c77082.f20925, (Throwable) null));
        } catch (Throwable th) {
            c77082.f20927.writeLock().unlock();
            throw th;
        }
    }

    @Override // p251.AbstractC8170
    /* JADX INFO: renamed from: 飘花落叶言子世楪苏哲兰, reason: contains not printable characters */
    public final void mo12949(Throwable th) {
        this.f20879.f20878.m12968(th);
    }
}
