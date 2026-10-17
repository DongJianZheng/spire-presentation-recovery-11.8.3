package com.spire.presentation.packages;

@sprrsa
public class sprxdja {
   private int spr_u201D_;
   private String spr_u2031_;

   public int spr_u252E__u232C__uFEFF__u2014_/* $VF was: spr┮⌬﻿— */() {
      if (this.spr_u201D_ < 0) {
         int i;
         for (int j = i = this.spr_u201D_ = 0; j < this.spr_u2031_.length(); this.spr_u201D_++) {
            j = i += spr_u253B__u232C__uFEFF__u2014_/* $VF was: spr┻⌬﻿— */(this.spr_u2031_, i);
         }
      }

      return this.spr_u201D_;
   }

   @Override
   public boolean equals(Object object) {
      sprxdja sprxdja;
      return (sprxdja = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(object, sprxdja.class)) != null && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_u2031_, sprxdja.spr_u2031_);
   }

   public void spr_u25A2__u2530_/* $VF was: spr▢┰ */(String s) {
      if (s == null) {
         throw new sprkyja("value");
      }

      this.spr_u201D_ = -1;
      this.spr_u2031_ = s;
   }

   public static int spr_u253B__u232C__uFEFF__u2014_/* $VF was: spr┻⌬﻿— */(String s, int i) {
      if (s == null) {
         throw new sprkyja(spryxg.spr_u2156__u201C_/* $VF was: spr⅖“ */("|(}5a;/5||a)c0"));
      }

      if (i >= s.length()) {
         return 0;
      }

      if (i < 0) {
         throw new sprawja(sprdsk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n\u000b'\u0000;E*\u0016c\u000b,\u0011c\u0013\"\t*\u0001"));
      }

      char c0;
      int j;
      if ((j = sprmbka.spr_u25D1__u2447__uFEFF__u2014_/* $VF was: spr◑⑇﻿— */(c0 = s.charAt(i))) == 16) {
         if (c0 >= '\ud800' && c0 <= '\udbff') {
            return i + 1 < s.length() && s.charAt(i + 1) >= 56320 && s.charAt(i + 1) <= 57343 ? 2 : 1;
         } else {
            return 1;
         }
      } else if (j != 5 && j != 6 && j != 7) {
         int k = 1;

         for (int l = i; l + k < s.length(); l = i) {
            if ((j = sprmbka.spr_u25D1__u2447__uFEFF__u2014_/* $VF was: spr◑⑇﻿— */(s.charAt(i + k))) != 5 && j != 6 && j != 7) {
               return k;
            }

            k++;
         }

         return k;
      } else {
         return 1;
      }
   }

   @Override
   public int hashCode() {
      return this.spr_u2031_.hashCode();
   }

   public static sprwdja spr_u253F__u232C__uFEFF__u2014_/* $VF was: spr┿⌬﻿— */(String s) {
      if (s != null && s.length() != 0) {
         return new sprwdja(s, 0);
      } else {
         throw new sprkyja(spryxg.spr_u2156__u201C_/* $VF was: spr⅖“ */("|(}5a;/5||a)c0"));
      }
   }

   public sprxdja() {
      this(sprraia.spr_u201D_);
   }

   public static String spr_u257A__u232B__uFEFF__u2014_/* $VF was: spr╺⌫﻿— */(String s, int i) {
      int j;
      return (j = spr_u253B__u232C__uFEFF__u2014_/* $VF was: spr┻⌬﻿— */(s, i)) != 1
         ? sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(s, i, j)
         : sprraia.spr_u203C__u222B__uFEFF__u2014_/* $VF was: spr‼∫﻿— */(s.charAt(i), 1);
   }

   public String spr_u2327_/* $VF was: spr⌧ */() {
      return this.spr_u2031_;
   }

   public sprxdja(String s) {
      this.spr_u25A2__u2530_/* $VF was: spr▢┰ */(s);
   }

   public String spr_u2326__u232C__uFEFF__u2014_/* $VF was: spr⌦⌬﻿— */(int i) {
      if (i >= 0 && this.spr_u2031_.length() != 0) {
         int j = 0;

         int k;
         for (int l = k = 0; l < i; l = k) {
            if (j >= this.spr_u2031_.length()) {
               throw new sprawja(spryxg.spr_u2156__u201C_/* $VF was: spr⅖“ */("/{=}(f2h\bj${\u0019c9b9a("));
            }

            k++;
            j += spr_u253B__u232C__uFEFF__u2014_/* $VF was: spr┻⌬﻿— */(this.spr_u2031_, j);
         }

         return sprraia.spr_u2545__u222B__uFEFF__u2014_/* $VF was: spr╅∫﻿— */(this.spr_u2031_, j);
      } else {
         throw new sprawja(sprdsk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00167\u00041\u0011*\u000b$1&\u001d7 /\u0000.\u0000-\u0011"));
      }
   }

   public static String spr_u2539__u232C__uFEFF__u2014_/* $VF was: spr┹⌬﻿— */(String s) {
      if (s != null && s.length() != 0) {
         return spr_u257A__u232B__uFEFF__u2014_/* $VF was: spr╺⌫﻿— */(s, 0);
      } else {
         throw new sprkyja(sprdsk.spr_u2156__u201C_/* $VF was: spr⅖“ */("0\u00111\f-\u0002c\f0E-\u0010/\t"));
      }
   }

   public String spr_u2541__u232C__uFEFF__u2014_/* $VF was: spr╁⌬﻿— */(int i, int j) {
      if (i >= 0 && this.spr_u2031_.length() != 0) {
         if (j < 0) {
            throw new sprawja(sprdsk.spr_u2156__u201C_/* $VF was: spr⅖“ */("/\u0000-\u00027\r\n\u000b\u0017\u0000;\u0011\u0006\t&\b&\u000b7\u0016"));
         }

         int k = 0;

         int l;
         for (int k1 = l = 0; k1 < i; k1 = l) {
            if (k >= this.spr_u2031_.length()) {
               throw new sprawja(spryxg.spr_u2156__u201C_/* $VF was: spr⅖“ */("/{=}(f2h\bj${\u0019c9b9a("));
            }

            l++;
            k += spr_u253B__u232C__uFEFF__u2014_/* $VF was: spr┻⌬﻿— */(this.spr_u2031_, k);
         }

         l = k;

         int i1;
         for (int j1 = i1 = 0; j1 < j; j1 = i1) {
            if (k >= this.spr_u2031_.length()) {
               throw new sprawja(sprdsk.spr_u2156__u201C_/* $VF was: spr⅖“ */("/\u0000-\u00027\r\n\u000b\u0017\u0000;\u0011\u0006\t&\b&\u000b7\u0016"));
            }

            i1++;
            k += spr_u253B__u232C__uFEFF__u2014_/* $VF was: spr┻⌬﻿— */(this.spr_u2031_, k);
         }

         return sprraia.spr_u2247__u222B__uFEFF__u2014_/* $VF was: spr≇∫﻿— */(this.spr_u2031_, l, k - l);
      } else {
         throw new sprawja(spryxg.spr_u2156__u201C_/* $VF was: spr⅖“ */("/{=}(f2h\bj${\u0019c9b9a("));
      }
   }

   public static int[] spr_u251A__u232B__uFEFF__u2014_/* $VF was: spr┚⌫﻿— */(String s) {
      if (s == null) {
         throw new sprkyja(spryxg.spr_u2156__u201C_/* $VF was: spr⅖“ */("|(}5a;/5||a)c0"));
      }

      sprwvn sprwvn = new sprwvn(s.length());
      sprwdja sprwdjax;
      sprwdja sprwdjax__local175_15 = sprwdjax = spr_u253F__u232C__uFEFF__u2014_/* $VF was: spr┿⌬﻿— */(s);
      sprwdjax__local175_15.spr_u2504_/* $VF was: spr┄ */();

      while (sprwdjax__local175_15.hasNext()) {
         sprwdjax__local175_15 = sprwdjax__local175_15;
         sprwvn.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprwdjax__local175_15.spr_u251D__u232B__uFEFF__u2014_/* $VF was: spr┝⌫﻿— */());
      }

      return (int[])sprvvja.spr_u3028__u2449__uFEFF__u2014_/* $VF was: spr〨⑉﻿— */(sprwvn.spr_u2527__u2510_/* $VF was: spr┧┐ */(spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(int.class)));
   }

   public static sprwdja spr_u215E__u232B__uFEFF__u2014_/* $VF was: spr⅞⌫﻿— */(String s, int i) {
      if (s == null) {
         throw new sprkyja(sprdsk.spr_u2156__u201C_/* $VF was: spr⅖“ */("0\u00111\f-\u0002c\f0E-\u0010/\t"));
      } else if (i >= 0 && i < s.length()) {
         return new sprwdja(s, i);
      } else {
         throw new sprawja(spryxg.spr_u2156__u201C_/* $VF was: spr⅖“ */("F2k9w|f//2`(/*n0f8"));
      }
   }
}
