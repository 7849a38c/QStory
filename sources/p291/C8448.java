package p291;

import com.alibaba.fastjson2.AbstractC2896;
import com.alibaba.fastjson2.InterfaceC2911;
import com.alibaba.fastjson2.JSONWriter$Feature;
import com.alibaba.fastjson2.util.AbstractC2859;
import java.lang.reflect.Type;

/* JADX INFO: renamed from: 飘花落叶言楪子哲兰世苏.飘花落叶言子兰世楪哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8448 extends AbstractC8456 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final C8448 f23377 = new C8448();

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static final byte[] f23376 = InterfaceC2911.m6297("[Long");

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static final long f23375 = AbstractC2859.m5729("[Long");

    @Override // p291.InterfaceC8528
    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲 */
    public final void mo5633(AbstractC2896 abstractC2896, Object obj, Object obj2, Type type, long j) {
        if (obj == null) {
            abstractC2896.mo5922();
            return;
        }
        if (abstractC2896.m6014(obj, type)) {
            abstractC2896.mo5998(f23375, f23376);
        }
        boolean z = (JSONWriter$Feature.WriteNonStringValueAsString.mask & j) != 0;
        Long[] lArr = (Long[]) obj;
        abstractC2896.mo5995(lArr.length);
        for (Long l : lArr) {
            if (l == null) {
                abstractC2896.mo5922();
            } else {
                long jLongValue = l.longValue();
                if (z) {
                    abstractC2896.mo5977(jLongValue);
                } else {
                    abstractC2896.mo5918(jLongValue);
                }
            }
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
        boolean z = (JSONWriter$Feature.WriteNonStringValueAsString.mask & j) != 0;
        Long[] lArr = (Long[]) obj;
        abstractC2896.mo5954();
        for (int i = 0; i < lArr.length; i++) {
            if (i != 0) {
                abstractC2896.mo5937();
            }
            Long l = lArr[i];
            if (l == null) {
                abstractC2896.mo5922();
            } else {
                long jLongValue = l.longValue();
                if (z) {
                    abstractC2896.mo5977(jLongValue);
                } else {
                    abstractC2896.mo5918(jLongValue);
                }
            }
        }
        abstractC2896.mo5950();
    }
}
