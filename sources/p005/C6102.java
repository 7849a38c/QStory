package p005;

import android.os.Process;
import androidx.appcompat.app.C0107;
import java.util.concurrent.locks.ReentrantLock;
import p305.C8628;

/* JADX INFO: renamed from: 飘花落叶言世兰哲苏楪子.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C6102 extends Thread {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f16670 = 1;

    public /* synthetic */ C6102(Runnable runnable) {
        super(runnable);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        ReentrantLock reentrantLock;
        C6101 c6101M14291;
        switch (this.f16670) {
            case 0:
                break;
            default:
                Process.setThreadPriority(9);
                super.run();
                return;
        }
        while (true) {
            try {
                C0107 c0107 = C6101.f16662;
                reentrantLock = C6101.f16666;
                reentrantLock.lock();
                try {
                    c6101M14291 = C8628.m14291();
                } catch (Throwable th) {
                    reentrantLock.unlock();
                    throw th;
                }
            } catch (InterruptedException unused) {
                continue;
            }
            if (c6101M14291 == C6101.f16665) {
                C6101.f16665 = null;
                reentrantLock.unlock();
                return;
            } else {
                reentrantLock.unlock();
                if (c6101M14291 != null) {
                    c6101M14291.mo10872();
                }
            }
        }
    }

    public /* synthetic */ C6102(String str) {
        super(str);
    }
}
