package p095;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState;

/* JADX INFO: renamed from: 飘花落叶言世苏哲楪子兰.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C7206 extends Thread {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲苏世, reason: contains not printable characters */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f19242 = AtomicIntegerFieldUpdater.newUpdater(C7206.class, "workerCtl$volatile");
    private volatile int indexInArray;
    private volatile Object nextParkedWorker;
    private volatile /* synthetic */ int workerCtl$volatile;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public long f19243;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public long f19244;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
    public final /* synthetic */ ExecutorC7205 f19245;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public int f19246;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
    public boolean f19247;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final Ref$ObjectRef f19248;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public CoroutineScheduler$WorkerState f19249;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final C7211 f19250;

    public C7206(ExecutorC7205 executorC7205, int i) {
        this.f19245 = executorC7205;
        setDaemon(true);
        setContextClassLoader(ExecutorC7205.class.getClassLoader());
        this.f19250 = new C7211();
        this.f19248 = new Ref$ObjectRef();
        this.f19249 = CoroutineScheduler$WorkerState.DORMANT;
        this.nextParkedWorker = ExecutorC7205.f19231;
        int iNanoTime = (int) System.nanoTime();
        this.f19246 = iNanoTime == 0 ? 42 : iNanoTime;
        m12421(i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:122:0x0004, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x0004, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0004, code lost:
    
        continue;
     */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            Method dump skipped, instruction units count: 415
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p095.C7206.run():void");
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final void m12421(int i) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f19245.f19236);
        sb.append("-worker-");
        sb.append(i == 0 ? "TERMINATED" : String.valueOf(i));
        setName(sb.toString());
        this.indexInArray = i;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final AbstractRunnableC7208 m12422() {
        int iM12423 = m12423(2);
        ExecutorC7205 executorC7205 = this.f19245;
        C7202 c7202 = executorC7205.f19237;
        C7202 c72022 = executorC7205.f19235;
        if (iM12423 == 0) {
            AbstractRunnableC7208 abstractRunnableC7208 = (AbstractRunnableC7208) c72022.m10403();
            return abstractRunnableC7208 != null ? abstractRunnableC7208 : (AbstractRunnableC7208) c7202.m10403();
        }
        AbstractRunnableC7208 abstractRunnableC72082 = (AbstractRunnableC7208) c7202.m10403();
        return abstractRunnableC72082 != null ? abstractRunnableC72082 : (AbstractRunnableC7208) c72022.m10403();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final int m12423(int i) {
        int i2 = this.f19246;
        int i3 = i2 ^ (i2 << 13);
        int i4 = i3 ^ (i3 >> 17);
        int i5 = i4 ^ (i4 << 5);
        this.f19246 = i5;
        int i6 = i - 1;
        return (i6 & i) == 0 ? i6 & i5 : (Integer.MAX_VALUE & i5) % i;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final Object m12424() {
        return this.nextParkedWorker;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final int m12425() {
        return this.indexInArray;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final AbstractRunnableC7208 m12426(boolean z) {
        AbstractRunnableC7208 abstractRunnableC7208M12422;
        AbstractRunnableC7208 abstractRunnableC7208M124222;
        long j;
        CoroutineScheduler$WorkerState coroutineScheduler$WorkerState = this.f19249;
        CoroutineScheduler$WorkerState coroutineScheduler$WorkerState2 = CoroutineScheduler$WorkerState.CPU_ACQUIRED;
        ExecutorC7205 executorC7205 = this.f19245;
        C7211 c7211 = this.f19250;
        if (coroutineScheduler$WorkerState != coroutineScheduler$WorkerState2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = ExecutorC7205.f19234;
            do {
                j = atomicLongFieldUpdater.get(executorC7205);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    AbstractRunnableC7208 abstractRunnableC7208M12437 = c7211.m12437();
                    return (abstractRunnableC7208M12437 == null && (abstractRunnableC7208M12437 = (AbstractRunnableC7208) executorC7205.f19237.m10403()) == null) ? m12429(1) : abstractRunnableC7208M12437;
                }
            } while (!ExecutorC7205.f19234.compareAndSet(executorC7205, j, j - 4398046511104L));
            this.f19249 = CoroutineScheduler$WorkerState.CPU_ACQUIRED;
        }
        if (z) {
            boolean z2 = m12423(executorC7205.f19241 * 2) == 0;
            if (z2 && (abstractRunnableC7208M124222 = m12422()) != null) {
                return abstractRunnableC7208M124222;
            }
            AbstractRunnableC7208 abstractRunnableC7208M12431 = c7211.m12431();
            if (abstractRunnableC7208M12431 != null) {
                return abstractRunnableC7208M12431;
            }
            if (!z2 && (abstractRunnableC7208M12422 = m12422()) != null) {
                return abstractRunnableC7208M12422;
            }
        } else {
            AbstractRunnableC7208 abstractRunnableC7208M124223 = m12422();
            if (abstractRunnableC7208M124223 != null) {
                return abstractRunnableC7208M124223;
            }
        }
        return m12429(3);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final boolean m12427(CoroutineScheduler$WorkerState coroutineScheduler$WorkerState) {
        CoroutineScheduler$WorkerState coroutineScheduler$WorkerState2 = this.f19249;
        boolean z = coroutineScheduler$WorkerState2 == CoroutineScheduler$WorkerState.CPU_ACQUIRED;
        if (z) {
            ExecutorC7205.f19234.addAndGet(this.f19245, 4398046511104L);
        }
        if (coroutineScheduler$WorkerState2 != coroutineScheduler$WorkerState) {
            this.f19249 = coroutineScheduler$WorkerState;
        }
        return z;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final void m12428(Object obj) {
        this.nextParkedWorker = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v11, types: [飘花落叶言世苏哲楪子兰.飘花落叶言子楪苏世兰哲] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [飘花落叶言世苏哲楪子兰.飘花落叶言子楪苏世兰哲] */
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final AbstractRunnableC7208 m12429(int i) {
        T tM12436;
        long jM12438;
        AtomicLongFieldUpdater atomicLongFieldUpdater = ExecutorC7205.f19234;
        ExecutorC7205 executorC7205 = this.f19245;
        int i2 = (int) (atomicLongFieldUpdater.get(executorC7205) & 2097151);
        if (i2 < 2) {
            return null;
        }
        int iM12423 = m12423(i2);
        long jMin = Long.MAX_VALUE;
        for (int i3 = 0; i3 < i2; i3++) {
            iM12423++;
            if (iM12423 > i2) {
                iM12423 = 1;
            }
            C7206 c7206 = (C7206) executorC7205.f19238.m10377(iM12423);
            if (c7206 != null && c7206 != this) {
                C7211 c7211 = c7206.f19250;
                c7211.getClass();
                if (i == 3) {
                    tM12436 = c7211.m12430();
                } else {
                    boolean z = i == 1;
                    int i4 = C7211.f19258.get(c7211);
                    int i5 = C7211.f19259.get(c7211);
                    while (i4 != i5 && (!z || C7211.f19257.get(c7211) != 0)) {
                        int i6 = i4 + 1;
                        tM12436 = c7211.m12436(i4, z);
                        if (tM12436 != 0) {
                            break;
                        }
                        i4 = i6;
                    }
                    tM12436 = 0;
                }
                Ref$ObjectRef ref$ObjectRef = this.f19248;
                if (tM12436 != 0) {
                    ref$ObjectRef.element = tM12436;
                    jM12438 = -1;
                } else {
                    jM12438 = c7211.m12438(ref$ObjectRef, i);
                }
                if (jM12438 == -1) {
                    AbstractRunnableC7208 abstractRunnableC7208 = (AbstractRunnableC7208) ref$ObjectRef.element;
                    ref$ObjectRef.element = null;
                    return abstractRunnableC7208;
                }
                if (jM12438 > 0) {
                    jMin = Math.min(jMin, jM12438);
                }
            }
        }
        if (jMin == Long.MAX_VALUE) {
            jMin = 0;
        }
        this.f19243 = jMin;
        return null;
    }
}
