package p297;

import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: renamed from: 飘花落叶言楪子苏兰世哲.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8597 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public int f24030;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final String[] f24031;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final String f24032;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String f24033;

    public C8597(String str, String str2, Class[] clsArr) {
        this.f24033 = str;
        this.f24032 = str2;
        this.f24031 = new String[clsArr.length];
        for (int i = 0; i < clsArr.length; i++) {
            this.f24031[i] = clsArr[i].getName();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C8597.class != obj.getClass()) {
            return false;
        }
        C8597 c8597 = (C8597) obj;
        return this.f24033.equals(c8597.f24033) && Objects.equals(this.f24032, c8597.f24032) && Arrays.equals(this.f24031, c8597.f24031);
    }

    public final int hashCode() {
        if (this.f24030 == 0) {
            this.f24030 = (Objects.hash(this.f24033, this.f24032) * 31) + Arrays.hashCode(this.f24031);
        }
        return this.f24030;
    }

    public C8597(String str, String str2, String[] strArr) {
        this.f24033 = str;
        this.f24032 = str2;
        this.f24031 = strArr;
    }
}
