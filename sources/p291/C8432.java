package p291;

import com.alibaba.fastjson2.AbstractC2896;
import com.alibaba.fastjson2.JSONWriter$Feature;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.time.LocalDate;
import java.util.function.Function;

/* JADX INFO: renamed from: 飘花落叶言楪子哲兰世苏.飘花落叶言子世哲苏兰楪, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8432 extends AbstractC8423 {

    /* JADX INFO: renamed from: 飘花落叶言子苏楪兰哲世, reason: contains not printable characters */
    public final Function f23343;

    public C8432(int i, long j, Class cls, String str, String str2, String str3, Field field, Method method, Type type, Function function) {
        super(str, i, j, str2, str3, type, cls, field, method);
        this.f23343 = function;
    }

    @Override // p291.AbstractC8499
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final Function mo13979() {
        return this.f23343;
    }

    @Override // p291.AbstractC8499
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final Object mo13974(Object obj) {
        return this.f23343.apply(obj);
    }

    @Override // p291.AbstractC8423, p291.C8426, p291.AbstractC8499
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰 */
    public final boolean mo13978(AbstractC2896 abstractC2896, Object obj) {
        LocalDate localDate = (LocalDate) this.f23343.apply(obj);
        if (localDate == null) {
            if (((this.f23618 | abstractC2896.f9176.f9151) & JSONWriter$Feature.WriteNulls.mask) == 0) {
                return false;
            }
            m14057(abstractC2896);
            abstractC2896.mo5922();
            return true;
        }
        m14057(abstractC2896);
        if (this.f23331 == null) {
            this.f23331 = mo13973(abstractC2896, LocalDate.class);
        }
        if (this.f23331 != C8469.f23454) {
            this.f23331.mo5634(abstractC2896, localDate, this.f23625, this.f23330, this.f23618);
            return true;
        }
        abstractC2896.mo5916(localDate);
        return true;
    }
}
