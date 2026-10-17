package com.spire.presentation.packages;

@sprrsa
public class sprxfja extends sprwcja {
   public static sprgtja spr_u00B6_;
   public static final int spr_u201C_ = 1318;
   public static final int spr_u2018_ = 1;
   public static sprgtja spr_u2020_ = new sprgtja(1900, 4, 30);
   private static final int[][] spr_u2026_ = sprcsda.spr_u252B__u215F_/* $VF was: spr┫⅟ */();
   public static final int spr_u203C_ = 1450;

   public static void spr_u2554__u2326__uFEFF__u2014_/* $VF was: spr╔⌦﻿— */(int i) {
      if (i < 0 || i > 1) {
         throw new sprawja("era");
      }
   }

   @Override
   public int spr_u2504__u232B__uFEFF__u2014_/* $VF was: spr┄⌫﻿— */(int i) {
      if (i >= 100) {
         if (i >= 1318 && i <= 1450) {
            return i;
         } else {
            throw new sprawja("year");
         }
      } else {
         return super.spr_u2504__u232B__uFEFF__u2014_/* $VF was: spr┄⌫﻿— */(i);
      }
   }

   @Override
   public int spr_u252A__u215F_/* $VF was: spr┪⅟ */(sprgtja sprgtja) {
      return this.spr_u250D__u2326__uFEFF__u2014_/* $VF was: spr┍⌦﻿— */(sprgtja, 3);
   }

   @Override
   public int spr_u2555__u215F_/* $VF was: spr╕⅟ */(sprgtja sprgtja) {
      spr_u2157__u215F_/* $VF was: spr⅗⅟ */(sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */());
      return 1;
   }

   @Override
   public int spr_u2019__u2122_/* $VF was: spr’™ */(int i, int j) {
      spr_u2580__u2326__uFEFF__u2014_/* $VF was: spr▀⌦﻿— */(i, j);
      return spr_u3020__u2326__uFEFF__u2014_/* $VF was: spr〠⌦﻿— */(i);
   }

   @Override
   public sprgtja spr_u21A0__u2122_/* $VF was: spr↠™ */(int i, int j, int k, int l, int i1, int j1, int k1, int l1) {
      if (k >= 1 && k <= 29) {
         spr_u2019__u232B__uFEFF__u2014_/* $VF was: spr’⌫﻿— */(i, j, l1);
      } else {
         int i2 = this.spr_u2585__u215F_/* $VF was: spr▅⅟ */(i, j, l1);
         if (k < 1 || k > i2) {
            throw new sprawja("day");
         }
      }

      long j2;
      if ((j2 = spr_u250E__u2326__uFEFF__u2014_/* $VF was: spr┎⌦﻿— */(i, j, k)) >= 0L) {
         return new sprgtja(j2 * 864000000000L + sprwcja.spr_u222C__u232B__uFEFF__u2014_/* $VF was: spr∬⌫﻿— */(l, i1, j1, k1));
      } else {
         throw new sprawja(sprlsy.spr_u2156__u201C_/* $VF was: spr⅖“ */("h\nN\rD\u001dG\ff\r]7O*H\u0016N\u001dv:H\u001cp\u001dH\nd\u0017G\fA<H\u0001"));
      }
   }

   public int spr_u250D__u2326__uFEFF__u2014_/* $VF was: spr┍⌦﻿— */(sprgtja sprgtja, int i) {
      int[] aint3 = new int[1];
      boolean flag = true;
      int[] aint = aint3;
      aint3 = new int[1];
      flag = true;
      int[] aint1 = aint3;
      aint3 = new int[1];
      flag = true;
      int[] aint2 = aint3;
      spr_u2157__u215F_/* $VF was: spr⅗⅟ */(sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */());
      spr_u2042__u232B__uFEFF__u2014_/* $VF was: spr⁂⌫﻿— */(sprgtja, aint, aint1, aint2);
      int j = aint[0];
      int k = aint1[0];
      int l = aint3[0];
      switch (i) {
         case 0:

            return j;
         case 1:
         default:
            if (i != 1) {
               throw new spreica(
                  sprlfg.spr_u2156__u201C_/* $VF was: spr⅖“ */(";l\u0004c\u001ek\u0016M\u0002g\u0000c\u0006k\u001dl-F\u0013v\u0017V\u001bo\u0017R\u0013p\u0001k\u001ce")
               );
            }

            return (int)(spr_u250E__u2326__uFEFF__u2014_/* $VF was: spr┎⌦﻿— */(j, k, l) - spr_u250E__u2326__uFEFF__u2014_/* $VF was: spr┎⌦﻿— */(j, 1, 1) + 1L);
         case 2:
            return k;
         case 3:
            return l;
      }
   }

