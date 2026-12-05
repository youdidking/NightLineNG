package com.youdidking.nightlineng.data.local;

import Y1.n;
import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.room.A;
import androidx.room.C;
import androidx.room.C۰۵۱۴e;
import androidx.room.j;
import androidx.room.u;
import c2.d;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import p۰۴۲m.q0;
import p۰۶۷t2.i;
import p۰۶۸u.k;
import p۰۸۵y1.e;
import p۰۹۰z2.InterfaceC۰۹۱۶e;

/* JADX INFO: loaded from: classes.dex */
public final class SubscriptionDao_Impl implements SubscriptionDao {
    private final u __db;
    private final j __insertionAdapterOfSubscriptionEntity;
    private final C __preparedStmtOfDeleteById;

    public SubscriptionDao_Impl(u uVar) {
        this.__db = uVar;
        this.__insertionAdapterOfSubscriptionEntity = new j(uVar) { // from class: com.youdidking.nightlineng.data.local.SubscriptionDao_Impl.1
            @Override // androidx.room.j
            public void bind(e eVar, SubscriptionEntity subscriptionEntity) {
                eVar.p(1, subscriptionEntity.getId());
                eVar.p(2, subscriptionEntity.getName());
                eVar.p(3, subscriptionEntity.getUrlEncrypted());
                eVar.s(4, subscriptionEntity.isNightLinePanel() ? 1L : 0L);
                if (subscriptionEntity.getLastUpdatedEpochMs() == null) {
                    eVar.F(5);
                } else {
                    eVar.s(5, subscriptionEntity.getLastUpdatedEpochMs().longValue());
                }
                if (subscriptionEntity.getEtag() == null) {
                    eVar.F(6);
                } else {
                    eVar.p(6, subscriptionEntity.getEtag());
                }
                if (subscriptionEntity.getInfoUploadBytes() == null) {
                    eVar.F(7);
                } else {
                    eVar.s(7, subscriptionEntity.getInfoUploadBytes().longValue());
                }
                if (subscriptionEntity.getInfoDownloadBytes() == null) {
                    eVar.F(8);
                } else {
                    eVar.s(8, subscriptionEntity.getInfoDownloadBytes().longValue());
                }
                if (subscriptionEntity.getInfoTotalBytes() == null) {
                    eVar.F(9);
                } else {
                    eVar.s(9, subscriptionEntity.getInfoTotalBytes().longValue());
                }
                if (subscriptionEntity.getInfoExpireEpochSeconds() == null) {
                    eVar.F(10);
                } else {
                    eVar.s(10, subscriptionEntity.getInfoExpireEpochSeconds().longValue());
                }
                if (subscriptionEntity.getProfileTitle() == null) {
                    eVar.F(11);
                } else {
                    eVar.p(11, subscriptionEntity.getProfileTitle());
                }
                eVar.s(12, subscriptionEntity.getInactive() ? 1L : 0L);
            }

            @Override // androidx.room.C
            public String createQuery() {
                return "INSERT OR REPLACE INTO `subscriptions` (`id`,`name`,`urlEncrypted`,`isNightLinePanel`,`lastUpdatedEpochMs`,`etag`,`infoUploadBytes`,`infoDownloadBytes`,`infoTotalBytes`,`infoExpireEpochSeconds`,`profileTitle`,`inactive`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";
            }
        };
        this.__preparedStmtOfDeleteById = new C(uVar) { // from class: com.youdidking.nightlineng.data.local.SubscriptionDao_Impl.2
            @Override // androidx.room.C
            public String createQuery() {
                return "DELETE FROM subscriptions WHERE id = ?";
            }
        };
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.emptyList();
    }

    @Override // com.youdidking.nightlineng.data.local.SubscriptionDao
    public Object deleteById(final String str, d dVar) {
        return Y0.d.y(this.__db, new Callable<n>() { // from class: com.youdidking.nightlineng.data.local.SubscriptionDao_Impl.4
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public n call() {
                e eVarAcquire = SubscriptionDao_Impl.this.__preparedStmtOfDeleteById.acquire();
                eVarAcquire.p(1, str);
                try {
                    SubscriptionDao_Impl.this.__db.beginTransaction();
                    try {
                        eVarAcquire.v();
                        SubscriptionDao_Impl.this.__db.setTransactionSuccessful();
                        n nVar = n.f۶۷۷۲a;
                        SubscriptionDao_Impl.this.__db.endTransaction();
                        SubscriptionDao_Impl.this.__preparedStmtOfDeleteById.release(eVarAcquire);
                        return nVar;
                    } catch (Throwable th) {
                        SubscriptionDao_Impl.this.__db.endTransaction();
                        throw th;
                    }
                } catch (Throwable th2) {
                    SubscriptionDao_Impl.this.__preparedStmtOfDeleteById.release(eVarAcquire);
                    throw th2;
                }
            }
        }, dVar);
    }

