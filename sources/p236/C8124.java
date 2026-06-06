package p236;

import androidx.activity.AbstractC0053;
import io.ktor.http.CookieEncoding;
import java.util.Map;
import kotlin.collections.AbstractC4338;
import kotlin.jvm.internal.AbstractC4394;
import p007.AbstractC6133;
import p087.AbstractC7140;
import p087.C7073;
import p087.C7105;
import p087.C7131;
import p089.InterfaceC7177;
import p089.InterfaceC7180;
import p243.C8142;
import p316.C8672;

/* JADX INFO: renamed from: 飘花落叶言楪兰世哲子苏.飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC7177
public final class C8124 {
    public static final C8123 Companion = new C8123();

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public static final InterfaceC7180[] f22430;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final String f22431;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final C8142 f22432;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final Integer f22433;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final CookieEncoding f22434;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final String f22435;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String f22436;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final boolean f22437;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final String f22438;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final boolean f22439;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public final Map f22440;

    static {
        CookieEncoding[] cookieEncodingArrValues = CookieEncoding.values();
        cookieEncodingArrValues.getClass();
        C7105 c7105 = new C7105("io.ktor.http.CookieEncoding", cookieEncodingArrValues);
        C7131 c7131 = C7131.f19093;
        f22430 = new InterfaceC7180[]{null, null, c7105, null, null, null, null, null, null, new C7073(c7131, C8672.m14353(c7131), 1)};
    }

    public /* synthetic */ C8124(int i, String str, String str2, CookieEncoding cookieEncoding, Integer num, C8142 c8142, String str3, String str4, boolean z, boolean z2, Map map) {
        if (3 != (i & 3)) {
            AbstractC7140.m12394(i, 3, C8119.f22423.getDescriptor());
            throw null;
        }
        this.f22436 = str;
        this.f22435 = str2;
        if ((i & 4) == 0) {
            this.f22434 = CookieEncoding.URI_ENCODING;
        } else {
            this.f22434 = cookieEncoding;
        }
        if ((i & 8) == 0) {
            this.f22433 = null;
        } else {
            this.f22433 = num;
        }
        if ((i & 16) == 0) {
            this.f22432 = null;
        } else {
            this.f22432 = c8142;
        }
        if ((i & 32) == 0) {
            this.f22431 = null;
        } else {
            this.f22431 = str3;
        }
        if ((i & 64) == 0) {
            this.f22438 = null;
        } else {
            this.f22438 = str4;
        }
        if ((i & 128) == 0) {
            this.f22437 = false;
        } else {
            this.f22437 = z;
        }
        if ((i & 256) == 0) {
            this.f22439 = false;
        } else {
            this.f22439 = z2;
        }
        if ((i & 512) == 0) {
            this.f22440 = AbstractC4338.m8781();
        } else {
            this.f22440 = map;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8124)) {
            return false;
        }
        C8124 c8124 = (C8124) obj;
        return AbstractC4394.m8917(this.f22436, c8124.f22436) && AbstractC4394.m8917(this.f22435, c8124.f22435) && this.f22434 == c8124.f22434 && AbstractC4394.m8917(this.f22433, c8124.f22433) && AbstractC4394.m8917(this.f22432, c8124.f22432) && AbstractC4394.m8917(this.f22431, c8124.f22431) && AbstractC4394.m8917(this.f22438, c8124.f22438) && this.f22437 == c8124.f22437 && this.f22439 == c8124.f22439 && AbstractC4394.m8917(this.f22440, c8124.f22440);
    }

    public final int hashCode() {
        int iHashCode = (this.f22434.hashCode() + AbstractC6133.m11539(this.f22436.hashCode() * 31, 31, this.f22435)) * 31;
        Integer num = this.f22433;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        C8142 c8142 = this.f22432;
        int iHashCode3 = (iHashCode2 + (c8142 == null ? 0 : c8142.hashCode())) * 31;
        String str = this.f22431;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f22438;
        return this.f22440.hashCode() + AbstractC0053.m140(AbstractC0053.m140((iHashCode4 + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.f22437), 31, this.f22439);
    }

    public final String toString() {
        return "Cookie(name=" + this.f22436 + ", value=" + this.f22435 + ", encoding=" + this.f22434 + ", maxAge=" + this.f22433 + ", expires=" + this.f22432 + ", domain=" + this.f22431 + ", path=" + this.f22438 + ", secure=" + this.f22437 + ", httpOnly=" + this.f22439 + ", extensions=" + this.f22440 + ')';
    }
}
