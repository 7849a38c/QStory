package p291;

import com.alibaba.fastjson2.AbstractC2896;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.function.Function;
import java.util.function.ToLongFunction;

/* JADX INFO: renamed from: 飘花落叶言楪子哲兰世苏.飘花落叶言子世楪兰哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8434 extends AbstractC8438 {

    /* JADX INFO: renamed from: 飘花落叶言子世兰苏哲楪, reason: contains not printable characters */
    public final Object f23344;

    /* JADX INFO: renamed from: 飘花落叶言子世兰苏楪哲, reason: contains not printable characters */
    public final /* synthetic */ int f23345 = 0;

    public C8434(String str, int i, long j, String str2, String str3, Field field, Method method, Function function) {
        super(str, i, j, str2, str3, Long.class, field, method);
        this.f23344 = function;
    }

    @Override // p291.AbstractC8499
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public Function mo13979() {
        switch (this.f23345) {
            case 0:
                return (Function) this.f23344;
            default:
                return super.mo13979();
        }
    }

    @Override // p291.AbstractC8499
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final Object mo13974(Object obj) {
        int i = this.f23345;
        Object obj2 = this.f23344;
        switch (i) {
            case 0:
                return ((Function) obj2).apply(obj);
            default:
                return Long.valueOf(((ToLongFunction) obj2).applyAsLong(obj));
        }
    }

    @Override // p291.AbstractC8438, p291.AbstractC8499
    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世 */
    public void mo13977(AbstractC2896 abstractC2896, Object obj) {
        switch (this.f23345) {
            case 1:
                abstractC2896.mo5918(((ToLongFunction) this.f23344).applyAsLong(obj));
                break;
            default:
                super.mo13977(abstractC2896, obj);
                break;
        }
    }

    @Override // p291.AbstractC8438, p291.AbstractC8499
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰 */
    public boolean mo13978(AbstractC2896 abstractC2896, Object obj) {
        switch (this.f23345) {
            case 1:
                try {
                    m13987(abstractC2896, ((ToLongFunction) this.f23344).applyAsLong(obj));
                    return true;
                } catch (RuntimeException e) {
                    if (abstractC2896.m6026()) {
                        return false;
                    }
                    throw e;
                }
            default:
                return super.mo13978(abstractC2896, obj);
        }
    }

    public C8434(String str, int i, long j, String str2, String str3, Field field, Method method, ToLongFunction toLongFunction) {
        super(str, i, j, str2, str3, Long.TYPE, field, method);
        this.f23344 = toLongFunction;
    }
}
