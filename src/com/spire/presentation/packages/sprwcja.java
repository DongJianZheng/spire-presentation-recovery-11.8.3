package com.spire.presentation.packages;

@sprrsa
public abstract class sprwcja implements sprkq, Cloneable {
   private boolean spr_u203C_;
   public static int spr_u201D_ = 0;
   public int spr_u2031_ = -1;

   public abstract sprgtja spr_u322F__u20E0__u215F_/* $VF was: spr㈯⃠⅟ */(sprgtja sprgtja, int i);

   public abstract int spr_u2585__u215F_/* $VF was: spr▅⅟ */(int i, int j, int k);

   public int spr_u222E__u2326__uFEFF__u2014_/* $VF was: spr∮⌦﻿— */(sprgtja sprgtja, int i, int j, int k) {
      int l = this.spr_u2556__u2122_/* $VF was: spr╖™ */(sprgtja) - 1;
      int i1 = this.spr_u2525__u2122_/* $VF was: spr┥™ */(sprgtja) - l % 7;
      int j1;
      if ((j1 = (j - i1 + 14) % 7) != 0 && j1 >= k) {
         j1 -= 7;
      }

      int k1;
      return (k1 = l - j1) >= 0 ? k1 / 7 + 1 : this.spr_u222E__u2326__uFEFF__u2014_/* $VF was: spr∮⌦﻿— */(sprgtja.spr_u2519__u2440__uFEFF__u2014_/* $VF was: spr┙⑀﻿— */(-(l + 1)), i, j, k);
   }

   public abstract int spr_u2510__u2122_/* $VF was: spr┐™ */(sprgtja sprgtja);

   public int spr_u2587__u2326__uFEFF__u2014_/* $VF was: spr▇⌦﻿— */() {
      return this.spr_u2031_;
   }

   public boolean spr_u21C6__u2326__uFEFF__u2014_/* $VF was: spr⇆⌦﻿— */(int i, int j, int k) {
      return this.spr_u232C__u2122_/* $VF was: spr⌬™ */(i, k) && j >= 1 && j <= this.spr_u2536__u215F_/* $VF was: spr┶⅟ */(i, k);
   }

   public abstract int spr_u2556__u2122_/* $VF was: spr╖™ */(sprgtja sprgtja);

   public sprgtja spr_u2446__u2326__uFEFF__u2014_/* $VF was: spr⑆⌦﻿— */(sprgtja sprgtja, int i) {
      return this.spr_u2586__u2326__uFEFF__u2014_/* $VF was: spr▆⌦﻿— */(sprgtja, i, 1000);
   }

   public abstract sprgtja spr_u2545__u2122_/* $VF was: spr╅™ */(sprgtja sprgtja, int i);

   public static long spr_u222C__u232B__uFEFF__u2014_/* $VF was: spr∬⌫﻿— */(int i, int j, int k, int l) {
      if (i < 0 || i >= 24 || j < 0 || j >= 60 || k < 0 || k >= 60) {
         throw new sprawja(null);
      } else if (l >= 0 && l < 1000) {
         return spr_u2513__u2326__uFEFF__u2014_/* $VF was: spr┓⌦﻿— */(i, j, k) + l * 10000L;
      } else {
         throw new sprawja(sprkxy.spr_u2156__u201C_/* $VF was: spr⅖“ */("A @%E:I*C'H"));
      }
   }

   public int spr_u25D1__u215F_/* $VF was: spr◑⅟ */(int i, int j) {
      if (this.spr_uFEFF__u2014__u2122_/* $VF was: spr﻿—™ */(i, j)) {
         int k = this.spr_u2536__u215F_/* $VF was: spr┶⅟ */(i, j);

         int l;
         for (int i1 = l = 1; i1 <= k; i1 = ++l) {
            if (this.spr_u2440__u2122_/* $VF was: spr⑀™ */(i, l, j)) {
               return l;
            }
         }
      }

      return 0;
   }

   public sprgtja spr_u322D__u20DF__u2326__uFEFF__u2014_/* $VF was: spr㈭⃟⌦﻿— */() {
      return sprgtja.spr_u2042_.spr_u215C__u2530_/* $VF was: spr⅜┰ */();
   }

