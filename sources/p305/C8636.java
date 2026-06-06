package p305;

import android.graphics.Matrix;
import android.graphics.Path;

/* JADX INFO: renamed from: 飘花落叶言楪苏兰世子哲.飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8636 extends AbstractC8637 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public float f24235;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public float f24236;

    @Override // p305.AbstractC8637
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final void mo14293(Matrix matrix, Path path) {
        Matrix matrix2 = this.f24237;
        matrix.invert(matrix2);
        path.transform(matrix2);
        path.lineTo(this.f24236, this.f24235);
        path.transform(matrix);
    }
}
