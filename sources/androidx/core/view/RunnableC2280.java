package androidx.core.view;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.appcompat.app.C0076;
import p190.C7777;
import p190.C7795;
import p190.MenuC7797;
import p190.ViewOnKeyListenerC7776;
import top.suzhelan.qstory.hook.item.chat.C5851;

/* JADX INFO: renamed from: androidx.core.view.飘花落叶言子苏哲兰世楪, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC2280 implements Runnable {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public final /* synthetic */ Object f6621;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final /* synthetic */ Object f6622;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ Object f6623;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final /* synthetic */ Object f6624;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f6625 = 0;

    public RunnableC2280(C5851 c5851, C7777 c7777, C7795 c7795, MenuC7797 menuC7797) {
        this.f6621 = c5851;
        this.f6623 = c7777;
        this.f6624 = c7795;
        this.f6622 = menuC7797;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f6625;
        Object obj = this.f6622;
        Object obj2 = this.f6623;
        Object obj3 = this.f6624;
        Object obj4 = this.f6621;
        switch (i) {
            case 0:
                C2277.m4253((View) obj2, (C2274) obj3, (C0076) obj);
                ((ValueAnimator) obj4).start();
                break;
            default:
                ViewOnKeyListenerC7776 viewOnKeyListenerC7776 = (ViewOnKeyListenerC7776) ((C5851) obj4).f16007;
                C7795 c7795 = (C7795) obj3;
                C7777 c7777 = (C7777) obj2;
                if (c7777 != null) {
                    viewOnKeyListenerC7776.f21141 = true;
                    c7777.f21167.m13113(false);
                    viewOnKeyListenerC7776.f21141 = false;
                }
                if (c7795.isEnabled() && c7795.hasSubMenu()) {
                    ((MenuC7797) obj).m13121(c7795, null, 4);
                    break;
                }
                break;
        }
    }

    public RunnableC2280(View view, C2274 c2274, C0076 c0076, ValueAnimator valueAnimator) {
        this.f6623 = view;
        this.f6624 = c2274;
        this.f6622 = c0076;
        this.f6621 = valueAnimator;
    }
}
