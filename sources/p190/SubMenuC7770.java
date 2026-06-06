package p190;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import p007.AbstractC6133;

/* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲.飘花落叶言子世楪哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class SubMenuC7770 extends MenuC7797 implements SubMenu {

    /* JADX INFO: renamed from: 飘花落叶言子世哲兰楪苏, reason: contains not printable characters */
    public final MenuC7797 f21109;

    /* JADX INFO: renamed from: 飘花落叶言子世哲兰苏楪, reason: contains not printable characters */
    public final C7795 f21110;

    public SubMenuC7770(Context context, MenuC7797 menuC7797, C7795 c7795) {
        super(context);
        this.f21109 = menuC7797;
        this.f21110 = c7795;
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return this.f21110;
    }

    @Override // p190.MenuC7797, android.view.Menu
    public final void setGroupDividerEnabled(boolean z) {
        this.f21109.setGroupDividerEnabled(z);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(Drawable drawable) {
        m13119(0, null, 0, drawable, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(CharSequence charSequence) {
        m13119(0, charSequence, 0, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderView(View view) {
        m13119(0, null, 0, null, view);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(Drawable drawable) {
        this.f21110.setIcon(drawable);
        return this;
    }

    @Override // p190.MenuC7797, android.view.Menu
    public final void setQwertyMode(boolean z) {
        this.f21109.setQwertyMode(z);
    }

    @Override // p190.MenuC7797
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final boolean mo13084(C7795 c7795) {
        return this.f21109.mo13084(c7795);
    }

    @Override // p190.MenuC7797
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final boolean mo13085(MenuC7797 menuC7797, MenuItem menuItem) {
        return super.mo13085(menuC7797, menuItem) || this.f21109.mo13085(menuC7797, menuItem);
    }

    @Override // p190.MenuC7797
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final boolean mo13086(C7795 c7795) {
        return this.f21109.mo13086(c7795);
    }

    @Override // p190.MenuC7797
    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
    public final boolean mo13087() {
        return this.f21109.mo13087();
    }

    @Override // p190.MenuC7797
    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    public final boolean mo13088() {
        return this.f21109.mo13088();
    }

    @Override // p190.MenuC7797
    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
    public final boolean mo13089() {
        return this.f21109.mo13089();
    }

    @Override // p190.MenuC7797
    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public final MenuC7797 mo13090() {
        return this.f21109.mo13090();
    }

    @Override // p190.MenuC7797
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public final String mo13091() {
        C7795 c7795 = this.f21110;
        int i = c7795 != null ? c7795.f21245 : 0;
        if (i == 0) {
            return null;
        }
        return AbstractC6133.m11556(i, "android:menu:actionviewstates:");
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(int i) {
        this.f21110.setIcon(i);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(int i) {
        m13119(0, null, i, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(int i) {
        m13119(i, null, 0, null, null);
        return this;
    }
}
