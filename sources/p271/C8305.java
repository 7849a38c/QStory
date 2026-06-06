package p271;

import com.google.gson.AbstractC3250;
import com.google.gson.C3252;
import com.google.gson.InterfaceC3246;
import com.google.gson.ToNumberPolicy;
import com.google.gson.internal.LinkedTreeMap;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p251.C8173;
import p259.C8240;
import p259.C8241;
import p260.C8242;

/* JADX INFO: renamed from: 飘花落叶言楪哲子苏世兰.飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8305 extends AbstractC3250 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static final C8316 f22921 = new C8316(ToNumberPolicy.DOUBLE, 1);

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final InterfaceC3246 f22922;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C3252 f22923;

    public C8305(C3252 c3252, InterfaceC3246 interfaceC3246) {
        this.f22923 = c3252;
        this.f22922 = interfaceC3246;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public static Serializable m13826(C8241 c8241, JsonToken jsonToken) throws IOException {
        int i = AbstractC8306.f22924[jsonToken.ordinal()];
        if (i == 1) {
            c8241.m13777();
            return new ArrayList();
        }
        if (i != 2) {
            return null;
        }
        c8241.m13776();
        return new LinkedTreeMap();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final Serializable m13827(C8241 c8241, JsonToken jsonToken) {
        int i = AbstractC8306.f22924[jsonToken.ordinal()];
        if (i == 3) {
            return c8241.m13769();
        }
        if (i == 4) {
            return this.f22922.readNumber(c8241);
        }
        if (i == 5) {
            return Boolean.valueOf(c8241.m13781());
        }
        if (i == 6) {
            c8241.m13773();
            return null;
        }
        C8173.m13643(jsonToken, "Unexpected token: ");
        return null;
    }

    @Override // com.google.gson.AbstractC3250
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final void mo7335(C8240 c8240, Object obj) throws IOException {
        if (obj == null) {
            c8240.m13760();
            return;
        }
        Class<?> cls = obj.getClass();
        C3252 c3252 = this.f22923;
        c3252.getClass();
        AbstractC3250 abstractC3250M7353 = c3252.m7353(new C8242(cls));
        if (!(abstractC3250M7353 instanceof C8305)) {
            abstractC3250M7353.mo7335(c8240, obj);
        } else {
            c8240.m13753();
            c8240.m13766();
        }
    }

    @Override // com.google.gson.AbstractC3250
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final Object mo7336(C8241 c8241) throws IOException {
        JsonToken jsonTokenM13768 = c8241.m13768();
        Object objM13826 = m13826(c8241, jsonTokenM13768);
        if (objM13826 == null) {
            return m13827(c8241, jsonTokenM13768);
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        while (true) {
            if (c8241.m13782()) {
                String strM13771 = objM13826 instanceof Map ? c8241.m13771() : null;
                JsonToken jsonTokenM137682 = c8241.m13768();
                Serializable serializableM13826 = m13826(c8241, jsonTokenM137682);
                boolean z = serializableM13826 != null;
                if (serializableM13826 == null) {
                    serializableM13826 = m13827(c8241, jsonTokenM137682);
                }
                if (objM13826 instanceof List) {
                    ((List) objM13826).add(serializableM13826);
                } else {
                    ((Map) objM13826).put(strM13771, serializableM13826);
                }
                if (z) {
                    arrayDeque.addLast(objM13826);
                    objM13826 = serializableM13826;
                }
            } else {
                if (objM13826 instanceof List) {
                    c8241.m13784();
                } else {
                    c8241.m13788();
                }
                if (arrayDeque.isEmpty()) {
                    return objM13826;
                }
                objM13826 = arrayDeque.removeLast();
            }
        }
    }
}
