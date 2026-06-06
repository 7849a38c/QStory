package androidx.appcompat.widget;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.ArrayList;
import p190.C7786;
import p190.C7795;
import p190.InterfaceC7785;
import p190.MenuC7797;
import p190.SubMenuC7770;
import p192.InterfaceC7804;

/* JADX INFO: renamed from: androidx.appcompat.widget.飘花落叶言子兰苏楪世哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C0159 implements InterfaceC7785 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public C7795 f643;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final /* synthetic */ Toolbar f644;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public MenuC7797 f645;

    public C0159(Toolbar toolbar) {
        this.f644 = toolbar;
    }

    @Override // p190.InterfaceC7785
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final boolean mo608() {
        return false;
    }

    @Override // p190.InterfaceC7785
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final boolean mo609(C7795 c7795) {
        Toolbar toolbar = this.f644;
        KeyEvent.Callback callback = toolbar.f506;
        if (callback instanceof InterfaceC7804) {
            ((C7786) ((InterfaceC7804) callback)).f21198.onActionViewCollapsed();
        }
        toolbar.removeView(toolbar.f506);
        toolbar.removeView(toolbar.f505);
        toolbar.f506 = null;
        ArrayList arrayList = toolbar.f483;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            toolbar.addView((View) arrayList.get(size));
        }
        arrayList.clear();
        this.f643 = null;
        toolbar.requestLayout();
        c7795.f21217 = false;
        c7795.f21226.m13123(false);
        toolbar.m501();
        return true;
    }

    @Override // p190.InterfaceC7785
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final void mo610(Context context, MenuC7797 menuC7797) {
        C7795 c7795;
        MenuC7797 menuC77972 = this.f645;
        if (menuC77972 != null && (c7795 = this.f643) != null) {
            menuC77972.mo13086(c7795);
        }
        this.f645 = menuC7797;
    }

    @Override // p190.InterfaceC7785
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final boolean mo611(SubMenuC7770 subMenuC7770) {
        return false;
    }

    @Override // p190.InterfaceC7785
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final void mo613() {
        if (this.f643 != null) {
            MenuC7797 menuC7797 = this.f645;
            if (menuC7797 != null) {
                int size = menuC7797.f21266.size();
                for (int i = 0; i < size; i++) {
                    if (this.f645.getItem(i) == this.f643) {
                        return;
                    }
                }
            }
            mo609(this.f643);
        }
    }

    @Override // p190.InterfaceC7785
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public final boolean mo614(C7795 c7795) {
        Toolbar toolbar = this.f644;
        toolbar.m495();
        ViewParent parent = toolbar.f505.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.f505);
            }
            toolbar.addView(toolbar.f505);
        }
        View actionView = c7795.getActionView();
        toolbar.f506 = actionView;
        this.f643 = c7795;
        ViewParent parent2 = actionView.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.f506);
            }
            C0160 c0160M488 = Toolbar.m488();
            c0160M488.f647 = (toolbar.f492 & 112) | 8388611;
            c0160M488.f646 = 2;
            toolbar.f506.setLayoutParams(c0160M488);
            toolbar.addView(toolbar.f506);
        }
        for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = toolbar.getChildAt(childCount);
            if (((C0160) childAt.getLayoutParams()).f646 != 2 && childAt != toolbar.f511) {
                toolbar.removeViewAt(childCount);
                toolbar.f483.add(childAt);
            }
        }
        toolbar.requestLayout();
        c7795.f21217 = true;
        c7795.f21226.m13123(false);
        KeyEvent.Callback callback = toolbar.f506;
        if (callback instanceof InterfaceC7804) {
            ((C7786) ((InterfaceC7804) callback)).f21198.onActionViewExpanded();
        }
        toolbar.m501();
        return true;
    }

    @Override // p190.InterfaceC7785
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final void mo612(MenuC7797 menuC7797, boolean z) {
    }
}
