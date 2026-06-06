package androidx.compose.ui.graphics;

import android.graphics.Path;
import android.graphics.RectF;
import io.ktor.util.C4210;
import p112.C7323;
import p112.C7324;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: androidx.compose.ui.graphics.飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C1614 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public float[] f4722;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public RectF f4723;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final Path f4724;

    public C1614(Path path) {
        this.f4724 = path;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static void m2967(C1614 c1614, C7323 c7323) {
        Path.Direction direction;
        Path$Direction path$Direction = Path$Direction.CounterClockwise;
        if (c1614.f4723 == null) {
            c1614.f4723 = new RectF();
        }
        RectF rectF = c1614.f4723;
        rectF.getClass();
        float f = c7323.f19537;
        long j = c7323.f19538;
        long j2 = c7323.f19539;
        long j3 = c7323.f19532;
        long j4 = c7323.f19533;
        rectF.set(f, c7323.f19536, c7323.f19535, c7323.f19534);
        if (c1614.f4722 == null) {
            c1614.f4722 = new float[8];
        }
        float[] fArr = c1614.f4722;
        fArr.getClass();
        fArr[0] = Float.intBitsToFloat((int) (j4 >> 32));
        fArr[1] = Float.intBitsToFloat((int) (j4 & 4294967295L));
        fArr[2] = Float.intBitsToFloat((int) (j3 >> 32));
        fArr[3] = Float.intBitsToFloat((int) (j3 & 4294967295L));
        fArr[4] = Float.intBitsToFloat((int) (j2 >> 32));
        fArr[5] = Float.intBitsToFloat((int) (j2 & 4294967295L));
        fArr[6] = Float.intBitsToFloat((int) (j >> 32));
        fArr[7] = Float.intBitsToFloat((int) (j & 4294967295L));
        Path path = c1614.f4724;
        RectF rectF2 = c1614.f4723;
        rectF2.getClass();
        float[] fArr2 = c1614.f4722;
        fArr2.getClass();
        int i = AbstractC1604.f4703[path$Direction.ordinal()];
        if (i == 1) {
            direction = Path.Direction.CCW;
        } else {
            if (i != 2) {
                C4210.m8621();
                return;
            }
            direction = Path.Direction.CW;
        }
        path.addRoundRect(rectF2, fArr2, direction);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static void m2968(C1614 c1614, C7324 c7324) {
        Path.Direction direction;
        Path$Direction path$Direction = Path$Direction.CounterClockwise;
        float f = c7324.f19544;
        float f2 = c7324.f19541;
        float f3 = c7324.f19542;
        float f4 = c7324.f19543;
        if (Float.isNaN(f) || Float.isNaN(f4) || Float.isNaN(f3) || Float.isNaN(f2)) {
            AbstractC1603.m2946("Invalid rectangle, make sure no value is NaN");
        }
        if (c1614.f4723 == null) {
            c1614.f4723 = new RectF();
        }
        RectF rectF = c1614.f4723;
        rectF.getClass();
        rectF.set(f, f4, f3, f2);
        Path path = c1614.f4724;
        RectF rectF2 = c1614.f4723;
        rectF2.getClass();
        int i = AbstractC1604.f4703[path$Direction.ordinal()];
        if (i == 1) {
            direction = Path.Direction.CCW;
        } else {
            if (i != 2) {
                C4210.m8621();
                return;
            }
            direction = Path.Direction.CW;
        }
        path.addRect(rectF2, direction);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static void m2969(C1614 c1614, C1614 c16142) {
        c1614.f4724.addPath(c16142.f4724, Float.intBitsToFloat(0), Float.intBitsToFloat(0));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final boolean m2970(C1614 c1614, C1614 c16142, int i) {
        Path.Op op = i == 0 ? Path.Op.DIFFERENCE : i == 1 ? Path.Op.INTERSECT : i == 4 ? Path.Op.REVERSE_DIFFERENCE : i == 2 ? Path.Op.UNION : Path.Op.XOR;
        if (!(c1614 instanceof C1614)) {
            C5880.m11227("Unable to obtain android.graphics.Path");
            return false;
        }
        Path path = c1614.f4724;
        if (c16142 instanceof C1614) {
            return this.f4724.op(path, c16142.f4724, op);
        }
        C5880.m11227("Unable to obtain android.graphics.Path");
        return false;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final void m2971(float f, float f2) {
        this.f4724.lineTo(f, f2);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final C7324 m2972() {
        if (this.f4723 == null) {
            this.f4723 = new RectF();
        }
        RectF rectF = this.f4723;
        rectF.getClass();
        this.f4724.computeBounds(rectF, true);
        return new C7324(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final void m2973() {
        this.f4724.reset();
    }
}
