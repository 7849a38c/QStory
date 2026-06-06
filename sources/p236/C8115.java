package p236;

import androidx.activity.AbstractC0053;
import java.util.Locale;
import kotlin.text.AbstractC5138;

/* JADX INFO: renamed from: 飘花落叶言楪兰世哲子苏.飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C8115 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final String f22416;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String f22417;

    public C8115(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.f22417 = str;
        this.f22416 = str2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C8115)) {
            return false;
        }
        C8115 c8115 = (C8115) obj;
        return AbstractC5138.m10130(c8115.f22417, this.f22417) && AbstractC5138.m10130(c8115.f22416, this.f22416);
    }

    public final int hashCode() {
        Locale locale = Locale.ROOT;
        String lowerCase = this.f22417.toLowerCase(locale);
        lowerCase.getClass();
        int iHashCode = lowerCase.hashCode();
        String lowerCase2 = this.f22416.toLowerCase(locale);
        lowerCase2.getClass();
        return lowerCase2.hashCode() + (iHashCode * 31) + iHashCode;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HeaderValueParam(name=");
        sb.append(this.f22417);
        sb.append(", value=");
        return AbstractC0053.m146(sb, this.f22416, ", escapeValue=false)");
    }
}
