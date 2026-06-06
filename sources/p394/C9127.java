package p394;

import java.util.Timer;
import java.util.TimerTask;
import org.luckypray.dexkit.DexKitBridge;

/* JADX INFO: renamed from: 飘花落叶言苏楪哲子兰世.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C9127 extends TimerTask {
    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        C9126 c9126 = C9126.f25536;
        DexKitBridge dexKitBridge = C9126.f25534;
        if (dexKitBridge != null) {
            dexKitBridge.close();
            C9126.f25534 = null;
        }
        Timer timer = C9126.f25533;
        if (timer != null) {
            timer.cancel();
            C9126.f25533 = null;
        }
    }
}
