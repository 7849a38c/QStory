package p228;

import java.util.ArrayDeque;

/* JADX INFO: renamed from: 飘花落叶言楪世子哲兰苏.飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8030 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final ArrayDeque f22185 = new ArrayDeque(0);

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public Object f22186;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static C8030 m13479(Object obj) {
        C8030 c8030;
        ArrayDeque arrayDeque = f22185;
        synchronized (arrayDeque) {
            c8030 = (C8030) arrayDeque.poll();
        }
        if (c8030 == null) {
            c8030 = new C8030();
        }
        c8030.f22186 = obj;
        return c8030;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C8030) && this.f22186.equals(((C8030) obj).f22186);
    }

    public final int hashCode() {
        return this.f22186.hashCode();
    }
}
