package p398;

import com.google.gson.AbstractC3250;
import com.google.gson.C3252;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import kotlin.text.Regex;
import okio.ByteString;
import p005.C6098;
import p005.C6099;
import p015.AbstractC6203;
import p015.C6193;
import p015.C6214;
import p253.AbstractC8186;
import p259.C8240;
import retrofit2.InterfaceC5788;

/* JADX INFO: renamed from: 飘花落叶言苏楪子兰哲世.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C9148 implements InterfaceC5788 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public static final C6214 f25547;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final AbstractC3250 f25548;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final C3252 f25549;

    static {
        Regex regex = C6214.f17097;
        f25547 = AbstractC8186.m13678("application/json; charset=UTF-8");
    }

    public C9148(C3252 c3252, AbstractC3250 abstractC3250) {
        this.f25549 = c3252;
        this.f25548 = abstractC3250;
    }

    @Override // retrofit2.InterfaceC5788
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    public final Object mo4149(Object obj) throws IOException {
        C6098 c6098 = new C6098();
        C8240 c8240M7352 = this.f25549.m7352(new OutputStreamWriter(new C6099(c6098), StandardCharsets.UTF_8));
        this.f25548.mo7335(c8240M7352, obj);
        c8240M7352.close();
        ByteString byteStringMo11487 = c6098.mo11487(c6098.f16656);
        int i = AbstractC6203.f17027;
        byteStringMo11487.getClass();
        return new C6193(f25547, byteStringMo11487);
    }
}
