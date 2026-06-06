package io.ktor.server.engine;

import androidx.compose.foundation.C1030;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: io.ktor.server.engine.飘花落叶言子楪兰哲苏世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C4097 extends Thread {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final AtomicBoolean f12439;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final C1030 f12440;

    public C4097(C1030 c1030) {
        super("KtorShutdownHook");
        this.f12440 = c1030;
        this.f12439 = new AtomicBoolean(true);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        if (this.f12439.compareAndSet(true, false)) {
            this.f12440.invoke();
        }
    }
}
