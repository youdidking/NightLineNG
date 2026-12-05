package com.youdidking.nightlineng.data.local;

import c2.d;
import p۰۹۰z2.InterfaceC۰۹۱۶e;

/* JADX INFO: loaded from: classes.dex */
public interface ProfileDao {
    Object clearAll(d dVar);

    Object delete(ProfileEntity profileEntity, d dVar);

    Object deleteById(String str, d dVar);

    Object deleteBySubscription(String str, d dVar);

    Object getAllOnce(d dVar);

    InterfaceC۰۹۱۶e observeAll();

    Object upsert(ProfileEntity profileEntity, d dVar);
}
