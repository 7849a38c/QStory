package p190;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.widget.C0134;
import androidx.appcompat.widget.C0168;
import androidx.appcompat.widget.C0177;
import androidx.appcompat.widget.ViewTreeObserverOnGlobalLayoutListenerC0121;
import androidx.compose.ui.graphics.ViewOnAttachStateChangeListenerC1592;
import com.davemorrissey.labs.subscaleview.R;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲.飘花落叶言子世楪哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnKeyListenerC7771 extends AbstractC7789 implements PopupWindow.OnDismissListener, View.OnKeyListener {

    /* JADX INFO: renamed from: 飘花落叶言子世楪兰哲苏, reason: contains not printable characters */
    public InterfaceC7784 f21111;

    /* JADX INFO: renamed from: 飘花落叶言子世楪兰苏哲, reason: contains not printable characters */
    public View f21112;

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲兰苏, reason: contains not printable characters */
    public View f21113;

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲苏兰, reason: contains not printable characters */
    public PopupWindow.OnDismissListener f21114;

    /* JADX INFO: renamed from: 飘花落叶言子世苏兰哲楪, reason: contains not printable characters */
    public boolean f21117;

    /* JADX INFO: renamed from: 飘花落叶言子世苏哲兰楪, reason: contains not printable characters */
    public int f21119;

    /* JADX INFO: renamed from: 飘花落叶言子世苏哲楪兰, reason: contains not printable characters */
    public boolean f21120;

    /* JADX INFO: renamed from: 飘花落叶言子世苏楪兰哲, reason: contains not printable characters */
    public boolean f21121;

    /* JADX INFO: renamed from: 飘花落叶言子世苏楪哲兰, reason: contains not printable characters */
    public ViewTreeObserver f21122;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public final boolean f21123;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final C7793 f21124;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
    public final int f21125;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲苏世, reason: contains not printable characters */
    public final C0168 f21126;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public final int f21127;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
    public final int f21128;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final Context f21129;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final MenuC7797 f21130;

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏哲兰, reason: contains not printable characters */
    public final ViewTreeObserverOnGlobalLayoutListenerC0121 f21116 = new ViewTreeObserverOnGlobalLayoutListenerC0121(this, 3);

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏兰哲, reason: contains not printable characters */
    public final ViewOnAttachStateChangeListenerC1592 f21115 = new ViewOnAttachStateChangeListenerC1592(this, 4);

    /* JADX INFO: renamed from: 飘花落叶言子世苏兰楪哲, reason: contains not printable characters */
    public int f21118 = 0;

    public ViewOnKeyListenerC7771(int i, int i2, Context context, View view, MenuC7797 menuC7797, boolean z) {
        this.f21129 = context;
        this.f21130 = menuC7797;
        this.f21123 = z;
        this.f21124 = new C7793(menuC7797, LayoutInflater.from(context), z, R.layout.abc_popup_menu_item_layout);
        this.f21128 = i;
        this.f21125 = i2;
        Resources resources = context.getResources();
        this.f21127 = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f21113 = view;
        this.f21126 = new C0168(context, null, i, i2);
        menuC7797.m13114(this, context);
    }

    @Override // p190.InterfaceC7772
    public final void dismiss() {
        if (mo645()) {
            this.f21126.dismiss();
        }
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.f21121 = true;
        this.f21130.m13113(true);
        ViewTreeObserver viewTreeObserver = this.f21122;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.f21122 = this.f21112.getViewTreeObserver();
            }
            this.f21122.removeGlobalOnLayoutListener(this.f21116);
            this.f21122 = null;
        }
        this.f21112.removeOnAttachStateChangeListener(this.f21115);
        PopupWindow.OnDismissListener onDismissListener = this.f21114;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // p190.AbstractC7789
    public void setOnDismissListener(PopupWindow.OnDismissListener onDismissListener) {
        this.f21114 = onDismissListener;
    }

    @Override // p190.InterfaceC7772
    public final void show() {
        View view;
        if (mo645()) {
            return;
        }
        if (this.f21121 || (view = this.f21113) == null) {
            C5880.m11233("StandardMenuPopup cannot be used without an anchor");
            return;
        }
        this.f21112 = view;
        C0168 c0168 = this.f21126;
        c0168.setOnDismissListener(this);
        C0134 c0134 = c0168.f709;
        c0168.setOnItemClickListener(this);
        c0168.f712 = true;
        c0134.setFocusable(true);
        View view2 = this.f21112;
        boolean z = this.f21122 == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.f21122 = viewTreeObserver;
        if (z) {
            viewTreeObserver.addOnGlobalLayoutListener(this.f21116);
        }
        view2.addOnAttachStateChangeListener(this.f21115);
        c0168.f714 = view2;
        c0168.f717 = this.f21118;
        boolean z2 = this.f21120;
        Context context = this.f21129;
        C7793 c7793 = this.f21124;
        if (!z2) {
            this.f21119 = AbstractC7789.m13106(c7793, context, this.f21127);
            this.f21120 = true;
        }
        c0168.m646(this.f21119);
        c0134.setInputMethodMode(2);
        Rect rect = this.f21203;
        c0168.f713 = rect != null ? new Rect(rect) : null;
        c0168.show();
        C0177 c0177 = c0168.f733;
        c0177.setOnKeyListener(this);
        if (this.f21117) {
            MenuC7797 menuC7797 = this.f21130;
            if (menuC7797.f21252 != null) {
                FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) c0177, false);
                TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
                if (textView != null) {
                    textView.setText(menuC7797.f21252);
                }
                frameLayout.setEnabled(false);
                c0177.addHeaderView(frameLayout, null, false);
            }
        }
        c0168.mo513(c7793);
        c0168.show();
    }

    @Override // p190.InterfaceC7785
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final boolean mo608() {
        return false;
    }

    @Override // p190.InterfaceC7785
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final boolean mo611(SubMenuC7770 subMenuC7770) {
        boolean z;
        if (subMenuC7770.hasVisibleItems()) {
            C7780 c7780 = new C7780(this.f21128, this.f21125, this.f21129, this.f21112, subMenuC7770, this.f21123);
            InterfaceC7784 interfaceC7784 = this.f21111;
            c7780.f21195 = interfaceC7784;
            AbstractC7789 abstractC7789 = c7780.f21196;
            if (abstractC7789 != null) {
                abstractC7789.mo700(interfaceC7784);
            }
            int size = subMenuC7770.f21266.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    z = false;
                    break;
                }
                MenuItem item = subMenuC7770.getItem(i);
                if (item.isVisible() && item.getIcon() != null) {
                    z = true;
                    break;
                }
                i++;
            }
            c7780.f21191 = z;
            AbstractC7789 abstractC77892 = c7780.f21196;
            if (abstractC77892 != null) {
                abstractC77892.mo13092(z);
            }
            c7780.setOnDismissListener(this.f21114);
            this.f21114 = null;
            this.f21130.m13113(false);
            C0168 c0168 = this.f21126;
            int width = c0168.f730;
            int iM649 = c0168.m649();
            if ((Gravity.getAbsoluteGravity(this.f21118, this.f21113.getLayoutDirection()) & 7) == 5) {
                width += this.f21113.getWidth();
            }
            if (!c7780.m13104()) {
                if (c7780.f21185 != null) {
                    c7780.m13103(width, iM649, true, true);
                }
            }
            InterfaceC7784 interfaceC77842 = this.f21111;
            if (interfaceC77842 != null) {
                interfaceC77842.mo196(subMenuC7770);
            }
            return true;
        }
        return false;
    }

    @Override // p190.InterfaceC7785
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final void mo612(MenuC7797 menuC7797, boolean z) {
        if (menuC7797 != this.f21130) {
            return;
        }
        dismiss();
        InterfaceC7784 interfaceC7784 = this.f21111;
        if (interfaceC7784 != null) {
            interfaceC7784.mo189(menuC7797, z);
        }
    }

    @Override // p190.InterfaceC7772
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final boolean mo645() {
        return !this.f21121 && this.f21126.f709.isShowing();
    }

    @Override // p190.AbstractC7789
    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
    public final void mo13092(boolean z) {
        this.f21124.f21211 = z;
    }

    @Override // p190.AbstractC7789
    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    public final void mo13093(View view) {
        this.f21113 = view;
    }

    @Override // p190.AbstractC7789
    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final void mo13094(boolean z) {
        this.f21117 = z;
    }

    @Override // p190.AbstractC7789
    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final void mo13095(int i) {
        this.f21126.m647(i);
    }

    @Override // p190.AbstractC7789
    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
    public final void mo13096(int i) {
        this.f21118 = i;
    }

    @Override // p190.AbstractC7789
    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final void mo13097(int i) {
        this.f21126.f730 = i;
    }

    @Override // p190.InterfaceC7785
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲 */
    public final void mo613() {
        this.f21120 = false;
        C7793 c7793 = this.f21124;
        if (c7793 != null) {
            c7793.notifyDataSetChanged();
        }
    }

    @Override // p190.InterfaceC7785
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰 */
    public final void mo700(InterfaceC7784 interfaceC7784) {
        this.f21111 = interfaceC7784;
    }

    @Override // p190.InterfaceC7772
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰 */
    public final C0177 mo650() {
        return this.f21126.f733;
    }

    @Override // p190.AbstractC7789
    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public final void mo13098(MenuC7797 menuC7797) {
    }
}