    @Override // com.youdidking.nightlineng.data.local.SubscriptionDao
    public Object getAllOnce(d dVar) {
        final A a3 = A.a(0, "SELECT * FROM subscriptions");
        return Y0.d.x(this.__db, new CancellationSignal(), new Callable<List<SubscriptionEntity>>() { // from class: com.youdidking.nightlineng.data.local.SubscriptionDao_Impl.6
            @Override // java.util.concurrent.Callable
            public List<SubscriptionEntity> call() {
                Cursor cursorJ = k.j(SubscriptionDao_Impl.this.__db, a3);
                try {
                    int iE = i.e(cursorJ, "id");
                    int iE2 = i.e(cursorJ, "name");
                    int iE3 = i.e(cursorJ, "urlEncrypted");
                    int iE4 = i.e(cursorJ, "isNightLinePanel");
                    int iE5 = i.e(cursorJ, "lastUpdatedEpochMs");
                    int iE6 = i.e(cursorJ, "etag");
                    int iE7 = i.e(cursorJ, "infoUploadBytes");
                    int iE8 = i.e(cursorJ, "infoDownloadBytes");
                    int iE9 = i.e(cursorJ, "infoTotalBytes");
                    int iE10 = i.e(cursorJ, "infoExpireEpochSeconds");
                    int iE11 = i.e(cursorJ, "profileTitle");
                    int iE12 = i.e(cursorJ, "inactive");
                    ArrayList arrayList = new ArrayList(cursorJ.getCount());
                    while (cursorJ.moveToNext()) {
                        int i3 = iE;
                        arrayList.add(new SubscriptionEntity(cursorJ.getString(iE), cursorJ.getString(iE2), cursorJ.getString(iE3), cursorJ.getInt(iE4) != 0, cursorJ.isNull(iE5) ? null : Long.valueOf(cursorJ.getLong(iE5)), cursorJ.isNull(iE6) ? null : cursorJ.getString(iE6), cursorJ.isNull(iE7) ? null : Long.valueOf(cursorJ.getLong(iE7)), cursorJ.isNull(iE8) ? null : Long.valueOf(cursorJ.getLong(iE8)), cursorJ.isNull(iE9) ? null : Long.valueOf(cursorJ.getLong(iE9)), cursorJ.isNull(iE10) ? null : Long.valueOf(cursorJ.getLong(iE10)), cursorJ.isNull(iE11) ? null : cursorJ.getString(iE11), cursorJ.getInt(iE12) != 0));
                        iE = i3;
                    }
                    return arrayList;
                } finally {
                    cursorJ.close();
                    a3.b();
                }
            }
        }, dVar);
    }

    @Override // com.youdidking.nightlineng.data.local.SubscriptionDao
    public Object getById(String str, d dVar) {
        final A a3 = A.a(1, "SELECT * FROM subscriptions WHERE id = ?");
        a3.p(1, str);
        return Y0.d.x(this.__db, new CancellationSignal(), new Callable<SubscriptionEntity>() { // from class: com.youdidking.nightlineng.data.local.SubscriptionDao_Impl.7
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public SubscriptionEntity call() {
                Cursor cursorJ = k.j(SubscriptionDao_Impl.this.__db, a3);
                try {
                    int iE = i.e(cursorJ, "id");
                    int iE2 = i.e(cursorJ, "name");
                    int iE3 = i.e(cursorJ, "urlEncrypted");
                    int iE4 = i.e(cursorJ, "isNightLinePanel");
                    int iE5 = i.e(cursorJ, "lastUpdatedEpochMs");
                    int iE6 = i.e(cursorJ, "etag");
                    int iE7 = i.e(cursorJ, "infoUploadBytes");
                    int iE8 = i.e(cursorJ, "infoDownloadBytes");
                    int iE9 = i.e(cursorJ, "infoTotalBytes");
                    int iE10 = i.e(cursorJ, "infoExpireEpochSeconds");
                    int iE11 = i.e(cursorJ, "profileTitle");
                    int iE12 = i.e(cursorJ, "inactive");
                    SubscriptionEntity subscriptionEntity = null;
                    if (cursorJ.moveToFirst()) {
                        subscriptionEntity = new SubscriptionEntity(cursorJ.getString(iE), cursorJ.getString(iE2), cursorJ.getString(iE3), cursorJ.getInt(iE4) != 0, cursorJ.isNull(iE5) ? null : Long.valueOf(cursorJ.getLong(iE5)), cursorJ.isNull(iE6) ? null : cursorJ.getString(iE6), cursorJ.isNull(iE7) ? null : Long.valueOf(cursorJ.getLong(iE7)), cursorJ.isNull(iE8) ? null : Long.valueOf(cursorJ.getLong(iE8)), cursorJ.isNull(iE9) ? null : Long.valueOf(cursorJ.getLong(iE9)), cursorJ.isNull(iE10) ? null : Long.valueOf(cursorJ.getLong(iE10)), cursorJ.isNull(iE11) ? null : cursorJ.getString(iE11), cursorJ.getInt(iE12) != 0);
                    }
                    return subscriptionEntity;
                } finally {
                    cursorJ.close();
                    a3.b();
                }
            }
        }, dVar);
    }

