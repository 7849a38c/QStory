package p057;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import p007.AbstractC6133;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言世子楪哲兰苏.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6848 implements InterfaceC6847 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public static final /* synthetic */ AtomicLongFieldUpdater f18292 = AtomicLongFieldUpdater.newUpdater(AbstractC6848.class, "top");

    /* JADX INFO: renamed from: top, reason: collision with root package name */
    private volatile /* synthetic */ long f25558top;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final int[] f18293;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final int f18294;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final AtomicReferenceArray f18295;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final int f18296;

    public AbstractC6848(int i) {
        if (i <= 0) {
            C5880.m11232(AbstractC6133.m11556(i, "capacity should be positive but it is "));
            throw null;
        }
        if (i > 536870911) {
            C5880.m11232(AbstractC6133.m11556(i, "capacity should be less or equal to 536870911 but it is "));
            throw null;
        }
        this.f25558top = 0L;
        int iHighestOneBit = Integer.highestOneBit((i * 4) - 1) * 2;
        this.f18296 = iHighestOneBit;
        this.f18294 = Integer.numberOfLeadingZeros(iHighestOneBit) + 1;
        int i2 = iHighestOneBit + 1;
        this.f18295 = new AtomicReferenceArray(i2);
        this.f18293 = new int[i2];
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        while (m12048() != null) {
        }
    }

    @Override // p057.InterfaceC6847
    /* JADX INFO: renamed from: 飘花落叶言子世兰哲苏楪 */
    public final void mo8344(Object obj) {
        obj.getClass();
        mo12049(obj);
        int iIdentityHashCode = ((System.identityHashCode(obj) * (-1640531527)) >>> this.f18294) + 1;
        int i = 0;
        while (i < 8) {
            AtomicReferenceArray atomicReferenceArray = this.f18295;
            while (!atomicReferenceArray.compareAndSet(iIdentityHashCode, null, obj)) {
                AbstractC6848 abstractC6848 = this;
                if (atomicReferenceArray.get(iIdentityHashCode) != null) {
                    iIdentityHashCode--;
                    if (iIdentityHashCode == 0) {
                        iIdentityHashCode = abstractC6848.f18296;
                    }
                    i++;
                    this = abstractC6848;
                } else {
                    this = abstractC6848;
                }
            }
            if (iIdentityHashCode <= 0) {
                C5880.m11230("index should be positive");
                return;
            }
            while (true) {
                long j = this.f25558top;
                long j2 = ((((j >> 32) & 4294967295L) + 1) << 32) | ((long) iIdentityHashCode);
                this.f18293[iIdentityHashCode] = (int) (4294967295L & j);
                AbstractC6848 abstractC68482 = this;
                if (f18292.compareAndSet(abstractC68482, j, j2)) {
                    return;
                } else {
                    this = abstractC68482;
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0009, code lost:
    
        r6 = 0;
        r1 = r10;
     */
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m12048() {
        /*
            r10 = this;
        L0:
            long r2 = r10.f25558top
            r0 = 0
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            r1 = 0
            if (r0 != 0) goto Lc
        L9:
            r6 = r1
            r1 = r10
            goto L2e
        Lc:
            r0 = 32
            long r4 = r2 >> r0
            r6 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r6
            r8 = 1
            long r4 = r4 + r8
            long r6 = r6 & r2
            int r6 = (int) r6
            if (r6 != 0) goto L1e
            goto L9
        L1e:
            int[] r1 = r10.f18293
            r1 = r1[r6]
            long r4 = r4 << r0
            long r0 = (long) r1
            long r4 = r4 | r0
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = p057.AbstractC6848.f18292
            r1 = r10
            boolean r10 = r0.compareAndSet(r1, r2, r4)
            if (r10 == 0) goto L39
        L2e:
            r10 = 0
            if (r6 != 0) goto L32
            return r10
        L32:
            java.util.concurrent.atomic.AtomicReferenceArray r0 = r1.f18295
            java.lang.Object r10 = r0.getAndSet(r6, r10)
            return r10
        L39:
            r10 = r1
            goto L0
        */
        throw new UnsupportedOperationException("Method not decompiled: p057.AbstractC6848.m12048():java.lang.Object");
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public abstract Object mo8356();

    @Override // p057.InterfaceC6847
    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世 */
    public final Object mo8345() {
        Object objM12048 = m12048();
        return objM12048 != null ? mo8357(objM12048) : mo8356();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public void mo12049(Object obj) {
        obj.getClass();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public Object mo8357(Object obj) {
        return obj;
    }
}
