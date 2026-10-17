package com.spire.presentation.packages;


import com.spire.presentation.packages.sprabz;
import com.spire.presentation.packages.spraqaa;
import com.spire.presentation.packages.sprgfr;
import com.spire.presentation.packages.sprmqja;
import com.spire.presentation.packages.sprovja;
import com.spire.presentation.packages.sprpkja;
import com.spire.presentation.packages.sprsgq;
import com.spire.presentation.packages.sprtxca;
import com.spire.presentation.packages.sprusca;
import com.spire.presentation.packages.spruwga;
import com.spire.presentation.packages.sprvfja;
import com.spire.presentation.packages.sprwvn;
import com.spire.presentation.packages.sprydr;
import java.util.ArrayList;
import com.spire.presentation.KnownColors;
import com.spire.presentation.drawing.ColorFormat;

public class sprxcq {
   private static final sprusca spr_u2020_;
   private String spr_u2026_;
   private int spr_u203C_;
   private int spr_u201D_;
   private int spr_u2031_;

   public float spr_u224B__u2530_/* $VF was: spr≋┰ */(float f) {
      float a;
      if (Float.isNaN(a = this.spr_u2522__u2530_/* $VF was: spr┢┰ */(Float.NaN))) {
         return a;
      }

      String s = this.spr_u2510__u2530_/* $VF was: spr┐┰ */();
      switch (spr_u2020_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(s)) {
         case 23:
         case 24:
         default:
            return a;
         case 25:

            return a * 72.0F / 96.0F;
         case 26:
            return a * 72.0F;
         case 27:
            return a * 72.0F / 2.54F;
         case 28:
            return a * 72.0F / 25.4F;
         case 29:
            return a * 72.0F / 90.0F;
         case 30:
            return a * 12.0F;
      }
   }

   public float spr_u2522__u2530_/* $VF was: spr┢┰ */(float f) {
      float f1 = 0.0F;
      int i = 1;

      for (sprxcq sprxcq = this; sprxcq.spr_u2031_ < this.spr_u201D_ && this.spr_u2026_.charAt(this.spr_u2031_) <= ' '; this.spr_u2031_++) {
         sprxcq = this;
      }

      if (this.spr_u2031_ >= this.spr_u201D_) {
         return Float.NaN;
      }

      if (this.spr_u2026_.charAt(this.spr_u2031_) == '-') {
         sprxcq sprxcqxxxx = this;
         this.spr_u2031_++;
         i = -1;

         while (sprxcqxxxx.spr_u2031_ < this.spr_u201D_ && this.spr_u2026_.charAt(this.spr_u2031_) <= ' ') {
            sprxcqxxxx = this;
            this.spr_u2031_++;
         }
      } else if (this.spr_u2026_.charAt(this.spr_u2031_) == '+') {
         sprxcq sprxcqxxx = this;
         this.spr_u2031_++;

         while (sprxcqxxx.spr_u2031_ < this.spr_u201D_ && this.spr_u2026_.charAt(this.spr_u2031_) <= ' ') {
            sprxcqxxx = this;
            this.spr_u2031_++;
         }
      }

      if (this.spr_u2031_ >= this.spr_u201D_) {
         return f;
      }

      if ((this.spr_u2026_.charAt(this.spr_u2031_) < '0' || this.spr_u2026_.charAt(this.spr_u2031_) > '9') && this.spr_u2026_.charAt(this.spr_u2031_) != '.') {
         return f;
      }

      for (sprxcq sprxcqxx = this; sprxcqxx.spr_u2031_ < this.spr_u201D_ && this.spr_u2026_.charAt(this.spr_u2031_) >= '0' && this.spr_u2026_.charAt(this.spr_u2031_) <= '9'; sprxcqxx = this) {
         f1 = f1 * 10.0F + this.spr_u2026_.charAt(this.spr_u2031_++) - 48.0F;
      }

      if (this.spr_u2031_ < this.spr_u201D_ && this.spr_u2026_.charAt(this.spr_u2031_) == '.') {
         sprxcq sprxcqx = this;
         this.spr_u2031_++;
         float a = 0.1F;

         while (sprxcqx.spr_u2031_ < this.spr_u201D_ && this.spr_u2026_.charAt(this.spr_u2031_) >= '0' && this.spr_u2026_.charAt(this.spr_u2031_) <= '9') {
            f1 += a * (this.spr_u2026_.charAt(this.spr_u2031_++) - '0');
            a /= 10.0F;
            sprxcqx = this;
         }
      }

      return f1 * i;
   }

   public int spr_u2553__u2531_/* $VF was: spr╓┱ */(int i) {
      int j = 0;
      int k = 1;

      for (sprxcq sprxcq = this; sprxcq.spr_u2031_ < this.spr_u201D_ && this.spr_u2026_.charAt(this.spr_u2031_) <= ' '; this.spr_u2031_++) {
         sprxcq = this;
      }

      if (this.spr_u2031_ >= this.spr_u201D_) {
         return i;
      }

      if (this.spr_u2026_.charAt(this.spr_u2031_) == '-') {
         sprxcq sprxcqxxx = this;
         this.spr_u2031_++;
         k = -1;

         while (sprxcqxxx.spr_u2031_ < this.spr_u201D_ && this.spr_u2026_.charAt(this.spr_u2031_) <= ' ') {
            sprxcqxxx = this;
            this.spr_u2031_++;
         }
      } else if (this.spr_u2026_.charAt(this.spr_u2031_) == '+') {
         sprxcq sprxcqxx = this;
         this.spr_u2031_++;

         while (sprxcqxx.spr_u2031_ < this.spr_u201D_ && this.spr_u2026_.charAt(this.spr_u2031_) <= ' ') {
            sprxcqxx = this;
            this.spr_u2031_++;
         }
      }

      if (this.spr_u2031_ >= this.spr_u201D_) {
         return i;
      }

      for (sprxcq sprxcqx = this; sprxcqx.spr_u2031_ < this.spr_u201D_ && this.spr_u2026_.charAt(this.spr_u2031_) >= '0' && this.spr_u2026_.charAt(this.spr_u2031_) <= '9'; sprxcqx = this) {
         j = j * 10 + this.spr_u2026_.charAt(this.spr_u2031_++) - 48;
      }

      return j * k;
   }

   public float spr_u258C__u2531_/* $VF was: spr▌┱ */(float f) {
      float f1 = 0.0F;
      int i = 1;

      for (sprxcq sprxcq = this; sprxcq.spr_u2031_ < this.spr_u201D_ && this.spr_u2026_.charAt(this.spr_u2031_) <= ' '; this.spr_u2031_++) {
         sprxcq = this;
      }

      if (this.spr_u2031_ >= this.spr_u201D_) {
         return Float.NaN;
      }

      if (this.spr_u2026_.charAt(this.spr_u2031_) == '-') {
         sprxcq sprxcqxxxx = this;
         this.spr_u2031_++;
         i = -1;

         while (sprxcqxxxx.spr_u2031_ < this.spr_u201D_ && this.spr_u2026_.charAt(this.spr_u2031_) <= ' ') {
            sprxcqxxxx = this;
            this.spr_u2031_++;
         }
      } else if (this.spr_u2026_.charAt(this.spr_u2031_) == '+') {
         sprxcq sprxcqxxx = this;
         this.spr_u2031_++;

         while (sprxcqxxx.spr_u2031_ < this.spr_u201D_ && this.spr_u2026_.charAt(this.spr_u2031_) <= ' ') {
            sprxcqxxx = this;
            this.spr_u2031_++;
         }
      }

      if (this.spr_u2031_ >= this.spr_u201D_) {
         return f;
      }

      for (sprxcq sprxcqxx = this; sprxcqxx.spr_u2031_ < this.spr_u201D_ && this.spr_u2026_.charAt(this.spr_u2031_) >= '0' && this.spr_u2026_.charAt(this.spr_u2031_) <= '9'; sprxcqxx = this) {
         f1 = f1 * 10.0F + this.spr_u2026_.charAt(this.spr_u2031_++) - 48.0F;
      }

      if (this.spr_u2031_ < this.spr_u201D_ && this.spr_u2026_.charAt(this.spr_u2031_) == '.') {
         sprxcq sprxcqx = this;
         this.spr_u2031_++;
         float a = 0.1F;

         while (sprxcqx.spr_u2031_ < this.spr_u201D_ && this.spr_u2026_.charAt(this.spr_u2031_) >= '0' && this.spr_u2026_.charAt(this.spr_u2031_) <= '9') {
            f1 += a * (this.spr_u2026_.charAt(this.spr_u2031_++) - '0');
            a /= 10.0F;
            sprxcqx = this;
         }
      }

      f1 *= i;
      int j;
      int k = j = this.spr_u201D_;

      while (k > this.spr_u2031_ && this.spr_u2026_.charAt(j - 1) <= ' ') {
         k = --j;
      }

      String s = this.spr_u2031_ < this.spr_u201D_ ? this.spr_u2026_.substring(this.spr_u2031_, this.spr_u2031_ + (j - this.spr_u2031_)) : "";
      return !"%".equals(s) ? f : f1;
   }

   public float spr_u250B__u2530_/* $VF was: spr┋┰ */() {
      float a;
      if (Float.isNaN(a = this.spr_u258C__u2531_/* $VF was: spr▌┱ */(Float.NaN))) {
         throw new IllegalStateException(sprabz.spr_u2156__u201C_/* $VF was: spr⅖“ */("v|[:A=E|GnP=ExG~PsA|Rx\u001b"));
      } else {
         return a;
      }
   }

   public char spr_u2516__u2531_/* $VF was: spr┖┱ */() {
      return this.spr_u2031_ < this.spr_u201D_ ? this.spr_u2026_.charAt(this.spr_u2031_) : '\uffff';
   }

   public void spr_u252A__u2508_/* $VF was: spr┪┈ */(int i) {
      this.spr_u2031_ = this.spr_u203C_ + i;
   }

   public char spr_u257E__u2514_/* $VF was: spr╾└ */() {
      return this.spr_u2031_ < this.spr_u201D_ ? this.spr_u2026_.charAt(this.spr_u2031_++) : '\uffff';
   }

