package p325;

import androidx.activity.AbstractC0053;
import com.bumptech.glide.AbstractC3056;
import kotlin.Result;
import p052.InterfaceC6550;
import p088.AbstractC7172;
import p088.C7148;

/* JADX INFO: renamed from: 飘花落叶言苏世哲兰子楪.飘花落叶言子楪兰世哲苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes2.dex */
public final class C8752 implements InterfaceC8758 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世兰苏哲, reason: contains not printable characters */
    public final InterfaceC6550 f24664;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲兰苏, reason: contains not printable characters */
    public final C7148 f24665;

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final String f24666;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final String f24667;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String f24668;

    public C8752(String str, String str2, String str3, C7148 c7148, InterfaceC6550 interfaceC6550) {
        AbstractC3056.m6668(-3540469077990723251L);
        AbstractC3056.m6668(-3540653826008960691L);
        AbstractC3056.m6668(-3540601551962001075L);
        AbstractC3056.m6668(-3540533785968004787L);
        AbstractC3056.m6668(-3540547847690931891L);
        this.f24668 = str;
        this.f24667 = str2;
        this.f24666 = str3;
        this.f24665 = c7148;
        this.f24664 = interfaceC6550;
    }

    @Override // p325.InterfaceC8758
    public final String getId() {
        return this.f24668;
    }

    @Override // p325.InterfaceC8758
    public final String getTitle() {
        return this.f24667;
    }

    @Override // p325.InterfaceC8758
    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final Object mo14415(C7148 c7148, AbstractC7172 abstractC7172) {
        Object objM162;
        C7148 c7148M14418 = AbstractC8754.m14418(c7148, AbstractC3056.m6668(-3540542517636517555L));
        if (c7148M14418 == null) {
            c7148M14418 = AbstractC8754.m14423();
        }
        try {
            objM162 = Result.m8755constructorimpl((C7148) this.f24664.invoke(c7148M14418, abstractC7172));
        } catch (Throwable th) {
            objM162 = AbstractC0053.m162(th);
        }
        Throwable thM8758exceptionOrNullimpl = Result.m8758exceptionOrNullimpl(objM162);
        if (thM8758exceptionOrNullimpl == null) {
            return objM162;
        }
        String message = thM8758exceptionOrNullimpl.getMessage();
        if (message == null) {
            message = thM8758exceptionOrNullimpl.toString();
        }
        return AbstractC3056.m6699(message, abstractC7172, true);
    }

    @Override // p325.InterfaceC8758
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final C7148 mo14416() {
        return this.f24665;
    }

    @Override // p325.InterfaceC8758
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final String mo14417() {
        return this.f24666;
    }
}
