package com.bumptech.glide.load.engine;

import androidx.appcompat.app.RunnableC0062;
import java.util.concurrent.ThreadFactory;
import p153.C7599;

/* JADX INFO: renamed from: com.bumptech.glide.load.engine.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class ThreadFactoryC2996 implements ThreadFactory {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ int f9485;

    public /* synthetic */ ThreadFactoryC2996(int i) {
        this.f9485 = i;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.f9485) {
            case 0:
                return new Thread(new RunnableC0062(runnable, 7), "glide-active-resources");
            default:
                return new C7599(runnable);
        }
    }
}
