package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.engine.InterfaceC2988;
import java.io.File;
import p234.C8076;
import p286.C8393;
import p286.InterfaceC8396;

/* JADX INFO: renamed from: com.bumptech.glide.load.resource.bitmap.飘花落叶言子世楪兰苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C3016 implements InterfaceC8396 {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ int f9620;

    public /* synthetic */ C3016(int i) {
        this.f9620 = i;
    }

    @Override // p286.InterfaceC8396
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏兰哲, reason: contains not printable characters */
    public final InterfaceC2988 mo6464(Object obj, int i, int i2, C8393 c8393) {
        switch (this.f9620) {
            case 0:
                return new C3017((Bitmap) obj, 0);
            case 1:
                return new C3017((File) obj);
            default:
                Drawable drawable = (Drawable) obj;
                if (drawable != null) {
                    return new C8076(drawable, 1);
                }
                return null;
        }
    }

    @Override // p286.InterfaceC8396
    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* bridge */ /* synthetic */ boolean mo6465(Object obj, C8393 c8393) {
        switch (this.f9620) {
            case 0:
                break;
            case 1:
                break;
            default:
                break;
        }
        return true;
    }
}
