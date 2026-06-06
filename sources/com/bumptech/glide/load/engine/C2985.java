package com.bumptech.glide.load.engine;

import android.os.Handler;
import android.os.Message;
import androidx.activity.AbstractC0053;

/* JADX INFO: renamed from: com.bumptech.glide.load.engine.飘花落叶言子世楪兰苏哲, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C2985 implements Handler.Callback {

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public final /* synthetic */ int f9439;

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        switch (this.f9439) {
            case 0:
                if (message.what != 1) {
                    return false;
                }
                ((InterfaceC2988) message.obj).recycle();
                return true;
            default:
                int i = message.what;
                if (i == 0) {
                    throw AbstractC0053.m158(message.obj);
                }
                if (i != 1) {
                    return false;
                }
                throw AbstractC0053.m158(message.obj);
        }
    }
}
