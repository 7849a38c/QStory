package androidx.compose.ui.platform;

import android.os.Looper;
import android.view.Choreographer;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.Random;
import p017.AbstractC6235;
import p033.AbstractC6321;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: androidx.compose.ui.platform.飘花落叶言子世苏兰哲楪, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C1832 extends ThreadLocal {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ int f5323;

    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        switch (this.f5323) {
            case 0:
                Choreographer choreographer = Choreographer.getInstance();
                Looper looperMyLooper = Looper.myLooper();
                if (looperMyLooper != null) {
                    C1822 c1822 = new C1822(choreographer, AbstractC6321.m11868(looperMyLooper));
                    return c1822.plus(c1822.f5302);
                }
                C5880.m11233("no Looper on this thread");
                return null;
            case 1:
                return new Random();
            default:
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss 'GMT'", Locale.US);
                simpleDateFormat.setLenient(false);
                simpleDateFormat.setTimeZone(AbstractC6235.f17189);
                return simpleDateFormat;
        }
    }
}
