package p022;

import androidx.activity.compose.C0004;
import com.esotericsoftware.kryo.util.DefaultClassResolver;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;
import kotlin.collections.AbstractC4343;
import kotlin.collections.AbstractC4346;
import kotlin.reflect.jvm.internal.C5027;
import net.bytebuddy.pool.TypePool;
import okhttp3.internal.http2.ErrorCode;
import okio.ByteString;
import p005.C6105;
import p005.InterfaceC6116;
import p007.AbstractC6133;
import p012.C6162;
import p017.AbstractC6230;
import p017.AbstractC6235;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言世兰苏楪子哲.飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6276 implements Closeable {

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public static final Logger f17338;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final C6275 f17339;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public final C6263 f17340;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final InterfaceC6116 f17341;

    static {
        Logger logger = Logger.getLogger(AbstractC6280.class.getName());
        logger.getClass();
        f17338 = logger;
    }

    public C6276(C6105 c6105) {
        c6105.getClass();
        this.f17341 = c6105;
        C6275 c6275 = new C6275(c6105);
        this.f17339 = c6275;
        this.f17340 = new C6263(c6275);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.f17341.close();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final List m11786(int i, int i2, int i3, int i4) throws IOException {
        C6275 c6275 = this.f17339;
        c6275.f17332 = i;
        c6275.f17335 = i;
        c6275.f17334 = i2;
        c6275.f17336 = i3;
        c6275.f17333 = i4;
        C6263 c6263 = this.f17340;
        C6105 c6105 = c6263.f17256;
        ArrayList arrayList = c6263.f17257;
        while (!c6105.m11510()) {
            byte b = c6105.readByte();
            byte[] bArr = AbstractC6230.f17180;
            int i5 = b & DefaultClassResolver.NAME;
            if (i5 == 128) {
                C5880.m11229("index == 0");
                return null;
            }
            if ((b & 128) == 128) {
                int iM11754 = c6263.m11754(i5, 127);
                int i6 = iM11754 - 1;
                if (i6 >= 0) {
                    C6264[] c6264Arr = AbstractC6261.f17244;
                    if (i6 <= c6264Arr.length - 1) {
                        arrayList.add(c6264Arr[i6]);
                    }
                }
                int length = c6263.f17254 + 1 + (i6 - AbstractC6261.f17244.length);
                if (length >= 0) {
                    C6264[] c6264Arr2 = c6263.f17255;
                    if (length < c6264Arr2.length) {
                        C6264 c6264 = c6264Arr2[length];
                        c6264.getClass();
                        arrayList.add(c6264);
                    }
                }
                C5880.m11229(AbstractC6133.m11556(iM11754, "Header index too large "));
                return null;
            }
            if (i5 == 64) {
                C6264[] c6264Arr3 = AbstractC6261.f17244;
                ByteString byteStringM11755 = c6263.m11755();
                AbstractC6261.m11748(byteStringM11755);
                c6263.m11756(new C6264(byteStringM11755, c6263.m11755()));
            } else if ((b & 64) == 64) {
                c6263.m11756(new C6264(c6263.m11757(c6263.m11754(i5, 63) - 1), c6263.m11755()));
            } else if ((b & 32) == 32) {
                int iM117542 = c6263.m11754(i5, 31);
                c6263.f17258 = iM117542;
                if (iM117542 < 0 || iM117542 > 4096) {
                    throw new IOException("Invalid dynamic table size update " + c6263.f17258);
                }
                int i7 = c6263.f17259;
                if (iM117542 < i7) {
                    if (iM117542 == 0) {
                        C6264[] c6264Arr4 = c6263.f17255;
                        AbstractC4346.m8861(0, c6264Arr4.length, null, c6264Arr4);
                        c6263.f17254 = c6263.f17255.length - 1;
                        c6263.f17253 = 0;
                        c6263.f17259 = 0;
                    } else {
                        c6263.m11758(i7 - iM117542);
                    }
                }
            } else if (i5 == 16 || i5 == 0) {
                C6264[] c6264Arr5 = AbstractC6261.f17244;
                ByteString byteStringM117552 = c6263.m11755();
                AbstractC6261.m11748(byteStringM117552);
                arrayList.add(new C6264(byteStringM117552, c6263.m11755()));
            } else {
                arrayList.add(new C6264(c6263.m11757(c6263.m11754(i5, 15) - 1), c6263.m11755()));
            }
        }
        List listM8804 = AbstractC4343.m8804(arrayList);
        arrayList.clear();
        return listM8804;
    }

    /* JADX WARN: Code restructure failed: missing block: B:66:0x011a, code lost:
    
        if (r6 == false) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x011c, code lost:
    
        r9.m11777(p015.C6221.f17130, true);
     */
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m11787(kotlin.reflect.jvm.internal.C5027 r17, int r18, int r19, final int r20) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 309
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p022.C6276.m11787(kotlin.reflect.jvm.internal.飘花落叶言子楪哲苏世兰, int, int, int):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:156:0x0237, code lost:
    
        top.suzhelan.qstory.hook.item.C5880.m11229(p007.AbstractC6133.m11556(r6, "PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: "));
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x0240, code lost:
    
        return false;
     */
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m11788(boolean r14, kotlin.reflect.jvm.internal.C5027 r15) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 862
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p022.C6276.m11788(boolean, kotlin.reflect.jvm.internal.飘花落叶言子楪哲苏世兰):boolean");
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final void m11789(C5027 c5027, int i, int i2, int i3) throws IOException {
        int i4;
        if (i3 == 0) {
            C5880.m11229("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
            return;
        }
        if ((i2 & 8) != 0) {
            byte b = this.f17341.readByte();
            byte[] bArr = AbstractC6230.f17180;
            i4 = b & DefaultClassResolver.NAME;
        } else {
            i4 = 0;
        }
        int i5 = this.f17341.readInt() & Integer.MAX_VALUE;
        List listM11786 = m11786(AbstractC6278.m11791(i - 4, i2, i4), i4, i2, i3);
        listM11786.getClass();
        C6273 c6273 = (C6273) c5027.f14500;
        synchronized (c6273) {
            if (c6273.f17306.contains(Integer.valueOf(i5))) {
                c6273.m11783(i5, ErrorCode.PROTOCOL_ERROR);
                return;
            }
            c6273.f17306.add(Integer.valueOf(i5));
            C6162.m11590(c6273.f17323, c6273.f17327 + TypePool.Default.LazyTypeDescription.GenericTypeToken.COMPONENT_TYPE_PATH + i5 + "] onRequest", new C6284(c6273, i5, listM11786));
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final void m11790(C5027 c5027, int i, int i2, int i3) throws IOException {
        int i4;
        if (i3 == 0) {
            C5880.m11229("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
            return;
        }
        boolean z = false;
        boolean z2 = (i2 & 1) != 0;
        if ((i2 & 8) != 0) {
            byte b = this.f17341.readByte();
            byte[] bArr = AbstractC6230.f17180;
            i4 = b & DefaultClassResolver.NAME;
        } else {
            i4 = 0;
        }
        if ((i2 & 32) != 0) {
            InterfaceC6116 interfaceC6116 = this.f17341;
            interfaceC6116.readInt();
            interfaceC6116.readByte();
            byte[] bArr2 = AbstractC6230.f17180;
            i -= 5;
        }
        List listM11786 = m11786(AbstractC6278.m11791(i, i2, i4), i4, i2, i3);
        listM11786.getClass();
        C6273 c6273 = (C6273) c5027.f14500;
        if (i3 != 0 && (i3 & 1) == 0) {
            z = true;
        }
        if (z) {
            C6162.m11590(c6273.f17323, c6273.f17327 + TypePool.Default.LazyTypeDescription.GenericTypeToken.COMPONENT_TYPE_PATH + i3 + "] onHeaders", new C6284(c6273, i3, listM11786, z2));
            return;
        }
        synchronized (c6273) {
            C6272 c6272M11779 = c6273.m11779(i3);
            if (c6272M11779 != null) {
                c6272M11779.m11777(AbstractC6235.m11707(listM11786), z2);
                return;
            }
            if (c6273.f17324) {
                return;
            }
            if (i3 <= c6273.f17321) {
                return;
            }
            if (i3 % 2 == c6273.f17320 % 2) {
                return;
            }
            C6272 c6272 = new C6272(i3, c6273, false, z2, AbstractC6235.m11707(listM11786));
            c6273.f17321 = i3;
            c6273.f17326.put(Integer.valueOf(i3), c6272);
            C6162.m11590(c6273.f17325.m11587(), c6273.f17327 + TypePool.Default.LazyTypeDescription.GenericTypeToken.COMPONENT_TYPE_PATH + i3 + "] onStream", new C0004(c6273, 13, c6272));
        }
    }
}
