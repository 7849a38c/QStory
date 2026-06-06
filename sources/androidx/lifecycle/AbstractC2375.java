package androidx.lifecycle;

import android.os.Looper;
import androidx.activity.AbstractC0053;
import java.util.Map;
import p183.C7757;
import p183.C7759;
import p183.C7760;
import p191.C7800;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: androidx.lifecycle.飘花落叶言子世哲楪兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2375 {

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public static final Object f6997 = new Object();

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public volatile Object f6998;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public volatile Object f6999;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public boolean f7000;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public boolean f7004;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public int f7005;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public boolean f7006;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final Object f7003 = new Object();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C7757 f7002 = new C7757();

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public int f7001 = 0;

    public AbstractC2375() {
        Object obj = f6997;
        this.f6998 = obj;
        this.f6999 = obj;
        this.f7005 = -1;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static void m4482(String str) {
        C7800.m13128().f21276.getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        C5880.m11233(AbstractC0053.m156("Cannot invoke ", str, " on a background thread"));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final void m4483(InterfaceC2370 interfaceC2370) {
        Object obj;
        m4482("observeForever");
        C2376 c2376 = new C2376(this, interfaceC2370);
        C7757 c7757 = this.f7002;
        C7760 c7760Mo13075 = c7757.mo13075(interfaceC2370);
        if (c7760Mo13075 != null) {
            obj = c7760Mo13075.f21060;
        } else {
            C7760 c7760 = new C7760(interfaceC2370, c2376);
            c7757.f21052++;
            C7760 c77602 = c7757.f21053;
            if (c77602 == null) {
                c7757.f21055 = c7760;
                c7757.f21053 = c7760;
            } else {
                c77602.f21061 = c7760;
                c7760.f21059 = c77602;
                c7757.f21053 = c7760;
            }
            obj = null;
        }
        if (((C2376) obj) != null) {
            return;
        }
        c2376.m4485(true);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final void m4484(C2376 c2376) {
        if (this.f7004) {
            this.f7006 = true;
            return;
        }
        this.f7004 = true;
        do {
            this.f7006 = false;
            if (c2376 != null) {
                if (c2376.f7009) {
                    int i = c2376.f7008;
                    int i2 = this.f7005;
                    if (i < i2) {
                        c2376.f7008 = i2;
                        c2376.f7010.mo4454(this.f6999);
                    }
                }
                c2376 = null;
            } else {
                C7757 c7757 = this.f7002;
                c7757.getClass();
                C7759 c7759 = new C7759(c7757);
                c7757.f21054.put(c7759, Boolean.FALSE);
                while (c7759.hasNext()) {
                    C2376 c23762 = (C2376) ((Map.Entry) c7759.next()).getValue();
                    if (c23762.f7009) {
                        int i3 = c23762.f7008;
                        int i4 = this.f7005;
                        if (i3 < i4) {
                            c23762.f7008 = i4;
                            c23762.f7010.mo4454(this.f6999);
                        }
                    }
                    if (this.f7006) {
                        break;
                    }
                }
            }
        } while (this.f7006);
        this.f7004 = false;
    }
}
