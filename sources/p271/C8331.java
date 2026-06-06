package p271;

import com.google.gson.AbstractC3250;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import p259.C8240;
import p259.C8241;

/* JADX INFO: renamed from: 飘花落叶言楪哲子苏世兰.飘花落叶言子苏楪哲世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public class C8331 extends AbstractC3250 {
    @Override // com.google.gson.AbstractC3250
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final void mo7335(C8240 c8240, Object obj) throws IOException {
        Boolean bool = (Boolean) obj;
        if (bool == null) {
            c8240.m13760();
            return;
        }
        c8240.m13748();
        c8240.m13755();
        c8240.f22795.write(bool.booleanValue() ? "true" : "false");
    }

    @Override // com.google.gson.AbstractC3250
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final Object mo7336(C8241 c8241) throws IOException {
        JsonToken jsonTokenM13768 = c8241.m13768();
        if (jsonTokenM13768 != JsonToken.NULL) {
            return jsonTokenM13768 == JsonToken.STRING ? Boolean.valueOf(Boolean.parseBoolean(c8241.m13769())) : Boolean.valueOf(c8241.m13781());
        }
        c8241.m13773();
        return null;
    }
}
