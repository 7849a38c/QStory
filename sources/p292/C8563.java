package p292;

import androidx.activity.AbstractC0053;
import com.bumptech.glide.AbstractC3065;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import p007.AbstractC6133;
import p251.C8173;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言楪子哲兰苏世.飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8563 {

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public static final short[] f23891 = new short[0];

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final C8565 f23892;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final C8565 f23893;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final C8565 f23894;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public int f23895;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C8551 f23896;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public ByteBuffer f23897;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final C8565 f23898;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final C8565 f23899;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final C8565 f23900;

    public C8563(File file) throws IOException {
        this.f23896 = new C8551();
        this.f23895 = 0;
        this.f23894 = new C8565(this, 3);
        this.f23893 = new C8565(this, 4);
        this.f23892 = new C8565(this, 5);
        this.f23899 = new C8565(this, 2);
        this.f23898 = new C8565(this, 0);
        this.f23900 = new C8565(this, 1);
        String name = file.getName();
        if (!name.endsWith(".zip") && !name.endsWith(".jar") && !name.endsWith(".apk")) {
            if (!file.getName().endsWith(".dex")) {
                C8173.m13640(file, "unknown output extension: ");
                throw null;
            }
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                m14113(fileInputStream);
                fileInputStream.close();
                return;
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        ZipFile zipFile = new ZipFile(file);
        ZipEntry entry = zipFile.getEntry("classes.dex");
        if (entry == null) {
            C8173.m13640(file, "Expected classes.dex in ");
            throw null;
        }
        InputStream inputStream = zipFile.getInputStream(entry);
        try {
            m14113(inputStream);
            inputStream.close();
            zipFile.close();
        } catch (Throwable th3) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
            }
            throw th3;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static void m14109(int i, int i2) {
        if (i < 0 || i >= i2) {
            C8173.m13642(AbstractC6133.m11559(i, i2, "index:", ", length="));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x00c8, code lost:
    
        r0[r1] = new p292.C8560(r2, r9, r14);
        r1 = r1 + 1;
     */
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p292.C8564 m14110(p292.C8547 r21) {
        /*
            Method dump skipped, instruction units count: 247
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p292.C8563.m14110(飘花落叶言楪子哲兰苏世.飘花落叶言子楪世哲兰苏):飘花落叶言楪子哲兰苏世.飘花落叶言子楪苏哲世兰");
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final C8546 m14111(C8545 c8545) {
        int i = c8545.f23806;
        if (i == 0) {
            C5880.m11230("offset == 0");
            return null;
        }
        C8562 c8562M14112 = m14112(i);
        int iM6852 = AbstractC3065.m6852(c8562M14112);
        int iM68522 = AbstractC3065.m6852(c8562M14112);
        int iM68523 = AbstractC3065.m6852(c8562M14112);
        int iM68524 = AbstractC3065.m6852(c8562M14112);
        C8548[] c8548Arr = new C8548[iM6852];
        int iM68525 = 0;
        for (int i2 = 0; i2 < iM6852; i2++) {
            iM68525 += AbstractC3065.m6852(c8562M14112);
            c8548Arr[i2] = new C8548(iM68525, AbstractC3065.m6852(c8562M14112));
        }
        C8548[] c8548Arr2 = new C8548[iM68522];
        int iM68526 = 0;
        for (int i3 = 0; i3 < iM68522; i3++) {
            iM68526 += AbstractC3065.m6852(c8562M14112);
            c8548Arr2[i3] = new C8548(iM68526, AbstractC3065.m6852(c8562M14112));
        }
        return new C8546(c8548Arr, c8548Arr2, c8562M14112.m14103(iM68523), c8562M14112.m14103(iM68524));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final C8562 m14112(int i) {
        if (i < 0 || i >= this.f23897.capacity()) {
            C8173.m13646(AbstractC0053.m148(i, "position=", " length="), this.f23897.capacity());
            return null;
        }
        ByteBuffer byteBufferDuplicate = this.f23897.duplicate();
        byteBufferDuplicate.order(ByteOrder.LITTLE_ENDIAN);
        return new C8562(this, "section", byteBufferDuplicate);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final void m14113(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[8192];
        while (true) {
            int i = inputStream.read(bArr);
            if (i == -1) {
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(byteArrayOutputStream.toByteArray());
                this.f23897 = byteBufferWrap;
                byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
                this.f23896.m14088(this);
                return;
            }
            byteArrayOutputStream.write(bArr, 0, i);
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C8562 m14114(int i, String str) {
        if ((i & 3) != 0) {
            C5880.m11233("Not four byte aligned!");
            return null;
        }
        int i2 = this.f23895 + i;
        ByteBuffer byteBufferDuplicate = this.f23897.duplicate();
        byteBufferDuplicate.order(ByteOrder.LITTLE_ENDIAN);
        C8562 c8562 = new C8562(this, str, byteBufferDuplicate);
        this.f23895 = i2;
        return c8562;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final void m14115(OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[8192];
        ByteBuffer byteBufferDuplicate = this.f23897.duplicate();
        while (byteBufferDuplicate.hasRemaining()) {
            int iMin = Math.min(8192, byteBufferDuplicate.remaining());
            byteBufferDuplicate.get(bArr, 0, iMin);
            outputStream.write(bArr, 0, iMin);
        }
    }

    public C8563(int i) {
        this.f23896 = new C8551();
        this.f23895 = 0;
        this.f23894 = new C8565(this, 3);
        this.f23893 = new C8565(this, 4);
        this.f23892 = new C8565(this, 5);
        this.f23899 = new C8565(this, 2);
        this.f23898 = new C8565(this, 0);
        this.f23900 = new C8565(this, 1);
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[i]);
        this.f23897 = byteBufferWrap;
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
    }

    public C8563(byte[] bArr) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        C8551 c8551 = new C8551();
        this.f23896 = c8551;
        this.f23895 = 0;
        this.f23894 = new C8565(this, 3);
        this.f23893 = new C8565(this, 4);
        this.f23892 = new C8565(this, 5);
        this.f23899 = new C8565(this, 2);
        this.f23898 = new C8565(this, 0);
        this.f23900 = new C8565(this, 1);
        this.f23897 = byteBufferWrap;
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        c8551.m14088(this);
    }
}
