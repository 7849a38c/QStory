package p291;

import com.alibaba.fastjson2.AbstractC2896;
import com.alibaba.fastjson2.JSONWriter$Feature;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.time.OffsetDateTime;
import java.util.function.Function;

/* JADX INFO: renamed from: 飘花落叶言楪子哲兰世苏.飘花落叶言子苏楪哲兰世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8541 extends AbstractC8423 {

    /* JADX INFO: renamed from: 飘花落叶言子苏楪兰哲世, reason: contains not printable characters */
    public final Function f23782;

    public C8541(int i, long j, Class cls, String str, String str2, String str3, Field field, Method method, Type type, Function function) {
        super(str, i, j, str2, str3, type, cls, field, method);
        this.f23782 = function;
    }

    @Override // p291.AbstractC8499
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final Function mo13979() {
        return this.f23782;
    }

    @Override // p291.AbstractC8499
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final Object mo13974(Object obj) {
        return this.f23782.apply(obj);
    }

    @Override // p291.AbstractC8423, p291.C8426, p291.AbstractC8499
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰 */
    public final boolean mo13978(AbstractC2896 abstractC2896, Object obj) {
        OffsetDateTime offsetDateTime = (OffsetDateTime) this.f23782.apply(obj);
        if (offsetDateTime == null) {
            if (((this.f23618 | abstractC2896.f9176.f9151) & JSONWriter$Feature.WriteNulls.mask) == 0) {
                return false;
            }
            m14057(abstractC2896);
            abstractC2896.mo5922();
            return true;
        }
        m14057(abstractC2896);
        if (this.f23331 == null) {
            this.f23331 = mo13973(abstractC2896, OffsetDateTime.class);
        }
        if (this.f23331 != C8466.f23431) {
            this.f23331.mo5634(abstractC2896, offsetDateTime, this.f23625, this.f23330, this.f23618);
            return true;
        }
        abstractC2896.mo5924(offsetDateTime);
        return true;
    }
}