   public sprgtja spr_u2586__u2326__uFEFF__u2014_/* $VF was: spr▆⌦﻿— */(sprgtja sprgtja, double d0, int i) {
      long j;
      if ((j = (long)(d0 * i + (d0 >= 0.0 ? 0.5 : -0.5))) > -315537897600000L && j < 315537897600000L) {
         long k;
         sprcsda.spr_u2449__u2122_/* $VF was: spr⑉™ */(
            k = sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */() + j * 10000L, this.spr_u322D__u20DF__u2326__uFEFF__u2014_/* $VF was: spr㈭⃟⌦﻿— */(), this.spr_u2242__u232B__uFEFF__u2014_/* $VF was: spr≂⌫﻿— */()
         );
         return new sprgtja(k);
      } else {
         throw new sprawja("value");
      }
   }

   public abstract boolean spr_uFEFF__u2014__u2122_/* $VF was: spr﻿—™ */(int i, int j);

   public abstract sprgtja spr_u21A0__u2122_/* $VF was: spr↠™ */(int i, int j, int k, int l, int i1, int j1, int k1, int l1);

   public int spr_u2502__u2326__uFEFF__u2014_/* $VF was: spr│⌦﻿— */(int i) {
      return this.spr_u25D1__u215F_/* $VF was: spr◑⅟ */(i, 0);
   }

   public abstract int spr_u21C6__u232B__uFEFF__u2014_/* $VF was: spr⇆⌫﻿— */();

   public sprgtja spr_u2242__u232B__uFEFF__u2014_/* $VF was: spr≂⌫﻿— */() {
      return sprgtja.spr_u250C_.spr_u215C__u2530_/* $VF was: spr⅜┰ */();
   }

   public sprgtja spr_u2122__u2326__uFEFF__u2014_/* $VF was: spr™⌦﻿— */(sprgtja sprgtja, int i) {
      return this.spr_u2586__u2326__uFEFF__u2014_/* $VF was: spr▆⌦﻿— */(sprgtja, i, 60000);
   }

   public int spr_u232E__u232B__uFEFF__u2014_/* $VF was: spr⌮⌫﻿— */(int i) {
      return this.spr_u2019__u2122_/* $VF was: spr’™ */(i, 0);
   }

   public void spr_u322C__u20DD__u2326__uFEFF__u2014_/* $VF was: spr㈬⃝⌦﻿— */(int i) {
      this.spr_u201C__u2326__uFEFF__u2014_/* $VF was: spr“⌦﻿— */();
      this.spr_u2031_ = i;
   }

   public abstract int spr_u2536__u215F_/* $VF was: spr┶⅟ */(int i, int j);

   public void spr_u250D__u232B__uFEFF__u2014_/* $VF was: spr┍⌫﻿— */(boolean i) {
      this.spr_u203C_ = (boolean)i;
   }

   public boolean spr_u2447__u2326__uFEFF__u2014_/* $VF was: spr⑇⌦﻿— */(int i, int j, int k, int l) {
      return this.spr_u21C6__u2326__uFEFF__u2014_/* $VF was: spr⇆⌦﻿— */(i, j, l) && k >= 1 && k <= this.spr_u2585__u215F_/* $VF was: spr▅⅟ */(i, j, l);
   }

   public sprgtja spr_u2122__u232B__uFEFF__u2014_/* $VF was: spr™⌫﻿— */(sprgtja sprgtja, int i) {
      return this.spr_u2586__u2326__uFEFF__u2014_/* $VF was: spr▆⌦﻿— */(sprgtja, i, 3600000);
   }

   public int spr_u2504__u232B__uFEFF__u2014_/* $VF was: spr┄⌫﻿— */(int i) {
      if (i < 0) {
         throw new sprawja("year");
      } else {
         return i < 100 ? (this.spr_u2587__u2326__uFEFF__u2014_/* $VF was: spr▇⌦﻿— */() / 100 - (i > this.spr_u2587__u2326__uFEFF__u2014_/* $VF was: spr▇⌦﻿— */() % 100 ? 1 : 0)) * 100 + i : i;
      }
   }

