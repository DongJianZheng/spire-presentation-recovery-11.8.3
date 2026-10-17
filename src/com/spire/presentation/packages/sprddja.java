package com.spire.presentation.packages;

public class sprddja {
   private boolean spr_u00B6_;
   private sprkeja spr_u201C_;
   private boolean spr_u2018_;
   private int spr_u2020_;
   private int spr_u2026_;
   private String spr_u203C_;
   private String spr_u201D_;
   private sprvfja spr_u2031_;

   public int spr_u233A__u232C__uFEFF__u2014_/* $VF was: spr⌺⌬﻿— */() {
      return sprkeja.spr_u233C__u2326__uFEFF__u2014_/* $VF was: spr⌼⌦﻿— */(this.spr_u201C_);
   }

   public int spr_uFE3C__u322B__u20E1_/* $VF was: spr︼㈫⃡ */() {
      return sprkeja.spr_u2540__u2326__uFEFF__u2014_/* $VF was: spr╀⌦﻿— */(this.spr_u201C_);
   }

   public boolean spr_u2529__u232B__uFEFF__u2014_/* $VF was: spr┩⌫﻿— */() {
      switch (this.spr_u2026_) {
         case 1:
         case 13:
         case 32:
         case 41:
         case 90:
         case 101:
         case 1025:
         case 1037:
         case 1056:
         case 1065:
         case 1114:
         case 1125:
         case 2049:
         case 3073:
         case 4097:
         case 5121:
         case 6145:
         case 7169:
         case 8193:
         case 9217:
         case 10241:
         case 11265:
         case 12289:
         case 13313:
         case 14337:
         case 15361:
         case 16385:

            return true;
         default:
            return false;
      }
   }

   public String spr_u2155__u21C6__uFEFF__u2014_/* $VF was: spr⅕⇆﻿— */(String s) {
      StringBuilder stringbuilder = new StringBuilder();
      char[] achar;
      int i = (achar = s.toCharArray()).length;

      int j;
      for (int k = j = 0; k < i; k = j) {
         char c0 = achar[j];
         j++;
         stringbuilder.append(this.spr_u21A0__u232C__uFEFF__u2014_/* $VF was: spr↠⌬﻿— */(c0));
      }

      return stringbuilder.toString();
   }

   @Override
   public String toString() {
      return new StringBuilder().insert(0, spraaea.spr_u2156__u201C_/* $VF was: spr⅖“ */("=#\u00112 (\u000f)IkI")).append(this.spr_u2026_).toString();
   }

   public char spr_u2514__u232C__uFEFF__u2014_/* $VF was: spr└⌬﻿— */(char i) {
      switch (i) {
         case 452:
         case 453:
         case 454:

            return 'ǅ';
         case 455:
         case 456:
         case 457:
            return 'ǈ';
         case 458:
         case 459:
         case 460:
            return 'ǋ';
         case 461:
         case 462:
         case 463:
         case 464:
         case 465:
         case 466:
         case 467:
         case 468:
         case 469:
         case 470:
         case 471:
         case 472:
         case 473:
         case 474:
         case 475:
         case 476:
         case 477:
         case 478:
         case 479:
         case 480:
         case 481:
         case 482:
         case 483:
         case 484:
         case 485:
         case 486:
         case 487:
         case 488:
         case 489:
         case 490:
         case 491:
         case 492:
         case 493:
         case 494:
         case 495:
         case 496:
         default:
            return (char)((8560 > i || i > 8575) && (9424 > i || i > 9449) ? this.spr_u2547__u232B__uFEFF__u2014_/* $VF was: spr╇⌫﻿— */((char)i) : i);
         case 497:
         case 498:
         case 499:
            return 'ǲ';
      }
   }

   @Override
   public Object clone() {
      return new sprddja(this);
   }

   private sprddja(sprddja value) {
      this.spr_u00B6_ = value.spr_u00B6_;
      this.spr_u201C_ = value.spr_u201C_;
      this.spr_u2018_ = value.spr_u2018_;
      this.spr_u2020_ = value.spr_u2020_;
      this.spr_u2026_ = value.spr_u2026_;
      this.spr_u203C_ = value.spr_u203C_;
      this.spr_u201D_ = value.spr_u201D_;
      this.spr_u2031_ = value.spr_u2031_;
   }

   public char spr_u21A0__u232C__uFEFF__u2014_/* $VF was: spr↠⌬﻿— */(char i) {
      if (i >= 64 && (96 >= i || i >= 128)) {
         if (65 > i || i > 90 || this.spr_u2018_ && i == 73) {
            if (this.spr_u2031_ != null && this.spr_u2031_.spr_u253E__u2326__uFEFF__u2014_/* $VF was: spr┾⌦﻿— */() != 127) {
               switch (i) {
                  case 73:

                     if (this.spr_u2018_) {
                        return 'ı';
                     }
                  default:
                     return sprmbka.spr_u3004__u252A_/* $VF was: spr〄┪ */((char)i);
                  case 304:
                     return 'i';
                  case 453:
                     return 'ǆ';
                  case 456:
                     return 'ǉ';
                  case 459:
                     return 'ǌ';
                  case 498:
                     return 'ǳ';
                  case 978:
                     return 'υ';
                  case 979:
                     return 'ύ';
                  case 980:
                     return 'ϋ';
               }
            } else {
               return sprmbka.spr_u3004__u252A_/* $VF was: spr〄┪ */((char)i);
            }
         } else {
            return (char)(i + 32);
         }
      } else {
         return (char)i;
      }
   }

