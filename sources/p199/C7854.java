package p199;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;

/* JADX INFO: renamed from: 飘花落叶言子苏兰世楪哲.飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7854 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
    public static final SparseIntArray f21502;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public float f21503;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public float f21504;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public float f21505;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public float f21506;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public float f21507;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public float f21508;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    public float f21509;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public int f21510;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public float f21511;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public float f21512;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public boolean f21513;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public float f21514;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public float f21515;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f21502 = sparseIntArray;
        sparseIntArray.append(6, 1);
        sparseIntArray.append(7, 2);
        sparseIntArray.append(8, 3);
        sparseIntArray.append(4, 4);
        sparseIntArray.append(5, 5);
        sparseIntArray.append(0, 6);
        sparseIntArray.append(1, 7);
        sparseIntArray.append(2, 8);
        sparseIntArray.append(3, 9);
        sparseIntArray.append(9, 10);
        sparseIntArray.append(10, 11);
        sparseIntArray.append(11, 12);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final void m13172(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC7857.f21528);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            switch (f21502.get(index)) {
                case 1:
                    this.f21508 = typedArrayObtainStyledAttributes.getFloat(index, this.f21508);
                    break;
                case 2:
                    this.f21507 = typedArrayObtainStyledAttributes.getFloat(index, this.f21507);
                    break;
                case 3:
                    this.f21506 = typedArrayObtainStyledAttributes.getFloat(index, this.f21506);
                    break;
                case 4:
                    this.f21505 = typedArrayObtainStyledAttributes.getFloat(index, this.f21505);
                    break;
                case 5:
                    this.f21504 = typedArrayObtainStyledAttributes.getFloat(index, this.f21504);
                    break;
                case 6:
                    this.f21503 = typedArrayObtainStyledAttributes.getDimension(index, this.f21503);
                    break;
                case 7:
                    this.f21511 = typedArrayObtainStyledAttributes.getDimension(index, this.f21511);
                    break;
                case 8:
                    this.f21514 = typedArrayObtainStyledAttributes.getDimension(index, this.f21514);
                    break;
                case 9:
                    this.f21515 = typedArrayObtainStyledAttributes.getDimension(index, this.f21515);
                    break;
                case 10:
                    this.f21512 = typedArrayObtainStyledAttributes.getDimension(index, this.f21512);
                    break;
                case 11:
                    this.f21513 = true;
                    this.f21509 = typedArrayObtainStyledAttributes.getDimension(index, this.f21509);
                    break;
                case 12:
                    this.f21510 = C7858.m13174(typedArrayObtainStyledAttributes, index, this.f21510);
                    break;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