   public void spr_u06E9__u2530_/* $VF was: spr۩┰ */(
      ColorFormat colorformat, ColorFormat colorformat1, ColorFormat colorformat2, ColorFormat colorformat3, ColorFormat colorformat4
   ) throws Exception {
      for (sprxcq sprxcqx = this; sprxcqx.spr_u2031_ < this.spr_u201D_ && this.spr_u2026_.charAt(this.spr_u2031_) <= ' '; this.spr_u2031_++) {
         sprxcqx = this;
      }

      if (this.spr_u2031_ < this.spr_u201D_) {
         sprxcq sprxcq;
         label251: {
            if (this.spr_u2026_.charAt(this.spr_u2031_) == '#') {
               colorformat.spr_u2522__u2557_/* $VF was: spr┢╗ */(sprgfr.spr_u203C_);
               sprxcq = this;
               this.spr_u2031_++;
               int a = this.spr_u2031_;

               while (
                  sprxcq.spr_u2031_ < this.spr_u201D_
                     && (
                        this.spr_u2026_.charAt(this.spr_u2031_) >= '0' && this.spr_u2026_.charAt(this.spr_u2031_) <= '9'
                           || this.spr_u2026_.charAt(this.spr_u2031_) >= 'a' && this.spr_u2026_.charAt(this.spr_u2031_) <= 'f'
                           || this.spr_u2026_.charAt(this.spr_u2031_) >= 'A' && this.spr_u2026_.charAt(this.spr_u2031_) <= 'F'
                     )
               ) {
                  sprxcq = this;
                  this.spr_u2031_++;
               }

               if (this.spr_u2031_ - a <= 3) {
                  int ax;
                  int axx = ((ax = sprpkja.spr_uFE34__u2446__uFEFF__u2014_/* $VF was: spr︴⑆﻿— */(this.spr_u2026_.substring(a, a + (this.spr_u2031_ - a)), 16)) & 3840) >> 8;
                  colorformat.setR((byte)(axx * 16 + axx));
                  colorformat.setG((byte)((axx = (ax & 240) >> 4) * 16 + axx));
                  colorformat.setB((byte)((axx = ax & 15) * 16 + axx));
               } else if (this.spr_u2031_ - a <= 6) {
                  colorformat.spr_u25A9__u00A7_/* $VF was: spr▩§ */(
                     sprmqja.spr_u251E__u2019__uFEFF__u2014_/* $VF was: spr┞’﻿— */(
                        (int)(sprpkja.spr_u232B__u2440__uFEFF__u2014_/* $VF was: spr⌫⑀﻿— */(this.spr_u2026_.substring(a, a + (this.spr_u2031_ - a)), 16) & 4294967295L | 4278190080L)
                     )
                  );
               } else {
                  colorformat.setB((byte)0);
                  colorformat.setG((byte)0);
                  colorformat.setR((byte)0);
               }
            } else {
               String s = this.spr_u2510__u2530_/* $VF was: spr┐┰ */().toLowerCase(sprvfja.spr_u2522__u232C__uFEFF__u2014_/* $VF was: spr┢⌬﻿— */(sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */()));
               String[] astring = this.spr_u2511__u2530_/* $VF was: spr┑┰ */();
               switch (spr_u2020_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(s)) {
                  case 0:

                     colorformat.spr_u2522__u2557_/* $VF was: spr┢╗ */(sprgfr.spr_u203C_);
                     colorformat.setR((byte)(astring.length >= 1 ? spruwga.spr_u2243__u06E9__uFEFF__u2014_/* $VF was: spr≃۩﻿— */(astring[0]) & 0xFF : 0));
                     colorformat.setG((byte)(astring.length >= 2 ? spruwga.spr_u2243__u06E9__uFEFF__u2014_/* $VF was: spr≃۩﻿— */(astring[1]) & 0xFF : 0));
                     colorformat.setB((byte)(astring.length >= 3 ? spruwga.spr_u2243__u06E9__uFEFF__u2014_/* $VF was: spr≃۩﻿— */(astring[2]) & 0xFF : 0));
                     sprxcq = this;
                     break label251;
                  case 1:
                     if (colorformat1 != null && colorformat1.spr_u2522__u2547_/* $VF was: spr┢╇ */() != sprgfr.spr_u2018_) {
                        sprxcq = this;
                        colorformat.spr_u25A4__u2547_/* $VF was: spr▤╇ */(colorformat1);
                     } else {
                        colorformat.setKnownColor(KnownColors.BLACK);
                        sprxcq = this;
                     }
                     break label251;
                  case 2:
                     if (colorformat2 != null && colorformat2.spr_u2522__u2547_/* $VF was: spr┢╇ */() != sprgfr.spr_u2018_) {
                        sprxcq = this;
                        colorformat.spr_u25A4__u2547_/* $VF was: spr▤╇ */(colorformat2);
                     } else {
                        colorformat.setKnownColor(KnownColors.BLACK);
                        sprxcq = this;
                     }
                     break label251;
                  case 3:
                     if (colorformat3 != null && colorformat3.spr_u2522__u2547_/* $VF was: spr┢╇ */() != sprgfr.spr_u2018_) {
                        sprxcq = this;
                        colorformat.spr_u25A4__u2547_/* $VF was: spr▤╇ */(colorformat3);
                     } else {
                        colorformat.setKnownColor(KnownColors.BLACK);
                        sprxcq = this;
                     }
                     break label251;
                  case 4:
                     if (colorformat4 != null && colorformat4.spr_u2522__u2547_/* $VF was: spr┢╇ */() != sprgfr.spr_u2018_) {
                        sprxcq = this;
                        colorformat.spr_u25A4__u2547_/* $VF was: spr▤╇ */(colorformat4);
                     } else {
                        colorformat.setKnownColor(KnownColors.BLACK);
                        sprxcq = this;
                     }
                     break label251;
                  case 5:
                     if (colorformat3 != null && colorformat3.spr_u2522__u2547_/* $VF was: spr┢╇ */() != sprgfr.spr_u2018_) {
                        sprxcq = this;
                        colorformat.spr_u25A4__u2547_/* $VF was: spr▤╇ */(colorformat3);
                     } else if (colorformat1 != null && colorformat1.spr_u2522__u2547_/* $VF was: spr┢╇ */() != sprgfr.spr_u2018_) {
                        sprxcq = this;
                        colorformat.spr_u25A4__u2547_/* $VF was: spr▤╇ */(colorformat1);
                     } else {
                        colorformat.setKnownColor(KnownColors.BLACK);
                        sprxcq = this;
                     }
                     break label251;
                  case 6:
                     if (colorformat1 != null && colorformat1.spr_u2522__u2547_/* $VF was: spr┢╇ */() != sprgfr.spr_u2018_) {
                        sprxcq = this;
                        colorformat.spr_u25A4__u2547_/* $VF was: spr▤╇ */(colorformat1);
                     } else if (colorformat3 != null && colorformat3.spr_u2522__u2547_/* $VF was: spr┢╇ */() != sprgfr.spr_u2018_) {
                        sprxcq = this;
                        colorformat.spr_u25A4__u2547_/* $VF was: spr▤╇ */(colorformat3);
                     } else {
                        colorformat.setKnownColor(KnownColors.BLACK);
                        sprxcq = this;
                     }
                     break label251;
                  case 7:
                  default:
                     colorformat.setKnownColor(KnownColors.BLACK);
                     sprxcq = this;
                     break label251;
                  case 8:
                     colorformat.setKnownColor(KnownColors.SILVER);
                     sprxcq = this;
                     break label251;
                  case 9:
                     colorformat.setKnownColor(KnownColors.GRAY);
                     sprxcq = this;
                     break label251;
                  case 10:
                     colorformat.setKnownColor(KnownColors.WHITE);
                     sprxcq = this;
                     break label251;
                  case 11:
                     colorformat.setKnownColor(KnownColors.MAROON);
                     sprxcq = this;
                     break label251;
                  case 12:
                     colorformat.setKnownColor(KnownColors.RED);
                     sprxcq = this;
                     break label251;
                  case 13:
                     colorformat.setKnownColor(KnownColors.PURPLE);
                     sprxcq = this;
                     break label251;
                  case 14:
                     colorformat.setKnownColor(KnownColors.FUCHSIA);
                     sprxcq = this;
                     break label251;
                  case 15:
                     colorformat.setKnownColor(KnownColors.GREEN);
                     sprxcq = this;
                     break label251;
                  case 16:
                     colorformat.setKnownColor(KnownColors.LIME);
                     sprxcq = this;
                     break label251;
                  case 17:
                     colorformat.setKnownColor(KnownColors.OLIVE);
                     sprxcq = this;
                     break label251;
                  case 18:
                     colorformat.setKnownColor(KnownColors.YELLOW);
                     sprxcq = this;
                     break label251;
                  case 19:
                     colorformat.setKnownColor(KnownColors.NAVY);
                     sprxcq = this;
                     break label251;
                  case 20:
                     colorformat.setKnownColor(KnownColors.BLUE);
                     sprxcq = this;
                     break label251;
                  case 21:
                     colorformat.setKnownColor(KnownColors.TEAL);
                     sprxcq = this;
                     break label251;
                  case 22:
                     colorformat.setKnownColor(KnownColors.AQUA);
               }
            }

            sprxcq = this;
         }

         sprxcq.spr_u2553__u2530_/* $VF was: spr╓┰ */();
         if (this.spr_u2031_ < this.spr_u201D_) {
            String s1 = this.spr_u2510__u2530_/* $VF was: spr┐┰ */().toLowerCase(sprvfja.spr_u2522__u232C__uFEFF__u2014_/* $VF was: spr┢⌬﻿— */(sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */()));
            String[] astring1 = this.spr_u2511__u2530_/* $VF was: spr┑┰ */();
            if (s1.length() > 0) {
               if ("darken".equals(s1)) {
                  float f3 = 0.6F;
                  if (astring1.length > 1) {
                     f3 = spraqaa.spr_u3027__u253A_/* $VF was: spr〧┺ */(spruwga.spr_u244A__u06E9__uFEFF__u2014_/* $VF was: spr⑊۩﻿— */(astring1[0]) / 255.0F, 0.0F, 1.0F);
                  }

                  colorformat.spr_u2122__u2557_/* $VF was: spr™╗ */().spr_u2551__u2539_/* $VF was: spr║┹ */(sprydr.spr_u224B_, f3);
                  return;
               }

               if ("darken".equals(s1)) {
                  float f2 = 0.6F;
                  if (astring1.length > 1) {
                     f2 = spraqaa.spr_u3027__u253A_/* $VF was: spr〧┺ */(spruwga.spr_u244A__u06E9__uFEFF__u2014_/* $VF was: spr⑊۩﻿— */(astring1[0]) / 255.0F, 0.0F, 1.0F);
                  }

                  colorformat.spr_u2122__u2557_/* $VF was: spr™╗ */().spr_u2551__u2539_/* $VF was: spr║┹ */(sprydr.spr_u00A9_, f2);
                  return;
               }

               if ("add".equals(s1)) {
                  float f1 = 0.6F;
                  if (astring1.length > 1) {
                     f1 = spraqaa.spr_u3027__u253A_/* $VF was: spr〧┺ */(spruwga.spr_u244A__u06E9__uFEFF__u2014_/* $VF was: spr⑊۩﻿— */(astring1[0]) / 255.0F, 0.0F, 1.0F);
                  }

                  colorformat.spr_u2122__u2557_/* $VF was: spr™╗ */().spr_u2551__u2539_/* $VF was: spr║┹ */(sprydr.spr_u201D_, f1);
                  colorformat.spr_u2122__u2557_/* $VF was: spr™╗ */().spr_u2551__u2539_/* $VF was: spr║┹ */(sprydr.spr_u2122_, f1);
                  colorformat.spr_u2122__u2557_/* $VF was: spr™╗ */().spr_u2551__u2539_/* $VF was: spr║┹ */(sprydr.spr_u2020_, f1);
                  return;
               }

               if ("subtract".equals(s1)) {
                  float f = 0.6F;
                  if (astring1.length > 1) {
                     f = spraqaa.spr_u3027__u253A_/* $VF was: spr〧┺ */(spruwga.spr_u244A__u06E9__uFEFF__u2014_/* $VF was: spr⑊۩﻿— */(astring1[0]) / 255.0F, 0.0F, 1.0F);
                  }

                  colorformat.spr_u2122__u2557_/* $VF was: spr™╗ */().spr_u2551__u2539_/* $VF was: spr║┹ */(sprydr.spr_u201D_, f);
                  colorformat.spr_u2122__u2557_/* $VF was: spr™╗ */().spr_u2551__u2539_/* $VF was: spr║┹ */(sprydr.spr_u2122_, f);
                  colorformat.spr_u2122__u2557_/* $VF was: spr™╗ */().spr_u2551__u2539_/* $VF was: spr║┹ */(sprydr.spr_u2020_, f);
                  return;
               }

               if ("reversesubtract".equals(s1)) {
                  int i1 = 255;
                  if (astring1.length > 1) {
                     i1 = spraqaa.spr_u2582__u253A_/* $VF was: spr▂┺ */(spruwga.spr_u244A__u06E9__uFEFF__u2014_/* $VF was: spr⑊۩﻿— */(astring1[0]), 0, 255);
                  }

                  sprmqja sprmqjax = colorformat.spr_u2121__u2539_/* $VF was: spr℡┹ */();
                  colorformat.spr_u25A9__u00A7_/* $VF was: spr▩§ */(
                     sprmqja.spr_u2581__u2528_/* $VF was: spr▁┨ */(
                        i1 - sprmqjax.spr_u201D__u233E__uFEFF__u2014_/* $VF was: spr”⌾﻿— */(),
                        i1 - sprmqjax.spr_u2156__u233C__uFEFF__u2014_/* $VF was: spr⅖⌼﻿— */(),
                        i1 - sprmqjax.spr_u2018__u233E__uFEFF__u2014_/* $VF was: spr‘⌾﻿— */()
                     )
                  );
                  return;
               }

               if ("blackwhite".equals(s1)) {
                  int l = 128;
                  if (astring1.length > 1) {
                     l = spraqaa.spr_u2582__u253A_/* $VF was: spr▂┺ */(spruwga.spr_u244A__u06E9__uFEFF__u2014_/* $VF was: spr⑊۩﻿— */(astring1[0]), 0, 255);
                  }

                  sprmqja a;
                  short short1;
                  sprmqja sprmqjax;
                  if ((a = colorformat.spr_u2121__u2539_/* $VF was: spr℡┹ */()).spr_u201D__u233E__uFEFF__u2014_/* $VF was: spr”⌾﻿— */() < l) {
                     short1 = 0;
                     sprmqjax = a;
                  } else {
                     short1 = 255;
                     sprmqjax = a;
                  }

                  short short2;
                  sprmqja sprmqjaxx;
                  if (sprmqjax.spr_u2156__u233C__uFEFF__u2014_/* $VF was: spr⅖⌼﻿— */() < l) {
                     short2 = 0;
                     sprmqjaxx = a;
                  } else {
                     short2 = 255;
                     sprmqjaxx = a;
                  }

                  colorformat.spr_u25A9__u00A7_/* $VF was: spr▩§ */(
                     sprmqja.spr_u2581__u2528_/* $VF was: spr▁┨ */(short1, short2, sprmqjaxx.spr_u2018__u233E__uFEFF__u2014_/* $VF was: spr‘⌾﻿— */() < l ? 0 : 255)
                  );
                  return;
               }

               if ("gray".equals(s1)) {
                  colorformat.spr_u2122__u2557_/* $VF was: spr™╗ */().spr_u2122__u253A_/* $VF was: spr™┺ */(sprydr.spr_u203C_);
                  return;
               }

               if ("invert".equals(s1)) {
                  colorformat.spr_u2122__u2557_/* $VF was: spr™╗ */().spr_u2122__u253A_/* $VF was: spr™┺ */(sprydr.spr_u00A7_);
                  return;
               }

               if ("invert128".equals(s1)) {
                  sprmqja sprmqjaxxxxxx;
                  int k1;
                  sprmqja sprmqjax;
                  if ((sprmqjaxxxxxx = colorformat.spr_u2121__u2539_/* $VF was: spr℡┹ */()).spr_u201D__u233E__uFEFF__u2014_/* $VF was: spr”⌾﻿— */() < 128) {
                     k1 = sprmqjaxxxxxx.spr_u201D__u233E__uFEFF__u2014_/* $VF was: spr”⌾﻿— */() + 128;
                     sprmqjax = sprmqjaxxxxxx;
                  } else {
                     k1 = sprmqjaxxxxxx.spr_u201D__u233E__uFEFF__u2014_/* $VF was: spr”⌾﻿— */() - 128;
                     sprmqjax = sprmqjaxxxxxx;
                  }

                  int j1;
                  sprmqja sprmqjaxx;
                  if (sprmqjax.spr_u2156__u233C__uFEFF__u2014_/* $VF was: spr⅖⌼﻿— */() < 128) {
                     j1 = sprmqjaxxxxxx.spr_u2156__u233C__uFEFF__u2014_/* $VF was: spr⅖⌼﻿— */() + 128;
                     sprmqjaxx = sprmqjaxxxxxx;
                  } else {
                     j1 = (sprmqjaxxxxxx.spr_u2156__u233C__uFEFF__u2014_/* $VF was: spr⅖⌼﻿— */() & 0xFF) - 128;
                     sprmqjaxx = sprmqjaxxxxxx;
                  }

                  colorformat.spr_u25A9__u00A7_/* $VF was: spr▩§ */(
                     sprmqja.spr_u2581__u2528_/* $VF was: spr▁┨ */(
                        k1,
                        j1,
                        sprmqjaxx.spr_u2018__u233E__uFEFF__u2014_/* $VF was: spr‘⌾﻿— */() < 128
                           ? sprmqjaxxxxxx.spr_u2018__u233E__uFEFF__u2014_/* $VF was: spr‘⌾﻿— */() + 128
                           : sprmqjaxxxxxx.spr_u2018__u233E__uFEFF__u2014_/* $VF was: spr‘⌾﻿— */() - 128
                     )
                  );
               }
            }
         }
      }
   }

