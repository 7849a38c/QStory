package p204;

import androidx.collection.C0282;
import p187.AbstractC7767;
import p205.AbstractC7902;

/* JADX INFO: renamed from: 飘花落叶言子苏哲世兰楪.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7886 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static final Object[] f21857;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final float[] f21859 = {8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f};

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static volatile C0282 f21858 = new C0282(0);

    static {
        Object[] objArr = new Object[0];
        f21857 = objArr;
        synchronized (objArr) {
            f21858.m857(115, new C7885(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{9.2f, 11.5f, 13.8f, 16.4f, 19.8f, 21.8f, 25.2f, 30.0f, 100.0f}));
            f21858.m857(130, new C7885(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{10.4f, 13.0f, 15.6f, 18.8f, 21.6f, 23.6f, 26.4f, 30.0f, 100.0f}));
            f21858.m857(150, new C7885(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{12.0f, 15.0f, 18.0f, 22.0f, 24.0f, 26.0f, 28.0f, 30.0f, 100.0f}));
            f21858.m857(180, new C7885(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{14.4f, 18.0f, 21.6f, 24.4f, 27.6f, 30.8f, 32.8f, 34.8f, 100.0f}));
            f21858.m857(200, new C7885(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{16.0f, 20.0f, 24.0f, 26.0f, 30.0f, 34.0f, 36.0f, 38.0f, 100.0f}));
        }
        if ((f21858.f992[0] / 100.0f) - 0.01f > 1.03f) {
            return;
        }
        AbstractC7902.m13318("You should only apply non-linear scaling to font scales > 1");
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static void m13274(float f, C7885 c7885) {
        synchronized (f21857) {
            C0282 c0282M859 = f21858.clone();
            c0282M859.m857((int) (f * 100.0f), c7885);
            f21858 = c0282M859;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static InterfaceC7887 m13275(float f) {
        float f2;
        InterfaceC7887 c7885;
        float[] fArr = f21859;
        if (f < 1.03f) {
            return null;
        }
        int i = (int) (f * 100.0f);
        InterfaceC7887 interfaceC7887 = (InterfaceC7887) f21858.m858(i);
        if (interfaceC7887 != null) {
            return interfaceC7887;
        }
        C0282 c0282 = f21858;
        int iM13083 = AbstractC7767.m13083(c0282.f992, c0282.f991, i);
        if (iM13083 >= 0) {
            return (InterfaceC7887) f21858.m856(iM13083);
        }
        int i2 = -(iM13083 + 1);
        int i3 = i2 - 1;
        if (i2 >= f21858.f991) {
            C7885 c78852 = new C7885(new float[]{1.0f}, new float[]{f});
            m13274(f, c78852);
            return c78852;
        }
        if (i3 < 0) {
            c7885 = new C7885(fArr, fArr);
            f2 = 1.0f;
        } else {
            f2 = f21858.f992[i3] / 100.0f;
            c7885 = (InterfaceC7887) f21858.m856(i3);
        }
        float f3 = f21858.f992[i2] / 100.0f;
        float fMax = (Math.max(0.0f, Math.min(1.0f, f2 == f3 ? 0.0f : (f - f2) / (f3 - f2))) * 1.0f) + 0.0f;
        InterfaceC7887 interfaceC78872 = (InterfaceC7887) f21858.m856(i2);
        float[] fArr2 = new float[9];
        for (int i4 = 0; i4 < 9; i4++) {
            float f4 = fArr[i4];
            float fMo13272 = c7885.mo13272(f4);
            fArr2[i4] = ((interfaceC78872.mo13272(f4) - fMo13272) * fMax) + fMo13272;
        }
        C7885 c78853 = new C7885(fArr, fArr2);
        m13274(f, c78853);
        return c78853;
    }
}
