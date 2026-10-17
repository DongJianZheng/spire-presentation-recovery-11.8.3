package com.spire.presentation.packages;

@sprrsa
public class sprajja extends sprwcja {
   public static final int spr_u2026_ = 1;
   public int spr_u203C_ = 9999;

   @Override
   public sprgtja spr_u2545__u2122_/* $VF was: spr╅™ */(sprgtja sprgtja, int i) {
      if (i >= -120000 && i <= 120000) {
         int j = spr_u2512__u232B__uFEFF__u2014_/* $VF was: spr┒⌫﻿— */(sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */(), 0);
         int k = spr_u2512__u232B__uFEFF__u2014_/* $VF was: spr┒⌫﻿— */(sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */(), 2);
         int l = spr_u2512__u232B__uFEFF__u2014_/* $VF was: spr┒⌫﻿— */(sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */(), 3);
         int i1;
         int l1;
         if ((i1 = k - 1 + i) < 0) {
            k = 12 + (i1 + 1) % 12;
            l1 = j = j + (i1 - 11) / 12;
         } else {
            k = i1 % 12 + 1;
            l1 = j = j + i1 / 12;
         }

         int[] aint;
         int j1 = (l1 % 4 != 0 || j % 100 == 0 && j % 400 != 0 ? (aint = sprcsda.spr_u2031_) : (aint = sprcsda.spr_u201D_))[k] - aint[k - 1];
         if (l > j1) {
            l = j1;
         }

         long k1;
         sprcsda.spr_u2449__u2122_/* $VF was: spr⑉™ */(
            k1 = spr_u25A7__u2122_/* $VF was: spr▧™ */(j, k, l) + sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */() % 864000000000L,
            this.spr_u322D__u20DF__u2326__uFEFF__u2014_/* $VF was: spr㈭⃟⌦﻿— */(),
            this.spr_u2242__u232B__uFEFF__u2014_/* $VF was: spr≂⌫﻿— */()
         );
         return new sprgtja(k1);
      } else {
         throw new sprawja(sprnkb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004k\u0007p\u0001w"));
      }
   }

   @Override
   public Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      sprajja sprajja = new sprajja();
      sprajja.spr_u322C__u20DD__u2326__uFEFF__u2014_/* $VF was: spr㈬⃝⌦﻿— */(this.spr_u2587__u2326__uFEFF__u2014_/* $VF was: spr▇⌦﻿— */());
      return sprajja;
   }

   public static void spr_u250C__u232C__uFEFF__u2014_/* $VF was: spr┌⌬﻿— */(int i) {
      if (i < 1 || i > 12) {
         throw new sprawja("month");
      }
   }

   @Override
   public int spr_u2555__u215F_/* $VF was: spr╕⅟ */(sprgtja sprgtja) {
      return 1;
   }

   public static void spr_u2120__u232B__uFEFF__u2014_/* $VF was: spr℠⌫﻿— */(int i, int j, int k) {
      if (i == 1 && j == 1 && k < 3) {
         throw new sprawja(null);
      } else {
         int[] aint = i % 4 == 0 ? sprcsda.spr_u201D_ : sprcsda.spr_u2031_;
         int l = aint[j] - aint[j - 1];
         if (k < 1 || k > l) {
            throw new sprawja("day");
         }
      }
   }

   @Override
   public int spr_u2504__u232B__uFEFF__u2014_/* $VF was: spr┄⌫﻿— */(int i) {
      if (i > this.spr_u203C_) {
         throw new sprawja("year");
      } else {
         return super.spr_u2504__u232B__uFEFF__u2014_/* $VF was: spr┄⌫﻿— */(i);
      }
   }

   @Override
   public sprgtja spr_u2242__u232B__uFEFF__u2014_/* $VF was: spr≂⌫﻿— */() {
      return sprgtja.spr_u250C_.spr_u215C__u2530_/* $VF was: spr⅜┰ */();
   }

   @Override
   public int spr_u252A__u215F_/* $VF was: spr┪⅟ */(sprgtja sprgtja) {
      return spr_u2512__u232B__uFEFF__u2014_/* $VF was: spr┒⌫﻿— */(sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */(), 3);
   }

