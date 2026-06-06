package p274;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.bumptech.glide.C3061;
import com.bumptech.glide.ComponentCallbacks2C3057;

/* JADX INFO: renamed from: 飘花落叶言楪哲苏世子兰.飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnLayoutChangeListenerC8340 implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final /* synthetic */ String f23006;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final /* synthetic */ C8345 f23007;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final /* synthetic */ Drawable f23008;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ View f23009;

    public ViewOnLayoutChangeListenerC8340(View view, Drawable drawable, C8345 c8345, String str) {
        this.f23009 = view;
        this.f23008 = drawable;
        this.f23007 = c8345;
        this.f23006 = str;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        View view2 = this.f23009;
        view2.removeOnLayoutChangeListener(this);
        C3061 c3061 = (C3061) ((C3061) ComponentCallbacks2C3057.m6719(view2).m6753(this.f23008).m6552(this.f23007, true)).m6566(view2.getMeasuredWidth(), view2.getMeasuredHeight());
        c3061.m6743(new C8344(this, 3), c3061);
    }
}
