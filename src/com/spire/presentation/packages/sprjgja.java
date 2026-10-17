package com.spire.presentation.packages;


import com.spire.presentation.packages.sprawja;
import com.spire.presentation.packages.sprcsda;
import com.spire.presentation.packages.spreica;
import com.spire.presentation.packages.sprftaa;
import com.spire.presentation.packages.sprgtja;
import com.spire.presentation.packages.sprquha;
import com.spire.presentation.packages.sprrle;
import com.spire.presentation.packages.sprrsa;
import com.spire.presentation.packages.sprwcja;
@sprrsa
public class sprjgja extends sprwcja {
   public static final sprgtja spr_u2018_ = new sprgtja(1583, 1, 1);
   private static final int[][] spr_u2020_ = sprcsda.spr_u2550__u2122_/* $VF was: spr═™ */();
   private static final int[] spr_u2026_ = sprcsda.spr_u25A5__u215F_/* $VF was: spr▥⅟ */();
   public static final int spr_u203C_ = 1;
   public static final sprgtja spr_u2031_;

   @Override
   public sprgtja spr_u21A0__u2122_/* $VF was: spr↠™ */(int i, int j, int k, int l, int i1, int j1, int k1, int l1) {
      spr_u253F__u232B__uFEFF__u2014_/* $VF was: spr┿⌫﻿— */(i, l1, "year");
      this.spr_u2019__u232B__uFEFF__u2014_/* $VF was: spr’⌫﻿— */(i, j, l1);
      this.spr_u2449__u232C__uFEFF__u2014_/* $VF was: spr⑉⌬﻿— */(i, j, k, l1);
      sprgtja sprgtja = spr_u233E__u232C__uFEFF__u2014_/* $VF was: spr⌾⌬﻿— */(i, j, k, l, i1, j1, k1);
      spr_u2157__u215F_/* $VF was: spr⅗⅟ */(sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */());
      return sprgtja;
   }

   public static int spr_u2512__u232B__uFEFF__u2014_/* $VF was: spr┒⌫﻿— */(long i, int j) {
      spr_u2157__u215F_/* $VF was: spr⅗⅟ */(i);
      sprgtja sprgtja = new sprgtja(i);
      int k = sprgtja.spr_u2580__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr▀﻿—﻿— */();
      int l = sprgtja.spr_u2122__u233E__uFEFF__u2014_/* $VF was: spr™⌾﻿— */();
      int i1 = sprgtja.spr_u2541__u2013__uFEFF__u2014_/* $VF was: spr╁–﻿— */();
      int[] aint3 = new int[1];
      boolean flag = true;
      aint3[0] = 0;
      int[] aint = aint3;
      int[] aint4 = new int[1];
      flag = true;
      aint4[0] = 0;
      int[] aint1 = aint4;
      int[] aint5 = new int[1];
      flag = true;
      aint5[0] = 0;
      int[] aint2 = aint5;
      aint[0] = k + 3760;
      int j1 = spr_u2592__u232B__uFEFF__u2014_/* $VF was: spr▒⌫﻿— */(k, aint, aint1, aint2);
      int k1 = aint[0];
      int l1 = aint1[0];
      int i2 = aint5[0];
      long j2 = sprcsda.spr_u203C__u2122_/* $VF was: spr‼™ */(k, l, i1);
      if (l != 1 || i1 != 1) {
         long k2;
         if ((k2 = j2 - sprcsda.spr_u203C__u2122_/* $VF was: spr‼™ */(k, 1, 1)) + aint2[0] <= spr_u2020_[j1][aint1[0]]) {
            i2 += (int)k2;
            if (j == 0) {
               return k1;
            }

            if (j == 2) {
               return l1;
            }

            if (j == 3) {
               return i2;
            }

            throw new spreica(
               sprrle.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  ".\u0019\u0011\u0016\u000b\u001e\u00038\u0017\u0012\u0015\u0016\u0013\u001e\b\u001983\u0006\u0003\u0002#\u000e\u001a\u0002'\u0006\u0005\u0014\u001e\t\u0010"
               )
            );
         }

         l1++;
         i2 = 1;
         if ((k2 = k2 - (spr_u2020_[j1][aint1[0]] - aint2[0])) > 1L) {
            label53:
            while (true) {
               for (long l2 = k2; l2 > spr_u2020_[j1][l1]; l2 = k2) {
                  long i3 = k2 - spr_u2020_[j1][l1];
                  l1++;
                  k2 = i3;
                  if (l1 <= 13 && spr_u2020_[j1][l1] != 0) {
                     continue label53;
                  }

                  k1++;
                  j1 = spr_u2026_[(k + 1 - 1583) * 2 + 1];
                  l1 = 1;
               }

               i2 += (int)(k2 - 1L);
               break;
            }
         }
      }

