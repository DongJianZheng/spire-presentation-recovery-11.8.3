package com.spire.presentation.packages;

import java.util.Iterator;

public class sprtxca {
   private static final int spr_u2026_ = 64;
   private char[] spr_u203C_;
   private final int spr_u201D_;
   private final sprtbja spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (2 ^ 5) << 4 ^ 2 << 2 ^ 1;
      int k1 = 4 << 4 ^ 2 ^ 5;
      int l1 = 2 << 3 ^ 3 ^ 5;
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

   public sprtxca(sprtbja sprtbja) {
      char[] achar = new char[64];
      boolean flag = true;
      this.spr_u203C_ = achar;
      if (sprtbja == null) {
         throw new sprkyja(sprtkfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005v\u001bp\u0017v"));
      }

      this.spr_u2031_ = sprtbja;
      this.spr_u201D_ = sprkeda.spr_u2031_.length();
   }

   public void spr_u251D__u2159_/* $VF was: spr┝⅙ */(sprkca sprkca) {
      sprreda sprreda = sprkca.spr_u2023_/* $VF was: spr‣ */();
      this.spr_u250E__u203B_/* $VF was: spr┎※ */(sprreda.spr_u2583_/* $VF was: spr▃ */());
      if (sprreda.spr_u2540__u201D_/* $VF was: spr╀” */().size() > 0) {
         Iterator iterator;
         Iterator iterator1 = iterator = sprreda.spr_u2540__u201D_/* $VF was: spr╀” */().iterator();

         while (iterator1.hasNext()) {
            sprzxca sprzxca = (sprzxca)iterator.next();
            iterator1 = iterator;
            this.spr_u2031_.spr_u251D__u250B_/* $VF was: spr┝┋ */(sprzxca.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
            this.spr_u2031_.spr_u251D__u250B_/* $VF was: spr┝┋ */(": ");
            this.spr_u2031_.spr_u25CD__u250A_/* $VF was: spr◍┊ */(sprzxca.spr_u2540_/* $VF was: spr╀ */());
         }

         this.spr_u2031_.spr_u2157__u250A_/* $VF was: spr⅗┊ */();
      }

      this.spr_u253F__u2042_/* $VF was: spr┿⁂ */(sprreda.spr_uFE34__uFEFF__u2014_/* $VF was: spr︴﻿— */());
      this.spr_u2502__u203B_/* $VF was: spr│※ */(sprreda.spr_u2583_/* $VF was: spr▃ */());
   }

   public sprtbja spr_u258E__u2507_/* $VF was: spr▎┇ */() {
      return this.spr_u2031_;
   }

   public int spr_u250D__u2159_/* $VF was: spr┍⅙ */(sprreda sprreda) {
      int i = 2 * (sprreda.spr_u2583_/* $VF was: spr▃ */().length() + 10 + this.spr_u201D_) + 6 + 4;
      if (sprreda.spr_u2540__u201D_/* $VF was: spr╀” */().size() > 0) {
         Iterator iterator;
         for (Iterator iterator1 = iterator = sprreda.spr_u2540__u201D_/* $VF was: spr╀” */().iterator(); iterator1.hasNext(); iterator1 = iterator) {
            sprzxca sprzxca = (sprzxca)iterator.next();
            i += sprzxca.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */().length() + ": ".length() + sprzxca.spr_u2540_/* $VF was: spr╀ */().length() + this.spr_u201D_;
         }

         i += this.spr_u201D_;
      }

      int k = (sprreda.spr_uFE34__uFEFF__u2014_/* $VF was: spr︴﻿— */().length + 2) / 3 * 4;
      int j;
      return j = i + k + (k + 64 - 1) / 64 * this.spr_u201D_;
   }

   private void spr_u250E__u203B_(java.lang.String arg0) {
      com.spire.presentation.packages.sprtbja recoveredValue0 = ((com.spire.presentation.packages.sprtxca)(this)).spr_u2031_;
      java.lang.String[] recoveredValue1 = new java.lang.String[3];
      java.lang.String recoveredValue2 = "-----BEGIN ";
      ((java.lang.Object[])(recoveredValue1))[0] = recoveredValue2;
      ((java.lang.Object[])(recoveredValue1))[1] = arg0;
      java.lang.String recoveredValue3 = "-----";
      ((java.lang.Object[])(recoveredValue1))[2] = recoveredValue3;
      java.lang.String recoveredValue4 = com.spire.presentation.packages.sprraia.spr_u2553__u222B__uFEFF__u2014_((java.lang.String[])(recoveredValue1));
      ((com.spire.presentation.packages.sprtbja)(recoveredValue0)).spr_u25CD__u250A_((java.lang.String)(recoveredValue4));
      return;
   }

   private void spr_u2502__u203B_(java.lang.String arg0) {
      com.spire.presentation.packages.sprtbja recoveredValue0 = ((com.spire.presentation.packages.sprtxca)(this)).spr_u2031_;
      java.lang.String[] recoveredValue1 = new java.lang.String[3];
      java.lang.String recoveredValue2 = "-----END ";
      ((java.lang.Object[])(recoveredValue1))[0] = recoveredValue2;
      ((java.lang.Object[])(recoveredValue1))[1] = arg0;
      java.lang.String recoveredValue3 = "-----";
      ((java.lang.Object[])(recoveredValue1))[2] = recoveredValue3;
      java.lang.String recoveredValue4 = com.spire.presentation.packages.sprraia.spr_u2553__u222B__uFEFF__u2014_((java.lang.String[])(recoveredValue1));
      ((com.spire.presentation.packages.sprtbja)(recoveredValue0)).spr_u25CD__u250A_((java.lang.String)(recoveredValue4));
      return;
   }

   private void spr_u253F__u2042_(byte[] arg0) {
      byte[] recoveredValue0 = com.spire.presentation.packages.sprgada.spr_u251C__u201D_((byte[])(arg0));
      byte[] recoveredValue1 = recoveredValue0;
      int recoveredValue2 = 0;
      int recoveredValue3 = (int)(recoveredValue2);
      int recoveredValue4 = (int)(0);
      looprecoveredValue5: while (true) {
         int recoveredValue6 = recoveredValue1.length;
         if (recoveredValue4 >= recoveredValue6) {
            return;
         } else {
            int recoveredValue7 = 0;
            int recoveredValue8 = (int)(recoveredValue7);
            int recoveredValue9 = (int)(0);
            looprecoveredValue10: while (true) {
               char[] recoveredValue11 = ((com.spire.presentation.packages.sprtxca)(this)).spr_u203C_;
               int recoveredValue12 = recoveredValue11.length;
               if (recoveredValue9 == recoveredValue12) {
                  com.spire.presentation.packages.sprtbja recoveredValue13 = ((com.spire.presentation.packages.sprtxca)(this)).spr_u2031_;
                  char[] recoveredValue14 = ((com.spire.presentation.packages.sprtxca)(this)).spr_u203C_;
                  ((com.spire.presentation.packages.sprtbja)(recoveredValue13)).spr_u257C__u2326__uFEFF__u2014_((char[])(recoveredValue14), (int)(0), (int)(recoveredValue8));
                  char[] recoveredValue15 = ((com.spire.presentation.packages.sprtxca)(this)).spr_u203C_;
                  int recoveredValue16 = recoveredValue15.length;
                  int recoveredValue17 = (recoveredValue3 + recoveredValue16);
                  int recoveredValue18 = recoveredValue17;
                  int recoveredValue19 = (int)(recoveredValue18);
                  int recoveredValue20 = (int)(recoveredValue17);
                  recoveredValue3 = recoveredValue19;
                  recoveredValue4 = recoveredValue20;
                  continue looprecoveredValue5;
               } else {
                  int recoveredValue21 = (recoveredValue3 + recoveredValue8);
                  int recoveredValue22 = recoveredValue1.length;
                  if (recoveredValue21 < recoveredValue22) {
                     char[] recoveredValue23 = ((com.spire.presentation.packages.sprtxca)(this)).spr_u203C_;
                     int recoveredValue24 = (recoveredValue3 + recoveredValue8);
                     byte recoveredValue25 = recoveredValue1[recoveredValue24];
                     java.lang.Byte recoveredValue26 = java.lang.Byte.valueOf((byte)(recoveredValue25));
                     char recoveredValue27 = com.spire.presentation.packages.spresca.spr_u2023__u2158_((java.lang.Object)(recoveredValue26), (int)(6));
                     int recoveredValue28 = recoveredValue8 + (1);
                     recoveredValue23[recoveredValue8] = recoveredValue27;
                     int recoveredValue29 = (int)(recoveredValue28);
                     int recoveredValue30 = (int)(recoveredValue28);
                     recoveredValue8 = recoveredValue29;
                     recoveredValue9 = recoveredValue30;
                     continue looprecoveredValue10;
                  } else {
                     com.spire.presentation.packages.sprtbja recoveredValue31 = ((com.spire.presentation.packages.sprtxca)(this)).spr_u2031_;
                     char[] recoveredValue32 = ((com.spire.presentation.packages.sprtxca)(this)).spr_u203C_;
                     ((com.spire.presentation.packages.sprtbja)(recoveredValue31)).spr_u257C__u2326__uFEFF__u2014_((char[])(recoveredValue32), (int)(0), (int)(recoveredValue8));
                     char[] recoveredValue33 = ((com.spire.presentation.packages.sprtxca)(this)).spr_u203C_;
                     int recoveredValue34 = recoveredValue33.length;
                     int recoveredValue35 = (recoveredValue3 + recoveredValue34);
                     int recoveredValue36 = recoveredValue35;
                     int recoveredValue37 = (int)(recoveredValue36);
                     int recoveredValue38 = (int)(recoveredValue35);
                     recoveredValue3 = recoveredValue37;
                     recoveredValue4 = recoveredValue38;
                     continue looprecoveredValue5;
                  }
               }
            }
         }
      }
   }
}
