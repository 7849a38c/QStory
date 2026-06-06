package p190;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import com.davemorrissey.labs.subscaleview.R;
import java.util.ArrayList;

/* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲.飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7775 extends BaseAdapter {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final /* synthetic */ C7774 f21138;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public int f21139 = -1;

    public C7775(C7774 c7774) {
        this.f21138 = c7774;
        m13100();
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        C7774 c7774 = this.f21138;
        MenuC7797 menuC7797 = c7774.f21136;
        menuC7797.m13127();
        int size = menuC7797.f21255.size();
        c7774.getClass();
        return this.f21139 < 0 ? size : size - 1;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f21138.f21135.inflate(R.layout.abc_list_menu_item_layout, viewGroup, false);
        }
        ((InterfaceC7782) view).mo453(getItem(i));
        return view;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        m13100();
        super.notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final C7795 getItem(int i) {
        C7774 c7774 = this.f21138;
        MenuC7797 menuC7797 = c7774.f21136;
        menuC7797.m13127();
        ArrayList arrayList = menuC7797.f21255;
        c7774.getClass();
        int i2 = this.f21139;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (C7795) arrayList.get(i);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final void m13100() {
        MenuC7797 menuC7797 = this.f21138.f21136;
        C7795 c7795 = menuC7797.f21248;
        if (c7795 != null) {
            menuC7797.m13127();
            ArrayList arrayList = menuC7797.f21255;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((C7795) arrayList.get(i)) == c7795) {
                    this.f21139 = i;
                    return;
                }
            }
        }
        this.f21139 = -1;
    }
}
