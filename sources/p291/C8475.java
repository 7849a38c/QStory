package p291;

import com.alibaba.fastjson2.JSONWriter$Feature;
import java.lang.reflect.Type;
import java.util.LinkedHashMap;
import p297.AbstractC8596;
import p297.C8592;
import p297.C8594;

/* JADX INFO: renamed from: 飘花落叶言楪子哲兰世苏.飘花落叶言子哲世苏楪兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C8475 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final LinkedHashMap f23496 = new LinkedHashMap();

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final C8592 f23497;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final String f23498;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final long f23499;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final Class f23500;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C8544 f23501;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public int f23502;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final boolean f23503;

    public C8475(C8544 c8544, Class cls, long j, String str, C8592 c8592, int i, boolean z) {
        this.f23501 = c8544;
        this.f23500 = cls;
        this.f23499 = j;
        this.f23498 = str;
        this.f23497 = c8592;
        this.f23503 = z;
        this.f23502 = i;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static void m14034(C8475 c8475, Number number, Number number2) {
        c8475.getClass();
        long jLongValue = number.longValue();
        long jLongValue2 = number2.longValue();
        C8592 c8592 = c8475.f23497;
        if (jLongValue == jLongValue2) {
            c8592.m14182(number);
            return;
        }
        C8594 c8594 = new C8594();
        C8594 c85942 = new C8594();
        c8592.m14163(c8475.m14042("NAME_DIRECT"));
        c8592.m14172(c8594);
        c8592.m14182(number);
        c8592.m14176(c85942);
        c8592.m14137(c8594);
        c8592.m14182(number2);
        c8592.m14137(c85942);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static void m14035(C8475 c8475, int i, Class cls) {
        boolean zStartsWith = cls.getName().startsWith("java");
        C8592 c8592 = c8475.f23497;
        if (zStartsWith) {
            c8592.m14133(cls);
            return;
        }
        c8592.m14161(0);
        c8592.m14178(c8475.f23498, C8474.m14014(i), AbstractC8596.f23990);
        c8592.m14178(AbstractC8596.f24000, "fieldClass", "Ljava/lang/Class;");
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static void m14036(C8475 c8475, int i, Type type) {
        C8592 c8592 = c8475.f23497;
        if ((type instanceof Class) && type.getTypeName().startsWith("java")) {
            c8592.m14133((Class) type);
            return;
        }
        c8592.m14161(0);
        c8592.m14178(c8475.f23498, C8474.m14014(i), AbstractC8596.f23990);
        c8592.m14178(AbstractC8596.f24000, "fieldType", "Ljava/lang/reflect/Type;");
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public final void m14037(long j, C8594 c8594) {
        int iM14043 = m14043("CONTEXT_FEATURES");
        C8592 c8592 = this.f23497;
        c8592.m14145(iM14043);
        c8592.m14132(j);
        c8592.m14148();
        c8592.m14146();
        c8592.m14147();
        if (c8594 != null) {
            c8592.m14172(c8594);
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final void m14038(long j, long j2, C8594 c8594) {
        int iM14043 = m14043("CONTEXT_FEATURES");
        C8592 c8592 = this.f23497;
        c8592.m14145(iM14043);
        c8592.m14132(j);
        c8592.m14155();
        c8592.m14132(j2);
        c8592.m14148();
        c8592.m14146();
        c8592.m14147();
        c8592.m14172(c8594);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final boolean m14039() {
        return (this.f23499 & 144115188075855872L) != 0;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public final void m14040(boolean z) {
        C8594 c8594 = new C8594();
        C8594 c85942 = new C8594();
        C8592 c8592 = this.f23497;
        c8592.m14161(1);
        String str = AbstractC8596.f24002;
        c8592.m14165(str, "getFeatures", "()J");
        c8592.m14154(m14043("CONTEXT_FEATURES"));
        if (z) {
            C8594 c85943 = new C8594();
            C8594 c85944 = new C8594();
            c8592.m14161(1);
            c8592.m14178(str, "symbolTable", C8474.f23489);
            c8592.m14170(c85943);
            c8592.m14145(m14043("CONTEXT_FEATURES"));
            c8592.m14132(JSONWriter$Feature.WriteNameAsSymbol.mask);
            c8592.m14148();
            c8592.m14146();
            c8592.m14147();
            c8592.m14173(c85943);
            c8592.m14135(4);
            c8592.m14176(c85944);
            c8592.m14137(c85943);
            c8592.m14135(3);
            c8592.m14137(c85944);
            c8592.m14149(m14043("NAME_DIRECT"));
        } else {
            C8594 c85945 = new C8594();
            C8594 c85946 = new C8594();
            c8592.m14161(1);
            c8592.m14178(str, "useSingleQuote", "Z");
            c8592.m14173(c85945);
            c8592.m14145(m14043("CONTEXT_FEATURES"));
            c8592.m14132(JSONWriter$Feature.UnquoteFieldName.mask | JSONWriter$Feature.UseSingleQuotes.mask);
            c8592.m14148();
            c8592.m14146();
            c8592.m14147();
            c8592.m14173(c85945);
            c8592.m14135(4);
            c8592.m14176(c85946);
            c8592.m14137(c85945);
            c8592.m14135(3);
            c8592.m14137(c85946);
            c8592.m14149(m14043("NAME_DIRECT"));
        }
        long j = JSONWriter$Feature.NotWriteDefaultValue.mask;
        int iM14042 = m14042("WRITE_DEFAULT_VALUE");
        c8592.m14145(m14043("CONTEXT_FEATURES"));
        c8592.m14132(j);
        c8592.m14148();
        c8592.m14146();
        c8592.m14147();
        c8592.m14149(iM14042);
        c8592.m14163(m14042("WRITE_DEFAULT_VALUE"));
        c8592.m14172(c8594);
        c8592.m14135(3);
        c8592.m14149(m14042("WRITE_NULLS"));
        c8592.m14176(c85942);
        c8592.m14137(c8594);
        long j2 = JSONWriter$Feature.WriteNulls.mask | JSONWriter$Feature.NullAsDefaultValue.mask;
        int iM140422 = m14042("WRITE_NULLS");
        c8592.m14145(m14043("CONTEXT_FEATURES"));
        c8592.m14132(j2);
        c8592.m14148();
        c8592.m14146();
        c8592.m14147();
        c8592.m14149(iM140422);
        c8592.m14137(c85942);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public final void m14041(long j, C8594 c8594, C8594 c85942) {
        int iM14043 = m14043("CONTEXT_FEATURES");
        C8592 c8592 = this.f23497;
        c8592.m14145(iM14043);
        c8592.m14132(j);
        c8592.m14148();
        c8592.m14146();
        c8592.m14147();
        c8592.m14172(c85942);
        c8592.m14176(c8594);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public final int m14042(Object obj) {
        LinkedHashMap linkedHashMap = this.f23496;
        Integer numValueOf = (Integer) linkedHashMap.get(obj);
        if (numValueOf == null) {
            numValueOf = Integer.valueOf(this.f23502);
            linkedHashMap.put(obj, numValueOf);
            if (obj == Long.TYPE || obj == Double.TYPE) {
                this.f23502 += 2;
            } else {
                this.f23502++;
            }
        }
        return numValueOf.intValue();
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public final int m14043(String str) {
        LinkedHashMap linkedHashMap = this.f23496;
        Integer numValueOf = (Integer) linkedHashMap.get(str);
        if (numValueOf == null) {
            numValueOf = Integer.valueOf(this.f23502);
            linkedHashMap.put(str, numValueOf);
            this.f23502 += 2;
        }
        return numValueOf.intValue();
    }
}
