package p271;

import com.google.gson.AbstractC3250;
import com.google.gson.AbstractC3256;
import com.google.gson.C3247;
import com.google.gson.C3253;
import com.google.gson.C3254;
import com.google.gson.C3255;
import com.google.gson.internal.LazilyParsedNumber;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Map;
import p251.C8173;
import p259.C8240;
import p259.C8241;

/* JADX INFO: renamed from: 飘花落叶言楪哲子苏世兰.飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public class C8311 extends AbstractC3250 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C8311 f22939 = new C8311();

    private C8311() {
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public static void m13829(C8240 c8240, AbstractC3256 abstractC3256) throws IOException {
        if (abstractC3256 == null || (abstractC3256 instanceof C3253)) {
            c8240.m13760();
            return;
        }
        if (abstractC3256 instanceof C3247) {
            C3247 c3247 = (C3247) abstractC3256;
            Serializable serializable = c3247.f10914;
            if (serializable instanceof Number) {
                c8240.m13749(c3247.m7344());
                return;
            } else if (serializable instanceof Boolean) {
                c8240.m13751(serializable instanceof Boolean ? ((Boolean) serializable).booleanValue() : Boolean.parseBoolean(c3247.m7343()));
                return;
            } else {
                c8240.m13752(c3247.m7343());
                return;
            }
        }
        boolean z = abstractC3256 instanceof C3255;
        if (z) {
            c8240.m13754();
            if (!z) {
                C8173.m13643(abstractC3256, "Not a JSON Array: ");
                return;
            }
            Iterator it = ((C3255) abstractC3256).f10948.iterator();
            while (it.hasNext()) {
                m13829(c8240, (AbstractC3256) it.next());
            }
            c8240.m13762();
            return;
        }
        boolean z2 = abstractC3256 instanceof C3254;
        if (!z2) {
            C8173.m13636(abstractC3256.getClass(), "Couldn't write ");
            return;
        }
        c8240.m13753();
        if (!z2) {
            C8173.m13643(abstractC3256, "Not a JSON Object: ");
            return;
        }
        for (Map.Entry entry : ((C3254) abstractC3256).f10947.entrySet()) {
            c8240.m13764((String) entry.getKey());
            m13829(c8240, (AbstractC3256) entry.getValue());
        }
        c8240.m13766();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public static AbstractC3256 m13830(C8241 c8241, JsonToken jsonToken) throws IOException {
        int i = AbstractC8312.f22940[jsonToken.ordinal()];
        if (i == 1) {
            c8241.m13777();
            return new C3255();
        }
        if (i != 2) {
            return null;
        }
        c8241.m13776();
        return new C3254();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static AbstractC3256 m13831(C8241 c8241, JsonToken jsonToken) {
        int i = AbstractC8312.f22940[jsonToken.ordinal()];
        if (i == 3) {
            return new C3247(c8241.m13769());
        }
        if (i == 4) {
            return new C3247(new LazilyParsedNumber(c8241.m13769()));
        }
        if (i == 5) {
            return new C3247(Boolean.valueOf(c8241.m13781()));
        }
        if (i == 6) {
            c8241.m13773();
            return C3253.f10946;
        }
        C8173.m13643(jsonToken, "Unexpected token: ");
        return null;
    }

    @Override // com.google.gson.AbstractC3250
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final /* bridge */ /* synthetic */ void mo7335(C8240 c8240, Object obj) throws IOException {
        m13829(c8240, (AbstractC3256) obj);
    }

    @Override // com.google.gson.AbstractC3250
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final Object mo7336(C8241 c8241) throws IOException {
        JsonToken jsonTokenM13768 = c8241.m13768();
        AbstractC3256 abstractC3256M13830 = m13830(c8241, jsonTokenM13768);
        if (abstractC3256M13830 == null) {
            return m13831(c8241, jsonTokenM13768);
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        while (true) {
            if (c8241.m13782()) {
                String strM13771 = abstractC3256M13830 instanceof C3254 ? c8241.m13771() : null;
                JsonToken jsonTokenM137682 = c8241.m13768();
                AbstractC3256 abstractC3256M138302 = m13830(c8241, jsonTokenM137682);
                boolean z = abstractC3256M138302 != null;
                if (abstractC3256M138302 == null) {
                    abstractC3256M138302 = m13831(c8241, jsonTokenM137682);
                }
                if (abstractC3256M13830 instanceof C3255) {
                    ((C3255) abstractC3256M13830).f10948.add(abstractC3256M138302);
                } else {
                    ((C3254) abstractC3256M13830).f10947.put(strM13771, abstractC3256M138302);
                }
                if (z) {
                    arrayDeque.addLast(abstractC3256M13830);
                    abstractC3256M13830 = abstractC3256M138302;
                }
            } else {
                if (abstractC3256M13830 instanceof C3255) {
                    c8241.m13784();
                } else {
                    c8241.m13788();
                }
                if (arrayDeque.isEmpty()) {
                    return abstractC3256M13830;
                }
                abstractC3256M13830 = (AbstractC3256) arrayDeque.removeLast();
            }
        }
    }
}
