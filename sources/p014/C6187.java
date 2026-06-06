package p014;

import androidx.compose.animation.core.C0325;
import androidx.compose.runtime.internal.C1245;
import com.bumptech.glide.AbstractC3065;
import java.io.IOException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.CountDownLatch;
import kotlin.AbstractC5186;
import kotlin.collections.AbstractC4343;
import kotlin.collections.EmptyList;
import kotlin.collections.builders.ListBuilder;
import kotlin.text.AbstractC5138;
import kotlin.text.AbstractC5143;
import kotlin.text.Regex;
import net.bytebuddy.pool.TypePool;
import okhttp3.Protocol;
import p002.C6090;
import p005.C6098;
import p013.C6174;
import p015.AbstractC6198;
import p015.C6195;
import p015.C6197;
import p015.C6201;
import p015.C6214;
import p015.C6218;
import p015.C6219;
import p015.InterfaceC6225;
import p019.AbstractC6238;
import p253.AbstractC8186;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: 飘花落叶言世兰楪子哲苏.飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C6187 implements InterfaceC6225 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static final C6214 f16933;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final C6219 f16934;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C6197 f16935;

    static {
        Regex regex = C6214.f17097;
        f16933 = AbstractC8186.m13678("application/dns-message");
    }

    public C6187(C6197 c6197, C6219 c6219) {
        this.f16935 = c6197;
        this.f16934 = c6219;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static ArrayList m11640(String str, C6201 c6201) {
        Protocol protocol;
        if (c6201.f17001 == null && (protocol = c6201.f17009) != Protocol.HTTP_2 && protocol != Protocol.QUIC) {
            AbstractC6238 abstractC6238 = AbstractC6238.f17193;
            AbstractC6238.f17193.mo11722("Incorrect protocol: " + c6201.f17009, 5, null);
        }
        try {
            if (!c6201.f17002) {
                throw new IOException("response: " + c6201.f17004 + ' ' + c6201.f17010);
            }
            AbstractC6198 abstractC6198 = c6201.f17008;
            if (abstractC6198.mo11108() <= 65536) {
                ArrayList arrayListM11639 = AbstractC6186.m11639(str, abstractC6198.mo11109().mo11467());
                c6201.close();
                return arrayListM11639;
            }
            throw new IOException("response size exceeds limit (65536 bytes): " + abstractC6198.mo11108() + " bytes");
        } finally {
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C6195 m11641(int i, String str) {
        List<String> listM8816;
        C1245 c1245 = new C1245(6);
        c1245.m2146("Accept", f16933.f17100);
        int i2 = AbstractC6186.f16932;
        str.getClass();
        C6098 c6098 = new C6098();
        c6098.m11465(0);
        c6098.m11465(256);
        c6098.m11465(1);
        c6098.m11465(0);
        c6098.m11465(0);
        c6098.m11465(0);
        C6098 c60982 = new C6098();
        List listM10147 = AbstractC5143.m10147(str, new char[]{TypePool.Default.LazyTypeDescription.GenericTypeToken.INNER_CLASS_PATH});
        if (listM10147.isEmpty()) {
            listM8816 = EmptyList.INSTANCE;
        } else {
            ListIterator listIterator = listM10147.listIterator(listM10147.size());
            while (listIterator.hasPrevious()) {
                if (((String) listIterator.previous()).length() != 0) {
                    listM8816 = AbstractC4343.m8816(listIterator.nextIndex() + 1, listM10147);
                    break;
                }
            }
            listM8816 = EmptyList.INSTANCE;
        }
        for (String str2 : listM8816) {
            long jM6845 = AbstractC3065.m6845(str2);
            if (jM6845 != str2.length()) {
                C5880.m11232("non-ascii hostname: ".concat(str));
                return null;
            }
            c60982.m11474((int) jM6845);
            c60982.m11498(str2);
        }
        c60982.m11474(0);
        c60982.m11491(c6098, 0L, c60982.f16656);
        c6098.m11465(i);
        c6098.m11465(1);
        String strM10128 = AbstractC5138.m10128(c6098.mo11487(c6098.f16656).base64Url(), "=", "");
        C6218 c6218M11668 = this.f16934.m11668();
        c6218M11668.m11666("dns", strM10128);
        c1245.f3619 = c6218M11668.m11664();
        return new C6195(c1245);
    }

    @Override // p015.InterfaceC6225
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final List mo11642(String str) throws Exception {
        str.getClass();
        if (C6090.f16644.m11447(str) == null) {
            throw new UnknownHostException("private hosts not resolved");
        }
        ListBuilder listBuilderM13684 = AbstractC8186.m13684();
        C6195 c6195M11641 = m11641(1, str);
        C6197 c6197 = this.f16935;
        listBuilderM13684.add(new C6174(c6197, c6195M11641));
        listBuilderM13684.add(new C6174(c6197, m11641(28, str)));
        List listBuild = listBuilderM13684.build();
        ArrayList arrayList = new ArrayList(2);
        ArrayList arrayList2 = new ArrayList(5);
        CountDownLatch countDownLatch = new CountDownLatch(listBuild.size());
        Iterator it = listBuild.iterator();
        while (it.hasNext()) {
            ((C6174) it.next()).m11616(new C0325(arrayList, countDownLatch, this, str, arrayList2));
        }
        try {
            countDownLatch.await();
        } catch (InterruptedException e) {
            arrayList.add(e);
        }
        if (!arrayList2.isEmpty()) {
            return arrayList2;
        }
        if (arrayList.isEmpty()) {
            throw new UnknownHostException(str);
        }
        Exception exc = (Exception) arrayList.get(0);
        if (exc instanceof UnknownHostException) {
            throw exc;
        }
        UnknownHostException unknownHostException = new UnknownHostException(str);
        unknownHostException.initCause(exc);
        int size = arrayList.size();
        for (int i = 1; i < size; i++) {
            AbstractC5186.m10212(unknownHostException, (Throwable) arrayList.get(i));
        }
        throw unknownHostException;
    }
}
