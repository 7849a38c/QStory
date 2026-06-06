package p014;

import java.io.EOFException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import kotlin.text.AbstractC5131;
import okio.ByteString;
import p005.C6098;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言世兰楪子哲苏.飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC6186 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final /* synthetic */ int f16932 = 0;

    static {
        Charset charset = AbstractC5131.f14688;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static ArrayList m11639(String str, ByteString byteString) throws EOFException, UnknownHostException {
        str.getClass();
        byteString.getClass();
        ArrayList arrayList = new ArrayList();
        C6098 c6098 = new C6098();
        c6098.m11476(byteString);
        c6098.readShort();
        short s = c6098.readShort();
        if (((s & 65535) >> 15) == 0) {
            C5880.m11230("not a response");
            return null;
        }
        int i = s & 15;
        if (i == 2) {
            throw new UnknownHostException(str.concat(": SERVFAIL"));
        }
        if (i == 3) {
            throw new UnknownHostException(str.concat(": NXDOMAIN"));
        }
        int i2 = c6098.readShort() & 65535;
        int i3 = c6098.readShort() & 65535;
        c6098.readShort();
        c6098.readShort();
        for (int i4 = 0; i4 < i2; i4++) {
            byte b = c6098.readByte();
            if (b < 0) {
                c6098.skip(1L);
            } else {
                while (b > 0) {
                    c6098.skip(b);
                    b = c6098.readByte();
                }
            }
            c6098.readShort();
            c6098.readShort();
        }
        for (int i5 = 0; i5 < i3; i5++) {
            byte b2 = c6098.readByte();
            if (b2 < 0) {
                c6098.skip(1L);
            } else {
                while (b2 > 0) {
                    c6098.skip(b2);
                    b2 = c6098.readByte();
                }
            }
            int i6 = c6098.readShort() & 65535;
            c6098.readShort();
            c6098.readInt();
            int i7 = c6098.readShort() & 65535;
            if (i6 == 1 || i6 == 28) {
                byte[] bArr = new byte[i7];
                c6098.read(bArr, 0, i7);
                InetAddress byAddress = InetAddress.getByAddress(bArr);
                byAddress.getClass();
                arrayList.add(byAddress);
            } else {
                c6098.skip(i7);
            }
        }
        return arrayList;
    }
}
