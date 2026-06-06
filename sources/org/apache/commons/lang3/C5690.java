package org.apache.commons.lang3;

/* JADX INFO: renamed from: org.apache.commons.lang3.飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C5690 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final C5690 f15623 = new C5690(false);

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final boolean f15624;

    public C5690(boolean z) {
        this.f15624 = z;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final String m10997(String str, String str2, String str3) {
        if (!AbstractC5694.m11001(str) && !AbstractC5694.m11001(str2) && str3 != null) {
            if (this.f15624) {
                str2 = str2.toLowerCase();
            }
            int i = 0;
            int iM10998 = m10998(0, str, str2);
            if (iM10998 != -1) {
                int length = str2.length();
                StringBuilder sb = new StringBuilder(str.length() + (Math.max(str3.length() - length, 0) * 16));
                int i2 = -1;
                while (iM10998 != -1) {
                    sb.append((CharSequence) str, i, iM10998);
                    sb.append(str3);
                    i = iM10998 + length;
                    i2--;
                    if (i2 == 0) {
                        break;
                    }
                    iM10998 = m10998(i, str, str2);
                }
                sb.append((CharSequence) str, i, str.length());
                return sb.toString();
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final int m10998(int i, CharSequence charSequence, String str) {
        if (charSequence == null || str == null) {
            return -1;
        }
        return charSequence instanceof String ? ((String) charSequence).indexOf(str.toString(), i) : charSequence instanceof StringBuilder ? ((StringBuilder) charSequence).indexOf(str.toString(), i) : charSequence instanceof StringBuffer ? ((StringBuffer) charSequence).indexOf(str.toString(), i) : charSequence.toString().indexOf(str.toString(), i);
    }
}
