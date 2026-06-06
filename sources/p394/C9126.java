package p394;

import com.bumptech.glide.AbstractC3065;
import java.util.Timer;
import java.util.concurrent.atomic.AtomicBoolean;
import org.luckypray.dexkit.DexKitBridge;

/* JADX INFO: renamed from: 飘花落叶言苏楪哲子兰世.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C9126 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static Timer f25533;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static DexKitBridge f25534;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C9126 f25536 = new C9126();

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final AtomicBoolean f25535 = new AtomicBoolean();

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public static final long f25532 = 10000;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final DexKitBridge m14694() {
        if (f25534 == null) {
            C9126 c9126 = f25536;
            String str = AbstractC3065.f9795.getApplicationInfo().sourceDir;
            str.getClass();
            synchronized (c9126) {
                if (f25534 == null) {
                    if (!f25535.getAndSet(true)) {
                        try {
                            System.loadLibrary("dexkit");
                        } catch (Exception unused) {
                        }
                    }
                    f25534 = new DexKitBridge(str);
                }
            }
        }
        long j = f25532;
        if (j > 0) {
            Timer timer = f25533;
            if (timer != null) {
                timer.cancel();
            }
            Timer timer2 = new Timer();
            f25533 = timer2;
            timer2.schedule(new C9127(), j);
        }
        DexKitBridge dexKitBridge = f25534;
        dexKitBridge.getClass();
        return dexKitBridge;
    }
}
