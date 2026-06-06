package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import p190.C7793;
import p190.C7795;
import p190.MenuC7797;

/* JADX INFO: renamed from: androidx.appcompat.widget.飘花落叶言子哲兰世楪苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C0167 extends C0177 {

    /* JADX INFO: renamed from: 飘花落叶言子世楪兰哲苏, reason: contains not printable characters */
    public InterfaceC0181 f673;

    /* JADX INFO: renamed from: 飘花落叶言子世楪兰苏哲, reason: contains not printable characters */
    public final int f674;

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲兰苏, reason: contains not printable characters */
    public final int f675;

    /* JADX INFO: renamed from: 飘花落叶言子世苏楪哲兰, reason: contains not printable characters */
    public C7795 f676;

    public C0167(Context context, boolean z) {
        super(context, z);
        if (1 == context.getResources().getConfiguration().getLayoutDirection()) {
            this.f675 = 21;
            this.f674 = 22;
        } else {
            this.f675 = 22;
            this.f674 = 21;
        }
    }

    @Override // androidx.appcompat.widget.C0177, android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        C7793 c7793;
        int headersCount;
        int iPointToPosition;
        int i;
        if (this.f673 != null) {
            ListAdapter adapter = getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                headersCount = headerViewListAdapter.getHeadersCount();
                c7793 = (C7793) headerViewListAdapter.getWrappedAdapter();
            } else {
                c7793 = (C7793) adapter;
                headersCount = 0;
            }
            C7795 c7795M13107 = (motionEvent.getAction() == 10 || (iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i = iPointToPosition - headersCount) < 0 || i >= c7793.getCount()) ? null : c7793.getItem(i);
            C7795 c7795 = this.f676;
            if (c7795 != c7795M13107) {
                MenuC7797 menuC7797 = c7793.f21213;
                if (c7795 != null) {
                    this.f673.mo625(menuC7797, c7795);
                }
                this.f676 = c7795M13107;
                if (c7795M13107 != null) {
                    this.f673.mo623(menuC7797, c7795M13107);
                }
            }
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
        if (listMenuItemView != null && i == this.f675) {
            if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
            }
            return true;
        }
        if (listMenuItemView == null || i != this.f674) {
            return super.onKeyDown(i, keyEvent);
        }
        setSelection(-1);
        ListAdapter adapter = getAdapter();
        (adapter instanceof HeaderViewListAdapter ? (C7793) ((HeaderViewListAdapter) adapter).getWrappedAdapter() : (C7793) adapter).f21213.m13113(false);
        return true;
    }

    public void setHoverListener(InterfaceC0181 interfaceC0181) {
        this.f673 = interfaceC0181;
    }

    @Override // androidx.appcompat.widget.C0177, android.widget.AbsListView
    public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
        super.setSelector(drawable);
    }
}