   @Override
   public boolean spr_uFEFF__u2014__u2122_/* $VF was: spr﻿—™ */(int i, int j) {
      spr_u2580__u2326__uFEFF__u2014_/* $VF was: spr▀⌦﻿— */(i, j);
      return spr_u3020__u2326__uFEFF__u2014_/* $VF was: spr〠⌦﻿— */(i) == 355;
   }

   @Override
   public int spr_u2510__u2122_/* $VF was: spr┐™ */(sprgtja sprgtja) {
      return this.spr_u250D__u2326__uFEFF__u2014_/* $VF was: spr┍⌦﻿— */(sprgtja, 2);
   }

   @Override
   public void spr_u322C__u20DD__u2326__uFEFF__u2014_/* $VF was: spr㈬⃝⌦﻿— */(int i) {
      if (i == 99 || i >= 1318 && i <= 1450) {
         super.spr_u201C__u2326__uFEFF__u2014_/* $VF was: spr“⌦﻿— */();
         super.spr_u2031_ = i;
      } else {
         throw new sprawja("value");
      }
   }

   @Override
   public boolean spr_u2440__u2122_/* $VF was: spr⑀™ */(int i, int j, int k) {
      spr_u2019__u232B__uFEFF__u2014_/* $VF was: spr’⌫﻿— */(i, j, k);
      return false;
   }

   @Override
   public int spr_u21C6__u232B__uFEFF__u2014_/* $VF was: spr⇆⌫﻿— */() {
      return 1;
   }

   public static void spr_u2157__u215F_/* $VF was: spr⅗⅟ */(long i) {
      if (spr_u00B6_.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */() < i || spr_u2020_.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */() > i) {
         throw new sprawja("time");
      }
   }

   public static void spr_u2580__u2326__uFEFF__u2014_/* $VF was: spr▀⌦﻿— */(int i, int j) {
      spr_u2554__u2326__uFEFF__u2014_/* $VF was: spr╔⌦﻿— */(j);
      if (i < 1318 || i > 1450) {
         throw new sprawja("year");
      }
   }

   @Override
   public int spr_u2516__u2122_/* $VF was: spr┖™ */(sprgtja sprgtja) {
      return this.spr_u250D__u2326__uFEFF__u2014_/* $VF was: spr┍⌦﻿— */(sprgtja, 0);
   }

   static {
      sprgtja sprgtja = new sprgtja(2029, 5, 13, 23, 59, 59, 999);
      spr_u00B6_ = new sprgtja(sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */() + 9999L);
   }

   @Override
   public sprgtja spr_u322D__u20DF__u2326__uFEFF__u2014_/* $VF was: spr㈭⃟⌦﻿— */() {
      return spr_u2020_;
   }

   @Override
   public int spr_u25D1__u215F_/* $VF was: spr◑⅟ */(int i, int j) {
      spr_u2580__u2326__uFEFF__u2014_/* $VF was: spr▀⌦﻿— */(i, j);
      return 0;
   }

   public static void spr_u2019__u232B__uFEFF__u2014_/* $VF was: spr’⌫﻿— */(int i, int j, int k) {
      spr_u2580__u2326__uFEFF__u2014_/* $VF was: spr▀⌦﻿— */(i, k);
      if (j < 1 || j > 12) {
         throw new sprawja("month");
      }
   }

