package p044;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import java.util.Random;

/* JADX INFO: renamed from: 飘花落叶言世哲苏楪子兰.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6454 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public float f17703;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public float f17704;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public float f17705;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final int f17706;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final boolean f17707;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final boolean f17708;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
    public final Bitmap f17709;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    public float f17710;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final C6455 f17711;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public float f17712;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public final int f17713;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public final float f17714;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final Random f17715;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public final int f17716;

    public C6454(C6455 c6455, int i, int i2) {
        Random random = new Random();
        this.f17715 = random;
        this.f17716 = i;
        this.f17713 = i2;
        int iNextInt = random.nextInt(i);
        int iNextInt2 = random.nextInt(i2) - i2;
        this.f17703 = iNextInt;
        this.f17712 = iNextInt2;
        this.f17711 = c6455;
        this.f17707 = c6455.f17720;
        boolean z = c6455.f17719;
        this.f17708 = c6455.f17717;
        this.f17706 = c6455.f17718;
        m11945();
        if (z) {
            float fNextInt = (random.nextInt(10) + 1) * 0.1f;
            this.f17709 = m11944(c6455.f17721, (int) (c6455.f17721.getWidth() * fNextInt), (int) (fNextInt * c6455.f17721.getHeight()));
        } else {
            this.f17709 = c6455.f17721;
        }
        this.f17709.getWidth();
        this.f17714 = this.f17709.getHeight();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static Bitmap m11944(Bitmap bitmap, int i, int i2) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Matrix matrix = new Matrix();
        matrix.postScale(i / width, i2 / height);
        return Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final void m11945() {
        boolean z = this.f17707;
        C6455 c6455 = this.f17711;
        if (z) {
            this.f17705 = ((float) ((((double) (this.f17715.nextInt(3) + 1)) * 0.1d) + 1.0d)) * c6455.f17722;
        } else {
            this.f17705 = c6455.f17722;
        }
        this.f17704 = this.f17705;
    }

    public C6454(C6455 c6455) {
        this.f17711 = c6455;
        this.f17705 = c6455.f17722;
        this.f17709 = c6455.f17721;
        this.f17707 = c6455.f17720;
        this.f17708 = c6455.f17717;
        this.f17706 = c6455.f17718;
    }
}
