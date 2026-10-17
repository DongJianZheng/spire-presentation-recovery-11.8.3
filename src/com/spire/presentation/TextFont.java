package com.spire.presentation;

import com.spire.presentation.packages.spresca;
import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.sprlyja;
import com.spire.presentation.packages.spropo;
import com.spire.presentation.packages.sprqdz;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprtea;
import com.spire.presentation.packages.sprzofa;
import java.lang.reflect.InvocationTargetException;

public final class TextFont {
   private String spr_u2020_ = null;
   private byte spr_u2026_;
   private byte[] spr_u203C_ = null;
   private byte spr_u201D_ = 0;
   public static TextFont spr_u2031_ = new TextFont("Arial");

   @sprtea
   public static boolean spr_u252F__u3028_/* $VF was: spr┯〨 */(String s) {
      return s == null || s.length() <= 5 ? false : sprraia.spr_u3028__u21C6__uFEFF__u2014_/* $VF was: spr〨⇆﻿— */(s, 4, "cs", 0, 2) == 0;
   }

   public void spr_u2120__u2539_/* $VF was: spr℠┹ */(sprhfr sprhfr) {
      sprhfr.spr_u250F__u253B_/* $VF was: spr┏┻ */("typeface", "", this.spr_u2020_);
      sprhfr sprhfrx;
      if (this.spr_u203C_ != null) {
         String s1 = sprzofa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t!Hi@l\t Hi@l\t#Hi@l\t\"Hi@l\t%Hi@l\t$Hi@l\t'Hi@l\t&Hi@l\t)Hi@l\t(Hi@l");
         Object[] aobject = new Object[10];
         boolean flag = true;
         aobject[0] = this.spr_u203C_[0];
         aobject[1] = this.spr_u203C_[1];
         aobject[2] = this.spr_u203C_[2];
         aobject[3] = this.spr_u203C_[3];
         aobject[4] = this.spr_u203C_[4];
         aobject[5] = this.spr_u203C_[5];
         aobject[6] = this.spr_u203C_[6];
         aobject[7] = this.spr_u203C_[7];
         aobject[8] = this.spr_u203C_[8];
         aobject[9] = this.spr_u203C_[9];
         String s = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s1, aobject);
         sprhfrx = sprhfr;
         sprhfr.spr_u250F__u253B_/* $VF was: spr┏┻ */("panose", "", s);
      } else {
         sprhfrx = sprhfr;
         sprhfr.spr_u203B__u253B_/* $VF was: spr※┻ */("panose");
      }

