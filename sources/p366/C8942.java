package p366;

import com.bumptech.glide.AbstractC3055;
import com.google.flatbuffers.C3218;
import java.nio.ByteBuffer;
import org.luckypray.dexkit.query.enums.StringMatchType;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言苏子兰哲楪世.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C8942 extends AbstractC3055 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final boolean f25147;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public StringMatchType f25148;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String f25149;

    public C8942(String str, StringMatchType stringMatchType, boolean z) {
        str.getClass();
        stringMatchType.getClass();
        StringMatchType stringMatchType2 = StringMatchType.Contains;
        this.f25149 = str;
        this.f25148 = stringMatchType;
        this.f25147 = z;
    }

    @Override // com.bumptech.glide.AbstractC3055
    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世 */
    public final int mo6650(C3218 c3218) {
        String str = this.f25149;
        if (str == null) {
            C5880.m11230("value must be specified");
            return 0;
        }
        if (str.length() == 0) {
            StringMatchType stringMatchType = this.f25148;
            StringMatchType stringMatchType2 = StringMatchType.Equals;
            if (stringMatchType != stringMatchType2) {
                this.f25148 = stringMatchType2;
            }
        }
        int iM7315 = c3218.m7315(str);
        byte value = this.f25148.getValue();
        c3218.m7312(3);
        c3218.m7305(0, iM7315);
        boolean z = this.f25147;
        if (z) {
            c3218.m7311(1, 0);
            ByteBuffer byteBuffer = c3218.f10856;
            int i = c3218.f10855 - 1;
            c3218.f10855 = i;
            byteBuffer.put(i, z ? (byte) 1 : (byte) 0);
            c3218.m7310(2);
        }
        c3218.m7308(value, 1);
        int iM7318 = c3218.m7318();
        c3218.m7316(iM7318);
        return iM7318;
    }

    public C8942() {
        this.f25148 = StringMatchType.Contains;
    }
}
