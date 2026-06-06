package com.bumptech.glide.load.engine;

import java.io.File;
import p013.C6185;
import p075.C6954;
import p167.C7707;
import p222.AbstractC7984;
import p222.InterfaceC7982;
import p230.C8044;
import p230.InterfaceC8047;

/* JADX INFO: renamed from: com.bumptech.glide.load.engine.飘花落叶言子楪哲世兰苏, reason: contains not printable characters */
/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public final class C3003 implements InterfaceC7982 {

    /* JADX INFO: renamed from: 飘花落叶言子楪哲兰世苏, reason: contains not printable characters */
    public final Object f9529;

    /* JADX INFO: renamed from: 飘花落叶言子楪哲苏兰世, reason: contains not printable characters */
    public volatile Object f9530;

    public /* synthetic */ C3003(Object obj) {
        this.f9529 = obj;
    }

    @Override // p222.InterfaceC7982
    public Object get() {
        if (this.f9530 == null) {
            synchronized (this) {
                try {
                    if (this.f9530 == null) {
                        Object obj = ((InterfaceC7982) this.f9529).get();
                        AbstractC7984.m13429(obj, "Argument must not be null");
                        this.f9530 = obj;
                    }
                } finally {
                }
            }
        }
        return this.f9530;
    }

    /* JADX INFO: renamed from: 飘花落叶言子楪世苏哲兰, reason: contains not printable characters */
    public InterfaceC8047 m6428() {
        if (((InterfaceC8047) this.f9530) == null) {
            synchronized (this) {
                try {
                    if (((InterfaceC8047) this.f9530) == null) {
                        File cacheDir = ((C7707) ((C8044) this.f9529).f22219).f20918.getCacheDir();
                        C6185 c6185 = null;
                        File file = cacheDir == null ? null : new File(cacheDir, "image_manager_disk_cache");
                        if (file != null && (file.isDirectory() || file.mkdirs())) {
                            c6185 = new C6185(file);
                        }
                        this.f9530 = c6185;
                    }
                    if (((InterfaceC8047) this.f9530) == null) {
                        this.f9530 = new C6954(13);
                    }
                } finally {
                }
            }
        }
        return (InterfaceC8047) this.f9530;
    }
}
