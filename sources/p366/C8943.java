package p366;

import org.luckypray.dexkit.query.enums.NumberEncodeValueType;
import org.luckypray.dexkit.query.matchers.C5703;
import org.luckypray.dexkit.query.matchers.C5704;
import org.luckypray.dexkit.query.matchers.C5705;
import org.luckypray.dexkit.query.matchers.C5706;
import org.luckypray.dexkit.query.matchers.C5711;
import org.luckypray.dexkit.query.matchers.C5712;
import p364.InterfaceC8939;

/* JADX INFO: renamed from: 飘花落叶言苏子兰哲楪世.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C8943 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public /* synthetic */ NumberEncodeValueType f25150;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public /* synthetic */ InterfaceC8939 f25151;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final void m14538(Number number) {
        number.getClass();
        if (number instanceof Byte) {
            this.f25151 = new C5706(number.byteValue());
            this.f25150 = NumberEncodeValueType.ByteValue;
            return;
        }
        if (number instanceof Short) {
            this.f25151 = new C5711(number.shortValue());
            this.f25150 = NumberEncodeValueType.ShortValue;
            return;
        }
        if (number instanceof Integer) {
            this.f25151 = new C5703(number.intValue());
            this.f25150 = NumberEncodeValueType.IntValue;
            return;
        }
        if (number instanceof Long) {
            this.f25151 = new C5712(number.longValue());
            this.f25150 = NumberEncodeValueType.LongValue;
        } else if (number instanceof Float) {
            this.f25151 = new C5704(number.floatValue());
            this.f25150 = NumberEncodeValueType.FloatValue;
        } else if (number instanceof Double) {
            this.f25151 = new C5705(number.doubleValue());
            this.f25150 = NumberEncodeValueType.DoubleValue;
        }
    }
}
