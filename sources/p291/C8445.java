package p291;

import com.alibaba.fastjson2.JSONException;
import java.lang.reflect.InvocationTargetException;
import p251.C8173;

/* JADX INFO: renamed from: 飘花落叶言楪子哲兰世苏.飘花落叶言子世苏楪哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8445 extends AbstractC8438 {
    @Override // p291.AbstractC8499
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final Object mo13974(Object obj) {
        String str = this.f23625;
        try {
            return this.f23610.invoke(obj, null);
        } catch (IllegalAccessException e) {
            e = e;
            C8173.m13645("invoke getter method error, ", str, e);
            return null;
        } catch (IllegalArgumentException e2) {
            e = e2;
            C8173.m13645("invoke getter method error, ", str, e);
            return null;
        } catch (InvocationTargetException e3) {
            e = e3;
            Throwable cause = e.getCause();
            String str2 = "invoke getter method error, " + str;
            if (cause != null) {
                e = cause;
            }
            throw new JSONException(str2, e);
        }
    }
}
