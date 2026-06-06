package p377;

import java.io.File;
import java.io.RandomAccessFile;
import java.util.Objects;

/* JADX INFO: renamed from: 飘花落叶言苏子楪兰哲世.飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C8983 extends RandomAccessFile {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final File f25235;

    public C8983(String str, String str2) {
        super(str, str2);
        this.f25235 = str != null ? new File(str) : null;
    }

    public final String toString() {
        return Objects.toString(this.f25235);
    }

    public C8983(File file, String str) {
        super(file, str);
        this.f25235 = file;
    }
}
