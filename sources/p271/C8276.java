package p271;

import androidx.activity.AbstractC0053;
import com.google.gson.AbstractC3250;
import com.google.gson.JsonSyntaxException;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.util.BitSet;
import p259.C8240;
import p259.C8241;

/* JADX INFO: renamed from: 飘花落叶言楪哲子苏世兰.飘花落叶言子世兰哲苏楪, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public class C8276 extends AbstractC3250 {
    @Override // com.google.gson.AbstractC3250
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final void mo7335(C8240 c8240, Object obj) throws IOException {
        BitSet bitSet = (BitSet) obj;
        c8240.m13754();
        int length = bitSet.length();
        for (int i = 0; i < length; i++) {
            c8240.m13750(bitSet.get(i) ? 1L : 0L);
        }
        c8240.m13762();
    }

    @Override // com.google.gson.AbstractC3250
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final Object mo7336(C8241 c8241) throws IOException {
        BitSet bitSet = new BitSet();
        c8241.m13777();
        JsonToken jsonTokenM13768 = c8241.m13768();
        int i = 0;
        while (jsonTokenM13768 != JsonToken.END_ARRAY) {
            int i2 = AbstractC8327.f22990[jsonTokenM13768.ordinal()];
            boolean zM13781 = true;
            if (i2 == 1 || i2 == 2) {
                int iM13780 = c8241.m13780();
                if (iM13780 == 0) {
                    zM13781 = false;
                } else if (iM13780 != 1) {
                    StringBuilder sbM148 = AbstractC0053.m148(iM13780, "Invalid bitset value ", ", expected 0 or 1; at path ");
                    sbM148.append(c8241.m13787(true));
                    throw new JsonSyntaxException(sbM148.toString());
                }
            } else {
                if (i2 != 3) {
                    StringBuilder sb = new StringBuilder("Invalid bitset value type: ");
                    sb.append(jsonTokenM13768);
                    String strM13787 = c8241.m13787(false);
                    sb.append("; at path ");
                    sb.append(strM13787);
                    throw new JsonSyntaxException(sb.toString());
                }
                zM13781 = c8241.m13781();
            }
            if (zM13781) {
                bitSet.set(i);
            }
            i++;
            jsonTokenM13768 = c8241.m13768();
        }
        c8241.m13784();
        return bitSet;
    }
}
