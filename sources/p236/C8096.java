package p236;

import io.ktor.http.URLParserException;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.AbstractC4344;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlin.text.AbstractC5131;
import kotlin.text.AbstractC5143;
import kotlinx.io.C5476;
import p007.AbstractC6133;
import p175.AbstractC7734;
import p253.AbstractC8186;
import top.suzhelan.qstory.hook.item.C5880;
import top.yukonga.miuix.kmp.utils.C6048;

/* JADX INFO: renamed from: 飘花落叶言楪兰世哲子苏.飘花落叶言子世苏兰楪哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8096 {

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public static final C8088 f22376;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public String f22377;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public String f22378;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public C8086 f22379;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public int f22380;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public boolean f22381;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public String f22382;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public List f22383;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public String f22384;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public C8100 f22385;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public C8087 f22386;

    static {
        C8096 c8096 = new C8096();
        if (!AbstractC5143.m10164("http://localhost")) {
            try {
                AbstractC8095.m13527(c8096, "http://localhost");
            } catch (Throwable th) {
                throw new URLParserException("http://localhost", th);
            }
        }
        f22376 = c8096.m13532();
    }

    public C8096() {
        EmptyList<String> emptyList = EmptyList.INSTANCE;
        InterfaceC8090.f22338.getClass();
        emptyList.getClass();
        this.f22382 = "";
        this.f22381 = false;
        this.f22380 = 0;
        this.f22379 = null;
        this.f22378 = null;
        this.f22377 = null;
        Set set = AbstractC8106.f22408;
        Charset charset = AbstractC5131.f14688;
        charset.getClass();
        StringBuilder sb = new StringBuilder();
        CharsetEncoder charsetEncoderNewEncoder = charset.newEncoder();
        charsetEncoderNewEncoder.getClass();
        C5476 c5476 = new C5476();
        AbstractC8186.m13688(charsetEncoderNewEncoder, c5476, "", 0, 0);
        AbstractC8106.m13534(c5476, new C6048(sb, 6));
        this.f22384 = sb.toString();
        ArrayList arrayList = new ArrayList(AbstractC4344.m8832(emptyList, 10));
        for (String str : emptyList) {
            str.getClass();
            StringBuilder sb2 = new StringBuilder();
            Charset charset2 = AbstractC5131.f14688;
            int i = 0;
            while (i < str.length()) {
                char cCharAt = str.charAt(i);
                if (AbstractC8106.f22407.contains(Character.valueOf(cCharAt)) || AbstractC8106.f22405.contains(Character.valueOf(cCharAt))) {
                    sb2.append(cCharAt);
                    i++;
                } else {
                    int i2 = (55296 > cCharAt || cCharAt >= 57344) ? 1 : 2;
                    CharsetEncoder charsetEncoderNewEncoder2 = charset2.newEncoder();
                    charsetEncoderNewEncoder2.getClass();
                    int i3 = i2 + i;
                    C5476 c54762 = new C5476();
                    AbstractC8186.m13688(charsetEncoderNewEncoder2, c54762, str, i, i3);
                    while (!c54762.mo10601()) {
                        while (!c54762.mo10601()) {
                            sb2.append(AbstractC8106.m13540(c54762.readByte()));
                        }
                    }
                    i = i3;
                }
            }
            arrayList.add(sb2.toString());
        }
        this.f22383 = arrayList;
        C8100 c8100 = new C8100(2);
        for (String str2 : EmptySet.INSTANCE) {
            str2.getClass();
            EmptyList<String> emptyList2 = EmptyList.INSTANCE;
            String strM13535 = AbstractC8106.m13535(str2, false);
            ArrayList arrayList2 = new ArrayList(AbstractC4344.m8832(emptyList2, 10));
            for (String str3 : emptyList2) {
                str3.getClass();
                arrayList2.add(AbstractC8106.m13535(str3, true));
            }
            c8100.mo2399(strM13535, arrayList2);
        }
        this.f22385 = c8100;
        this.f22386 = new C8087(c8100);
    }

    public final String toString() throws IOException {
        StringBuilder sb = new StringBuilder(256);
        AbstractC7734.m13030(this, sb);
        return sb.toString();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final void m13529(int i) {
        if (i < 0 || i >= 65536) {
            C5880.m11232(AbstractC6133.m11556(i, "Port must be between 0 and 65535, or 0 if not set. Provided: "));
        } else {
            this.f22380 = i;
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final void m13530(List list) {
        list.getClass();
        this.f22383 = list;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final C8086 m13531() {
        C8086 c8086 = this.f22379;
        if (c8086 != null) {
            return c8086;
        }
        C8086 c80862 = C8086.f22320;
        return C8086.f22320;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C8088 m13532() throws IOException {
        m13533();
        C8086 c8086 = this.f22379;
        String str = this.f22382;
        int i = this.f22380;
        List list = this.f22383;
        ArrayList arrayList = new ArrayList(AbstractC4344.m8832(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(AbstractC8106.m13537(0, 0, (String) it.next(), 7));
        }
        InterfaceC8090 interfaceC8090M13687 = AbstractC8186.m13687(this.f22386.f22323);
        String strM13536 = AbstractC8106.m13536(0, 0, this.f22384, 15);
        String str2 = this.f22378;
        String strM13537 = str2 != null ? AbstractC8106.m13537(0, 0, str2, 7) : null;
        String str3 = this.f22377;
        String str4 = strM13537;
        String strM135372 = str3 != null ? AbstractC8106.m13537(0, 0, str3, 7) : null;
        boolean z = this.f22381;
        m13533();
        StringBuilder sb = new StringBuilder(256);
        AbstractC7734.m13030(this, sb);
        return new C8088(c8086, str, i, arrayList, interfaceC8090M13687, strM13536, str4, strM135372, z, sb.toString());
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final void m13533() {
        if (this.f22382.length() <= 0 && !m13531().f22322.equals("file")) {
            C8088 c8088 = f22376;
            this.f22382 = c8088.f22329;
            if (this.f22379 == null) {
                this.f22379 = c8088.f22332;
            }
            if (this.f22380 == 0) {
                m13529(c8088.f22328);
            }
        }
    }
}
