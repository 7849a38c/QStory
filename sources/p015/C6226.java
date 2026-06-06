package p015;

import androidx.activity.AbstractC0053;
import java.text.DateFormat;
import java.util.Date;
import java.util.regex.Pattern;
import kotlin.jvm.internal.AbstractC4394;
import net.bytebuddy.jar.asm.signature.SignatureVisitor;
import p007.AbstractC6133;
import p021.AbstractC6252;

/* JADX INFO: renamed from: 飘花落叶言世兰楪子苏哲.飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6226 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final boolean f17165;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final String f17166;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final String f17167;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final long f17168;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final String f17169;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String f17170;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final boolean f17171;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final boolean f17172;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final boolean f17173;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public final String f17174;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public static final Pattern f17163 = Pattern.compile("(\\d{2,4})[^\\d]*");

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public static final Pattern f17164 = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    public static final Pattern f17162 = Pattern.compile("(\\d{1,2})[^\\d]*");

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
    public static final Pattern f17161 = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");

    public C6226(String str, String str2, long j, String str3, String str4, boolean z, boolean z2, boolean z3, boolean z4, String str5) {
        this.f17170 = str;
        this.f17169 = str2;
        this.f17168 = j;
        this.f17167 = str3;
        this.f17166 = str4;
        this.f17165 = z;
        this.f17172 = z2;
        this.f17171 = z3;
        this.f17173 = z4;
        this.f17174 = str5;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C6226)) {
            return false;
        }
        C6226 c6226 = (C6226) obj;
        return c6226.f17170.equals(this.f17170) && c6226.f17169.equals(this.f17169) && c6226.f17168 == this.f17168 && c6226.f17167.equals(this.f17167) && c6226.f17166.equals(this.f17166) && c6226.f17165 == this.f17165 && c6226.f17172 == this.f17172 && c6226.f17171 == this.f17171 && c6226.f17173 == this.f17173 && AbstractC4394.m8917(c6226.f17174, this.f17174);
    }

    public final int hashCode() {
        int iM140 = AbstractC0053.m140(AbstractC0053.m140(AbstractC0053.m140(AbstractC0053.m140(AbstractC6133.m11539(AbstractC6133.m11539(AbstractC0053.m141(AbstractC6133.m11539(AbstractC6133.m11539(527, 31, this.f17170), 31, this.f17169), 31, this.f17168), 31, this.f17167), 31, this.f17166), 31, this.f17165), 31, this.f17172), 31, this.f17171), 31, this.f17173);
        String str = this.f17174;
        return iM140 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f17170);
        sb.append(SignatureVisitor.INSTANCEOF);
        sb.append(this.f17169);
        if (this.f17171) {
            long j = this.f17168;
            if (j == Long.MIN_VALUE) {
                sb.append("; max-age=0");
            } else {
                sb.append("; expires=");
                String str = ((DateFormat) AbstractC6252.f17224.get()).format(new Date(j));
                str.getClass();
                sb.append(str);
            }
        }
        if (!this.f17173) {
            sb.append("; domain=");
            sb.append(this.f17167);
        }
        sb.append("; path=");
        sb.append(this.f17166);
        if (this.f17165) {
            sb.append("; secure");
        }
        if (this.f17172) {
            sb.append("; httponly");
        }
        String str2 = this.f17174;
        if (str2 != null) {
            sb.append("; samesite=");
            sb.append(str2);
        }
        return sb.toString();
    }
}
