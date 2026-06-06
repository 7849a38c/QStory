package com.materialkolor.dynamiccolor;

import androidx.activity.AbstractC0053;
import androidx.compose.foundation.C1021;
import kotlin.jvm.internal.AbstractC4394;
import p007.AbstractC6133;
import p035.C6335;
import p052.InterfaceC6554;
import p265.C8256;
import p266.C8259;
import top.suzhelan.qstory.hook.item.C5880;

/* JADX INFO: renamed from: com.materialkolor.dynamiccolor.飘花落叶言子楪兰哲世苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C3804 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰哲苏, reason: contains not printable characters */
    public InterfaceC6554 f11970;

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public InterfaceC6554 f11971;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public boolean f11972;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public InterfaceC6554 f11973;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public InterfaceC6554 f11974;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public String f11975;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世兰哲, reason: contains not printable characters */
    public InterfaceC6554 f11976;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏世哲兰, reason: contains not printable characters */
    public InterfaceC6554 f11977;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲世兰, reason: contains not printable characters */
    public InterfaceC6554 f11978;

    /* JADX INFO: renamed from: 飘花落叶言子楪苏哲兰世, reason: contains not printable characters */
    public InterfaceC6554 f11979;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C3804 m8146(final ColorSpec$SpecVersion colorSpec$SpecVersion, final C3805 c3805) {
        colorSpec$SpecVersion.getClass();
        String str = this.f11975;
        String str2 = c3805.f11985;
        if (!AbstractC4394.m8917(str, str2)) {
            C6335.m11894(AbstractC6133.m11551("Attempting to extend color ", this.f11975, " with color ", str2, " of different name for spec version "), colorSpec$SpecVersion, ".");
            return null;
        }
        boolean z = this.f11972;
        boolean z2 = c3805.f11982;
        String str3 = this.f11975;
        if (z != z2) {
            String str4 = z ? "background" : "foreground";
            String str5 = z2 ? "background" : "foreground";
            StringBuilder sbM11551 = AbstractC6133.m11551("Attempting to extend color ", str3, " as a ", str4, " with color ");
            AbstractC6133.m11530(sbM11551, str2, " as a ", str5, " for spec version ");
            C6335.m11894(sbM11551, colorSpec$SpecVersion, ".");
            return null;
        }
        C3804 c3804 = new C3804();
        str3.getClass();
        c3804.f11975 = str3;
        c3804.f11972 = this.f11972;
        final int i = 0;
        c3804.f11974 = new InterfaceC6554() { // from class: com.materialkolor.dynamiccolor.飘花落叶言子楪兰苏哲世
            @Override // p052.InterfaceC6554
            public final Object invoke(Object obj) {
                C8259 c8259;
                int i2 = i;
                C3804 c38042 = this;
                C3805 c38052 = c3805;
                ColorSpec$SpecVersion colorSpec$SpecVersion2 = colorSpec$SpecVersion;
                switch (i2) {
                    case 0:
                        InterfaceC6554 interfaceC6554 = c38052.f11984;
                        C8256 c8256 = (C8256) obj;
                        c8256.getClass();
                        InterfaceC6554 interfaceC65542 = c8256.f22870 == colorSpec$SpecVersion2 ? interfaceC6554 : c38042.f11974;
                        return (interfaceC65542 == null || (c8259 = (C8259) interfaceC65542.invoke(c8256)) == null) ? (C8259) interfaceC6554.invoke(c8256) : c8259;
                    case 1:
                        InterfaceC6554 interfaceC65543 = c38052.f11983;
                        C8256 c82562 = (C8256) obj;
                        c82562.getClass();
                        InterfaceC6554 interfaceC65544 = c82562.f22870 == colorSpec$SpecVersion2 ? interfaceC65543 : c38042.f11973;
                        return Double.valueOf(((Number) (interfaceC65544 != null ? interfaceC65544.invoke(c82562) : interfaceC65543.invoke(c82562))).doubleValue());
                    case 2:
                        C8256 c82563 = (C8256) obj;
                        c82563.getClass();
                        InterfaceC6554 interfaceC65545 = c82563.f22870 == colorSpec$SpecVersion2 ? c38052.f11981 : c38042.f11971;
                        return interfaceC65545 != null ? (Double) interfaceC65545.invoke(c82563) : Double.valueOf(1.0d);
                    case 3:
                        C8256 c82564 = (C8256) obj;
                        c82564.getClass();
                        InterfaceC6554 interfaceC65546 = c82564.f22870 == colorSpec$SpecVersion2 ? c38052.f11980 : c38042.f11970;
                        if (interfaceC65546 != null) {
                            return (C3805) interfaceC65546.invoke(c82564);
                        }
                        return null;
                    case 4:
                        C8256 c82565 = (C8256) obj;
                        c82565.getClass();
                        InterfaceC6554 interfaceC65547 = c82565.f22870 == colorSpec$SpecVersion2 ? c38052.f11987 : c38042.f11977;
                        if (interfaceC65547 != null) {
                            return (C3805) interfaceC65547.invoke(c82565);
                        }
                        return null;
                    case 5:
                        C8256 c82566 = (C8256) obj;
                        c82566.getClass();
                        InterfaceC6554 interfaceC65548 = c82566.f22870 == colorSpec$SpecVersion2 ? c38052.f11986 : c38042.f11976;
                        if (interfaceC65548 != null) {
                            return (C3802) interfaceC65548.invoke(c82566);
                        }
                        return null;
                    case 6:
                        C8256 c82567 = (C8256) obj;
                        c82567.getClass();
                        InterfaceC6554 interfaceC65549 = c82567.f22870 == colorSpec$SpecVersion2 ? c38052.f11989 : c38042.f11978;
                        if (interfaceC65549 != null) {
                            return (C3794) interfaceC65549.invoke(c82567);
                        }
                        return null;
                    default:
                        C8256 c82568 = (C8256) obj;
                        c82568.getClass();
                        InterfaceC6554 interfaceC655410 = c82568.f22870 == colorSpec$SpecVersion2 ? c38052.f11990 : c38042.f11979;
                        if (interfaceC655410 != null) {
                            return (Double) interfaceC655410.invoke(c82568);
                        }
                        return null;
                }
            }
        };
        final int i2 = 1;
        c3804.f11973 = new InterfaceC6554() { // from class: com.materialkolor.dynamiccolor.飘花落叶言子楪兰苏哲世
            @Override // p052.InterfaceC6554
            public final Object invoke(Object obj) {
                C8259 c8259;
                int i22 = i2;
                C3804 c38042 = this;
                C3805 c38052 = c3805;
                ColorSpec$SpecVersion colorSpec$SpecVersion2 = colorSpec$SpecVersion;
                switch (i22) {
                    case 0:
                        InterfaceC6554 interfaceC6554 = c38052.f11984;
                        C8256 c8256 = (C8256) obj;
                        c8256.getClass();
                        InterfaceC6554 interfaceC65542 = c8256.f22870 == colorSpec$SpecVersion2 ? interfaceC6554 : c38042.f11974;
                        return (interfaceC65542 == null || (c8259 = (C8259) interfaceC65542.invoke(c8256)) == null) ? (C8259) interfaceC6554.invoke(c8256) : c8259;
                    case 1:
                        InterfaceC6554 interfaceC65543 = c38052.f11983;
                        C8256 c82562 = (C8256) obj;
                        c82562.getClass();
                        InterfaceC6554 interfaceC65544 = c82562.f22870 == colorSpec$SpecVersion2 ? interfaceC65543 : c38042.f11973;
                        return Double.valueOf(((Number) (interfaceC65544 != null ? interfaceC65544.invoke(c82562) : interfaceC65543.invoke(c82562))).doubleValue());
                    case 2:
                        C8256 c82563 = (C8256) obj;
                        c82563.getClass();
                        InterfaceC6554 interfaceC65545 = c82563.f22870 == colorSpec$SpecVersion2 ? c38052.f11981 : c38042.f11971;
                        return interfaceC65545 != null ? (Double) interfaceC65545.invoke(c82563) : Double.valueOf(1.0d);
                    case 3:
                        C8256 c82564 = (C8256) obj;
                        c82564.getClass();
                        InterfaceC6554 interfaceC65546 = c82564.f22870 == colorSpec$SpecVersion2 ? c38052.f11980 : c38042.f11970;
                        if (interfaceC65546 != null) {
                            return (C3805) interfaceC65546.invoke(c82564);
                        }
                        return null;
                    case 4:
                        C8256 c82565 = (C8256) obj;
                        c82565.getClass();
                        InterfaceC6554 interfaceC65547 = c82565.f22870 == colorSpec$SpecVersion2 ? c38052.f11987 : c38042.f11977;
                        if (interfaceC65547 != null) {
                            return (C3805) interfaceC65547.invoke(c82565);
                        }
                        return null;
                    case 5:
                        C8256 c82566 = (C8256) obj;
                        c82566.getClass();
                        InterfaceC6554 interfaceC65548 = c82566.f22870 == colorSpec$SpecVersion2 ? c38052.f11986 : c38042.f11976;
                        if (interfaceC65548 != null) {
                            return (C3802) interfaceC65548.invoke(c82566);
                        }
                        return null;
                    case 6:
                        C8256 c82567 = (C8256) obj;
                        c82567.getClass();
                        InterfaceC6554 interfaceC65549 = c82567.f22870 == colorSpec$SpecVersion2 ? c38052.f11989 : c38042.f11978;
                        if (interfaceC65549 != null) {
                            return (C3794) interfaceC65549.invoke(c82567);
                        }
                        return null;
                    default:
                        C8256 c82568 = (C8256) obj;
                        c82568.getClass();
                        InterfaceC6554 interfaceC655410 = c82568.f22870 == colorSpec$SpecVersion2 ? c38052.f11990 : c38042.f11979;
                        if (interfaceC655410 != null) {
                            return (Double) interfaceC655410.invoke(c82568);
                        }
                        return null;
                }
            }
        };
        final int i3 = 2;
        c3804.f11971 = new InterfaceC6554() { // from class: com.materialkolor.dynamiccolor.飘花落叶言子楪兰苏哲世
            @Override // p052.InterfaceC6554
            public final Object invoke(Object obj) {
                C8259 c8259;
                int i22 = i3;
                C3804 c38042 = this;
                C3805 c38052 = c3805;
                ColorSpec$SpecVersion colorSpec$SpecVersion2 = colorSpec$SpecVersion;
                switch (i22) {
                    case 0:
                        InterfaceC6554 interfaceC6554 = c38052.f11984;
                        C8256 c8256 = (C8256) obj;
                        c8256.getClass();
                        InterfaceC6554 interfaceC65542 = c8256.f22870 == colorSpec$SpecVersion2 ? interfaceC6554 : c38042.f11974;
                        return (interfaceC65542 == null || (c8259 = (C8259) interfaceC65542.invoke(c8256)) == null) ? (C8259) interfaceC6554.invoke(c8256) : c8259;
                    case 1:
                        InterfaceC6554 interfaceC65543 = c38052.f11983;
                        C8256 c82562 = (C8256) obj;
                        c82562.getClass();
                        InterfaceC6554 interfaceC65544 = c82562.f22870 == colorSpec$SpecVersion2 ? interfaceC65543 : c38042.f11973;
                        return Double.valueOf(((Number) (interfaceC65544 != null ? interfaceC65544.invoke(c82562) : interfaceC65543.invoke(c82562))).doubleValue());
                    case 2:
                        C8256 c82563 = (C8256) obj;
                        c82563.getClass();
                        InterfaceC6554 interfaceC65545 = c82563.f22870 == colorSpec$SpecVersion2 ? c38052.f11981 : c38042.f11971;
                        return interfaceC65545 != null ? (Double) interfaceC65545.invoke(c82563) : Double.valueOf(1.0d);
                    case 3:
                        C8256 c82564 = (C8256) obj;
                        c82564.getClass();
                        InterfaceC6554 interfaceC65546 = c82564.f22870 == colorSpec$SpecVersion2 ? c38052.f11980 : c38042.f11970;
                        if (interfaceC65546 != null) {
                            return (C3805) interfaceC65546.invoke(c82564);
                        }
                        return null;
                    case 4:
                        C8256 c82565 = (C8256) obj;
                        c82565.getClass();
                        InterfaceC6554 interfaceC65547 = c82565.f22870 == colorSpec$SpecVersion2 ? c38052.f11987 : c38042.f11977;
                        if (interfaceC65547 != null) {
                            return (C3805) interfaceC65547.invoke(c82565);
                        }
                        return null;
                    case 5:
                        C8256 c82566 = (C8256) obj;
                        c82566.getClass();
                        InterfaceC6554 interfaceC65548 = c82566.f22870 == colorSpec$SpecVersion2 ? c38052.f11986 : c38042.f11976;
                        if (interfaceC65548 != null) {
                            return (C3802) interfaceC65548.invoke(c82566);
                        }
                        return null;
                    case 6:
                        C8256 c82567 = (C8256) obj;
                        c82567.getClass();
                        InterfaceC6554 interfaceC65549 = c82567.f22870 == colorSpec$SpecVersion2 ? c38052.f11989 : c38042.f11978;
                        if (interfaceC65549 != null) {
                            return (C3794) interfaceC65549.invoke(c82567);
                        }
                        return null;
                    default:
                        C8256 c82568 = (C8256) obj;
                        c82568.getClass();
                        InterfaceC6554 interfaceC655410 = c82568.f22870 == colorSpec$SpecVersion2 ? c38052.f11990 : c38042.f11979;
                        if (interfaceC655410 != null) {
                            return (Double) interfaceC655410.invoke(c82568);
                        }
                        return null;
                }
            }
        };
        final int i4 = 3;
        c3804.f11970 = new InterfaceC6554() { // from class: com.materialkolor.dynamiccolor.飘花落叶言子楪兰苏哲世
            @Override // p052.InterfaceC6554
            public final Object invoke(Object obj) {
                C8259 c8259;
                int i22 = i4;
                C3804 c38042 = this;
                C3805 c38052 = c3805;
                ColorSpec$SpecVersion colorSpec$SpecVersion2 = colorSpec$SpecVersion;
                switch (i22) {
                    case 0:
                        InterfaceC6554 interfaceC6554 = c38052.f11984;
                        C8256 c8256 = (C8256) obj;
                        c8256.getClass();
                        InterfaceC6554 interfaceC65542 = c8256.f22870 == colorSpec$SpecVersion2 ? interfaceC6554 : c38042.f11974;
                        return (interfaceC65542 == null || (c8259 = (C8259) interfaceC65542.invoke(c8256)) == null) ? (C8259) interfaceC6554.invoke(c8256) : c8259;
                    case 1:
                        InterfaceC6554 interfaceC65543 = c38052.f11983;
                        C8256 c82562 = (C8256) obj;
                        c82562.getClass();
                        InterfaceC6554 interfaceC65544 = c82562.f22870 == colorSpec$SpecVersion2 ? interfaceC65543 : c38042.f11973;
                        return Double.valueOf(((Number) (interfaceC65544 != null ? interfaceC65544.invoke(c82562) : interfaceC65543.invoke(c82562))).doubleValue());
                    case 2:
                        C8256 c82563 = (C8256) obj;
                        c82563.getClass();
                        InterfaceC6554 interfaceC65545 = c82563.f22870 == colorSpec$SpecVersion2 ? c38052.f11981 : c38042.f11971;
                        return interfaceC65545 != null ? (Double) interfaceC65545.invoke(c82563) : Double.valueOf(1.0d);
                    case 3:
                        C8256 c82564 = (C8256) obj;
                        c82564.getClass();
                        InterfaceC6554 interfaceC65546 = c82564.f22870 == colorSpec$SpecVersion2 ? c38052.f11980 : c38042.f11970;
                        if (interfaceC65546 != null) {
                            return (C3805) interfaceC65546.invoke(c82564);
                        }
                        return null;
                    case 4:
                        C8256 c82565 = (C8256) obj;
                        c82565.getClass();
                        InterfaceC6554 interfaceC65547 = c82565.f22870 == colorSpec$SpecVersion2 ? c38052.f11987 : c38042.f11977;
                        if (interfaceC65547 != null) {
                            return (C3805) interfaceC65547.invoke(c82565);
                        }
                        return null;
                    case 5:
                        C8256 c82566 = (C8256) obj;
                        c82566.getClass();
                        InterfaceC6554 interfaceC65548 = c82566.f22870 == colorSpec$SpecVersion2 ? c38052.f11986 : c38042.f11976;
                        if (interfaceC65548 != null) {
                            return (C3802) interfaceC65548.invoke(c82566);
                        }
                        return null;
                    case 6:
                        C8256 c82567 = (C8256) obj;
                        c82567.getClass();
                        InterfaceC6554 interfaceC65549 = c82567.f22870 == colorSpec$SpecVersion2 ? c38052.f11989 : c38042.f11978;
                        if (interfaceC65549 != null) {
                            return (C3794) interfaceC65549.invoke(c82567);
                        }
                        return null;
                    default:
                        C8256 c82568 = (C8256) obj;
                        c82568.getClass();
                        InterfaceC6554 interfaceC655410 = c82568.f22870 == colorSpec$SpecVersion2 ? c38052.f11990 : c38042.f11979;
                        if (interfaceC655410 != null) {
                            return (Double) interfaceC655410.invoke(c82568);
                        }
                        return null;
                }
            }
        };
        final int i5 = 4;
        c3804.f11977 = new InterfaceC6554() { // from class: com.materialkolor.dynamiccolor.飘花落叶言子楪兰苏哲世
            @Override // p052.InterfaceC6554
            public final Object invoke(Object obj) {
                C8259 c8259;
                int i22 = i5;
                C3804 c38042 = this;
                C3805 c38052 = c3805;
                ColorSpec$SpecVersion colorSpec$SpecVersion2 = colorSpec$SpecVersion;
                switch (i22) {
                    case 0:
                        InterfaceC6554 interfaceC6554 = c38052.f11984;
                        C8256 c8256 = (C8256) obj;
                        c8256.getClass();
                        InterfaceC6554 interfaceC65542 = c8256.f22870 == colorSpec$SpecVersion2 ? interfaceC6554 : c38042.f11974;
                        return (interfaceC65542 == null || (c8259 = (C8259) interfaceC65542.invoke(c8256)) == null) ? (C8259) interfaceC6554.invoke(c8256) : c8259;
                    case 1:
                        InterfaceC6554 interfaceC65543 = c38052.f11983;
                        C8256 c82562 = (C8256) obj;
                        c82562.getClass();
                        InterfaceC6554 interfaceC65544 = c82562.f22870 == colorSpec$SpecVersion2 ? interfaceC65543 : c38042.f11973;
                        return Double.valueOf(((Number) (interfaceC65544 != null ? interfaceC65544.invoke(c82562) : interfaceC65543.invoke(c82562))).doubleValue());
                    case 2:
                        C8256 c82563 = (C8256) obj;
                        c82563.getClass();
                        InterfaceC6554 interfaceC65545 = c82563.f22870 == colorSpec$SpecVersion2 ? c38052.f11981 : c38042.f11971;
                        return interfaceC65545 != null ? (Double) interfaceC65545.invoke(c82563) : Double.valueOf(1.0d);
                    case 3:
                        C8256 c82564 = (C8256) obj;
                        c82564.getClass();
                        InterfaceC6554 interfaceC65546 = c82564.f22870 == colorSpec$SpecVersion2 ? c38052.f11980 : c38042.f11970;
                        if (interfaceC65546 != null) {
                            return (C3805) interfaceC65546.invoke(c82564);
                        }
                        return null;
                    case 4:
                        C8256 c82565 = (C8256) obj;
                        c82565.getClass();
                        InterfaceC6554 interfaceC65547 = c82565.f22870 == colorSpec$SpecVersion2 ? c38052.f11987 : c38042.f11977;
                        if (interfaceC65547 != null) {
                            return (C3805) interfaceC65547.invoke(c82565);
                        }
                        return null;
                    case 5:
                        C8256 c82566 = (C8256) obj;
                        c82566.getClass();
                        InterfaceC6554 interfaceC65548 = c82566.f22870 == colorSpec$SpecVersion2 ? c38052.f11986 : c38042.f11976;
                        if (interfaceC65548 != null) {
                            return (C3802) interfaceC65548.invoke(c82566);
                        }
                        return null;
                    case 6:
                        C8256 c82567 = (C8256) obj;
                        c82567.getClass();
                        InterfaceC6554 interfaceC65549 = c82567.f22870 == colorSpec$SpecVersion2 ? c38052.f11989 : c38042.f11978;
                        if (interfaceC65549 != null) {
                            return (C3794) interfaceC65549.invoke(c82567);
                        }
                        return null;
                    default:
                        C8256 c82568 = (C8256) obj;
                        c82568.getClass();
                        InterfaceC6554 interfaceC655410 = c82568.f22870 == colorSpec$SpecVersion2 ? c38052.f11990 : c38042.f11979;
                        if (interfaceC655410 != null) {
                            return (Double) interfaceC655410.invoke(c82568);
                        }
                        return null;
                }
            }
        };
        final int i6 = 5;
        c3804.f11976 = new InterfaceC6554() { // from class: com.materialkolor.dynamiccolor.飘花落叶言子楪兰苏哲世
            @Override // p052.InterfaceC6554
            public final Object invoke(Object obj) {
                C8259 c8259;
                int i22 = i6;
                C3804 c38042 = this;
                C3805 c38052 = c3805;
                ColorSpec$SpecVersion colorSpec$SpecVersion2 = colorSpec$SpecVersion;
                switch (i22) {
                    case 0:
                        InterfaceC6554 interfaceC6554 = c38052.f11984;
                        C8256 c8256 = (C8256) obj;
                        c8256.getClass();
                        InterfaceC6554 interfaceC65542 = c8256.f22870 == colorSpec$SpecVersion2 ? interfaceC6554 : c38042.f11974;
                        return (interfaceC65542 == null || (c8259 = (C8259) interfaceC65542.invoke(c8256)) == null) ? (C8259) interfaceC6554.invoke(c8256) : c8259;
                    case 1:
                        InterfaceC6554 interfaceC65543 = c38052.f11983;
                        C8256 c82562 = (C8256) obj;
                        c82562.getClass();
                        InterfaceC6554 interfaceC65544 = c82562.f22870 == colorSpec$SpecVersion2 ? interfaceC65543 : c38042.f11973;
                        return Double.valueOf(((Number) (interfaceC65544 != null ? interfaceC65544.invoke(c82562) : interfaceC65543.invoke(c82562))).doubleValue());
                    case 2:
                        C8256 c82563 = (C8256) obj;
                        c82563.getClass();
                        InterfaceC6554 interfaceC65545 = c82563.f22870 == colorSpec$SpecVersion2 ? c38052.f11981 : c38042.f11971;
                        return interfaceC65545 != null ? (Double) interfaceC65545.invoke(c82563) : Double.valueOf(1.0d);
                    case 3:
                        C8256 c82564 = (C8256) obj;
                        c82564.getClass();
                        InterfaceC6554 interfaceC65546 = c82564.f22870 == colorSpec$SpecVersion2 ? c38052.f11980 : c38042.f11970;
                        if (interfaceC65546 != null) {
                            return (C3805) interfaceC65546.invoke(c82564);
                        }
                        return null;
                    case 4:
                        C8256 c82565 = (C8256) obj;
                        c82565.getClass();
                        InterfaceC6554 interfaceC65547 = c82565.f22870 == colorSpec$SpecVersion2 ? c38052.f11987 : c38042.f11977;
                        if (interfaceC65547 != null) {
                            return (C3805) interfaceC65547.invoke(c82565);
                        }
                        return null;
                    case 5:
                        C8256 c82566 = (C8256) obj;
                        c82566.getClass();
                        InterfaceC6554 interfaceC65548 = c82566.f22870 == colorSpec$SpecVersion2 ? c38052.f11986 : c38042.f11976;
                        if (interfaceC65548 != null) {
                            return (C3802) interfaceC65548.invoke(c82566);
                        }
                        return null;
                    case 6:
                        C8256 c82567 = (C8256) obj;
                        c82567.getClass();
                        InterfaceC6554 interfaceC65549 = c82567.f22870 == colorSpec$SpecVersion2 ? c38052.f11989 : c38042.f11978;
                        if (interfaceC65549 != null) {
                            return (C3794) interfaceC65549.invoke(c82567);
                        }
                        return null;
                    default:
                        C8256 c82568 = (C8256) obj;
                        c82568.getClass();
                        InterfaceC6554 interfaceC655410 = c82568.f22870 == colorSpec$SpecVersion2 ? c38052.f11990 : c38042.f11979;
                        if (interfaceC655410 != null) {
                            return (Double) interfaceC655410.invoke(c82568);
                        }
                        return null;
                }
            }
        };
        final int i7 = 6;
        c3804.f11978 = new InterfaceC6554() { // from class: com.materialkolor.dynamiccolor.飘花落叶言子楪兰苏哲世
            @Override // p052.InterfaceC6554
            public final Object invoke(Object obj) {
                C8259 c8259;
                int i22 = i7;
                C3804 c38042 = this;
                C3805 c38052 = c3805;
                ColorSpec$SpecVersion colorSpec$SpecVersion2 = colorSpec$SpecVersion;
                switch (i22) {
                    case 0:
                        InterfaceC6554 interfaceC6554 = c38052.f11984;
                        C8256 c8256 = (C8256) obj;
                        c8256.getClass();
                        InterfaceC6554 interfaceC65542 = c8256.f22870 == colorSpec$SpecVersion2 ? interfaceC6554 : c38042.f11974;
                        return (interfaceC65542 == null || (c8259 = (C8259) interfaceC65542.invoke(c8256)) == null) ? (C8259) interfaceC6554.invoke(c8256) : c8259;
                    case 1:
                        InterfaceC6554 interfaceC65543 = c38052.f11983;
                        C8256 c82562 = (C8256) obj;
                        c82562.getClass();
                        InterfaceC6554 interfaceC65544 = c82562.f22870 == colorSpec$SpecVersion2 ? interfaceC65543 : c38042.f11973;
                        return Double.valueOf(((Number) (interfaceC65544 != null ? interfaceC65544.invoke(c82562) : interfaceC65543.invoke(c82562))).doubleValue());
                    case 2:
                        C8256 c82563 = (C8256) obj;
                        c82563.getClass();
                        InterfaceC6554 interfaceC65545 = c82563.f22870 == colorSpec$SpecVersion2 ? c38052.f11981 : c38042.f11971;
                        return interfaceC65545 != null ? (Double) interfaceC65545.invoke(c82563) : Double.valueOf(1.0d);
                    case 3:
                        C8256 c82564 = (C8256) obj;
                        c82564.getClass();
                        InterfaceC6554 interfaceC65546 = c82564.f22870 == colorSpec$SpecVersion2 ? c38052.f11980 : c38042.f11970;
                        if (interfaceC65546 != null) {
                            return (C3805) interfaceC65546.invoke(c82564);
                        }
                        return null;
                    case 4:
                        C8256 c82565 = (C8256) obj;
                        c82565.getClass();
                        InterfaceC6554 interfaceC65547 = c82565.f22870 == colorSpec$SpecVersion2 ? c38052.f11987 : c38042.f11977;
                        if (interfaceC65547 != null) {
                            return (C3805) interfaceC65547.invoke(c82565);
                        }
                        return null;
                    case 5:
                        C8256 c82566 = (C8256) obj;
                        c82566.getClass();
                        InterfaceC6554 interfaceC65548 = c82566.f22870 == colorSpec$SpecVersion2 ? c38052.f11986 : c38042.f11976;
                        if (interfaceC65548 != null) {
                            return (C3802) interfaceC65548.invoke(c82566);
                        }
                        return null;
                    case 6:
                        C8256 c82567 = (C8256) obj;
                        c82567.getClass();
                        InterfaceC6554 interfaceC65549 = c82567.f22870 == colorSpec$SpecVersion2 ? c38052.f11989 : c38042.f11978;
                        if (interfaceC65549 != null) {
                            return (C3794) interfaceC65549.invoke(c82567);
                        }
                        return null;
                    default:
                        C8256 c82568 = (C8256) obj;
                        c82568.getClass();
                        InterfaceC6554 interfaceC655410 = c82568.f22870 == colorSpec$SpecVersion2 ? c38052.f11990 : c38042.f11979;
                        if (interfaceC655410 != null) {
                            return (Double) interfaceC655410.invoke(c82568);
                        }
                        return null;
                }
            }
        };
        final int i8 = 7;
        c3804.f11979 = new InterfaceC6554() { // from class: com.materialkolor.dynamiccolor.飘花落叶言子楪兰苏哲世
            @Override // p052.InterfaceC6554
            public final Object invoke(Object obj) {
                C8259 c8259;
                int i22 = i8;
                C3804 c38042 = this;
                C3805 c38052 = c3805;
                ColorSpec$SpecVersion colorSpec$SpecVersion2 = colorSpec$SpecVersion;
                switch (i22) {
                    case 0:
                        InterfaceC6554 interfaceC6554 = c38052.f11984;
                        C8256 c8256 = (C8256) obj;
                        c8256.getClass();
                        InterfaceC6554 interfaceC65542 = c8256.f22870 == colorSpec$SpecVersion2 ? interfaceC6554 : c38042.f11974;
                        return (interfaceC65542 == null || (c8259 = (C8259) interfaceC65542.invoke(c8256)) == null) ? (C8259) interfaceC6554.invoke(c8256) : c8259;
                    case 1:
                        InterfaceC6554 interfaceC65543 = c38052.f11983;
                        C8256 c82562 = (C8256) obj;
                        c82562.getClass();
                        InterfaceC6554 interfaceC65544 = c82562.f22870 == colorSpec$SpecVersion2 ? interfaceC65543 : c38042.f11973;
                        return Double.valueOf(((Number) (interfaceC65544 != null ? interfaceC65544.invoke(c82562) : interfaceC65543.invoke(c82562))).doubleValue());
                    case 2:
                        C8256 c82563 = (C8256) obj;
                        c82563.getClass();
                        InterfaceC6554 interfaceC65545 = c82563.f22870 == colorSpec$SpecVersion2 ? c38052.f11981 : c38042.f11971;
                        return interfaceC65545 != null ? (Double) interfaceC65545.invoke(c82563) : Double.valueOf(1.0d);
                    case 3:
                        C8256 c82564 = (C8256) obj;
                        c82564.getClass();
                        InterfaceC6554 interfaceC65546 = c82564.f22870 == colorSpec$SpecVersion2 ? c38052.f11980 : c38042.f11970;
                        if (interfaceC65546 != null) {
                            return (C3805) interfaceC65546.invoke(c82564);
                        }
                        return null;
                    case 4:
                        C8256 c82565 = (C8256) obj;
                        c82565.getClass();
                        InterfaceC6554 interfaceC65547 = c82565.f22870 == colorSpec$SpecVersion2 ? c38052.f11987 : c38042.f11977;
                        if (interfaceC65547 != null) {
                            return (C3805) interfaceC65547.invoke(c82565);
                        }
                        return null;
                    case 5:
                        C8256 c82566 = (C8256) obj;
                        c82566.getClass();
                        InterfaceC6554 interfaceC65548 = c82566.f22870 == colorSpec$SpecVersion2 ? c38052.f11986 : c38042.f11976;
                        if (interfaceC65548 != null) {
                            return (C3802) interfaceC65548.invoke(c82566);
                        }
                        return null;
                    case 6:
                        C8256 c82567 = (C8256) obj;
                        c82567.getClass();
                        InterfaceC6554 interfaceC65549 = c82567.f22870 == colorSpec$SpecVersion2 ? c38052.f11989 : c38042.f11978;
                        if (interfaceC65549 != null) {
                            return (C3794) interfaceC65549.invoke(c82567);
                        }
                        return null;
                    default:
                        C8256 c82568 = (C8256) obj;
                        c82568.getClass();
                        InterfaceC6554 interfaceC655410 = c82568.f22870 == colorSpec$SpecVersion2 ? c38052.f11990 : c38042.f11979;
                        if (interfaceC655410 != null) {
                            return (Double) interfaceC655410.invoke(c82568);
                        }
                        return null;
                }
            }
        };
        return c3804;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final C3805 m8147() {
        InterfaceC6554 interfaceC6554 = this.f11970;
        if (interfaceC6554 == null && this.f11977 != null) {
            C5880.m11232(AbstractC0053.m156("Color ", this.f11975, " has secondBackground defined, but background is not defined."));
            return null;
        }
        if (interfaceC6554 == null && this.f11976 != null) {
            C5880.m11232(AbstractC0053.m156("Color ", this.f11975, " has contrastCurve defined, but background is not defined."));
            return null;
        }
        if (interfaceC6554 != null && this.f11976 == null) {
            C5880.m11232(AbstractC0053.m156("Color ", this.f11975, " has background defined, but contrastCurve is not defined."));
            return null;
        }
        InterfaceC6554 c3806 = this.f11973;
        if (c3806 == null) {
            c3806 = interfaceC6554 == null ? new C3806(0) : new C1021(interfaceC6554, 2);
        }
        String str = this.f11975;
        str.getClass();
        InterfaceC6554 interfaceC65542 = this.f11974;
        interfaceC65542.getClass();
        return new C3805(str, interfaceC65542, c3806, this.f11972, this.f11971, this.f11970, this.f11977, this.f11976, this.f11978, this.f11979);
    }
}
