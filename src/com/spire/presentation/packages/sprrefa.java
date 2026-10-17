package com.spire.presentation.packages;

public class sprrefa implements sprcca {
   private sprcrfa spr_u2026_ = new sprcrfa();
   private final sprhba spr_u203C_;
   private final byte[] spr_u201D_;
   private final int[] spr_u2031_;

   public sprrefa(byte[] abyte, sprcrfa sprcrfa, int[] aint, sprhba sprhba) {
      this.spr_u2031_ = aint;
      this.spr_u201D_ = abyte;
      sprcrfa.spr_u258E__u201C__uFEFF__u2014_/* $VF was: spr▎“﻿— */(this.spr_u2026_);
      this.spr_u203C_ = sprhba;
   }

   @Override
   public void spr_u2591__u2018_/* $VF was: spr░‘ */(sprcrfa sprcrfa) {
      sprcrfa sprcrfax;
      if (!(sprcrfax = sprcrfa.spr_u2591__u201C__uFEFF__u2014_/* $VF was: spr░“﻿— */(this.spr_u2026_.spr_u215C__u2530_/* $VF was: spr⅜┰ */(), sprcrfa.spr_u215C__u2530_/* $VF was: spr⅜┰ */())
            .spr_u215C__u2530_/* $VF was: spr⅜┰ */())
         .spr_u250A__u2013_/* $VF was: spr┊– */()) {
         int[] aint1 = new int[sprcrfax.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * sprcrfax.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()];
         boolean flag = true;
         int[] aint = aint1;

         int i;
         for (int k1 = i = sprcrfax.spr_u250E__u250A_/* $VF was: spr┎┊ */(); k1 < sprcrfax.spr_u2518__u250A_/* $VF was: spr┘┊ */(); k1 = ++i) {
            int j = (i - this.spr_u2026_.spr_u250E__u250A_/* $VF was: spr┎┊ */()) * this.spr_u2026_.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
            int k = (i - sprcrfax.spr_u250E__u250A_/* $VF was: spr┎┊ */()) * sprcrfax.spr_u222B__u00AC_/* $VF was: spr∫¬ */();

            int l;
            for (int i1 = l = 0; i1 < sprcrfax.spr_u222B__u00AC_/* $VF was: spr∫¬ */(); i1 = l) {
               int j1 = l + k;
               int l1 = this.spr_u2031_[spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u201D_[l + j], 6)];
               l++;
               aint[j1] = l1;
            }
         }

         this.spr_u203C_
            .spr_u25A0__u2018_/* $VF was: spr■‘ */(
               sprcrfax.spr_u215C__u2530_/* $VF was: spr⅜┰ */(),
               aint,
               sprcrfax.spr_u2528__u2502_/* $VF was: spr┨│ */().spr_u215C__u2530_/* $VF was: spr⅜┰ */(),
               new sprkrfa(sprcrfax.spr_u2109__u2513_/* $VF was: spr℉┓ */(), sprcrfax.spr_u2518__u250A_/* $VF was: spr┘┊ */())
            );
      }
   }
}
