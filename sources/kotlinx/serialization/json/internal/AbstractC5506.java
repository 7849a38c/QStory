package kotlinx.serialization.json.internal;

import androidx.activity.AbstractC0053;
import androidx.activity.compose.C0004;
import androidx.appcompat.app.C0064;
import androidx.appcompat.app.C0107;
import androidx.appcompat.widget.C0191;
import androidx.compose.runtime.internal.C1245;
import androidx.core.view.C2242;
import io.ktor.client.plugins.AbstractC3932;
import java.lang.annotation.Annotation;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.AbstractC4394;
import kotlin.reflect.InterfaceC5092;
import kotlin.reflect.jvm.internal.types.AbstractC4921;
import kotlin.text.AbstractC5143;
import kotlinx.serialization.SerializationException;
import kotlinx.serialization.json.ClassDiscriminatorMode;
import kotlinx.serialization.json.JsonEncodingException;
import p007.AbstractC6133;
import p087.AbstractC7140;
import p088.AbstractC7155;
import p088.C7148;
import p088.InterfaceC7165;
import p088.InterfaceC7166;
import p088.InterfaceC7169;
import p089.InterfaceC7180;
import p091.C7188;
import p091.C7189;
import p091.C7192;
import p091.C7193;
import p091.C7194;
import p091.InterfaceC7187;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: kotlinx.serialization.json.internal.飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC5506 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final C5507 f15230 = new C5507();

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public static final byte m10682(char c) {
        if (c < '~') {
            return C5487.f15167[c];
        }
        return (byte) 0;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public static final InterfaceC7187 m10683(InterfaceC7187 interfaceC7187, C1245 c1245) {
        interfaceC7187.getClass();
        c1245.getClass();
        if (!AbstractC4394.m8917(interfaceC7187.getKind(), C7193.f19210)) {
            return interfaceC7187.isInline() ? m10683(interfaceC7187.mo12357(0), c1245) : interfaceC7187;
        }
        InterfaceC5092 interfaceC5092M8322 = AbstractC3932.m8322(interfaceC7187);
        if (interfaceC5092M8322 == null) {
            return interfaceC7187;
        }
        C1245.m2140(c1245, interfaceC5092M8322);
        return interfaceC7187;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static final void m10684(AbstractC7155 abstractC7155, InterfaceC7180 interfaceC7180, InterfaceC7180 interfaceC71802, String str) {
        InterfaceC7187 descriptor = interfaceC71802.getDescriptor();
        descriptor.getClass();
        abstractC7155.getClass();
        m10695(abstractC7155, descriptor);
        if (AbstractC7140.m12389(descriptor).contains(str)) {
            String strMo12356 = interfaceC7180.getDescriptor().mo12356();
            String strMo123562 = interfaceC71802.getDescriptor().mo12356();
            throw new JsonEncodingException(AbstractC0053.m146(AbstractC6133.m11551("Class '", strMo123562, "' cannot be serialized ", (abstractC7155.f19132.f19164 == ClassDiscriminatorMode.ALL_JSON_OBJECTS && AbstractC4394.m8917(strMo12356, strMo123562)) ? "in ALL_JSON_OBJECTS class discriminator mode" : AbstractC6133.m11558('\'', "as base class '", strMo12356), " because it has property name that conflicts with JSON class discriminator '"), str, "'."), strMo123562, "You can either change class discriminator in JsonConfiguration, or rename property with @SerialName annotation.");
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static final C0191 m10685(AbstractC7155 abstractC7155, String str) {
        abstractC7155.getClass();
        str.getClass();
        return new C0191(str, abstractC7155.f19132);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final JsonEncodingException m10686(InterfaceC7187 interfaceC7187) {
        interfaceC7187.getClass();
        return new JsonEncodingException("Value of type '" + interfaceC7187.mo12356() + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + interfaceC7187.getKind() + '\'', interfaceC7187.mo12356(), "Use 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final JsonEncodingException m10687(Number number, String str) {
        return new JsonEncodingException(m10692(number, str), null, "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'", 2, null);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public static final String m10688(byte b) {
        return b == 1 ? "quotation mark '\"'" : b == 2 ? "string escape sequence '\\'" : b == 4 ? "comma ','" : b == 5 ? "colon ':'" : b == 6 ? "start of the object '{'" : b == 7 ? "end of the object '}'" : b == 8 ? "start of the array '['" : b == 9 ? "end of the array ']'" : b == 10 ? "end of the input" : b == 127 ? "invalid token" : "valid token";
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public static final WriteMode m10689(AbstractC7155 abstractC7155, InterfaceC7187 interfaceC7187) {
        interfaceC7187.getClass();
        AbstractC4921 kind = interfaceC7187.getKind();
        if (kind instanceof C7189) {
            return WriteMode.POLY_OBJ;
        }
        if (AbstractC4394.m8917(kind, C7194.f19211)) {
            return WriteMode.LIST;
        }
        if (!AbstractC4394.m8917(kind, C7194.f19214)) {
            return WriteMode.OBJ;
        }
        InterfaceC7187 interfaceC7187M10683 = m10683(interfaceC7187.mo12357(0), abstractC7155.f19131);
        AbstractC4921 kind2 = interfaceC7187M10683.getKind();
        if ((kind2 instanceof C7188) || AbstractC4394.m8917(kind2, C7192.f19209)) {
            return WriteMode.MAP;
        }
        throw m10686(interfaceC7187M10683);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
    public static final void m10690(C0191 c0191, String str) {
        c0191.m679(c0191.f750 - 1, "Trailing comma before the end of JSON ".concat(str), "Trailing commas are non-complaint JSON and not allowed by default. Use 'allowTrailingComma = true' in 'Json {}' builder to support them.");
        throw null;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    public static final boolean m10691(AbstractC7155 abstractC7155, InterfaceC7187 interfaceC7187) {
        interfaceC7187.getClass();
        abstractC7155.getClass();
        if (abstractC7155.f19132.f19160) {
            return true;
        }
        List annotations = interfaceC7187.getAnnotations();
        if (annotations != null && annotations.isEmpty()) {
            return false;
        }
        Iterator it = annotations.iterator();
        while (it.hasNext()) {
            if (((Annotation) it.next()) instanceof InterfaceC7166) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public static final String m10692(Number number, String str) {
        StringBuilder sb = new StringBuilder("Unexpected special floating-point value ");
        sb.append(number);
        return AbstractC0053.m146(sb, str != null ? AbstractC0053.m156(" with key ", str, ". ") : ". ", "By default, non-finite floating point values are prohibited because they do not conform JSON specification.");
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public static final Object m10693(AbstractC7155 abstractC7155, String str, C7148 c7148, InterfaceC7180 interfaceC7180) {
        abstractC7155.getClass();
        str.getClass();
        return new C5502(abstractC7155, c7148, str, interfaceC7180.getDescriptor()).mo10644(interfaceC7180);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
    public static final CharSequence m10694(int i, CharSequence charSequence) {
        charSequence.getClass();
        if (charSequence.length() >= 200) {
            if (i != -1) {
                int i2 = i - 30;
                int i3 = i + 30;
                String str = i2 <= 0 ? "" : ".....";
                String str2 = i3 >= charSequence.length() ? "" : ".....";
                StringBuilder sbM149 = AbstractC0053.m149(str);
                if (i2 < 0) {
                    i2 = 0;
                }
                int length = charSequence.length();
                if (i3 > length) {
                    i3 = length;
                }
                sbM149.append(charSequence.subSequence(i2, i3).toString());
                sbM149.append(str2);
                return sbM149.toString();
            }
            int length2 = charSequence.length() - 60;
            if (length2 > 0) {
                return "....." + charSequence.subSequence(length2, charSequence.length()).toString();
            }
        }
        return charSequence;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public static final void m10695(AbstractC7155 abstractC7155, InterfaceC7187 interfaceC7187) {
        interfaceC7187.getClass();
        abstractC7155.getClass();
        AbstractC4394.m8917(interfaceC7187.getKind(), C7194.f19212);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public static final String m10696(AbstractC7155 abstractC7155, InterfaceC7187 interfaceC7187) {
        interfaceC7187.getClass();
        abstractC7155.getClass();
        for (Annotation annotation : interfaceC7187.getAnnotations()) {
            if (annotation instanceof InterfaceC7169) {
                return ((InterfaceC7169) annotation).discriminator();
            }
        }
        return abstractC7155.f19132.f19163;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public static final void m10697(AbstractC4921 abstractC4921) {
        abstractC4921.getClass();
        if (abstractC4921 instanceof C7192) {
            C5880.m11233("Enums cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead");
        } else if (abstractC4921 instanceof C7188) {
            C5880.m11233("Primitives cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead");
        } else if (abstractC4921 instanceof C7189) {
            C5880.m11233("Actual serializer for polymorphic cannot be polymorphic itself");
        }
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public static final int m10698(InterfaceC7187 interfaceC7187, AbstractC7155 abstractC7155, String str) throws NoSuchMethodException {
        interfaceC7187.getClass();
        abstractC7155.getClass();
        str.getClass();
        m10695(abstractC7155, interfaceC7187);
        int iMo12355 = interfaceC7187.mo12355(str);
        if (iMo12355 != -3 || !abstractC7155.f19132.f19162) {
            return iMo12355;
        }
        C2242 c2242 = abstractC7155.f19130;
        C0004 c0004 = new C0004(interfaceC7187, 9, abstractC7155);
        c2242.getClass();
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) c2242.f6536;
        Map map = (Map) concurrentHashMap.get(interfaceC7187);
        C5507 c5507 = f15230;
        Object obj = map != null ? map.get(c5507) : null;
        Object objInvoke = obj != null ? obj : null;
        if (objInvoke == null) {
            objInvoke = c0004.invoke();
            Object concurrentHashMap2 = concurrentHashMap.get(interfaceC7187);
            if (concurrentHashMap2 == null) {
                concurrentHashMap2 = new ConcurrentHashMap(2);
                concurrentHashMap.put(interfaceC7187, concurrentHashMap2);
            }
            ((Map) concurrentHashMap2).put(c5507, objInvoke);
        }
        Integer num = (Integer) ((Map) objInvoke).get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public static final int m10699(InterfaceC7187 interfaceC7187, AbstractC7155 abstractC7155, String str, String str2) throws NoSuchMethodException {
        interfaceC7187.getClass();
        abstractC7155.getClass();
        str.getClass();
        int iM10698 = m10698(interfaceC7187, abstractC7155, str);
        if (iM10698 != -3) {
            return iM10698;
        }
        throw new SerializationException(interfaceC7187.mo12356() + " does not contain element with name '" + str + '\'' + str2);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public static final void m10700(AbstractC7155 abstractC7155, C0107 c0107, InterfaceC7180 interfaceC7180, Object obj) {
        interfaceC7180.getClass();
        WriteMode writeMode = WriteMode.OBJ;
        InterfaceC7165[] interfaceC7165Arr = new InterfaceC7165[WriteMode.getEntries().size()];
        writeMode.getClass();
        new C5495(abstractC7155.f19132.f19158 ? new C5504(c0107, abstractC7155) : new C0064(c0107), abstractC7155, writeMode, interfaceC7165Arr).mo10670(interfaceC7180, obj);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public static final String m10701(String str, String str2, String str3, int i, String str4) {
        StringBuilder sb = new StringBuilder();
        if (i >= 0) {
            sb.append("Unexpected JSON token at offset " + i + ": ");
        }
        sb.append(str);
        if (str2 != null && !AbstractC5143.m10164(str2)) {
            sb.append(" at path: ");
            sb.append(str2);
        }
        if (str3 != null && !AbstractC5143.m10164(str3)) {
            sb.append("\n".concat(str3));
        }
        if (str4 != null) {
            sb.append("\nJSON input: ");
            sb.append(str4);
        }
        return sb.toString();
    }
}