      if (j == 0) {
         return k1;
      } else if (j == 2) {
         return l1;
      } else if (j == 3) {
         return i2;
      } else {
         throw new spreica(sprftaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("5N\nA\u0010I\u0018o\fE\u000eA\bI\u0013N#d\u001dT\u0019t\u0015M\u0019p\u001dR\u000fI\u0012G"));
      }
   }

   @Override
   public int spr_u2587__u2326__uFEFF__u2014_/* $VF was: spr▇⌦﻿— */() {
      if (super.spr_u2031_ == -1) {
         super.spr_u2031_ = 5790;
      }

      return super.spr_u2031_;
   }

   @Override
   public sprgtja spr_u322F__u20E0__u215F_/* $VF was: spr㈯⃠⅟ */(sprgtja sprgtja, int i) {
      int j = spr_u2512__u232B__uFEFF__u2014_/* $VF was: spr┒⌫﻿— */(sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */(), 0);
      int k = spr_u2512__u232B__uFEFF__u2014_/* $VF was: spr┒⌫﻿— */(sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */(), 2);
      int l = spr_u2512__u232B__uFEFF__u2014_/* $VF was: spr┒⌫﻿— */(sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */(), 3);
      int l1;
      spr_u253F__u232B__uFEFF__u2014_/* $VF was: spr┿⌫﻿— */(l1 = j + i, 0, sprrle.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e\u0002\u0016\u0015\u0004"));
      int i1 = this.spr_u2536__u215F_/* $VF was: spr┶⅟ */(l1, 0);
      if (k > i1) {
         k = i1;
      }

      int j1 = this.spr_u2514__u2326__uFEFF__u2014_/* $VF was: spr└⌦﻿— */(l1, k);
      if (l > j1) {
         l = j1;
      }

      long k1;
      sprcsda.spr_u2449__u2122_/* $VF was: spr⑉™ */(
         k1 = this.spr_u2476__u232B__uFEFF__u2014_/* $VF was: spr⑶⌫﻿— */(l1, k, l, 0, 0, 0, 0).spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */()
            + sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */() % 864000000000L,
         this.spr_u322D__u20DF__u2326__uFEFF__u2014_/* $VF was: spr㈭⃟⌦﻿— */(),
         this.spr_u2242__u232B__uFEFF__u2014_/* $VF was: spr≂⌫﻿— */()
      );
      return new sprgtja(k1);
   }

   @Override
   public boolean spr_uFEFF__u2014__u2122_/* $VF was: spr﻿—™ */(int i, int j) {
      spr_u253F__u232B__uFEFF__u2014_/* $VF was: spr┿⌫﻿— */(i, j, "year");
      return (7L * i + 1L) % 19L < 7L;
   }

   @Override
   public int spr_u252A__u215F_/* $VF was: spr┪⅟ */(sprgtja sprgtja) {
      return spr_u2512__u232B__uFEFF__u2014_/* $VF was: spr┒⌫﻿— */(sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */(), 3);
   }

   @Override
   public Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      sprjgja sprjgja = new sprjgja();
      sprjgja.spr_u322C__u20DD__u2326__uFEFF__u2014_/* $VF was: spr㈬⃝⌦﻿— */(this.spr_u2587__u2326__uFEFF__u2014_/* $VF was: spr▇⌦﻿— */());
      return sprjgja;
   }

   public static void spr_u2554__u2326__uFEFF__u2014_/* $VF was: spr╔⌦﻿— */(int i) {
      if (i != 0 && i != 1) {
         throw new sprawja("era");
      }
   }

   @Override
   public int spr_u2585__u215F_/* $VF was: spr▅⅟ */(int i, int j, int k) {
      spr_u2554__u2326__uFEFF__u2014_/* $VF was: spr╔⌦﻿— */(k);
      int l = spr_u2557__u232C__uFEFF__u2014_/* $VF was: spr╗⌬﻿— */(i, k);
      this.spr_u2019__u232B__uFEFF__u2014_/* $VF was: spr’⌫﻿— */(i, j, k);
      int i1;
      if ((i1 = spr_u2020_[l][j]) == 0) {
         throw new sprawja("month");
      } else {
         return i1;
      }
   }

   @Override
   public int spr_u2536__u215F_/* $VF was: spr┶⅟ */(int i, int j) {
      return !this.spr_uFEFF__u2014__u2122_/* $VF was: spr﻿—™ */(i, j) ? 12 : 13;
   }

   @Override
   public int spr_u2555__u215F_/* $VF was: spr╕⅟ */(sprgtja sprgtja) {
      return 1;
   }

   @Override
   public int spr_u2019__u2122_/* $VF was: spr’™ */(int i, int j) {
      spr_u2554__u2326__uFEFF__u2014_/* $VF was: spr╔⌦﻿— */(j);
      int k;
      return (k = spr_u2557__u232C__uFEFF__u2014_/* $VF was: spr╗⌬﻿— */(i, j)) < 4 ? 352 + k : 382 + (k - 3);
   }

   @Override
   public int spr_u2510__u2122_/* $VF was: spr┐™ */(sprgtja sprgtja) {
      return spr_u2512__u232B__uFEFF__u2014_/* $VF was: spr┒⌫﻿— */(sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */(), 2);
   }

   @Override
   public int[] spr_u222B__u2326__uFEFF__u2014_/* $VF was: spr∫⌦﻿— */() {
      return new int[]{1};
   }

   @Override
   public void spr_u322C__u20DD__u2326__uFEFF__u2014_/* $VF was: spr㈬⃝⌦﻿— */(int i) {
      super.spr_u201C__u2326__uFEFF__u2014_/* $VF was: spr“⌦﻿— */();
      if (i != 99) {
         spr_u253F__u232B__uFEFF__u2014_/* $VF was: spr┿⌫﻿— */(i, 1, "value");
      }

      super.spr_u2031_ = i;
   }

   @Override
   public sprgtja spr_u2242__u232B__uFEFF__u2014_/* $VF was: spr≂⌫﻿— */() {
      return spr_u2031_;
   }

   @Override
   public boolean spr_u2440__u2122_/* $VF was: spr⑀™ */(int i, int j, int k) {
      boolean flag = this.spr_uFEFF__u2014__u2122_/* $VF was: spr﻿—™ */(i, k);
      this.spr_u2019__u232B__uFEFF__u2014_/* $VF was: spr’⌫﻿— */(i, j, k);
      return flag && j == 7;
   }

   @Override
   public sprgtja spr_u2545__u2122_/* $VF was: spr╅™ */(sprgtja sprgtja, int i) {
      try {
         int j;
         int k;
         int i1;
         sprjgja sprjgja;
         label40: {
            k = spr_u2512__u232B__uFEFF__u2014_/* $VF was: spr┒⌫﻿— */(sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */(), 0);
            int l = spr_u2512__u232B__uFEFF__u2014_/* $VF was: spr┒⌫﻿— */(sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */(), 2);
            i1 = spr_u2512__u232B__uFEFF__u2014_/* $VF was: spr┒⌫﻿— */(sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */(), 3);
            int l1;
            if (i < 0) {
               if ((j = l + i) <= 0) {
                  int k1;
                  int k2 = k1 = -i;
                  k--;
                  i = k2 - l;

                  for (int i2 = i; i2 > (l1 = this.spr_u2536__u215F_/* $VF was: spr┶⅟ */(k, 0)); i = i2) {
                     i2 = i - l1;
                     k--;
                  }

                  sprjgja = this;
                  j = this.spr_u2536__u215F_/* $VF was: spr┶⅟ */(k, 0) - i;
                  break label40;
               }
            } else {
               for (int j2 = j = l + i; j2 > (l1 = this.spr_u2536__u215F_/* $VF was: spr┶⅟ */(k, 0)); j = j2) {
                  j2 = j - l1;
                  k++;
               }
            }

            sprjgja = this;
         }

         int j1 = sprjgja.spr_u2514__u2326__uFEFF__u2014_/* $VF was: spr└⌦﻿— */(k, j);
         if (i1 > j1) {
            i1 = j1;
         }

         return new sprgtja(
            this.spr_u2476__u232B__uFEFF__u2014_/* $VF was: spr⑶⌫﻿— */(k, j, i1, 0, 0, 0, 0).spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */() + sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */() % 864000000000L
         );
      } catch (sprquha sprquha) {
         throw new sprawja(sprftaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011O\u0012T\u0014S"));
      }
   }

   @Override
   public sprgtja spr_u322D__u20DF__u2326__uFEFF__u2014_/* $VF was: spr㈭⃟⌦﻿— */() {
      return spr_u2018_;
   }

   static {
      sprgtja sprgtja = new sprgtja(2239, 9, 29, 23, 59, 59, 999);
      spr_u2031_ = new sprgtja(sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */() + 9999L);
   }

   @Override
   public int spr_u2502__u232B__uFEFF__u2014_/* $VF was: spr│⌫﻿— */() {
      return 3;
   }

   @Override
   public int spr_u21C6__u232B__uFEFF__u2014_/* $VF was: spr⇆⌫﻿— */() {
      return 1;
   }

   @Override
   public int spr_u2516__u2122_/* $VF was: spr┖™ */(sprgtja sprgtja) {
      return spr_u2512__u232B__uFEFF__u2014_/* $VF was: spr┒⌫﻿— */(sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */(), 0);
   }

   public static int spr_u2557__u232C__uFEFF__u2014_/* $VF was: spr╗⌬﻿— */(int i, int j) {
      spr_u253F__u232B__uFEFF__u2014_/* $VF was: spr┿⌫﻿— */(i, j, "year");
      return spr_u2026_[(i - 3760 - 1583) * 2 + 1];
   }

   @Override
   public int spr_u2504__u232B__uFEFF__u2014_/* $VF was: spr┄⌫﻿— */(int i) {
      if (i < 100) {
         return super.spr_u2504__u232B__uFEFF__u2014_/* $VF was: spr┄⌫﻿— */(i);
      } else if (i <= 5999 && i >= 5343) {
         return i;
      } else {
         throw new sprawja("year");
      }
   }

   public static int spr_u2592__u232B__uFEFF__u2014_/* $VF was: spr▒⌫﻿— */(int i, int[] aint, int[] aint1, int[] aint2) {
      int j;
      if ((j = i - 1583) >= 0 && j <= 656) {
         j *= 2;
         aint2[0] = spr_u2026_[j];
         int k = spr_u2026_[j + 1];
         switch (aint2[0]) {
            case 0:

               aint1[0] = 5;
               aint2[0] = 1;
               return k;
            case 30:
               aint1[0] = 3;
               return k;
            case 31:
               aint1[0] = 5;
               aint2[0] = 2;
               return k;
            case 32:
               aint1[0] = 5;
               aint2[0] = 3;
               return k;
            case 33:
               aint1[0] = 3;
               aint2[0] = 29;
               return k;
            default:
               aint1[0] = 4;
               return k;
         }
      } else {
         throw new sprawja(sprrle.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010\u0015\u0012\u0000\u0018\u0015\u001e\u0006\u0019>\u0012\u0006\u0005"));
      }
   }

   @Override
   public int spr_u2556__u2122_/* $VF was: spr╖™ */(sprgtja sprgtja) {
      sprgtja sprgtjax = this.spr_u21A0__u2122_/* $VF was: spr↠™ */(this.spr_u2516__u2122_/* $VF was: spr┖™ */(sprgtja), 1, 1, 0, 0, 0, 0, 0);
      return (int)((sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */() - sprgtjax.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */()) / 864000000000L) + 1;
   }

   @Override
   public boolean spr_u3181__u215F_/* $VF was: sprㆁ⅟ */(int i, int j, int k, int l) {
      if (this.spr_u2440__u2122_/* $VF was: spr⑀™ */(i, j, l)) {
         this.spr_u2449__u232C__uFEFF__u2014_/* $VF was: spr⑉⌬﻿— */(i, j, k, l);
         return true;
      }

      if (this.spr_uFEFF__u2014__u2122_/* $VF was: spr﻿—™ */(i, 0) && j == 6 && k == 30) {
         return true;
      }

      this.spr_u2449__u232C__uFEFF__u2014_/* $VF was: spr⑉⌬﻿— */(i, j, k, l);
      return false;
   }

   @Override
   public int spr_u2525__u2122_/* $VF was: spr┥™ */(sprgtja sprgtja) {
      return (int)(sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */() / 864000000000L + 1L) % 7;
   }

   @Override
   public int spr_u25D1__u215F_/* $VF was: spr◑⅟ */(int i, int j) {
      return this.spr_uFEFF__u2014__u2122_/* $VF was: spr﻿—™ */(i, j) ? 7 : 0;
   }

   private static void spr_u253F__u232B__uFEFF__u2014_(int arg0, int arg1, String arg2) {
      spr_u2554__u2326__uFEFF__u2014_(arg1);
      if (arg0 < 5343 || arg0 > 5999) {
         throw new sprawja(arg2);
      }
   }

   private void spr_u2019__u232B__uFEFF__u2014_(int arg0, int arg1, int arg2) {
      int var4 = this.spr_u2536__u215F_(arg0, arg2);
      if (arg1 < 1 || arg1 > var4) {
         throw new sprawja("month");
      }
   }

   private void spr_u2449__u232C__uFEFF__u2014_(int arg0, int arg1, int arg2, int arg3) {
      int var5 = this.spr_u2585__u215F_(arg0, arg1, arg3);
      if (arg2 < 1 || arg2 > var5) {
         throw new sprawja("day");
      }
   }

   private static /* synthetic */ void spr_u2157__u215F_(long arg0) {
        if (arg0 < spr_u2018_.spr_u2522__u21C7__uFEFF__u2014_() || arg0 > spr_u2031_.spr_u2522__u21C7__uFEFF__u2014_()) {
            throw new sprawja("time");
        }
    }

   private static com.spire.presentation.packages.sprgtja spr_u233E__u232C__uFEFF__u2014_(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5, int arg6) {
      int recoveredValue0 = (arg0 - 3760);
      int recoveredValue1 = recoveredValue0;
      int[] recoveredValue2 = new int[1];
      recoveredValue2[0] = 0;
      int[] recoveredValue3 = recoveredValue2;
      int[] recoveredValue4 = new int[1];
      recoveredValue4[0] = 0;
      int[] recoveredValue5 = recoveredValue4;
      int[] recoveredValue6 = new int[1];
      recoveredValue6[0] = 0;
      int[] recoveredValue7 = recoveredValue6;
      int recoveredValue8 = com.spire.presentation.packages.sprjgja.spr_u2592__u232B__uFEFF__u2014_((int)(recoveredValue1), (int[])(recoveredValue3), (int[])(recoveredValue5), (int[])(recoveredValue7));
      int recoveredValue9 = recoveredValue8;
      int recoveredValue10 = recoveredValue3[0];
      int recoveredValue11 = recoveredValue10;
      int recoveredValue12 = recoveredValue5[0];
      int recoveredValue13 = recoveredValue12;
      int recoveredValue14 = recoveredValue7[0];
      int recoveredValue15 = recoveredValue14;
      if (arg1 != recoveredValue13) {
         int recoveredValue16 = com.spire.presentation.packages.sprjgja.spr_u25D1__u232B__uFEFF__u2014_((int)(recoveredValue9), (int)(arg1), (int)(arg2), (int)(recoveredValue13), (int)(recoveredValue15));
         int recoveredValue17 = recoveredValue16;
         com.spire.presentation.packages.sprgtja recoveredValue19 = new com.spire.presentation.packages.sprgtja((int)(recoveredValue1), (int)(1), (int)(1));
         com.spire.presentation.packages.sprgtja recoveredValue20 = recoveredValue19;
         com.spire.presentation.packages.sprgtja recoveredValue28 = new com.spire.presentation.packages.sprgtja((long)((((((((com.spire.presentation.packages.sprgtja)(recoveredValue20)).spr_u2522__u21C7__uFEFF__u2014_()) + ((((long)(recoveredValue17)) * 864000000000L)))) + (com.spire.presentation.packages.sprwcja.spr_u222C__u232B__uFEFF__u2014_((int)(arg3), (int)(arg4), (int)(arg5), (int)(arg6)))))));
         return (com.spire.presentation.packages.sprgtja)(recoveredValue28);
      } else {
         if (arg2 != recoveredValue15) {
            int recoveredValue29 = com.spire.presentation.packages.sprjgja.spr_u25D1__u232B__uFEFF__u2014_((int)(recoveredValue9), (int)(arg1), (int)(arg2), (int)(recoveredValue13), (int)(recoveredValue15));
            int recoveredValue30 = recoveredValue29;
            com.spire.presentation.packages.sprgtja recoveredValue32 = new com.spire.presentation.packages.sprgtja((int)(recoveredValue1), (int)(1), (int)(1));
            com.spire.presentation.packages.sprgtja recoveredValue33 = recoveredValue32;
            com.spire.presentation.packages.sprgtja recoveredValue41 = new com.spire.presentation.packages.sprgtja((long)((((((((com.spire.presentation.packages.sprgtja)(recoveredValue33)).spr_u2522__u21C7__uFEFF__u2014_()) + ((((long)(recoveredValue30)) * 864000000000L)))) + (com.spire.presentation.packages.sprwcja.spr_u222C__u232B__uFEFF__u2014_((int)(arg3), (int)(arg4), (int)(arg5), (int)(arg6)))))));
            return (com.spire.presentation.packages.sprgtja)(recoveredValue41);
         } else {
            com.spire.presentation.packages.sprgtja recoveredValue43 = new com.spire.presentation.packages.sprgtja((int)(recoveredValue1), (int)(1), (int)(1), (int)(arg3), (int)(arg4), (int)(arg5), (int)(arg6));
            return (com.spire.presentation.packages.sprgtja)(recoveredValue43);
         }
      }
   }

   private static int spr_u25D1__u232B__uFEFF__u2014_(int arg0, int arg1, int arg2, int arg3, int arg4) {
      if (arg1 != arg3) {
         if (arg1 <= arg3) {
            int recoveredValue0 = 0;
            if (recoveredValue0 == 0) {
               int[][] recoveredValue1 = com.spire.presentation.packages.sprjgja.spr_u2020_;
               int[] recoveredValue2 = recoveredValue1[arg0];
               int recoveredValue3 = recoveredValue2[arg1];
               int recoveredValue4 = arg1 + (1);
               int recoveredValue5 = (recoveredValue3 - arg2);
               int recoveredValue6 = recoveredValue5;
               int recoveredValue7 = (int)(recoveredValue4);
               int recoveredValue8 = (int)(recoveredValue6);
               int recoveredValue9 = (int)(recoveredValue4);
               looprecoveredValue10: while (true) {
                  if (recoveredValue9 >= arg3) {
                     int recoveredValue11 = (recoveredValue8 + arg4);
                     int recoveredValue12 = recoveredValue11;
                     if (recoveredValue0 != 0) {
                        return (int)(recoveredValue12);
                     } else {
                        int recoveredValue13 = -(recoveredValue12);
                        return (int)(recoveredValue13);
                     }
                  } else {
                     int[][] recoveredValue14 = com.spire.presentation.packages.sprjgja.spr_u2020_;
                     int[] recoveredValue15 = recoveredValue14[arg0];
                     int recoveredValue16 = recoveredValue15[recoveredValue7];
                     int recoveredValue17 = (recoveredValue8 + recoveredValue16);
                     int recoveredValue18 = recoveredValue17;
                     int recoveredValue19 = recoveredValue7 + (1);
                     int recoveredValue20 = (int)(recoveredValue19);
                     int recoveredValue21 = (int)(recoveredValue18);
                     int recoveredValue22 = (int)(recoveredValue19);
                     recoveredValue7 = recoveredValue20;
                     recoveredValue8 = recoveredValue21;
                     recoveredValue9 = recoveredValue22;
                     continue looprecoveredValue10;
                  }
               }
            } else {
               int recoveredValue23 = arg1;
               int recoveredValue24 = arg2;
               int recoveredValue25 = arg3;
               int recoveredValue26 = arg4;
               int recoveredValue27 = recoveredValue23;
               int recoveredValue28 = recoveredValue24;
               int[][] recoveredValue29 = com.spire.presentation.packages.sprjgja.spr_u2020_;
               int[] recoveredValue30 = recoveredValue29[arg0];
               int recoveredValue31 = recoveredValue30[recoveredValue25];
               int recoveredValue32 = recoveredValue25 + (1);
               int recoveredValue33 = (recoveredValue31 - recoveredValue26);
               int recoveredValue34 = recoveredValue33;
               int recoveredValue35 = (int)(recoveredValue32);
               int recoveredValue36 = (int)(recoveredValue34);
               int recoveredValue37 = (int)(recoveredValue32);
               looprecoveredValue38: while (true) {
                  if (recoveredValue37 >= recoveredValue27) {
                     int recoveredValue39 = (recoveredValue36 + recoveredValue28);
                     int recoveredValue40 = recoveredValue39;
                     if (recoveredValue0 != 0) {
                        return (int)(recoveredValue40);
                     } else {
                        int recoveredValue41 = -(recoveredValue40);
                        return (int)(recoveredValue41);
                     }
                  } else {
                     int[][] recoveredValue42 = com.spire.presentation.packages.sprjgja.spr_u2020_;
                     int[] recoveredValue43 = recoveredValue42[arg0];
                     int recoveredValue44 = recoveredValue43[recoveredValue35];
                     int recoveredValue45 = (recoveredValue36 + recoveredValue44);
                     int recoveredValue46 = recoveredValue45;
                     int recoveredValue47 = recoveredValue35 + (1);
                     int recoveredValue48 = (int)(recoveredValue47);
                     int recoveredValue49 = (int)(recoveredValue46);
                     int recoveredValue50 = (int)(recoveredValue47);
                     recoveredValue35 = recoveredValue48;
                     recoveredValue36 = recoveredValue49;
                     recoveredValue37 = recoveredValue50;
                     continue looprecoveredValue38;
                  }
               }
            }
         } else {
            int recoveredValue51 = 1;
            if (recoveredValue51 == 0) {
               int[][] recoveredValue52 = com.spire.presentation.packages.sprjgja.spr_u2020_;
               int[] recoveredValue53 = recoveredValue52[arg0];
               int recoveredValue54 = recoveredValue53[arg1];
               int recoveredValue55 = arg1 + (1);
               int recoveredValue56 = (recoveredValue54 - arg2);
               int recoveredValue57 = recoveredValue56;
               int recoveredValue58 = (int)(recoveredValue55);
               int recoveredValue59 = (int)(recoveredValue57);
               int recoveredValue60 = (int)(recoveredValue55);
               looprecoveredValue61: while (true) {
                  if (recoveredValue60 >= arg3) {
                     int recoveredValue62 = (recoveredValue59 + arg4);
                     int recoveredValue63 = recoveredValue62;
                     if (recoveredValue51 != 0) {
                        return (int)(recoveredValue63);
                     } else {
                        int recoveredValue64 = -(recoveredValue63);
                        return (int)(recoveredValue64);
                     }
                  } else {
                     int[][] recoveredValue65 = com.spire.presentation.packages.sprjgja.spr_u2020_;
                     int[] recoveredValue66 = recoveredValue65[arg0];
                     int recoveredValue67 = recoveredValue66[recoveredValue58];
                     int recoveredValue68 = (recoveredValue59 + recoveredValue67);
                     int recoveredValue69 = recoveredValue68;
                     int recoveredValue70 = recoveredValue58 + (1);
                     int recoveredValue71 = (int)(recoveredValue70);
                     int recoveredValue72 = (int)(recoveredValue69);
                     int recoveredValue73 = (int)(recoveredValue70);
                     recoveredValue58 = recoveredValue71;
                     recoveredValue59 = recoveredValue72;
                     recoveredValue60 = recoveredValue73;
                     continue looprecoveredValue61;
                  }
               }
            } else {
               int recoveredValue74 = arg1;
               int recoveredValue75 = arg2;
               int recoveredValue76 = arg3;
               int recoveredValue77 = arg4;
               int recoveredValue78 = recoveredValue74;
               int recoveredValue79 = recoveredValue75;
               int[][] recoveredValue80 = com.spire.presentation.packages.sprjgja.spr_u2020_;
               int[] recoveredValue81 = recoveredValue80[arg0];
               int recoveredValue82 = recoveredValue81[recoveredValue76];
               int recoveredValue83 = recoveredValue76 + (1);
               int recoveredValue84 = (recoveredValue82 - recoveredValue77);
               int recoveredValue85 = recoveredValue84;
               int recoveredValue86 = (int)(recoveredValue83);
               int recoveredValue87 = (int)(recoveredValue85);
               int recoveredValue88 = (int)(recoveredValue83);
               looprecoveredValue89: while (true) {
                  if (recoveredValue88 >= recoveredValue78) {
                     int recoveredValue90 = (recoveredValue87 + recoveredValue79);
                     int recoveredValue91 = recoveredValue90;
                     if (recoveredValue51 != 0) {
                        return (int)(recoveredValue91);
                     } else {
                        int recoveredValue92 = -(recoveredValue91);
                        return (int)(recoveredValue92);
                     }
                  } else {
                     int[][] recoveredValue93 = com.spire.presentation.packages.sprjgja.spr_u2020_;
                     int[] recoveredValue94 = recoveredValue93[arg0];
                     int recoveredValue95 = recoveredValue94[recoveredValue86];
                     int recoveredValue96 = (recoveredValue87 + recoveredValue95);
                     int recoveredValue97 = recoveredValue96;
                     int recoveredValue98 = recoveredValue86 + (1);
                     int recoveredValue99 = (int)(recoveredValue98);
                     int recoveredValue100 = (int)(recoveredValue97);
                     int recoveredValue101 = (int)(recoveredValue98);
                     recoveredValue86 = recoveredValue99;
                     recoveredValue87 = recoveredValue100;
                     recoveredValue88 = recoveredValue101;
                     continue looprecoveredValue89;
                  }
               }
            }
         }
      } else {
         int recoveredValue102 = (arg2 - arg4);
         return (int)(recoveredValue102);
      }
   }
}
