package p257;

import android.graphics.Paint;
import android.view.View;
import android.view.animation.Animation;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.alibaba.fastjson2.C2941;
import com.davemorrissey.labs.subscaleview.R;
import com.kongzue.dialogx.interfaces.AbstractC3737;
import com.kongzue.dialogx.util.views.C3761;
import com.kongzue.dialogx.util.views.DialogXBaseRelativeLayout;
import com.kongzue.dialogx.util.views.MaxRelativeLayout;
import java.util.ArrayList;
import java.util.Iterator;
import p033.AbstractC6321;
import p261.AbstractC8244;

/* JADX INFO: renamed from: 飘花落叶言楪哲世兰子苏.飘花落叶言子世哲兰苏楪, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8196 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public RelativeLayout f22583;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public C3761 f22584;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public RelativeLayout f22585;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public MaxRelativeLayout f22586;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public DialogXBaseRelativeLayout f22587;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public ArrayList f22588;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final int f22589;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public TextView f22590;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public float f22591 = -1.0f;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public final /* synthetic */ C8194 f22592;

    public C8196(C8194 c8194, int i) {
        this.f22592 = c8194;
        this.f22589 = c8194.m8072(c8194.mo8057()) != 0 ? c8194.m8072(c8194.mo8057()) : i;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final void m13697() {
        C8194 c8194 = this.f22592;
        AbstractC6321 abstractC6321 = c8194.f11578;
        if (this.f22587 == null || c8194.m8071() == null) {
            return;
        }
        DialogXBaseRelativeLayout dialogXBaseRelativeLayout = this.f22587;
        dialogXBaseRelativeLayout.f11634 = c8194.f11589;
        int[] iArr = c8194.f11583;
        dialogXBaseRelativeLayout.m8085(iArr[0], iArr[1], iArr[2], iArr[3]);
        MaxRelativeLayout maxRelativeLayout = this.f22586;
        AbstractC6321 abstractC63212 = AbstractC8244.f22822;
        maxRelativeLayout.m8088(0);
        MaxRelativeLayout maxRelativeLayout2 = this.f22586;
        int i = c8194.f11585;
        if (i == 0) {
            i = 0;
        }
        maxRelativeLayout2.m8089(i);
        this.f22586.setMinWidth(0);
        MaxRelativeLayout maxRelativeLayout3 = this.f22586;
        int i2 = c8194.f11584;
        if (i2 == 0) {
            i2 = 0;
        }
        maxRelativeLayout3.setMinHeight(i2);
        abstractC6321.mo11870();
        int iMo11429 = abstractC6321.mo11870().mo11429(c8194.mo8057());
        Integer numValueOf = Integer.valueOf(iMo11429);
        Integer numValueOf2 = Integer.valueOf(c8194.mo8057() ? R.color.white : R.color.black);
        if (iMo11429 <= 0) {
            numValueOf = numValueOf2;
        }
        int iIntValue = numValueOf.intValue();
        this.f22590.setTextColor(c8194.m8069().getColor(iIntValue));
        C3761 c3761 = this.f22584;
        int color = c8194.m8069().getColor(iIntValue);
        c3761.f11703 = color;
        Paint paint = c3761.f11688;
        if (paint != null) {
            paint.setColor(color);
        }
        float f = c8194.f22571;
        if (f >= 0.0f && f <= 1.0f && this.f22591 != f) {
            this.f22584.m8097(f);
            this.f22591 = c8194.f22571;
        }
        if (c8194.f22573 > -1.0f) {
            this.f22586.setOutlineProvider(new C8216(this, 4));
            this.f22586.setClipToOutline(true);
            ArrayList arrayList = this.f22588;
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                if (it.hasNext()) {
                    ((View) it.next()).getClass();
                    C2941.m6336();
                    return;
                }
            }
        }
        TextView textView = this.f22590;
        CharSequence charSequence = c8194.f22574;
        if (charSequence == null) {
            int i3 = AbstractC8197.f22593[c8194.f22580.ordinal()];
            charSequence = null;
        }
        AbstractC3737.m8037(textView, charSequence);
        AbstractC3737.m8036(this.f22590, null);
        this.f22583.setVisibility(8);
        this.f22585.setVisibility(0);
        boolean z = c8194.f22576;
        DialogXBaseRelativeLayout dialogXBaseRelativeLayout2 = this.f22587;
        if (z) {
            dialogXBaseRelativeLayout2.setOnClickListener(null);
        } else {
            dialogXBaseRelativeLayout2.setClickable(false);
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final long m13698(Animation animation) {
        if (animation == null && this.f22586.getAnimation() != null) {
            animation = this.f22586.getAnimation();
        }
        long duration = (animation == null || animation.getDuration() == 0) ? 300L : animation.getDuration();
        long j = this.f22592.f11586;
        return j != -1 ? j : duration;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final void m13699(View view) {
        DialogXBaseRelativeLayout dialogXBaseRelativeLayout;
        if (this.f22587 == null) {
            return;
        }
        C8194 c8194 = this.f22592;
        if (c8194.m8071() == null || c8194.f11582 || (dialogXBaseRelativeLayout = this.f22587) == null) {
            return;
        }
        c8194.f11582 = true;
        dialogXBaseRelativeLayout.post(new RunnableC8200(this, 1));
    }
}
