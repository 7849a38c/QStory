package p190;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import com.davemorrissey.labs.subscaleview.R;

/* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲.飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public class C7780 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public View f21185;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final int f21186;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final int f21187;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final boolean f21188;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final MenuC7797 f21189;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final Context f21190;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public boolean f21191;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public PopupWindow.OnDismissListener f21193;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public InterfaceC7784 f21195;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public AbstractC7789 f21196;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public int f21192 = 8388611;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public final C7781 f21194 = new C7781(this);

    public C7780(int i, int i2, Context context, View view, MenuC7797 menuC7797, boolean z) {
        this.f21190 = context;
        this.f21189 = menuC7797;
        this.f21185 = view;
        this.f21188 = z;
        this.f21187 = i;
        this.f21186 = i2;
    }

    public void setOnDismissListener(PopupWindow.OnDismissListener onDismissListener) {
        this.f21193 = onDismissListener;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final void m13103(int i, int i2, boolean z, boolean z2) {
        AbstractC7789 abstractC7789M13105 = m13105();
        abstractC7789M13105.mo13094(z2);
        if (z) {
            if ((Gravity.getAbsoluteGravity(this.f21192, this.f21185.getLayoutDirection()) & 7) == 5) {
                i -= this.f21185.getWidth();
            }
            abstractC7789M13105.mo13097(i);
            abstractC7789M13105.mo13095(i2);
            int i3 = (int) ((this.f21190.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            abstractC7789M13105.f21203 = new Rect(i - i3, i2 - i3, i + i3, i2 + i3);
        }
        abstractC7789M13105.show();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public void mo704() {
        this.f21196 = null;
        PopupWindow.OnDismissListener onDismissListener = this.f21193;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final boolean m13104() {
        AbstractC7789 abstractC7789 = this.f21196;
        return abstractC7789 != null && abstractC7789.mo645();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final AbstractC7789 m13105() {
        AbstractC7789 viewOnKeyListenerC7771;
        if (this.f21196 == null) {
            Context context = this.f21190;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            int iMin = Math.min(point.x, point.y);
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.abc_cascading_menus_min_smallest_width);
            Context context2 = this.f21190;
            if (iMin >= dimensionPixelSize) {
                viewOnKeyListenerC7771 = new ViewOnKeyListenerC7776(context2, this.f21185, this.f21187, this.f21186, this.f21188);
            } else {
                View view = this.f21185;
                viewOnKeyListenerC7771 = new ViewOnKeyListenerC7771(this.f21187, this.f21186, context2, view, this.f21189, this.f21188);
            }
            viewOnKeyListenerC7771.mo13098(this.f21189);
            viewOnKeyListenerC7771.setOnDismissListener(this.f21194);
            viewOnKeyListenerC7771.mo13093(this.f21185);
            viewOnKeyListenerC7771.mo700(this.f21195);
            viewOnKeyListenerC7771.mo13092(this.f21191);
            viewOnKeyListenerC7771.mo13096(this.f21192);
            this.f21196 = viewOnKeyListenerC7771;
        }
        return this.f21196;
    }
}
