package p۰۷۷w1;

import X.d;
import Z1.n;
import Z1.x;
import android.database.Cursor;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import p۰۰۲a2.b;
import p۰۰۲a2.f;
import p۰۰۲a2.h;
import p۰۴۵m2.j;
import p۰۸۵y1.a;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f۱۱۶۶۷a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f۱۱۶۶۸b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Set f۱۱۶۶۹c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set f۱۱۶۷۰d;

    public e(String str, Map map, AbstractSet abstractSet, AbstractSet abstractSet2) {
        j.f(abstractSet, "foreignKeys");
        this.f۱۱۶۶۷a = str;
        this.f۱۱۶۶۸b = map;
        this.f۱۱۶۶۹c = abstractSet;
        this.f۱۱۶۷۰d = abstractSet2;
    }

    public static final e a(a aVar, String str) throws IllegalAccessException, IOException, InvocationTargetException {
        Map mapB;
        h hVarL;
        h hVar;
        String str2;
        int i3;
        int i4;
        Throwable th;
        d dVar;
        a aVar2 = aVar;
        j.f(aVar2, "database");
        StringBuilder sb = new StringBuilder("PRAGMA table_info(`");
        sb.append(str);
        String str3 = "`)";
        sb.append("`)");
        Cursor cursorM = aVar2.M(sb.toString());
        try {
            String str4 = "name";
            if (cursorM.getColumnCount() <= 0) {
                mapB = x.f۶۸۷۸h;
                d.q(cursorM, null);
            } else {
                int columnIndex = cursorM.getColumnIndex("name");
                int columnIndex2 = cursorM.getColumnIndex("type");
                int columnIndex3 = cursorM.getColumnIndex("notnull");
                int columnIndex4 = cursorM.getColumnIndex("pk");
                int columnIndex5 = cursorM.getColumnIndex("dflt_value");
                f fVar = new f();
                while (cursorM.moveToNext()) {
                    String string = cursorM.getString(columnIndex);
                    String string2 = cursorM.getString(columnIndex2);
                    boolean z3 = cursorM.getInt(columnIndex3) != 0;
                    int i5 = cursorM.getInt(columnIndex4);
                    String string3 = cursorM.getString(columnIndex5);
                    j.e(string, "name");
                    j.e(string2, "type");
                    fVar.put(string, new a(string, string2, z3, i5, string3, 2));
                    columnIndex = columnIndex;
                }
                mapB = fVar.b();
                d.q(cursorM, null);
            }
            Cursor cursorM2 = aVar2.M("PRAGMA foreign_key_list(`" + str + "`)");
            try {
                int columnIndex6 = cursorM2.getColumnIndex("id");
                int columnIndex7 = cursorM2.getColumnIndex("seq");
                int columnIndex8 = cursorM2.getColumnIndex("table");
                int columnIndex9 = cursorM2.getColumnIndex("on_delete");
                int columnIndex10 = cursorM2.getColumnIndex("on_update");
                int columnIndex11 = cursorM2.getColumnIndex("id");
                int columnIndex12 = cursorM2.getColumnIndex("seq");
                int columnIndex13 = cursorM2.getColumnIndex("from");
                int columnIndex14 = cursorM2.getColumnIndex("to");
                b bVarU = d.u();
                while (cursorM2.moveToNext()) {
                    String str5 = str4;
                    int i6 = cursorM2.getInt(columnIndex11);
                    int i7 = columnIndex11;
                    int i8 = cursorM2.getInt(columnIndex12);
                    int i9 = columnIndex12;
                    String string4 = cursorM2.getString(columnIndex13);
                    int i10 = columnIndex13;
                    j.e(string4, "cursor.getString(fromColumnIndex)");
                    String string5 = cursorM2.getString(columnIndex14);
                    j.e(string5, "cursor.getString(toColumnIndex)");
                    bVarU.add(new c(i6, string4, string5, i8));
                    mapB = mapB;
                    str4 = str5;
                    columnIndex11 = i7;
                    columnIndex12 = i9;
                    columnIndex13 = i10;
                    columnIndex14 = columnIndex14;
                }
                Map map = mapB;
                String str6 = str4;
                List listT0 = n.t0(d.m(bVarU));
                cursorM2.moveToPosition(-1);
                h hVar2 = new h();
                while (cursorM2.moveToNext()) {
                    if (cursorM2.getInt(columnIndex7) == 0) {
                        int i11 = cursorM2.getInt(columnIndex6);
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList<c> arrayList3 = new ArrayList();
                        for (Object obj : listT0) {
                            List list = listT0;
                            if (((c) obj).f۱۱۶۵۹h == i11) {
                                arrayList3.add(obj);
                            }
                            listT0 = list;
                        }
                        List list2 = listT0;
                        for (c cVar : arrayList3) {
                            arrayList.add(cVar.f۱۱۶۶۱j);
                            arrayList2.add(cVar.f۱۱۶۶۲k);
                        }
                        String string6 = cursorM2.getString(columnIndex8);
                        j.e(string6, "cursor.getString(tableColumnIndex)");
                        String string7 = cursorM2.getString(columnIndex9);
                        j.e(string7, "cursor.getString(onDeleteColumnIndex)");
                        String string8 = cursorM2.getString(columnIndex10);
                        j.e(string8, "cursor.getString(onUpdateColumnIndex)");
                        hVar2.add(new b(string6, string7, string8, arrayList, arrayList2));
                        columnIndex6 = columnIndex6;
                        listT0 = list2;
                    }
                }
                h hVarL2 = Y0.d.l(hVar2);
                d.q(cursorM2, null);
                Cursor cursorM3 = aVar2.M("PRAGMA index_list(`" + str + "`)");
                String str7 = str6;
                try {
                    int columnIndex15 = cursorM3.getColumnIndex(str7);
                    int columnIndex16 = cursorM3.getColumnIndex("origin");
                    int columnIndex17 = cursorM3.getColumnIndex("unique");
                    if (columnIndex15 == -1 || columnIndex16 == -1 || columnIndex17 == -1) {
                        hVarL = null;
                        d.q(cursorM3, null);
                    } else {
                        h hVar3 = new h();
                        while (cursorM3.moveToNext()) {
                            if ("c".equals(cursorM3.getString(columnIndex16))) {
                                String string9 = cursorM3.getString(columnIndex15);
                                boolean z4 = cursorM3.getInt(columnIndex17) == 1;
                                j.e(string9, str7);
                                Cursor cursorM4 = aVar2.M("PRAGMA index_xinfo(`" + string9 + str3);
                                try {
                                    int columnIndex18 = cursorM4.getColumnIndex("seqno");
                                    int columnIndex19 = cursorM4.getColumnIndex("cid");
                                    int columnIndex20 = cursorM4.getColumnIndex(str7);
                                    int columnIndex21 = cursorM4.getColumnIndex("desc");
                                    String str8 = str7;
                                    if (columnIndex18 == -1 || columnIndex19 == -1 || columnIndex20 == -1 || columnIndex21 == -1) {
                                        str2 = str3;
                                        i3 = columnIndex16;
                                        i4 = columnIndex17;
                                        th = null;
                                        d.q(cursorM4, null);
                                        dVar = null;
                                    } else {
                                        TreeMap treeMap = new TreeMap();
                                        TreeMap treeMap2 = new TreeMap();
                                        while (cursorM4.moveToNext()) {
                                            if (cursorM4.getInt(columnIndex19) >= 0) {
                                                int i12 = cursorM4.getInt(columnIndex18);
                                                String str9 = str3;
                                                String string10 = cursorM4.getString(columnIndex20);
                                                int i13 = columnIndex21;
                                                String str10 = cursorM4.getInt(columnIndex21) > 0 ? "DESC" : "ASC";
                                                int i14 = columnIndex16;
                                                Integer numValueOf = Integer.valueOf(i12);
                                                j.e(string10, "columnName");
                                                treeMap.put(numValueOf, string10);
                                                treeMap2.put(Integer.valueOf(i12), str10);
                                                str3 = str9;
                                                columnIndex16 = i14;
                                                columnIndex21 = i13;
                                                columnIndex17 = columnIndex17;
                                            }
                                        }
                                        str2 = str3;
                                        i3 = columnIndex16;
                                        i4 = columnIndex17;
                                        Collection collectionValues = treeMap.values();
                                        j.e(collectionValues, "columnsMap.values");
                                        List listZ0 = n.z0(collectionValues);
                                        Collection collectionValues2 = treeMap2.values();
                                        j.e(collectionValues2, "ordersMap.values");
                                        dVar = new d(string9, z4, listZ0, n.z0(collectionValues2));
                                        d.q(cursorM4, null);
                                        th = null;
                                    }
                                    if (dVar == null) {
                                        d.q(cursorM3, th);
                                        hVar = null;
                                        return new e(str, map, hVarL2, hVar);
                                    }
                                    hVar3.add(dVar);
                                    aVar2 = aVar;
                                    str7 = str8;
                                    columnIndex15 = columnIndex15;
                                    str3 = str2;
                                    columnIndex16 = i3;
                                    columnIndex17 = i4;
                                } catch (Throwable th2) {
                                    try {
                                        throw th2;
                                    } catch (Throwable th3) {
                                        d.q(cursorM4, th2);
                                        throw th3;
                                    }
                                }
                            }
                        }
                        hVarL = Y0.d.l(hVar3);
                        d.q(cursorM3, null);
                    }
                    hVar = hVarL;
                    return new e(str, map, hVarL2, hVar);
                } catch (Throwable th4) {
                    try {
                        throw th4;
                    } catch (Throwable th5) {
                        d.q(cursorM3, th4);
                        throw th5;
                    }
                }
            } catch (Throwable th6) {
                try {
                    throw th6;
                } catch (Throwable th7) {
                    d.q(cursorM2, th6);
                    throw th7;
                }
            }
        } catch (Throwable th8) {
            try {
                throw th8;
            } catch (Throwable th9) {
                d.q(cursorM, th8);
                throw th9;
            }
        }
    }

    public final boolean equals(Object obj) {
        Set set;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (!j.a(this.f۱۱۶۶۷a, eVar.f۱۱۶۶۷a) || !j.a(this.f۱۱۶۶۸b, eVar.f۱۱۶۶۸b) || !j.a(this.f۱۱۶۶۹c, eVar.f۱۱۶۶۹c)) {
            return false;
        }
        Set set2 = this.f۱۱۶۷۰d;
        if (set2 == null || (set = eVar.f۱۱۶۷۰d) == null) {
            return true;
        }
        return j.a(set2, set);
    }

    public final int hashCode() {
        return this.f۱۱۶۶۹c.hashCode() + ((this.f۱۱۶۶۸b.hashCode() + (this.f۱۱۶۶۷a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "TableInfo{name='" + this.f۱۱۶۶۷a + "', columns=" + this.f۱۱۶۶۸b + ", foreignKeys=" + this.f۱۱۶۶۹c + ", indices=" + this.f۱۱۶۷۰d + '}';
    }
}