   public abstract int spr_u2525__u2122_/* $VF was: spr┥™ */(sprgtja sprgtja);

   @Override
   public Object clone() {
      sprwcja sprwcja = (sprwcja)this.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
      sprwcja.spr_u250D__u232B__uFEFF__u2014_/* $VF was: spr┍⌫﻿— */(false);
      return sprwcja;
   }

   public boolean spr_u2590__u2326__uFEFF__u2014_/* $VF was: spr▐⌦﻿— */() {
      return this.spr_u203C_;
   }

   public abstract int spr_u2516__u2122_/* $VF was: spr┖™ */(sprgtja sprgtja);

   public abstract boolean spr_u3181__u215F_/* $VF was: sprㆁ⅟ */(int i, int j, int k, int l);

   public int spr_u322E__u20DE__u215F_/* $VF was: spr㈮⃞⅟ */(sprgtja sprgtja, int i, int j) {
      if (j >= 0 && j <= 6) {
         switch (i) {
            case 0:

               return this.spr_u232C__u232B__uFEFF__u2014_/* $VF was: spr⌬⌫﻿— */(sprgtja, j);
            case 1:
               return this.spr_u222E__u2326__uFEFF__u2014_/* $VF was: spr∮⌦﻿— */(sprgtja, i, j, 7);
            case 2:
               return this.spr_u222E__u2326__uFEFF__u2014_/* $VF was: spr∮⌦﻿— */(sprgtja, i, j, 4);
            default:
               throw new sprawja("rule");
         }
      } else {
         throw new sprawja(sprfib.spr_u2156__u201C_/* $VF was: spr⅖“ */("*(>28\u0005-8\u0003'\u001b$)*"));
      }
   }

   public int spr_u2553__u2326__uFEFF__u2014_/* $VF was: spr╓⌦﻿— */(sprgtja sprgtja) {
      return (int)(sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */() / 600000000L % 60L);
   }

   public boolean spr_u2555__u2326__uFEFF__u2014_/* $VF was: spr╕⌦﻿— */(int i, int j) {
      return this.spr_u2440__u2122_/* $VF was: spr⑀™ */(i, j, 0);
   }

   public sprgtja spr_u258C__u2326__uFEFF__u2014_/* $VF was: spr▌⌦﻿— */(sprgtja sprgtja, double d0) {
      return this.spr_u2586__u2326__uFEFF__u2014_/* $VF was: spr▆⌦﻿— */(sprgtja, d0, 1);
   }

   public boolean spr_u232C__u2122_/* $VF was: spr⌬™ */(int i, int j) {
      return i >= this.spr_u2516__u2122_/* $VF was: spr┖™ */(this.spr_u322D__u20DF__u2326__uFEFF__u2014_/* $VF was: spr㈭⃟⌦﻿— */())
         && i <= this.spr_u2516__u2122_/* $VF was: spr┖™ */(this.spr_u2242__u232B__uFEFF__u2014_/* $VF was: spr≂⌫﻿— */());
   }

   public boolean spr_u232D__u232B__uFEFF__u2014_/* $VF was: spr⌭⌫﻿— */(int i, int j, int k) {
      return this.spr_u3181__u215F_/* $VF was: sprㆁ⅟ */(i, j, k, 0);
   }

   public boolean spr_u21C7__u2326__uFEFF__u2014_/* $VF was: spr⇇⌦﻿— */(int i) {
      return this.spr_uFEFF__u2014__u2122_/* $VF was: spr﻿—™ */(i, 0);
   }

   public sprgtja spr_u25A2__u2326__uFEFF__u2014_/* $VF was: spr▢⌦﻿— */(sprgtja sprgtja, int i) {
      return this.spr_u2247__u2326__uFEFF__u2014_/* $VF was: spr≇⌦﻿— */(sprgtja, i * 7);
   }

   public abstract boolean spr_u2440__u2122_/* $VF was: spr⑀™ */(int i, int j, int k);

   public abstract int spr_u252A__u215F_/* $VF was: spr┪⅟ */(sprgtja sprgtja);

