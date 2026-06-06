package p271;

import com.google.gson.AbstractC3250;
import com.google.gson.InterfaceC3246;
import com.google.gson.JsonSyntaxException;
import com.google.gson.ToNumberPolicy;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import p259.C8240;
import p259.C8241;

/* JADX INFO: renamed from: 飘花落叶言楪哲子苏世兰.飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8314 extends AbstractC3250 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final C8316 f22942 = new C8316(new C8314(ToNumberPolicy.LAZILY_PARSED_NUMBER), 0);

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final InterfaceC3246 f22943;

    public C8314(InterfaceC3246 interfaceC3246) {
        this.f22943 = interfaceC3246;
    }

    @Override // com.google.gson.AbstractC3250
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final void mo7335(C8240 c8240, Object obj) throws IOException {
        c8240.m13749((Number) obj);
    }

    @Override // com.google.gson.AbstractC3250
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final Object mo7336(C8241 c8241) throws IOException {
        JsonToken jsonTokenM13768 = c8241.m13768();
        int i = AbstractC8313.f22941[jsonTokenM13768.ordinal()];
        if (i == 1) {
            c8241.m13773();
            return null;
        }
        if (i == 2 || i == 3) {
            return this.f22943.readNumber(c8241);
        }
        StringBuilder sb = new StringBuilder("Expecting number, got: ");
        sb.append(jsonTokenM13768);
        String strM13787 = c8241.m13787(false);
        sb.append("; at path ");
        sb.append(strM13787);
        throw new JsonSyntaxException(sb.toString());
    }
}
