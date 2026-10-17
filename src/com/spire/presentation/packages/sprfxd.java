package com.spire.presentation.packages;

import java.math.BigInteger;
import java.util.Date;
import java.util.List;
import java.util.Set;

public class sprfxd {
   private spryee spr_u201D_;
   private sprege spr_u2031_;

   public Set spr_u2515__u2021_/* $VF was: spr┕‡ */() {
      return sprlod.spr_u2446__u21AE_/* $VF was: spr⑆↮ */(this.spr_u2031_.spr_u25A1__u201D_/* $VF was: spr□” */());
   }

   public List spr_u322E__u20DE__u201D_/* $VF was: spr㈮⃞” */() {
      return sprlod.spr_u244A__u201D_/* $VF was: spr⑊” */(this.spr_u2031_.spr_u25A1__u201D_/* $VF was: spr□” */());
   }

   public sprszd spr_u25A1__u201D_/* $VF was: spr□” */() {
      return this.spr_u2031_.spr_u25A1__u201D_/* $VF was: spr□” */();
   }

   public spryee spr_u222C__u21AE_/* $VF was: spr∬↮ */() {
      return this.spr_u201D_;
   }

   public boolean spr_u2536__u201D_/* $VF was: spr┶” */() {
      return this.spr_u2031_.spr_u2536__u201D_/* $VF was: spr┶” */();
   }

   public sprfxd(sprege sprege, boolean i, spryee spryee) {
      this.spr_u2031_ = sprege;
      this.spr_u201D_ = spryee;
      sprtie sprtie;
      if (i && sprege.spr_u2536__u201D_/* $VF was: spr┶” */() && (sprtie = sprege.spr_u25A1__u201D_/* $VF was: spr□” */().spr_u2530__u201D_/* $VF was: spr┰” */(com.spire.presentation.packages.sprtie.spr_u203B_)) != null) {
         this.spr_u201D_ = spryee.spr_u2531__u201C_/* $VF was: spr┱“ */(sprtie.spr_u251E__u21AE_/* $VF was: spr┞↮ */());
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 3 ^ 4;
      int k1 = 3 << 3 ^ 1;
      int l1 = (3 ^ 5) << 3 ^ 2 ^ 5;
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

   public Set spr_uFEFF__u2014__u2021_/* $VF was: spr﻿—‡ */() {
      return sprlod.spr_u2102__u21AE_/* $VF was: sprℂ↮ */(this.spr_u2031_.spr_u25A1__u201D_/* $VF was: spr□” */());
   }

   public Date spr_u2504__u2030_/* $VF was: spr┄‰ */() {
      return this.spr_u2031_.spr_u2504__u2030_/* $VF was: spr┄‰ */().spr_u2557__u2031_/* $VF was: spr╗‱ */();
   }

   public sprtie spr_u2530__u201D_/* $VF was: spr┰” */(sprtzd sprtzd) {
      sprszd sprszd;
      return (sprszd = this.spr_u2031_.spr_u25A1__u201D_/* $VF was: spr□” */()) != null ? sprszd.spr_u2530__u201D_/* $VF was: spr┰” */(sprtzd) : null;
   }

   public BigInteger spr_u00AC_/* $VF was: spr¬ */() {
      return this.spr_u2031_.spr_u2157__u21A0_/* $VF was: spr⅗↠ */().spr_u2540_/* $VF was: spr╀ */();
   }
}
