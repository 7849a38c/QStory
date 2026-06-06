package p291;

import com.alibaba.fastjson2.AbstractC2896;
import com.alibaba.fastjson2.InterfaceC2911;
import com.alibaba.fastjson2.util.AbstractC2859;
import java.lang.reflect.Type;
import java.text.DecimalFormat;
import java.util.function.Function;

/* JADX INFO: renamed from: 飘花落叶言楪子哲兰世苏.飘花落叶言子兰楪苏世哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8462 extends AbstractC8456 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final Function f23426;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final DecimalFormat f23427;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static final C8462 f23425 = new C8462((Function) null);

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public static final byte[] f23424 = InterfaceC2911.m6297("[F");

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public static final long f23423 = AbstractC2859.m5729("[F");

    public C8462(DecimalFormat decimalFormat) {
        this.f23427 = decimalFormat;
        this.f23426 = null;
    }

    @Override // p291.InterfaceC8528
    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲 */
    public final void mo5633(AbstractC2896 abstractC2896, Object obj, Object obj2, Type type, long j) {
        if (abstractC2896.m6014(obj, type)) {
            abstractC2896.mo5998(f23423, f23424);
        }
        Function function = this.f23426;
        abstractC2896.mo5941((function == null || obj == null) ? (float[]) obj : (float[]) function.apply(obj));
    }

    @Override // p291.InterfaceC8528
    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰 */
    public final void mo5634(AbstractC2896 abstractC2896, Object obj, Object obj2, Type type, long j) {
        Function function = this.f23426;
        float[] fArr = (function == null || obj == null) ? (float[]) obj : (float[]) function.apply(obj);
        DecimalFormat decimalFormat = this.f23427;
        if (decimalFormat == null) {
            abstractC2896.mo5941(fArr);
            return;
        }
        if (abstractC2896.f9169) {
            abstractC2896.mo5941(fArr);
            return;
        }
        if (fArr == null) {
            abstractC2896.mo5922();
            return;
        }
        abstractC2896.mo5954();
        for (int i = 0; i < fArr.length; i++) {
            if (i != 0) {
                abstractC2896.mo5937();
            }
            abstractC2896.mo5964(decimalFormat.format(fArr[i]));
        }
        abstractC2896.mo5950();
    }

    public C8462(Function function) {
        this.f23426 = function;
        this.f23427 = null;
    }
}
