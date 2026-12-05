package com.youdidking.nightlineng.data.local;

import c2.d;
import p۰۹۰z2.InterfaceC۰۹۱۶e;

/* JADX INFO: loaded from: classes.dex */
public interface SubscriptionDao {
    Object deleteById(String str, d dVar);

    Object getAllOnce(d dVar);

    Object getById(String str, d dVar);

    InterfaceC۰۹۱۶e observeAll();

    Object upsert(SubscriptionEntity subscriptionEntity, d dVar);
}
