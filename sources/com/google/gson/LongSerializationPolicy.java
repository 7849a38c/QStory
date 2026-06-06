package com.google.gson;

/* JADX INFO: compiled from: r8-map-id-8e5ce7c8abc92ac3b3b6b9eadbfc530e44d7bb0ed4020b291c750c8fca025ebe */
/* JADX INFO: loaded from: classes.dex */
public enum LongSerializationPolicy {
    DEFAULT { // from class: com.google.gson.LongSerializationPolicy.1
        @Override // com.google.gson.LongSerializationPolicy
        public AbstractC3256 serialize(Long l) {
            return l == null ? C3253.f10946 : new C3247(l);
        }
    },
    STRING { // from class: com.google.gson.LongSerializationPolicy.2
        @Override // com.google.gson.LongSerializationPolicy
        public AbstractC3256 serialize(Long l) {
            return l == null ? C3253.f10946 : new C3247(l.toString());
        }
    };

    public abstract AbstractC3256 serialize(Long l);
}
