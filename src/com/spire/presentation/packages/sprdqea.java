package com.spire.presentation.packages;

public class sprdqea implements sprcca {
   private final sprhba spr_u203C_;
   private final int[] spr_u201D_;
   private final sprcrfa spr_u2031_ = new sprcrfa();

   public sprdqea(int[] aint, sprhba sprhba, sprcrfa sprcrfa) {
      this.spr_u203C_ = sprhba;
      this.spr_u201D_ = aint;
      sprcrfa.spr_u258E__u201C__uFEFF__u2014_/* $VF was: spr▎“﻿— */(this.spr_u2031_);
   }

   @Override
   public void spr_u2591__u2018_/* $VF was: spr░‘ */(sprcrfa sprcrfa) {
      if (sprcrfa.spr_u233A__u201C__uFEFF__u2014_/* $VF was: spr⌺“﻿— */(sprcrfa, this.spr_u2031_)) {
         this.spr_u203C_
            .spr_u25A0__u2018_/* $VF was: spr■‘ */(
               sprcrfa.spr_u215C__u2530_/* $VF was: spr⅜┰ */(),
               this.spr_u201D_,
               sprcrfa.spr_u2528__u2502_/* $VF was: spr┨│ */().spr_u215C__u2530_/* $VF was: spr⅜┰ */(),
               new sprkrfa(sprcrfa.spr_u2109__u2513_/* $VF was: spr℉┓ */(), sprcrfa.spr_u2518__u250A_/* $VF was: spr┘┊ */())
            );
      } else {
         int i = sprcrfa.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
         int j = sprcrfa.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
         int k;
         int[] aint1 = new int[k = i * j];
         boolean flag = true;
         int[] aint = aint1;
         int l = sprcrfa.spr_u250E__u250A_/* $VF was: spr┎┊ */() - this.spr_u2031_.spr_u250E__u250A_/* $VF was: spr┎┊ */();
         int i1 = this.spr_u2031_.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
         sprdqea sprdqea;
         if (sprcrfa.spr_u2580__u2509_/* $VF was: spr▀┉ */() == this.spr_u2031_.spr_u2580__u2509_/* $VF was: spr▀┉ */()
            && sprcrfa.spr_u2109__u2513_/* $VF was: spr℉┓ */() == this.spr_u2031_.spr_u2109__u2513_/* $VF was: spr℉┓ */()) {
            int j2 = l * i1;
            sprdqea = this;
            sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u201D_), j2, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(aint), 0, k);
         } else {
            int j1 = sprcrfa.spr_u2580__u2509_/* $VF was: spr▀┉ */() - this.spr_u2031_.spr_u2580__u2509_/* $VF was: spr▀┉ */();
            int k1 = sprcrfa.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();

            int l1;
            for (int l2 = l1 = 0; l2 < k1; l2 = l1) {
               int k2 = l * i1;
               l++;
               int i2 = k2 + j1;
               sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u201D_), i2, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(aint), l1++ * i, i);
            }

            sprdqea = this;
         }

         sprdqea.spr_u203C_
            .spr_u25A0__u2018_/* $VF was: spr■‘ */(
               sprcrfa.spr_u215C__u2530_/* $VF was: spr⅜┰ */(),
               aint,
               sprcrfa.spr_u2528__u2502_/* $VF was: spr┨│ */().spr_u215C__u2530_/* $VF was: spr⅜┰ */(),
               new sprkrfa(sprcrfa.spr_u2109__u2513_/* $VF was: spr℉┓ */(), sprcrfa.spr_u2518__u250A_/* $VF was: spr┘┊ */())
            );
      }
   }
}
