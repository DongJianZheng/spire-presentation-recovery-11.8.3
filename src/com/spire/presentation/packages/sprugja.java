package com.spire.presentation.packages;


import com.spire.presentation.packages.sprawja;
import com.spire.presentation.packages.sprbim;
import com.spire.presentation.packages.sprcsda;
import com.spire.presentation.packages.spreica;
import com.spire.presentation.packages.sprgtja;
import com.spire.presentation.packages.sprirp;
import com.spire.presentation.packages.sprrsa;
import com.spire.presentation.packages.sprwcja;
@sprrsa
public class sprugja extends sprwcja {
   public static sprgtja spr_u201C_ = sprgtja.spr_u250C_.spr_u215C__u2530_/* $VF was: spr⅜┰ */();
   public static int[] spr_u2018_;
   public static int[] spr_u2020_;
   public static sprgtja spr_u2026_ = new sprgtja(622, 3, 21);
   public static final int spr_u203C_ = 1;

   @Override
   public int spr_u2556__u2122_/* $VF was: spr╖™ */(sprgtja sprgtja) {
      return this.spr_u2512__u232B__uFEFF__u2014_/* $VF was: spr┒⌫﻿— */(sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */(), 1);
   }

   @Override
   public int spr_u2504__u232B__uFEFF__u2014_/* $VF was: spr┄⌫﻿— */(int i) {
      if (i < 100) {
         return super.spr_u2504__u232B__uFEFF__u2014_/* $VF was: spr┄⌫﻿— */(i);
      } else if (i > 9378) {
         throw new sprawja("year");
      } else {
         return i;
      }
   }

   public static void spr_u2157__u215F_/* $VF was: spr⅗⅟ */(long i) {
      if (i > spr_u201C_.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */() || i < spr_u2026_.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */()) {
         throw new sprawja("time");
      }
   }

   @Override
   public int[] spr_u222B__u2326__uFEFF__u2014_/* $VF was: spr∫⌦﻿— */() {
      return new int[]{1};
   }

   static {
      int[] aint = new int[12];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 31;
      aint[2] = 62;
      aint[3] = 93;
      aint[4] = 124;
      aint[5] = 155;
      aint[6] = 186;
      aint[7] = 216;
      aint[8] = 246;
      aint[9] = 276;
      aint[10] = 306;
      aint[11] = 336;
      spr_u2020_ = aint;
      aint = new int[33];
      flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 0;
      aint[3] = 0;
      aint[4] = 0;
      aint[5] = 1;
      aint[6] = 0;
      aint[7] = 0;
      aint[8] = 0;
      aint[9] = 1;
      aint[10] = 0;
      aint[11] = 0;
      aint[12] = 0;
      aint[13] = 1;
      aint[14] = 0;
      aint[15] = 0;
      aint[16] = 0;
      aint[17] = 1;
      aint[18] = 0;
      aint[19] = 0;
      aint[20] = 0;
      aint[21] = 0;
      aint[22] = 1;
      aint[23] = 0;
      aint[24] = 0;
      aint[25] = 0;
      aint[26] = 1;
      aint[27] = 0;
      aint[28] = 0;
      aint[29] = 0;
      aint[30] = 1;
      aint[31] = 0;
      aint[32] = 0;
      spr_u2018_ = aint;
   }

   @Override
   public boolean spr_u3181__u215F_/* $VF was: sprㆁ⅟ */(int i, int j, int k, int l) {
      int i1 = this.spr_u2585__u215F_/* $VF was: spr▅⅟ */(i, j, l);
      if (k > i1 || k < 1) {
         throw new sprawja("day");
      } else {
         return k == 30 && j == 12 && this.spr_uFEFF__u2014__u2122_/* $VF was: spr﻿—™ */(i, l);
      }
   }

   @Override
   public sprgtja spr_u21A0__u2122_/* $VF was: spr↠™ */(int i, int j, int k, int l, int i1, int j1, int k1, int l1) {
      int i2 = this.spr_u2585__u215F_/* $VF was: spr▅⅟ */(i, j, l1);
      if (k <= i2 && k >= 1) {
         long j2;
         if ((j2 = this.spr_u2535__u232B__uFEFF__u2014_/* $VF was: spr┵⌫﻿— */(i, j, k)) >= 0L) {
            return new sprgtja(j2 * 864000000000L + sprwcja.spr_u222C__u232B__uFEFF__u2014_/* $VF was: spr∬⌫﻿— */(l, i1, j1, k1));
         } else {
            throw new sprawja(null);
         }
      } else {
         throw new sprawja("day");
      }
   }

