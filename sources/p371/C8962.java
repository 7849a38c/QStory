package p371;

import java.io.IOException;
import java.io.StringWriter;
import java.util.Locale;

/* JADX INFO: renamed from: 飘花落叶言苏子哲兰世楪.飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C8962 extends AbstractC8964 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final /* synthetic */ int f25192;

    @Override // p371.AbstractC8964
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final boolean mo14544(int i, StringWriter stringWriter) throws IOException {
        switch (this.f25192) {
            case 0:
                if (i < 32 || i > 127) {
                    if (i > 65535) {
                        char[] chars = Character.toChars(i);
                        StringBuilder sb = new StringBuilder("\\u");
                        String hexString = Integer.toHexString(chars[0]);
                        Locale locale = Locale.ENGLISH;
                        sb.append(hexString.toUpperCase(locale));
                        sb.append("\\u");
                        sb.append(Integer.toHexString(chars[1]).toUpperCase(locale));
                        stringWriter.write(sb.toString());
                    } else {
                        stringWriter.write("\\u");
                        char[] cArr = AbstractC8965.f25203;
                        stringWriter.write(cArr[(i >> 12) & 15]);
                        stringWriter.write(cArr[(i >> 8) & 15]);
                        stringWriter.write(cArr[(i >> 4) & 15]);
                        stringWriter.write(cArr[i & 15]);
                    }
                }
                break;
            default:
                if (i >= 55296 && i <= 57343) {
                    break;
                }
                break;
        }
        return true;
    }
}
