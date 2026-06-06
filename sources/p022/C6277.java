package p022;

import androidx.activity.AbstractC0053;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import okhttp3.Protocol;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.ErrorCode;
import okio.ByteString;
import p005.InterfaceC6106;
import p005.InterfaceC6107;
import p005.InterfaceC6109;
import p013.C6178;
import p015.C6195;
import p015.C6197;
import p015.C6201;
import p015.C6219;
import p015.C6221;
import p017.AbstractC6235;
import p021.AbstractC6257;
import p021.C6256;
import p021.InterfaceC6250;
import p021.InterfaceC6251;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言世兰苏楪子哲.飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6277 implements InterfaceC6250 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public volatile boolean f17344;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final Protocol f17345;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public volatile C6272 f17346;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final C6273 f17347;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C6256 f17348;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C6178 f17349;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public static final List f17343 = AbstractC6235.m11709(new String[]{"connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority"});

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public static final List f17342 = AbstractC6235.m11709(new String[]{"connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade"});

    public C6277(C6197 c6197, C6178 c6178, C6256 c6256, C6273 c6273) {
        c6197.getClass();
        c6273.getClass();
        this.f17349 = c6178;
        this.f17348 = c6256;
        this.f17347 = c6273;
        List list = c6197.f16978;
        Protocol protocol = Protocol.H2_PRIOR_KNOWLEDGE;
        this.f17345 = list.contains(protocol) ? protocol : Protocol.HTTP_2;
    }

    @Override // p021.InterfaceC6250
    public final void cancel() {
        this.f17344 = true;
        C6272 c6272 = this.f17346;
        if (c6272 != null) {
            c6272.m11769(ErrorCode.CANCEL);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x002d  */
    @Override // p021.InterfaceC6250
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p015.C6202 mo11727(boolean r11) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 265
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p022.C6277.mo11727(boolean):飘花落叶言世兰楪子苏哲.飘花落叶言子世苏楪兰哲");
    }

    @Override // p021.InterfaceC6250
    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲 */
    public final InterfaceC6107 mo11728(C6201 c6201) {
        C6272 c6272 = this.f17346;
        c6272.getClass();
        return c6272.f17296;
    }

    @Override // p021.InterfaceC6250
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏 */
    public final InterfaceC6109 mo11729(C6195 c6195, long j) {
        C6272 c6272 = this.f17346;
        c6272.getClass();
        return c6272.f17297;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0019  */
    @Override // p021.InterfaceC6250
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean mo11730() {
        /*
            r4 = this;
            飘花落叶言世兰苏楪子哲.飘花落叶言子楪兰苏哲世 r4 = r4.f17346
            r0 = 0
            if (r4 == 0) goto L20
            monitor-enter(r4)
            飘花落叶言世兰苏楪子哲.飘花落叶言子楪兰世哲苏 r1 = r4.f17296     // Catch: java.lang.Throwable -> L17
            boolean r2 = r1.f17273     // Catch: java.lang.Throwable -> L17
            r3 = 1
            if (r2 == 0) goto L19
            飘花落叶言世兰哲苏楪子.飘花落叶言子楪世兰哲苏 r1 = r1.f17271     // Catch: java.lang.Throwable -> L17
            boolean r1 = r1.m11483()     // Catch: java.lang.Throwable -> L17
            if (r1 == 0) goto L19
            r1 = r3
            goto L1a
        L17:
            r0 = move-exception
            goto L1e
        L19:
            r1 = r0
        L1a:
            monitor-exit(r4)
            if (r1 != r3) goto L20
            return r3
        L1e:
            monitor-exit(r4)
            throw r0
        L20:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p022.C6277.mo11730():boolean");
    }

    @Override // p021.InterfaceC6250
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final void mo11731() {
        C6272 c6272 = this.f17346;
        c6272.getClass();
        c6272.f17297.close();
    }

    @Override // p021.InterfaceC6250
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final long mo11732(C6201 c6201) {
        if (AbstractC6257.m11745(c6201)) {
            return AbstractC6235.m11702(c6201);
        }
        return 0L;
    }

    @Override // p021.InterfaceC6250
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲 */
    public final InterfaceC6106 mo11733() {
        C6272 c6272 = this.f17346;
        c6272.getClass();
        return c6272;
    }

    @Override // p021.InterfaceC6250
    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰 */
    public final void mo11734() {
        this.f17347.flush();
    }

    @Override // p021.InterfaceC6250
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰 */
    public final InterfaceC6251 mo11737() {
        return this.f17349;
    }

    @Override // p021.InterfaceC6250
    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世 */
    public final void mo11738(C6195 c6195) throws IOException {
        int i;
        C6272 c6272;
        boolean z;
        if (this.f17346 != null) {
            return;
        }
        boolean z2 = c6195.f16951 != null;
        C6221 c6221 = c6195.f16952;
        ArrayList arrayList = new ArrayList(c6221.size() + 4);
        arrayList.add(new C6264(c6195.f16953, C6264.f17260));
        ByteString byteString = C6264.f17264;
        C6219 c6219 = c6195.f16954;
        c6219.getClass();
        String strM11672 = c6219.m11672();
        String strM11670 = c6219.m11670();
        if (strM11670 != null) {
            strM11672 = AbstractC0053.m163('?', strM11672, strM11670);
        }
        arrayList.add(new C6264(strM11672, byteString));
        String strM11680 = c6221.m11680("Host");
        if (strM11680 != null) {
            arrayList.add(new C6264(strM11680, C6264.f17265));
        }
        arrayList.add(new C6264(c6219.f17122, C6264.f17263));
        int size = c6221.size();
        for (int i2 = 0; i2 < size; i2++) {
            String strM11679 = c6221.m11679(i2);
            Locale locale = Locale.US;
            locale.getClass();
            String lowerCase = strM11679.toLowerCase(locale);
            lowerCase.getClass();
            if (!f17343.contains(lowerCase) || (lowerCase.equals("te") && c6221.m11681(i2).equals("trailers"))) {
                arrayList.add(new C6264(lowerCase, c6221.m11681(i2)));
            }
        }
        C6273 c6273 = this.f17347;
        c6273.getClass();
        boolean z3 = !z2;
        synchronized (c6273.f17304) {
            synchronized (c6273) {
                try {
                    if (c6273.f17320 > 1073741823) {
                        c6273.m11782(ErrorCode.REFUSED_STREAM);
                    }
                    if (c6273.f17324) {
                        throw new ConnectionShutdownException();
                    }
                    i = c6273.f17320;
                    c6273.f17320 = i + 2;
                    c6272 = new C6272(i, c6273, z3, false, null);
                    z = !z2 || c6273.f17315 >= c6273.f17314 || c6272.f17295 >= c6272.f17294;
                    if (c6272.m11776()) {
                        c6273.f17326.put(Integer.valueOf(i), c6272);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            c6273.f17304.m11763(z3, i, arrayList);
        }
        if (z) {
            c6273.f17304.flush();
        }
        this.f17346 = c6272;
        boolean z4 = this.f17344;
        C6272 c62722 = this.f17346;
        if (z4) {
            c62722.getClass();
            c62722.m11769(ErrorCode.CANCEL);
            C5880.m11229("Canceled");
        } else {
            c62722.getClass();
            c62722.f17293.mo11462(this.f17348.f17235);
            C6272 c62723 = this.f17346;
            c62723.getClass();
            c62723.f17292.mo11462(this.f17348.f17234);
        }
    }
}
