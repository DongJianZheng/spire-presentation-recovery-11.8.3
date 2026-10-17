/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprtrda
 *  com.spire.presentation.packages.sprxqy
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprtrda;
import com.spire.presentation.packages.sprxqy;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class sprnks
extends recovery.build.EnumBase<sprnks> {
    public static final /* enum */ sprnks spr_u2019_ = new sprnks(sprxqy.spr_u2156__u201C_("\u001ed\u001c`\u000fm\u000e"), 0, "Default", -1);
    private int spr_u00B6_;
    public static final /* enum */ sprnks spr_u201C_;
    private static final /* synthetic */ sprnks[] spr_u2018_;
    private String spr_u2020_;
    public static final /* enum */ sprnks spr_u2026_;
    public static final /* enum */ sprnks spr_u203C_;
    public static final /* enum */ sprnks spr_u201D_;
    public static final /* enum */ sprnks spr_u2031_;

    private sprnks(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2020_ = displayName;
        this.spr_u00B6_ = value;
    }

    public static sprnks valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprnks.class, name);
    }

    public static sprnks[] values() {
        return (sprnks[])spr_u2018_.clone();
    }

    static {
        spr_u2026_ = new sprnks(sprtrda.spr_u2156__u201C_("\t\u0007\u0014\t\u0016\u000b\u0005\u0002\u0013\u0000\u001f"), 1, sprxqy.spr_u2156__u201C_("\tH4F6D\u0005m3O?"), 0);
        spr_u2031_ = new sprnks(sprtrda.spr_u2156__u201C_("\n\u0015\u001b\u0018\u0002\u001f\u0011\u0016\u0007\u0014\u000b\t"), 2, sprxqy.spr_u2156__u201C_("e5T8M?~\u0016H4D)"), 1);
        spr_u201D_ = new sprnks(sprtrda.spr_u2156__u201C_("\u000e\u0006\u0013\r\u0011\u0011\u000e\u0006\u0013\u0000\u0005\n\u0015\u001b\u0018\u0002\u001f\u0011\u0016\u0007\u0014\u000b\t"), 3, sprxqy.spr_u2156__u201C_("\u000eI3B1~\u000eI3O\u0005e5T8M?~\u0016H4D)"), 2);
        spr_u203C_ = new sprnks(sprtrda.spr_u2156__u201C_("\u000e\u0006\u0013\u0000\u0005\u001a\u0012\u0007\u0019\u0005\u0005\n\u0015\u001b\u0018\u0002\u001f\u0011\u0016\u0007\u0014\u000b\t"), 4, sprxqy.spr_u2156__u201C_("\u000eI3O\u0005u2H9J\u0005e5T8M?~\u0016H4D)"), 3);
        spr_u201C_ = new sprnks(sprtrda.spr_u2156__u201C_("\u001a\u0012\u0007\u0014\u0011\u000e\u0006\u0013\r\u0011\u0011\u000e\u0006\u0013\u0000\u0005\u001a\b\u0007\n\u0002\u001f\u0011\u0016\u0007\u0014\u000b\t"), 5, sprxqy.spr_u2156__u201C_("u2H4~\u000eI3B1~\u000eI3O\u0005u(H*M?~\u0016H4D)"), 4);
        sprnks[] sprnksArray = new sprnks[6];
        sprnksArray[0] = spr_u2019_;
        sprnksArray[1] = spr_u2026_;
        sprnksArray[2] = spr_u2031_;
        sprnksArray[3] = spr_u201D_;
        sprnksArray[4] = spr_u203C_;
        sprnksArray[5] = spr_u201C_;
        spr_u2018_ = sprnksArray;
    }

    public String spr_u232D__uFEFF__u2014_() {
        return this.spr_u2020_;
    }

    public static sprnks spr_u2529__u2557_(long value) {
        int a;
        sprnks[] a2 = sprnks.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == (long)a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(sprtrda.spr_u2156__u201C_("\u00005n2/,+z:2')n)77,5\"5)#\u001a#>?"));
    }

    public int spr_u2540_() {
        return this.spr_u00B6_;
    }
}

