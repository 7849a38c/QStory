package p271;

import com.google.gson.AbstractC3250;
import com.google.gson.JsonSyntaxException;
import com.google.gson.internal.AbstractC3220;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.math.BigDecimal;
import p007.AbstractC6133;
import p259.C8240;
import p259.C8241;

/* JADX INFO: renamed from: 飘花落叶言楪哲子苏世兰.飘花落叶言子世苏哲兰楪, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public class C8295 extends AbstractC3250 {
    @Override // com.google.gson.AbstractC3250
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final void mo7335(C8240 c8240, Object obj) throws IOException {
        c8240.m13749((BigDecimal) obj);
    }

    @Override // com.google.gson.AbstractC3250
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final Object mo7336(C8241 c8241) throws IOException {
        if (c8241.m13768() == JsonToken.NULL) {
            c8241.m13773();
            return null;
        }
        String strM13769 = c8241.m13769();
        try {
            return AbstractC3220.m7331(strM13769);
        } catch (NumberFormatException e) {
            StringBuilder sbM11550 = AbstractC6133.m11550("Failed parsing '", strM13769, "' as BigDecimal; at path ");
            sbM11550.append(c8241.m13787(true));
            throw new JsonSyntaxException(sbM11550.toString(), e);
        }
    }
}
