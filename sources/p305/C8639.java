package p305;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;

/* JADX INFO: renamed from: 飘花落叶言楪苏兰世子哲.飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8639 extends AbstractC8637 {

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public static final RectF f24241 = new RectF();

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public float f24242;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final float f24243;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final float f24244;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final float f24245;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final float f24246;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public float f24247;

    public C8639(float f, float f2, float f3, float f4) {
        this.f24246 = f;
        this.f24245 = f2;
        this.f24244 = f3;
        this.f24243 = f4;
    }

    @Override // p305.AbstractC8637
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final void mo14293(Matrix matrix, Path path) {
        Matrix matrix2 = this.f24237;
        matrix.invert(matrix2);
        path.transform(matrix2);
        float f = this.f24244;
        float f2 = this.f24243;
        RectF rectF = f24241;
        rectF.set(this.f24246, this.f24245, f, f2);
        path.arcTo(rectF, this.f24242, this.f24247, false);
        path.transform(matrix);
    }
}
