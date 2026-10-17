package com.spire.presentation.packages;

import com.spire.presentation.charts.entity.ChartLegend;

public class spreuca implements sprff {
   private final sprff spr_u2020_;
   private byte[] spr_u2026_;
   private byte[] spr_u203C_;
   private final int spr_u201D_;
   private byte[] spr_u2031_;

   public boolean spr_u2159__u215A_/* $VF was: spr⅙⅚ */() {
      return true;
   }

   @Override
   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) {
      if (spresca.spr_u2533__u2157_/* $VF was: spr┳⅗ */(sprt, sprnjd.class)) {
         sprnjd sprnjd;
         byte[] abyte;
         if ((abyte = (sprnjd = (sprnjd)sprt).spr_u252A_/* $VF was: spr┪ */()).length < this.spr_u203C_.length) {
            sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(
               sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u203C_), this.spr_u203C_.length - abyte.length, abyte.length
            );

            int j;
            for (int k = j = 0; k < this.spr_u203C_.length - abyte.length; k = j) {
               this.spr_u203C_[j++] = 0;
            }
         } else {
            sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(
               sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u203C_), 0, this.spr_u203C_.length
            );
         }

         sprt = sprnjd.spr_u25D1_/* $VF was: spr◑ */();
      }

      this.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u2020_.spr_u2510_/* $VF was: spr┐ */(true, sprt);
   }

   @Override
   public int spr_u257C_/* $VF was: spr╼ */() {
      return this.spr_u201D_;
   }

   public sprff spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */() {
      return this.spr_u2020_;
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      String[] astring = new String[3];
      boolean flag = true;
      astring[0] = this.spr_u2020_.spr_u2589_/* $VF was: spr▉ */();
      astring[1] = sprrcaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t%`(");
      astring[2] = sprmija.spr_u2243_/* $VF was: spr≃ */(this.spr_u201D_ * 8);
      return sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring);
   }

   @Override
   public int spr_u2543_/* $VF was: spr╃ */(byte[] abyte, int i, byte[] abyte1, int j) {
      if (i + this.spr_u201D_ > abyte.length) {
         throw new sprjkd(ChartLegend.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013_\nD\u000e\u0011\u0018D\u001cW\u001fCZE\u0015^ZB\u0012^\bE"));
      }

      if (j + this.spr_u201D_ > abyte1.length) {
         throw new sprjkd(sprrcaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005S\u001eV\u001fRJD\u001f@\fC\u0018\u0006\u001eI\u0005\u0006\u0019N\u0005T\u001e"));
      }

      this.spr_u2020_.spr_u2543_/* $VF was: spr╃ */(this.spr_u2026_, 0, this.spr_u2031_, 0);
      int k = 0;

      for (int l = k; l < this.spr_u201D_; l = k) {
         int i1 = j + k;
         byte b0 = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u2031_[k], 6) ^ spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[i + k], 6), 9);
         k++;
         abyte1[i1] = b0;
      }

      sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(
         sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2026_), this.spr_u201D_, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2026_), 0, this.spr_u2026_.length - this.spr_u201D_
      );
      sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(
         sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2031_), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2026_), this.spr_u2026_.length - this.spr_u201D_, this.spr_u201D_
      );
      return this.spr_u201D_;
   }

   public spreuca(sprff sprff, int i) {
      this.spr_u2020_ = sprff;
      this.spr_u201D_ = i / 8;
      byte[] abyte2 = new byte[sprff.spr_u257C_/* $VF was: spr╼ */()];
      boolean flag2 = true;
      this.spr_u203C_ = abyte2;
      byte[] abyte1 = new byte[sprff.spr_u257C_/* $VF was: spr╼ */()];
      boolean flag1 = true;
      this.spr_u2026_ = abyte1;
      byte[] abyte = new byte[sprff.spr_u257C_/* $VF was: spr╼ */()];
      boolean flag = true;
      this.spr_u2031_ = abyte;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u203C_), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2026_), 0, this.spr_u203C_.length);
      this.spr_u2020_.spr_u2504_/* $VF was: spr┄ */();
   }
}
