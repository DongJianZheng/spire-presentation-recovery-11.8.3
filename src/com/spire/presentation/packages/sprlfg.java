package com.spire.presentation.packages;

import java.io.BufferedWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.Iterator;

public class sprlfg extends BufferedWriter {
   private char[] spr_u203C_;
   private static final int spr_u201D_ = 64;
   private final int spr_u2031_;

   public sprlfg(Writer writer) {
      super(writer);
      char[] achar = new char[64];
      boolean flag = true;
      this.spr_u203C_ = achar;
      String s;
      if ((s = sprkoe.spr_u2508__u222D_/* $VF was: spr┈∭ */()) != null) {
         this.spr_u2031_ = s.length();
      } else {
         this.spr_u2031_ = 2;
      }
   }

   public void spr_u250B__u2326_/* $VF was: spr┋⌦ */(sprng sprng) throws IOException {
      sprcle sprcle = sprng.spr_u2023_/* $VF was: spr‣ */();
      this.spr_u250E__u203B_/* $VF was: spr┎※ */(sprcle.spr_u2583_/* $VF was: spr▃ */());
      if (!sprcle.spr_u2540__u201D_/* $VF was: spr╀” */().isEmpty()) {
         Iterator iterator;
         Iterator iterator1 = iterator = sprcle.spr_u2540__u201D_/* $VF was: spr╀” */().iterator();

         while (iterator1.hasNext()) {
            sprqme sprqme = (sprqme)iterator.next();
            iterator1 = iterator;
            this.write(sprqme.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
            this.write(": ");
            this.write(sprqme.spr_u2540_/* $VF was: spr╀ */());
            this.newLine();
         }

         this.newLine();
      }

      this.spr_u253F__u2042_/* $VF was: spr┿⁂ */(sprcle.spr_uFE34__uFEFF__u2014_/* $VF was: spr︴﻿— */());
      this.spr_u2502__u203B_/* $VF was: spr│※ */(sprcle.spr_u2583_/* $VF was: spr▃ */());
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (2 ^ 5) << 4 ^ 1 << 1;
      int l1 = s.length();
      char[] achar1 = new char[l1];
      boolean flag = true;
      int i;
      int k = i = l1 - 1;
      char[] achar = achar1;
      int j = k1;
      int l = 5;
      int i1 = k;
      byte b0 = 2;

      while (i1 >= 0) {
         int j1 = i;
         char c0 = s.charAt(i);
         i--;
         achar[j1] = (char)(c0 ^ b0);
         if (i < 0) {
            break;
         }

         l = i--;
         achar[l] = (char)(s.charAt(l) ^ j);
         i1 = i;
      }

      return new String(achar);
   }

   public int spr_u2446__u232B_/* $VF was: spr⑆⌫ */(sprcle sprcle) {
      int i = 2 * (sprcle.spr_u2583_/* $VF was: spr▃ */().length() + 10 + this.spr_u2031_) + 6 + 4;
      if (!sprcle.spr_u2540__u201D_/* $VF was: spr╀” */().isEmpty()) {
         Iterator iterator;
         for (Iterator iterator1 = iterator = sprcle.spr_u2540__u201D_/* $VF was: spr╀” */().iterator(); iterator1.hasNext(); iterator1 = iterator) {
            sprqme sprqme = (sprqme)iterator.next();
            i += sprqme.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */().length() + ": ".length() + sprqme.spr_u2540_/* $VF was: spr╀ */().length() + this.spr_u2031_;
         }

         i += this.spr_u2031_;
      }

      int k = (sprcle.spr_uFE34__uFEFF__u2014_/* $VF was: spr︴﻿— */().length + 2) / 3 * 4;
      int j;
      return j = i + k + (k + 64 - 1) / 64 * this.spr_u2031_;
   }

   private void spr_u250E__u203B_(java.lang.String arg0) throws java.io.IOException {
      java.lang.StringBuilder recoveredValue1 = new java.lang.StringBuilder();
      java.lang.String recoveredValue2 = "-----BEGIN ";
      java.lang.StringBuilder recoveredValue3 = ((java.lang.StringBuilder)(recoveredValue1)).append((java.lang.String)(recoveredValue2));
      java.lang.StringBuilder recoveredValue4 = ((java.lang.StringBuilder)(recoveredValue3)).append((java.lang.String)(arg0));
      java.lang.String recoveredValue5 = "-----";
      java.lang.StringBuilder recoveredValue6 = ((java.lang.StringBuilder)(recoveredValue4)).append((java.lang.String)(recoveredValue5));
      java.lang.String recoveredValue7 = ((java.lang.StringBuilder)(recoveredValue6)).toString();
      ((com.spire.presentation.packages.sprlfg)(this)).write((java.lang.String)(recoveredValue7));
      ((com.spire.presentation.packages.sprlfg)(this)).newLine();
      return;
   }

   private void spr_u2502__u203B_(java.lang.String arg0) throws java.io.IOException {
      java.lang.StringBuilder recoveredValue1 = new java.lang.StringBuilder();
      java.lang.String recoveredValue2 = "-----END ";
      java.lang.StringBuilder recoveredValue3 = ((java.lang.StringBuilder)(recoveredValue1)).append((java.lang.String)(recoveredValue2));
      java.lang.StringBuilder recoveredValue4 = ((java.lang.StringBuilder)(recoveredValue3)).append((java.lang.String)(arg0));
      java.lang.String recoveredValue5 = "-----";
      java.lang.StringBuilder recoveredValue6 = ((java.lang.StringBuilder)(recoveredValue4)).append((java.lang.String)(recoveredValue5));
      java.lang.String recoveredValue7 = ((java.lang.StringBuilder)(recoveredValue6)).toString();
      ((com.spire.presentation.packages.sprlfg)(this)).write((java.lang.String)(recoveredValue7));
      ((com.spire.presentation.packages.sprlfg)(this)).newLine();
      return;
   }

   private void spr_u253F__u2042_(byte[] arg0) throws java.io.IOException {
      byte[] recoveredValue0 = com.spire.presentation.packages.sprtue.spr_u251C__u201D_((byte[])(arg0));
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
               char[] recoveredValue11 = ((com.spire.presentation.packages.sprlfg)(this)).spr_u203C_;
               int recoveredValue12 = recoveredValue11.length;
               if (recoveredValue9 == recoveredValue12) {
                  char[] recoveredValue13 = ((com.spire.presentation.packages.sprlfg)(this)).spr_u203C_;
                  ((com.spire.presentation.packages.sprlfg)(this)).write((char[])(recoveredValue13), (int)(0), (int)(recoveredValue8));
                  ((com.spire.presentation.packages.sprlfg)(this)).newLine();
                  char[] recoveredValue14 = ((com.spire.presentation.packages.sprlfg)(this)).spr_u203C_;
                  int recoveredValue15 = recoveredValue14.length;
                  int recoveredValue16 = (recoveredValue3 + recoveredValue15);
                  int recoveredValue17 = recoveredValue16;
                  int recoveredValue18 = (int)(recoveredValue17);
                  int recoveredValue19 = (int)(recoveredValue16);
                  recoveredValue3 = recoveredValue18;
                  recoveredValue4 = recoveredValue19;
                  continue looprecoveredValue5;
               } else {
                  int recoveredValue20 = (recoveredValue3 + recoveredValue8);
                  int recoveredValue21 = recoveredValue1.length;
                  if (recoveredValue20 < recoveredValue21) {
                     char[] recoveredValue22 = ((com.spire.presentation.packages.sprlfg)(this)).spr_u203C_;
                     int recoveredValue23 = (recoveredValue3 + recoveredValue8);
                     byte recoveredValue24 = recoveredValue1[recoveredValue23];
                     char recoveredValue25 = (char)(recoveredValue24);
                     int recoveredValue26 = recoveredValue8 + (1);
                     recoveredValue22[recoveredValue8] = recoveredValue25;
                     int recoveredValue27 = (int)(recoveredValue26);
                     int recoveredValue28 = (int)(recoveredValue26);
                     recoveredValue8 = recoveredValue27;
                     recoveredValue9 = recoveredValue28;
                     continue looprecoveredValue10;
                  } else {
                     char[] recoveredValue29 = ((com.spire.presentation.packages.sprlfg)(this)).spr_u203C_;
                     ((com.spire.presentation.packages.sprlfg)(this)).write((char[])(recoveredValue29), (int)(0), (int)(recoveredValue8));
                     ((com.spire.presentation.packages.sprlfg)(this)).newLine();
                     char[] recoveredValue30 = ((com.spire.presentation.packages.sprlfg)(this)).spr_u203C_;
                     int recoveredValue31 = recoveredValue30.length;
                     int recoveredValue32 = (recoveredValue3 + recoveredValue31);
                     int recoveredValue33 = recoveredValue32;
                     int recoveredValue34 = (int)(recoveredValue33);
                     int recoveredValue35 = (int)(recoveredValue32);
                     recoveredValue3 = recoveredValue34;
                     recoveredValue4 = recoveredValue35;
                     continue looprecoveredValue5;
                  }
               }
            }
         }
      }
   }
}
