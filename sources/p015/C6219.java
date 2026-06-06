package p015;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.List;
import kotlin.text.AbstractC5143;
import kotlin.text.Regex;
import p004.AbstractC6095;
import p017.AbstractC6230;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言世兰楪子苏哲.飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6219 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final ArrayList f17117;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final int f17118;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final String f17119;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final String f17120;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final String f17121;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String f17122;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final String f17123;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final List f17124;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final String f17125;

    public C6219(String str, String str2, String str3, String str4, int i, ArrayList arrayList, ArrayList arrayList2, String str5, String str6) {
        this.f17122 = str;
        this.f17121 = str2;
        this.f17120 = str3;
        this.f17119 = str4;
        this.f17118 = i;
        this.f17117 = arrayList;
        this.f17124 = arrayList2;
        this.f17123 = str5;
        this.f17125 = str6;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C6219) && ((C6219) obj).f17125.equals(this.f17125);
    }

    public final int hashCode() {
        return this.f17125.hashCode();
    }

    public final String toString() {
        return this.f17125;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final C6218 m11668() {
        C6218 c6218 = new C6218(0);
        ArrayList arrayList = (ArrayList) c6218.f17114;
        String str = this.f17122;
        c6218.f17111 = str;
        c6218.f17110 = m11669();
        c6218.f17109 = m11673();
        c6218.f17108 = this.f17119;
        str.getClass();
        int i = str.equals("http") ? 80 : str.equals("https") ? 443 : -1;
        int i2 = this.f17118;
        c6218.f17112 = i2 != i ? i2 : -1;
        arrayList.clear();
        arrayList.addAll(m11671());
        String strM11670 = m11670();
        String strSubstring = null;
        c6218.f17116 = strM11670 != null ? C6218.m11660(AbstractC6095.m11455(0, 0, strM11670, " \"'<>#", 83)) : null;
        if (this.f17123 != null) {
            String str2 = this.f17125;
            strSubstring = str2.substring(AbstractC5143.m10151(str2, '#', 0, 6) + 1);
        }
        c6218.f17115 = strSubstring;
        return c6218;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final String m11669() {
        if (this.f17121.length() == 0) {
            return "";
        }
        int length = this.f17122.length() + 3;
        String str = this.f17125;
        return str.substring(length, AbstractC6230.m11689(length, str.length(), str, ":@"));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final String m11670() {
        if (this.f17124 == null) {
            return null;
        }
        String str = this.f17125;
        int iM10151 = AbstractC5143.m10151(str, '?', 0, 6) + 1;
        return str.substring(iM10151, AbstractC6230.m11688(str, '#', iM10151, str.length()));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final ArrayList m11671() {
        int length = this.f17122.length() + 3;
        String str = this.f17125;
        int iM10151 = AbstractC5143.m10151(str, '/', length, 4);
        int iM11689 = AbstractC6230.m11689(iM10151, str.length(), str, "?#");
        ArrayList arrayList = new ArrayList();
        while (iM10151 < iM11689) {
            int i = iM10151 + 1;
            int iM11688 = AbstractC6230.m11688(str, '/', i, iM11689);
            arrayList.add(str.substring(i, iM11688));
            iM10151 = iM11688;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final String m11672() {
        int length = this.f17122.length() + 3;
        String str = this.f17125;
        int iM10151 = AbstractC5143.m10151(str, '/', length, 4);
        return str.substring(iM10151, AbstractC6230.m11689(iM10151, str.length(), str, "?#"));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String m11673() {
        if (this.f17120.length() == 0) {
            return "";
        }
        int length = this.f17122.length() + 3;
        String str = this.f17125;
        return str.substring(AbstractC5143.m10151(str, ':', length, 4) + 1, AbstractC5143.m10151(str, '@', 0, 6));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final URI m11674() {
        C6218 c6218M11668 = m11668();
        ArrayList arrayList = (ArrayList) c6218M11668.f17114;
        String str = (String) c6218M11668.f17108;
        c6218M11668.f17108 = str != null ? new Regex("[\"<>^`{|}]").replace(str, "") : null;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            arrayList.set(i, AbstractC6095.m11455(0, 0, (String) arrayList.get(i), "[]", 99));
        }
        ArrayList arrayList2 = (ArrayList) c6218M11668.f17116;
        if (arrayList2 != null) {
            int size2 = arrayList2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                String str2 = (String) arrayList2.get(i2);
                arrayList2.set(i2, str2 != null ? AbstractC6095.m11455(0, 0, str2, "\\^`{|}", 67) : null);
            }
        }
        String str3 = (String) c6218M11668.f17115;
        c6218M11668.f17115 = str3 != null ? AbstractC6095.m11455(0, 0, str3, " \"#<>\\^`{|}", 35) : null;
        String string = c6218M11668.toString();
        try {
            return new URI(string);
        } catch (URISyntaxException e) {
            try {
                URI uriCreate = URI.create(new Regex("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]").replace(string, ""));
                uriCreate.getClass();
                return uriCreate;
            } catch (Exception unused) {
                C5880.m11235(e);
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final String m11675() {
        C6218 c6218;
        try {
            c6218 = new C6218(0);
            c6218.m11667(this, "/...");
        } catch (IllegalArgumentException unused) {
            c6218 = null;
        }
        c6218.getClass();
        c6218.f17110 = AbstractC6095.m11455(0, 0, "", " \"':;<=>@[]^`{}|/\\?#", 123);
        c6218.f17109 = AbstractC6095.m11455(0, 0, "", " \"':;<=>@[]^`{}|/\\?#", 123);
        return c6218.m11664().f17125;
    }
}
