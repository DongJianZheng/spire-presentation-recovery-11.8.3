package com.spire.presentation.packages;

import java.io.BufferedWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.Iterator;

public class sprkbb extends BufferedWriter {
   private char[] spr_u203C_;
   private final int spr_u201D_;
   private static final int spr_u2031_ = 64;

   public int spr_u2589__u2042_/* $VF was: spr▉⁂ */(sprpva sprpva) {
      int i = 2 * (sprpva.spr_u2583_/* $VF was: spr▃ */().length() + 10 + this.spr_u201D_) + 6 + 4;
      if (!sprpva.spr_u2540__u201D_/* $VF was: spr╀” */().isEmpty()) {
         Iterator iterator;
         for (Iterator iterator1 = iterator = sprpva.spr_u2540__u201D_/* $VF was: spr╀” */().iterator(); iterator1.hasNext(); iterator1 = iterator) {
            sprgoa sprgoa = (sprgoa)iterator.next();
            i += sprgoa.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */().length() + ": ".length() + sprgoa.spr_u2540_/* $VF was: spr╀ */().length() + this.spr_u201D_;
         }

         i += this.spr_u201D_;
      }

      int k = (sprpva.spr_uFE34__uFEFF__u2014_/* $VF was: spr︴﻿— */().length + 2) / 3 * 4;
      int j;
      return j = i + k + (k + 64 - 1) / 64 * this.spr_u201D_;
   }

   public void spr_u2022__u203B_/* $VF was: spr•※ */(sprq sprq) throws IOException {
      sprpva sprpva = sprq.spr_u2023_/* $VF was: spr‣ */();
      this.spr_u250E__u203B_/* $VF was: spr┎※ */(sprpva.spr_u2583_/* $VF was: spr▃ */());
      if (!sprpva.spr_u2540__u201D_/* $VF was: spr╀” */().isEmpty()) {
         Iterator iterator;
         Iterator iterator1 = iterator = sprpva.spr_u2540__u201D_/* $VF was: spr╀” */().iterator();

         while (iterator1.hasNext()) {
            sprgoa sprgoa = (sprgoa)iterator.next();
            iterator1 = iterator;
            this.write(sprgoa.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
            this.write(": ");
            this.write(sprgoa.spr_u2540_/* $VF was: spr╀ */());
            this.newLine();
         }

         this.newLine();
      }

      this.spr_u253F__u2042_/* $VF was: spr┿⁂ */(sprpva.spr_uFE34__uFEFF__u2014_/* $VF was: spr︴﻿— */());
      this.spr_u2502__u203B_/* $VF was: spr│※ */(sprpva.spr_u2583_/* $VF was: spr▃ */());
   }

   public sprkbb(Writer writer) {
      super(writer);
      char[] achar = new char[64];
      boolean flag = true;
      this.spr_u203C_ = achar;
      String s;
      if ((s = System.getProperty(sprbao.spr_u2156__u201C_/* $VF was: spr⅖“ */("j\u0014h\u0018(\u000ec\rg\u000fg\ti\u000f"))) != null) {
         this.spr_u201D_ = s.length();
      } else {
         this.spr_u201D_ = 2;
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (2 ^ 5) << 4 ^ 1 << 1;
      int l1 = 2 << 3 ^ 5;
      int i2 = 5 << 3 ^ 3 ^ 5;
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

   private void spr_u250E__u203B_(java.lang.String arg0) throws java.io.IOException {
      java.lang.StringBuilder recoveredValue1 = new java.lang.StringBuilder();
      java.lang.String recoveredValue2 = "-----BEGIN ";
      java.lang.StringBuilder recoveredValue3 = ((java.lang.StringBuilder)(recoveredValue1)).append((java.lang.String)(recoveredValue2));
      java.lang.StringBuilder recoveredValue4 = ((java.lang.StringBuilder)(recoveredValue3)).append((java.lang.String)(arg0));
      java.lang.String recoveredValue5 = "-----";
      java.lang.StringBuilder recoveredValue6 = ((java.lang.StringBuilder)(recoveredValue4)).append((java.lang.String)(recoveredValue5));
      java.lang.String recoveredValue7 = ((java.lang.StringBuilder)(recoveredValue6)).toString();
      ((com.spire.presentation.packages.sprkbb)(this)).write((java.lang.String)(recoveredValue7));
      ((com.spire.presentation.packages.sprkbb)(this)).newLine();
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
      ((com.spire.presentation.packages.sprkbb)(this)).write((java.lang.String)(recoveredValue7));
      ((com.spire.presentation.packages.sprkbb)(this)).newLine();
      return;
   }

   private void spr_u253F__u2042_(byte[] arg0) throws java.io.IOException {
      byte[] recoveredValue0 = com.spire.presentation.packages.spryqa.spr_u251C__u201D_((byte[])(arg0));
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
               char[] recoveredValue11 = ((com.spire.presentation.packages.sprkbb)(this)).spr_u203C_;
               int recoveredValue12 = recoveredValue11.length;
               if (recoveredValue9 == recoveredValue12) {
                  char[] recoveredValue13 = ((com.spire.presentation.packages.sprkbb)(this)).spr_u203C_;
                  ((com.spire.presentation.packages.sprkbb)(this)).write((char[])(recoveredValue13), (int)(0), (int)(recoveredValue8));
                  ((com.spire.presentation.packages.sprkbb)(this)).newLine();
                  char[] recoveredValue14 = ((com.spire.presentation.packages.sprkbb)(this)).spr_u203C_;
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
                     char[] recoveredValue22 = ((com.spire.presentation.packages.sprkbb)(this)).spr_u203C_;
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
                     char[] recoveredValue29 = ((com.spire.presentation.packages.sprkbb)(this)).spr_u203C_;
                     ((com.spire.presentation.packages.sprkbb)(this)).write((char[])(recoveredValue29), (int)(0), (int)(recoveredValue8));
                     ((com.spire.presentation.packages.sprkbb)(this)).newLine();
                     char[] recoveredValue30 = ((com.spire.presentation.packages.sprkbb)(this)).spr_u203C_;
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
