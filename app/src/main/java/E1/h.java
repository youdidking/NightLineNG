package E1;

import android.app.ActivityManager;
import android.content.Context;
import com.youdidking.nightlineng.data.local.MigrationsKt;
import com.youdidking.nightlineng.data.local.NightLineDatabase;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes.dex */
public final class h implements X1.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f۱۸۴۸a;

    public h(i iVar) {
        this.f۱۸۴۸a = iVar;
    }

    @Override // X1.b
    public final Object get() {
        Context context = this.f۱۸۴۸a.f۱۸۴۹a.f۲۴۰۵h;
        if (context == null) {
            throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
        }
        if (!(!p۰۷۱u2.g.H("nightline.db"))) {
            throw new IllegalArgumentException("Cannot build a database with null or empty name. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder".toString());
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        androidx.room.t tVar = new androidx.room.t(0);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        v1.a[] aVarArr = {MigrationsKt.getMIGRATION_1_2(), MigrationsKt.getMIGRATION_2_3(), MigrationsKt.getMIGRATION_3_4(), MigrationsKt.getMIGRATION_4_5(), MigrationsKt.getMIGRATION_5_6(), MigrationsKt.getMIGRATION_6_7()};
        HashSet hashSet = new HashSet();
        for (int i3 = 0; i3 < 6; i3++) {
            v1.a aVar = aVarArr[i3];
            hashSet.add(Integer.valueOf(aVar.startVersion));
            hashSet.add(Integer.valueOf(aVar.endVersion));
        }
        tVar.a((v1.a[]) Arrays.copyOf(aVarArr, 6));
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            if (!(!linkedHashSet.contains(Integer.valueOf(iIntValue)))) {
                throw new IllegalArgumentException(A.k.d(iIntValue, "Inconsistency detected. A Migration was supplied to addMigration(Migration... migrations) that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(int... startVersions). Start version: ").toString());
            }
        }
        V2.d dVar = new V2.d(29);
        Object systemService = context.getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        androidx.room.h hVar = new androidx.room.h(context, dVar, tVar, arrayList, (activityManager == null || activityManager.isLowRamDevice()) ? 2 : 3, linkedHashSet, arrayList2, arrayList3);
        Package r3 = NightLineDatabase.class.getPackage();
        p۰۴۵m2.j.c(r3);
        String name = r3.getName();
        String canonicalName = NightLineDatabase.class.getCanonicalName();
        p۰۴۵m2.j.c(canonicalName);
        p۰۴۵m2.j.e(name, "fullPackage");
        if (name.length() != 0) {
            canonicalName = canonicalName.substring(name.length() + 1);
            p۰۴۵m2.j.e(canonicalName, "this as java.lang.String).substring(startIndex)");
        }
        String strConcat = p۰۷۱u2.n.s(canonicalName, '.', '_').concat("_Impl");
        try {
            Class<?> cls = Class.forName(name.length() == 0 ? strConcat : name + '.' + strConcat, true, NightLineDatabase.class.getClassLoader());
            p۰۴۵m2.j.d(cls, "null cannot be cast to non-null type java.lang.Class<T of androidx.room.Room.getGeneratedImplementation>");
            androidx.room.u uVar = (androidx.room.u) cls.getDeclaredConstructor(null).newInstance(null);
            uVar.init(hVar);
            return (NightLineDatabase) uVar;
        } catch (ClassNotFoundException unused) {
            throw new RuntimeException("Cannot find implementation for " + NightLineDatabase.class.getCanonicalName() + ". " + strConcat + " does not exist");
        } catch (IllegalAccessException unused2) {
            throw new RuntimeException("Cannot access the constructor " + NightLineDatabase.class.getCanonicalName());
        } catch (InstantiationException unused3) {
            throw new RuntimeException("Failed to create an instance of " + NightLineDatabase.class.getCanonicalName());
        }
    }
}
