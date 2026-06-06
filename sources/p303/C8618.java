package p303;

import android.view.View;
import androidx.appcompat.app.C0076;
import androidx.core.view.AbstractC2279;
import androidx.core.view.C2225;
import androidx.core.view.C2274;
import java.util.Iterator;
import java.util.List;
import p317.AbstractC8677;

/* JADX INFO: renamed from: 飘花落叶言楪苏世子哲兰.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8618 extends AbstractC2279 {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public int f24191;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public int f24192;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public final int[] f24193;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final View f24194;

    public C8618(View view) {
        super(0);
        this.f24193 = new int[2];
        this.f24194 = view;
    }

    @Override // androidx.core.view.AbstractC2279
    /* JADX INFO: renamed from: 飘花落叶言子苏哲世兰楪 */
    public final C2225 mo1455(C2225 c2225, List list) {
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if ((((C2274) it.next()).f6603.mo4244() & 8) != 0) {
                this.f24194.setTranslationY(AbstractC8677.m14374(this.f24191, r0.f6603.mo4245(), 0));
                break;
            }
        }
        return c2225;
    }

    @Override // androidx.core.view.AbstractC2279
    /* JADX INFO: renamed from: 飘花落叶言子苏哲世楪兰 */
    public final void mo1456(C2274 c2274) {
        View view = this.f24194;
        int[] iArr = this.f24193;
        view.getLocationOnScreen(iArr);
        this.f24192 = iArr[1];
    }

    @Override // androidx.core.view.AbstractC2279
    /* JADX INFO: renamed from: 飘花落叶言子苏哲兰楪世 */
    public final C0076 mo1457(C2274 c2274, C0076 c0076) {
        View view = this.f24194;
        int[] iArr = this.f24193;
        view.getLocationOnScreen(iArr);
        int i = this.f24192 - iArr[1];
        this.f24191 = i;
        view.setTranslationY(i);
        return c0076;
    }

    @Override // androidx.core.view.AbstractC2279
    /* JADX INFO: renamed from: 飘花落叶言子苏哲楪世兰 */
    public final void mo1458(C2274 c2274) {
        this.f24194.setTranslationY(0.0f);
    }
}
