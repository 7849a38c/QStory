package p005;

import java.util.concurrent.atomic.AtomicReference;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言世兰哲苏楪子.飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6108 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static final AtomicReference[] f16683;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final int f16684;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C6104 f16685 = new C6104(new byte[0], 0, 0, false);

    static {
        int iHighestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        f16684 = iHighestOneBit;
        AtomicReference[] atomicReferenceArr = new AtomicReference[iHighestOneBit];
        for (int i = 0; i < iHighestOneBit; i++) {
            atomicReferenceArr[i] = new AtomicReference();
        }
        f16683 = atomicReferenceArr;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final C6104 m11511() {
        AtomicReference atomicReference = f16683[(int) (Thread.currentThread().getId() & (((long) f16684) - 1))];
        C6104 c6104 = f16685;
        C6104 c61042 = (C6104) atomicReference.getAndSet(c6104);
        if (c61042 == c6104) {
            return new C6104();
        }
        if (c61042 == null) {
            atomicReference.set(null);
            return new C6104();
        }
        atomicReference.set(c61042.f16673);
        c61042.f16673 = null;
        c61042.f16676 = 0;
        return c61042;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final void m11512(C6104 c6104) {
        c6104.getClass();
        if (c6104.f16673 != null || c6104.f16679 != null) {
            C5880.m11230("Failed requirement.");
            return;
        }
        if (c6104.f16675) {
            return;
        }
        AtomicReference atomicReference = f16683[(int) (Thread.currentThread().getId() & (((long) f16684) - 1))];
        C6104 c61042 = f16685;
        C6104 c61043 = (C6104) atomicReference.getAndSet(c61042);
        if (c61043 == c61042) {
            return;
        }
        int i = c61043 != null ? c61043.f16676 : 0;
        if (i >= 65536) {
            atomicReference.set(c61043);
            return;
        }
        c6104.f16673 = c61043;
        c6104.f16677 = 0;
        c6104.f16676 = i + 8192;
        atomicReference.set(c6104);
    }
}
