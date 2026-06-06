package p271;

import androidx.activity.AbstractC0053;
import com.google.gson.AbstractC3250;
import com.google.gson.JsonSyntaxException;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import p259.C8240;
import p259.C8241;

/* JADX INFO: renamed from: 飘花落叶言楪哲子苏世兰.飘花落叶言子苏楪兰哲世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public class C8330 extends AbstractC3250 {
    @Override // com.google.gson.AbstractC3250
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final void mo7335(C8240 c8240, Object obj) throws IOException {
        if (((Number) obj) == null) {
            c8240.m13760();
        } else {
            c8240.m13750(r4.shortValue());
        }
    }

    @Override // com.google.gson.AbstractC3250
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final Object mo7336(C8241 c8241) throws IOException {
        if (c8241.m13768() == JsonToken.NULL) {
            c8241.m13773();
            return null;
        }
        try {
            int iM13780 = c8241.m13780();
            if (iM13780 <= 65535 && iM13780 >= -32768) {
                return Short.valueOf((short) iM13780);
            }
            StringBuilder sbM148 = AbstractC0053.m148(iM13780, "Lossy conversion from ", " to short; at path ");
            sbM148.append(c8241.m13787(true));
            throw new JsonSyntaxException(sbM148.toString());
        } catch (NumberFormatException e) {
            throw new JsonSyntaxException(e);
        }
    }
}
