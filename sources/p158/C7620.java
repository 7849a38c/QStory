package p158;

import java.io.IOException;
import java.io.InputStream;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言子哲兰楪世苏.飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C7620 extends C7624 {
    public C7620(InputStream inputStream) {
        super(inputStream);
        if (inputStream.markSupported()) {
            this.f20679.mark(Integer.MAX_VALUE);
        } else {
            C5880.m11230("Cannot create SeekableByteOrderedDataInputStream with stream that does not support mark/reset");
            throw null;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final void m12816(long j) throws IOException {
        int i = this.f20678;
        if (i > j) {
            this.f20678 = 0;
            this.f20679.reset();
        } else {
            j -= (long) i;
        }
        m12824((int) j);
    }

    public C7620(byte[] bArr) {
        super(bArr);
        this.f20679.mark(Integer.MAX_VALUE);
    }
}
