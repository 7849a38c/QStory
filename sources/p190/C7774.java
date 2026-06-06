package p190;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import androidx.appcompat.app.C0084;
import androidx.appcompat.app.C0107;
import androidx.appcompat.app.DialogInterfaceC0104;
import androidx.appcompat.view.menu.ExpandedMenuView;

/* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲.飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7774 implements InterfaceC7785, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public InterfaceC7784 f21132;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public ExpandedMenuView f21133;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public C7775 f21134;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public LayoutInflater f21135;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public MenuC7797 f21136;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public Context f21137;

    public C7774(ContextWrapper contextWrapper) {
        this.f21137 = contextWrapper;
        this.f21135 = LayoutInflater.from(contextWrapper);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        this.f21136.m13121(this.f21134.getItem(i), this, 0);
    }

    @Override // p190.InterfaceC7785
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final boolean mo608() {
        return false;
    }

    @Override // p190.InterfaceC7785
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲 */
    public final boolean mo609(C7795 c7795) {
        return false;
    }

    @Override // p190.InterfaceC7785
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final void mo610(Context context, MenuC7797 menuC7797) {
        if (this.f21137 != null) {
            this.f21137 = context;
            if (this.f21135 == null) {
                this.f21135 = LayoutInflater.from(context);
            }
        }
        this.f21136 = menuC7797;
        C7775 c7775 = this.f21134;
        if (c7775 != null) {
            c7775.notifyDataSetChanged();
        }
    }

    @Override // p190.InterfaceC7785
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final boolean mo611(SubMenuC7770 subMenuC7770) {
        boolean zHasVisibleItems = subMenuC7770.hasVisibleItems();
        Context context = subMenuC7770.f21270;
        if (!zHasVisibleItems) {
            return false;
        }
        DialogInterfaceOnKeyListenerC7794 dialogInterfaceOnKeyListenerC7794 = new DialogInterfaceOnKeyListenerC7794();
        dialogInterfaceOnKeyListenerC7794.f21216 = subMenuC7770;
        C0107 c0107 = new C0107(context);
        C0084 c0084 = (C0084) c0107.f315;
        C7774 c7774 = new C7774(c0084.f250);
        dialogInterfaceOnKeyListenerC7794.f21215 = c7774;
        c7774.f21132 = dialogInterfaceOnKeyListenerC7794;
        subMenuC7770.m13114(c7774, context);
        C7774 c77742 = dialogInterfaceOnKeyListenerC7794.f21215;
        if (c77742.f21134 == null) {
            c77742.f21134 = new C7775(c77742);
        }
        c0084.f252 = c77742.f21134;
        c0084.f251 = dialogInterfaceOnKeyListenerC7794;
        View view = subMenuC7770.f21250;
        if (view != null) {
            c0084.f246 = view;
        } else {
            c0084.f248 = subMenuC7770.f21251;
            c0084.f247 = subMenuC7770.f21252;
        }
        c0084.f245 = dialogInterfaceOnKeyListenerC7794;
        DialogInterfaceC0104 dialogInterfaceC0104M337 = c0107.m337();
        dialogInterfaceOnKeyListenerC7794.f21214 = dialogInterfaceC0104M337;
        dialogInterfaceC0104M337.setOnDismissListener(dialogInterfaceOnKeyListenerC7794);
        WindowManager.LayoutParams attributes = dialogInterfaceOnKeyListenerC7794.f21214.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        dialogInterfaceOnKeyListenerC7794.f21214.show();
        InterfaceC7784 interfaceC7784 = this.f21132;
        if (interfaceC7784 == null) {
            return true;
        }
        interfaceC7784.mo196(subMenuC7770);
        return true;
    }

    @Override // p190.InterfaceC7785
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final void mo612(MenuC7797 menuC7797, boolean z) {
        InterfaceC7784 interfaceC7784 = this.f21132;
        if (interfaceC7784 != null) {
            interfaceC7784.mo189(menuC7797, z);
        }
    }

    @Override // p190.InterfaceC7785
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲 */
    public final void mo613() {
        C7775 c7775 = this.f21134;
        if (c7775 != null) {
            c7775.notifyDataSetChanged();
        }
    }

    @Override // p190.InterfaceC7785
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰 */
    public final void mo700(InterfaceC7784 interfaceC7784) {
        throw null;
    }

    @Override // p190.InterfaceC7785
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世 */
    public final boolean mo614(C7795 c7795) {
        return false;
    }
}
