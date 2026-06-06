package p271;

import com.google.gson.AbstractC3250;
import com.google.gson.JsonSyntaxException;
import java.io.IOException;
import java.util.Currency;
import p007.AbstractC6133;
import p259.C8240;
import p259.C8241;

/* JADX INFO: renamed from: 飘花落叶言楪哲子苏世兰.飘花落叶言子世兰楪哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public class C8277 extends AbstractC3250 {
    @Override // com.google.gson.AbstractC3250
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final void mo7335(C8240 c8240, Object obj) throws IOException {
        c8240.m13752(((Currency) obj).getCurrencyCode());
    }

    @Override // com.google.gson.AbstractC3250
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final Object mo7336(C8241 c8241) throws IOException {
        String strM13769 = c8241.m13769();
        try {
            return Currency.getInstance(strM13769);
        } catch (IllegalArgumentException e) {
            StringBuilder sbM11550 = AbstractC6133.m11550("Failed parsing '", strM13769, "' as Currency; at path ");
            sbM11550.append(c8241.m13787(true));
            throw new JsonSyntaxException(sbM11550.toString(), e);
        }
    }
}
