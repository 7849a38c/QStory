package p190;

import android.view.MenuItem;

/* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲.飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class MenuItemOnActionExpandListenerC7790 implements MenuItem.OnActionExpandListener {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final /* synthetic */ MenuItemC7788 f21204;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final MenuItem.OnActionExpandListener f21205;

    public MenuItemOnActionExpandListenerC7790(MenuItemC7788 menuItemC7788, MenuItem.OnActionExpandListener onActionExpandListener) {
        this.f21204 = menuItemC7788;
        this.f21205 = onActionExpandListener;
    }

    @Override // android.view.MenuItem.OnActionExpandListener
    public final boolean onMenuItemActionCollapse(MenuItem menuItem) {
        return this.f21205.onMenuItemActionCollapse(this.f21204.m310(menuItem));
    }

    @Override // android.view.MenuItem.OnActionExpandListener
    public final boolean onMenuItemActionExpand(MenuItem menuItem) {
        return this.f21205.onMenuItemActionExpand(this.f21204.m310(menuItem));
    }
}
