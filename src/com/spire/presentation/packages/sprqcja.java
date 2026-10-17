package com.spire.presentation.packages;


import com.spire.presentation.packages.sprawja;
import com.spire.presentation.packages.sprcsda;
import com.spire.presentation.packages.spreica;
import com.spire.presentation.packages.sprgtja;
import com.spire.presentation.packages.sprjlp;
import com.spire.presentation.packages.sprrsa;
import com.spire.presentation.packages.spruhj;
import com.spire.presentation.packages.sprwcja;
@sprrsa
public class sprqcja extends sprwcja {
   public static final int[] spr_u201C_;
   private int spr_u2018_ = 0;
   public static final sprgtja spr_u2020_ = sprgtja.spr_u250C_.spr_u215C__u2530_/* $VF was: spr⅜┰ */();
   public static final sprgtja spr_u2026_ = new sprgtja(622, 7, 18);
   public static final int spr_u203C_ = 1;

   @Override
   public int spr_u2510__u2122_/* $VF was: spr┐™ */(sprgtja sprgtja) {
      return this.spr_u2512__u232B__uFEFF__u2014_/* $VF was: spr┒⌫﻿— */(sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */(), 2);
   }

   @Override
   public boolean spr_uFEFF__u2014__u2122_/* $VF was: spr﻿—™ */(int i, int j) {
      spr_u2580__u2326__uFEFF__u2014_/* $VF was: spr▀⌦﻿— */(i, j);
      return (i * 11 + 14) % 30 < 11;
   }

   @Override
   public int spr_u2587__u2326__uFEFF__u2014_/* $VF was: spr▇⌦﻿— */() {
      if (super.spr_u2031_ == -1) {
         super.spr_u2031_ = 1451;
      }

      return super.spr_u2031_;
   }

   @Override
   public void spr_u322C__u20DD__u2326__uFEFF__u2014_/* $VF was: spr㈬⃝⌦﻿— */(int i) {
      super.spr_u201C__u2326__uFEFF__u2014_/* $VF was: spr“⌦﻿— */();
      if (i >= 99 && i <= 9666) {
         super.spr_u2031_ = i;
      } else {
         throw new sprawja("value");
      }
   }

   @Override
   public sprgtja spr_u2242__u232B__uFEFF__u2014_/* $VF was: spr≂⌫﻿— */() {
      return spr_u2020_;
   }

   @Override
   public int spr_u2555__u215F_/* $VF was: spr╕⅟ */(sprgtja sprgtja) {
      spr_u2157__u215F_/* $VF was: spr⅗⅟ */(sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */());
      return 1;
   }

   @Override
   public int spr_u2556__u2122_/* $VF was: spr╖™ */(sprgtja sprgtja) {
      return this.spr_u2512__u232B__uFEFF__u2014_/* $VF was: spr┒⌫﻿— */(sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */(), 1);
   }

   public void spr_u2156__u232B__uFEFF__u2014_/* $VF was: spr⅖⌫﻿— */(int i) {
      if (i >= -2 && i <= 2) {
         super.spr_u201C__u2326__uFEFF__u2014_/* $VF was: spr“⌦﻿— */();
         this.spr_u2018_ = i;
      } else {
         throw new sprawja(spruhj.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012\u000f0\u00143'>\f/\u0015.\u000b?\b."));
      }
   }

   @Override
   public Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      sprqcja sprqcja = new sprqcja();
      sprqcja.spr_u2156__u232B__uFEFF__u2014_/* $VF was: spr⅖⌫﻿— */(this.spr_u2247__u232C__uFEFF__u2014_/* $VF was: spr≇⌬﻿— */());
      sprqcja.spr_u322C__u20DD__u2326__uFEFF__u2014_/* $VF was: spr㈬⃝⌦﻿— */(this.spr_u2587__u2326__uFEFF__u2014_/* $VF was: spr▇⌦﻿— */());
      return sprqcja;
   }

   @Override
   public int spr_u2504__u232B__uFEFF__u2014_/* $VF was: spr┄⌫﻿— */(int i) {
      if (i < 100) {
         return super.spr_u2504__u232B__uFEFF__u2014_/* $VF was: spr┄⌫﻿— */(i);
      } else if (i > 9666) {
         throw new sprawja("year");
      } else {
         return i;
      }
   }

   static {
      int[] aint = new int[13];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 30;
      aint[2] = 59;
      aint[3] = 89;
      aint[4] = 118;
      aint[5] = 148;
      aint[6] = 177;
      aint[7] = 207;
      aint[8] = 236;
      aint[9] = 266;
      aint[10] = 295;
      aint[11] = 325;
      aint[12] = 355;
      spr_u201C_ = aint;
   }

   public int spr_u2247__u232C__uFEFF__u2014_/* $VF was: spr≇⌬﻿— */() {
      return this.spr_u2018_;
   }

