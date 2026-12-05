package p۰۳۱j;

import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import p۰۴۵m2.j;

/* JADX INFO: renamed from: j.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C۰۵۸۸c implements Iterator, Map.Entry {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f۸۵۷۰h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f۸۵۷۱i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f۸۵۷۲j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C۰۵۹۰e f۸۵۷۳k;

    public C۰۵۸۸c(C۰۵۹۰e r3) {
        this.f۸۵۷۳k = r3;
        this.f۸۵۷۰h = r3.f۸۵۵۷j - 1;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!this.f۸۵۷۲j) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Object key = entry.getKey();
        int i3 = this.f۸۵۷۱i;
        C۰۵۹۰e r3 = this.f۸۵۷۳k;
        return j.a(key, r3.e(i3)) && j.a(entry.getValue(), r3.h(this.f۸۵۷۱i));
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        if (this.f۸۵۷۲j) {
            return this.f۸۵۷۳k.e(this.f۸۵۷۱i);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (this.f۸۵۷۲j) {
            return this.f۸۵۷۳k.h(this.f۸۵۷۱i);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f۸۵۷۱i < this.f۸۵۷۰h;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        if (!this.f۸۵۷۲j) {
            throw new IllegalStateException("This container does not support retaining Map.Entry objects");
        }
        int i3 = this.f۸۵۷۱i;
        C۰۵۹۰e r3 = this.f۸۵۷۳k;
        Object objE = r3.e(i3);
        Object objH = r3.h(this.f۸۵۷۱i);
        return (objE == null ? 0 : objE.hashCode()) ^ (objH != null ? objH.hashCode() : 0);
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f۸۵۷۱i++;
        this.f۸۵۷۲j = true;
        return this;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f۸۵۷۲j) {
            throw new IllegalStateException();
        }
        this.f۸۵۷۳k.f(this.f۸۵۷۱i);
        this.f۸۵۷۱i--;
        this.f۸۵۷۰h--;
        this.f۸۵۷۲j = false;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (this.f۸۵۷۲j) {
            return this.f۸۵۷۳k.g(this.f۸۵۷۱i, obj);
        }
        throw new IllegalStateException("This container does not support retaining Map.Entry objects");
    }

    public final String toString() {
        return getKey() + "=" + getValue();
    }
}
