package io.ktor.client.plugins.cache;

import java.util.Iterator;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.AbstractC4394;
import kotlin.text.AbstractC5137;
import p236.C8115;
import p236.C8118;

/* JADX INFO: renamed from: io.ktor.client.plugins.cache.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3893 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static final C8118 f12092;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final C8118 f12093;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C8118 f12094;

    static {
        Object next;
        Object next2;
        String str;
        Double dM10122;
        String str2;
        Double dM101222;
        EmptyList emptyList = EmptyList.INSTANCE;
        emptyList.getClass();
        Iterator<E> it = emptyList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (AbstractC4394.m8917(((C8115) next).f22417, "q")) {
                    break;
                }
            }
        }
        C8115 c8115 = (C8115) next;
        if (c8115 != null && (str2 = c8115.f22416) != null && (dM101222 = AbstractC5137.m10122(str2)) != null) {
            double dDoubleValue = dM101222.doubleValue();
            if (0.0d > dDoubleValue || dDoubleValue > 1.0d) {
            }
        }
        f12094 = new C8118("no-cache");
        EmptyList emptyList2 = EmptyList.INSTANCE;
        emptyList2.getClass();
        Iterator<E> it2 = emptyList2.iterator();
        while (true) {
            if (!it2.hasNext()) {
                next2 = null;
                break;
            } else {
                next2 = it2.next();
                if (AbstractC4394.m8917(((C8115) next2).f22417, "q")) {
                    break;
                }
            }
        }
        C8115 c81152 = (C8115) next2;
        if (c81152 != null && (str = c81152.f22416) != null && (dM10122 = AbstractC5137.m10122(str)) != null) {
            double dDoubleValue2 = dM10122.doubleValue();
            if (0.0d > dDoubleValue2 || dDoubleValue2 <= 1.0d) {
            }
        }
        f12093 = new C8118("only-if-cached");
        f12092 = new C8118("must-revalidate");
    }
}
