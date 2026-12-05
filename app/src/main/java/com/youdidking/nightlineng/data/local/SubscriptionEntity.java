package com.youdidking.nightlineng.data.local;

import A.k;
import p۰۳۸l.H;
import p۰۴۵m2.e;
import p۰۴۵m2.j;

/* JADX INFO: loaded from: classes.dex */
public final class SubscriptionEntity {
    public static final int $stable = 0;
    private final String etag;
    private final String id;
    private final boolean inactive;
    private final Long infoDownloadBytes;
    private final Long infoExpireEpochSeconds;
    private final Long infoTotalBytes;
    private final Long infoUploadBytes;
    private final boolean isNightLinePanel;
    private final Long lastUpdatedEpochMs;
    private final String name;
    private final String profileTitle;
    private final String urlEncrypted;

    public SubscriptionEntity(String str, String str2, String str3, boolean z3, Long l3, String str4, Long l4, Long l5, Long l6, Long l7, String str5, boolean z4) {
        j.f(str, "id");
        j.f(str2, "name");
        j.f(str3, "urlEncrypted");
        this.id = str;
        this.name = str2;
        this.urlEncrypted = str3;
        this.isNightLinePanel = z3;
        this.lastUpdatedEpochMs = l3;
        this.etag = str4;
        this.infoUploadBytes = l4;
        this.infoDownloadBytes = l5;
        this.infoTotalBytes = l6;
        this.infoExpireEpochSeconds = l7;
        this.profileTitle = str5;
        this.inactive = z4;
    }

    public final String component1() {
        return this.id;
    }

    public final Long component10() {
        return this.infoExpireEpochSeconds;
    }

    public final String component11() {
        return this.profileTitle;
    }

    public final boolean component12() {
        return this.inactive;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.urlEncrypted;
    }

    public final boolean component4() {
        return this.isNightLinePanel;
    }

    public final Long component5() {
        return this.lastUpdatedEpochMs;
    }

    public final String component6() {
        return this.etag;
    }

    public final Long component7() {
        return this.infoUploadBytes;
    }

    public final Long component8() {
        return this.infoDownloadBytes;
    }

    public final Long component9() {
        return this.infoTotalBytes;
    }

    public final SubscriptionEntity copy(String str, String str2, String str3, boolean z3, Long l3, String str4, Long l4, Long l5, Long l6, Long l7, String str5, boolean z4) {
        j.f(str, "id");
        j.f(str2, "name");
        j.f(str3, "urlEncrypted");
        return new SubscriptionEntity(str, str2, str3, z3, l3, str4, l4, l5, l6, l7, str5, z4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SubscriptionEntity)) {
            return false;
        }
        SubscriptionEntity subscriptionEntity = (SubscriptionEntity) obj;
        return j.a(this.id, subscriptionEntity.id) && j.a(this.name, subscriptionEntity.name) && j.a(this.urlEncrypted, subscriptionEntity.urlEncrypted) && this.isNightLinePanel == subscriptionEntity.isNightLinePanel && j.a(this.lastUpdatedEpochMs, subscriptionEntity.lastUpdatedEpochMs) && j.a(this.etag, subscriptionEntity.etag) && j.a(this.infoUploadBytes, subscriptionEntity.infoUploadBytes) && j.a(this.infoDownloadBytes, subscriptionEntity.infoDownloadBytes) && j.a(this.infoTotalBytes, subscriptionEntity.infoTotalBytes) && j.a(this.infoExpireEpochSeconds, subscriptionEntity.infoExpireEpochSeconds) && j.a(this.profileTitle, subscriptionEntity.profileTitle) && this.inactive == subscriptionEntity.inactive;
    }

    public final String getEtag() {
        return this.etag;
    }

    public final String getId() {
        return this.id;
    }

    public final boolean getInactive() {
        return this.inactive;
    }

    public final Long getInfoDownloadBytes() {
        return this.infoDownloadBytes;
    }

    public final Long getInfoExpireEpochSeconds() {
        return this.infoExpireEpochSeconds;
    }

    public final Long getInfoTotalBytes() {
        return this.infoTotalBytes;
    }

    public final Long getInfoUploadBytes() {
        return this.infoUploadBytes;
    }

    public final Long getLastUpdatedEpochMs() {
        return this.lastUpdatedEpochMs;
    }

    public final String getName() {
        return this.name;
    }

    public final String getProfileTitle() {
        return this.profileTitle;
    }

    public final String getUrlEncrypted() {
        return this.urlEncrypted;
    }

    public int hashCode() {
        int iC = H.c(k.b(k.b(this.id.hashCode() * 31, 31, this.name), 31, this.urlEncrypted), 31, this.isNightLinePanel);
        Long l3 = this.lastUpdatedEpochMs;
        int iHashCode = (iC + (l3 == null ? 0 : l3.hashCode())) * 31;
        String str = this.etag;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Long l4 = this.infoUploadBytes;
        int iHashCode3 = (iHashCode2 + (l4 == null ? 0 : l4.hashCode())) * 31;
        Long l5 = this.infoDownloadBytes;
        int iHashCode4 = (iHashCode3 + (l5 == null ? 0 : l5.hashCode())) * 31;
        Long l6 = this.infoTotalBytes;
        int iHashCode5 = (iHashCode4 + (l6 == null ? 0 : l6.hashCode())) * 31;
        Long l7 = this.infoExpireEpochSeconds;
        int iHashCode6 = (iHashCode5 + (l7 == null ? 0 : l7.hashCode())) * 31;
        String str2 = this.profileTitle;
        return Boolean.hashCode(this.inactive) + ((iHashCode6 + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final boolean isNightLinePanel() {
        return this.isNightLinePanel;
    }

    public String toString() {
        return "SubscriptionEntity(id=" + this.id + ", name=" + this.name + ", urlEncrypted=" + this.urlEncrypted + ", isNightLinePanel=" + this.isNightLinePanel + ", lastUpdatedEpochMs=" + this.lastUpdatedEpochMs + ", etag=" + this.etag + ", infoUploadBytes=" + this.infoUploadBytes + ", infoDownloadBytes=" + this.infoDownloadBytes + ", infoTotalBytes=" + this.infoTotalBytes + ", infoExpireEpochSeconds=" + this.infoExpireEpochSeconds + ", profileTitle=" + this.profileTitle + ", inactive=" + this.inactive + ")";
    }

    public /* synthetic */ SubscriptionEntity(String str, String str2, String str3, boolean z3, Long l3, String str4, Long l4, Long l5, Long l6, Long l7, String str5, boolean z4, int i3, e eVar) {
        this(str, str2, str3, z3, l3, (i3 & 32) != 0 ? null : str4, (i3 & 64) != 0 ? null : l4, (i3 & 128) != 0 ? null : l5, (i3 & 256) != 0 ? null : l6, (i3 & 512) != 0 ? null : l7, (i3 & 1024) != 0 ? null : str5, (i3 & 2048) != 0 ? false : z4);
    }
}
