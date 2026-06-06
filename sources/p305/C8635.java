package p305;

import android.graphics.Canvas;
import android.graphics.Matrix;
import java.util.ArrayList;
import java.util.Iterator;
import p308.C8656;

/* JADX INFO: renamed from: 飘花落叶言楪苏兰世子哲.飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8635 extends AbstractC8626 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final /* synthetic */ Matrix f24233;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final /* synthetic */ ArrayList f24234;

    public C8635(ArrayList arrayList, Matrix matrix) {
        this.f24234 = arrayList;
        this.f24233 = matrix;
    }

    @Override // p305.AbstractC8626
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final void mo14285(Matrix matrix, C8656 c8656, int i, Canvas canvas) {
        Iterator it = this.f24234.iterator();
        while (it.hasNext()) {
            ((AbstractC8626) it.next()).mo14285(this.f24233, c8656, i, canvas);
        }
    }
}