   @Override
   public int hashCode() {
      return this.spr_u2026_;
   }

   public String spr_u2550__u222F__uFEFF__u2014_/* $VF was: spr═∯﻿— */() {
      if (this.spr_u203C_ == null) {
         this.spr_u203C_ = this.spr_u2031_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */();
      }

      return this.spr_u203C_;
   }

   public sprddja(sprvfja sprvfja, int i, sprkeja sprkeja) {
      if (sprkeja == null) {
         throw new sprkyja("data");
      }

      if (sprvfja == null) {
         throw new sprkyja(sprqzx.spr_u2156__u201C_/* $VF was: spr⅖“ */("6\u0019\u0019\u0018\u0000\u001e\u0010%\u001b\n\u001a"));
      }

      this.spr_u2026_ = i;
      this.spr_u2031_ = sprvfja;
      this.spr_u201C_ = sprkeja;
      switch (sprvfja.spr_u253E__u2326__uFEFF__u2014_/* $VF was: spr┾⌦﻿— */()) {
         case 31:
         case 44:

            this.spr_u2018_ = true;
      }
   }

   public String spr_u251B__u232C__uFEFF__u2014_/* $VF was: spr┛⌬﻿— */() {
      if (this.spr_u201D_ == null) {
         this.spr_u201D_ = Character.toString(sprkeja.spr_u322B__u20E1__u2326__uFEFF__u2014_/* $VF was: spr㈫⃡⌦﻿— */(this.spr_u201C_));
      }

      return this.spr_u201D_;
   }

   public int spr_u2588__u232B__uFEFF__u2014_/* $VF was: spr█⌫﻿— */() {
      return sprkeja.spr_u2021__u2326__uFEFF__u2014_/* $VF was: spr‡⌦﻿— */(this.spr_u201C_);
   }

   public char spr_u2547__u232B__uFEFF__u2014_/* $VF was: spr╇⌫﻿— */(char i) {
      if (i < 96) {
         return (char)i;
      }

      if (97 > i || i > 122 || this.spr_u2018_ && i == 105) {
         if (this.spr_u2031_ != null && this.spr_u2031_.spr_u253E__u2326__uFEFF__u2014_/* $VF was: spr┾⌦﻿— */() != 127) {
            switch (i) {
               case 105:

                  if (this.spr_u2018_) {
                     return 'İ';
                  }
               default:
                  return sprmbka.spr_u2584__u252A_/* $VF was: spr▄┪ */((char)i);
               case 305:
                  return 'I';
               case 453:
                  return 'Ǆ';
               case 456:
                  return 'Ǉ';
               case 459:
                  return 'Ǌ';
               case 498:
                  return 'Ǳ';
               case 912:
                  return 'Ϊ';
               case 944:
                  return 'Ϋ';
               case 976:
                  return 'Β';
               case 977:
                  return 'Θ';
               case 981:
                  return 'Φ';
               case 982:
                  return 'Π';
               case 1008:
                  return 'Κ';
               case 1009:
                  return 'Ρ';
            }
         } else {
            return sprmbka.spr_u2584__u252A_/* $VF was: spr▄┪ */((char)i);
         }
      } else {
         return (char)(i - 32);
      }
   }

   public int spr_u2521__u232B__uFEFF__u2014_/* $VF was: spr┡⌫﻿— */() {
      return sprkeja.spr_uFE34__u232B__uFEFF__u2014_/* $VF was: spr︴⌫﻿— */(this.spr_u201C_);
   }

   @Override
   public boolean equals(Object object) {
      if (this == object) {
         return true;
      }

      if (object != null && this.getClass() == object.getClass()) {
         sprddja sprddja = (sprddja)object;
         if (this.spr_u2026_ != sprddja.spr_u2026_) {
            return false;
         } else {
            return this.spr_u2031_ != null ? this.spr_u2031_.equals(sprddja.spr_u2031_) : sprddja.spr_u2031_ == null;
         }
      } else {
         return false;
      }
   }

   public int spr_u253E__u2326__uFEFF__u2014_/* $VF was: spr┾⌦﻿— */() {
      return this.spr_u2026_;
   }

   public void spr_u2535__u2326__uFEFF__u2014_/* $VF was: spr┵⌦﻿— */(String s) {
      this.spr_u201D_ = s;
   }
}
