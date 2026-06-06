package p022;

import androidx.appcompat.app.C0061;
import androidx.appcompat.app.C0108;
import androidx.compose.animation.core.C0325;
import androidx.compose.runtime.internal.C1245;
import com.android.dx.io.Opcodes;
import java.io.Closeable;
import java.io.IOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.TimeZone;
import kotlin.C5175;
import kotlin.jvm.internal.AbstractC4394;
import kotlin.reflect.jvm.internal.C5027;
import kotlin.text.C5148;
import net.bytebuddy.pool.TypePool;
import okhttp3.internal.http2.ErrorCode;
import p005.C6105;
import p005.C6113;
import p012.C6161;
import p012.C6162;
import p017.AbstractC6230;
import p017.AbstractC6235;
import p052.InterfaceC6539;

/* JADX INFO: renamed from: 飘花落叶言世兰苏楪子哲.飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6273 implements Closeable {

    /* JADX INFO: renamed from: 飘花落叶言子世哲兰楪苏, reason: contains not printable characters */
    public static final C6259 f17303;

    /* JADX INFO: renamed from: 飘花落叶言子世哲楪兰苏, reason: contains not printable characters */
    public final C6269 f17304;

    /* JADX INFO: renamed from: 飘花落叶言子世哲楪苏兰, reason: contains not printable characters */
    public final C0108 f17305;

    /* JADX INFO: renamed from: 飘花落叶言子世哲苏兰楪, reason: contains not printable characters */
    public final LinkedHashSet f17306;

    /* JADX INFO: renamed from: 飘花落叶言子世哲苏楪兰, reason: contains not printable characters */
    public final C5027 f17307;

    /* JADX INFO: renamed from: 飘花落叶言子世楪兰哲苏, reason: contains not printable characters */
    public long f17308;

    /* JADX INFO: renamed from: 飘花落叶言子世楪兰苏哲, reason: contains not printable characters */
    public long f17309;

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲兰苏, reason: contains not printable characters */
    public long f17310;

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲苏兰, reason: contains not printable characters */
    public long f17311;

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏兰哲, reason: contains not printable characters */
    public final C6260 f17312;

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏哲兰, reason: contains not printable characters */
    public final C6162 f17313;

    /* JADX INFO: renamed from: 飘花落叶言子世苏兰哲楪, reason: contains not printable characters */
    public long f17314;

    /* JADX INFO: renamed from: 飘花落叶言子世苏兰楪哲, reason: contains not printable characters */
    public long f17315;

    /* JADX INFO: renamed from: 飘花落叶言子世苏哲兰楪, reason: contains not printable characters */
    public final C0061 f17316;

    /* JADX INFO: renamed from: 飘花落叶言子世苏哲楪兰, reason: contains not printable characters */
    public C6259 f17317;

    /* JADX INFO: renamed from: 飘花落叶言子世苏楪兰哲, reason: contains not printable characters */
    public final C6259 f17318;

    /* JADX INFO: renamed from: 飘花落叶言子世苏楪哲兰, reason: contains not printable characters */
    public final C6265 f17319;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public int f17320;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public int f17321;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
    public final C6162 f17322;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲苏世, reason: contains not printable characters */
    public final C6162 f17323;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public boolean f17324;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
    public final C6161 f17325;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final LinkedHashMap f17326 = new LinkedHashMap();

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final String f17327;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final AbstractC6282 f17328;

    static {
        C6259 c6259 = new C6259();
        c6259.m11746(4, Opcodes.MAX_VALUE);
        c6259.m11746(5, 16384);
        f17303 = c6259;
    }

    public C6273(C1245 c1245) {
        this.f17328 = (AbstractC6282) c1245.f3616;
        String str = (String) c1245.f3617;
        if (str == null) {
            AbstractC4394.m8918("connectionName");
            throw null;
        }
        this.f17327 = str;
        this.f17320 = 3;
        C6161 c6161 = (C6161) c1245.f3619;
        this.f17325 = c6161;
        this.f17322 = c6161.m11587();
        this.f17323 = c6161.m11587();
        this.f17313 = c6161.m11587();
        this.f17312 = C6260.f17242;
        this.f17319 = (C6265) c1245.f3618;
        C6259 c6259 = new C6259();
        c6259.m11746(4, 16777216);
        this.f17318 = c6259;
        this.f17317 = f17303;
        boolean z = false;
        this.f17316 = new C0061(0);
        this.f17314 = r0.m11747();
        C0108 c0108 = (C0108) c1245.f3620;
        if (c0108 == null) {
            AbstractC4394.m8918("socket");
            throw null;
        }
        this.f17305 = c0108;
        this.f17304 = new C6269((C6113) c0108.f318);
        this.f17307 = new C5027(16, this, new C6276((C6105) c0108.f320), z);
        this.f17306 = new LinkedHashSet();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        m11780(ErrorCode.NO_ERROR, ErrorCode.CANCEL, null);
    }

    public final void flush() {
        this.f17304.flush();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final C6272 m11778(int i) {
        C6272 c6272;
        synchronized (this) {
            c6272 = (C6272) this.f17326.remove(Integer.valueOf(i));
            notifyAll();
        }
        return c6272;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final C6272 m11779(int i) {
        C6272 c6272;
        synchronized (this) {
            c6272 = (C6272) this.f17326.get(Integer.valueOf(i));
        }
        return c6272;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final void m11780(ErrorCode errorCode, ErrorCode errorCode2, IOException iOException) {
        int i;
        Object[] array;
        errorCode.getClass();
        errorCode2.getClass();
        TimeZone timeZone = AbstractC6235.f17189;
        try {
            m11782(errorCode);
        } catch (IOException unused) {
        }
        synchronized (this) {
            if (this.f17326.isEmpty()) {
                array = null;
            } else {
                array = this.f17326.values().toArray(new C6272[0]);
                this.f17326.clear();
            }
        }
        C6272[] c6272Arr = (C6272[]) array;
        if (c6272Arr != null) {
            for (C6272 c6272 : c6272Arr) {
                try {
                    c6272.m11771(errorCode2, iOException);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            this.f17304.close();
        } catch (IOException unused3) {
        }
        try {
            ((Socket) ((C0325) this.f17305.f319).f1095).close();
        } catch (IOException unused4) {
        }
        this.f17322.m11591();
        this.f17323.m11591();
        this.f17313.m11591();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final void m11781(long j) {
        synchronized (this) {
            try {
                C0061.m182(this.f17316, j, 0L, 2);
                long jM183 = this.f17316.m183();
                if (jM183 >= this.f17318.m11747() / 2) {
                    m11784(0, jM183);
                    C0061.m182(this.f17316, 0L, jM183, 1);
                }
                C6265 c6265 = this.f17319;
                C0061 c0061 = this.f17316;
                c6265.getClass();
                c0061.getClass();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final void m11782(ErrorCode errorCode) {
        errorCode.getClass();
        synchronized (this.f17304) {
            synchronized (this) {
                if (this.f17324) {
                    return;
                }
                this.f17324 = true;
                this.f17304.m11764(this.f17321, errorCode, AbstractC6230.f17180);
            }
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public final void m11783(int i, ErrorCode errorCode) {
        errorCode.getClass();
        C6162.m11590(this.f17322, this.f17327 + TypePool.Default.LazyTypeDescription.GenericTypeToken.COMPONENT_TYPE_PATH + i + "] writeSynReset", new C5148(this, i, errorCode));
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public final void m11784(final int i, final long j) {
        C6162.m11590(this.f17322, this.f17327 + TypePool.Default.LazyTypeDescription.GenericTypeToken.COMPONENT_TYPE_PATH + i + "] windowUpdate", new InterfaceC6539() { // from class: 飘花落叶言世兰苏楪子哲.飘花落叶言子楪苏世兰哲
            @Override // p052.InterfaceC6539
            public final Object invoke() {
                C6273 c6273 = this.f17352;
                try {
                    c6273.f17304.m11766(i, j);
                } catch (IOException e) {
                    ErrorCode errorCode = ErrorCode.PROTOCOL_ERROR;
                    c6273.m11780(errorCode, errorCode, e);
                }
                return C5175.f14739;
            }
        });
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0035, code lost:
    
        r2 = java.lang.Math.min((int) java.lang.Math.min(r12, r6 - r4), r8.f17304.f17284);
        r6 = r2;
        r8.f17315 += r6;
     */
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m11785(int r9, boolean r10, p005.C6098 r11, long r12) {
        /*
            r8 = this;
            r0 = 0
            int r2 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            r3 = 0
            if (r2 != 0) goto Ld
            飘花落叶言世兰苏楪子哲.飘花落叶言子楪兰哲世苏 r8 = r8.f17304
            r8.m11761(r10, r9, r11, r3)
            return
        Ld:
            int r2 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r2 <= 0) goto L68
            monitor-enter(r8)
        L12:
            long r4 = r8.f17315     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L59
            long r6 = r8.f17314     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L59
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 < 0) goto L34
            java.util.LinkedHashMap r2 = r8.f17326     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L59
            java.lang.Integer r4 = java.lang.Integer.valueOf(r9)     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L59
            boolean r2 = r2.containsKey(r4)     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L59
            if (r2 == 0) goto L2c
            r8.wait()     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L59
            goto L12
        L2a:
            r9 = move-exception
            goto L66
        L2c:
            java.io.IOException r9 = new java.io.IOException     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L59
            java.lang.String r10 = "stream closed"
            r9.<init>(r10)     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L59
            throw r9     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L59
        L34:
            long r6 = r6 - r4
            long r4 = java.lang.Math.min(r12, r6)     // Catch: java.lang.Throwable -> L2a
            int r2 = (int) r4     // Catch: java.lang.Throwable -> L2a
            飘花落叶言世兰苏楪子哲.飘花落叶言子楪兰哲世苏 r4 = r8.f17304     // Catch: java.lang.Throwable -> L2a
            int r4 = r4.f17284     // Catch: java.lang.Throwable -> L2a
            int r2 = java.lang.Math.min(r2, r4)     // Catch: java.lang.Throwable -> L2a
            long r4 = r8.f17315     // Catch: java.lang.Throwable -> L2a
            long r6 = (long) r2     // Catch: java.lang.Throwable -> L2a
            long r4 = r4 + r6
            r8.f17315 = r4     // Catch: java.lang.Throwable -> L2a
            monitor-exit(r8)
            long r12 = r12 - r6
            飘花落叶言世兰苏楪子哲.飘花落叶言子楪兰哲世苏 r4 = r8.f17304
            if (r10 == 0) goto L54
            int r5 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r5 != 0) goto L54
            r5 = 1
            goto L55
        L54:
            r5 = r3
        L55:
            r4.m11761(r5, r9, r11, r2)
            goto Ld
        L59:
            java.lang.Thread r9 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> L2a
            r9.interrupt()     // Catch: java.lang.Throwable -> L2a
            java.io.InterruptedIOException r9 = new java.io.InterruptedIOException     // Catch: java.lang.Throwable -> L2a
            r9.<init>()     // Catch: java.lang.Throwable -> L2a
            throw r9     // Catch: java.lang.Throwable -> L2a
        L66:
            monitor-exit(r8)
            throw r9
        L68:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p022.C6273.m11785(int, boolean, 飘花落叶言世兰哲苏楪子.飘花落叶言子楪世兰哲苏, long):void");
    }
}