   @Override
   public sprgtja spr_u2545__u2122_/* $VF was: spr╅™ */(sprgtja sprgtja, int i) {
      if (i >= -120000 && i <= 120000) {
         int j = this.spr_u2512__u232B__uFEFF__u2014_/* $VF was: spr┒⌫﻿— */(sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */(), 0);
         int k = this.spr_u2512__u232B__uFEFF__u2014_/* $VF was: spr┒⌫﻿— */(sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */(), 2);
         int l = this.spr_u2512__u232B__uFEFF__u2014_/* $VF was: spr┒⌫﻿— */(sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */(), 3);
         int i1;
         sprugja sprugja;
         if ((i1 = k - 1 + i) < 0) {
            k = 12 + (i1 + 1) % 12;
            j += (i1 - 11) / 12;
            sprugja = this;
         } else {
            k = i1 % 12 + 1;
            j += i1 / 12;
            sprugja = this;
         }

         int j1 = sprugja.spr_u2514__u2326__uFEFF__u2014_/* $VF was: spr└⌦﻿— */(j, k);
         if (l > j1) {
            l = j1;
         }

         long k1;
         sprcsda.spr_u2449__u2122_/* $VF was: spr⑉™ */(
            k1 = 864000000000L * this.spr_u2535__u232B__uFEFF__u2014_/* $VF was: spr┵⌫﻿— */(j, k, l) + sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */() % 864000000000L,
            this.spr_u322D__u20DF__u2326__uFEFF__u2014_/* $VF was: spr㈭⃟⌦﻿— */(),
            this.spr_u2242__u232B__uFEFF__u2014_/* $VF was: spr≂⌫﻿— */()
         );
         return new sprgtja(k1);
      } else {
         throw new sprawja(sprirp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\b$\u000b?\r8"));
      }
   }

   @Override
   public boolean spr_u2440__u2122_/* $VF was: spr⑀™ */(int i, int j, int k) {
      spr_u2019__u232B__uFEFF__u2014_/* $VF was: spr’⌫﻿— */(i, j, k);
      return false;
   }

   public int spr_u2512__u232B__uFEFF__u2014_/* $VF was: spr┒⌫﻿— */(long i, int j) {
      spr_u2157__u215F_/* $VF was: spr⅗⅟ */(i);
      long k = i / 864000000000L + 1L;
      int l = (int)(33L * (k - 226894L) / 12053L) + 1;
      long i1 = this.spr_u258D__u232C__uFEFF__u2014_/* $VF was: spr▍⌬﻿— */(l);
      long j1 = this.spr_u2019__u2122_/* $VF was: spr’™ */(l, 0);
      int i2;
      if (k < i1) {
         l--;
         i1 -= j1;
         i2 = j;
      } else if (k == i1) {
         l--;
         i1 -= this.spr_u2019__u2122_/* $VF was: spr’™ */(l, 0);
         i2 = j;
      } else {
         if (k > i1 + j1) {
            l++;
            i1 += j1;
         }

         i2 = j;
      }

      if (i2 == 0) {
         return l;
      }

      k -= i1;
      if (j == 1) {
         return (int)k;
      }

      int k1;
      i2 = k1 = 0;

      while (i2 < 12 && k > spr_u2020_[k1]) {
         i2 = ++k1;
      }

      if (j != 2) {
         int l1 = (int)k - spr_u2020_[k1 - 1];
         if (j != 3) {
            throw new spreica(
               sprbim.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "8\n\u0007\u0005\u001d\r\u0015+\u0001\u0001\u0003\u0005\u0005\r\u001e\n. \u0010\u0010\u00140\u0018\t\u00144\u0010\u0016\u0002\r\u001f\u0003"
               )
            );
         } else {
            return l1;
         }
      } else {
         return k1;
      }
   }

   @Override
   public int spr_u2536__u215F_/* $VF was: spr┶⅟ */(int i, int j) {
      spr_u2580__u2326__uFEFF__u2014_/* $VF was: spr▀⌦﻿— */(i, j);
      return i != 9378 ? 12 : 10;
   }

   @Override
   public int spr_u25D1__u215F_/* $VF was: spr◑⅟ */(int i, int j) {
      spr_u2580__u2326__uFEFF__u2014_/* $VF was: spr▀⌦﻿— */(i, j);
      return 0;
   }

   @Override
   public int spr_u2510__u2122_/* $VF was: spr┐™ */(sprgtja sprgtja) {
      return this.spr_u2512__u232B__uFEFF__u2014_/* $VF was: spr┒⌫﻿— */(sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */(), 2);
   }

   public static void spr_u2554__u2326__uFEFF__u2014_/* $VF was: spr╔⌦﻿— */(int i) {
      if (i != 0 && i != 1) {
         throw new sprawja("era");
      }
   }

   @Override
   public int spr_u2019__u2122_/* $VF was: spr’™ */(int i, int j) {
      spr_u2580__u2326__uFEFF__u2014_/* $VF was: spr▀⌦﻿— */(i, j);
      if (i != 9378) {
         return this.spr_uFEFF__u2014__u2122_/* $VF was: spr﻿—™ */(i, 0) ? 366 : 365;
      } else {
         return spr_u2020_[9] + 10;
      }
   }

   @Override
   public int spr_u2502__u232B__uFEFF__u2014_/* $VF was: spr│⌫﻿— */() {
      return 1;
   }