      sprhfrx.spr_u2593__u253A_/* $VF was: spr▓┺ */("pitchFamily", "", (byte)(this.spr_u201D_ & 0xFF), 0);
      sprhfr.spr_u2593__u253A_/* $VF was: spr▓┺ */("charset", "", (byte)(this.spr_u2026_ & 0xFF), 1);
   }

   public TextFont(String s) {
      this.spr_u2026_ = 1;
      this.spr_u2020_ = s;
   }

   public TextFont(sprqdz sprqdz) {
      this.spr_u2026_ = 1;
      this.spr_u2020_ = sprqdz.spr_u215A__u00A9_/* $VF was: spr⅚© */();
      this.spr_u201D_ = (byte)(sprqdz.spr_u00A9__u251F_/* $VF was: spr©┟ */() & 0xFF | sprqdz.spr_u2515__u2519_/* $VF was: spr┕┙ */() & 0xFF);
      this.spr_u2026_ = sprqdz.spr_u258F__u2513_/* $VF was: spr▏┓ */();
   }

   public String getFontName() {
      return this.spr_u2020_;
   }

   @Override
   public int hashCode() {
      return this.spr_u2020_.hashCode();
   }

   public static TextFont spr_u2534__u3027_/* $VF was: spr┴〧 */(sprhfr sprhfr) {
      TextFont a = new TextFont();
      a.spr_u2020_ = sprhfr.spr_u258B__u253B_/* $VF was: spr▋┻ */("typeface", "");
      if (sprhfr.spr_u3027__u2122_/* $VF was: spr〧™ */("panose")) {
         String ax = sprhfr.spr_u258B__u253B_/* $VF was: spr▋┻ */("panose", "");
         int j = 0;
         byte[] abyte = new byte[10];
         boolean flag = true;
         a.spr_u203C_ = abyte;

         for (int axx = 0; j < a.spr_u203C_.length; j = ++axx) {
            if (ax.length() > axx * 2) {
               a.spr_u203C_[axx] = spr_u2551__u3028_/* $VF was: spr║〨 */(ax, axx * 2);
            }
         }
      }

      a.spr_u201D_ = Byte.valueOf(sprhfr.spr_u258A__u253B_/* $VF was: spr▊┻ */("pitchFamily", "", "0"));
      if (Integer.valueOf(sprhfr.spr_u258A__u253B_/* $VF was: spr▊┻ */("charset", "", "1")) >= 0) {
         a.spr_u2026_ = sprlyja.spr_u251E__u2512_/* $VF was: spr┞┒ */(sprhfr.spr_u258A__u253B_/* $VF was: spr▊┻ */("charset", "", "1"));
         return a;
      } else {
         a.spr_u2026_ = Byte.parseByte(sprhfr.spr_u258A__u253B_/* $VF was: spr▊┻ */("charset", "", "1"));
         return a;
      }
   }

   public void spr_u25A6__u2539_/* $VF was: spr▦┹ */(sprhfr sprhfr, String s, String s1) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr sprhfrx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(s, s1);
      this.spr_u2120__u2539_/* $VF was: spr℠┹ */(sprhfrx);
   }

   @sprtea
   public static boolean spr_u25A9__u3027_/* $VF was: spr▩〧 */(String s) {
      return s == null || s.length() <= 5 ? false : sprraia.spr_u3028__u21C6__uFEFF__u2014_/* $VF was: spr〨⇆﻿— */(s, 4, "lt", 0, 2) == 0;
   }

   public TextFont spr_u252B__u3028_/* $VF was: spr┫〨 */(Theme theme) {
      if (this.spr_u2020_ != null && this.spr_u2020_.length() == 6 && this.spr_u2020_.charAt(0) == '+' && theme != null) {
         LocaleFonts localefonts = null;
         TextFont textfont1;
         if (sprraia.spr_u3028__u21C6__uFEFF__u2014_/* $VF was: spr〨⇆﻿— */(this.spr_u2020_, 1, spropo.spr_u2156__u201C_/* $VF was: spr⅖“ */(")yi"), 0, 3) == 0) {
            localefonts = theme.getFontScheme().getMinorFont();
            textfont1 = this;
         } else {
            if (sprraia.spr_u3028__u21C6__uFEFF__u2014_/* $VF was: spr〨⇆﻿— */(this.spr_u2020_, 1, sprzofa.spr_u2156__u201C_/* $VF was: spr⅖“ */("|\u0018<"), 0, 3) != 0) {
               return this;
            }

            localefonts = theme.getFontScheme().getMajorFont();
            textfont1 = this;
         }

         if (sprraia.spr_u3028__u21C6__uFEFF__u2014_/* $VF was: spr〨⇆﻿— */(textfont1.spr_u2020_, 4, "lt", 0, 2) == 0) {
            return localefonts.getLatinFont();
         } else if (sprraia.spr_u3028__u21C6__uFEFF__u2014_/* $VF was: spr〨⇆﻿— */(this.spr_u2020_, 4, "ea", 0, 2) == 0) {
            return localefonts.getEastAsianFont();
         } else {
            return sprraia.spr_u3028__u21C6__uFEFF__u2014_/* $VF was: spr〨⇆﻿— */(this.spr_u2020_, 4, "cs", 0, 2) == 0 ? localefonts.getComplexScriptFont() : this;
         }
      } else {
         return this;
      }
   }

   @Override
   public boolean equals(Object object) {
      TextFont a;
      if ((a = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(object, TextFont.class)) == null) {
         return super.equals(object);
      } else {
         return this.spr_u2020_ != null || a.spr_u2020_ != null ? sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_u2020_, a.spr_u2020_) : this.spr_u201D_ == a.spr_u201D_ && this.spr_u2026_ == a.spr_u2026_;
      }
   }

   @sprtea
   public static boolean spr_u2586__u3028_/* $VF was: spr▆〨 */(String s) {
      return s == null || s.length() <= 5 ? false : sprraia.spr_u3028__u21C6__uFEFF__u2014_/* $VF was: spr〨⇆﻿— */(s, 4, "ea", 0, 2) == 0;
   }

   public String getFontName(Theme theme) {
      if (this.spr_u2020_ != null && this.spr_u2020_.length() == 6 && this.spr_u2020_.charAt(0) == '+' && theme != null) {
         LocaleFonts localefonts = null;
         TextFont textfont1;
         if (sprraia.spr_u3028__u21C6__uFEFF__u2014_/* $VF was: spr〨⇆﻿— */(this.spr_u2020_, 1, spropo.spr_u2156__u201C_/* $VF was: spr⅖“ */(")yi"), 0, 3) == 0) {
            localefonts = theme.getFontScheme().getMinorFont();
            textfont1 = this;
         } else {
            if (sprraia.spr_u3028__u21C6__uFEFF__u2014_/* $VF was: spr〨⇆﻿— */(this.spr_u2020_, 1, sprzofa.spr_u2156__u201C_/* $VF was: spr⅖“ */("|\u0018<"), 0, 3) != 0) {
               return this.spr_u2020_;
            }

            localefonts = theme.getFontScheme().getMajorFont();
            textfont1 = this;
         }

         if (sprraia.spr_u3028__u21C6__uFEFF__u2014_/* $VF was: spr〨⇆﻿— */(textfont1.spr_u2020_, 4, "lt", 0, 2) == 0) {
            return localefonts.getLatinFont().getFontName();
         } else if (sprraia.spr_u3028__u21C6__uFEFF__u2014_/* $VF was: spr〨⇆﻿— */(this.spr_u2020_, 4, "ea", 0, 2) == 0) {
            return localefonts.getEastAsianFont().getFontName();
         } else {
            return sprraia.spr_u3028__u21C6__uFEFF__u2014_/* $VF was: spr〨⇆﻿— */(this.spr_u2020_, 4, "cs", 0, 2) == 0 ? localefonts.getComplexScriptFont().getFontName() : this.spr_u2020_;
         }
      } else {
         return this.spr_u2020_;
      }
   }

   private static byte spr_u2551__u3028_/* $VF was: spr║〨 */(String value, int offset) {
      return (byte)((spr_u2588__u3028_/* $VF was: spr█〨 */(value.charAt(offset)) & 255) << 4
         | spr_u2588__u3028_/* $VF was: spr█〨 */(value.charAt(offset + 1)) & 255);
   }

   private static byte spr_u2588__u3028_/* $VF was: spr█〨 */(char value) {
      if (value >= '0' && value <= '9') return (byte)(value - '0');
      if (value >= 'A' && value <= 'F') return (byte)(value - 'A' + 10);
      if (value >= 'a' && value <= 'f') return (byte)(value - 'a' + 10);
      return 0;
   }

   public TextFont() {
      this.spr_u2026_ = 1;
   }

   public byte spr_u258F__u2513_/* $VF was: spr▏┓ */() {
      return this.spr_u2026_;
   }

   public byte spr_u2515__u2543_/* $VF was: spr┕╃ */() {
      return this.spr_u201D_;
   }
}
