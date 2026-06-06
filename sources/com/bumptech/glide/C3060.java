package com.bumptech.glide;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.bumptech.glide.request.C3047;
import com.bumptech.glide.request.InterfaceC3050;
import com.davemorrissey.labs.subscaleview.R;
import java.util.ArrayList;
import p222.AbstractC7984;
import p225.C7995;
import p225.InterfaceC7994;
import p225.ViewTreeObserverOnPreDrawListenerC7996;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: com.bumptech.glide.飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C3060 implements InterfaceC7994 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final View f9767;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final C7995 f9768;

    public C3060(View view) {
        AbstractC7984.m13429(view, "Argument must not be null");
        this.f9767 = view;
        this.f9768 = new C7995(view);
    }

    public final String toString() {
        return "Target for: " + this.f9767;
    }

    @Override // p225.InterfaceC7994
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final void mo6727(InterfaceC3050 interfaceC3050) {
        this.f9767.setTag(R.id.glide_custom_view_target_tag, interfaceC3050);
    }

    @Override // p225.InterfaceC7994
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final void mo6729(C3047 c3047) {
        this.f9768.f22095.remove(c3047);
    }

    @Override // p225.InterfaceC7994
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final InterfaceC3050 mo6731() {
        Object tag = this.f9767.getTag(R.id.glide_custom_view_target_tag);
        if (tag != null) {
            if (tag instanceof InterfaceC3050) {
                return (InterfaceC3050) tag;
            }
            C5880.m11230("You must not pass non-R.id ids to setTag(id)");
        }
        return null;
    }

    @Override // p225.InterfaceC7994
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final void mo6733(C3047 c3047) throws Throwable {
        C7995 c7995 = this.f9768;
        ArrayList arrayList = c7995.f22095;
        View view = c7995.f22096;
        int paddingRight = view.getPaddingRight() + view.getPaddingLeft();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        int iM13441 = c7995.m13441(view.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingRight);
        int paddingBottom = view.getPaddingBottom() + view.getPaddingTop();
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        int iM134412 = c7995.m13441(view.getHeight(), layoutParams2 != null ? layoutParams2.height : 0, paddingBottom);
        if ((iM13441 > 0 || iM13441 == Integer.MIN_VALUE) && (iM134412 > 0 || iM134412 == Integer.MIN_VALUE)) {
            c3047.m6538(iM13441, iM134412);
            return;
        }
        if (!arrayList.contains(c3047)) {
            arrayList.add(c3047);
        }
        if (c7995.f22094 == null) {
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            ViewTreeObserverOnPreDrawListenerC7996 viewTreeObserverOnPreDrawListenerC7996 = new ViewTreeObserverOnPreDrawListenerC7996(c7995);
            c7995.f22094 = viewTreeObserverOnPreDrawListenerC7996;
            viewTreeObserver.addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC7996);
        }
    }

    @Override // p225.InterfaceC7994
    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public final void mo6735(Drawable drawable) {
        C7995 c7995 = this.f9768;
        ViewTreeObserver viewTreeObserver = c7995.f22096.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(c7995.f22094);
        }
        c7995.f22094 = null;
        c7995.f22095.clear();
    }

    @Override // p232.InterfaceC8068
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final void mo6730() {
    }

    @Override // p232.InterfaceC8068
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final void mo6732() {
    }

    @Override // p232.InterfaceC8068
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final void mo6734() {
    }

    @Override // p225.InterfaceC7994
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final void mo6728(Object obj) {
    }

    @Override // p225.InterfaceC7994
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final void mo6736(Drawable drawable) {
    }

    @Override // p225.InterfaceC7994
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public final void mo6737(Drawable drawable) {
    }
}
