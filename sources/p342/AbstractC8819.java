package p342;

import bsh.C2632;
import com.bumptech.glide.AbstractC3056;
import java.nio.charset.StandardCharsets;

/* JADX INFO: renamed from: 飘花落叶言苏哲世子楪兰.飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC8819 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final /* synthetic */ int f24810 = 0;

    static {
        AbstractC3056.m6668(-3540416885548142259L);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static String m14463(String str, String str2) {
        int length = str.length();
        int i = length / 2;
        byte[] bArr = new byte[i];
        for (int i2 = 0; i2 < length; i2 += 2) {
            bArr[i2 / 2] = (byte) (Character.digit(str.charAt(i2 + 1), 16) + (Character.digit(str.charAt(i2), 16) << 4));
        }
        byte[] bytes = str2.getBytes(StandardCharsets.UTF_8);
        byte[] bArr2 = new byte[i];
        for (int i3 = 0; i3 < i; i3++) {
            bArr2[i3] = (byte) (bArr[i3] ^ bytes[i3 % bytes.length]);
        }
        String str3 = new String(bArr2, StandardCharsets.UTF_8);
        if (str3.startsWith(AbstractC3056.m6668(-3540416885548142259L))) {
            return str3.substring(AbstractC3056.m6668(-3540416885548142259L).length());
        }
        C2632.m5294(AbstractC3056.m6668(-3540416855483371187L).concat(str));
        return null;
    }
}
