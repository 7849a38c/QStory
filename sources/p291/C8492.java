package p291;

import com.alibaba.fastjson2.AbstractC2896;
import com.alibaba.fastjson2.InterfaceC2911;
import com.alibaba.fastjson2.JSONWriter$Feature;
import java.lang.reflect.Type;
import java.math.BigDecimal;

/* JADX INFO: renamed from: 飘花落叶言楪子哲兰世苏.飘花落叶言子哲苏楪世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8492 extends AbstractC8456 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final C8492 f23572 = new C8492();

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static final byte[] f23571 = InterfaceC2911.m6297("[BigDecimal");

    @Override // p291.InterfaceC8528
    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲 */
    public final void mo5633(AbstractC2896 abstractC2896, Object obj, Object obj2, Type type, long j) {
        if (obj == null) {
            abstractC2896.mo5922();
            return;
        }
        if (abstractC2896.m6014(obj, type)) {
            abstractC2896.mo5998(-2138534155605614069L, f23571);
        }
        BigDecimal[] bigDecimalArr = (BigDecimal[]) obj;
        abstractC2896.mo5995(bigDecimalArr.length);
        for (BigDecimal bigDecimal : bigDecimalArr) {
            abstractC2896.mo5945(bigDecimal, 0L, null);
        }
    }

    @Override // p291.InterfaceC8528
    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰 */
    public final void mo5634(AbstractC2896 abstractC2896, Object obj, Object obj2, Type type, long j) {
        if (obj == null) {
            if (!abstractC2896.m6029(JSONWriter$Feature.NullAsDefaultValue.mask | JSONWriter$Feature.WriteNullListAsEmpty.mask)) {
                abstractC2896.mo5922();
                return;
            } else {
                abstractC2896.mo5954();
                abstractC2896.mo5950();
                return;
            }
        }
        BigDecimal[] bigDecimalArr = (BigDecimal[]) obj;
        abstractC2896.mo5954();
        for (int i = 0; i < bigDecimalArr.length; i++) {
            if (i != 0) {
                abstractC2896.mo5937();
            }
            abstractC2896.mo5945(bigDecimalArr[i], 0L, null);
        }
        abstractC2896.mo5950();
    }
}
