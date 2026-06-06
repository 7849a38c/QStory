package p367;

import com.google.android.material.datepicker.RunnableC3143;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.luckypray.dexkit.C5742;
import org.luckypray.dexkit.DexKitBridge;
import p052.InterfaceC6539;

/* JADX INFO: renamed from: 飘花落叶言苏子兰楪世哲.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C8949 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final InterfaceC6539 f25159;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final InterfaceC6539 f25160;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final InterfaceC6539 f25161;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final ScheduledThreadPoolExecutor f25162;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C5742 f25163;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String f25164;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
    public volatile DexKitBridge f25165;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    public ScheduledFuture f25166;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final AtomicBoolean f25167;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final InterfaceC6539 f25168;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public long f25169;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public boolean f25170;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final Object f25171;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public int f25172;

    public C8949(String str, C5742 c5742, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor, InterfaceC6539 interfaceC6539, InterfaceC6539 interfaceC65392, InterfaceC6539 interfaceC65393, InterfaceC6539 interfaceC65394, InterfaceC6539 interfaceC65395) {
        str.getClass();
        c5742.getClass();
        scheduledThreadPoolExecutor.getClass();
        interfaceC6539.getClass();
        this.f25164 = str;
        this.f25163 = c5742;
        this.f25162 = scheduledThreadPoolExecutor;
        this.f25161 = interfaceC6539;
        this.f25160 = interfaceC65392;
        this.f25159 = interfaceC65393;
        this.f25168 = interfaceC65394;
        this.f25167 = new AtomicBoolean(false);
        this.f25171 = new Object();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final void m14539(C8949 c8949) {
        boolean zM14541;
        synchronized (c8949.f25171) {
            try {
                int i = c8949.f25172;
                if (i <= 0) {
                    throw new IllegalStateException("activeCalls underflow");
                }
                int i2 = i - 1;
                c8949.f25172 = i2;
                if (i2 != 0) {
                    return;
                }
                if (c8949.f25167.get()) {
                    zM14541 = c8949.m14541();
                } else if (c8949.f25170) {
                    c8949.f25170 = false;
                    zM14541 = c8949.m14541();
                    c8949.m14542();
                } else {
                    c8949.f25166 = c8949.f25162.schedule(new RunnableC3143(c8949, c8949.f25169, 1), ((Number) c8949.f25161.invoke()).longValue(), TimeUnit.MILLISECONDS);
                    zM14541 = false;
                }
                if (zM14541) {
                    c8949.f25168.invoke();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final void m14540(C8949 c8949) {
        synchronized (c8949.f25171) {
            try {
                if (c8949.f25167.get()) {
                    throw new IllegalStateException("RecyclableBridge is destroyed");
                }
                c8949.f25169++;
                ScheduledFuture scheduledFuture = c8949.f25166;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                }
                c8949.f25166 = null;
                c8949.f25172++;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final boolean m14541() {
        DexKitBridge dexKitBridge = this.f25165;
        if (dexKitBridge == null) {
            return false;
        }
        dexKitBridge.close();
        this.f25165 = null;
        return true;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final void m14542() {
        boolean z = this.f25167.get();
        C5742 c5742 = this.f25163;
        String str = this.f25164;
        if (z) {
            ConcurrentHashMap concurrentHashMap = AbstractC8950.f25175;
            str.getClass();
            c5742.getClass();
            AbstractC8950.f25175.remove(str, c5742);
            return;
        }
        ConcurrentHashMap concurrentHashMap2 = AbstractC8950.f25175;
        str.getClass();
        c5742.getClass();
        AbstractC8950.f25175.remove(str, c5742);
        AbstractC8950.m14543(str, c5742);
    }
}
