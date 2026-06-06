package p022;

import com.android.dx.io.Opcodes;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.collections.AbstractC4346;
import okhttp3.internal.http2.ErrorCode;
import p005.C6098;
import p005.C6113;
import p005.InterfaceC6117;
import p007.AbstractC6133;
import p017.AbstractC6230;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言世兰苏楪子哲.飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6269 implements Closeable {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public static final Logger f17280 = Logger.getLogger(AbstractC6280.class.getName());

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public final C6262 f17281;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public boolean f17282;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final C6098 f17283;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public int f17284;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final InterfaceC6117 f17285;

    public C6269(C6113 c6113) {
        c6113.getClass();
        this.f17285 = c6113;
        C6098 c6098 = new C6098();
        this.f17283 = c6098;
        this.f17284 = 16384;
        this.f17281 = new C6262(c6098);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this) {
            this.f17282 = true;
            this.f17285.close();
        }
    }

    public final void flush() {
        synchronized (this) {
            if (this.f17282) {
                throw new IOException("closed");
            }
            this.f17285.flush();
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final void m11760(int i, int i2, int i3, int i4) {
        if (i3 != 8) {
            Level level = Level.FINE;
            Logger logger = f17280;
            if (logger.isLoggable(level)) {
                logger.fine(AbstractC6280.m11793(false, i, i2, i3, i4));
            }
        }
        if (i2 > this.f17284) {
            throw new IllegalArgumentException(("FRAME_SIZE_ERROR length > " + this.f17284 + ": " + i2).toString());
        }
        if ((Integer.MIN_VALUE & i) != 0) {
            C5880.m11232(AbstractC6133.m11556(i, "reserved bit set: "));
            return;
        }
        byte[] bArr = AbstractC6230.f17180;
        InterfaceC6117 interfaceC6117 = this.f17285;
        interfaceC6117.getClass();
        interfaceC6117.writeByte((i2 >>> 16) & Opcodes.CONST_METHOD_TYPE);
        interfaceC6117.writeByte((i2 >>> 8) & Opcodes.CONST_METHOD_TYPE);
        interfaceC6117.writeByte(i2 & Opcodes.CONST_METHOD_TYPE);
        interfaceC6117.writeByte(i3 & Opcodes.CONST_METHOD_TYPE);
        interfaceC6117.writeByte(i4 & Opcodes.CONST_METHOD_TYPE);
        interfaceC6117.writeInt(i & Integer.MAX_VALUE);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final void m11761(boolean z, int i, C6098 c6098, int i2) {
        synchronized (this) {
            if (this.f17282) {
                throw new IOException("closed");
            }
            m11760(i, i2, 0, z ? 1 : 0);
            if (i2 > 0) {
                InterfaceC6117 interfaceC6117 = this.f17285;
                c6098.getClass();
                interfaceC6117.mo10876(c6098, i2);
            }
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final void m11762(C6259 c6259) {
        c6259.getClass();
        synchronized (this) {
            try {
                if (this.f17282) {
                    throw new IOException("closed");
                }
                int i = this.f17284;
                int i2 = c6259.f17241;
                if ((i2 & 32) != 0) {
                    i = c6259.f17240[5];
                }
                this.f17284 = i;
                if (((i2 & 2) != 0 ? c6259.f17240[1] : -1) != -1) {
                    C6262 c6262 = this.f17281;
                    int i3 = (i2 & 2) != 0 ? c6259.f17240[1] : -1;
                    c6262.getClass();
                    int iMin = Math.min(i3, 16384);
                    int i4 = c6262.f17247;
                    if (i4 != iMin) {
                        if (iMin < i4) {
                            c6262.f17249 = Math.min(c6262.f17249, iMin);
                        }
                        c6262.f17248 = true;
                        c6262.f17247 = iMin;
                        int i5 = c6262.f17251;
                        if (iMin < i5) {
                            if (iMin == 0) {
                                C6264[] c6264Arr = c6262.f17246;
                                AbstractC4346.m8861(0, c6264Arr.length, null, c6264Arr);
                                c6262.f17245 = c6262.f17246.length - 1;
                                c6262.f17252 = 0;
                                c6262.f17251 = 0;
                            } else {
                                c6262.m11753(i5 - iMin);
                            }
                        }
                    }
                }
                m11760(0, 0, 4, 1);
                this.f17285.flush();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final void m11763(boolean z, int i, ArrayList arrayList) {
        synchronized (this) {
            if (this.f17282) {
                throw new IOException("closed");
            }
            this.f17281.m11750(arrayList);
            long j = this.f17283.f16656;
            long jMin = Math.min(this.f17284, j);
            int i2 = j == jMin ? 4 : 0;
            if (z) {
                i2 |= 1;
            }
            m11760(i, (int) jMin, 1, i2);
            this.f17285.mo10876(this.f17283, jMin);
            if (j > jMin) {
                long j2 = j - jMin;
                while (j2 > 0) {
                    long jMin2 = Math.min(this.f17284, j2);
                    j2 -= jMin2;
                    m11760(i, (int) jMin2, 9, j2 == 0 ? 4 : 0);
                    this.f17285.mo10876(this.f17283, jMin2);
                }
            }
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final void m11764(int i, ErrorCode errorCode, byte[] bArr) {
        errorCode.getClass();
        synchronized (this) {
            if (this.f17282) {
                throw new IOException("closed");
            }
            if (errorCode.getHttpCode() == -1) {
                throw new IllegalArgumentException("errorCode.httpCode == -1");
            }
            m11760(0, bArr.length + 8, 7, 0);
            this.f17285.writeInt(i);
            this.f17285.writeInt(errorCode.getHttpCode());
            if (bArr.length != 0) {
                this.f17285.write(bArr);
            }
            this.f17285.flush();
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public final void m11765(int i, ErrorCode errorCode) {
        errorCode.getClass();
        synchronized (this) {
            if (this.f17282) {
                throw new IOException("closed");
            }
            if (errorCode.getHttpCode() == -1) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            m11760(i, 4, 3, 0);
            this.f17285.writeInt(errorCode.getHttpCode());
            this.f17285.flush();
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public final void m11766(int i, long j) {
        synchronized (this) {
            try {
                if (this.f17282) {
                    throw new IOException("closed");
                }
                if (j == 0 || j > 2147483647L) {
                    throw new IllegalArgumentException(("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: " + j).toString());
                }
                Logger logger = f17280;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(AbstractC6280.m11792(false, i, 4, j));
                }
                m11760(i, 4, 8, 0);
                this.f17285.writeInt((int) j);
                this.f17285.flush();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public final void m11767(int i, int i2, boolean z) {
        synchronized (this) {
            if (this.f17282) {
                throw new IOException("closed");
            }
            m11760(0, 8, 6, z ? 1 : 0);
            this.f17285.writeInt(i);
            this.f17285.writeInt(i2);
            this.f17285.flush();
        }
    }
}
