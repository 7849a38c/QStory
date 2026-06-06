package p343;

import android.view.View;
import androidx.viewpager2.widget.C2549;
import com.bumptech.glide.load.engine.C3004;
import kotlin.jvm.internal.AbstractC4394;

/* JADX INFO: renamed from: 飘花落叶言苏哲世楪子兰.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC8826 implements View.OnClickListener {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ int f24831;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final /* synthetic */ Object f24832;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ int f24833;

    public /* synthetic */ ViewOnClickListenerC8826(Object obj, int i, int i2) {
        this.f24833 = i2;
        this.f24832 = obj;
        this.f24831 = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.f24833;
        int i2 = this.f24831;
        C3004 c3004 = (C3004) this.f24832;
        switch (i) {
            case 0:
                C2549 c2549 = (C2549) c3004.f9533;
                if (c2549 != null) {
                    c2549.setCurrentItem(i2);
                    return;
                } else {
                    AbstractC4394.m8918("viewPager");
                    throw null;
                }
            default:
                C2549 c25492 = (C2549) c3004.f9533;
                if (c25492 != null) {
                    c25492.setCurrentItem(i2);
                    return;
                } else {
                    AbstractC4394.m8918("viewPager");
                    throw null;
                }
        }
    }
}
