package p225;

import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import com.bumptech.glide.request.C3047;
import com.bumptech.glide.request.InterfaceC3050;
import com.davemorrissey.labs.subscaleview.R;
import java.util.ArrayList;
import p222.AbstractC7984;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言楪世哲苏子兰.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7998 implements InterfaceC7994 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final /* synthetic */ int f22102;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final C7993 f22103;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public Animatable f22104;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final ImageView f22105;

    public C7998(ImageView imageView, int i) {
        this.f22102 = i;
        AbstractC7984.m13429(imageView, "Argument must not be null");
        this.f22105 = imageView;
        this.f22103 = new C7993(imageView);
    }

    public final String toString() {
        return "Target for: " + this.f22105;
    }

    @Override // p225.InterfaceC7994
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final void mo6727(InterfaceC3050 interfaceC3050) {
        this.f22105.setTag(R.id.glide_custom_view_target_tag, interfaceC3050);
    }

    @Override // p225.InterfaceC7994
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲 */
    public final void mo6728(Object obj) {
        m13442(obj);
        if (!(obj instanceof Animatable)) {
            this.f22104 = null;
            return;
        }
        Animatable animatable = (Animatable) obj;
        this.f22104 = animatable;
        animatable.start();
    }

    @Override // p225.InterfaceC7994
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final void mo6729(C3047 c3047) {
        this.f22103.f22091.remove(c3047);
    }

    @Override // p232.InterfaceC8068
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final void mo6730() {
        Animatable animatable = this.f22104;
        if (animatable != null) {
            animatable.start();
        }
    }

    @Override // p225.InterfaceC7994
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final InterfaceC3050 mo6731() {
        Object tag = this.f22105.getTag(R.id.glide_custom_view_target_tag);
        if (tag != null) {
            if (tag instanceof InterfaceC3050) {
                return (InterfaceC3050) tag;
            }
            C5880.m11230("You must not call setTag() on a view Glide is targeting");
        }
        return null;
    }

    @Override // p232.InterfaceC8068
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final void mo6732() {
        Animatable animatable = this.f22104;
        if (animatable != null) {
            animatable.stop();
        }
    }

    @Override // p225.InterfaceC7994
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲 */
    public final void mo6733(C3047 c3047) throws Throwable {
        C7993 c7993 = this.f22103;
        ArrayList arrayList = c7993.f22091;
        View view = c7993.f22092;
        int paddingRight = view.getPaddingRight() + view.getPaddingLeft();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        int iM13440 = c7993.m13440(view.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingRight);
        int paddingBottom = view.getPaddingBottom() + view.getPaddingTop();
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        int iM134402 = c7993.m13440(view.getHeight(), layoutParams2 != null ? layoutParams2.height : 0, paddingBottom);
        if ((iM13440 > 0 || iM13440 == Integer.MIN_VALUE) && (iM134402 > 0 || iM134402 == Integer.MIN_VALUE)) {
            c3047.m6538(iM13440, iM134402);
            return;
        }
        if (!arrayList.contains(c3047)) {
            arrayList.add(c3047);
        }
        if (c7993.f22090 == null) {
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            ViewTreeObserverOnPreDrawListenerC7996 viewTreeObserverOnPreDrawListenerC7996 = new ViewTreeObserverOnPreDrawListenerC7996(c7993);
            c7993.f22090 = viewTreeObserverOnPreDrawListenerC7996;
            viewTreeObserver.addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC7996);
        }
    }

    @Override // p225.InterfaceC7994
    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲 */
    public final void mo6735(Drawable drawable) {
        C7993 c7993 = this.f22103;
        ViewTreeObserver viewTreeObserver = c7993.f22092.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(c7993.f22090);
        }
        c7993.f22090 = null;
        c7993.f22091.clear();
        Animatable animatable = this.f22104;
        if (animatable != null) {
            animatable.stop();
        }
        m13442(null);
        this.f22104 = null;
        this.f22105.setImageDrawable(drawable);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public final void m13442(Object obj) {
        switch (this.f22102) {
            case 0:
                this.f22105.setImageBitmap((Bitmap) obj);
                break;
            default:
                this.f22105.setImageDrawable((Drawable) obj);
                break;
        }
    }

    @Override // p225.InterfaceC7994
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰 */
    public final void mo6736(Drawable drawable) {
        m13442(null);
        this.f22104 = null;
        this.f22105.setImageDrawable(drawable);
    }

    @Override // p225.InterfaceC7994
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世 */
    public final void mo6737(Drawable drawable) {
        m13442(null);
        this.f22104 = null;
        this.f22105.setImageDrawable(drawable);
    }

    @Override // p232.InterfaceC8068
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰 */
    public final void mo6734() {
    }
}
