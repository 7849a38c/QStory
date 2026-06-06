package p271;

import androidx.collection.C0276;
import com.google.gson.AbstractC3250;
import com.google.gson.JsonSyntaxException;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import p175.AbstractC7734;
import p259.C8240;
import p259.C8241;
import p269.AbstractC8264;

/* JADX INFO: renamed from: 飘花落叶言楪哲子苏世兰.飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8310 extends AbstractC3250 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C8308 f22938;

    public AbstractC8310(C8308 c8308) {
        this.f22938 = c8308;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public abstract void mo13823(Object obj, C8241 c8241, C8309 c8309);

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲 */
    public abstract Object mo13824(Object obj);

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public abstract Object mo13825();

    @Override // com.google.gson.AbstractC3250
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final void mo7335(C8240 c8240, Object obj) throws IOException {
        if (obj == null) {
            c8240.m13760();
            return;
        }
        c8240.m13753();
        try {
            Iterator it = this.f22938.f22927.iterator();
            while (it.hasNext()) {
                ((C8309) it.next()).m13828(c8240, obj);
            }
            c8240.m13766();
        } catch (IllegalAccessException e) {
            AbstractC7734 abstractC7734 = AbstractC8264.f22883;
            C0276.m847("Unexpected IllegalAccessException occurred (Gson 2.13.1). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e);
        }
    }

    @Override // com.google.gson.AbstractC3250
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final Object mo7336(C8241 c8241) throws IOException {
        if (c8241.m13768() == JsonToken.NULL) {
            c8241.m13773();
            return null;
        }
        Object objMo13825 = mo13825();
        Map map = this.f22938.f22928;
        try {
            c8241.m13776();
            while (c8241.m13782()) {
                C8309 c8309 = (C8309) map.get(c8241.m13771());
                if (c8309 == null) {
                    c8241.m13791();
                } else {
                    mo13823(objMo13825, c8241, c8309);
                }
            }
            c8241.m13788();
            return mo13824(objMo13825);
        } catch (IllegalAccessException e) {
            AbstractC7734 abstractC7734 = AbstractC8264.f22883;
            C0276.m847("Unexpected IllegalAccessException occurred (Gson 2.13.1). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e);
            return null;
        } catch (IllegalStateException e2) {
            throw new JsonSyntaxException(e2);
        }
    }
}