   @Override
   public sprgtja spr_u2545__u2122_/* $VF was: spr╅™ */(sprgtja sprgtja, int i) {
      if (i >= -120000 && i <= 120000) {
         int j = this.spr_u2512__u232B__uFEFF__u2014_/* $VF was: spr┒⌫﻿— */(sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */(), 0);
         int k = this.spr_u2512__u232B__uFEFF__u2014_/* $VF was: spr┒⌫﻿— */(sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */(), 2);
         int l = this.spr_u2512__u232B__uFEFF__u2014_/* $VF was: spr┒⌫﻿— */(sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */(), 3);
         int i1;
         sprqcja sprqcja;
         if ((i1 = k - 1 + i) < 0) {
            k = 12 + (i1 + 1) % 12;
            j += (i1 - 11) / 12;
            sprqcja = this;
         } else {
            k = i1 % 12 + 1;
            j += i1 / 12;
            sprqcja = this;
         }

         int j1 = sprqcja.spr_u2514__u2326__uFEFF__u2014_/* $VF was: spr└⌦﻿— */(j, k);
         if (l > j1) {
            l = j1;
         }

         long k1;
         sprcsda.spr_u2449__u2122_/* $VF was: spr⑉™ */(
            k1 = this.spr_u2531__u232C__uFEFF__u2014_/* $VF was: spr┱⌬﻿— */(j, k, l) * 864000000000L + sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */() % 864000000000L,
            this.spr_u322D__u20DF__u2326__uFEFF__u2014_/* $VF was: spr㈭⃟⌦﻿— */(),
            this.spr_u2242__u232B__uFEFF__u2014_/* $VF was: spr≂⌫﻿— */()
         );
         return new sprgtja(k1);
      } else {
         throw new sprawja(sprjlp.spr_u2156__u201C_/* $VF was: spr⅖“ */(":19*?-"));
      }
   }

   @Override
   public int spr_u2536__u215F_/* $VF was: spr┶⅟ */(int i, int j) {
      spr_u2580__u2326__uFEFF__u2014_/* $VF was: spr▀⌦﻿— */(i, j);
      return 12;
   }

   @Override
   public int spr_u21C6__u232B__uFEFF__u2014_/* $VF was: spr⇆⌫﻿— */() {
      return 1;
   }

   @Override
   public int spr_u2516__u2122_/* $VF was: spr┖™ */(sprgtja sprgtja) {
      return this.spr_u2512__u232B__uFEFF__u2014_/* $VF was: spr┒⌫﻿— */(sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */(), 0);
   }

   @Override
   public sprgtja spr_u322F__u20E0__u215F_/* $VF was: spr㈯⃠⅟ */(sprgtja sprgtja, int i) {
      return this.spr_u2545__u2122_/* $VF was: spr╅™ */(sprgtja, i * 12);
   }

   @Override
   public int spr_u252A__u215F_/* $VF was: spr┪⅟ */(sprgtja sprgtja) {
      return this.spr_u2512__u232B__uFEFF__u2014_/* $VF was: spr┒⌫﻿— */(sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */(), 3);
   }

   @Override
   public int spr_u25D1__u215F_/* $VF was: spr◑⅟ */(int i, int j) {
      spr_u2580__u2326__uFEFF__u2014_/* $VF was: spr▀⌦﻿— */(i, j);
      return 0;
   }

   @Override
   public boolean spr_u2440__u2122_/* $VF was: spr⑀™ */(int i, int j, int k) {
      spr_u2019__u232B__uFEFF__u2014_/* $VF was: spr’⌫﻿— */(i, j, k);
      return false;
   }

   @Override
   public int[] spr_u222B__u2326__uFEFF__u2014_/* $VF was: spr∫⌦﻿— */() {
      return new int[]{1};
   }

   @Override
   public int spr_u2525__u2122_/* $VF was: spr┥™ */(sprgtja sprgtja) {
      return (int)(sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */() / 864000000000L + 1L) % 7;
   }

   @Override
   public int spr_u2585__u215F_/* $VF was: spr▅⅟ */(int i, int j, int k) {
      spr_u2019__u232B__uFEFF__u2014_/* $VF was: spr’⌫﻿— */(i, j, k);
      if (j == 12) {
         return !this.spr_uFEFF__u2014__u2122_/* $VF was: spr﻿—™ */(i, 0) ? 29 : 30;
      } else {
         return j % 2 != 1 ? 29 : 30;
      }
   }

   @Override
   public boolean spr_u3181__u215F_/* $VF was: sprㆁ⅟ */(int i, int j, int k, int l) {
      int i1 = this.spr_u2585__u215F_/* $VF was: spr▅⅟ */(i, j, l);
      if (k < 1 || k > i1) {
         throw new sprawja("day");
      } else {
         return this.spr_uFEFF__u2014__u2122_/* $VF was: spr﻿—™ */(i, l) && j == 12 && k == 30;
      }
   }

   @Override
   public int spr_u2502__u232B__uFEFF__u2014_/* $VF was: spr│⌫﻿— */() {
      return 2;
   }

