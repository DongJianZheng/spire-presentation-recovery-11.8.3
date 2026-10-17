package com.spire.presentation.packages;

@sprrsa
public class sprqdja extends sprwcja {
   private static sprwcja spr_u2020_;
   public static int spr_u2026_ = 1;
   public int spr_u203C_;

   @Override
   public int spr_u2585__u215F_/* $VF was: spr▅⅟ */(int i, int j, int k) {
      if (k != 0 && k != 1) {
         throw new sprawja("era");
      } else if (i < 1 || i > 9999) {
         throw new sprawja("year");
      } else if (j >= 1 && j <= 12) {
         int[] aint = i % 4 != 0 || i % 100 == 0 && i % 400 != 0 ? sprcsda.spr_u2031_ : sprcsda.spr_u201D_;
         return aint[j] - aint[j - 1];
      } else {
         throw new sprawja("month");
      }
   }

   @Override
   public sprgtja spr_u322D__u20DF__u2326__uFEFF__u2014_/* $VF was: spr㈭⃟⌦﻿— */() {
      return sprgtja.spr_u2042_.spr_u215C__u2530_/* $VF was: spr⅜┰ */();
   }

   public sprqdja() {
      this(1);
   }

   @Override
   public int spr_u322E__u20DE__u215F_/* $VF was: spr㈮⃞⅟ */(sprgtja sprgtja, int i, int j) {
      if (j >= 0 && j <= 6) {
         switch (i) {
            case 0:

               return super.spr_u232C__u232B__uFEFF__u2014_/* $VF was: spr⌬⌫﻿— */(sprgtja, j);
            case 1:
               return sprcsda.spr_u257E__u2122_/* $VF was: spr╾™ */(this, sprgtja, j, 7, 365);
            case 2:
               return sprcsda.spr_u257E__u2122_/* $VF was: spr╾™ */(this, sprgtja, j, 4, 365);
            default:
               throw new sprawja("rule");
         }
      } else {
         throw new sprawja(sprqqo.spr_u2156__u201C_/* $VF was: spr⅖“ */(" X4B2u'H\tW\u0011T#Z"));
      }
   }

   @Override
   public sprgtja spr_u322F__u20E0__u215F_/* $VF was: spr㈯⃠⅟ */(sprgtja sprgtja, int i) {
      return this.spr_u2545__u2122_/* $VF was: spr╅™ */(sprgtja, i * 12);
   }

   @Override
   public int spr_u2555__u215F_/* $VF was: spr╕⅟ */(sprgtja sprgtja) {
      return 1;
   }

   @Override
   public int spr_u2525__u2122_/* $VF was: spr┥™ */(sprgtja sprgtja) {
      return (int)(sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */() / 864000000000L + 1L) % 7;
   }

   @Override
   public int spr_u2502__u232B__uFEFF__u2014_/* $VF was: spr│⌫﻿— */() {
      return 1;
   }

   @Override
   public int spr_u252A__u215F_/* $VF was: spr┪⅟ */(sprgtja sprgtja) {
      return sprcsda.spr_u251C__u2122_/* $VF was: spr├™ */(sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */(), 3);
   }

   @Override
   public int spr_u2587__u2326__uFEFF__u2014_/* $VF was: spr▇⌦﻿— */() {
      if (super.spr_u2031_ == -1) {
         super.spr_u2031_ = 2029;
      }

      return super.spr_u2031_;
   }

   @Override
   public void spr_u322C__u20DD__u2326__uFEFF__u2014_/* $VF was: spr㈬⃝⌦﻿— */(int i) {
      super.spr_u201C__u2326__uFEFF__u2014_/* $VF was: spr“⌦﻿— */();
      if (i >= 99 && i <= 9999) {
         super.spr_u2031_ = i;
      } else {
         throw new sprawja("year");
      }
   }