   @Override
   public Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      sprugja sprugja = new sprugja();
      sprugja.spr_u322C__u20DD__u2326__uFEFF__u2014_/* $VF was: spr㈬⃝⌦﻿— */(this.spr_u2587__u2326__uFEFF__u2014_/* $VF was: spr▇⌦﻿— */());
      return sprugja;
   }

   @Override
   public int spr_u2516__u2122_/* $VF was: spr┖™ */(sprgtja sprgtja) {
      return this.spr_u2512__u232B__uFEFF__u2014_/* $VF was: spr┒⌫﻿— */(sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */(), 0);
   }

   public static void spr_u2019__u232B__uFEFF__u2014_/* $VF was: spr’⌫﻿— */(int i, int j, int k) {
      spr_u2580__u2326__uFEFF__u2014_/* $VF was: spr▀⌦﻿— */(i, k);
      if (i == 9378 && j > 10) {
         throw new sprawja("month");
      } else if (j > 12 || j < 1) {
         throw new sprawja("month");
      }
   }

   @Override
   public int spr_u2585__u215F_/* $VF was: spr▅⅟ */(int i, int j, int k) {
      spr_u2019__u232B__uFEFF__u2014_/* $VF was: spr’⌫﻿— */(i, j, k);
      if (i == 9378 && j == 10) {
         return 10;
      } else if (j != 12) {
         return j <= 6 ? 31 : 30;
      } else {
         return this.spr_uFEFF__u2014__u2122_/* $VF was: spr﻿—™ */(i, 0) ? 30 : 29;
      }
   }

   @Override
   public int spr_u252A__u215F_/* $VF was: spr┪⅟ */(sprgtja sprgtja) {
      return this.spr_u2512__u232B__uFEFF__u2014_/* $VF was: spr┒⌫﻿— */(sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */(), 3);
   }

   @Override
   public int spr_u2525__u2122_/* $VF was: spr┥™ */(sprgtja sprgtja) {
      return (int)(1L + sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */() / 864000000000L) % 7;
   }

   @Override
   public int spr_u2555__u215F_/* $VF was: spr╕⅟ */(sprgtja sprgtja) {
      spr_u2157__u215F_/* $VF was: spr⅗⅟ */(sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */());
      return 1;
   }

   @Override
   public sprgtja spr_u322F__u20E0__u215F_/* $VF was: spr㈯⃠⅟ */(sprgtja sprgtja, int i) {
      return this.spr_u2545__u2122_/* $VF was: spr╅™ */(sprgtja, i * 12);
   }

   @Override
   public sprgtja spr_u2242__u232B__uFEFF__u2014_/* $VF was: spr≂⌫﻿— */() {
      return spr_u201C_;
   }

   public static void spr_u2580__u2326__uFEFF__u2014_/* $VF was: spr▀⌦﻿— */(int i, int j) {
      spr_u2554__u2326__uFEFF__u2014_/* $VF was: spr╔⌦﻿— */(j);
      if (9378 < i || i < 1) {
         throw new sprawja("year");
      }
   }

   @Override
   public sprgtja spr_u322D__u20DF__u2326__uFEFF__u2014_/* $VF was: spr㈭⃟⌦﻿— */() {
      return spr_u2026_;
   }

   @Override
   public boolean spr_uFEFF__u2014__u2122_/* $VF was: spr﻿—™ */(int i, int j) {
      spr_u2580__u2326__uFEFF__u2014_/* $VF was: spr▀⌦﻿— */(i, j);
      return spr_u2018_[i % 33] == 1;
   }

   @Override
   public int spr_u2587__u2326__uFEFF__u2014_/* $VF was: spr▇⌦﻿— */() {
      if (super.spr_u2031_ == -1) {
         super.spr_u2031_ = 1410;
      }

      return super.spr_u2031_;
   }

   @Override
   public int spr_u21C6__u232B__uFEFF__u2014_/* $VF was: spr⇆⌫﻿— */() {
      return 1;
   }

   @Override
   public void spr_u322C__u20DD__u2326__uFEFF__u2014_/* $VF was: spr㈬⃝⌦﻿— */(int i) {
      super.spr_u201C__u2326__uFEFF__u2014_/* $VF was: spr“⌦﻿— */();
      if (i >= 99 && i <= 9378) {
         super.spr_u2031_ = i;
      } else {
         throw new sprawja("value");
      }
   }

   private /* synthetic */ long spr_u2535__u232B__uFEFF__u2014_(int arg0, int arg1, int arg2) {
        if (arg0 < 1 || arg0 > 9378 || arg1 < 1 || arg1 > 12) {
            throw new sprawja(null);
        }
        return this.spr_u258D__u232C__uFEFF__u2014_(arg0) + (long)spr_u2020_[arg1 - 1] + (long)arg2 - 1L;
    }

   private /* synthetic */ long spr_u258D__u232C__uFEFF__u2014_(int arg0) {
        int n = (arg0 - 1) / 33;
        int n2 = (arg0 - 1) % 33;
        long l = (long)n * 12053L + 226894L;
        int n3 = n2;
        while (n3 > 0) {
            l += 365L;
            if (this.spr_uFEFF__u2014__u2122_(n2, 0)) {
                ++l;
            }
            n3 = --n2;
        }
        return l;
    }
}
