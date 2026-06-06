package p190;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;

/* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲.飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7793 extends BaseAdapter {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final int f21208;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final LayoutInflater f21209;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final boolean f21210;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public boolean f21211;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public int f21212 = -1;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final MenuC7797 f21213;

    public C7793(MenuC7797 menuC7797, LayoutInflater layoutInflater, boolean z, int i) {
        this.f21210 = z;
        this.f21209 = layoutInflater;
        this.f21213 = menuC7797;
        this.f21208 = i;
        m13108();
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        ArrayList arrayListM13126;
        boolean z = this.f21210;
        MenuC7797 menuC7797 = this.f21213;
        if (z) {
            menuC7797.m13127();
            arrayListM13126 = menuC7797.f21255;
        } else {
            arrayListM13126 = menuC7797.m13126();
        }
        return this.f21212 < 0 ? arrayListM13126.size() : arrayListM13126.size() - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        boolean z = false;
        if (view == null) {
            view = this.f21209.inflate(this.f21208, viewGroup, false);
        }
        int i2 = getItem(i).f21243;
        int i3 = i - 1;
        int i4 = i3 >= 0 ? getItem(i3).f21243 : i2;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        if (this.f21213.mo13088() && i2 != i4) {
            z = true;
        }
        listMenuItemView.setGroupDividerEnabled(z);
        InterfaceC7782 interfaceC7782 = (InterfaceC7782) view;
        if (this.f21211) {
            listMenuItemView.setForceShowIcon(true);
        }
        interfaceC7782.mo453(getItem(i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        m13108();
        super.notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final C7795 getItem(int i) {
        ArrayList arrayListM13126;
        boolean z = this.f21210;
        MenuC7797 menuC7797 = this.f21213;
        if (z) {
            menuC7797.m13127();
            arrayListM13126 = menuC7797.f21255;
        } else {
            arrayListM13126 = menuC7797.m13126();
        }
        int i2 = this.f21212;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (C7795) arrayListM13126.get(i);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final void m13108() {
        MenuC7797 menuC7797 = this.f21213;
        C7795 c7795 = menuC7797.f21248;
        if (c7795 != null) {
            menuC7797.m13127();
            ArrayList arrayList = menuC7797.f21255;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((C7795) arrayList.get(i)) == c7795) {
                    this.f21212 = i;
                    return;
                }
            }
        }
        this.f21212 = -1;
    }
}
