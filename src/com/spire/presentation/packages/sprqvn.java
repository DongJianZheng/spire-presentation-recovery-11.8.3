package com.spire.presentation.packages;

@sprtea
public abstract class sprqvn {
   private sprgdo spr_u201D_;
   private sprfzo spr_u2031_;

   @sprtea
   public abstract void spr_uFEFF__u2014__u250D_/* $VF was: spr﻿—┍ */(int i, int j);

   public String spr_u2517__u2510_/* $VF was: spr┗┐ */(int i, int j) {
      StringBuilder stringbuilder;
      sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(stringbuilder = new StringBuilder(), "[");
      int k = i;

      for (int l = k; l <= j; l = k) {
         stringbuilder.append(this.spr_u00A9__u250D_/* $VF was: spr©┍ */(this.spr_u244A__u2510_/* $VF was: spr⑊┐ */(k)));
         k++;
         sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(stringbuilder, " ");
      }

      sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(stringbuilder, "]");
      return stringbuilder.toString();
   }

   @sprtea
   public abstract void spr_u25A6__u2510_/* $VF was: spr▦┐ */(int i, int[] aint);

   @sprtea
   public abstract void spr_u2501__u2510_/* $VF was: spr━┐ */(spryjn spryjn);

   public abstract boolean spr_uFE34__u250D_/* $VF was: spr︴┍ */(int i);

   @sprtea
   public abstract boolean spr_u2550__u2510_/* $VF was: spr═┐ */();

   public sprfzo spr_u251E__u2510_/* $VF was: spr┞┐ */() {
      return this.spr_u2031_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 2 << 3 ^ 5;
      int l1 = (3 ^ 5) << 4 ^ 2 << 1;
      int i2 = 1 << 3 ^ 3 ^ 5;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   @sprtea
   public abstract void spr_u3027__u2510_/* $VF was: spr〧┐ */(spryjn spryjn);

   public sprqvn(sprfzo sprfzo, sprgdo sprgdo) {
      this.spr_u2031_ = sprfzo;
      this.spr_u201D_ = sprgdo;
   }

   private int spr_u244A__u2510_(int arg0) {
      byte recoveredValue0 = (byte)(arg0);
      boolean recoveredValue1 = com.spire.presentation.packages.sprpyn.spr_u2516__u2510_((byte)(recoveredValue0));
      if ((recoveredValue1 ? 1 : 0) != 0) {
         byte recoveredValue2 = (byte)(arg0);
         int recoveredValue3 = com.spire.presentation.packages.sprpyn.spr_u224C__u250D_((byte)(recoveredValue2));
         int recoveredValue4 = recoveredValue3;
         boolean recoveredValue5 = ((com.spire.presentation.packages.sprqvn)(this)).spr_uFE34__u250D_((int)(recoveredValue4));
         if ((recoveredValue5 ? 1 : 0) != 0) {
            com.spire.presentation.packages.sprfzo recoveredValue6 = this.spr_u2031_;
            com.spire.presentation.packages.sprzwo recoveredValue7 = ((com.spire.presentation.packages.sprfzo)(recoveredValue6)).spr_u2440__u2506_();
            com.spire.presentation.packages.sprivo recoveredValue8 = ((com.spire.presentation.packages.sprzwo)(recoveredValue7)).spr_u2555__u2524_((int)(recoveredValue4));
            int recoveredValue9 = ((com.spire.presentation.packages.sprivo)(recoveredValue8)).spr_u257C__u2524_();
            return (int)(recoveredValue9);
         } else {
            return (int)(0);
         }
      } else {
         return (int)(0);
      }
   }

   private int spr_u00A9__u250D_(int arg0) {
      com.spire.presentation.packages.sprfzo recoveredValue0 = this.spr_u2031_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprfzo)(recoveredValue0)).spr_u224C__u2524_();
      int recoveredValue2 = com.spire.presentation.packages.sprewn.spr_u00AE__u250D_((int)(arg0), (int)(recoveredValue1));
      return (int)(recoveredValue2);
   }
}
