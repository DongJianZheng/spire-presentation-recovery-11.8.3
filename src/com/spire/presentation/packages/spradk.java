package com.spire.presentation.packages;

public class spradk implements sprwj {
   public final sprztj spr_u201D_;

   private final sprlhk spr_u2020_;
   private final int spr_u2026_;
   private int spr_u203C_;
   private static final int spr_u2031_ = 1000;

   @Override
   public byte[] spr_u2557_/* $VF was: spr╗ */() {
      byte[] abyte1 = new byte[(this.spr_u2026_ + 7) / 8];
      boolean flag = true;
      byte[] abyte = abyte1;
      synchronized (this.spr_u2020_) {
         if (++this.spr_u203C_ == 1000) {
            this.spr_u203C_ = 0;
            this.spr_u2020_.spr_u233C__uFEFF__u2014_/* $VF was: spr⌼﻿— */(null);
         }

         this.spr_u2020_.nextBytes(abyte);
         return abyte;
      }
   }

   @Override
   public boolean spr_u258A_/* $VF was: spr▊ */() {
      return true;
   }

   public spradk(sprztj sprztj, int i) {
      this.spr_u201D_ = sprztj;
      this.spr_u2026_ = i;
      byte[] abyte1 = new byte[32];
      boolean flag = true;
      byte[] abyte = abyte1;
      sprztj.spr_u2446__u2022_/* $VF was: spr⑆• */(abyte1);
      this.spr_u2020_ = new sprnpk(new sprluj(null))
         .spr_u215A__uFE34_/* $VF was: spr⅚︴ */(
            sprkoe.spr_u215D__u201D_/* $VF was: spr⅝” */(
               sprrhq.spr_u2156__u201C_/* $VF was: spr⅖“ */("% \u0012!\u00046G\f\u0006<\u0013#\u0002o/6\u0005=\u000e+G\n\t;\u0015 \u00176G\u001c\b:\u0015,\u0002")
            )
         )
         .spr_u2513__u2446_/* $VF was: spr┓⑆ */(new sprfwk(new sprocl()), abyte, false);
   }

   @Override
   public int spr_u2243__uFEFF__u2014_/* $VF was: spr≃﻿— */() {
      return this.spr_u2026_;
   }
}