   @Override
   public sprgtja spr_u2545__u2122_/* $VF was: spr╅™ */(sprgtja sprgtja, int i) {
      if (i >= -120000 && i <= 120000) {
         int j = sprcsda.spr_u251C__u2122_/* $VF was: spr├™ */(sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */(), 0);
         int k = sprcsda.spr_u251C__u2122_/* $VF was: spr├™ */(sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */(), 2);
         int l = sprcsda.spr_u251C__u2122_/* $VF was: spr├™ */(sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */(), 3);
         int i1;
         int l1;
         if ((i1 = k - 1 + i) < 0) {
            k = 12 + (i1 + 1) % 12;
            l1 = j = j + (i1 - 11) / 12;
         } else {
            k = i1 % 12 + 1;
            l1 = j = j + i1 / 12;
         }

         int[] aint = l1 % 4 != 0 || j % 100 == 0 && j % 400 != 0 ? sprcsda.spr_u2031_ : sprcsda.spr_u201D_;
         int j1 = aint[k] - aint[k - 1];
         if (l > j1) {
            l = j1;
         }

         long k1;
         sprcsda.spr_u2449__u2122_/* $VF was: spr⑉™ */(
            k1 = this.spr_u25A7__u2122_/* $VF was: spr▧™ */(j, k, l) + sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */() % 864000000000L,
            this.spr_u322D__u20DF__u2326__uFEFF__u2014_/* $VF was: spr㈭⃟⌦﻿— */(),
            this.spr_u2242__u232B__uFEFF__u2014_/* $VF was: spr≂⌫﻿— */()
         );
         return new sprgtja(k1);
      } else {
         throw new sprawja(sprreha.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00016\u0002-\u0004*"));
      }
   }

   @Override
   public sprgtja spr_u2242__u232B__uFEFF__u2014_/* $VF was: spr≂⌫﻿— */() {
      return sprgtja.spr_u250C_.spr_u215C__u2530_/* $VF was: spr⅜┰ */();
   }

   @Override
   public int spr_u2510__u2122_/* $VF was: spr┐™ */(sprgtja sprgtja) {
      return sprcsda.spr_u251C__u2122_/* $VF was: spr├™ */(sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */(), 2);
   }

   @Override
   public int spr_u2536__u215F_/* $VF was: spr┶⅟ */(int i, int j) {
      if (j != 0 && j != 1) {
         throw new sprawja("era");
      } else if (i >= 1 && i <= 9999) {
         return 12;
      } else {
         throw new sprawja("year");
      }
   }

   @Override
   public int spr_u2556__u2122_/* $VF was: spr╖™ */(sprgtja sprgtja) {
      return sprcsda.spr_u251C__u2122_/* $VF was: spr├™ */(sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */(), 1);
   }

   public static sprwcja spr_u232D__u232C__uFEFF__u2014_/* $VF was: spr⌭⌬﻿— */() {
      if (spr_u2020_ == null) {
         spr_u2020_ = new sprqdja();
      }

      return spr_u2020_;
   }

   public sprqdja(int i) {
      if (i >= 1 && i <= 12) {
         this.spr_u203C_ = i;
      } else {
         throw new sprawja("type");
      }
   }

   @Override
   public int spr_u25D1__u215F_/* $VF was: spr◑⅟ */(int i, int j) {
      if (j != 0 && j != 1) {
         throw new sprawja("era");
      } else if (i >= 1 && i <= 9999) {
         return 0;
      } else {
         throw new sprawja("year");
      }
   }

   public void spr_u2586__u232C__uFEFF__u2014_/* $VF was: spr▆⌬﻿— */(int i) {
      super.spr_u201C__u2326__uFEFF__u2014_/* $VF was: spr“⌦﻿— */();
      switch (i) {
         case 1:
         case 2:
         case 9:
         case 10:
         case 11:
         case 12:

            this.spr_u203C_ = i;
            return;
         case 3:
         case 4:
         case 5:
         case 6:
         case 7:
         case 8:
         default:
            throw new sprawja(sprqqo.spr_u2156__u201C_/* $VF was: spr⅖“ */("V4T!^4X'_\u0005P*T(U'C\u0012H6T"));
      }
   }

   @Override
   public Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      sprqdja sprqdja = new sprqdja(this.spr_u253D__u232C__uFEFF__u2014_/* $VF was: spr┽⌬﻿— */());
      sprqdja.spr_u322C__u20DD__u2326__uFEFF__u2014_/* $VF was: spr㈬⃝⌦﻿— */(this.spr_u2587__u2326__uFEFF__u2014_/* $VF was: spr▇⌦﻿— */());
      return sprqdja;
   }

