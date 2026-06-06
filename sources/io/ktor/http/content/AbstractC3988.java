package io.ktor.http.content;

import io.ktor.http.cio.C3960;
import kotlin.AbstractC5186;
import kotlin.InterfaceC5183;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.AbstractC4343;
import kotlin.reflect.jvm.internal.types.AbstractC4921;
import p052.InterfaceC6539;
import p236.AbstractC8110;
import p236.C8105;
import p236.C8108;
import p236.C8118;
import p236.C8120;

/* JADX INFO: renamed from: io.ktor.http.content.飘花落叶言子楪哲兰苏世, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3988 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final InterfaceC5183 f12238;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C3960 f12239;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final InterfaceC6539 f12240;

    public AbstractC3988(InterfaceC6539 interfaceC6539, C3960 c3960) {
        this.f12240 = interfaceC6539;
        this.f12239 = c3960;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        final int i = 0;
        this.f12238 = AbstractC5186.m10211(lazyThreadSafetyMode, new InterfaceC6539(this) { // from class: io.ktor.http.content.飘花落叶言子楪哲苏世兰

            /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
            public final /* synthetic */ AbstractC3988 f12241;

            {
                this.f12241 = this;
            }

            @Override // p052.InterfaceC6539
            public final Object invoke() {
                int i2 = i;
                AbstractC3988 abstractC3988 = this.f12241;
                switch (i2) {
                    case 0:
                        C3960 c39602 = abstractC3988.f12239;
                        String[] strArr = AbstractC8110.f22413;
                        String strMo8366 = c39602.mo8366("Content-Disposition");
                        if (strMo8366 == null) {
                            return null;
                        }
                        int i3 = C8105.f22403;
                        C8118 c8118 = (C8118) AbstractC4343.m8811(AbstractC4921.m9883(strMo8366));
                        return new C8105(c8118.f22422, c8118.f22421);
                    default:
                        C3960 c39603 = abstractC3988.f12239;
                        String[] strArr2 = AbstractC8110.f22413;
                        String strMo83662 = c39603.mo8366("Content-Type");
                        if (strMo83662 == null) {
                            return null;
                        }
                        C8120 c8120 = C8120.f22424;
                        return C8108.m13541(strMo83662);
                }
            }
        });
        final int i2 = 1;
        AbstractC5186.m10211(lazyThreadSafetyMode, new InterfaceC6539(this) { // from class: io.ktor.http.content.飘花落叶言子楪哲苏世兰

            /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
            public final /* synthetic */ AbstractC3988 f12241;

            {
                this.f12241 = this;
            }

            @Override // p052.InterfaceC6539
            public final Object invoke() {
                int i22 = i2;
                AbstractC3988 abstractC3988 = this.f12241;
                switch (i22) {
                    case 0:
                        C3960 c39602 = abstractC3988.f12239;
                        String[] strArr = AbstractC8110.f22413;
                        String strMo8366 = c39602.mo8366("Content-Disposition");
                        if (strMo8366 == null) {
                            return null;
                        }
                        int i3 = C8105.f22403;
                        C8118 c8118 = (C8118) AbstractC4343.m8811(AbstractC4921.m9883(strMo8366));
                        return new C8105(c8118.f22422, c8118.f22421);
                    default:
                        C3960 c39603 = abstractC3988.f12239;
                        String[] strArr2 = AbstractC8110.f22413;
                        String strMo83662 = c39603.mo8366("Content-Type");
                        if (strMo83662 == null) {
                            return null;
                        }
                        C8120 c8120 = C8120.f22424;
                        return C8108.m13541(strMo83662);
                }
            }
        });
    }
}
