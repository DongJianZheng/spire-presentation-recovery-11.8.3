package com.spire.presentation.packages;

import java.util.ArrayList;

public class spryql {
   private final sprxpm[] spr_u201D_;
   private final sprsom[] spr_u2031_;

   public sprxpm[] spr_u00A9__u2500_/* $VF was: spr©─ */() {
      sprxpm[] asprxpm1 = new sprxpm[this.spr_u201D_.length];
      boolean flag = true;
      sprxpm[] asprxpm = asprxpm1;
      System.arraycopy(this.spr_u201D_, 0, asprxpm, 0, asprxpm.length);
      return asprxpm;
   }

   public static spryql spr_u25A9__u2476_/* $VF was: spr▩⑶ */(sprdvm sprdvm) {
      if (!spr_u258B__u2476_/* $VF was: spr▋⑶ */(sprdvm.spr_u2583_/* $VF was: spr▃ */())) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprhsh.spr_u2156__u201C_/* $VF was: spr⅖“ */("0.=56/'a<'s\u0011\u0018\b\u0011.78s6!.=&s5*16{s"))
               .append(sprdvm.spr_u2583_/* $VF was: spr▃ */())
               .toString()
         );
      } else {
         return new spryql(sprgmm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprdvm.spr_uFE34__uFEFF__u2014_/* $VF was: spr︴﻿— */()));
      }
   }

   public boolean spr_u25CF__u2476_/* $VF was: spr●⑶ */() {
      boolean flag = true;

      int i;
      for (int j = i = 0; j != this.spr_u201D_.length; j = i) {
         sprxpm sprxpm = this.spr_u201D_[i];
         i++;
         flag &= sprxpm.spr_u2528__u222B_/* $VF was: spr┨∫ */();
      }

      return flag;
   }

   public sprco spr_u2509__u201D_/* $VF was: spr┉” */() {
      return new sprgmm(this.spr_u201D_, this.spr_u2031_);
   }

   public static boolean spr_u258B__u2476_/* $VF was: spr▋⑶ */(int i) {
      switch (i) {
         case 1:
         case 3:
         case 8:
         case 14:

            return true;
         default:
            return false;
      }
   }

   public spryql(sprgmm sprgmm) {
      this.spr_u2031_ = sprgmm.spr_u2502__uFE34_/* $VF was: spr│︴ */();
      this.spr_u201D_ = sprgmm.spr_u215C__u222B_/* $VF was: spr⅜∫ */();
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 3 ^ 2;
      int l1 = 4 << 4 ^ (2 ^ 5) << 1;
      int i2 = (2 ^ 5) << 4;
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

   public sprtpl[] spr_u2536__u2476_/* $VF was: spr┶⑶ */() {
      ArrayList arraylist = new ArrayList();

      int i;
      for (int j = i = 0; j != this.spr_u201D_.length; j = ++i) {
         if (this.spr_u201D_[i].spr_u2528__u222B_/* $VF was: spr┨∫ */()) {
            arraylist.add(new sprtpl(this.spr_u201D_[i].spr_u25A1__u21C6_/* $VF was: spr□⇆ */()));
         }
      }

      sprtpl[] asprtpl = new sprtpl[0];
      boolean flag = true;
      return (com.spire.presentation.packages.sprtpl[])arraylist.toArray(asprtpl);
   }

   public sprrnl[] spr_u251E__u21A1_/* $VF was: spr┞↡ */() {
      sprrnl[] asprrnl1 = new sprrnl[this.spr_u2031_.length];
      boolean flag = true;
      sprrnl[] asprrnl = asprrnl1;

      int i;
      for (int j = i = 0; j != asprrnl.length; j = i) {
         int k = i;
         sprrnl sprrnl = new sprrnl(this.spr_u2031_[i]);
         i++;
         asprrnl[k] = sprrnl;
      }

      return asprrnl;
   }
}
