package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import androidx.appcompat.app.C0108;
import p190.C7795;
import p190.InterfaceC7783;
import p190.InterfaceC7796;
import p190.MenuC7797;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class ExpandedMenuView extends ListView implements InterfaceC7796, InterfaceC7783, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public static final int[] f370 = {R.attr.background, R.attr.divider};

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public MenuC7797 f371;

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        C0108 c0108M353 = C0108.m353(R.attr.listViewStyle, 0, context, attributeSet, f370);
        TypedArray typedArray = (TypedArray) c0108M353.f320;
        if (typedArray.hasValue(0)) {
            setBackgroundDrawable(c0108M353.m389(0));
        }
        if (typedArray.hasValue(1)) {
            setDivider(c0108M353.m389(1));
        }
        c0108M353.m362();
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        mo458((C7795) getAdapter().getItem(i));
    }

    @Override // p190.InterfaceC7796
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final boolean mo458(C7795 c7795) {
        return this.f371.m13121(c7795, null, 0);
    }

    @Override // p190.InterfaceC7783
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final void mo459(MenuC7797 menuC7797) {
        this.f371 = menuC7797;
    }
}
