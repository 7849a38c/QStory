package p015;

import androidx.compose.foundation.draganddrop.AbstractC0455;
import java.nio.charset.Charset;
import kotlin.jvm.internal.AbstractC4394;
import kotlin.text.AbstractC5138;
import kotlin.text.Regex;

/* JADX INFO: renamed from: 飘花落叶言世兰楪子苏哲.飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6214 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final String[] f17098;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final String f17099;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String f17100;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static final Regex f17097 = new Regex("([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)");

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public static final Regex f17096 = new Regex(";\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?");

    public C6214(String str, String str2, String str3, String[] strArr) {
        str.getClass();
        strArr.getClass();
        this.f17100 = str;
        this.f17099 = str2;
        this.f17098 = strArr;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static Charset m11658(C6214 c6214) {
        String str;
        String[] strArr = c6214.f17098;
        int i = 0;
        int iM1155 = AbstractC0455.m1155(0, strArr.length - 1, 2);
        if (iM1155 < 0) {
            str = null;
            break;
        }
        while (!AbstractC5138.m10130(strArr[i], "charset")) {
            if (i == iM1155) {
                str = null;
                break;
            }
            i += 2;
        }
        str = strArr[i + 1];
        if (str == null) {
            return null;
        }
        try {
            return Charset.forName(str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C6214) && AbstractC4394.m8917(((C6214) obj).f17100, this.f17100);
    }

    public final int hashCode() {
        return this.f17100.hashCode();
    }

    public final String toString() {
        return this.f17100;
    }
}
