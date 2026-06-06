package p015;

import java.io.EOFException;
import java.util.Iterator;
import java.util.List;
import kotlin.text.Regex;
import okio.ByteString;
import p005.C6098;
import p005.InterfaceC6117;
import p253.AbstractC8186;

/* JADX INFO: renamed from: 飘花落叶言世兰楪子苏哲.飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6212 extends AbstractC6203 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public static final C6214 f17057;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public static final byte[] f17058;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public static final C6214 f17059;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public static final byte[] f17060;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public static final byte[] f17061;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public long f17062;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final C6214 f17063;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final List f17064;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final ByteString f17065;

    static {
        Regex regex = C6214.f17097;
        f17057 = AbstractC8186.m13678("multipart/mixed");
        AbstractC8186.m13678("multipart/alternative");
        AbstractC8186.m13678("multipart/digest");
        AbstractC8186.m13678("multipart/parallel");
        f17059 = AbstractC8186.m13678("multipart/form-data");
        f17058 = new byte[]{58, 32};
        f17060 = new byte[]{13, 10};
        f17061 = new byte[]{45, 45};
    }

    public C6212(ByteString byteString, C6214 c6214, List list) {
        byteString.getClass();
        c6214.getClass();
        list.getClass();
        this.f17065 = byteString;
        this.f17064 = list;
        Regex regex = C6214.f17097;
        this.f17063 = AbstractC8186.m13678(c6214 + "; boundary=" + byteString.utf8());
        this.f17062 = -1L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final long m11657(InterfaceC6117 interfaceC6117, boolean z) throws EOFException {
        C6098 c6098;
        InterfaceC6117 c60982;
        if (z) {
            c60982 = new C6098();
            c6098 = c60982;
        } else {
            c6098 = 0;
            c60982 = interfaceC6117;
        }
        List list = this.f17064;
        int size = list.size();
        long j = 0;
        int i = 0;
        while (true) {
            ByteString byteString = this.f17065;
            byte[] bArr = f17061;
            byte[] bArr2 = f17060;
            if (i >= size) {
                c60982.getClass();
                c60982.write(bArr);
                c60982.mo11464(byteString);
                c60982.write(bArr);
                c60982.write(bArr2);
                if (!z) {
                    return j;
                }
                c6098.getClass();
                long j2 = j + c6098.f16656;
                c6098.m11481();
                return j2;
            }
            C6215 c6215 = (C6215) list.get(i);
            C6221 c6221 = c6215.f17102;
            AbstractC6203 abstractC6203 = c6215.f17101;
            c60982.getClass();
            c60982.write(bArr);
            c60982.mo11464(byteString);
            c60982.write(bArr2);
            int size2 = c6221.size();
            for (int i2 = 0; i2 < size2; i2++) {
                c60982.mo11477(c6221.m11679(i2)).write(f17058).mo11477(c6221.m11681(i2)).write(bArr2);
            }
            C6214 c6214Mo11095 = abstractC6203.mo11095();
            if (c6214Mo11095 != null) {
                c60982.mo11477("Content-Type: ").mo11477(c6214Mo11095.f17100).write(bArr2);
            }
            long jMo11096 = abstractC6203.mo11096();
            if (jMo11096 == -1 && z) {
                c6098.getClass();
                c6098.m11481();
                return -1L;
            }
            c60982.write(bArr2);
            if (z) {
                j += jMo11096;
            } else {
                abstractC6203.mo11094(c60982);
            }
            c60982.write(bArr2);
            i++;
        }
    }

    @Override // p015.AbstractC6203
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final void mo11094(InterfaceC6117 interfaceC6117) throws EOFException {
        m11657(interfaceC6117, false);
    }

    @Override // p015.AbstractC6203
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    public final boolean mo11652() {
        List list = this.f17064;
        if (list != null && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((C6215) it.next()).f17101.mo11652()) {
                return true;
            }
        }
        return false;
    }

    @Override // p015.AbstractC6203
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final C6214 mo11095() {
        return this.f17063;
    }

    @Override // p015.AbstractC6203
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final long mo11096() throws EOFException {
        long j = this.f17062;
        if (j != -1) {
            return j;
        }
        long jM11657 = m11657(null, true);
        this.f17062 = jM11657;
        return jM11657;
    }
}
