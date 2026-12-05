package com.youdidking.nightlineng.data.local;

import androidx.room.u;

/* JADX INFO: loaded from: classes.dex */
public abstract class NightLineDatabase extends u {
    public static final int $stable = 0;

    public abstract ProfileDao profileDao();

    public abstract SubscriptionDao subscriptionDao();
}
