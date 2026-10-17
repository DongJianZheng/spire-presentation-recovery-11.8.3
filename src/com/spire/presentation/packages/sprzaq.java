package com.spire.presentation.packages;

public class sprzaq {
   private String spr_u201D_ = "";
   private String spr_u2031_ = "";

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u201D_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (2 ^ 5) << 3 ^ 2;
      int l1 = 5 << 4 ^ 4 << 1;
      int i2 = (3 ^ 5) << 4 ^ 3 << 2 ^ 1;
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

   public sprzaq(String s, String s1) {
      this.spr_u2503__u00AC_/* $VF was: spr┃¬ */(s);
      this.spr_u25CD__u2506_/* $VF was: spr◍┆ */(s1);
   }

   public String spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2031_;
   }

   private void spr_u2503__u00AC_(java.lang.String arg0) {
      boolean recoveredValue0 = this.spr_u00AE__u2531_((java.lang.String)(arg0));
      if ((recoveredValue0 ? 1 : 0) != 0) {
         this.spr_u201D_ = arg0;
         return;
      } else {
         return;
      }
   }

   private void spr_u25CD__u2506_(java.lang.String arg0) {
      boolean recoveredValue0 = this.spr_u00AE__u2531_((java.lang.String)(arg0));
      if ((recoveredValue0 ? 1 : 0) != 0) {
         this.spr_u2031_ = arg0;
         return;
      } else {
         return;
      }
   }

   private boolean spr_u00AE__u2531_(java.lang.String arg0) {
      if (arg0 != null) {
         java.lang.String recoveredValue0 = ((java.lang.String)(arg0)).trim();
         boolean recoveredValue1 = ((java.lang.String)(recoveredValue0)).isEmpty();
         if ((recoveredValue1 ? 1 : 0) == 0) {
            return ((1 & 1) != 0);
         } else {
            return ((0 & 1) != 0);
         }
      } else {
         return ((0 & 1) != 0);
      }
   }
}
