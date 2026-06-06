package p292;

import com.android.dex.DexException;
import com.bumptech.glide.AbstractC3064;
import com.bumptech.glide.AbstractC3065;
import java.io.UTFDataFormatException;
import java.nio.ByteBuffer;
import p007.AbstractC6133;
import p284.InterfaceC8381;
import p284.InterfaceC8382;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言楪子哲兰苏世.飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8562 implements InterfaceC8382, InterfaceC8381 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final /* synthetic */ C8563 f23887;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final int f23888;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final ByteBuffer f23889;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String f23890;

    public C8562(C8563 c8563, String str, ByteBuffer byteBuffer) {
        this.f23887 = c8563;
        this.f23890 = str;
        this.f23889 = byteBuffer;
        this.f23888 = byteBuffer.position();
    }

    @Override // p284.InterfaceC8382
    public final byte readByte() {
        return this.f23889.get();
    }

    public final void write(byte[] bArr) {
        this.f23889.put(bArr);
    }

    @Override // p284.InterfaceC8381
    public final void writeByte(int i) {
        this.f23889.put((byte) i);
    }

    public final void writeInt(int i) {
        this.f23889.putInt(i);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final int m14099() {
        return this.f23889.position() - this.f23888;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final int m14100() {
        return this.f23889.getShort() & 65535;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final C8553 m14101() {
        short[] sArr;
        ByteBuffer byteBuffer = this.f23889;
        int i = byteBuffer.getInt();
        if (i == 0) {
            sArr = C8563.f23891;
        } else {
            short[] sArr2 = new short[i];
            for (int i2 = 0; i2 < i; i2++) {
                sArr2[i2] = byteBuffer.getShort();
            }
            sArr = sArr2;
        }
        return new C8553(this.f23887, sArr);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final String m14102() {
        ByteBuffer byteBuffer = this.f23889;
        int i = byteBuffer.getInt();
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        try {
            try {
                int iM6852 = AbstractC3065.m6852(this);
                String strM6772 = AbstractC3064.m6772(this, new char[iM6852]);
                if (strM6772.length() == iM6852) {
                    return strM6772;
                }
                throw new DexException("Declared length " + iM6852 + " doesn't match decoded length of " + strM6772.length());
            } catch (UTFDataFormatException e) {
                throw new DexException(e);
            }
        } finally {
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C8547[] m14103(int i) {
        C8547[] c8547Arr = new C8547[i];
        int iM6852 = 0;
        for (int i2 = 0; i2 < i; i2++) {
            iM6852 += AbstractC3065.m6852(this);
            c8547Arr[i2] = new C8547(iM6852, AbstractC3065.m6852(this), AbstractC3065.m6852(this));
        }
        return c8547Arr;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final void m14104() {
        if ((this.f23889.position() & 3) == 0) {
            return;
        }
        C5880.m11233("Not four byte aligned!");
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final void m14105(int i) {
        try {
            AbstractC3065.m6827(this, i);
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new DexException("Section limit " + this.f23889.limit() + " exceeded by " + this.f23890);
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final void m14106(short s) {
        this.f23889.putShort(s);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final void m14107(int i) {
        try {
            AbstractC3065.m6829(this, i);
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new DexException("Section limit " + this.f23889.limit() + " exceeded by " + this.f23890);
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public final void m14108(int i) {
        short s = (short) i;
        if (i == (65535 & s)) {
            m14106(s);
        } else {
            C5880.m11230(AbstractC6133.m11556(i, "Expected an unsigned short: "));
        }
    }
}