   @Override
   public int spr_u2525__u2122_/* $VF was: spr┥™ */(sprgtja sprgtja) {
      return (int)(sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */() / 864000000000L + 1L) % 7;
   }

   @Override
   public Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      sprxfja sprxfja = new sprxfja();
      sprxfja.spr_u322C__u20DD__u2326__uFEFF__u2014_/* $VF was: spr㈬⃝⌦﻿— */(this.spr_u2587__u2326__uFEFF__u2014_/* $VF was: spr▇⌦﻿— */());
      return sprxfja;
   }

   @Override
   public int spr_u2587__u2326__uFEFF__u2014_/* $VF was: spr▇⌦﻿— */() {
      if (super.spr_u2031_ == -1) {
         super.spr_u2031_ = 1451;
      }

      return super.spr_u2031_;
   }

   @Override
   public int spr_u2502__u232B__uFEFF__u2014_/* $VF was: spr│⌫﻿— */() {
      return 2;
   }

   @Override
   public int spr_u2536__u215F_/* $VF was: spr┶⅟ */(int i, int j) {
      spr_u2580__u2326__uFEFF__u2014_/* $VF was: spr▀⌦﻿— */(i, j);
      return 12;
   }

   @Override
   public sprgtja spr_u322F__u20E0__u215F_/* $VF was: spr㈯⃠⅟ */(sprgtja sprgtja, int i) {
      return this.spr_u2545__u2122_/* $VF was: spr╅™ */(sprgtja, i * 12);
   }

   @Override
   public int spr_u2585__u215F_/* $VF was: spr▅⅟ */(int i, int j, int k) {
      spr_u2019__u232B__uFEFF__u2014_/* $VF was: spr’⌫﻿— */(i, j, k);
      return (spr_u2026_[i - 1318][0] & 1 << j - 1) == 0 ? 29 : 30;
   }

   @Override
   public sprgtja spr_u2242__u232B__uFEFF__u2014_/* $VF was: spr≂⌫﻿— */() {
      return spr_u00B6_;
   }

   public static int spr_u3020__u2326__uFEFF__u2014_/* $VF was: spr〠⌦﻿— */(int i) {
      int j = 0;
      int k = spr_u2026_[i - 1318][0];

      int l;
      for (int i1 = l = 1; i1 <= 12; i1 = l) {
         j = j + 29 + (k & 1);
         l++;
         k >>= 1;
      }

      return j;
   }

   @Override
   public int spr_u2556__u2122_/* $VF was: spr╖™ */(sprgtja sprgtja) {
      return this.spr_u250D__u2326__uFEFF__u2014_/* $VF was: spr┍⌦﻿— */(sprgtja, 1);
   }

   @Override
   public sprgtja spr_u2545__u2122_/* $VF was: spr╅™ */(sprgtja sprgtja, int i) {
      if (i >= -120000 && i <= 120000) {
         int j = this.spr_u250D__u2326__uFEFF__u2014_/* $VF was: spr┍⌦﻿— */(sprgtja, 3);
         int k = this.spr_u250D__u2326__uFEFF__u2014_/* $VF was: spr┍⌦﻿— */(sprgtja, 2);
         int l = this.spr_u250D__u2326__uFEFF__u2014_/* $VF was: spr┍⌦﻿— */(sprgtja, 0);
         int i1;
         int k1;
         if ((i1 = k - 1 + i) < 0) {
            k = 12 + (i1 + 1) % 12;
            l += (i1 - 11) / 12;
            k1 = j;
         } else {
            k = i1 % 12 + 1;
            l += i1 / 12;
            k1 = j;
         }

         if (k1 > 29) {
            int j1 = this.spr_u2514__u2326__uFEFF__u2014_/* $VF was: spr└⌦﻿— */(l, k);
            if (j > j1) {
               j = j1;
            }
         }

         spr_u2580__u2326__uFEFF__u2014_/* $VF was: spr▀⌦﻿— */(l, 1);
         sprgtja sprgtjax = new sprgtja(spr_u250E__u2326__uFEFF__u2014_/* $VF was: spr┎⌦﻿— */(l, k, j) * 864000000000L + sprgtja.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */() % 864000000000L);
         sprcsda.spr_u2449__u2122_/* $VF was: spr⑉™ */(
            sprgtjax.spr_u2522__u21C7__uFEFF__u2014_/* $VF was: spr┢⇇﻿— */(), this.spr_u322D__u20DF__u2326__uFEFF__u2014_/* $VF was: spr㈭⃟⌦﻿— */(), this.spr_u2242__u232B__uFEFF__u2014_/* $VF was: spr≂⌫﻿— */()
         );
         return sprgtjax;
      } else {
         throw new sprawja(sprlsy.spr_u2156__u201C_/* $VF was: spr⅖“ */("D\u0017G\fA\u000b"));
      }
   }

   @Override
   public int[] spr_u222B__u2326__uFEFF__u2014_/* $VF was: spr∫⌦﻿— */() {
      return new int[]{1};
   }

   @Override
   public boolean spr_u3181__u215F_/* $VF was: sprㆁ⅟ */(int i, int j, int k, int l) {
      if (k >= 1 && k <= 29) {
         spr_u2019__u232B__uFEFF__u2014_/* $VF was: spr’⌫﻿— */(i, j, l);
         return false;
      } else {
         int i1 = this.spr_u2585__u215F_/* $VF was: spr▅⅟ */(i, j, l);
         if (k >= 1 && k <= i1) {
            return false;
         } else {
            throw new sprawja("day");
         }
      }
   }

   private static long spr_u250E__u2326__uFEFF__u2014_(int arg0, int arg1, int arg2) {
      int[] recoveredValue0 = new int[1];
      int[] recoveredValue1 = recoveredValue0;
      int[] recoveredValue2 = new int[1];
      int[] recoveredValue3 = recoveredValue2;
      int[] recoveredValue4 = new int[1];
      int[] recoveredValue5 = recoveredValue4;
      com.spire.presentation.packages.sprxfja.spr_u2592__u2326__uFEFF__u2014_((int)(arg0), (int)(arg1), (int)(arg2), (int[])(recoveredValue1), (int[])(recoveredValue3), (int[])(recoveredValue5));
      int recoveredValue6 = recoveredValue1[0];
      int recoveredValue7 = recoveredValue6;
      int recoveredValue8 = recoveredValue3[0];
      int recoveredValue9 = recoveredValue8;
      int recoveredValue10 = recoveredValue5[0];
      int recoveredValue11 = recoveredValue10;
      long recoveredValue12 = com.spire.presentation.packages.sprcsda.spr_u203C__u2122_((int)(recoveredValue7), (int)(recoveredValue9), (int)(recoveredValue11));
      return (long)(recoveredValue12);
   }

   private static void spr_u2042__u232B__uFEFF__u2014_(com.spire.presentation.packages.sprgtja arg0, int[] arg1, int[] arg2, int[] arg3) {
      long recoveredValue0 = ((com.spire.presentation.packages.sprgtja)(arg0)).spr_u2522__u21C7__uFEFF__u2014_();
      com.spire.presentation.packages.sprgtja recoveredValue1 = com.spire.presentation.packages.sprxfja.spr_u2020_;
      long recoveredValue2 = ((com.spire.presentation.packages.sprgtja)(recoveredValue1)).spr_u2522__u21C7__uFEFF__u2014_();
      long recoveredValue3 = (recoveredValue0 - recoveredValue2);
      long recoveredValue4 = (recoveredValue3 / 864000000000L);
      int recoveredValue5 = (int)(recoveredValue4);
      int recoveredValue6 = (recoveredValue5 / 355);
      int recoveredValue7 = recoveredValue6;
      int recoveredValue8 = (int)(recoveredValue7);
      com.spire.presentation.packages.sprgtja recoveredValue9 = (com.spire.presentation.packages.sprgtja)(arg0);
      looprecoveredValue10: while (true) {
         int[][] recoveredValue11 = com.spire.presentation.packages.sprxfja.spr_u2026_;
         int recoveredValue12 = recoveredValue8 + (1);
         int[] recoveredValue13 = recoveredValue11[recoveredValue12];
         com.spire.presentation.packages.sprgtja recoveredValue14 = com.spire.presentation.packages.sprxfja.spr_u251F__u2326__uFEFF__u2014_((int[])(recoveredValue13));
         int recoveredValue15 = ((com.spire.presentation.packages.sprgtja)(recoveredValue9)).spr_u203C__u2444__uFEFF__u2014_((com.spire.presentation.packages.sprgtja)(recoveredValue14));
         if (recoveredValue15 <= 0) {
            int[][] recoveredValue16 = com.spire.presentation.packages.sprxfja.spr_u2026_;
            int[] recoveredValue17 = recoveredValue16[recoveredValue12];
            com.spire.presentation.packages.sprgtja recoveredValue18 = com.spire.presentation.packages.sprxfja.spr_u251F__u2326__uFEFF__u2014_((int[])(recoveredValue17));
            int recoveredValue19 = ((com.spire.presentation.packages.sprgtja)(arg0)).spr_u203C__u2444__uFEFF__u2014_((com.spire.presentation.packages.sprgtja)(recoveredValue18));
            if (recoveredValue19 == 0) {
               int[][] recoveredValue20 = com.spire.presentation.packages.sprxfja.spr_u2026_;
               int[] recoveredValue21 = recoveredValue20[recoveredValue12];
               com.spire.presentation.packages.sprgtja recoveredValue22 = com.spire.presentation.packages.sprxfja.spr_u251F__u2326__uFEFF__u2014_((int[])(recoveredValue21));
               com.spire.presentation.packages.sprfoha recoveredValue23 = ((com.spire.presentation.packages.sprgtja)(arg0)).spr_u2511__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprgtja)(recoveredValue22));
               int recoveredValue24 = (recoveredValue12 + 1318);
               arg1[0] = recoveredValue24;
               arg2[0] = 1;
               arg3[0] = 1;
               double recoveredValue25 = ((com.spire.presentation.packages.sprfoha)(recoveredValue23)).spr_u203C__u21C6__uFEFF__u2014_();
               double recoveredValue26 = recoveredValue25;
               int[][] recoveredValue27 = com.spire.presentation.packages.sprxfja.spr_u2026_;
               int[] recoveredValue28 = recoveredValue27[recoveredValue12];
               int recoveredValue29 = recoveredValue28[0];
               int recoveredValue30 = recoveredValue29;
               int recoveredValue31 = (recoveredValue30 & 1);
               int recoveredValue32 = (29 + recoveredValue31);
               int recoveredValue33 = recoveredValue32;
               double recoveredValue34 = (double)(recoveredValue26);
               int recoveredValue35 = (int)(recoveredValue30);
               int recoveredValue36 = (int)(recoveredValue33);
               double recoveredValue37 = (double)(recoveredValue26);
               looprecoveredValue38: while (true) {
                  double recoveredValue39 = (double)(recoveredValue36);
                  int recoveredValue40 = (recoveredValue37 > recoveredValue39 ? 1 : recoveredValue37 == recoveredValue39 ? 0 : -1);
                  if (recoveredValue40 < 0) {
                     int recoveredValue41 = arg3[0];
                     int recoveredValue42 = (int)(recoveredValue34);
                     int recoveredValue43 = (recoveredValue41 + recoveredValue42);
                     arg3[0] = recoveredValue43;
                     return;
                  } else {
                     double recoveredValue44 = (double)(recoveredValue36);
                     double recoveredValue45 = (recoveredValue34 - recoveredValue44);
                     double recoveredValue46 = recoveredValue45;
                     int recoveredValue47 = (recoveredValue35 >> 1);
                     int recoveredValue48 = recoveredValue47;
                     int recoveredValue49 = (recoveredValue48 & 1);
                     int recoveredValue50 = (29 + recoveredValue49);
                     int recoveredValue51 = recoveredValue50;
                     int recoveredValue52 = arg2[0];
                     int recoveredValue53 = (recoveredValue52 + 1);
                     arg2[0] = recoveredValue53;
                     double recoveredValue54 = (double)(recoveredValue46);
                     int recoveredValue55 = (int)(recoveredValue48);
                     int recoveredValue56 = (int)(recoveredValue51);
                     double recoveredValue57 = (double)(recoveredValue46);
                     recoveredValue34 = recoveredValue54;
                     recoveredValue35 = recoveredValue55;
                     recoveredValue36 = recoveredValue56;
                     recoveredValue37 = recoveredValue57;
                     continue looprecoveredValue38;
                  }
               }
            } else {
               int recoveredValue58 = recoveredValue12 + (-1);
               int[][] recoveredValue59 = com.spire.presentation.packages.sprxfja.spr_u2026_;
               int[] recoveredValue60 = recoveredValue59[recoveredValue58];
               com.spire.presentation.packages.sprgtja recoveredValue61 = com.spire.presentation.packages.sprxfja.spr_u251F__u2326__uFEFF__u2014_((int[])(recoveredValue60));
               com.spire.presentation.packages.sprfoha recoveredValue62 = ((com.spire.presentation.packages.sprgtja)(arg0)).spr_u2511__u2440__uFEFF__u2014_((com.spire.presentation.packages.sprgtja)(recoveredValue61));
               int recoveredValue63 = (recoveredValue58 + 1318);
               arg1[0] = recoveredValue63;
               arg2[0] = 1;
               arg3[0] = 1;
               double recoveredValue64 = ((com.spire.presentation.packages.sprfoha)(recoveredValue62)).spr_u203C__u21C6__uFEFF__u2014_();
               double recoveredValue65 = recoveredValue64;
               int[][] recoveredValue66 = com.spire.presentation.packages.sprxfja.spr_u2026_;
               int[] recoveredValue67 = recoveredValue66[recoveredValue58];
               int recoveredValue68 = recoveredValue67[0];
               int recoveredValue69 = recoveredValue68;
               int recoveredValue70 = (recoveredValue69 & 1);
               int recoveredValue71 = (29 + recoveredValue70);
               int recoveredValue72 = recoveredValue71;
               double recoveredValue73 = (double)(recoveredValue65);
               int recoveredValue74 = (int)(recoveredValue69);
               int recoveredValue75 = (int)(recoveredValue72);
               double recoveredValue76 = (double)(recoveredValue65);
               looprecoveredValue77: while (true) {
                  double recoveredValue78 = (double)(recoveredValue75);
                  int recoveredValue79 = (recoveredValue76 > recoveredValue78 ? 1 : recoveredValue76 == recoveredValue78 ? 0 : -1);
                  if (recoveredValue79 < 0) {
                     int recoveredValue80 = arg3[0];
                     int recoveredValue81 = (int)(recoveredValue73);
                     int recoveredValue82 = (recoveredValue80 + recoveredValue81);
                     arg3[0] = recoveredValue82;
                     return;
                  } else {
                     double recoveredValue83 = (double)(recoveredValue75);
                     double recoveredValue84 = (recoveredValue73 - recoveredValue83);
                     double recoveredValue85 = recoveredValue84;
                     int recoveredValue86 = (recoveredValue74 >> 1);
                     int recoveredValue87 = recoveredValue86;
                     int recoveredValue88 = (recoveredValue87 & 1);
                     int recoveredValue89 = (29 + recoveredValue88);
                     int recoveredValue90 = recoveredValue89;
                     int recoveredValue91 = arg2[0];
                     int recoveredValue92 = (recoveredValue91 + 1);
                     arg2[0] = recoveredValue92;
                     double recoveredValue93 = (double)(recoveredValue85);
                     int recoveredValue94 = (int)(recoveredValue87);
                     int recoveredValue95 = (int)(recoveredValue90);
                     double recoveredValue96 = (double)(recoveredValue85);
                     recoveredValue73 = recoveredValue93;
                     recoveredValue74 = recoveredValue94;
                     recoveredValue75 = recoveredValue95;
                     recoveredValue76 = recoveredValue96;
                     continue looprecoveredValue77;
                  }
               }
            }
         } else {
            int recoveredValue97 = (int)(recoveredValue12);
            com.spire.presentation.packages.sprgtja recoveredValue98 = (com.spire.presentation.packages.sprgtja)(arg0);
            recoveredValue8 = recoveredValue97;
            recoveredValue9 = recoveredValue98;
            continue looprecoveredValue10;
         }
      }
   }

   private static void spr_u2592__u2326__uFEFF__u2014_(int arg0, int arg1, int arg2, int[] arg3, int[] arg4, int[] arg5) {
      int recoveredValue0 = (arg2 - 1);
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = (arg0 - 1318);
      int recoveredValue3 = recoveredValue2;
      int[][] recoveredValue4 = com.spire.presentation.packages.sprxfja.spr_u2026_;
      int[] recoveredValue5 = recoveredValue4[recoveredValue3];
      com.spire.presentation.packages.sprgtja recoveredValue6 = com.spire.presentation.packages.sprxfja.spr_u251F__u2326__uFEFF__u2014_((int[])(recoveredValue5));
      com.spire.presentation.packages.sprgtja recoveredValue7 = recoveredValue6;
      int[][] recoveredValue8 = com.spire.presentation.packages.sprxfja.spr_u2026_;
      int[] recoveredValue9 = recoveredValue8[recoveredValue3];
      int recoveredValue10 = recoveredValue9[0];
      int recoveredValue11 = recoveredValue10;
      int recoveredValue12 = 1;
      int recoveredValue13 = (int)(recoveredValue1);
      int recoveredValue14 = (int)(recoveredValue11);
      int recoveredValue15 = (int)(recoveredValue12);
      int recoveredValue16 = (int)(1);
      looprecoveredValue17: while (true) {
         if (recoveredValue16 >= arg1) {
            double recoveredValue18 = (double)(recoveredValue13);
            com.spire.presentation.packages.sprgtja recoveredValue19 = ((com.spire.presentation.packages.sprgtja)(recoveredValue7)).spr_u2519__u2440__uFEFF__u2014_((double)(recoveredValue18));
            com.spire.presentation.packages.sprgtja recoveredValue20 = recoveredValue19;
            int recoveredValue21 = ((com.spire.presentation.packages.sprgtja)(recoveredValue20)).spr_u2580__uFEFF__u2014__uFEFF__u2014_();
            arg3[0] = recoveredValue21;
            int recoveredValue22 = ((com.spire.presentation.packages.sprgtja)(recoveredValue20)).spr_u2122__u233E__uFEFF__u2014_();
            arg4[0] = recoveredValue22;
            int recoveredValue23 = ((com.spire.presentation.packages.sprgtja)(recoveredValue20)).spr_u2541__u2013__uFEFF__u2014_();
            arg5[0] = recoveredValue23;
            return;
         } else {
            int recoveredValue24 = (recoveredValue14 & 1);
            int recoveredValue25 = (recoveredValue13 + 29);
            int recoveredValue26 = (recoveredValue24 + recoveredValue25);
            int recoveredValue27 = recoveredValue26;
            int recoveredValue28 = recoveredValue15 + (1);
            int recoveredValue29 = (recoveredValue14 >> 1);
            int recoveredValue30 = recoveredValue29;
            int recoveredValue31 = (int)(recoveredValue27);
            int recoveredValue32 = (int)(recoveredValue30);
            int recoveredValue33 = (int)(recoveredValue28);
            int recoveredValue34 = (int)(recoveredValue28);
            recoveredValue13 = recoveredValue31;
            recoveredValue14 = recoveredValue32;
            recoveredValue15 = recoveredValue33;
            recoveredValue16 = recoveredValue34;
            continue looprecoveredValue17;
         }
      }
   }

   private static com.spire.presentation.packages.sprgtja spr_u251F__u2326__uFEFF__u2014_(int[] arg0) {
      com.spire.presentation.packages.sprgtja recoveredValue4 = new com.spire.presentation.packages.sprgtja((int)((arg0[1])), (int)((arg0[2])), (int)((arg0[3])));
      return (com.spire.presentation.packages.sprgtja)(recoveredValue4);
   }
}