   @Override
   public boolean spr_uFEFF__u2014__u2122_/* $VF was: spr﻿—™ */(int i, int j) {
      if (j != 0 && j != 1) {
         throw new sprawja("era");
      } else if (i < 1 || i > 9999) {
         throw new sprawja("year");
      } else {
         return i % 4 != 0 ? false : i % 100 != 0 || i % 400 == 0;
      }
   }

   @Override
   public int spr_u2516__u2122_/* $VF was: spr┖™ */(sprgtja sprgtja) {
      return sprcsda.spr_u251C__u2122_/* $VF was: spr├™ */(sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */(), 0);
   }

   @Override
   public boolean spr_u3181__u215F_/* $VF was: sprㆁ⅟ */(int i, int j, int k, int l) {
      if (j < 1 || j > 12) {
         throw new sprawja("month");
      } else if (l != 0 && l != 1) {
         throw new sprawja("era");
      } else if (i < 1 || i > 9999) {
         throw new sprawja("year");
      } else if (k < 1 || k > this.spr_u2514__u2326__uFEFF__u2014_/* $VF was: spr└⌦﻿— */(i, j)) {
         throw new sprawja("day");
      } else {
         return !this.spr_u21C7__u2326__uFEFF__u2014_/* $VF was: spr⇇⌦﻿— */(i) ? false : j == 2 && k == 29;
      }
   }

   public int spr_u253D__u232C__uFEFF__u2014_/* $VF was: spr┽⌬﻿— */() {
      return this.spr_u203C_;
   }

   @Override
   public int spr_u2504__u232B__uFEFF__u2014_/* $VF was: spr┄⌫﻿— */(int i) {
      if (i > 9999) {
         throw new sprawja("year");
      } else {
         return super.spr_u2504__u232B__uFEFF__u2014_/* $VF was: spr┄⌫﻿— */(i);
      }
   }

   public long spr_u25A7__u2122_/* $VF was: spr▧™ */(int i, int j, int k) {
      return sprcsda.spr_u203C__u2122_/* $VF was: spr‼™ */(i, j, k) * 864000000000L;
   }

   @Override
   public boolean spr_u2440__u2122_/* $VF was: spr⑀™ */(int i, int j, int k) {
      if (k != 0 && k != 1) {
         throw new sprawja("era");
      } else if (i < 1 || i > 9999) {
         throw new sprawja("year");
      } else if (j >= 1 && j <= 12) {
         return false;
      } else {
         throw new sprawja("month");
      }
   }

   @Override
   public sprgtja spr_u21A0__u2122_/* $VF was: spr↠™ */(int i, int j, int k, int l, int i1, int j1, int k1, int l1) {
      if (l1 != 0 && l1 != 1) {
         throw new sprawja("era");
      } else {
         return new sprgtja(i, j, k, l, i1, j1, k1);
      }
   }

   @Override
   public int spr_u2019__u2122_/* $VF was: spr’™ */(int i, int j) {
      if (j != 0 && j != 1) {
         throw new sprawja("era");
      } else if (i >= 1 && i <= 9999) {
         return i % 4 == 0 && (i % 100 != 0 || i % 400 == 0) ? 366 : 365;
      } else {
         throw new sprawja("year");
      }
   }

   @Override
   public int[] spr_u222B__u2326__uFEFF__u2014_/* $VF was: spr∫⌦﻿— */() {
      return new int[]{1};
   }

   @Override
   public int spr_u21C6__u232B__uFEFF__u2014_/* $VF was: spr⇆⌫﻿— */() {
      return 1;
   }
}
