/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.sprncs
 *  com.spire.presentation.packages.sprove
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.sprncs;
import com.spire.presentation.packages.sprove;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Exception performing whole class analysis ignored.
 */
public final class sprkdz
extends recovery.build.EnumBase<sprkdz> {
    public static final /* enum */ sprkdz spr_u00A7_;
    public static final /* enum */ sprkdz spr_u2046_;
    public static final /* enum */ sprkdz spr_u2122_;
    private String spr_u2021_;
    public static final /* enum */ sprkdz spr_u2022_;
    private static final /* synthetic */ sprkdz[] spr_u00AE_;
    public static final /* enum */ sprkdz spr_u00A9_;
    public static final /* enum */ sprkdz spr_u2019_;
    public static final /* enum */ sprkdz spr_u00B6_;
    public static final /* enum */ sprkdz spr_u201C_;
    public static final /* enum */ sprkdz spr_u2018_;
    public static final /* enum */ sprkdz spr_u2020_;
    public static final /* enum */ sprkdz spr_u2026_;
    public static final /* enum */ sprkdz spr_u203C_;
    public static final /* enum */ sprkdz spr_u201D_;
    private int spr_u2031_;

    static {
        spr_u2022_ = new sprkdz(sprncs.spr_u2156__u201C_("\u00030\u00035\u0012"), 0, "title", 0);
        spr_u2026_ = new sprkdz(sprove.spr_u2156__u201C_("M\u0013\\\f[\u0005J"), 1, "subject", 1);
        spr_u2019_ = new sprkdz(sprncs.spr_u2156__u201C_("\u0014+\u00128\u00036\u0005"), 2, "creator", 2);
        spr_u00A7_ = new sprkdz(sprove.spr_u2156__u201C_("\r[\u001fI\tL\u0002M"), 3, "keywords", 3);
        spr_u201D_ = new sprkdz(sprncs.spr_u2156__u201C_("\u0013<\u0004:\u00050\u0007-\u001e6\u0019"), 4, "description", 4);
        spr_u203C_ = new sprkdz(sprove.spr_u2156__u201C_("\n_\u0015J\u0019S\tZ\u000fX\u000f[\u0002A\u0004G"), 5, sprncs.spr_u2156__u201C_("\u00156\n#&\u001a\u00163\u00101\u00102\u001d\b;."), 5);
        spr_u00B6_ = new sprkdz(sprove.spr_u2156__u201C_("\u0014[\u0010W\u0015W\tP"), 6, "revision", 6);
        spr_u00A9_ = new sprkdz(sprncs.spr_u2156__u201C_("\u0014+\u00128\u0003<\u0013"), 7, "created", 7);
        spr_u2020_ = new sprkdz(sprove.spr_u2156__u201C_("\u000bQ\u0002W\u0000W\u0003Z"), 8, "modified", 8);
        spr_u2046_ = new sprkdz(sprncs.spr_u2156__u201C_("5\u0016*\u0003&\u0007+\u001e7\u0003<\u0013"), 9, sprove.spr_u2156__u201C_("*\u007f5j\u0019N4w(j#z"), 9);
        spr_u2018_ = new sprkdz(sprncs.spr_u2156__u201C_(":\u0016-\u0012>\u0018+\u000e"), 10, "category", 10);
        spr_u201C_ = new sprkdz(sprove.spr_u2156__u201C_("\u0005Q\bJ\u0003P\u0012A\u0015J\u0007J\u0013M"), 11, sprncs.spr_u2156__u201C_("\u001a8\u0017#\u001c9\r\b*#\u0018#\f$"), 11);
        spr_u2122_ = new sprkdz(sprove.spr_u2156__u201C_("\u0005Q\bJ\u0003P\u0012A\u0012G\u0016["), 12, sprncs.spr_u2156__u201C_("\u001a8\u0017#\u001c9\r\b-.\t2"), 12);
        sprkdz[] sprkdzArray = new sprkdz[13];
        sprkdzArray[0] = spr_u2022_;
        sprkdzArray[1] = spr_u2026_;
        sprkdzArray[2] = spr_u2019_;
        sprkdzArray[3] = spr_u00A7_;
        sprkdzArray[4] = spr_u201D_;
        sprkdzArray[5] = spr_u203C_;
        sprkdzArray[6] = spr_u00B6_;
        sprkdzArray[7] = spr_u00A9_;
        sprkdzArray[8] = spr_u2020_;
        sprkdzArray[9] = spr_u2046_;
        sprkdzArray[10] = spr_u2018_;
        sprkdzArray[11] = spr_u201C_;
        sprkdzArray[12] = spr_u2122_;
        spr_u00AE_ = sprkdzArray;
    }

    public static sprkdz[] values() {
        return (sprkdz[])spr_u00AE_.clone();
    }

    public static sprkdz valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprkdz.class, name);
    }

    private sprkdz(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u2021_ = displayName;
        this.spr_u2031_ = value;
    }
}
