package p005;

import androidx.appcompat.app.C0107;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import p305.C8628;

/* JADX INFO: renamed from: 飘花落叶言世兰哲苏楪子.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public class C6101 extends C6096 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    public static final long f16661;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public static final C0107 f16662;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public static final Condition f16663;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public static final long f16664;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public static C6101 f16665;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public static final ReentrantLock f16666;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public int f16667 = -1;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public int f16668;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public long f16669;

    static {
        C0107 c0107 = new C0107((byte) 0, 7);
        c0107.f315 = new C6101[8];
        f16662 = c0107;
        ReentrantLock reentrantLock = new ReentrantLock();
        f16666 = reentrantLock;
        Condition conditionNewCondition = reentrantLock.newCondition();
        conditionNewCondition.getClass();
        f16663 = conditionNewCondition;
        f16664 = 60000L;
        f16661 = TimeUnit.MILLISECONDS.toNanos(60000L);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final void m11501() {
        long j = this.f16653;
        boolean z = this.f16655;
        if (j != 0 || z) {
            ReentrantLock reentrantLock = f16666;
            reentrantLock.lock();
            try {
                if (this.f16668 != 0) {
                    throw new IllegalStateException("Unbalanced enter/exit");
                }
                this.f16668 = 1;
                C8628.m14287(this);
            } finally {
                reentrantLock.unlock();
            }
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final boolean m11502() {
        ReentrantLock reentrantLock = f16666;
        reentrantLock.lock();
        try {
            int i = this.f16668;
            this.f16668 = 0;
            if (i != 1) {
                return i == 2;
            }
            f16662.m343(this);
            return false;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世 */
    public IOException mo10873(IOException iOException) {
        throw null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲 */
    public void mo10872() {
    }
}
