package p013;

import androidx.appcompat.app.C0107;
import bsh.C2632;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.AbstractC4343;
import kotlin.collections.C4350;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.internal.AbstractC4394;
import kotlin.text.Regex;
import lin.xposed.hook.javaplugin.C5553;
import p012.C6161;
import p015.C6190;
import p015.C6195;
import p015.C6209;
import p015.C6219;
import p017.AbstractC6230;
import p017.AbstractC6231;
import p017.AbstractC6235;
import p253.AbstractC8186;
import top.suzhelan.qstory.hook.item.C5880;
import top.suzhelan.qstory.hook.item.chat.C5851;

/* JADX INFO: renamed from: 飘花落叶言世兰楪哲苏子.飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6176 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final int f16883;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final int f16884;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final int f16885;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final int f16886;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C6179 f16887;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C6161 f16888;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
    public C6173 f16889;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    public C0107 f16890;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
    public C6190 f16891;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public final C4350 f16892;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final boolean f16893;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final boolean f16894;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public final C6174 f16895;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public final boolean f16896;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final C6209 f16897;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public final C5851 f16898;

    public C6176(C6161 c6161, C6179 c6179, int i, int i2, int i3, int i4, boolean z, boolean z2, C6209 c6209, C5851 c5851, C6174 c6174, C6195 c6195) {
        c6161.getClass();
        c6179.getClass();
        c5851.getClass();
        this.f16888 = c6161;
        this.f16887 = c6179;
        this.f16886 = i;
        this.f16885 = i2;
        this.f16884 = i3;
        this.f16883 = i4;
        this.f16894 = z;
        this.f16893 = z2;
        this.f16897 = c6209;
        this.f16898 = c5851;
        this.f16895 = c6174;
        this.f16896 = !AbstractC4394.m8917(c6195.f16953, "GET");
        this.f16892 = new C4350();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0041 A[Catch: all -> 0x003f, TryCatch #1 {all -> 0x003f, blocks: (B:14:0x0034, B:22:0x0041, B:25:0x0048), top: B:53:0x0034 }] */
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p013.C6177 m11623(p013.C6168 r11, java.util.List r12) {
        /*
            r10 = this;
            飘花落叶言世兰楪哲苏子.飘花落叶言子楪哲苏兰世 r0 = r10.f16887
            boolean r1 = r10.f16896
            飘花落叶言世兰楪子苏哲.飘花落叶言子楪世苏哲兰 r2 = r10.f16897
            飘花落叶言世兰楪哲苏子.飘花落叶言子楪哲世兰苏 r3 = r10.f16895
            r4 = 0
            r5 = 1
            if (r11 == 0) goto L14
            boolean r6 = r11.isReady()
            if (r6 == 0) goto L14
            r6 = r5
            goto L15
        L14:
            r6 = r4
        L15:
            r0.getClass()
            java.util.concurrent.ConcurrentLinkedQueue r0 = r0.f16916
            java.util.Iterator r0 = r0.iterator()
            r0.getClass()
        L21:
            boolean r7 = r0.hasNext()
            r8 = 0
            if (r7 == 0) goto L69
            java.lang.Object r7 = r0.next()
            飘花落叶言世兰楪哲苏子.飘花落叶言子楪哲苏世兰 r7 = (p013.C6178) r7
            r7.getClass()
            monitor-enter(r7)
            if (r6 == 0) goto L41
            飘花落叶言世兰苏楪子哲.飘花落叶言子楪哲世兰苏 r9 = r7.f16914     // Catch: java.lang.Throwable -> L3f
            if (r9 == 0) goto L3a
            r9 = r5
            goto L3b
        L3a:
            r9 = r4
        L3b:
            if (r9 != 0) goto L41
        L3d:
            r9 = r4
            goto L4c
        L3f:
            r10 = move-exception
            goto L67
        L41:
            boolean r9 = r7.m11628(r2, r12)     // Catch: java.lang.Throwable -> L3f
            if (r9 != 0) goto L48
            goto L3d
        L48:
            r3.m11618(r7)     // Catch: java.lang.Throwable -> L3f
            r9 = r5
        L4c:
            monitor-exit(r7)
            if (r9 == 0) goto L21
            boolean r9 = r7.m11631(r1)
            if (r9 == 0) goto L56
            goto L6a
        L56:
            monitor-enter(r7)
            r7.f16915 = r5     // Catch: java.lang.Throwable -> L64
            java.net.Socket r8 = r3.m11619()     // Catch: java.lang.Throwable -> L64
            monitor-exit(r7)
            if (r8 == 0) goto L21
            p017.AbstractC6235.m11704(r8)
            goto L21
        L64:
            r10 = move-exception
            monitor-exit(r7)
            throw r10
        L67:
            monitor-exit(r7)
            throw r10
        L69:
            r7 = r8
        L6a:
            if (r7 != 0) goto L6d
            return r8
        L6d:
            if (r11 == 0) goto L7a
            飘花落叶言世兰楪子苏哲.飘花落叶言子世哲楪苏兰 r12 = r11.f16851
            r10.f16891 = r12
            java.net.Socket r10 = r11.f16842
            if (r10 == 0) goto L7a
            p017.AbstractC6235.m11704(r10)
        L7a:
            飘花落叶言世兰楪哲苏子.飘花落叶言子楪哲兰苏世 r10 = new 飘花落叶言世兰楪哲苏子.飘花落叶言子楪哲兰苏世
            r10.<init>(r7)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: p013.C6176.m11623(飘花落叶言世兰楪哲苏子.飘花落叶言子楪世哲苏兰, java.util.List):飘花落叶言世兰楪哲苏子.飘花落叶言子楪哲兰苏世");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0063  */
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p013.C6168 m11624(p015.C6190 r16, java.util.ArrayList r17) throws java.net.UnknownServiceException {
        /*
            Method dump skipped, instruction units count: 230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p013.C6176.m11624(飘花落叶言世兰楪子苏哲.飘花落叶言子世哲楪苏兰, java.util.ArrayList):飘花落叶言世兰楪哲苏子.飘花落叶言子楪世哲苏兰");
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final InterfaceC6171 m11625() {
        Socket socketM11619;
        C6177 c6177;
        C6168 c6168M11624;
        String hostAddress;
        int port;
        List listBuild;
        boolean zContains;
        C6178 c6178 = this.f16895.f16875;
        if (c6178 == null) {
            c6177 = null;
        } else {
            boolean zM11631 = c6178.m11631(this.f16896);
            synchronized (c6178) {
                boolean z = c6178.f16915;
                try {
                    if (!zM11631) {
                        c6178.f16915 = true;
                        socketM11619 = this.f16895.m11619();
                    } else if (!z) {
                        C6219 c6219 = c6178.f16903.f16940.f17053;
                        c6219.getClass();
                        C6219 c62192 = this.f16897.f17053;
                        socketM11619 = !(c6219.f17118 == c62192.f17118 && AbstractC4394.m8917(c6219.f17119, c62192.f17119)) ? this.f16895.m11619() : null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.f16895.f16875 == null) {
                if (socketM11619 != null) {
                    AbstractC6235.m11704(socketM11619);
                }
                c6177 = null;
            } else {
                if (socketM11619 != null) {
                    C5880.m11233("Check failed.");
                    return null;
                }
                c6177 = new C6177(c6178);
            }
        }
        if (c6177 != null) {
            return c6177;
        }
        C6177 c6177M11623 = m11623(null, null);
        if (c6177M11623 != null) {
            return c6177M11623;
        }
        if (!this.f16892.isEmpty()) {
            return (InterfaceC6171) this.f16892.removeFirst();
        }
        C6190 c6190 = this.f16891;
        if (c6190 != null) {
            this.f16891 = null;
            c6168M11624 = m11624(c6190, null);
        } else {
            C0107 c0107 = this.f16890;
            if (c0107 == null || c0107.f314 >= ((ArrayList) c0107.f315).size()) {
                C6173 c6173 = this.f16889;
                if (c6173 == null) {
                    c6173 = new C6173(this.f16897, this.f16898, this.f16895, this.f16893);
                    this.f16889 = c6173;
                }
                if (!c6173.m11612()) {
                    C5880.m11229("exhausted all routes");
                    return null;
                }
                if (!c6173.m11612()) {
                    C2632.m5291();
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                while (c6173.f16858 < c6173.f16859.size()) {
                    C6209 c6209 = c6173.f16862;
                    if (c6173.f16858 >= c6173.f16859.size()) {
                        throw new SocketException("No route to " + c6209.f17053.f17119 + "; exhausted proxy configurations: " + c6173.f16859);
                    }
                    List list = c6173.f16859;
                    int i = c6173.f16858;
                    c6173.f16858 = i + 1;
                    Proxy proxy = (Proxy) list.get(i);
                    ArrayList arrayList2 = new ArrayList();
                    c6173.f16857 = arrayList2;
                    if (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
                        C6219 c62193 = c6209.f17053;
                        hostAddress = c62193.f17119;
                        port = c62193.f17118;
                    } else {
                        SocketAddress socketAddressAddress = proxy.address();
                        if (!(socketAddressAddress instanceof InetSocketAddress)) {
                            C5553.m10814(socketAddressAddress.getClass(), "Proxy.address() is not an InetSocketAddress: ");
                            return null;
                        }
                        InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressAddress;
                        InetAddress address = inetSocketAddress.getAddress();
                        if (address == null) {
                            hostAddress = inetSocketAddress.getHostName();
                            hostAddress.getClass();
                        } else {
                            hostAddress = address.getHostAddress();
                            hostAddress.getClass();
                        }
                        port = inetSocketAddress.getPort();
                    }
                    if (1 > port || port >= 65536) {
                        throw new SocketException("No route to " + hostAddress + ':' + port + "; port is out of range");
                    }
                    if (proxy.type() == Proxy.Type.SOCKS) {
                        arrayList2.add(InetSocketAddress.createUnresolved(hostAddress, port));
                    } else {
                        Regex regex = AbstractC6231.f17181;
                        hostAddress.getClass();
                        if (AbstractC6231.f17181.matches(hostAddress)) {
                            listBuild = AbstractC8186.m13659(InetAddress.getByName(hostAddress));
                        } else {
                            List listMo11642 = c6209.f17052.mo11642(hostAddress);
                            if (listMo11642.isEmpty()) {
                                throw new UnknownHostException(c6209.f17052 + " returned no addresses for " + hostAddress);
                            }
                            listBuild = listMo11642;
                        }
                        if (c6173.f16860 && listBuild.size() >= 2) {
                            ArrayList arrayList3 = new ArrayList();
                            ArrayList arrayList4 = new ArrayList();
                            for (Object obj : listBuild) {
                                if (((InetAddress) obj) instanceof Inet6Address) {
                                    arrayList3.add(obj);
                                } else {
                                    arrayList4.add(obj);
                                }
                            }
                            Pair pair = new Pair(arrayList3, arrayList4);
                            List list2 = (List) pair.component1();
                            List list3 = (List) pair.component2();
                            if (!list2.isEmpty() && !list3.isEmpty()) {
                                byte[] bArr = AbstractC6230.f17180;
                                Iterator it = list2.iterator();
                                Iterator it2 = list3.iterator();
                                ListBuilder listBuilderM13684 = AbstractC8186.m13684();
                                while (true) {
                                    if (!it.hasNext() && !it2.hasNext()) {
                                        break;
                                    }
                                    if (it.hasNext()) {
                                        listBuilderM13684.add(it.next());
                                    }
                                    if (it2.hasNext()) {
                                        listBuilderM13684.add(it2.next());
                                    }
                                }
                                listBuild = listBuilderM13684.build();
                            }
                        }
                        Iterator it3 = listBuild.iterator();
                        while (it3.hasNext()) {
                            arrayList2.add(new InetSocketAddress((InetAddress) it3.next(), port));
                        }
                    }
                    Iterator it4 = c6173.f16857.iterator();
                    while (it4.hasNext()) {
                        C6190 c61902 = new C6190(c6173.f16862, proxy, (InetSocketAddress) it4.next());
                        C5851 c5851 = c6173.f16861;
                        synchronized (c5851) {
                            zContains = ((LinkedHashSet) c5851.f16007).contains(c61902);
                        }
                        if (zContains) {
                            c6173.f16863.add(c61902);
                        } else {
                            arrayList.add(c61902);
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        break;
                    }
                }
                if (arrayList.isEmpty()) {
                    AbstractC4343.m8794(c6173.f16863, arrayList);
                    c6173.f16863.clear();
                }
                C0107 c01072 = new C0107(arrayList);
                this.f16890 = c01072;
                if (this.f16895.f16872) {
                    C5880.m11229("Canceled");
                    return null;
                }
                if (c01072.f314 >= arrayList.size()) {
                    C2632.m5291();
                    return null;
                }
                int i2 = c01072.f314;
                c01072.f314 = i2 + 1;
                c6168M11624 = m11624((C6190) arrayList.get(i2), arrayList);
            } else {
                int i3 = c0107.f314;
                ArrayList arrayList5 = (ArrayList) c0107.f315;
                if (i3 >= arrayList5.size()) {
                    C2632.m5291();
                    return null;
                }
                int i4 = c0107.f314;
                c0107.f314 = i4 + 1;
                c6168M11624 = m11624((C6190) arrayList5.get(i4), null);
            }
        }
        C6177 c6177M116232 = m11623(c6168M11624, c6168M11624.f16848);
        return c6177M116232 != null ? c6177M116232 : c6168M11624;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final boolean m11626(C6178 c6178) {
        C6173 c6173;
        C6190 c6190;
        if (this.f16892.isEmpty() && this.f16891 == null) {
            if (c6178 != null) {
                synchronized (c6178) {
                    c6190 = null;
                    if (c6178.f16913 == 0 && c6178.f16915 && AbstractC6235.m11706(c6178.f16903.f16940.f17053, this.f16897.f17053)) {
                        c6190 = c6178.f16903;
                    }
                }
                if (c6190 != null) {
                    this.f16891 = c6190;
                    return true;
                }
            }
            C0107 c0107 = this.f16890;
            if ((c0107 == null || c0107.f314 >= ((ArrayList) c0107.f315).size()) && (c6173 = this.f16889) != null) {
                return c6173.m11612();
            }
        }
        return true;
    }
}
