package p012;

import java.util.Iterator;
import p013.C6178;
import p013.C6179;
import p017.AbstractC6235;
import p052.InterfaceC6539;

/* JADX INFO: renamed from: 飘花落叶言世兰楪哲子苏.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6163 extends AbstractC6164 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final /* synthetic */ Object f16809;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final /* synthetic */ int f16810 = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6163(C6179 c6179, String str) {
        super(str);
        this.f16809 = c6179;
    }

    @Override // p012.AbstractC6164
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final long mo11595() {
        switch (this.f16810) {
            case 0:
                ((InterfaceC6539) this.f16809).invoke();
                return -1L;
            default:
                C6179 c6179 = (C6179) this.f16809;
                long jNanoTime = System.nanoTime();
                long j = (jNanoTime - c6179.f16919) + 1;
                Iterator it = c6179.f16916.iterator();
                it.getClass();
                C6178 c6178 = null;
                long j2 = Long.MAX_VALUE;
                int i = 0;
                C6178 c61782 = null;
                C6178 c61783 = null;
                int i2 = 0;
                while (it.hasNext()) {
                    C6178 c61784 = (C6178) it.next();
                    c61784.getClass();
                    synchronized (c61784) {
                        if (c6179.m11633(c61784, jNanoTime) > 0) {
                            i2++;
                        } else {
                            long j3 = c61784.f16907;
                            if (j3 < j) {
                                j = j3;
                                c61782 = c61784;
                            }
                            i++;
                            if (j3 < j2) {
                                j2 = j3;
                                c61783 = c61784;
                            }
                        }
                    }
                }
                if (c61782 != null) {
                    c6178 = c61782;
                } else if (i > 5) {
                    j = j2;
                    c6178 = c61783;
                } else {
                    j = -1;
                }
                if (c6178 == null) {
                    if (c61783 != null) {
                        return (j2 + c6179.f16919) - jNanoTime;
                    }
                    if (i2 > 0) {
                        return c6179.f16919;
                    }
                    return -1L;
                }
                synchronized (c6178) {
                    if (c6178.f16909.isEmpty() && c6178.f16907 == j) {
                        c6178.f16915 = true;
                        c6179.f16916.remove(c6178);
                        AbstractC6235.m11704(c6178.f16901);
                        if (!c6179.f16916.isEmpty()) {
                            return 0L;
                        }
                        C6162 c6162 = c6179.f16918;
                        synchronized (c6162.f16808) {
                            if (c6162.m11594()) {
                                c6162.f16808.m11588(c6162);
                            }
                            break;
                        }
                        return 0L;
                    }
                    return 0L;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6163(String str, InterfaceC6539 interfaceC6539) {
        super(str);
        this.f16809 = interfaceC6539;
    }
}
