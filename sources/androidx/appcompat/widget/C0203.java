package androidx.appcompat.widget;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.C0113;
import com.davemorrissey.labs.subscaleview.R;
import p190.AbstractC7789;
import p190.C7780;
import p190.MenuC7797;
import p190.SubMenuC7770;

/* JADX INFO: renamed from: androidx.appcompat.widget.飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C0203 extends C7780 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
    public final /* synthetic */ C0197 f804;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    public final /* synthetic */ int f805 = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0203(C0197 c0197, Context context, SubMenuC7770 subMenuC7770, View view) {
        super(R.attr.actionOverflowMenuStyle, 0, context, view, subMenuC7770, false);
        this.f804 = c0197;
        if ((subMenuC7770.f21110.f21224 & 32) != 32) {
            View view2 = c0197.f791;
            this.f21185 = view2 == null ? (View) c0197.f790 : view2;
        }
        C0113 c0113 = c0197.f774;
        this.f21195 = c0113;
        AbstractC7789 abstractC7789 = this.f21196;
        if (abstractC7789 != null) {
            abstractC7789.mo700(c0113);
        }
    }

    @Override // p190.C7780
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final void mo704() {
        int i = this.f805;
        C0197 c0197 = this.f804;
        switch (i) {
            case 0:
                c0197.f783 = null;
                super.mo704();
                break;
            default:
                MenuC7797 menuC7797 = c0197.f795;
                if (menuC7797 != null) {
                    menuC7797.m13113(true);
                }
                c0197.f784 = null;
                super.mo704();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0203(C0197 c0197, Context context, MenuC7797 menuC7797, View view) {
        super(R.attr.actionOverflowMenuStyle, 0, context, view, menuC7797, true);
        this.f804 = c0197;
        this.f21192 = 8388613;
        C0113 c0113 = c0197.f774;
        this.f21195 = c0113;
        AbstractC7789 abstractC7789 = this.f21196;
        if (abstractC7789 != null) {
            abstractC7789.mo700(c0113);
        }
    }
}