   @Override
   public int[] spr_u222B__u2326__uFEFF__u2014_/* $VF was: spr∫⌦﻿— */() {
      return new int[]{1};
   }

   @Override
   public int spr_u2587__u2326__uFEFF__u2014_/* $VF was: spr▇⌦﻿— */() {
      return 2029;
   }

   @Override
   public int spr_u25D1__u215F_/* $VF was: spr◑⅟ */(int i, int j) {
      this.spr_u2580__u2326__uFEFF__u2014_/* $VF was: spr▀⌦﻿— */(i, j);
      return 0;
   }

   public void spr_u2580__u2326__uFEFF__u2014_/* $VF was: spr▀⌦﻿— */(int i, int j) {
      spr_u2554__u2326__uFEFF__u2014_/* $VF was: spr╔⌦﻿— */(j);
      if (i <= 0 || i > this.spr_u203C_) {
         throw new sprawja("year");
      }
   }

   public static long spr_u25A7__u2122_/* $VF was: spr▧™ */(int i, int j, int k) {
      int[] aint = 0 != i % 4 ? sprcsda.spr_u2031_ : sprcsda.spr_u201D_;
      int l;
      int i1 = (l = i - 1) * 365 + l / 4 + aint[j - 1] + k - 1;
      return 864000000000L * (i1 - 2);
   }

   @Override
   public int spr_u2556__u2122_/* $VF was: spr╖™ */(sprgtja sprgtja) {
      return spr_u2512__u232B__uFEFF__u2014_/* $VF was: spr┒⌫﻿— */(sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */(), 1);
   }

   @Override
   public sprgtja spr_u21A0__u2122_/* $VF was: spr↠™ */(int i, int j, int k, int l, int i1, int j1, int k1, int l1) {
      this.spr_u2580__u2326__uFEFF__u2014_/* $VF was: spr▀⌦﻿— */(i, l1);
      spr_u250C__u232C__uFEFF__u2014_/* $VF was: spr┌⌬﻿— */(j);
      spr_u2120__u232B__uFEFF__u2014_/* $VF was: spr℠⌫﻿— */(i, j, k);
      if (k1 < 0 || k1 >= 1000) {
         throw new sprawja(sprdoha.spr_u2156__u201C_/* $VF was: spr⅖“ */("\rK\fN\tQ\u0005A\u000fL\u0004"));
      } else if (l >= 0 && l < 24 && i1 >= 0 && i1 < 60 && j1 >= 0 && j1 < 60) {
         sprfoha sprfoha = new sprfoha(0, l, i1, j1, k1);
         return new sprgtja(spr_u25A7__u2122_/* $VF was: spr▧™ */(i, j, k) + sprfoha.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */());
      } else {
         throw new sprawja(sprnkb.spr_u2156__u201C_/* $VF was: spr⅖“ */("(v\u000eq\u0004a\u0007p&q\u001dK\u000fV\bj\u000ea6F\b`!k\u001cv$m\u0007q\u001da:a\nk\u0007`"));
      }
   }

   @Override
   public sprgtja spr_u322D__u20DF__u2326__uFEFF__u2014_/* $VF was: spr㈭⃟⌦﻿— */() {
      return sprgtja.spr_u2042_.spr_u215C__u2530_/* $VF was: spr⅜┰ */();
   }

   public sprajja() {
      super.spr_u2031_ = 2029;
   }

   public static void spr_u2554__u2326__uFEFF__u2014_/* $VF was: spr╔⌦﻿— */(int i) {
      if (i != 0 && i != 1) {
         throw new sprawja("era");
      }
   }

   @Override
   public int spr_u2536__u215F_/* $VF was: spr┶⅟ */(int i, int j) {
      this.spr_u2580__u2326__uFEFF__u2014_/* $VF was: spr▀⌦﻿— */(i, j);
      return 12;
   }

   @Override
   public int spr_u2525__u2122_/* $VF was: spr┥™ */(sprgtja sprgtja) {
      return (int)(sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */() / 864000000000L + 1L) % 7;
   }

