package p011;

import android.os.Handler;
import android.os.Looper;
import androidx.compose.ui.platform.RunnableC1898;
import com.bumptech.glide.AbstractC3056;
import lin.xposed.hook.view.main.itemview.Update;
import p010.AbstractC6151;
import p075.C6957;

/* JADX INFO: renamed from: 飘花落叶言世兰子苏楪哲.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class RunnableC6160 implements Runnable {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ ViewOnClickListenerC6159 f16789;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f16790;

    public /* synthetic */ RunnableC6160(ViewOnClickListenerC6159 viewOnClickListenerC6159, int i) {
        this.f16790 = i;
        this.f16789 = viewOnClickListenerC6159;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f16790;
        ViewOnClickListenerC6159 viewOnClickListenerC6159 = this.f16789;
        switch (i) {
            case 0:
                try {
                    Update.detectUpdates();
                    C6957.m12247();
                    new Handler(Looper.getMainLooper()).post(new RunnableC6160(viewOnClickListenerC6159, 1));
                } catch (Exception unused) {
                    new Handler(Looper.getMainLooper()).post(new RunnableC1898(7));
                    return;
                }
                break;
            default:
                viewOnClickListenerC6159.m11584();
                AbstractC6151.m11561(AbstractC3056.m6668(-3540421025896615603L));
                break;
        }
    }
}
