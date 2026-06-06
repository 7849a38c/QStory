package com.bumptech.glide;

import androidx.profileinstaller.AbstractC2442;
import java.util.List;
import p228.InterfaceC8028;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public class Registry$NoModelLoaderAvailableException extends Registry$MissingComponentException {
    public <M> Registry$NoModelLoaderAvailableException(M m, List<InterfaceC8028> list) {
        super("Found ModelLoaders for model class: " + list + ", but none that handle this specific model instance: " + m);
    }

    public Registry$NoModelLoaderAvailableException(Object obj) {
        super(AbstractC2442.m4571(obj, new StringBuilder("Failed to find any ModelLoaders registered for model class: ")));
    }

    public Registry$NoModelLoaderAvailableException(Class<?> cls, Class<?> cls2) {
        super("Failed to find any ModelLoaders for model: " + cls + " and data: " + cls2);
    }
}
