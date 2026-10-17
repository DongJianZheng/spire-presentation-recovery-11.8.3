package com.spire.presentation.packages;

public enum sprsgz {
   spr_u2020_("Paragraph", (byte)0),
   spr_u00A9_("Text", (byte)1),
   spr_u2031_(spragj.spr_u2156__u201C_/* $VF was: spr⅖“ */("w6G'M<J"), (byte)2),
   spr_u203B_("Table", (byte)3),
   spr_u2122_(sprstq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00199/4(\u0007\u000e7!- 6"), (byte)4),
   spr_u2018_(sprstq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f,:!=\u0012\n\"/"), (byte)5),
   spr_u00A7_(sprstq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00199/4(\u0007\u000e=!4"), (byte)6),
   spr_u2046_(sprstq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00199/4(\u0007\u001d9*="), (byte)7),
   spr_u00B6_(sprstq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b%9?,"), (byte)8),
   spr_u203C_("Default", (byte)9),
   spr_uFE3B_(spragj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017V2S:J4{\u0003E4A"), (byte)10),
   spr_u00AE_(spragj.spr_u2156__u201C_/* $VF was: spr⅖“ */("c!E#L:G"), (byte)11),
   spr_u201D_(spragj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003V6W6J'E'M<J"), (byte)12),
   spr_u201C_(spragj.spr_u2156__u201C_/* $VF was: spr⅖“ */("g<J'V<H"), (byte)13),
   spr_u2022_(spragj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001Q1]"), (byte)14);

   private byte spr_u2019_;
   private String spr_u2026_;

   public byte spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2019_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2026_;
   }

   public static sprsgz spr_uFE3C__u2593_/* $VF was: spr︼▓ */(int i) {
      sprsgz[] asprsgz = values();

      int a;
      for (int k = a = 0; k < asprsgz.length; k = ++a) {
         if (i == asprsgz[a].spr_u2540_/* $VF was: spr╀ */()) {
            return asprsgz[a];
         }
      }

      throw new sprdmia(spragj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001dKsL2R6\u0004'L:WsW'V:J4e?M4J>A=P"));
   }

   static {
      sprsgz[] asprsgz = new sprsgz[15];
      boolean flag = true;
      asprsgz[0] = spr_u2020_;
      asprsgz[1] = spr_u00A9_;
      asprsgz[2] = spr_u2031_;
      asprsgz[3] = spr_u203B_;
      asprsgz[4] = spr_u2122_;
      asprsgz[5] = spr_u2018_;
      asprsgz[6] = spr_u00A7_;
      asprsgz[7] = spr_u2046_;
      asprsgz[8] = spr_u00B6_;
      asprsgz[9] = spr_u203C_;
      asprsgz[10] = spr_uFE3B_;
      asprsgz[11] = spr_u00AE_;
      asprsgz[12] = spr_u201D_;
      asprsgz[13] = spr_u201C_;
      asprsgz[14] = spr_u2022_;
   }

   private sprsgz(String name, byte value) {
      this.spr_u2026_ = name;
      this.spr_u2019_ = (byte)value;
   }
}
