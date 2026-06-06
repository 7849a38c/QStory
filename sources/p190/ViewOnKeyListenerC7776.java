package p190;

import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import androidx.appcompat.widget.AbstractC0169;
import androidx.appcompat.widget.C0134;
import androidx.appcompat.widget.C0168;
import androidx.appcompat.widget.C0177;
import androidx.appcompat.widget.ViewTreeObserverOnGlobalLayoutListenerC0121;
import androidx.compose.ui.graphics.ViewOnAttachStateChangeListenerC1592;
import com.davemorrissey.labs.subscaleview.R;
import java.util.ArrayList;
import java.util.Iterator;
import p007.AbstractC6133;
import top.suzhelan.qstory.hook.item.chat.C5851;

/* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnKeyListenerC7776 extends AbstractC7789 implements View.OnKeyListener, PopupWindow.OnDismissListener {

    /* JADX INFO: renamed from: 飘花落叶言子世哲兰楪苏, reason: contains not printable characters */
    public PopupWindow.OnDismissListener f21140;

    /* JADX INFO: renamed from: 飘花落叶言子世哲兰苏楪, reason: contains not printable characters */
    public boolean f21141;

    /* JADX INFO: renamed from: 飘花落叶言子世哲楪兰苏, reason: contains not printable characters */
    public boolean f21142;

    /* JADX INFO: renamed from: 飘花落叶言子世哲苏兰楪, reason: contains not printable characters */
    public ViewTreeObserver f21144;

    /* JADX INFO: renamed from: 飘花落叶言子世哲苏楪兰, reason: contains not printable characters */
    public InterfaceC7784 f21145;

    /* JADX INFO: renamed from: 飘花落叶言子世楪兰哲苏, reason: contains not printable characters */
    public View f21146;

    /* JADX INFO: renamed from: 飘花落叶言子世苏兰哲楪, reason: contains not printable characters */
    public int f21152;

    /* JADX INFO: renamed from: 飘花落叶言子世苏兰楪哲, reason: contains not printable characters */
    public int f21153;

    /* JADX INFO: renamed from: 飘花落叶言子世苏哲兰楪, reason: contains not printable characters */
    public boolean f21154;

    /* JADX INFO: renamed from: 飘花落叶言子世苏哲楪兰, reason: contains not printable characters */
    public boolean f21155;

    /* JADX INFO: renamed from: 飘花落叶言子世苏楪兰哲, reason: contains not printable characters */
    public int f21156;

    /* JADX INFO: renamed from: 飘花落叶言子世苏楪哲兰, reason: contains not printable characters */
    public View f21157;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public final int f21158;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public final int f21159;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public final boolean f21162;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
    public final Handler f21163;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final Context f21164;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final int f21165;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
    public final ArrayList f21160 = new ArrayList();

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲苏世, reason: contains not printable characters */
    public final ArrayList f21161 = new ArrayList();

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏哲兰, reason: contains not printable characters */
    public final ViewTreeObserverOnGlobalLayoutListenerC0121 f21151 = new ViewTreeObserverOnGlobalLayoutListenerC0121(this, 2);

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏兰哲, reason: contains not printable characters */
    public final ViewOnAttachStateChangeListenerC1592 f21150 = new ViewOnAttachStateChangeListenerC1592(this, 3);

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲苏兰, reason: contains not printable characters */
    public final C5851 f21149 = new C5851(this, 21);

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲兰苏, reason: contains not printable characters */
    public int f21148 = 0;

    /* JADX INFO: renamed from: 飘花落叶言子世楪兰苏哲, reason: contains not printable characters */
    public int f21147 = 0;

    /* JADX INFO: renamed from: 飘花落叶言子世哲楪苏兰, reason: contains not printable characters */
    public boolean f21143 = false;

    public ViewOnKeyListenerC7776(Context context, View view, int i, int i2, boolean z) {
        this.f21164 = context;
        this.f21146 = view;
        this.f21159 = i;
        this.f21158 = i2;
        this.f21162 = z;
        this.f21156 = view.getLayoutDirection() != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.f21165 = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f21163 = new Handler();
    }

    @Override // p190.InterfaceC7772
    public final void dismiss() {
        ArrayList arrayList = this.f21161;
        int size = arrayList.size();
        if (size > 0) {
            C7777[] c7777Arr = (C7777[]) arrayList.toArray(new C7777[size]);
            for (int i = size - 1; i >= 0; i--) {
                C7777 c7777 = c7777Arr[i];
                if (c7777.f21168.f709.isShowing()) {
                    c7777.f21168.dismiss();
                }
            }
        }
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        C7777 c7777;
        ArrayList arrayList = this.f21161;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                c7777 = null;
                break;
            }
            c7777 = (C7777) arrayList.get(i);
            if (!c7777.f21168.f709.isShowing()) {
                break;
            } else {
                i++;
            }
        }
        if (c7777 != null) {
            c7777.f21167.m13113(false);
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
        this.f21140 = onDismissListener;
    }

    @Override // p190.InterfaceC7772
    public final void show() {
        if (mo645()) {
            return;
        }
        ArrayList arrayList = this.f21160;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            m13101((MenuC7797) it.next());
        }
        arrayList.clear();
        View view = this.f21146;
        this.f21157 = view;
        if (view != null) {
            boolean z = this.f21144 == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.f21144 = viewTreeObserver;
            if (z) {
                viewTreeObserver.addOnGlobalLayoutListener(this.f21151);
            }
            this.f21157.addOnAttachStateChangeListener(this.f21150);
        }
    }

    @Override // p190.InterfaceC7785
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final boolean mo608() {
        return false;
    }

    @Override // p190.InterfaceC7785
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final boolean mo611(SubMenuC7770 subMenuC7770) {
        for (C7777 c7777 : this.f21161) {
            if (subMenuC7770 == c7777.f21167) {
                c7777.f21168.f733.requestFocus();
                return true;
            }
        }
        if (!subMenuC7770.hasVisibleItems()) {
            return false;
        }
        mo13098(subMenuC7770);
        InterfaceC7784 interfaceC7784 = this.f21145;
        if (interfaceC7784 != null) {
            interfaceC7784.mo196(subMenuC7770);
        }
        return true;
    }

    @Override // p190.InterfaceC7785
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final void mo612(MenuC7797 menuC7797, boolean z) {
        ArrayList arrayList = this.f21161;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (menuC7797 == ((C7777) arrayList.get(i)).f21167) {
                break;
            } else {
                i++;
            }
        }
        if (i < 0) {
            return;
        }
        int i2 = i + 1;
        if (i2 < arrayList.size()) {
            ((C7777) arrayList.get(i2)).f21167.m13113(false);
        }
        C7777 c7777 = (C7777) arrayList.remove(i);
        MenuC7797 menuC77972 = c7777.f21167;
        C0168 c0168 = c7777.f21168;
        C0134 c0134 = c0168.f709;
        menuC77972.m13122(this);
        if (this.f21141) {
            AbstractC0169.m626(c0134, null);
            c0134.setAnimationStyle(0);
        }
        c0168.dismiss();
        int size2 = arrayList.size();
        if (size2 > 0) {
            this.f21156 = ((C7777) arrayList.get(size2 - 1)).f21166;
        } else {
            this.f21156 = this.f21146.getLayoutDirection() == 1 ? 0 : 1;
        }
        if (size2 != 0) {
            if (z) {
                ((C7777) arrayList.get(0)).f21167.m13113(false);
                return;
            }
            return;
        }
        dismiss();
        InterfaceC7784 interfaceC7784 = this.f21145;
        if (interfaceC7784 != null) {
            interfaceC7784.mo189(menuC7797, true);
        }
        ViewTreeObserver viewTreeObserver = this.f21144;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.f21144.removeGlobalOnLayoutListener(this.f21151);
            }
            this.f21144 = null;
        }
        this.f21157.removeOnAttachStateChangeListener(this.f21150);
        this.f21140.onDismiss();
    }

    @Override // p190.InterfaceC7772
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final boolean mo645() {
        ArrayList arrayList = this.f21161;
        return arrayList.size() > 0 && ((C7777) arrayList.get(0)).f21168.f709.isShowing();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x018c  */
    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m13101(p190.MenuC7797 r20) {
        /*
            Method dump skipped, instruction units count: 510
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p190.ViewOnKeyListenerC7776.m13101(飘花落叶言子楪苏兰世哲.飘花落叶言子楪苏哲兰世):void");
    }

    @Override // p190.AbstractC7789
    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏 */
    public final void mo13092(boolean z) {
        this.f21143 = z;
    }

    @Override // p190.AbstractC7789
    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰 */
    public final void mo13093(View view) {
        if (this.f21146 != view) {
            this.f21146 = view;
            this.f21147 = Gravity.getAbsoluteGravity(this.f21148, view.getLayoutDirection());
        }
    }

    @Override // p190.AbstractC7789
    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏 */
    public final void mo13094(boolean z) {
        this.f21142 = z;
    }

    @Override // p190.AbstractC7789
    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世 */
    public final void mo13095(int i) {
        this.f21154 = true;
        this.f21152 = i;
    }

    @Override // p190.AbstractC7789
    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰 */
    public final void mo13096(int i) {
        if (this.f21148 != i) {
            this.f21148 = i;
            this.f21147 = Gravity.getAbsoluteGravity(i, this.f21146.getLayoutDirection());
        }
    }

    @Override // p190.AbstractC7789
    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世 */
    public final void mo13097(int i) {
        this.f21155 = true;
        this.f21153 = i;
    }

    @Override // p190.InterfaceC7785
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲 */
    public final void mo613() {
        Iterator it = this.f21161.iterator();
        while (it.hasNext()) {
            ListAdapter adapter = ((C7777) it.next()).f21168.f733.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((C7793) adapter).notifyDataSetChanged();
        }
    }

    @Override // p190.InterfaceC7785
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰 */
    public final void mo700(InterfaceC7784 interfaceC7784) {
        this.f21145 = interfaceC7784;
    }

    @Override // p190.AbstractC7789
    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲 */
    public final void mo13098(MenuC7797 menuC7797) {
        menuC7797.m13114(this, this.f21164);
        if (mo645()) {
            m13101(menuC7797);
        } else {
            this.f21160.add(menuC7797);
        }
    }

    @Override // p190.InterfaceC7772
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰 */
    public final C0177 mo650() {
        ArrayList arrayList = this.f21161;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((C7777) AbstractC6133.m11555(1, arrayList)).f21168.f733;
    }
}
