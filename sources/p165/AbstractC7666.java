package p165;

import com.alibaba.fastjson2.C2941;
import java.util.ArrayList;
import kotlin.reflect.jvm.internal.impl.types.C4870;
import p033.AbstractC6321;
import p305.InterfaceC8624;

/* JADX INFO: renamed from: 飘花落叶言子哲苏世兰楪.飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7666 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final AbstractC6321 f20823;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final InterfaceC8624 f20824;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final float f20827;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public static final C7669 f20819 = new C7669(1);

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public static final C7669 f20820 = new C7669(2);

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    public static final C7669 f20816 = new C7669(3);

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
    public static final C7669 f20815 = new C7669(4);

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
    public static final C7669 f20817 = new C7669(5);

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public static final C7669 f20818 = new C7669(0);

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public float f20826 = 0.0f;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public float f20825 = Float.MAX_VALUE;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public boolean f20822 = false;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final float f20821 = -3.4028235E38f;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public long f20828 = 0;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final ArrayList f20829 = new ArrayList();

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public final ArrayList f20830 = new ArrayList();

    public AbstractC7666(InterfaceC8624 interfaceC8624, AbstractC6321 abstractC6321) {
        this.f20824 = interfaceC8624;
        this.f20823 = abstractC6321;
        if (abstractC6321 == f20816 || abstractC6321 == f20815 || abstractC6321 == f20817) {
            this.f20827 = 0.1f;
            return;
        }
        if (abstractC6321 == f20818) {
            this.f20827 = 0.00390625f;
        } else if (abstractC6321 == f20819 || abstractC6321 == f20820) {
            this.f20827 = 0.002f;
        } else {
            this.f20827 = 1.0f;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static C7670 m12939() {
        ThreadLocal threadLocal = C7670.f20832;
        if (threadLocal.get() == null) {
            threadLocal.set(new C7670(new C4870(19)));
        }
        return (C7670) threadLocal.get();
    }

    public void removeEndListener(InterfaceC7668 interfaceC7668) {
        ArrayList arrayList = this.f20829;
        int iIndexOf = arrayList.indexOf(interfaceC7668);
        if (iIndexOf >= 0) {
            arrayList.set(iIndexOf, null);
        }
    }

    public void removeUpdateListener(InterfaceC7667 interfaceC7667) {
        ArrayList arrayList = this.f20830;
        int iIndexOf = arrayList.indexOf(interfaceC7667);
        if (iIndexOf >= 0) {
            arrayList.set(iIndexOf, null);
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final void m12940(float f) {
        this.f20823.mo7073(this.f20824, f);
        int i = 0;
        while (true) {
            ArrayList arrayList = this.f20830;
            if (i >= arrayList.size()) {
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    if (arrayList.get(size) == null) {
                        arrayList.remove(size);
                    }
                }
                return;
            }
            if (arrayList.get(i) != null) {
                arrayList.get(i).getClass();
                C2941.m6336();
                return;
            }
            i++;
        }
    }
}
