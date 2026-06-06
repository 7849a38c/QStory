package p288;

import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言楪子兰苏哲世.飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8414 extends ByteArrayOutputStream {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final /* synthetic */ C8413 f23295;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C8414(C8413 c8413, int i) {
        super(i);
        this.f23295 = c8413;
    }

    @Override // java.io.ByteArrayOutputStream
    public final String toString() {
        int i = ((ByteArrayOutputStream) this).count;
        if (i > 0) {
            int i2 = i - 1;
            if (((ByteArrayOutputStream) this).buf[i2] == 13) {
                i = i2;
            }
        }
        try {
            return new String(((ByteArrayOutputStream) this).buf, 0, i, this.f23295.f23292.name());
        } catch (UnsupportedEncodingException e) {
            C5880.m11224(e);
            return null;
        }
    }
}
