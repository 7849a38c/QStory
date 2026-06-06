package androidx.appcompat.widget;

import android.content.Context;
import android.view.View;
import android.view.Window;
import p190.C7779;

/* JADX INFO: renamed from: androidx.appcompat.widget.飘花落叶言子兰苏哲楪世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnClickListenerC0158 implements View.OnClickListener {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ C0146 f641;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final C7779 f642;

    public ViewOnClickListenerC0158(C0146 c0146) {
        this.f641 = c0146;
        Context context = c0146.f612.getContext();
        CharSequence charSequence = c0146.f616;
        C7779 c7779 = new C7779();
        c7779.f21176 = 4096;
        c7779.f21181 = 4096;
        c7779.f21172 = null;
        c7779.f21171 = null;
        c7779.f21170 = false;
        c7779.f21169 = false;
        c7779.f21175 = 16;
        c7779.f21179 = context;
        c7779.f21184 = charSequence;
        this.f642 = c7779;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        C0146 c0146 = this.f641;
        Window.Callback callback = c0146.f618;
        if (callback == null || !c0146.f619) {
            return;
        }
        callback.onMenuItemSelected(0, this.f642);
    }
}
