package p167;

import android.os.Trace;
import androidx.core.os.AbstractC2177;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: 飘花落叶言子哲苏兰楪世.飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC7699 implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        try {
            Method method = AbstractC2177.f6449;
            Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
            if (C7708.m12966()) {
                C7708.m12967().m12969();
            }
            Trace.endSection();
        } catch (Throwable th) {
            Method method2 = AbstractC2177.f6449;
            Trace.endSection();
            throw th;
        }
    }
}
