package kotlin.reflect.jvm.internal.impl.km;

import androidx.appcompat.widget.C0137;
import androidx.collection.C0276;
import androidx.compose.animation.core.C0325;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.AbstractC4344;
import kotlin.enums.InterfaceC4364;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.reflect.InterfaceC5087;
import kotlin.reflect.jvm.internal.impl.km.internal.AbstractC4512;
import kotlin.reflect.jvm.internal.impl.km.internal.C4511;
import p070.AbstractC6895;
import p070.C6897;
import p070.C6898;

/* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.km.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4544 {

    /* JADX INFO: renamed from: 飘花落叶言子世楪兰苏哲, reason: contains not printable characters */
    public static final C0137 f13249;

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲兰苏, reason: contains not printable characters */
    public static final C0137 f13250;

    /* JADX INFO: renamed from: 飘花落叶言子世楪哲苏兰, reason: contains not printable characters */
    public static final C0137 f13251;

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏兰哲, reason: contains not printable characters */
    public static final C0137 f13252;

    /* JADX INFO: renamed from: 飘花落叶言子世楪苏哲兰, reason: contains not printable characters */
    public static final C0137 f13253;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public static final C0137 f13254;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public static final C0137 f13255;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public static final C0325 f13256;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public static final C0325 f13257;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final C0325 f13258;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final /* synthetic */ InterfaceC5087[] f13259 = {new MutablePropertyReference1Impl(AbstractC4544.class, "hasAnnotations", "getHasAnnotations(Lkotlin/metadata/KmClass;)Z", 1), new MutablePropertyReference1Impl(AbstractC4544.class, "hasAnnotations", "getHasAnnotations(Lkotlin/metadata/KmConstructor;)Z", 1), new MutablePropertyReference1Impl(AbstractC4544.class, "hasAnnotations", "getHasAnnotations(Lkotlin/metadata/KmFunction;)Z", 1), new MutablePropertyReference1Impl(AbstractC4544.class, "hasAnnotations", "getHasAnnotations(Lkotlin/metadata/KmProperty;)Z", 1), new MutablePropertyReference1Impl(AbstractC4544.class, "hasAnnotations", "getHasAnnotations(Lkotlin/metadata/KmPropertyAccessorAttributes;)Z", 1), new MutablePropertyReference1Impl(AbstractC4544.class, "hasAnnotations", "getHasAnnotations(Lkotlin/metadata/KmValueParameter;)Z", 1), new MutablePropertyReference1Impl(AbstractC4544.class, "hasAnnotations", "getHasAnnotations(Lkotlin/metadata/KmTypeAlias;)Z", 1), new MutablePropertyReference1Impl(AbstractC4544.class, "modality", "getModality(Lkotlin/metadata/KmClass;)Lkotlin/metadata/Modality;", 1), new MutablePropertyReference1Impl(AbstractC4544.class, "visibility", "getVisibility(Lkotlin/metadata/KmClass;)Lkotlin/metadata/Visibility;", 1), new MutablePropertyReference1Impl(AbstractC4544.class, "kind", "getKind(Lkotlin/metadata/KmClass;)Lkotlin/metadata/ClassKind;", 1), new MutablePropertyReference1Impl(AbstractC4544.class, "isInner", "isInner(Lkotlin/metadata/KmClass;)Z", 1), new MutablePropertyReference1Impl(AbstractC4544.class, "isData", "isData(Lkotlin/metadata/KmClass;)Z", 1), new MutablePropertyReference1Impl(AbstractC4544.class, "isExternal", "isExternal(Lkotlin/metadata/KmClass;)Z", 1), new MutablePropertyReference1Impl(AbstractC4544.class, "isExpect", "isExpect(Lkotlin/metadata/KmClass;)Z", 1), new MutablePropertyReference1Impl(AbstractC4544.class, "isValue", "isValue(Lkotlin/metadata/KmClass;)Z", 1), new MutablePropertyReference1Impl(AbstractC4544.class, "isFunInterface", "isFunInterface(Lkotlin/metadata/KmClass;)Z", 1), new MutablePropertyReference1Impl(AbstractC4544.class, "hasEnumEntries", "getHasEnumEntries(Lkotlin/metadata/KmClass;)Z", 1), new MutablePropertyReference1Impl(AbstractC4544.class, "visibility", "getVisibility(Lkotlin/metadata/KmConstructor;)Lkotlin/metadata/Visibility;", 1), new MutablePropertyReference1Impl(AbstractC4544.class, "isSecondary", "isSecondary(Lkotlin/metadata/KmConstructor;)Z", 1), new MutablePropertyReference1Impl(AbstractC4544.class, "hasNonStableParameterNames", "getHasNonStableParameterNames(Lkotlin/metadata/KmConstructor;)Z", 1), new MutablePropertyReference1Impl(AbstractC4544.class, "returnValueStatus", "getReturnValueStatus(Lkotlin/metadata/KmConstructor;)Lkotlin/metadata/ReturnValueStatus;", 1), new MutablePropertyReference1Impl(AbstractC4544.class, "kind", "getKind(Lkotlin/metadata/KmFunction;)Lkotlin/metadata/MemberKind;", 1), new MutablePropertyReference1Impl(AbstractC4544.class, "visibility", "getVisibility(Lkotlin/metadata/KmFunction;)Lkotlin/metadata/Visibility;", 1), new MutablePropertyReference1Impl(AbstractC4544.class, "modality", "getModality(Lkotlin/metadata/KmFunction;)Lkotlin/metadata/Modality;", 1), new MutablePropertyReference1Impl(AbstractC4544.class, "isOperator", "isOperator(Lkotlin/metadata/KmFunction;)Z", 1), new MutablePropertyReference1Impl(AbstractC4544.class, "isInfix", "isInfix(Lkotlin/metadata/KmFunction;)Z", 1), new MutablePropertyReference1Impl(AbstractC4544.class, "isInline", "isInline(Lkotlin/metadata/KmFunction;)Z", 1), new MutablePropertyReference1Impl(AbstractC4544.class, "isTailrec", "isTailrec(Lkotlin/metadata/KmFunction;)Z", 1), new MutablePropertyReference1Impl(AbstractC4544.class, "isExternal", "isExternal(Lkotlin/metadata/KmFunction;)Z", 1), new MutablePropertyReference1Impl(AbstractC4544.class, "isSuspend", "isSuspend(Lkotlin/metadata/KmFunction;)Z", 1), new MutablePropertyReference1Impl(AbstractC4544.class, "isExpect", "isExpect(Lkotlin/metadata/KmFunction;)Z", 1), new MutablePropertyReference1Impl(AbstractC4544.class, "hasNonStableParameterNames", "getHasNonStableParameterNames(Lkotlin/metadata/KmFunction;)Z", 1), new MutablePropertyReference1Impl(AbstractC4544.class, "returnValueStatus", "getReturnValueStatus(Lkotlin/metadata/KmFunction;)Lkotlin/metadata/ReturnValueStatus;", 1), new MutablePropertyReference1Impl(AbstractC4544.class, "visibility", "getVisibility(Lkotlin/metadata/KmProperty;)Lkotlin/metadata/Visibility;", 1), new MutablePropertyReference1Impl(AbstractC4544.class, "modality", "getModality(Lkotlin/metadata/KmProperty;)Lkotlin/metadata/Modality;", 1), new MutablePropertyReference1Impl(AbstractC4544.class, "kind", "getKind(Lkotlin/metadata/KmProperty;)Lkotlin/metadata/MemberKind;", 1), new MutablePropertyReference1Impl(AbstractC4544.class, "isVar", "isVar(Lkotlin/metadata/KmProperty;)Z", 1), new MutablePropertyReference1Impl(AbstractC4544.class, "isConst", "isConst(Lkotlin/metadata/KmProperty;)Z", 1), new MutablePropertyReference1Impl(AbstractC4544.class, "isLateinit", "isLateinit(Lkotlin/metadata/KmProperty;)Z", 1), new MutablePropertyReference1Impl(AbstractC4544.class, "hasConstant", "getHasConstant(Lkotlin/metadata/KmProperty;)Z", 1), new MutablePropertyReference1Impl(AbstractC4544.class, "isExternal", "isExternal(Lkotlin/metadata/KmProperty;)Z", 1), new MutablePropertyReference1Impl(AbstractC4544.class, "isDelegated", "isDelegated(Lkotlin/metadata/KmProperty;)Z", 1), new MutablePropertyReference1Impl(AbstractC4544.class, "isExpect", "isExpect(Lkotlin/metadata/KmProperty;)Z", 1), new MutablePropertyReference1Impl(AbstractC4544.class, "returnValueStatus", "getReturnValueStatus(Lkotlin/metadata/KmProperty;)Lkotlin/metadata/ReturnValueStatus;", 1), new MutablePropertyReference1Impl(AbstractC4544.class, "visibility", "getVisibility(Lkotlin/metadata/KmPropertyAccessorAttributes;)Lkotlin/metadata/Visibility;", 1), new MutablePropertyReference1Impl(AbstractC4544.class, "modality", "getModality(Lkotlin/metadata/KmPropertyAccessorAttributes;)Lkotlin/metadata/Modality;", 1), new MutablePropertyReference1Impl(AbstractC4544.class, "isNotDefault", "isNotDefault(Lkotlin/metadata/KmPropertyAccessorAttributes;)Z", 1), new MutablePropertyReference1Impl(AbstractC4544.class, "isExternal", "isExternal(Lkotlin/metadata/KmPropertyAccessorAttributes;)Z", 1), new MutablePropertyReference1Impl(AbstractC4544.class, "isInline", "isInline(Lkotlin/metadata/KmPropertyAccessorAttributes;)Z", 1), new MutablePropertyReference1Impl(AbstractC4544.class, "isNullable", "isNullable(Lkotlin/metadata/KmType;)Z", 1), new MutablePropertyReference1Impl(AbstractC4544.class, "isSuspend", "isSuspend(Lkotlin/metadata/KmType;)Z", 1), new MutablePropertyReference1Impl(AbstractC4544.class, "isDefinitelyNonNull", "isDefinitelyNonNull(Lkotlin/metadata/KmType;)Z", 1), new MutablePropertyReference1Impl(AbstractC4544.class, "isReified", "isReified(Lkotlin/metadata/KmTypeParameter;)Z", 1), new MutablePropertyReference1Impl(AbstractC4544.class, "visibility", "getVisibility(Lkotlin/metadata/KmTypeAlias;)Lkotlin/metadata/Visibility;", 1), new MutablePropertyReference1Impl(AbstractC4544.class, "declaresDefaultValue", "getDeclaresDefaultValue(Lkotlin/metadata/KmValueParameter;)Z", 1), new MutablePropertyReference1Impl(AbstractC4544.class, "isCrossinline", "isCrossinline(Lkotlin/metadata/KmValueParameter;)Z", 1), new MutablePropertyReference1Impl(AbstractC4544.class, "isNoinline", "isNoinline(Lkotlin/metadata/KmValueParameter;)Z", 1), new MutablePropertyReference1Impl(AbstractC4544.class, "isNegated", "isNegated(Lkotlin/metadata/KmEffectExpression;)Z", 1), new MutablePropertyReference1Impl(AbstractC4544.class, "isNullCheckPredicate", "isNullCheckPredicate(Lkotlin/metadata/KmEffectExpression;)Z", 1)};

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
    public static final C0137 f13260;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰世苏哲, reason: contains not printable characters */
    public static final C0137 f13261;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
    public static final C0137 f13262;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰哲苏世, reason: contains not printable characters */
    public static final C0137 f13263;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏世哲, reason: contains not printable characters */
    public static final C0325 f13264;

    /* JADX INFO: renamed from: 飘花落叶言子楪兰苏哲世, reason: contains not printable characters */
    public static final C0325 f13265;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
    public static final C0137 f13266;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲世苏兰, reason: contains not printable characters */
    public static final C0137 f13267;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public static final C0137 f13268;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
    public static final C0137 f13269;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏世兰, reason: contains not printable characters */
    public static final C0325 f13270;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public static final C0325 f13271;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public static final C0325 f13272;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public static final C0325 f13273;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰世哲, reason: contains not printable characters */
    public static final C0137 f13274;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏兰哲世, reason: contains not printable characters */
    public static final C0137 f13275;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public static final C0325 f13276;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public static final C0137 f13277;

    static {
        C6898 c6898 = AbstractC6895.f18386;
        c6898.getClass();
        AbstractC4512.m9130(new C4511(c6898, 1));
        AbstractC4512.m9129(new C4511(c6898, 1));
        AbstractC4512.m9128(new C4511(c6898, 1));
        AbstractC4512.m9132(new C4511(c6898, 1));
        AbstractC4512.m9125(new C4511(c6898, 1));
        AbstractC4512.m9133(new C4511(c6898, 1));
        AbstractC4512.m9135(new C4511(c6898, 1));
        f13258 = AbstractC4512.m9126(new MutablePropertyReference1Impl() { // from class: kotlin.reflect.jvm.internal.impl.km.Attributes$modality$2
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.jvm.internal.MutablePropertyReference1, kotlin.reflect.InterfaceC5101
            public Object get(Object obj) {
                return Integer.valueOf(((C4548) obj).f13285);
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.jvm.internal.MutablePropertyReference1, kotlin.reflect.InterfaceC5111
            public void set(Object obj, Object obj2) {
                ((C4548) obj).f13285 = ((Number) obj2).intValue();
            }
        });
        f13257 = AbstractC4512.m9134(new MutablePropertyReference1Impl() { // from class: kotlin.reflect.jvm.internal.impl.km.Attributes$visibility$2
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.jvm.internal.MutablePropertyReference1, kotlin.reflect.InterfaceC5101
            public Object get(Object obj) {
                return Integer.valueOf(((C4548) obj).f13285);
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.jvm.internal.MutablePropertyReference1, kotlin.reflect.InterfaceC5111
            public void set(Object obj, Object obj2) {
                ((C4548) obj).f13285 = ((Number) obj2).intValue();
            }
        });
        Attributes$kind$2 attributes$kind$2 = new MutablePropertyReference1Impl() { // from class: kotlin.reflect.jvm.internal.impl.km.Attributes$kind$2
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.jvm.internal.MutablePropertyReference1, kotlin.reflect.InterfaceC5101
            public Object get(Object obj) {
                return Integer.valueOf(((C4548) obj).f13285);
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.jvm.internal.MutablePropertyReference1, kotlin.reflect.InterfaceC5111
            public void set(Object obj, Object obj2) {
                ((C4548) obj).f13285 = ((Number) obj2).intValue();
            }
        };
        C6897 c6897 = AbstractC6895.f18383;
        c6897.getClass();
        InterfaceC4364 entries = ClassKind.getEntries();
        InterfaceC4364 entries2 = ClassKind.getEntries();
        ArrayList arrayList = new ArrayList(AbstractC4344.m8832(entries2, 10));
        Iterator<E> it = entries2.iterator();
        while (it.hasNext()) {
            arrayList.add(((ClassKind) it.next()).getFlag$kotlin_metadata());
        }
        f13256 = new C0325(attributes$kind$2, c6897, entries, arrayList);
        C6898 c68982 = AbstractC6895.f18402;
        c68982.getClass();
        f13255 = AbstractC4512.m9130(new C4511(c68982, 1));
        C6898 c68983 = AbstractC6895.f18401;
        c68983.getClass();
        AbstractC4512.m9130(new C4511(c68983, 1));
        C6898 c68984 = AbstractC6895.f18405;
        c68984.getClass();
        AbstractC4512.m9130(new C4511(c68984, 1));
        C6898 c68985 = AbstractC6895.f18406;
        c68985.getClass();
        AbstractC4512.m9130(new C4511(c68985, 1));
        C6898 c68986 = AbstractC6895.f18403;
        c68986.getClass();
        f13254 = AbstractC4512.m9130(new C4511(c68986, 1));
        C6898 c68987 = AbstractC6895.f18404;
        c68987.getClass();
        AbstractC4512.m9130(new C4511(c68987, 1));
        C6898 c68988 = AbstractC6895.f18396;
        c68988.getClass();
        AbstractC4512.m9130(new C4511(c68988, 1));
        f13273 = AbstractC4512.m9134(new MutablePropertyReference1Impl() { // from class: kotlin.reflect.jvm.internal.impl.km.Attributes$visibility$6
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.jvm.internal.MutablePropertyReference1, kotlin.reflect.InterfaceC5101
            public Object get(Object obj) {
                return Integer.valueOf(((C4529) obj).f13195);
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.jvm.internal.MutablePropertyReference1, kotlin.reflect.InterfaceC5111
            public void set(Object obj, Object obj2) {
                ((C4529) obj).f13195 = ((Number) obj2).intValue();
            }
        });
        C6898 c68989 = AbstractC6895.f18395;
        c68989.getClass();
        AbstractC4512.m9129(new C4511(c68989, 1));
        C6898 c689810 = AbstractC6895.f18399;
        c689810.getClass();
        AbstractC4512.m9129(new C4511(c689810, 1));
        Attributes$returnValueStatus$2 attributes$returnValueStatus$2 = new MutablePropertyReference1Impl() { // from class: kotlin.reflect.jvm.internal.impl.km.Attributes$returnValueStatus$2
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.jvm.internal.MutablePropertyReference1, kotlin.reflect.InterfaceC5101
            public Object get(Object obj) {
                return Integer.valueOf(((C4529) obj).f13195);
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.jvm.internal.MutablePropertyReference1, kotlin.reflect.InterfaceC5111
            public void set(Object obj, Object obj2) {
                ((C4529) obj).f13195 = ((Number) obj2).intValue();
            }
        };
        C6897 c68972 = AbstractC6895.f18400;
        c68972.getClass();
        AbstractC4512.m9131(attributes$returnValueStatus$2, c68972);
        AbstractC4512.m9127(new MutablePropertyReference1Impl() { // from class: kotlin.reflect.jvm.internal.impl.km.Attributes$kind$7
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.jvm.internal.MutablePropertyReference1, kotlin.reflect.InterfaceC5101
            public Object get(Object obj) {
                return Integer.valueOf(((C4537) obj).f13233);
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.jvm.internal.MutablePropertyReference1, kotlin.reflect.InterfaceC5111
            public void set(Object obj, Object obj2) {
                ((C4537) obj).f13233 = ((Number) obj2).intValue();
            }
        });
        f13272 = AbstractC4512.m9134(new MutablePropertyReference1Impl() { // from class: kotlin.reflect.jvm.internal.impl.km.Attributes$visibility$10
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.jvm.internal.MutablePropertyReference1, kotlin.reflect.InterfaceC5101
            public Object get(Object obj) {
                return Integer.valueOf(((C4537) obj).f13233);
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.jvm.internal.MutablePropertyReference1, kotlin.reflect.InterfaceC5111
            public void set(Object obj, Object obj2) {
                ((C4537) obj).f13233 = ((Number) obj2).intValue();
            }
        });
        f13276 = AbstractC4512.m9126(new MutablePropertyReference1Impl() { // from class: kotlin.reflect.jvm.internal.impl.km.Attributes$modality$6
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.jvm.internal.MutablePropertyReference1, kotlin.reflect.InterfaceC5101
            public Object get(Object obj) {
                return Integer.valueOf(((C4537) obj).f13233);
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.jvm.internal.MutablePropertyReference1, kotlin.reflect.InterfaceC5111
            public void set(Object obj, Object obj2) {
                ((C4537) obj).f13233 = ((Number) obj2).intValue();
            }
        });
        C6898 c689811 = AbstractC6895.f18398;
        c689811.getClass();
        f13277 = AbstractC4512.m9128(new C4511(c689811, 1));
        C6898 c689812 = AbstractC6895.f18390;
        c689812.getClass();
        f13274 = AbstractC4512.m9128(new C4511(c689812, 1));
        C6898 c689813 = AbstractC6895.f18389;
        c689813.getClass();
        f13275 = AbstractC4512.m9128(new C4511(c689813, 1));
        C6898 c689814 = AbstractC6895.f18393;
        c689814.getClass();
        AbstractC4512.m9128(new C4511(c689814, 1));
        C6898 c689815 = AbstractC6895.f18394;
        c689815.getClass();
        f13267 = AbstractC4512.m9128(new C4511(c689815, 1));
        C6898 c689816 = AbstractC6895.f18391;
        c689816.getClass();
        f13266 = AbstractC4512.m9128(new C4511(c689816, 1));
        C6898 c689817 = AbstractC6895.f18392;
        c689817.getClass();
        AbstractC4512.m9128(new C4511(c689817, 1));
        C6898 c689818 = AbstractC6895.f18376;
        c689818.getClass();
        AbstractC4512.m9128(new C4511(c689818, 1));
        Attributes$returnValueStatus$6 attributes$returnValueStatus$6 = new MutablePropertyReference1Impl() { // from class: kotlin.reflect.jvm.internal.impl.km.Attributes$returnValueStatus$6
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.jvm.internal.MutablePropertyReference1, kotlin.reflect.InterfaceC5101
            public Object get(Object obj) {
                return Integer.valueOf(((C4537) obj).f13233);
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.jvm.internal.MutablePropertyReference1, kotlin.reflect.InterfaceC5111
            public void set(Object obj, Object obj2) {
                ((C4537) obj).f13233 = ((Number) obj2).intValue();
            }
        };
        C6897 c68973 = AbstractC6895.f18375;
        c68973.getClass();
        AbstractC4512.m9131(attributes$returnValueStatus$6, c68973);
        f13270 = AbstractC4512.m9134(new MutablePropertyReference1Impl() { // from class: kotlin.reflect.jvm.internal.impl.km.Attributes$visibility$14
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.jvm.internal.MutablePropertyReference1, kotlin.reflect.InterfaceC5101
            public Object get(Object obj) {
                return Integer.valueOf(((C4535) obj).f13214);
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.jvm.internal.MutablePropertyReference1, kotlin.reflect.InterfaceC5111
            public void set(Object obj, Object obj2) {
                ((C4535) obj).f13214 = ((Number) obj2).intValue();
            }
        });
        f13271 = AbstractC4512.m9126(new MutablePropertyReference1Impl() { // from class: kotlin.reflect.jvm.internal.impl.km.Attributes$modality$10
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.jvm.internal.MutablePropertyReference1, kotlin.reflect.InterfaceC5101
            public Object get(Object obj) {
                return Integer.valueOf(((C4535) obj).f13214);
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.jvm.internal.MutablePropertyReference1, kotlin.reflect.InterfaceC5111
            public void set(Object obj, Object obj2) {
                ((C4535) obj).f13214 = ((Number) obj2).intValue();
            }
        });
        AbstractC4512.m9127(new MutablePropertyReference1Impl() { // from class: kotlin.reflect.jvm.internal.impl.km.Attributes$kind$11
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.jvm.internal.MutablePropertyReference1, kotlin.reflect.InterfaceC5101
            public Object get(Object obj) {
                return Integer.valueOf(((C4535) obj).f13214);
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.jvm.internal.MutablePropertyReference1, kotlin.reflect.InterfaceC5111
            public void set(Object obj, Object obj2) {
                ((C4535) obj).f13214 = ((Number) obj2).intValue();
            }
        });
        C6898 c689819 = AbstractC6895.f18374;
        c689819.getClass();
        f13268 = AbstractC4512.m9132(new C4511(c689819, 1));
        C6898 c689820 = AbstractC6895.f18371;
        c689820.getClass();
        f13269 = AbstractC4512.m9132(new C4511(c689820, 1));
        C6898 c689821 = AbstractC6895.f18382;
        c689821.getClass();
        f13261 = AbstractC4512.m9132(new C4511(c689821, 1));
        C6898 c689822 = AbstractC6895.f18381;
        c689822.getClass();
        AbstractC4512.m9132(new C4511(c689822, 1));
        C6898 c689823 = AbstractC6895.f18380;
        c689823.getClass();
        AbstractC4512.m9132(new C4511(c689823, 1));
        C6898 c689824 = AbstractC6895.f18379;
        c689824.getClass();
        f13260 = AbstractC4512.m9132(new C4511(c689824, 1));
        C6898 c689825 = AbstractC6895.f18378;
        c689825.getClass();
        AbstractC4512.m9132(new C4511(c689825, 1));
        Attributes$returnValueStatus$10 attributes$returnValueStatus$10 = new MutablePropertyReference1Impl() { // from class: kotlin.reflect.jvm.internal.impl.km.Attributes$returnValueStatus$10
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.jvm.internal.MutablePropertyReference1, kotlin.reflect.InterfaceC5101
            public Object get(Object obj) {
                return Integer.valueOf(((C4535) obj).f13214);
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.jvm.internal.MutablePropertyReference1, kotlin.reflect.InterfaceC5111
            public void set(Object obj, Object obj2) {
                ((C4535) obj).f13214 = ((Number) obj2).intValue();
            }
        };
        C6897 c68974 = AbstractC6895.f18377;
        c68974.getClass();
        AbstractC4512.m9131(attributes$returnValueStatus$10, c68974);
        f13264 = AbstractC4512.m9134(new MutablePropertyReference1Impl() { // from class: kotlin.reflect.jvm.internal.impl.km.Attributes$visibility$18
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.jvm.internal.MutablePropertyReference1, kotlin.reflect.InterfaceC5101
            public Object get(Object obj) {
                return Integer.valueOf(((C4534) obj).f13207);
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.jvm.internal.MutablePropertyReference1, kotlin.reflect.InterfaceC5111
            public void set(Object obj, Object obj2) {
                ((C4534) obj).f13207 = ((Number) obj2).intValue();
            }
        });
        f13265 = AbstractC4512.m9126(new MutablePropertyReference1Impl() { // from class: kotlin.reflect.jvm.internal.impl.km.Attributes$modality$14
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.jvm.internal.MutablePropertyReference1, kotlin.reflect.InterfaceC5101
            public Object get(Object obj) {
                return Integer.valueOf(((C4534) obj).f13207);
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.jvm.internal.MutablePropertyReference1, kotlin.reflect.InterfaceC5111
            public void set(Object obj, Object obj2) {
                ((C4534) obj).f13207 = ((Number) obj2).intValue();
            }
        });
        C6898 c689826 = AbstractC6895.f18369;
        c689826.getClass();
        AbstractC4512.m9125(new C4511(c689826, 1));
        C6898 c689827 = AbstractC6895.f18365;
        c689827.getClass();
        f13262 = AbstractC4512.m9125(new C4511(c689827, 1));
        C6898 c689828 = AbstractC6895.f18366;
        c689828.getClass();
        f13263 = AbstractC4512.m9125(new C4511(c689828, 1));
        f13253 = AbstractC4512.m9136(new C4511(0, 1, 1));
        C6898 c689829 = AbstractC6895.f18388;
        f13252 = AbstractC4512.m9136(new C4511(c689829.f18408 + 1, c689829.f18407, 1));
        C6898 c689830 = AbstractC6895.f18387;
        f13251 = AbstractC4512.m9136(new C4511(c689830.f18408 + 1, c689830.f18407, 1));
        f13250 = new C0137(new MutablePropertyReference1Impl() { // from class: kotlin.reflect.jvm.internal.impl.km.Attributes$isReified$2
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.jvm.internal.MutablePropertyReference1, kotlin.reflect.InterfaceC5101
            public Object get(Object obj) {
                return Integer.valueOf(((C4523) obj).f13175);
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.jvm.internal.MutablePropertyReference1, kotlin.reflect.InterfaceC5111
            public void set(Object obj, Object obj2) {
                ((C4523) obj).f13175 = ((Number) obj2).intValue();
            }
        }, new C4511(0, 1, 1));
        AbstractC4512.m9134(new MutablePropertyReference1Impl() { // from class: kotlin.reflect.jvm.internal.impl.km.Attributes$visibility$22
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.jvm.internal.MutablePropertyReference1, kotlin.reflect.InterfaceC5101
            public Object get(Object obj) {
                return Integer.valueOf(((C4524) obj).f13179);
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.jvm.internal.MutablePropertyReference1, kotlin.reflect.InterfaceC5111
            public void set(Object obj, Object obj2) {
                ((C4524) obj).f13179 = ((Number) obj2).intValue();
            }
        });
        C6898 c689831 = AbstractC6895.f18368;
        c689831.getClass();
        f13249 = AbstractC4512.m9133(new C4511(c689831, 1));
        C6898 c689832 = AbstractC6895.f18367;
        c689832.getClass();
        AbstractC4512.m9133(new C4511(c689832, 1));
        C6898 c689833 = AbstractC6895.f18370;
        c689833.getClass();
        AbstractC4512.m9133(new C4511(c689833, 1));
        Attributes$isNegated$2 attributes$isNegated$2 = new MutablePropertyReference1Impl() { // from class: kotlin.reflect.jvm.internal.impl.km.Attributes$isNegated$2
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.jvm.internal.MutablePropertyReference1, kotlin.reflect.InterfaceC5101
            public Object get(Object obj) {
                return Integer.valueOf(((C4527) obj).f13190);
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.jvm.internal.MutablePropertyReference1, kotlin.reflect.InterfaceC5111
            public void set(Object obj, Object obj2) {
                ((C4527) obj).f13190 = ((Number) obj2).intValue();
            }
        };
        C6898 c689834 = AbstractC6895.f18363;
        c689834.getClass();
        C4511 c4511 = new C4511(c689834, 1);
        attributes$isNegated$2.getClass();
        if (c4511.f13152 != 1) {
            C0276.m848(c4511, "BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", " was passed");
            return;
        }
        Attributes$isNullCheckPredicate$2 attributes$isNullCheckPredicate$2 = new MutablePropertyReference1Impl() { // from class: kotlin.reflect.jvm.internal.impl.km.Attributes$isNullCheckPredicate$2
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.jvm.internal.MutablePropertyReference1, kotlin.reflect.InterfaceC5101
            public Object get(Object obj) {
                return Integer.valueOf(((C4527) obj).f13190);
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.jvm.internal.MutablePropertyReference1, kotlin.reflect.InterfaceC5111
            public void set(Object obj, Object obj2) {
                ((C4527) obj).f13190 = ((Number) obj2).intValue();
            }
        };
        C6898 c689835 = AbstractC6895.f18362;
        c689835.getClass();
        C4511 c45112 = new C4511(c689835, 1);
        attributes$isNullCheckPredicate$2.getClass();
        if (c45112.f13152 == 1) {
            return;
        }
        C0276.m848(c45112, "BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", " was passed");
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public static final Visibility m9142(C4535 c4535) {
        c4535.getClass();
        return (Visibility) f13270.m959(c4535, f13259[33]);
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public static final ClassKind m9143(C4548 c4548) {
        return (ClassKind) f13256.m959(c4548, f13259[9]);
    }
}
