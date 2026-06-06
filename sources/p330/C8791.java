package p330;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import androidx.appcompat.app.RunnableC0099;
import com.bumptech.glide.AbstractC3056;
import com.bumptech.glide.AbstractC3065;
import com.davemorrissey.labs.subscaleview.R;
import de.robv.android.xposed.XC_MethodHook;
import java.time.LocalDate;
import java.util.HashMap;
import p026.AbstractC6289;
import p026.InterfaceC6290;
import p044.C6457;
import p044.InterfaceC6450;
import p251.C8173;

/* JADX INFO: renamed from: 飘花落叶言苏世哲楪子兰.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public class C8791 extends AbstractC6289 implements InterfaceC6450 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public static final HashMap f24745 = new HashMap();

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public int f24746 = 0;

    @Override // p026.AbstractC6292
    public final boolean isLoadedByDefault() {
        LocalDate.now().getMonthValue();
        return false;
    }

    @Override // p026.AbstractC6292
    public final void loadHook(ClassLoader classLoader) {
        final int i = 0;
        m11797(Activity.class.getDeclaredMethod(AbstractC3056.m6668(-3540411340745363123L), Boolean.TYPE), new InterfaceC6290(this) { // from class: 飘花落叶言苏世哲楪子兰.飘花落叶言子楪世苏哲兰

            /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
            public final /* synthetic */ C8791 f24747;

            {
                this.f24747 = this;
            }

            @Override // p026.InterfaceC6290
            /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
            public final void mo1469(XC_MethodHook.MethodHookParam methodHookParam) {
                int i2 = i;
                C8791 c8791 = this.f24747;
                switch (i2) {
                    case 0:
                        HashMap map = C8791.f24745;
                        new Handler(Looper.getMainLooper()).postDelayed(new RunnableC0099(c8791, 27, methodHookParam), 50L);
                        break;
                    default:
                        HashMap map2 = C8791.f24745;
                        c8791.m14445((Activity) methodHookParam.thisObject, false);
                        break;
                }
            }
        });
        final int i2 = 1;
        m11798(Activity.class.getDeclaredMethod(AbstractC3056.m6668(-3540411250551049907L), null), new InterfaceC6290(this) { // from class: 飘花落叶言苏世哲楪子兰.飘花落叶言子楪世苏哲兰

            /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
            public final /* synthetic */ C8791 f24747;

            {
                this.f24747 = this;
            }

            @Override // p026.InterfaceC6290
            /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
            public final void mo1469(XC_MethodHook.MethodHookParam methodHookParam) {
                int i22 = i2;
                C8791 c8791 = this.f24747;
                switch (i22) {
                    case 0:
                        HashMap map = C8791.f24745;
                        new Handler(Looper.getMainLooper()).postDelayed(new RunnableC0099(c8791, 27, methodHookParam), 50L);
                        break;
                    default:
                        HashMap map2 = C8791.f24745;
                        c8791.m14445((Activity) methodHookParam.thisObject, false);
                        break;
                }
            }
        });
        m11798(Activity.class.getDeclaredMethod(AbstractC3056.m6668(-3540470516804767411L), null), new C8173(24));
    }

    @Override // p026.AbstractC6289
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final String mo11177() {
        return AbstractC3056.m6668(-3540411409464839859L);
    }

    @Override // p044.InterfaceC6450
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final void mo11942(int i) {
        this.f24746 = i;
    }

    @Override // p044.InterfaceC6450
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final int mo11943() {
        return this.f24746;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public final void m14445(Activity activity, boolean z) {
        try {
            HashMap map = f24745;
            C6457 c6457 = (C6457) map.get(activity);
            if (c6457 == null) {
                c6457 = new C6457(this, R.drawable.ic_maple_leaf);
                AbstractC3065.m6858(activity);
                map.put(activity, c6457);
            }
            if (z) {
                c6457.m11946(activity);
            } else {
                c6457.m11947();
            }
        } catch (Exception e) {
            getExceptionCollectionToolInstance().m11799(e);
        }
    }
}
