package com.bumptech.glide.load.resource.bitmap;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.appcompat.app.C0076;
import androidx.appcompat.app.C0108;
import com.bumptech.glide.load.engine.InterfaceC2988;
import com.bumptech.glide.load.engine.bitmap_recycle.C2973;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC2978;
import com.google.protobuf.C3530;
import java.io.InputStream;
import java.util.ArrayDeque;
import p222.C7976;
import p234.C8076;
import p235.C8083;
import p286.C8393;
import p286.InterfaceC8396;

/* JADX INFO: renamed from: com.bumptech.glide.load.resource.bitmap.飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C3028 implements InterfaceC8396 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世哲苏兰, reason: contains not printable characters */
    public final Object f9644;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final Object f9645;

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ int f9646;

    public C3028(Resources resources, InterfaceC8396 interfaceC8396) {
        this.f9646 = 0;
        this.f9644 = resources;
        this.f9645 = interfaceC8396;
    }

    @Override // p286.InterfaceC8396
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲 */
    public final InterfaceC2988 mo6464(Object obj, int i, int i2, C8393 c8393) {
        boolean z;
        C3032 c3032;
        C7976 c7976;
        switch (this.f9646) {
            case 0:
                InterfaceC2988 interfaceC2988Mo6464 = ((InterfaceC8396) this.f9645).mo6464(obj, i, i2, c8393);
                Resources resources = (Resources) this.f9644;
                if (interfaceC2988Mo6464 == null) {
                    return null;
                }
                return new C3025(resources, interfaceC2988Mo6464);
            case 1:
                InterfaceC2988 interfaceC2988M13525 = ((C8083) this.f9645).m13525((Uri) obj, c8393);
                if (interfaceC2988M13525 == null) {
                    return null;
                }
                return AbstractC3037.m6519((InterfaceC2978) this.f9644, (Drawable) ((C8076) interfaceC2988M13525).get(), i, i2);
            default:
                InputStream inputStream = (InputStream) obj;
                if (inputStream instanceof C3032) {
                    c3032 = (C3032) inputStream;
                    z = false;
                } else {
                    z = true;
                    c3032 = new C3032(inputStream, (C2973) this.f9644);
                }
                ArrayDeque arrayDeque = C7976.f22056;
                synchronized (arrayDeque) {
                    c7976 = (C7976) arrayDeque.poll();
                    break;
                }
                if (c7976 == null) {
                    c7976 = new C7976();
                }
                C7976 c79762 = c7976;
                c79762.f22058 = c3032;
                C3530 c3530 = new C3530(c79762);
                C0076 c0076 = new C0076(c3032, 17, c79762);
                try {
                    C3039 c3039 = (C3039) this.f9645;
                    C3025 c3025M6524 = c3039.m6524(new C0108(c3530, c3039.f9682, c3039.f9683), i, i2, c8393, c0076);
                    c79762.f22057 = null;
                    c79762.f22058 = null;
                    synchronized (arrayDeque) {
                        arrayDeque.offer(c79762);
                        break;
                    }
                    if (z) {
                        c3032.m6488();
                    }
                    return c3025M6524;
                } catch (Throwable th) {
                    c79762.f22057 = null;
                    c79762.f22058 = null;
                    ArrayDeque arrayDeque2 = C7976.f22056;
                    synchronized (arrayDeque2) {
                        arrayDeque2.offer(c79762);
                        if (!z) {
                            throw th;
                        }
                        c3032.m6488();
                        throw th;
                    }
                }
        }
    }

    @Override // p286.InterfaceC8396
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰 */
    public final boolean mo6465(Object obj, C8393 c8393) {
        switch (this.f9646) {
            case 0:
                return ((InterfaceC8396) this.f9645).mo6465(obj, c8393);
            case 1:
                return "android.resource".equals(((Uri) obj).getScheme());
            default:
                return true;
        }
    }

    public /* synthetic */ C3028(Object obj, int i, Object obj2) {
        this.f9646 = i;
        this.f9645 = obj;
        this.f9644 = obj2;
    }
}