    @Override // com.youdidking.nightlineng.data.local.SubscriptionDao
    public InterfaceC۰۹۱۶e observeAll() {
        final A a3 = A.a(0, "SELECT * FROM subscriptions ORDER BY name");
        return new q0(new C۰۵۱۴e(this.__db, new String[]{"subscriptions"}, new Callable<List<SubscriptionEntity>>() { // from class: com.youdidking.nightlineng.data.local.SubscriptionDao_Impl.5
            public void finalize() {
                a3.b();
            }

            @Override // java.util.concurrent.Callable
            public List<SubscriptionEntity> call() {
                Cursor cursorJ = k.j(SubscriptionDao_Impl.this.__db, a3);
                try {
                    int iE = i.e(cursorJ, "id");
                    int iE2 = i.e(cursorJ, "name");
                    int iE3 = i.e(cursorJ, "urlEncrypted");
                    int iE4 = i.e(cursorJ, "isNightLinePanel");
                    int iE5 = i.e(cursorJ, "lastUpdatedEpochMs");
                    int iE6 = i.e(cursorJ, "etag");
                    int iE7 = i.e(cursorJ, "infoUploadBytes");
                    int iE8 = i.e(cursorJ, "infoDownloadBytes");
                    int iE9 = i.e(cursorJ, "infoTotalBytes");
                    int iE10 = i.e(cursorJ, "infoExpireEpochSeconds");
                    int iE11 = i.e(cursorJ, "profileTitle");
                    int iE12 = i.e(cursorJ, "inactive");
                    ArrayList arrayList = new ArrayList(cursorJ.getCount());
                    while (cursorJ.moveToNext()) {
                        int i3 = iE;
                        arrayList.add(new SubscriptionEntity(cursorJ.getString(iE), cursorJ.getString(iE2), cursorJ.getString(iE3), cursorJ.getInt(iE4) != 0, cursorJ.isNull(iE5) ? null : Long.valueOf(cursorJ.getLong(iE5)), cursorJ.isNull(iE6) ? null : cursorJ.getString(iE6), cursorJ.isNull(iE7) ? null : Long.valueOf(cursorJ.getLong(iE7)), cursorJ.isNull(iE8) ? null : Long.valueOf(cursorJ.getLong(iE8)), cursorJ.isNull(iE9) ? null : Long.valueOf(cursorJ.getLong(iE9)), cursorJ.isNull(iE10) ? null : Long.valueOf(cursorJ.getLong(iE10)), cursorJ.isNull(iE11) ? null : cursorJ.getString(iE11), cursorJ.getInt(iE12) != 0));
                        iE = i3;
                    }
                    return arrayList;
                } finally {
                    cursorJ.close();
                }
            }
        }, null));
    }

    @Override // com.youdidking.nightlineng.data.local.SubscriptionDao
    public Object upsert(final SubscriptionEntity subscriptionEntity, d dVar) {
        return Y0.d.y(this.__db, new Callable<n>() { // from class: com.youdidking.nightlineng.data.local.SubscriptionDao_Impl.3
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public n call() {
                SubscriptionDao_Impl.this.__db.beginTransaction();
                try {
                    SubscriptionDao_Impl.this.__insertionAdapterOfSubscriptionEntity.insert(subscriptionEntity);
                    SubscriptionDao_Impl.this.__db.setTransactionSuccessful();
                    return n.f۶۷۷۲a;
                } finally {
                    SubscriptionDao_Impl.this.__db.endTransaction();
                }
            }
        }, dVar);
    }
}
