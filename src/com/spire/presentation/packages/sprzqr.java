/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.spire.presentation.packages.spraqy
 *  com.spire.presentation.packages.sprdmia
 *  com.spire.presentation.packages.sprwkh
 */
package com.spire.presentation.packages;

import com.spire.presentation.packages.spraqy;
import com.spire.presentation.packages.sprdmia;
import com.spire.presentation.packages.sprwkh;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Exception performing whole class analysis ignored.
 */
final class sprzqr
extends recovery.build.EnumBase<sprzqr> {
    public static final /* enum */ sprzqr spr_u2021_;
    public static final /* enum */ sprzqr spr_u2022_;
    private String spr_u00AE_;
    public static final /* enum */ sprzqr spr_u00A9_;
    public static final /* enum */ sprzqr spr_u2019_;
    private int spr_u00B6_;
    public static final /* enum */ sprzqr spr_u201C_;
    public static final /* enum */ sprzqr spr_u2018_;
    private static final /* synthetic */ sprzqr[] spr_u2020_;
    public static final /* enum */ sprzqr spr_u2026_;
    public static final /* enum */ sprzqr spr_u203C_;
    public static final /* enum */ sprzqr spr_u201D_;
    public static final /* enum */ sprzqr spr_u2031_;

    public static sprzqr[] values() {
        return (sprzqr[])spr_u2020_.clone();
    }

    public int spr_u2540_() {
        return this.spr_u00B6_;
    }

    public static sprzqr spr_u251C__u2540_(int value) {
        int a;
        sprzqr[] a2 = sprzqr.values();
        int n = a = 0;
        while (n < a2.length) {
            if (value == a2[a].spr_u2540_()) {
                return a2[a];
            }
            n = ++a;
        }
        throw new sprdmia(spraqy.spr_u2156__u201C_("w<\u0019;X%\\sM;P \u0019 @>[<U<^*m*I6"));
    }

    public static sprzqr valueOf(String name) {
        return recovery.build.EnumBase.valueOf(sprzqr.class, name);
    }

    private sprzqr(String enumName, int ordinal, String displayName, int value) {
        super(enumName, ordinal);
        this.spr_u00AE_ = displayName;
        this.spr_u00B6_ = value;
    }

    static {
        spr_u201D_ = new sprzqr(sprwkh.spr_u2156__u201C_("o\ni\u0007\u001f\u0007o\u0016j\u0007\u001c\u0007o\nk\u0007y\u0017|\u001c}"), 0, spraqy.spr_u2156__u201C_("\u0012k\u0014fbf\u0012w\u0017faf\u0012k\u0016f\u0004v\u0001}\u0000"), 1);
        spr_u2018_ = new sprzqr(sprwkh.spr_u2156__u201C_("\u0019|\u001f}\u0007o\nk\u0007v\u0001q\u000eo\u0014{\u001d}"), 1, spraqy.spr_u2156__u201C_("x\u0001~\u0000f\u0012k\u0016f\u000b`\fo\u0012u\u0006|\u0000"), 2);
        spr_u2026_ = new sprzqr(sprwkh.spr_u2156__u201C_("\na\r`\u001cq\u0000w\u0007z\u0017q\u001f|\u0011j"), 2, spraqy.spr_u2156__u201C_("k\u001cl\u001d}\fa\nf\u0007v\f~\u0001p\u0017"), 4);
        spr_u2031_ = new sprzqr(sprwkh.spr_u2156__u201C_("y\u001dq\u0010o\u000ek\u0007o\u0007}\u001bo\u0014k"), 3, spraqy.spr_u2156__u201C_("\u0004|\fq\u0012o\u0016f\u0012f\u0000z\u0012u\u0016"), 8);
        spr_u2021_ = new sprzqr(sprwkh.spr_u2156__u201C_("\nk\u000bk\nx\u001dj"), 4, spraqy.spr_u2156__u201C_("k\u0016j\u0016k\u0005|\u0017"), 16);
        spr_u201C_ = new sprzqr(sprwkh.spr_u2156__u201C_("c\u0017|\u001dq\u001ba\u0015~\u0017`\u001d`\f}"), 5, spraqy.spr_u2156__u201C_("\u001ev\u0001|\fz\u001ct\u0003v\u001d|\u001dm\u0000"), 32);
        spr_u00A9_ = new sprzqr(sprwkh.spr_u2156__u201C_("\u000fk\u0007f\u0019x\u001dq\u0019`\u0007v\u0007o\u0016j\u0007w\u0007}\u001bo\u0014k"), 6, spraqy.spr_u2156__u201C_("n\u0016f\u001bx\u0005|\fx\u001df\u000bf\u0012w\u0017f\nf\u0000z\u0012u\u0016"), 64);
        spr_u2019_ = new sprzqr(sprwkh.spr_u2156__u201C_("\u000fk\u0007f\u0019x\u001dq\u0019q\fy\u0017q\u001aw\u0007z\u000fa"), 7, spraqy.spr_u2156__u201C_("n\u0016f\u001bx\u0005|\fx\fm\u0004v\f{\nf\u0007n\u001c"), 128);
        spr_u203C_ = new sprzqr(sprwkh.spr_u2156__u201C_("\u000fk\u0007f\u0019x\u001dq\u0011`\u000bz\n{\u001bz\u0011a\u0016}"), 8, spraqy.spr_u2156__u201C_("n\u0016f\u001bx\u0005|\fp\u001dj\u0007k\u0006z\u0007p\u001cw\u0000"), 256);
        spr_u2022_ = new sprzqr(sprwkh.spr_u2156__u201C_("\r}\u001dq\u0015w\u0007c\u001dz\ng\u001b}"), 9, spraqy.spr_u2156__u201C_("l\u0000|\ft\nf\u001e|\u0007k\u001az\u0000"), 512);
        sprzqr[] sprzqrArray = new sprzqr[10];
        sprzqrArray[0] = spr_u201D_;
        sprzqrArray[1] = spr_u2018_;
        sprzqrArray[2] = spr_u2026_;
        sprzqrArray[3] = spr_u2031_;
        sprzqrArray[4] = spr_u2021_;
        sprzqrArray[5] = spr_u201C_;
        sprzqrArray[6] = spr_u00A9_;
        sprzqrArray[7] = spr_u2019_;
        sprzqrArray[8] = spr_u203C_;
        sprzqrArray[9] = spr_u2022_;
        spr_u2020_ = sprzqrArray;
    }
}
