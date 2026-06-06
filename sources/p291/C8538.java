package p291;

import com.alibaba.fastjson2.AbstractC2896;
import com.alibaba.fastjson2.JSONWriter$Feature;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.function.Function;

/* JADX INFO: renamed from: 飘花落叶言楪子哲兰世苏.飘花落叶言子苏楪兰世哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8538 extends AbstractC8499 {

    /* JADX INFO: renamed from: 飘花落叶言子世兰楪哲苏, reason: contains not printable characters */
    public final boolean f23777;

    /* JADX INFO: renamed from: 飘花落叶言子世兰楪苏哲, reason: contains not printable characters */
    public final Function f23778;

    /* JADX INFO: renamed from: 飘花落叶言子世兰苏哲楪, reason: contains not printable characters */
    public final boolean f23779;

    /* JADX INFO: renamed from: 飘花落叶言子世兰苏楪哲, reason: contains not printable characters */
    public final boolean f23780;

    public C8538(String str, int i, long j, String str2, String str3, Field field, Method method, Function function) {
        super(str, i, j, str2, null, str3, String.class, String.class, field, method);
        this.f23778 = function;
        this.f23777 = "symbol".equals(str2);
        this.f23780 = "trim".equals(str2);
        this.f23779 = (1125899906842624L & j) != 0;
    }

    @Override // p291.AbstractC8499
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final Function mo13979() {
        return this.f23778;
    }

    @Override // p291.AbstractC8499
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final Object mo13974(Object obj) {
        return this.f23778.apply(obj);
    }

    @Override // p291.AbstractC8499
    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世 */
    public final void mo13977(AbstractC2896 abstractC2896, Object obj) {
        String strTrim = (String) this.f23778.apply(obj);
        if (this.f23780 && strTrim != null) {
            strTrim = strTrim.trim();
        }
        if (this.f23777 && abstractC2896.f9169) {
            abstractC2896.mo6002(strTrim);
        } else if (this.f23779) {
            abstractC2896.mo5964(strTrim);
        } else {
            abstractC2896.mo5972(strTrim);
        }
    }

    @Override // p291.AbstractC8499
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰 */
    public final boolean mo13978(AbstractC2896 abstractC2896, Object obj) {
        long j = this.f23618;
        try {
            String strTrim = (String) this.f23778.apply(obj);
            long j2 = j | abstractC2896.f9176.f9151;
            if (strTrim == null) {
                if (((JSONWriter$Feature.WriteNulls.mask | JSONWriter$Feature.NullAsDefaultValue.mask | JSONWriter$Feature.WriteNullStringAsEmpty.mask) & j2) == 0) {
                    return false;
                }
            } else if (this.f23780) {
                strTrim = strTrim.trim();
            }
            if (strTrim != null && strTrim.isEmpty() && (JSONWriter$Feature.IgnoreEmpty.mask & j2) != 0) {
                return false;
            }
            m14057(abstractC2896);
            if (strTrim == null) {
                if ((j2 & (JSONWriter$Feature.NullAsDefaultValue.mask | JSONWriter$Feature.WriteNullStringAsEmpty.mask)) != 0) {
                    abstractC2896.mo5972("");
                    return true;
                }
                abstractC2896.mo5922();
                return true;
            }
            if (this.f23777 && abstractC2896.f9169) {
                abstractC2896.mo6002(strTrim);
                return true;
            }
            if (this.f23779) {
                abstractC2896.mo5964(strTrim);
                return true;
            }
            abstractC2896.mo5972(strTrim);
            return true;
        } catch (RuntimeException e) {
            if ((abstractC2896.m6032(j) | JSONWriter$Feature.IgnoreNonFieldGetter.mask) != 0) {
                return false;
            }
            throw e;
        }
    }
}
