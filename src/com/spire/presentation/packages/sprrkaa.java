package com.spire.presentation.packages;

@sprtea
public class sprrkaa {
   private sprwvn spr_u2031_ = new sprwvn();

   @sprtea
   public sprrkaa spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      sprrkaa sprrkaa = new sprrkaa();

      int a;
      for (int j = a = 0; j < this.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); j = a) {
         sprrkaa.spr_u257C__u25A9_/* $VF was: spr╼▩ */(this.spr_u2534_/* $VF was: spr┴ */(a++).spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */());
      }

      return sprrkaa;
   }

   @sprtea
   public void spr_u233B__u00A9_/* $VF was: spr⌻© */(int i) {
      this.spr_u2031_.remove(i);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 2 << 3 ^ 3;
      int k1 = 5 << 3 ^ 3;
      int l1 = (2 ^ 5) << 3;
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

   @sprtea
   public void spr_uFE3C__u25A9_/* $VF was: spr︼▩ */(sprsgaa sprsgaa, int i) {
      int a;
      for (int k = a = 0; k < i; k = a) {
         a++;
         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2031_, sprsgaa.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */());
      }
   }

   @sprtea
   public void spr_u251A__u25A9_/* $VF was: spr┚▩ */(int i) {
      int a;
      int ax;
      if ((a = this.spr_u2593__u00AC_/* $VF was: spr▓¬ */() - i) > 0) {
         for (int i1 = ax = 0; i1 < a; i1 = ax) {
            ax++;
            this.spr_u2585__u25A9_/* $VF was: spr▅▩ */();
         }
      } else if (a < 0) {
         for (int l = ax = a; l < 0; l = ax) {
            ax++;
            this.spr_u257C__u25A9_/* $VF was: spr╼▩ */(new sprsgaa());
         }
      }
   }

   @sprtea
   public sprsgaa spr_u2534_/* $VF was: spr┴ */(int i) {
      return (sprsgaa)this.spr_u2031_.get(i);
   }

   @sprtea
   public void spr_u2585__u25A9_/* $VF was: spr▅▩ */() {
      this.spr_u233B__u00A9_/* $VF was: spr⌻© */(this.spr_u2593__u00AC_/* $VF was: spr▓¬ */() - 1);
   }

   @sprtea
   public void spr_u257C__u25A9_/* $VF was: spr╼▩ */(sprsgaa sprsgaa) {
      this.spr_uFE3C__u25A9_/* $VF was: spr︼▩ */(sprsgaa, 1);
   }

   @sprtea
   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2031_.size();
   }
}
