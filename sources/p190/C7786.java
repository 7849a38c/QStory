package p190;

import android.view.CollapsibleActionView;
import android.view.View;
import android.widget.FrameLayout;
import p192.InterfaceC7804;

/* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲.飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7786 extends FrameLayout implements InterfaceC7804 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final CollapsibleActionView f21198;

    /* JADX WARN: Multi-variable type inference failed */
    public C7786(View view) {
        super(view.getContext());
        this.f21198 = (CollapsibleActionView) view;
        addView(view);
    }
}
