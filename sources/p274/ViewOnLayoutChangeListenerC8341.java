package p274;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.bumptech.glide.C3061;
import com.bumptech.glide.ComponentCallbacks2C3057;
import com.bumptech.glide.load.resource.bitmap.C3020;
import com.bumptech.glide.load.resource.bitmap.C3041;
import p286.C8388;
import p286.InterfaceC8395;

/* JADX INFO: renamed from: 飘花落叶言楪哲苏世子兰.飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnLayoutChangeListenerC8341 implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final /* synthetic */ String f23010;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final /* synthetic */ float f23011;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final /* synthetic */ Drawable f23012;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ View f23013;

    public ViewOnLayoutChangeListenerC8341(View view, Drawable drawable, float f, String str) {
        this.f23013 = view;
        this.f23012 = drawable;
        this.f23011 = f;
        this.f23010 = str;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        View view2 = this.f23013;
        view2.removeOnLayoutChangeListener(this);
        C3061 c3061M6753 = ComponentCallbacks2C3057.m6719(view2).m6753(this.f23012);
        InterfaceC8395[] interfaceC8395Arr = {new C3041(), new C3020((int) this.f23011)};
        c3061M6753.getClass();
        C3061 c3061 = (C3061) ((C3061) c3061M6753.m6552(new C8388(interfaceC8395Arr), true)).m6566(view2.getMeasuredWidth(), view2.getMeasuredHeight());
        c3061.m6743(new C8344(this, 1), c3061);
    }
}