   @Override
   public int spr_u2585__u215F_/* $VF was: spr▅⅟ */(int i, int j, int k) {
      this.spr_u2580__u2326__uFEFF__u2014_/* $VF was: spr▀⌦﻿— */(i, k);
      spr_u250C__u232C__uFEFF__u2014_/* $VF was: spr┌⌬﻿— */(j);
      int[] aint = i % 4 == 0 ? sprcsda.spr_u201D_ : sprcsda.spr_u2031_;
      return aint[j] - aint[j - 1];
   }

   @Override
   public int spr_u2510__u2122_/* $VF was: spr┐™ */(sprgtja sprgtja) {
      return spr_u2512__u232B__uFEFF__u2014_/* $VF was: spr┒⌫﻿— */(sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */(), 2);
   }

   public static int spr_u2512__u232B__uFEFF__u2014_/* $VF was: spr┒⌫﻿— */(long i, int j) {
      int k;
      int l = (k = (int)((i + 1728000000000L) / 864000000000L)) / 1461;
      int i1;
      if ((i1 = (k = k - l * 1461) / 365) == 4) {
         i1 = 3;
      }

      if (j == 0) {
         return l * 4 + i1 + 1;
      }

      k -= i1 * 365;
      if (j == 1) {
         return k + 1;
      }

      int[] aint = i1 == 3 ? sprcsda.spr_u201D_ : sprcsda.spr_u2031_;
      int j1 = k >> 6;

      for (int k1 = k; k1 >= aint[j1]; j1++) {
         k1 = k;
      }

      return j == 2 ? j1 : k - aint[j1 - 1] + 1;
   }

   @Override
   public void spr_u322C__u20DD__u2326__uFEFF__u2014_/* $VF was: spr㈬⃝⌦﻿— */(int i) {
      super.spr_u201C__u2326__uFEFF__u2014_/* $VF was: spr“⌦﻿— */();
      if (i >= 99 && i <= this.spr_u203C_) {
         super.spr_u2031_ = i;
      } else {
         throw new sprawja("year");
      }
   }

   @Override
   public boolean spr_u3181__u215F_/* $VF was: sprㆁ⅟ */(int i, int j, int k, int l) {
      spr_u250C__u232C__uFEFF__u2014_/* $VF was: spr┌⌬﻿— */(j);
      spr_u2120__u232B__uFEFF__u2014_/* $VF was: spr℠⌫﻿— */(i, j, k);
      return this.spr_uFEFF__u2014__u2122_/* $VF was: spr﻿—™ */(i, l) && j == 2 && k == 29;
   }

   @Override
   public int spr_u2516__u2122_/* $VF was: spr┖™ */(sprgtja sprgtja) {
      return spr_u2512__u232B__uFEFF__u2014_/* $VF was: spr┒⌫﻿— */(sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */(), 0);
   }

   @Override
   public sprgtja spr_u322F__u20E0__u215F_/* $VF was: spr㈯⃠⅟ */(sprgtja sprgtja, int i) {
      return this.spr_u2545__u2122_/* $VF was: spr╅™ */(sprgtja, i * 12);
   }

   @Override
   public int spr_u21C6__u232B__uFEFF__u2014_/* $VF was: spr⇆⌫﻿— */() {
      return 1;
   }

   @Override
   public int spr_u2019__u2122_/* $VF was: spr’™ */(int i, int j) {
      return !this.spr_uFEFF__u2014__u2122_/* $VF was: spr﻿—™ */(i, j) ? 365 : 366;
   }

   @Override
   public int spr_u2502__u232B__uFEFF__u2014_/* $VF was: spr│⌫﻿— */() {
      return 1;
   }

   @Override
   public boolean spr_u2440__u2122_/* $VF was: spr⑀™ */(int i, int j, int k) {
      this.spr_u2580__u2326__uFEFF__u2014_/* $VF was: spr▀⌦﻿— */(i, k);
      spr_u250C__u232C__uFEFF__u2014_/* $VF was: spr┌⌬﻿— */(j);
      return false;
   }

   @Override
   public boolean spr_uFEFF__u2014__u2122_/* $VF was: spr﻿—™ */(int i, int j) {
      this.spr_u2580__u2326__uFEFF__u2014_/* $VF was: spr▀⌦﻿— */(i, j);
      return i % 4 == 0;
   }
}
