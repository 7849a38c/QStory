package com.google.android.material.textfield;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import p305.C8645;
import p305.C8646;

/* JADX INFO: renamed from: com.google.android.material.textfield.飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C3196 extends C8646 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final RectF f10778;

    public C3196(C3196 c3196) {
        super(c3196);
        this.f10778 = c3196.f10778;
    }

    @Override // p305.C8646, android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        C3195 c3195 = new C3195(this);
        c3195.f10777 = this;
        c3195.invalidateSelf();
        return c3195;
    }

    public C3196(C8645 c8645, RectF rectF) {
        super(c8645);
        this.f10778 = rectF;
    }
}
