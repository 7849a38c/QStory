package p232;

import android.view.View;
import android.view.ViewTreeObserver;
import com.kongzue.dialogx.interfaces.RunnableC3741;
import p222.AbstractC7984;

/* JADX INFO: renamed from: 飘花落叶言楪世苏兰哲子.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class ViewTreeObserverOnDrawListenerC8054 implements ViewTreeObserver.OnDrawListener {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ C8053 f22238;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ View f22239;

    public ViewTreeObserverOnDrawListenerC8054(C8053 c8053, View view) {
        this.f22238 = c8053;
        this.f22239 = view;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        AbstractC7984.m13438().post(new RunnableC3741(this, 16, this));
    }
}
