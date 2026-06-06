package p151;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;

/* JADX INFO: renamed from: 飘花落叶言子哲世兰楪苏.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7581 extends View {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final /* synthetic */ C7580 f20557;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ ViewGroup f20558;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7581(C7580 c7580, Context context, ViewGroup viewGroup) {
        super(context);
        this.f20557 = c7580;
        this.f20558 = viewGroup;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        C7580 c7580 = this.f20557;
        ArrayList arrayList = c7580.f20555;
        Drawable background = this.f20558.getBackground();
        int color = background instanceof ColorDrawable ? ((ColorDrawable) background).getColor() : 0;
        if (c7580.f20552 != color) {
            c7580.f20552 = color;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((C7582) arrayList.get(size)).m12775(color);
            }
        }
    }
}