   public void spr_u250C__u2530_/* $VF was: spr┌┰ */(ColorFormat colorformat) throws Exception {
      this.spr_u06E9__u2530_/* $VF was: spr۩┰ */(colorformat, null, null, null, null);
   }

   public int spr_u25A6_/* $VF was: spr▦ */() {
      return this.spr_u2031_ - this.spr_u203C_;
   }

   public float spr_u2555__u2531_/* $VF was: spr╕┱ */() {
      for (sprxcq sprxcq = this; sprxcq.spr_u2031_ < this.spr_u201D_ && this.spr_u2026_.charAt(this.spr_u2031_) <= ' '; this.spr_u2031_++) {
         sprxcq = this;
      }

      sprxcq sprxcqx = this;
      int i = this.spr_u2031_;
      int j = 0;
      double a = 0.0;

      while (sprxcqx.spr_u2031_ < this.spr_u201D_ && this.spr_u2026_.charAt(this.spr_u2031_) >= '0' && this.spr_u2026_.charAt(this.spr_u2031_) <= '9') {
         j = j * 10 + this.spr_u2026_.charAt(this.spr_u2031_++) - 48;
         sprxcqx = this;
      }

      if (this.spr_u2031_ < this.spr_u201D_) {
         if (i < this.spr_u2031_ && (this.spr_u2026_.charAt(this.spr_u2031_) == 'f' || this.spr_u2026_.charAt(this.spr_u2031_) == 'F')) {
            this.spr_u2031_++;
            return j / 65536.0F;
         }

         if (this.spr_u2026_.charAt(this.spr_u2031_) == '.') {
            sprxcqx = this;
            this.spr_u2031_++;
            double ax = 0.1F;

            while (sprxcqx.spr_u2031_ < this.spr_u201D_ && this.spr_u2026_.charAt(this.spr_u2031_) >= '0' && this.spr_u2026_.charAt(this.spr_u2031_) <= '9') {
               a += (this.spr_u2026_.charAt(this.spr_u2031_++) - '0') * ax;
               ax /= 10.0;
               sprxcqx = this;
            }
         }
      }

      if (i < this.spr_u2031_ && this.spr_u2031_ < this.spr_u201D_ && this.spr_u2026_.charAt(this.spr_u2031_) == '%') {
         this.spr_u2031_++;
         return (float)((j + a) / 100.0);
      } else {
         return this.spr_u2031_ == i ? Float.NaN : (float)(j + a);
      }
   }

   public int spr_u222C__u2530_/* $VF was: spr∬┰ */() {
      return this.spr_u201D_ - this.spr_u2031_;
   }

