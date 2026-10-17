package com.spire.presentation.packages;

import java.io.IOException;

public class sprvse {
   private sprao spr_u2026_;
   private boolean spr_u203C_;
   private sprooe spr_u201D_;
   private spra spr_u2031_;

   public sprbl spr_u25A5__u222B_/* $VF was: spr▥∫ */() throws IOException {
      if (this.spr_u2031_ == null) {
         this.spr_u2031_ = this.spr_u2026_.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */();
      }

      if (this.spr_u2031_ != null) {
         spra spra = this.spr_u2031_;
         this.spr_u2031_ = null;
         return (sprbl)((sprhg)spra).spr_u224C__uFEFF__u2014_/* $VF was: spr≌﻿— */(17, false);
      } else {
         return null;
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 1 << 3 ^ 2 ^ 5;
      int k1 = 3 << 3 ^ 3;
      int l1 = 5 << 3 ^ 5;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public sprvse(sprao sprao) throws IOException {
      this.spr_u2026_ = sprao;
      this.spr_u201D_ = sprooe.spr_u2531__u201C_/* $VF was: spr┱“ */(sprao.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */());
   }

   public sprrve spr_u2595__u21A0_/* $VF was: spr▕↠ */() throws IOException {
      this.spr_u203C_ = true;
      if (this.spr_u2031_ == null) {
         this.spr_u2031_ = this.spr_u2026_.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */();
      }

      if (this.spr_u2031_ instanceof sprhg && ((sprhg)this.spr_u2031_).spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */() == 0) {
         sprao sprao = (sprao)((sprhg)this.spr_u2031_).spr_u224C__uFEFF__u2014_/* $VF was: spr≌﻿— */(16, false);
         this.spr_u2031_ = null;
         return sprrve.spr_u2531__u201C_/* $VF was: spr┱“ */(sprao.spr_u201C_/* $VF was: spr“ */());
      } else {
         return null;
      }
   }

   public sprooe spr_u201D_/* $VF was: spr” */() {
      return this.spr_u201D_;
   }

   public sprbl spr_u06E9__u21A0_/* $VF was: spr۩↠ */() throws IOException {
      if (!this.spr_u203C_) {
         this.spr_u2595__u21A0_/* $VF was: spr▕↠ */();
      }

      if (this.spr_u2031_ == null) {
         this.spr_u2031_ = this.spr_u2026_.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */();
      }

      sprbl sprbl = (sprbl)this.spr_u2031_;
      this.spr_u2031_ = null;
      return sprbl;
   }

   public sprdse spr_u233E__u222B_/* $VF was: spr⌾∫ */() throws IOException {
      if (this.spr_u2031_ == null) {
         this.spr_u2031_ = this.spr_u2026_.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */();
      }

      if (this.spr_u2031_ != null) {
         sprao sprao = (sprao)this.spr_u2031_;
         this.spr_u2031_ = null;
         return new sprdse(sprao);
      } else {
         return null;
      }
   }
}
