package p291;

import com.alibaba.fastjson2.AbstractC2896;
import com.alibaba.fastjson2.JSONWriter$Feature;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Calendar;
import java.util.Date;
import java.util.function.Function;
import java.util.function.ToLongFunction;

/* JADX INFO: renamed from: 飘花落叶言楪子哲兰世苏.飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8514 extends AbstractC8507 {

    /* JADX INFO: renamed from: 飘花落叶言子苏楪哲世兰, reason: contains not printable characters */
    public final /* synthetic */ int f23646;

    /* JADX INFO: renamed from: 飘花落叶言子苏楪哲兰世, reason: contains not printable characters */
    public final Object f23647;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8514(String str, int i, long j, String str2, String str3, Field field, Method method, Function function, int i2) {
        super(str, i, j, str2, str3, Calendar.class, Calendar.class, field, method);
        this.f23646 = i2;
        switch (i2) {
            case 1:
                super(str, i, j, str2, str3, Date.class, Date.class, field, method);
                this.f23647 = function;
                break;
            default:
                this.f23647 = function;
                break;
        }
    }

    @Override // p291.AbstractC8499
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public Function mo13979() {
        switch (this.f23646) {
            case 0:
                return (Function) this.f23647;
            case 1:
                return (Function) this.f23647;
            default:
                return super.mo13979();
        }
    }

    @Override // p291.AbstractC8499
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final Object mo13974(Object obj) {
        int i = this.f23646;
        Object obj2 = this.f23647;
        switch (i) {
            case 0:
                return ((Function) obj2).apply(obj);
            case 1:
                return ((Function) obj2).apply(obj);
            default:
                return Long.valueOf(((ToLongFunction) obj2).applyAsLong(obj));
        }
    }

    @Override // p291.AbstractC8499
    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世 */
    public final void mo13977(AbstractC2896 abstractC2896, Object obj) {
        int i = this.f23646;
        Object obj2 = this.f23647;
        switch (i) {
            case 0:
                Calendar calendar = (Calendar) ((Function) obj2).apply(obj);
                if (calendar != null) {
                    m14059(abstractC2896, calendar.getTimeInMillis());
                } else {
                    abstractC2896.mo5922();
                }
                break;
            case 1:
                Date date = (Date) ((Function) obj2).apply(obj);
                if (date != null) {
                    m14059(abstractC2896, date.getTime());
                } else {
                    abstractC2896.mo5922();
                }
                break;
            default:
                m14059(abstractC2896, ((ToLongFunction) obj2).applyAsLong(obj));
                break;
        }
    }

    @Override // p291.AbstractC8499
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰 */
    public final boolean mo13978(AbstractC2896 abstractC2896, Object obj) {
        int i = this.f23646;
        long j = this.f23618;
        Object obj2 = this.f23647;
        switch (i) {
            case 0:
                Calendar calendar = (Calendar) ((Function) obj2).apply(obj);
                if (calendar != null) {
                    m14063(abstractC2896, calendar.getTimeInMillis());
                } else if (((j | abstractC2896.f9176.f9151) & JSONWriter$Feature.WriteNulls.mask) != 0) {
                    m14057(abstractC2896);
                    abstractC2896.mo5922();
                }
                break;
            case 1:
                Date date = (Date) ((Function) obj2).apply(obj);
                if (date != null) {
                    m14063(abstractC2896, date.getTime());
                } else if (((j | abstractC2896.f9176.f9151) & JSONWriter$Feature.WriteNulls.mask) != 0) {
                    m14057(abstractC2896);
                    abstractC2896.mo5922();
                }
                break;
            default:
                long jApplyAsLong = ((ToLongFunction) obj2).applyAsLong(obj);
                if (jApplyAsLong != 0) {
                    m14063(abstractC2896, jApplyAsLong);
                } else if (((j | abstractC2896.f9176.f9151) & JSONWriter$Feature.WriteNulls.mask) != 0) {
                    m14057(abstractC2896);
                    abstractC2896.mo5922();
                }
                break;
        }
        return false;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C8514(String str, int i, long j, String str2, String str3, Field field, Method method, ToLongFunction toLongFunction) {
        this.f23646 = 2;
        Class cls = Long.TYPE;
        super(str, i, j, str2, str3, cls, cls, field, method);
        this.f23647 = toLongFunction;
    }
}