   public float spr_u2516__u2530_/* $VF was: spr┖┰ */() {
      float a;
      if (Float.isNaN(a = this.spr_u224B__u2530_/* $VF was: spr≋┰ */(Float.NaN))) {
         throw new IllegalStateException(sprtxca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004w)1367w5e\"6$y(d#\u007f)w3si"));
      } else {
         return a;
      }
   }

   public String spr_u2510__u2530_/* $VF was: spr┐┰ */() {
      for (sprxcq sprxcq = this; sprxcq.spr_u2031_ < this.spr_u201D_ && this.spr_u2026_.charAt(this.spr_u2031_) <= ' '; this.spr_u2031_++) {
         sprxcq = this;
      }

      sprxcq sprxcqx = this;
      int a = this.spr_u2031_;

      while (
         sprxcqx.spr_u2031_ < this.spr_u201D_
            && (
               this.spr_u2026_.charAt(this.spr_u2031_) >= 'A' && this.spr_u2026_.charAt(this.spr_u2031_) <= 'Z'
                  || this.spr_u2026_.charAt(this.spr_u2031_) >= 'a' && this.spr_u2026_.charAt(this.spr_u2031_) <= 'z'
                  || this.spr_u2026_.charAt(this.spr_u2031_) >= '0' && this.spr_u2026_.charAt(this.spr_u2031_) <= '9'
                  || this.spr_u2026_.charAt(this.spr_u2031_) == '_'
            )
      ) {
         sprxcqx = this;
         this.spr_u2031_++;
      }

      return this.spr_u2026_.substring(a, a + (this.spr_u2031_ - a));
   }

   public String spr_u224C__u2530_/* $VF was: spr≌┰ */() {
      for (sprxcq sprxcq = this; sprxcq.spr_u2031_ < this.spr_u201D_ && this.spr_u2026_.charAt(this.spr_u2031_) <= ' '; this.spr_u2031_++) {
         sprxcq = this;
      }

      if (this.spr_u2031_ >= this.spr_u201D_) {
         return "";
      }

      if (this.spr_u2026_.charAt(this.spr_u2031_) != '\'' && this.spr_u2026_.charAt(this.spr_u2031_) != '"') {
         sprxcq sprxcqx = this;
         int j = this.spr_u2031_;

         while (
            sprxcqx.spr_u2031_ < this.spr_u201D_
               && (
                  this.spr_u2026_.charAt(this.spr_u2031_) >= 'A' && this.spr_u2026_.charAt(this.spr_u2031_) <= 'Z'
                     || this.spr_u2026_.charAt(this.spr_u2031_) >= 'a' && this.spr_u2026_.charAt(this.spr_u2031_) <= 'z'
                     || this.spr_u2026_.charAt(this.spr_u2031_) >= '0' && this.spr_u2026_.charAt(this.spr_u2031_) <= '9'
                     || this.spr_u2026_.charAt(this.spr_u2031_) == '_'
               )
         ) {
            sprxcqx = this;
            this.spr_u2031_++;
         }

         return this.spr_u2026_.substring(j, j + (this.spr_u2031_ - j));
      } else {
         sprxcq sprxcqxx = this;
         int a = this.spr_u2026_.charAt(this.spr_u2031_);
         this.spr_u2031_++;
         int i = this.spr_u2031_;

         for (boolean ax = false; sprxcqxx.spr_u2031_ < this.spr_u201D_ && (this.spr_u2026_.charAt(this.spr_u2031_) != a || ax); this.spr_u2031_++) {
            ax = !ax && this.spr_u2026_.charAt(this.spr_u2031_) == '\\';
            sprxcqxx = this;
         }

         return this.spr_u2026_.substring(i, i + (this.spr_u2031_ - i));
      }
   }

   public void spr_u2326__u2530_/* $VF was: spr⌦┰ */() {
      for (sprxcq sprxcq = this; sprxcq.spr_u2031_ < this.spr_u201D_ && this.spr_u2026_.charAt(this.spr_u2031_) <= ' '; this.spr_u2031_++) {
         sprxcq = this;
      }
   }

   public char spr_u2247__u2514_/* $VF was: spr≇└ */() {
      return this.spr_u2031_ < this.spr_u201D_ ? this.spr_u2026_.charAt(this.spr_u2031_) : '\uffff';
   }

   public sprxcq(String s) {
      this(s, 0, s != null ? s.length() : 0);
   }

   static {
      String[] astring = new String[31];
      boolean flag = true;
      astring[0] = "rgb";
      astring[1] = "fill";
      astring[2] = "fillback";
      astring[3] = "line";
      astring[4] = "lineback";
      astring[5] = "lineorfill";
      astring[6] = "fillthenline";
      astring[7] = "black";
      astring[8] = "silver";
      astring[9] = "gray";
      astring[10] = "white";
      astring[11] = "maroon";
      astring[12] = "red";
      astring[13] = "purple";
      astring[14] = "fuchsia";
      astring[15] = "green";
      astring[16] = "lime";
      astring[17] = "olive";
      astring[18] = "yellow";
      astring[19] = "navy";
      astring[20] = "blue";
      astring[21] = "teal";
      astring[22] = "aqua";
      astring[23] = "pt";
      astring[24] = "";
      astring[25] = sprabz.spr_u2156__u201C_/* $VF was: spr⅖“ */("mM");
      astring[26] = "in";
      astring[27] = "cm";
      astring[28] = "mm";
      astring[29] = sprtxca.spr_u2156__u201C_/* $VF was: spr⅖“ */("s*");
      astring[30] = sprabz.spr_u2156__u201C_/* $VF was: spr⅖“ */("mV");
      spr_u2020_ = new sprusca(astring);
   }

   public sprxcq(String s, int i, int j) {
      this.spr_u2026_ = s;
      this.spr_u203C_ = i;
      this.spr_u201D_ = i + j;
      this.spr_u2031_ = i;
   }

   private /* synthetic */ String[] spr_u2511__u2530_() {
        sprxcq sprxcq2 = this;
        while (sprxcq2.spr_u2031_ < this.spr_u201D_) {
            sprxcq sprxcq3 = this;
            if (sprxcq3.spr_u2026_.charAt(sprxcq3.spr_u2031_) > ' ') break;
            sprxcq sprxcq4 = this;
            sprxcq2 = sprxcq4;
            ++sprxcq4.spr_u2031_;
        }
        sprxcq sprxcq5 = this;
        if (sprxcq5.spr_u2031_ < sprxcq5.spr_u201D_) {
            sprxcq sprxcq6 = this;
            if (sprxcq6.spr_u2026_.charAt(sprxcq6.spr_u2031_) == '(') {
                sprwvn a = new sprwvn();
                sprxcq sprxcq7 = this;
                while (sprxcq7.spr_u2031_ < this.spr_u201D_) {
                    int a2;
                    sprxcq sprxcq8 = this;
                    if (sprxcq8.spr_u2026_.charAt(sprxcq8.spr_u2031_) == ')') break;
                    sprxcq sprxcq9 = this;
                    sprxcq sprxcq10 = sprxcq9;
                    ++sprxcq9.spr_u2031_;
                    while (sprxcq10.spr_u2031_ < this.spr_u201D_) {
                        sprxcq sprxcq11 = this;
                        if (sprxcq11.spr_u2026_.charAt(sprxcq11.spr_u2031_) > ' ') break;
                        sprxcq sprxcq12 = this;
                        sprxcq10 = sprxcq12;
                        ++sprxcq12.spr_u2031_;
                    }
                    sprxcq sprxcq13 = this;
                    sprxcq sprxcq14 = sprxcq13;
                    int a3 = sprxcq13.spr_u2031_;
                    while (sprxcq14.spr_u2031_ < this.spr_u201D_) {
                        sprxcq sprxcq15 = this;
                        if (sprxcq15.spr_u2026_.charAt(sprxcq15.spr_u2031_) == ',') break;
                        sprxcq sprxcq16 = this;
                        if (sprxcq16.spr_u2026_.charAt(sprxcq16.spr_u2031_) == ')') break;
                        sprxcq sprxcq17 = this;
                        sprxcq14 = sprxcq17;
                        ++sprxcq17.spr_u2031_;
                    }
                    int n = a3;
                    for (a2 = this.spr_u2031_; n < a2 && this.spr_u2026_.charAt(a2 - 1) < '0'; --a2) {
                        n = a3;
                    }
                    int n2 = a3;
                    sprovja.spr_u2122__u2446__uFEFF__u2014_((sprwvn)a, (Object)this.spr_u2026_.substring(n2, n2 + (a2 - n2)));
                    sprxcq7 = this;
                }
                return (String[])sprovja.spr_u2509__u2444__uFEFF__u2014_((ArrayList)((ArrayList)sprwvn.spr_u233C__u2510_((sprwvn)a)), String.class);
            }
        }
        return null;
    }

   private int[] spr_u2553__u2530_() {
      com.spire.presentation.packages.sprxcq recoveredValue0 = (com.spire.presentation.packages.sprxcq)(this);
      looprecoveredValue1: while (true) {
         int recoveredValue2 = ((com.spire.presentation.packages.sprxcq)(recoveredValue0)).spr_u2031_;
         int recoveredValue3 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u201D_;
         if (recoveredValue2 >= recoveredValue3) {
            int recoveredValue4 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2031_;
            int recoveredValue5 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u201D_;
            if (recoveredValue4 >= recoveredValue5) {
               return (int[])(null);
            } else {
               java.lang.String recoveredValue6 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2026_;
               int recoveredValue7 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2031_;
               char recoveredValue8 = ((java.lang.String)(recoveredValue6)).charAt((int)(recoveredValue7));
               if (recoveredValue8 != 91) {
                  return (int[])(null);
               } else {
                  com.spire.presentation.packages.sprwvn recoveredValue10 = new com.spire.presentation.packages.sprwvn();
                  com.spire.presentation.packages.sprwvn recoveredValue11 = recoveredValue10;
                  com.spire.presentation.packages.sprxcq recoveredValue12 = (com.spire.presentation.packages.sprxcq)(this);
                  looprecoveredValue13: while (true) {
                     int recoveredValue14 = ((com.spire.presentation.packages.sprxcq)(recoveredValue12)).spr_u2031_;
                     int recoveredValue15 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u201D_;
                     if (recoveredValue14 >= recoveredValue15) {
                        com.spire.presentation.packages.sprsgq recoveredValue16 = com.spire.presentation.packages.sprsgq.spr_u232C__u2527_();
                        java.util.List recoveredValue17 = com.spire.presentation.packages.sprwvn.spr_u233C__u2510_((com.spire.presentation.packages.sprwvn)(recoveredValue11));
                        java.util.ArrayList recoveredValue18 = (java.util.ArrayList)((java.lang.Object)(recoveredValue17));
                        java.lang.Class recoveredValue19 = java.lang.Integer.TYPE;
                        java.lang.Object[] recoveredValue20 = com.spire.presentation.packages.sprovja.spr_u2509__u2444__uFEFF__u2014_((java.util.ArrayList)(recoveredValue18), (java.lang.Class)(recoveredValue19));
                        int[] recoveredValue21 = ((com.spire.presentation.packages.sprsgq)(recoveredValue16)).spr_u2542__u2530_((java.lang.Object[])(recoveredValue20));
                        return (int[])(recoveredValue21);
                     } else {
                        java.lang.String recoveredValue22 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2026_;
                        int recoveredValue23 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2031_;
                        char recoveredValue24 = ((java.lang.String)(recoveredValue22)).charAt((int)(recoveredValue23));
                        if (recoveredValue24 == 93) {
                           com.spire.presentation.packages.sprsgq recoveredValue25 = com.spire.presentation.packages.sprsgq.spr_u232C__u2527_();
                           java.util.List recoveredValue26 = com.spire.presentation.packages.sprwvn.spr_u233C__u2510_((com.spire.presentation.packages.sprwvn)(recoveredValue11));
                           java.util.ArrayList recoveredValue27 = (java.util.ArrayList)((java.lang.Object)(recoveredValue26));
                           java.lang.Class recoveredValue28 = java.lang.Integer.TYPE;
                           java.lang.Object[] recoveredValue29 = com.spire.presentation.packages.sprovja.spr_u2509__u2444__uFEFF__u2014_((java.util.ArrayList)(recoveredValue27), (java.lang.Class)(recoveredValue28));
                           int[] recoveredValue30 = ((com.spire.presentation.packages.sprsgq)(recoveredValue25)).spr_u2542__u2530_((java.lang.Object[])(recoveredValue29));
                           return (int[])(recoveredValue30);
                        } else {
                           int recoveredValue31 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2031_;
                           int recoveredValue32 = (recoveredValue31 + 1);
                           ((com.spire.presentation.packages.sprxcq)(this)).spr_u2031_ = recoveredValue32;
                           com.spire.presentation.packages.sprxcq recoveredValue33 = (com.spire.presentation.packages.sprxcq)(this);
                           looprecoveredValue34: while (true) {
                              int recoveredValue35 = ((com.spire.presentation.packages.sprxcq)(recoveredValue33)).spr_u2031_;
                              int recoveredValue36 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u201D_;
                              if (recoveredValue35 >= recoveredValue36) {
                                 int recoveredValue37 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2031_;
                                 int recoveredValue38 = recoveredValue37;
                                 com.spire.presentation.packages.sprxcq recoveredValue39 = (com.spire.presentation.packages.sprxcq)(this);
                                 looprecoveredValue40: while (true) {
                                    int recoveredValue41 = ((com.spire.presentation.packages.sprxcq)(recoveredValue39)).spr_u2031_;
                                    int recoveredValue42 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u201D_;
                                    if (recoveredValue41 >= recoveredValue42) {
                                       int recoveredValue43 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2031_;
                                       int recoveredValue44 = recoveredValue43;
                                       int recoveredValue45 = (int)(recoveredValue44);
                                       int recoveredValue46 = (int)(recoveredValue38);
                                       looprecoveredValue47: while (true) {
                                          if (recoveredValue46 >= recoveredValue45) {
                                             java.lang.String recoveredValue48 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2026_;
                                             int recoveredValue49 = (recoveredValue45 - recoveredValue38);
                                             int recoveredValue50 = (recoveredValue38 + recoveredValue49);
                                             java.lang.String recoveredValue51 = ((java.lang.String)(recoveredValue48)).substring((int)(recoveredValue38), (int)(recoveredValue50));
                                             int recoveredValue52 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue51));
                                             java.lang.Integer recoveredValue53 = java.lang.Integer.valueOf((int)(recoveredValue52));
                                             int recoveredValue54 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue11), (java.lang.Object)(recoveredValue53));
                                             com.spire.presentation.packages.sprxcq recoveredValue55 = (com.spire.presentation.packages.sprxcq)(this);
                                             recoveredValue12 = recoveredValue55;
                                             continue looprecoveredValue13;
                                          } else {
                                             java.lang.String recoveredValue56 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2026_;
                                             int recoveredValue57 = (recoveredValue45 - 1);
                                             char recoveredValue58 = ((java.lang.String)(recoveredValue56)).charAt((int)(recoveredValue57));
                                             if (recoveredValue58 > 48) {
                                                java.lang.String recoveredValue59 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2026_;
                                                int recoveredValue60 = (recoveredValue45 - recoveredValue38);
                                                int recoveredValue61 = (recoveredValue38 + recoveredValue60);
                                                java.lang.String recoveredValue62 = ((java.lang.String)(recoveredValue59)).substring((int)(recoveredValue38), (int)(recoveredValue61));
                                                int recoveredValue63 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue62));
                                                java.lang.Integer recoveredValue64 = java.lang.Integer.valueOf((int)(recoveredValue63));
                                                int recoveredValue65 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue11), (java.lang.Object)(recoveredValue64));
                                                com.spire.presentation.packages.sprxcq recoveredValue66 = (com.spire.presentation.packages.sprxcq)(this);
                                                recoveredValue12 = recoveredValue66;
                                                continue looprecoveredValue13;
                                             } else {
                                                int recoveredValue67 = recoveredValue45 + (-1);
                                                int recoveredValue68 = (int)(recoveredValue67);
                                                int recoveredValue69 = (int)(recoveredValue38);
                                                recoveredValue45 = recoveredValue68;
                                                recoveredValue46 = recoveredValue69;
                                                continue looprecoveredValue47;
                                             }
                                          }
                                       }
                                    } else {
                                       java.lang.String recoveredValue70 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2026_;
                                       int recoveredValue71 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2031_;
                                       char recoveredValue72 = ((java.lang.String)(recoveredValue70)).charAt((int)(recoveredValue71));
                                       if (recoveredValue72 == 44) {
                                          int recoveredValue73 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2031_;
                                          int recoveredValue74 = recoveredValue73;
                                          int recoveredValue75 = (int)(recoveredValue74);
                                          int recoveredValue76 = (int)(recoveredValue38);
                                          looprecoveredValue77: while (true) {
                                             if (recoveredValue76 >= recoveredValue75) {
                                                java.lang.String recoveredValue78 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2026_;
                                                int recoveredValue79 = (recoveredValue75 - recoveredValue38);
                                                int recoveredValue80 = (recoveredValue38 + recoveredValue79);
                                                java.lang.String recoveredValue81 = ((java.lang.String)(recoveredValue78)).substring((int)(recoveredValue38), (int)(recoveredValue80));
                                                int recoveredValue82 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue81));
                                                java.lang.Integer recoveredValue83 = java.lang.Integer.valueOf((int)(recoveredValue82));
                                                int recoveredValue84 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue11), (java.lang.Object)(recoveredValue83));
                                                com.spire.presentation.packages.sprxcq recoveredValue85 = (com.spire.presentation.packages.sprxcq)(this);
                                                recoveredValue12 = recoveredValue85;
                                                continue looprecoveredValue13;
                                             } else {
                                                java.lang.String recoveredValue86 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2026_;
                                                int recoveredValue87 = (recoveredValue75 - 1);
                                                char recoveredValue88 = ((java.lang.String)(recoveredValue86)).charAt((int)(recoveredValue87));
                                                if (recoveredValue88 > 48) {
                                                   java.lang.String recoveredValue89 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2026_;
                                                   int recoveredValue90 = (recoveredValue75 - recoveredValue38);
                                                   int recoveredValue91 = (recoveredValue38 + recoveredValue90);
                                                   java.lang.String recoveredValue92 = ((java.lang.String)(recoveredValue89)).substring((int)(recoveredValue38), (int)(recoveredValue91));
                                                   int recoveredValue93 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue92));
                                                   java.lang.Integer recoveredValue94 = java.lang.Integer.valueOf((int)(recoveredValue93));
                                                   int recoveredValue95 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue11), (java.lang.Object)(recoveredValue94));
                                                   com.spire.presentation.packages.sprxcq recoveredValue96 = (com.spire.presentation.packages.sprxcq)(this);
                                                   recoveredValue12 = recoveredValue96;
                                                   continue looprecoveredValue13;
                                                } else {
                                                   int recoveredValue97 = recoveredValue75 + (-1);
                                                   int recoveredValue98 = (int)(recoveredValue97);
                                                   int recoveredValue99 = (int)(recoveredValue38);
                                                   recoveredValue75 = recoveredValue98;
                                                   recoveredValue76 = recoveredValue99;
                                                   continue looprecoveredValue77;
                                                }
                                             }
                                          }
                                       } else {
                                          java.lang.String recoveredValue100 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2026_;
                                          int recoveredValue101 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2031_;
                                          char recoveredValue102 = ((java.lang.String)(recoveredValue100)).charAt((int)(recoveredValue101));
                                          if (recoveredValue102 == 93) {
                                             int recoveredValue103 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2031_;
                                             int recoveredValue104 = recoveredValue103;
                                             int recoveredValue105 = (int)(recoveredValue104);
                                             int recoveredValue106 = (int)(recoveredValue38);
                                             looprecoveredValue107: while (true) {
                                                if (recoveredValue106 >= recoveredValue105) {
                                                   java.lang.String recoveredValue108 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2026_;
                                                   int recoveredValue109 = (recoveredValue105 - recoveredValue38);
                                                   int recoveredValue110 = (recoveredValue38 + recoveredValue109);
                                                   java.lang.String recoveredValue111 = ((java.lang.String)(recoveredValue108)).substring((int)(recoveredValue38), (int)(recoveredValue110));
                                                   int recoveredValue112 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue111));
                                                   java.lang.Integer recoveredValue113 = java.lang.Integer.valueOf((int)(recoveredValue112));
                                                   int recoveredValue114 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue11), (java.lang.Object)(recoveredValue113));
                                                   com.spire.presentation.packages.sprxcq recoveredValue115 = (com.spire.presentation.packages.sprxcq)(this);
                                                   recoveredValue12 = recoveredValue115;
                                                   continue looprecoveredValue13;
                                                } else {
                                                   java.lang.String recoveredValue116 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2026_;
                                                   int recoveredValue117 = (recoveredValue105 - 1);
                                                   char recoveredValue118 = ((java.lang.String)(recoveredValue116)).charAt((int)(recoveredValue117));
                                                   if (recoveredValue118 > 48) {
                                                      java.lang.String recoveredValue119 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2026_;
                                                      int recoveredValue120 = (recoveredValue105 - recoveredValue38);
                                                      int recoveredValue121 = (recoveredValue38 + recoveredValue120);
                                                      java.lang.String recoveredValue122 = ((java.lang.String)(recoveredValue119)).substring((int)(recoveredValue38), (int)(recoveredValue121));
                                                      int recoveredValue123 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue122));
                                                      java.lang.Integer recoveredValue124 = java.lang.Integer.valueOf((int)(recoveredValue123));
                                                      int recoveredValue125 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue11), (java.lang.Object)(recoveredValue124));
                                                      com.spire.presentation.packages.sprxcq recoveredValue126 = (com.spire.presentation.packages.sprxcq)(this);
                                                      recoveredValue12 = recoveredValue126;
                                                      continue looprecoveredValue13;
                                                   } else {
                                                      int recoveredValue127 = recoveredValue105 + (-1);
                                                      int recoveredValue128 = (int)(recoveredValue127);
                                                      int recoveredValue129 = (int)(recoveredValue38);
                                                      recoveredValue105 = recoveredValue128;
                                                      recoveredValue106 = recoveredValue129;
                                                      continue looprecoveredValue107;
                                                   }
                                                }
                                             }
                                          } else {
                                             int recoveredValue130 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2031_;
                                             int recoveredValue131 = (recoveredValue130 + 1);
                                             ((com.spire.presentation.packages.sprxcq)(this)).spr_u2031_ = recoveredValue131;
                                             com.spire.presentation.packages.sprxcq recoveredValue132 = (com.spire.presentation.packages.sprxcq)(this);
                                             recoveredValue39 = recoveredValue132;
                                             continue looprecoveredValue40;
                                          }
                                       }
                                    }
                                 }
                              } else {
                                 java.lang.String recoveredValue133 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2026_;
                                 int recoveredValue134 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2031_;
                                 char recoveredValue135 = ((java.lang.String)(recoveredValue133)).charAt((int)(recoveredValue134));
                                 if (recoveredValue135 > 32) {
                                    int recoveredValue136 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2031_;
                                    int recoveredValue137 = recoveredValue136;
                                    com.spire.presentation.packages.sprxcq recoveredValue138 = (com.spire.presentation.packages.sprxcq)(this);
                                    looprecoveredValue139: while (true) {
                                       int recoveredValue140 = ((com.spire.presentation.packages.sprxcq)(recoveredValue138)).spr_u2031_;
                                       int recoveredValue141 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u201D_;
                                       if (recoveredValue140 >= recoveredValue141) {
                                          int recoveredValue142 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2031_;
                                          int recoveredValue143 = recoveredValue142;
                                          int recoveredValue144 = (int)(recoveredValue143);
                                          int recoveredValue145 = (int)(recoveredValue137);
                                          looprecoveredValue146: while (true) {
                                             if (recoveredValue145 >= recoveredValue144) {
                                                java.lang.String recoveredValue147 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2026_;
                                                int recoveredValue148 = (recoveredValue144 - recoveredValue137);
                                                int recoveredValue149 = (recoveredValue137 + recoveredValue148);
                                                java.lang.String recoveredValue150 = ((java.lang.String)(recoveredValue147)).substring((int)(recoveredValue137), (int)(recoveredValue149));
                                                int recoveredValue151 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue150));
                                                java.lang.Integer recoveredValue152 = java.lang.Integer.valueOf((int)(recoveredValue151));
                                                int recoveredValue153 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue11), (java.lang.Object)(recoveredValue152));
                                                com.spire.presentation.packages.sprxcq recoveredValue154 = (com.spire.presentation.packages.sprxcq)(this);
                                                recoveredValue12 = recoveredValue154;
                                                continue looprecoveredValue13;
                                             } else {
                                                java.lang.String recoveredValue155 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2026_;
                                                int recoveredValue156 = (recoveredValue144 - 1);
                                                char recoveredValue157 = ((java.lang.String)(recoveredValue155)).charAt((int)(recoveredValue156));
                                                if (recoveredValue157 > 48) {
                                                   java.lang.String recoveredValue158 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2026_;
                                                   int recoveredValue159 = (recoveredValue144 - recoveredValue137);
                                                   int recoveredValue160 = (recoveredValue137 + recoveredValue159);
                                                   java.lang.String recoveredValue161 = ((java.lang.String)(recoveredValue158)).substring((int)(recoveredValue137), (int)(recoveredValue160));
                                                   int recoveredValue162 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue161));
                                                   java.lang.Integer recoveredValue163 = java.lang.Integer.valueOf((int)(recoveredValue162));
                                                   int recoveredValue164 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue11), (java.lang.Object)(recoveredValue163));
                                                   com.spire.presentation.packages.sprxcq recoveredValue165 = (com.spire.presentation.packages.sprxcq)(this);
                                                   recoveredValue12 = recoveredValue165;
                                                   continue looprecoveredValue13;
                                                } else {
                                                   int recoveredValue166 = recoveredValue144 + (-1);
                                                   int recoveredValue167 = (int)(recoveredValue166);
                                                   int recoveredValue168 = (int)(recoveredValue137);
                                                   recoveredValue144 = recoveredValue167;
                                                   recoveredValue145 = recoveredValue168;
                                                   continue looprecoveredValue146;
                                                }
                                             }
                                          }
                                       } else {
                                          java.lang.String recoveredValue169 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2026_;
                                          int recoveredValue170 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2031_;
                                          char recoveredValue171 = ((java.lang.String)(recoveredValue169)).charAt((int)(recoveredValue170));
                                          if (recoveredValue171 == 44) {
                                             int recoveredValue172 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2031_;
                                             int recoveredValue173 = recoveredValue172;
                                             int recoveredValue174 = (int)(recoveredValue173);
                                             int recoveredValue175 = (int)(recoveredValue137);
                                             looprecoveredValue176: while (true) {
                                                if (recoveredValue175 >= recoveredValue174) {
                                                   java.lang.String recoveredValue177 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2026_;
                                                   int recoveredValue178 = (recoveredValue174 - recoveredValue137);
                                                   int recoveredValue179 = (recoveredValue137 + recoveredValue178);
                                                   java.lang.String recoveredValue180 = ((java.lang.String)(recoveredValue177)).substring((int)(recoveredValue137), (int)(recoveredValue179));
                                                   int recoveredValue181 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue180));
                                                   java.lang.Integer recoveredValue182 = java.lang.Integer.valueOf((int)(recoveredValue181));
                                                   int recoveredValue183 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue11), (java.lang.Object)(recoveredValue182));
                                                   com.spire.presentation.packages.sprxcq recoveredValue184 = (com.spire.presentation.packages.sprxcq)(this);
                                                   recoveredValue12 = recoveredValue184;
                                                   continue looprecoveredValue13;
                                                } else {
                                                   java.lang.String recoveredValue185 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2026_;
                                                   int recoveredValue186 = (recoveredValue174 - 1);
                                                   char recoveredValue187 = ((java.lang.String)(recoveredValue185)).charAt((int)(recoveredValue186));
                                                   if (recoveredValue187 > 48) {
                                                      java.lang.String recoveredValue188 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2026_;
                                                      int recoveredValue189 = (recoveredValue174 - recoveredValue137);
                                                      int recoveredValue190 = (recoveredValue137 + recoveredValue189);
                                                      java.lang.String recoveredValue191 = ((java.lang.String)(recoveredValue188)).substring((int)(recoveredValue137), (int)(recoveredValue190));
                                                      int recoveredValue192 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue191));
                                                      java.lang.Integer recoveredValue193 = java.lang.Integer.valueOf((int)(recoveredValue192));
                                                      int recoveredValue194 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue11), (java.lang.Object)(recoveredValue193));
                                                      com.spire.presentation.packages.sprxcq recoveredValue195 = (com.spire.presentation.packages.sprxcq)(this);
                                                      recoveredValue12 = recoveredValue195;
                                                      continue looprecoveredValue13;
                                                   } else {
                                                      int recoveredValue196 = recoveredValue174 + (-1);
                                                      int recoveredValue197 = (int)(recoveredValue196);
                                                      int recoveredValue198 = (int)(recoveredValue137);
                                                      recoveredValue174 = recoveredValue197;
                                                      recoveredValue175 = recoveredValue198;
                                                      continue looprecoveredValue176;
                                                   }
                                                }
                                             }
                                          } else {
                                             java.lang.String recoveredValue199 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2026_;
                                             int recoveredValue200 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2031_;
                                             char recoveredValue201 = ((java.lang.String)(recoveredValue199)).charAt((int)(recoveredValue200));
                                             if (recoveredValue201 == 93) {
                                                int recoveredValue202 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2031_;
                                                int recoveredValue203 = recoveredValue202;
                                                int recoveredValue204 = (int)(recoveredValue203);
                                                int recoveredValue205 = (int)(recoveredValue137);
                                                looprecoveredValue206: while (true) {
                                                   if (recoveredValue205 >= recoveredValue204) {
                                                      java.lang.String recoveredValue207 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2026_;
                                                      int recoveredValue208 = (recoveredValue204 - recoveredValue137);
                                                      int recoveredValue209 = (recoveredValue137 + recoveredValue208);
                                                      java.lang.String recoveredValue210 = ((java.lang.String)(recoveredValue207)).substring((int)(recoveredValue137), (int)(recoveredValue209));
                                                      int recoveredValue211 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue210));
                                                      java.lang.Integer recoveredValue212 = java.lang.Integer.valueOf((int)(recoveredValue211));
                                                      int recoveredValue213 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue11), (java.lang.Object)(recoveredValue212));
                                                      com.spire.presentation.packages.sprxcq recoveredValue214 = (com.spire.presentation.packages.sprxcq)(this);
                                                      recoveredValue12 = recoveredValue214;
                                                      continue looprecoveredValue13;
                                                   } else {
                                                      java.lang.String recoveredValue215 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2026_;
                                                      int recoveredValue216 = (recoveredValue204 - 1);
                                                      char recoveredValue217 = ((java.lang.String)(recoveredValue215)).charAt((int)(recoveredValue216));
                                                      if (recoveredValue217 > 48) {
                                                         java.lang.String recoveredValue218 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2026_;
                                                         int recoveredValue219 = (recoveredValue204 - recoveredValue137);
                                                         int recoveredValue220 = (recoveredValue137 + recoveredValue219);
                                                         java.lang.String recoveredValue221 = ((java.lang.String)(recoveredValue218)).substring((int)(recoveredValue137), (int)(recoveredValue220));
                                                         int recoveredValue222 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue221));
                                                         java.lang.Integer recoveredValue223 = java.lang.Integer.valueOf((int)(recoveredValue222));
                                                         int recoveredValue224 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue11), (java.lang.Object)(recoveredValue223));
                                                         com.spire.presentation.packages.sprxcq recoveredValue225 = (com.spire.presentation.packages.sprxcq)(this);
                                                         recoveredValue12 = recoveredValue225;
                                                         continue looprecoveredValue13;
                                                      } else {
                                                         int recoveredValue226 = recoveredValue204 + (-1);
                                                         int recoveredValue227 = (int)(recoveredValue226);
                                                         int recoveredValue228 = (int)(recoveredValue137);
                                                         recoveredValue204 = recoveredValue227;
                                                         recoveredValue205 = recoveredValue228;
                                                         continue looprecoveredValue206;
                                                      }
                                                   }
                                                }
                                             } else {
                                                int recoveredValue229 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2031_;
                                                int recoveredValue230 = (recoveredValue229 + 1);
                                                ((com.spire.presentation.packages.sprxcq)(this)).spr_u2031_ = recoveredValue230;
                                                com.spire.presentation.packages.sprxcq recoveredValue231 = (com.spire.presentation.packages.sprxcq)(this);
                                                recoveredValue138 = recoveredValue231;
                                                continue looprecoveredValue139;
                                             }
                                          }
                                       }
                                    }
                                 } else {
                                    int recoveredValue232 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2031_;
                                    int recoveredValue233 = (recoveredValue232 + 1);
                                    ((com.spire.presentation.packages.sprxcq)(this)).spr_u2031_ = recoveredValue233;
                                    com.spire.presentation.packages.sprxcq recoveredValue234 = (com.spire.presentation.packages.sprxcq)(this);
                                    recoveredValue33 = recoveredValue234;
                                    continue looprecoveredValue34;
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         } else {
            java.lang.String recoveredValue235 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2026_;
            int recoveredValue236 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2031_;
            char recoveredValue237 = ((java.lang.String)(recoveredValue235)).charAt((int)(recoveredValue236));
            if (recoveredValue237 > 32) {
               int recoveredValue238 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2031_;
               int recoveredValue239 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u201D_;
               if (recoveredValue238 >= recoveredValue239) {
                  return (int[])(null);
               } else {
                  java.lang.String recoveredValue240 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2026_;
                  int recoveredValue241 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2031_;
                  char recoveredValue242 = ((java.lang.String)(recoveredValue240)).charAt((int)(recoveredValue241));
                  if (recoveredValue242 != 91) {
                     return (int[])(null);
                  } else {
                     com.spire.presentation.packages.sprwvn recoveredValue244 = new com.spire.presentation.packages.sprwvn();
                     com.spire.presentation.packages.sprwvn recoveredValue245 = recoveredValue244;
                     com.spire.presentation.packages.sprxcq recoveredValue246 = (com.spire.presentation.packages.sprxcq)(this);
                     looprecoveredValue247: while (true) {
                        int recoveredValue248 = ((com.spire.presentation.packages.sprxcq)(recoveredValue246)).spr_u2031_;
                        int recoveredValue249 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u201D_;
                        if (recoveredValue248 >= recoveredValue249) {
                           com.spire.presentation.packages.sprsgq recoveredValue250 = com.spire.presentation.packages.sprsgq.spr_u232C__u2527_();
                           java.util.List recoveredValue251 = com.spire.presentation.packages.sprwvn.spr_u233C__u2510_((com.spire.presentation.packages.sprwvn)(recoveredValue245));
                           java.util.ArrayList recoveredValue252 = (java.util.ArrayList)((java.lang.Object)(recoveredValue251));
                           java.lang.Class recoveredValue253 = java.lang.Integer.TYPE;
                           java.lang.Object[] recoveredValue254 = com.spire.presentation.packages.sprovja.spr_u2509__u2444__uFEFF__u2014_((java.util.ArrayList)(recoveredValue252), (java.lang.Class)(recoveredValue253));
                           int[] recoveredValue255 = ((com.spire.presentation.packages.sprsgq)(recoveredValue250)).spr_u2542__u2530_((java.lang.Object[])(recoveredValue254));
                           return (int[])(recoveredValue255);
                        } else {
                           java.lang.String recoveredValue256 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2026_;
                           int recoveredValue257 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2031_;
                           char recoveredValue258 = ((java.lang.String)(recoveredValue256)).charAt((int)(recoveredValue257));
                           if (recoveredValue258 == 93) {
                              com.spire.presentation.packages.sprsgq recoveredValue259 = com.spire.presentation.packages.sprsgq.spr_u232C__u2527_();
                              java.util.List recoveredValue260 = com.spire.presentation.packages.sprwvn.spr_u233C__u2510_((com.spire.presentation.packages.sprwvn)(recoveredValue245));
                              java.util.ArrayList recoveredValue261 = (java.util.ArrayList)((java.lang.Object)(recoveredValue260));
                              java.lang.Class recoveredValue262 = java.lang.Integer.TYPE;
                              java.lang.Object[] recoveredValue263 = com.spire.presentation.packages.sprovja.spr_u2509__u2444__uFEFF__u2014_((java.util.ArrayList)(recoveredValue261), (java.lang.Class)(recoveredValue262));
                              int[] recoveredValue264 = ((com.spire.presentation.packages.sprsgq)(recoveredValue259)).spr_u2542__u2530_((java.lang.Object[])(recoveredValue263));
                              return (int[])(recoveredValue264);
                           } else {
                              int recoveredValue265 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2031_;
                              int recoveredValue266 = (recoveredValue265 + 1);
                              ((com.spire.presentation.packages.sprxcq)(this)).spr_u2031_ = recoveredValue266;
                              com.spire.presentation.packages.sprxcq recoveredValue267 = (com.spire.presentation.packages.sprxcq)(this);
                              looprecoveredValue268: while (true) {
                                 int recoveredValue269 = ((com.spire.presentation.packages.sprxcq)(recoveredValue267)).spr_u2031_;
                                 int recoveredValue270 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u201D_;
                                 if (recoveredValue269 >= recoveredValue270) {
                                    int recoveredValue271 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2031_;
                                    int recoveredValue272 = recoveredValue271;
                                    com.spire.presentation.packages.sprxcq recoveredValue273 = (com.spire.presentation.packages.sprxcq)(this);
                                    looprecoveredValue274: while (true) {
                                       int recoveredValue275 = ((com.spire.presentation.packages.sprxcq)(recoveredValue273)).spr_u2031_;
                                       int recoveredValue276 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u201D_;
                                       if (recoveredValue275 >= recoveredValue276) {
                                          int recoveredValue277 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2031_;
                                          int recoveredValue278 = recoveredValue277;
                                          int recoveredValue279 = (int)(recoveredValue278);
                                          int recoveredValue280 = (int)(recoveredValue272);
                                          looprecoveredValue281: while (true) {
                                             if (recoveredValue280 >= recoveredValue279) {
                                                java.lang.String recoveredValue282 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2026_;
                                                int recoveredValue283 = (recoveredValue279 - recoveredValue272);
                                                int recoveredValue284 = (recoveredValue272 + recoveredValue283);
                                                java.lang.String recoveredValue285 = ((java.lang.String)(recoveredValue282)).substring((int)(recoveredValue272), (int)(recoveredValue284));
                                                int recoveredValue286 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue285));
                                                java.lang.Integer recoveredValue287 = java.lang.Integer.valueOf((int)(recoveredValue286));
                                                int recoveredValue288 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue245), (java.lang.Object)(recoveredValue287));
                                                com.spire.presentation.packages.sprxcq recoveredValue289 = (com.spire.presentation.packages.sprxcq)(this);
                                                recoveredValue246 = recoveredValue289;
                                                continue looprecoveredValue247;
                                             } else {
                                                java.lang.String recoveredValue290 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2026_;
                                                int recoveredValue291 = (recoveredValue279 - 1);
                                                char recoveredValue292 = ((java.lang.String)(recoveredValue290)).charAt((int)(recoveredValue291));
                                                if (recoveredValue292 > 48) {
                                                   java.lang.String recoveredValue293 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2026_;
                                                   int recoveredValue294 = (recoveredValue279 - recoveredValue272);
                                                   int recoveredValue295 = (recoveredValue272 + recoveredValue294);
                                                   java.lang.String recoveredValue296 = ((java.lang.String)(recoveredValue293)).substring((int)(recoveredValue272), (int)(recoveredValue295));
                                                   int recoveredValue297 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue296));
                                                   java.lang.Integer recoveredValue298 = java.lang.Integer.valueOf((int)(recoveredValue297));
                                                   int recoveredValue299 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue245), (java.lang.Object)(recoveredValue298));
                                                   com.spire.presentation.packages.sprxcq recoveredValue300 = (com.spire.presentation.packages.sprxcq)(this);
                                                   recoveredValue246 = recoveredValue300;
                                                   continue looprecoveredValue247;
                                                } else {
                                                   int recoveredValue301 = recoveredValue279 + (-1);
                                                   int recoveredValue302 = (int)(recoveredValue301);
                                                   int recoveredValue303 = (int)(recoveredValue272);
                                                   recoveredValue279 = recoveredValue302;
                                                   recoveredValue280 = recoveredValue303;
                                                   continue looprecoveredValue281;
                                                }
                                             }
                                          }
                                       } else {
                                          java.lang.String recoveredValue304 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2026_;
                                          int recoveredValue305 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2031_;
                                          char recoveredValue306 = ((java.lang.String)(recoveredValue304)).charAt((int)(recoveredValue305));
                                          if (recoveredValue306 == 44) {
                                             int recoveredValue307 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2031_;
                                             int recoveredValue308 = recoveredValue307;
                                             int recoveredValue309 = (int)(recoveredValue308);
                                             int recoveredValue310 = (int)(recoveredValue272);
                                             looprecoveredValue311: while (true) {
                                                if (recoveredValue310 >= recoveredValue309) {
                                                   java.lang.String recoveredValue312 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2026_;
                                                   int recoveredValue313 = (recoveredValue309 - recoveredValue272);
                                                   int recoveredValue314 = (recoveredValue272 + recoveredValue313);
                                                   java.lang.String recoveredValue315 = ((java.lang.String)(recoveredValue312)).substring((int)(recoveredValue272), (int)(recoveredValue314));
                                                   int recoveredValue316 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue315));
                                                   java.lang.Integer recoveredValue317 = java.lang.Integer.valueOf((int)(recoveredValue316));
                                                   int recoveredValue318 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue245), (java.lang.Object)(recoveredValue317));
                                                   com.spire.presentation.packages.sprxcq recoveredValue319 = (com.spire.presentation.packages.sprxcq)(this);
                                                   recoveredValue246 = recoveredValue319;
                                                   continue looprecoveredValue247;
                                                } else {
                                                   java.lang.String recoveredValue320 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2026_;
                                                   int recoveredValue321 = (recoveredValue309 - 1);
                                                   char recoveredValue322 = ((java.lang.String)(recoveredValue320)).charAt((int)(recoveredValue321));
                                                   if (recoveredValue322 > 48) {
                                                      java.lang.String recoveredValue323 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2026_;
                                                      int recoveredValue324 = (recoveredValue309 - recoveredValue272);
                                                      int recoveredValue325 = (recoveredValue272 + recoveredValue324);
                                                      java.lang.String recoveredValue326 = ((java.lang.String)(recoveredValue323)).substring((int)(recoveredValue272), (int)(recoveredValue325));
                                                      int recoveredValue327 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue326));
                                                      java.lang.Integer recoveredValue328 = java.lang.Integer.valueOf((int)(recoveredValue327));
                                                      int recoveredValue329 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue245), (java.lang.Object)(recoveredValue328));
                                                      com.spire.presentation.packages.sprxcq recoveredValue330 = (com.spire.presentation.packages.sprxcq)(this);
                                                      recoveredValue246 = recoveredValue330;
                                                      continue looprecoveredValue247;
                                                   } else {
                                                      int recoveredValue331 = recoveredValue309 + (-1);
                                                      int recoveredValue332 = (int)(recoveredValue331);
                                                      int recoveredValue333 = (int)(recoveredValue272);
                                                      recoveredValue309 = recoveredValue332;
                                                      recoveredValue310 = recoveredValue333;
                                                      continue looprecoveredValue311;
                                                   }
                                                }
                                             }
                                          } else {
                                             java.lang.String recoveredValue334 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2026_;
                                             int recoveredValue335 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2031_;
                                             char recoveredValue336 = ((java.lang.String)(recoveredValue334)).charAt((int)(recoveredValue335));
                                             if (recoveredValue336 == 93) {
                                                int recoveredValue337 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2031_;
                                                int recoveredValue338 = recoveredValue337;
                                                int recoveredValue339 = (int)(recoveredValue338);
                                                int recoveredValue340 = (int)(recoveredValue272);
                                                looprecoveredValue341: while (true) {
                                                   if (recoveredValue340 >= recoveredValue339) {
                                                      java.lang.String recoveredValue342 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2026_;
                                                      int recoveredValue343 = (recoveredValue339 - recoveredValue272);
                                                      int recoveredValue344 = (recoveredValue272 + recoveredValue343);
                                                      java.lang.String recoveredValue345 = ((java.lang.String)(recoveredValue342)).substring((int)(recoveredValue272), (int)(recoveredValue344));
                                                      int recoveredValue346 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue345));
                                                      java.lang.Integer recoveredValue347 = java.lang.Integer.valueOf((int)(recoveredValue346));
                                                      int recoveredValue348 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue245), (java.lang.Object)(recoveredValue347));
                                                      com.spire.presentation.packages.sprxcq recoveredValue349 = (com.spire.presentation.packages.sprxcq)(this);
                                                      recoveredValue246 = recoveredValue349;
                                                      continue looprecoveredValue247;
                                                   } else {
                                                      java.lang.String recoveredValue350 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2026_;
                                                      int recoveredValue351 = (recoveredValue339 - 1);
                                                      char recoveredValue352 = ((java.lang.String)(recoveredValue350)).charAt((int)(recoveredValue351));
                                                      if (recoveredValue352 > 48) {
                                                         java.lang.String recoveredValue353 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2026_;
                                                         int recoveredValue354 = (recoveredValue339 - recoveredValue272);
                                                         int recoveredValue355 = (recoveredValue272 + recoveredValue354);
                                                         java.lang.String recoveredValue356 = ((java.lang.String)(recoveredValue353)).substring((int)(recoveredValue272), (int)(recoveredValue355));
                                                         int recoveredValue357 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue356));
                                                         java.lang.Integer recoveredValue358 = java.lang.Integer.valueOf((int)(recoveredValue357));
                                                         int recoveredValue359 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue245), (java.lang.Object)(recoveredValue358));
                                                         com.spire.presentation.packages.sprxcq recoveredValue360 = (com.spire.presentation.packages.sprxcq)(this);
                                                         recoveredValue246 = recoveredValue360;
                                                         continue looprecoveredValue247;
                                                      } else {
                                                         int recoveredValue361 = recoveredValue339 + (-1);
                                                         int recoveredValue362 = (int)(recoveredValue361);
                                                         int recoveredValue363 = (int)(recoveredValue272);
                                                         recoveredValue339 = recoveredValue362;
                                                         recoveredValue340 = recoveredValue363;
                                                         continue looprecoveredValue341;
                                                      }
                                                   }
                                                }
                                             } else {
                                                int recoveredValue364 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2031_;
                                                int recoveredValue365 = (recoveredValue364 + 1);
                                                ((com.spire.presentation.packages.sprxcq)(this)).spr_u2031_ = recoveredValue365;
                                                com.spire.presentation.packages.sprxcq recoveredValue366 = (com.spire.presentation.packages.sprxcq)(this);
                                                recoveredValue273 = recoveredValue366;
                                                continue looprecoveredValue274;
                                             }
                                          }
                                       }
                                    }
                                 } else {
                                    java.lang.String recoveredValue367 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2026_;
                                    int recoveredValue368 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2031_;
                                    char recoveredValue369 = ((java.lang.String)(recoveredValue367)).charAt((int)(recoveredValue368));
                                    if (recoveredValue369 > 32) {
                                       int recoveredValue370 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2031_;
                                       int recoveredValue371 = recoveredValue370;
                                       com.spire.presentation.packages.sprxcq recoveredValue372 = (com.spire.presentation.packages.sprxcq)(this);
                                       looprecoveredValue373: while (true) {
                                          int recoveredValue374 = ((com.spire.presentation.packages.sprxcq)(recoveredValue372)).spr_u2031_;
                                          int recoveredValue375 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u201D_;
                                          if (recoveredValue374 >= recoveredValue375) {
                                             int recoveredValue376 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2031_;
                                             int recoveredValue377 = recoveredValue376;
                                             int recoveredValue378 = (int)(recoveredValue377);
                                             int recoveredValue379 = (int)(recoveredValue371);
                                             looprecoveredValue380: while (true) {
                                                if (recoveredValue379 >= recoveredValue378) {
                                                   java.lang.String recoveredValue381 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2026_;
                                                   int recoveredValue382 = (recoveredValue378 - recoveredValue371);
                                                   int recoveredValue383 = (recoveredValue371 + recoveredValue382);
                                                   java.lang.String recoveredValue384 = ((java.lang.String)(recoveredValue381)).substring((int)(recoveredValue371), (int)(recoveredValue383));
                                                   int recoveredValue385 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue384));
                                                   java.lang.Integer recoveredValue386 = java.lang.Integer.valueOf((int)(recoveredValue385));
                                                   int recoveredValue387 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue245), (java.lang.Object)(recoveredValue386));
                                                   com.spire.presentation.packages.sprxcq recoveredValue388 = (com.spire.presentation.packages.sprxcq)(this);
                                                   recoveredValue246 = recoveredValue388;
                                                   continue looprecoveredValue247;
                                                } else {
                                                   java.lang.String recoveredValue389 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2026_;
                                                   int recoveredValue390 = (recoveredValue378 - 1);
                                                   char recoveredValue391 = ((java.lang.String)(recoveredValue389)).charAt((int)(recoveredValue390));
                                                   if (recoveredValue391 > 48) {
                                                      java.lang.String recoveredValue392 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2026_;
                                                      int recoveredValue393 = (recoveredValue378 - recoveredValue371);
                                                      int recoveredValue394 = (recoveredValue371 + recoveredValue393);
                                                      java.lang.String recoveredValue395 = ((java.lang.String)(recoveredValue392)).substring((int)(recoveredValue371), (int)(recoveredValue394));
                                                      int recoveredValue396 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue395));
                                                      java.lang.Integer recoveredValue397 = java.lang.Integer.valueOf((int)(recoveredValue396));
                                                      int recoveredValue398 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue245), (java.lang.Object)(recoveredValue397));
                                                      com.spire.presentation.packages.sprxcq recoveredValue399 = (com.spire.presentation.packages.sprxcq)(this);
                                                      recoveredValue246 = recoveredValue399;
                                                      continue looprecoveredValue247;
                                                   } else {
                                                      int recoveredValue400 = recoveredValue378 + (-1);
                                                      int recoveredValue401 = (int)(recoveredValue400);
                                                      int recoveredValue402 = (int)(recoveredValue371);
                                                      recoveredValue378 = recoveredValue401;
                                                      recoveredValue379 = recoveredValue402;
                                                      continue looprecoveredValue380;
                                                   }
                                                }
                                             }
                                          } else {
                                             java.lang.String recoveredValue403 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2026_;
                                             int recoveredValue404 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2031_;
                                             char recoveredValue405 = ((java.lang.String)(recoveredValue403)).charAt((int)(recoveredValue404));
                                             if (recoveredValue405 == 44) {
                                                int recoveredValue406 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2031_;
                                                int recoveredValue407 = recoveredValue406;
                                                int recoveredValue408 = (int)(recoveredValue407);
                                                int recoveredValue409 = (int)(recoveredValue371);
                                                looprecoveredValue410: while (true) {
                                                   if (recoveredValue409 >= recoveredValue408) {
                                                      java.lang.String recoveredValue411 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2026_;
                                                      int recoveredValue412 = (recoveredValue408 - recoveredValue371);
                                                      int recoveredValue413 = (recoveredValue371 + recoveredValue412);
                                                      java.lang.String recoveredValue414 = ((java.lang.String)(recoveredValue411)).substring((int)(recoveredValue371), (int)(recoveredValue413));
                                                      int recoveredValue415 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue414));
                                                      java.lang.Integer recoveredValue416 = java.lang.Integer.valueOf((int)(recoveredValue415));
                                                      int recoveredValue417 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue245), (java.lang.Object)(recoveredValue416));
                                                      com.spire.presentation.packages.sprxcq recoveredValue418 = (com.spire.presentation.packages.sprxcq)(this);
                                                      recoveredValue246 = recoveredValue418;
                                                      continue looprecoveredValue247;
                                                   } else {
                                                      java.lang.String recoveredValue419 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2026_;
                                                      int recoveredValue420 = (recoveredValue408 - 1);
                                                      char recoveredValue421 = ((java.lang.String)(recoveredValue419)).charAt((int)(recoveredValue420));
                                                      if (recoveredValue421 > 48) {
                                                         java.lang.String recoveredValue422 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2026_;
                                                         int recoveredValue423 = (recoveredValue408 - recoveredValue371);
                                                         int recoveredValue424 = (recoveredValue371 + recoveredValue423);
                                                         java.lang.String recoveredValue425 = ((java.lang.String)(recoveredValue422)).substring((int)(recoveredValue371), (int)(recoveredValue424));
                                                         int recoveredValue426 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue425));
                                                         java.lang.Integer recoveredValue427 = java.lang.Integer.valueOf((int)(recoveredValue426));
                                                         int recoveredValue428 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue245), (java.lang.Object)(recoveredValue427));
                                                         com.spire.presentation.packages.sprxcq recoveredValue429 = (com.spire.presentation.packages.sprxcq)(this);
                                                         recoveredValue246 = recoveredValue429;
                                                         continue looprecoveredValue247;
                                                      } else {
                                                         int recoveredValue430 = recoveredValue408 + (-1);
                                                         int recoveredValue431 = (int)(recoveredValue430);
                                                         int recoveredValue432 = (int)(recoveredValue371);
                                                         recoveredValue408 = recoveredValue431;
                                                         recoveredValue409 = recoveredValue432;
                                                         continue looprecoveredValue410;
                                                      }
                                                   }
                                                }
                                             } else {
                                                java.lang.String recoveredValue433 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2026_;
                                                int recoveredValue434 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2031_;
                                                char recoveredValue435 = ((java.lang.String)(recoveredValue433)).charAt((int)(recoveredValue434));
                                                if (recoveredValue435 == 93) {
                                                   int recoveredValue436 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2031_;
                                                   int recoveredValue437 = recoveredValue436;
                                                   int recoveredValue438 = (int)(recoveredValue437);
                                                   int recoveredValue439 = (int)(recoveredValue371);
                                                   looprecoveredValue440: while (true) {
                                                      if (recoveredValue439 >= recoveredValue438) {
                                                         java.lang.String recoveredValue441 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2026_;
                                                         int recoveredValue442 = (recoveredValue438 - recoveredValue371);
                                                         int recoveredValue443 = (recoveredValue371 + recoveredValue442);
                                                         java.lang.String recoveredValue444 = ((java.lang.String)(recoveredValue441)).substring((int)(recoveredValue371), (int)(recoveredValue443));
                                                         int recoveredValue445 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue444));
                                                         java.lang.Integer recoveredValue446 = java.lang.Integer.valueOf((int)(recoveredValue445));
                                                         int recoveredValue447 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue245), (java.lang.Object)(recoveredValue446));
                                                         com.spire.presentation.packages.sprxcq recoveredValue448 = (com.spire.presentation.packages.sprxcq)(this);
                                                         recoveredValue246 = recoveredValue448;
                                                         continue looprecoveredValue247;
                                                      } else {
                                                         java.lang.String recoveredValue449 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2026_;
                                                         int recoveredValue450 = (recoveredValue438 - 1);
                                                         char recoveredValue451 = ((java.lang.String)(recoveredValue449)).charAt((int)(recoveredValue450));
                                                         if (recoveredValue451 > 48) {
                                                            java.lang.String recoveredValue452 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2026_;
                                                            int recoveredValue453 = (recoveredValue438 - recoveredValue371);
                                                            int recoveredValue454 = (recoveredValue371 + recoveredValue453);
                                                            java.lang.String recoveredValue455 = ((java.lang.String)(recoveredValue452)).substring((int)(recoveredValue371), (int)(recoveredValue454));
                                                            int recoveredValue456 = java.lang.Integer.parseInt((java.lang.String)(recoveredValue455));
                                                            java.lang.Integer recoveredValue457 = java.lang.Integer.valueOf((int)(recoveredValue456));
                                                            int recoveredValue458 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue245), (java.lang.Object)(recoveredValue457));
                                                            com.spire.presentation.packages.sprxcq recoveredValue459 = (com.spire.presentation.packages.sprxcq)(this);
                                                            recoveredValue246 = recoveredValue459;
                                                            continue looprecoveredValue247;
                                                         } else {
                                                            int recoveredValue460 = recoveredValue438 + (-1);
                                                            int recoveredValue461 = (int)(recoveredValue460);
                                                            int recoveredValue462 = (int)(recoveredValue371);
                                                            recoveredValue438 = recoveredValue461;
                                                            recoveredValue439 = recoveredValue462;
                                                            continue looprecoveredValue440;
                                                         }
                                                      }
                                                   }
                                                } else {
                                                   int recoveredValue463 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2031_;
                                                   int recoveredValue464 = (recoveredValue463 + 1);
                                                   ((com.spire.presentation.packages.sprxcq)(this)).spr_u2031_ = recoveredValue464;
                                                   com.spire.presentation.packages.sprxcq recoveredValue465 = (com.spire.presentation.packages.sprxcq)(this);
                                                   recoveredValue372 = recoveredValue465;
                                                   continue looprecoveredValue373;
                                                }
                                             }
                                          }
                                       }
                                    } else {
                                       int recoveredValue466 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2031_;
                                       int recoveredValue467 = (recoveredValue466 + 1);
                                       ((com.spire.presentation.packages.sprxcq)(this)).spr_u2031_ = recoveredValue467;
                                       com.spire.presentation.packages.sprxcq recoveredValue468 = (com.spire.presentation.packages.sprxcq)(this);
                                       recoveredValue267 = recoveredValue468;
                                       continue looprecoveredValue268;
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            } else {
               int recoveredValue469 = ((com.spire.presentation.packages.sprxcq)(this)).spr_u2031_;
               int recoveredValue470 = (recoveredValue469 + 1);
               ((com.spire.presentation.packages.sprxcq)(this)).spr_u2031_ = recoveredValue470;
               com.spire.presentation.packages.sprxcq recoveredValue471 = (com.spire.presentation.packages.sprxcq)(this);
               recoveredValue0 = recoveredValue471;
               continue looprecoveredValue1;
            }
         }
      }
   }
}
