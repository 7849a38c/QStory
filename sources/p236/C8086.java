package p236;

import androidx.activity.AbstractC0053;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.AbstractC4338;
import kotlin.collections.AbstractC4344;
import p253.AbstractC8186;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言楪兰世哲子苏.飘花落叶言子世哲楪苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8086 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static final LinkedHashMap f22319;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static final C8086 f22320;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final int f22321;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String f22322;

    static {
        C8086 c8086 = new C8086("http", 80);
        f22320 = c8086;
        List listM13658 = AbstractC8186.m13658(c8086, new C8086("https", 443), new C8086("ws", 80), new C8086("wss", 443), new C8086("socks", 1080));
        int iM8779 = AbstractC4338.m8779(AbstractC4344.m8832(listM13658, 10));
        if (iM8779 < 16) {
            iM8779 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iM8779);
        for (Object obj : listM13658) {
            linkedHashMap.put(((C8086) obj).f22322, obj);
        }
        f22319 = linkedHashMap;
    }

    public C8086(String str, int i) {
        this.f22322 = str;
        this.f22321 = i;
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            if (Character.toLowerCase(cCharAt) != cCharAt) {
                C5880.m11230("All characters should be lower case");
                throw null;
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8086)) {
            return false;
        }
        C8086 c8086 = (C8086) obj;
        return this.f22322.equals(c8086.f22322) && this.f22321 == c8086.f22321;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f22321) + (this.f22322.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("URLProtocol(name=");
        sb.append(this.f22322);
        sb.append(", defaultPort=");
        return AbstractC0053.m154(sb, this.f22321, ')');
    }
}
