package p056;

import androidx.activity.AbstractC0053;
import androidx.window.area.C2558;
import io.modelcontextprotocol.kotlin.sdk.CreateMessageRequest$IncludeContext;
import io.modelcontextprotocol.kotlin.sdk.Method$Defined;
import java.util.List;
import kotlin.AbstractC5186;
import kotlin.InterfaceC5183;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.AbstractC4394;
import p007.AbstractC6133;
import p087.AbstractC7140;
import p088.C7148;
import p089.InterfaceC7177;

/* JADX INFO: renamed from: 飘花落叶言世子楪兰苏哲.飘花落叶言子世哲楪兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C6615 implements InterfaceC6836 {
    public static final C6625 Companion = new C6625();

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public static final InterfaceC5183[] f18000;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final List f18001;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final int f18002;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final Double f18003;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final CreateMessageRequest$IncludeContext f18004;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final String f18005;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final List f18006;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final C6806 f18007;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final C7148 f18008;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final C7148 f18009;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public final InterfaceC6812 f18010;

    static {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        f18000 = new InterfaceC5183[]{AbstractC5186.m10211(lazyThreadSafetyMode, new C2558(29)), null, AbstractC5186.m10211(lazyThreadSafetyMode, new C6627(0)), null, null, AbstractC5186.m10211(lazyThreadSafetyMode, new C6627(1)), null, null, null, null};
    }

    public C6615(int i, List list, String str, CreateMessageRequest$IncludeContext createMessageRequest$IncludeContext, Double d, int i2, List list2, C7148 c7148, C6806 c6806, C7148 c71482, InterfaceC6812 interfaceC6812) {
        if (191 != (i & 191)) {
            AbstractC7140.m12394(i, 191, C6626.f18020.getDescriptor());
            throw null;
        }
        this.f18006 = list;
        this.f18005 = str;
        this.f18004 = createMessageRequest$IncludeContext;
        this.f18003 = d;
        this.f18002 = i2;
        this.f18001 = list2;
        if ((i & 64) == 0) {
            this.f18008 = AbstractC6598.f17980;
        } else {
            this.f18008 = c7148;
        }
        this.f18007 = c6806;
        if ((i & 256) == 0) {
            this.f18009 = AbstractC6598.f17980;
        } else {
            this.f18009 = c71482;
        }
        if ((i & 512) == 0) {
            this.f18010 = Method$Defined.SamplingCreateMessage;
        } else {
            this.f18010 = interfaceC6812;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6615)) {
            return false;
        }
        C6615 c6615 = (C6615) obj;
        return AbstractC4394.m8917(this.f18006, c6615.f18006) && AbstractC4394.m8917(this.f18005, c6615.f18005) && this.f18004 == c6615.f18004 && AbstractC4394.m8917(this.f18003, c6615.f18003) && this.f18002 == c6615.f18002 && AbstractC4394.m8917(this.f18001, c6615.f18001) && AbstractC4394.m8917(this.f18008, c6615.f18008) && AbstractC4394.m8917(this.f18007, c6615.f18007) && AbstractC4394.m8917(this.f18009, c6615.f18009);
    }

    @Override // p056.InterfaceC6836
    public final InterfaceC6812 getMethod() {
        return this.f18010;
    }

    public final int hashCode() {
        int iHashCode = this.f18006.hashCode() * 31;
        String str = this.f18005;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        CreateMessageRequest$IncludeContext createMessageRequest$IncludeContext = this.f18004;
        int iHashCode3 = (iHashCode2 + (createMessageRequest$IncludeContext == null ? 0 : createMessageRequest$IncludeContext.hashCode())) * 31;
        Double d = this.f18003;
        int iM143 = AbstractC0053.m143(this.f18002, (iHashCode3 + (d == null ? 0 : d.hashCode())) * 31, 31);
        List list = this.f18001;
        int iM11538 = AbstractC6133.m11538(this.f18008.f19120, (iM143 + (list == null ? 0 : list.hashCode())) * 31, 31);
        C6806 c6806 = this.f18007;
        return this.f18009.f19120.hashCode() + ((iM11538 + (c6806 != null ? c6806.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CreateMessageRequest(messages=");
        sb.append(this.f18006);
        sb.append(", systemPrompt=");
        sb.append(this.f18005);
        sb.append(", includeContext=");
        sb.append(this.f18004);
        sb.append(", temperature=");
        sb.append(this.f18003);
        sb.append(", maxTokens=");
        sb.append(this.f18002);
        sb.append(", stopSequences=");
        sb.append(this.f18001);
        sb.append(", metadata=");
        sb.append(this.f18008);
        sb.append(", modelPreferences=");
        sb.append(this.f18007);
        sb.append(", _meta=");
        return AbstractC6133.m11552(sb, this.f18009, ')');
    }
}