   public void spr_u201C__u2326__uFEFF__u2014_/* $VF was: spr“⌦﻿— */() {
      if (this.spr_u203C_) {
         throw new spreica(sprkxy.spr_u2156__u201C_/* $VF was: spr⅖“ */("e'Z(@ H\u0006\\,^(X C's\u001bI(H\u0006B%U"));
      }
   }

   public sprgtja spr_u2247__u2326__uFEFF__u2014_/* $VF was: spr≇⌦﻿— */(sprgtja sprgtja, int i) {
      return this.spr_u2586__u2326__uFEFF__u2014_/* $VF was: spr▆⌦﻿— */(sprgtja, i, 86400000);
   }

   public abstract int spr_u2555__u215F_/* $VF was: spr╕⅟ */(sprgtja sprgtja);

   public static long spr_u2513__u2326__uFEFF__u2014_/* $VF was: spr┓⌦﻿— */(int i, int j, int k) {
      long l;
      if ((l = i * 3600L + j * 60L + k) <= 922337203685L && l >= -922337203685L) {
         return l * 10000000L;
      } else {
         throw new sprawja(sprfib.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00037)3*-#6\u0013\u0015%,)\u0012< \"\u0015#.\u0000.\"&"));
      }
   }

   public static sprwcja spr_u2120__u2326__uFEFF__u2014_/* $VF was: spr℠⌦﻿— */(sprwcja sprwcja) {
      if (sprwcja == null) {
         throw new sprkyja(sprkxy.spr_u2156__u201C_/* $VF was: spr⅖“ */("*M%I'H(^"));
      }

      if (sprwcja.spr_u2590__u2326__uFEFF__u2014_/* $VF was: spr▐⌦﻿— */()) {
         return sprwcja;
      }

      sprwcja sprwcjax = (sprwcja)sprwcja.clone();
      sprwcjax.spr_u250D__u232B__uFEFF__u2014_/* $VF was: spr┍⌫﻿— */(true);
      return sprwcjax;
   }

   public int spr_u2584__u2326__uFEFF__u2014_/* $VF was: spr▄⌦﻿— */(int i) {
      return this.spr_u2536__u215F_/* $VF was: spr┶⅟ */(i, 0);
   }

   public int spr_u232C__u232B__uFEFF__u2014_/* $VF was: spr⌬⌫﻿— */(sprgtja sprgtja, int i) {
      int j;
      int k = (j = this.spr_u2556__u2122_/* $VF was: spr╖™ */(sprgtja) - 1) % 7;
      int l = (this.spr_u2525__u2122_/* $VF was: spr┥™ */(sprgtja) - k - i + 14) % 7;
      return (j + l) / 7 + 1;
   }

   public int spr_u2514__u2326__uFEFF__u2014_/* $VF was: spr└⌦﻿— */(int i, int j) {
      return this.spr_u2585__u215F_/* $VF was: spr▅⅟ */(i, j, 0);
   }

   public int spr_u251E__u2326__uFEFF__u2014_/* $VF was: spr┞⌦﻿— */(sprgtja sprgtja) {
      return (int)(sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */() / 36000000000L % 24L);
   }

   public abstract int[] spr_u222B__u2326__uFEFF__u2014_/* $VF was: spr∫⌦﻿— */();

   public int spr_u2502__u232B__uFEFF__u2014_/* $VF was: spr│⌫﻿— */() {
      return 0;
   }

   public int spr_u25A5__u2326__uFEFF__u2014_/* $VF was: spr▥⌦﻿— */(sprgtja sprgtja) {
      return (int)(sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */() / 10000000L % 60L);
   }

   public abstract int spr_u2019__u2122_/* $VF was: spr’™ */(int i, int j);

   public double spr_u2121__u2326__uFEFF__u2014_/* $VF was: spr℡⌦﻿— */(sprgtja sprgtja) {
      return sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */() / 10000L % 1000L;
   }

   public sprgtja spr_u2476__u232B__uFEFF__u2014_/* $VF was: spr⑶⌫﻿— */(int i, int j, int k, int l, int i1, int j1, int k1) {
      return this.spr_u21A0__u2122_/* $VF was: spr↠™ */(i, j, k, l, i1, j1, k1, 0);
   }
}
