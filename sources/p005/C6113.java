package p005;

import java.io.IOException;
import java.nio.ByteBuffer;
import okio.ByteString;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言世兰哲苏楪子.飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6113 implements InterfaceC6117 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final C6098 f16695;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public boolean f16696;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final InterfaceC6109 f16697;

    public C6113(InterfaceC6109 interfaceC6109) {
        interfaceC6109.getClass();
        this.f16697 = interfaceC6109;
        this.f16695 = new C6098();
    }

    @Override // p005.InterfaceC6109, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        InterfaceC6109 interfaceC6109 = this.f16697;
        if (this.f16696) {
            return;
        }
        try {
            C6098 c6098 = this.f16695;
            long j = c6098.f16656;
            if (j > 0) {
                interfaceC6109.mo10876(c6098, j);
            }
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            interfaceC6109.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        this.f16696 = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // p005.InterfaceC6117, p005.InterfaceC6109, java.io.Flushable
    public final void flush() {
        if (this.f16696) {
            C5880.m11233("closed");
            return;
        }
        C6098 c6098 = this.f16695;
        long j = c6098.f16656;
        InterfaceC6109 interfaceC6109 = this.f16697;
        if (j > 0) {
            interfaceC6109.mo10876(c6098, j);
        }
        interfaceC6109.flush();
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.f16696;
    }

    public final String toString() {
        return "buffer(" + this.f16697 + ')';
    }

    @Override // p005.InterfaceC6117
    public final InterfaceC6117 write(byte[] bArr) {
        bArr.getClass();
        if (this.f16696) {
            C5880.m11233("closed");
            return null;
        }
        this.f16695.write(bArr, 0, bArr.length);
        m11515();
        return this;
    }

    @Override // p005.InterfaceC6117
    public final InterfaceC6117 writeByte(int i) {
        if (this.f16696) {
            C5880.m11233("closed");
            return null;
        }
        this.f16695.m11474(i);
        m11515();
        return this;
    }

    @Override // p005.InterfaceC6117
    public final InterfaceC6117 writeInt(int i) {
        if (this.f16696) {
            C5880.m11233("closed");
            return null;
        }
        this.f16695.m11463(i);
        m11515();
        return this;
    }

    @Override // p005.InterfaceC6117
    public final InterfaceC6117 writeShort(int i) {
        if (this.f16696) {
            C5880.m11233("closed");
            return null;
        }
        this.f16695.m11465(i);
        m11515();
        return this;
    }

    @Override // p005.InterfaceC6117
    /* JADX INFO: renamed from: 飘花落叶言子世兰苏哲楪 */
    public final InterfaceC6117 mo11464(ByteString byteString) {
        byteString.getClass();
        if (this.f16696) {
            C5880.m11233("closed");
            return null;
        }
        this.f16695.m11476(byteString);
        m11515();
        return this;
    }

    @Override // p005.InterfaceC6117
    /* JADX INFO: renamed from: 飘花落叶言子世楪兰苏哲 */
    public final InterfaceC6117 mo11470(byte[] bArr, int i) {
        if (this.f16696) {
            C5880.m11233("closed");
            return null;
        }
        this.f16695.write(bArr, 0, i);
        m11515();
        return this;
    }

    @Override // p005.InterfaceC6109
    /* JADX INFO: renamed from: 飘花落叶言子世楪苏兰哲 */
    public final void mo10876(C6098 c6098, long j) {
        c6098.getClass();
        if (this.f16696) {
            C5880.m11233("closed");
        } else {
            this.f16695.mo10876(c6098, j);
            m11515();
        }
    }

    @Override // p005.InterfaceC6117
    /* JADX INFO: renamed from: 飘花落叶言子世苏楪兰哲 */
    public final InterfaceC6117 mo11477(String str) {
        str.getClass();
        if (this.f16696) {
            C5880.m11233("closed");
            return null;
        }
        this.f16695.m11498(str);
        m11515();
        return this;
    }

    @Override // p005.InterfaceC6109
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final C6096 mo10877() {
        return this.f16697.mo10877();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final InterfaceC6117 m11515() {
        if (this.f16696) {
            C5880.m11233("closed");
            return null;
        }
        C6098 c6098 = this.f16695;
        long jM11478 = c6098.m11478();
        if (jM11478 > 0) {
            this.f16697.mo10876(c6098, jM11478);
        }
        return this;
    }

    @Override // p005.InterfaceC6117
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final C6098 mo11482() {
        return this.f16695;
    }

    @Override // p005.InterfaceC6117
    /* JADX INFO: renamed from: 飘花落叶言子苏楪世兰哲 */
    public final long mo11495(InterfaceC6107 interfaceC6107) throws IOException {
        long j = 0;
        while (true) {
            long jMo10875 = ((C6114) interfaceC6107).mo10875(this.f16695, 8192L);
            if (jMo10875 == -1) {
                return j;
            }
            j += jMo10875;
            m11515();
        }
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        if (!this.f16696) {
            int iWrite = this.f16695.write(byteBuffer);
            m11515();
            return iWrite;
        }
        C5880.m11233("closed");
        return 0;
    }
}
