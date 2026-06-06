package p328;

import android.os.CountDownTimer;
import de.robv.android.xposed.XC_MethodHook;
import java.util.Iterator;

/* JADX INFO: renamed from: 飘花落叶言苏世哲子楪兰.飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class CountDownTimerC8772 extends CountDownTimer {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ C8779 f24716;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CountDownTimerC8772(C8779 c8779) {
        super(10000L, 1000L);
        this.f24716 = c8779;
    }

    @Override // android.os.CountDownTimer
    public final void onFinish() {
        Iterator it = this.f24716.f24731.iterator();
        while (it.hasNext()) {
            ((XC_MethodHook.Unhook) it.next()).unhook();
        }
    }

    @Override // android.os.CountDownTimer
    public final void onTick(long j) {
    }
}