   @Override
   public sprgtja spr_u21A0__u2122_/* $VF was: spr↠™ */(int i, int j, int k, int l, int i1, int j1, int k1, int l1) {
      int i2 = this.spr_u2585__u215F_/* $VF was: spr▅⅟ */(i, j, l1);
      if (k >= 1 && k <= i2) {
         long j2;
         if ((j2 = this.spr_u2531__u232C__uFEFF__u2014_/* $VF was: spr┱⌬﻿— */(i, j, k)) < 0L) {
            throw new sprawja(null);
         } else {
            return new sprgtja(j2 * 864000000000L + sprwcja.spr_u222C__u232B__uFEFF__u2014_/* $VF was: spr∬⌫﻿— */(l, i1, j1, k1));
         }
      } else {
         throw new sprawja("day");
      }
   }

   @Override
   public sprgtja spr_u322D__u20DF__u2326__uFEFF__u2014_/* $VF was: spr㈭⃟⌦﻿— */() {
      return spr_u2026_;
   }

   @Override
   public int spr_u2019__u2122_/* $VF was: spr’™ */(int i, int j) {
      spr_u2580__u2326__uFEFF__u2014_/* $VF was: spr▀⌦﻿— */(i, j);
      return !this.spr_uFEFF__u2014__u2122_/* $VF was: spr﻿—™ */(i, 0) ? 354 : 355;
   }

   private static void spr_u2580__u2326__uFEFF__u2014_(int arg0, int arg1) {
      spr_u2554__u2326__uFEFF__u2014_(arg1);
      if (arg0 < 1 || arg0 > 9666) {
         throw new sprawja("year");
      }
   }

   private int spr_u2512__u232B__uFEFF__u2014_(long arg0, int arg1) {
      spr_u2157__u215F_(arg0);
      long var4;
      int var6 = (int)(((var4 = arg0 / 864000000000L + 1L + (long)this.spr_u2247__u232C__uFEFF__u2014_()) - 227013L) * 30L / 10631L) + 1;
      long var7 = this.spr_u2587__u232C__uFEFF__u2014_(var6);
      long var9 = (long)this.spr_u2019__u2122_(var6, 0);
      int var10000;
      if (var4 < var7) {
         --var6;
         var7 -= var9;
         var10000 = arg1;
      } else if (var4 == var7) {
         --var6;
         var7 -= (long)this.spr_u2019__u2122_(var6, 0);
         var10000 = arg1;
      } else {
         if (var4 > var7 + var9) {
            ++var6;
            var7 += var9;
         }

         var10000 = arg1;
      }

      if (var10000 == 0) {
         return var6;
      } else {
         int var11 = 1;
         var4 -= var7;
         if (arg1 == 1) {
            return (int)var4;
         } else {
            for(int var15 = var11; var15 <= 12 && var4 > (long)spr_u201C_[var11 - 1]; var15 = var11) {
               ++var11;
            }

            --var11;
            if (arg1 == 2) {
               return var11;
            } else {
               int var12 = (int)var4 - spr_u201C_[var11 - 1];
               if (arg1 != 3) {
                  throw new spreica(spruhj.spr_u2156__u201C_("/4\u0010;\n3\u0002\u0015\u0016?\u0014;\u00123\t49\u001e\u0007.\u0003\u000e\u000f7\u0003\n\u0007(\u00153\b="));
               } else {
                  return var12;
               }
            }
         }
      }
   }

   private /* synthetic */ long spr_u2531__u232C__uFEFF__u2014_(int arg0, int arg1, int arg2) {
        return this.spr_u2587__u232C__uFEFF__u2014_(arg0) + (long)spr_u201C_[arg1 - 1] + (long)arg2 - 1L - (long)this.spr_u2247__u232C__uFEFF__u2014_();
    }

   private /* synthetic */ long spr_u2587__u232C__uFEFF__u2014_(int arg0) {
        int n = (arg0 - 1) / 30 * 30;
        int n2 = arg0 - n - 1;
        long l = (long)n * 10631L / 30L + 227013L;
        int n3 = n2;
        while (n3 > 0) {
            l += (long)(354 + (this.spr_uFEFF__u2014__u2122_(n2, 0) ? 1 : 0));
            n3 = --n2;
        }
        return l;
    }

   private static /* synthetic */ void spr_u2157__u215F_(long arg0) {
        if (arg0 < spr_u2026_.spr_u2522__u21C7__uFEFF__u2014_() || arg0 > spr_u2020_.spr_u2522__u21C7__uFEFF__u2014_()) {
            throw new sprawja("time");
        }
    }

   private static /* synthetic */ void spr_u2019__u232B__uFEFF__u2014_(int arg0, int arg1, int arg2) {
        sprqcja.spr_u2580__u2326__uFEFF__u2014_(arg0, arg2);
        if (arg0 == 9666 && arg1 > 4) {
            throw new sprawja("month");
        }
        if (arg1 < 1 || arg1 > 12) {
            throw new sprawja("month");
        }
    }

   private static void spr_u2554__u2326__uFEFF__u2014_(int arg0) {
      if (arg0 == 0) {
         return;
      } else {
         if (!(arg0 == 1)) {
            com.spire.presentation.packages.sprawja recoveredValue2 = new com.spire.presentation.packages.sprawja((java.lang.String)(("era")));
            throw recoveredValue2;
         }
         return;
      }
   }
}
