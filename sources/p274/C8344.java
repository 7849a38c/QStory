package p274;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.davemorrissey.labs.subscaleview.R;
import p225.AbstractC7997;

/* JADX INFO: renamed from: 飘花落叶言楪哲苏世子兰.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8344 extends AbstractC7997 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public final /* synthetic */ View.OnLayoutChangeListener f23020;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final /* synthetic */ int f23021;

    public /* synthetic */ C8344(View.OnLayoutChangeListener onLayoutChangeListener, int i) {
        this.f23021 = i;
        this.f23020 = onLayoutChangeListener;
    }

    @Override // p225.InterfaceC7994
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲 */
    public final void mo6728(Object obj) {
        int i = this.f23021;
        View.OnLayoutChangeListener onLayoutChangeListener = this.f23020;
        switch (i) {
            case 0:
                Drawable drawable = (Drawable) obj;
                ViewOnLayoutChangeListenerC8343 viewOnLayoutChangeListenerC8343 = (ViewOnLayoutChangeListenerC8343) onLayoutChangeListener;
                View view = viewOnLayoutChangeListenerC8343.f23018;
                if (((String) view.getTag(R.id.action_container)).equals(viewOnLayoutChangeListenerC8343.f23016)) {
                    view.setBackground(drawable);
                }
                break;
            case 1:
                Drawable drawable2 = (Drawable) obj;
                ViewOnLayoutChangeListenerC8341 viewOnLayoutChangeListenerC8341 = (ViewOnLayoutChangeListenerC8341) onLayoutChangeListener;
                View view2 = viewOnLayoutChangeListenerC8341.f23013;
                if (((String) view2.getTag(R.id.action_container)).equals(viewOnLayoutChangeListenerC8341.f23010)) {
                    view2.setBackground(drawable2);
                }
                break;
            case 2:
                Drawable drawable3 = (Drawable) obj;
                ViewOnLayoutChangeListenerC8343 viewOnLayoutChangeListenerC83432 = (ViewOnLayoutChangeListenerC8343) onLayoutChangeListener;
                View view3 = viewOnLayoutChangeListenerC83432.f23018;
                if (((String) view3.getTag(R.id.action_container)).equals(viewOnLayoutChangeListenerC83432.f23016)) {
                    view3.setBackground(drawable3);
                }
                break;
            default:
                Drawable drawable4 = (Drawable) obj;
                ViewOnLayoutChangeListenerC8340 viewOnLayoutChangeListenerC8340 = (ViewOnLayoutChangeListenerC8340) onLayoutChangeListener;
                View view4 = viewOnLayoutChangeListenerC8340.f23009;
                if (((String) view4.getTag(R.id.action_container)).equals(viewOnLayoutChangeListenerC8340.f23006)) {
                    view4.setBackground(drawable4);
                }
                break;
        }
    }

    @Override // p225.InterfaceC7994
    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲 */
    public final void mo6735(Drawable drawable) {
        int i = this.f23021;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
    private final void m13841(Drawable drawable) {
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    private final void m13842(Drawable drawable) {
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
    private final void m13843(Drawable drawable) {
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    private final void m13844(Drawable drawable) {
    }
}
