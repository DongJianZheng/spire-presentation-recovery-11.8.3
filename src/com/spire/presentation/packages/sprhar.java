/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprlpb
 *  com.spire.presentation.packages.sprqok
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprlpb;
import com.spire.presentation.packages.sprqok;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprhar
extends recovery.build.EnumBase<sprhar> {
    private int spr_u2020_;
    public static final /* enum */ sprhar spr_u2026_ = new sprhar(sprlpb.spr_u2156__u201C_(";)933%)\u000e\b\u0013\u0014\u001d%4\u001b\u0017\u001f"), 0, sprqok.spr_u2156__u201C_("\"# 9*/0\u0004\u0011\u0019\r\u0017<>\u0002\u001d\u0006"), 0);
    public static final /* enum */ sprhar spr_u203C_ = new sprhar(sprlpb.spr_u2156__u201C_("3\u0014\u000e%IH%3\u0014\u001e\u001f\u0002"), 1, sprqok.spr_u2156__u201C_("9\r\u0004<CQ/*\u001e\u0007\u0015\u001b"), 1);
    private static final /* synthetic */ sprhar[] spr_u201D_;
    private String spr_u2031_;

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2031_;
    }

    public static sprhar valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprhar.class, name);
    }

    public static sprhar[] values() {
        return (sprhar[])spr_u201D_.clone();
    }

    static {
        sprhar[] sprharArray = new sprhar[2];
        sprharArray[0] = spr_u2026_;
        sprharArray[1] = spr_u203C_;
        spr_u201D_ = sprharArray;
    }

    public int spr_u2540_() {
        return this.spr_u2020_;
    }

    private sprhar(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2031_ = displayName;
        this.spr_u2020_ = value;
    }
}

