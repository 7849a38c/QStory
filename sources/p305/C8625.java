package p305;

import android.graphics.Matrix;
import android.graphics.Path;
import java.util.ArrayList;

/* JADX INFO: renamed from: 飘花落叶言楪苏兰世子哲.飘花落叶言子世楪苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8625 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public float f24214;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public float f24215;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public float f24216;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public float f24217;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public float f24218;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final ArrayList f24213 = new ArrayList();

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final ArrayList f24219 = new ArrayList();

    public C8625() {
        m14281(0.0f, 270.0f, 0.0f);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final void m14281(float f, float f2, float f3) {
        this.f24218 = f;
        this.f24217 = 0.0f;
        this.f24216 = f;
        this.f24215 = f2;
        this.f24214 = (f2 + f3) % 360.0f;
        this.f24213.clear();
        this.f24219.clear();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final void m14282(float f, float f2) {
        C8636 c8636 = new C8636();
        c8636.f24236 = f;
        c8636.f24235 = f2;
        this.f24213.add(c8636);
        C8638 c8638 = new C8638(c8636, this.f24217, this.f24216);
        float fM14294 = c8638.m14294() + 270.0f;
        float fM142942 = c8638.m14294() + 270.0f;
        m14284(fM14294);
        this.f24219.add(c8638);
        this.f24215 = fM142942;
        this.f24217 = f;
        this.f24216 = f2;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final void m14283(Matrix matrix, Path path) {
        ArrayList arrayList = this.f24213;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((AbstractC8637) arrayList.get(i)).mo14293(matrix, path);
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final void m14284(float f) {
        float f2 = this.f24215;
        if (f2 == f) {
            return;
        }
        float f3 = ((f - f2) + 360.0f) % 360.0f;
        if (f3 > 180.0f) {
            return;
        }
        float f4 = this.f24217;
        float f5 = this.f24216;
        C8639 c8639 = new C8639(f4, f5, f4, f5);
        c8639.f24242 = this.f24215;
        c8639.f24247 = f3;
        this.f24219.add(new C8634(c8639));
        this.f24215 = f;
    }
}
