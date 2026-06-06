package p308;

import android.graphics.Paint;
import android.graphics.Path;
import p164.AbstractC7662;

/* JADX INFO: renamed from: 飘花落叶言楪苏兰子哲世.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8656 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public int f24352;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public int f24353;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public int f24354;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final Paint f24355;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final Paint f24356;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final Paint f24357;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final Paint f24358;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final Path f24359 = new Path();

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public static final int[] f24350 = new int[3];

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public static final float[] f24351 = {0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public static final int[] f24348 = new int[4];

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public static final float[] f24349 = {0.0f, 0.0f, 0.5f, 1.0f};

    public C8656() {
        Paint paint = new Paint();
        this.f24358 = paint;
        this.f24357 = new Paint();
        m14331(-16777216);
        paint.setColor(0);
        Paint paint2 = new Paint(4);
        this.f24356 = paint2;
        paint2.setStyle(Paint.Style.FILL);
        this.f24355 = new Paint(paint2);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final void m14331(int i) {
        this.f24354 = AbstractC7662.m12931(i, 68);
        this.f24353 = AbstractC7662.m12931(i, 20);
        this.f24352 = AbstractC7662.m12931(i, 0);
        this.f24357.setColor(this.f24354);
    }
}
