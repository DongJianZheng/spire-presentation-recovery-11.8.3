package com.spire.presentation.packages;


import com.spire.presentation.packages.sprqnja;
import com.spire.presentation.packages.spruaf;
import com.spire.presentation.packages.sprvih;
import com.spire.presentation.packages.sprwtba;
import java.util.Random;

public abstract class sprqlh {
   private static final long spr_u201D_ = 4294967295L;
   private static final int spr_u2031_ = 1073741823;

   public static int spr_u2595__u203C_/* $VF was: spr▕‼ */(int i) {
      int j = i;
      j *= 2 - i * j;
      j *= 2 - i * j;
      j *= 2 - i * j;
      int k;
      return k = j * (2 - i * j);
   }

   public static int spr_u00AC__u233A_(int[] arg0, int[] arg1, int[] arg2) {
      int recoveredValue0 = arg0.length;
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = (recoveredValue0 << 5);
      int recoveredValue3 = (recoveredValue1 - 1);
      int recoveredValue4 = arg0[recoveredValue3];
      int recoveredValue5 = com.spire.presentation.packages.spruaf.spr_u2444__u222C_((int)(recoveredValue4));
      int recoveredValue6 = (recoveredValue2 - recoveredValue5);
      int recoveredValue7 = recoveredValue6;
      int recoveredValue8 = (recoveredValue6 + 29);
      int recoveredValue9 = (recoveredValue8 / 30);
      int recoveredValue10 = recoveredValue9;
      int[] recoveredValue11 = new int[4];
      int[] recoveredValue12 = recoveredValue11;
      int[] recoveredValue13 = new int[recoveredValue10];
      int[] recoveredValue14 = recoveredValue13;
      int[] recoveredValue15 = new int[recoveredValue10];
      int[] recoveredValue16 = recoveredValue15;
      int[] recoveredValue17 = new int[recoveredValue10];
      int[] recoveredValue18 = recoveredValue17;
      int[] recoveredValue19 = new int[recoveredValue10];
      int[] recoveredValue20 = recoveredValue19;
      int[] recoveredValue21 = new int[recoveredValue10];
      int[] recoveredValue22 = recoveredValue21;
      recoveredValue16[0] = 1;
      com.spire.presentation.packages.sprqlh.spr_u215A__u233A_((int)(recoveredValue7), (int[])(arg1), (int)(0), (int[])(recoveredValue20), (int)(0));
      com.spire.presentation.packages.sprqlh.spr_u215A__u233A_((int)(recoveredValue7), (int[])(arg0), (int)(0), (int[])(recoveredValue22), (int)(0));
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue22), (int)(0), (java.lang.Object)(recoveredValue18), (int)(0), (int)(recoveredValue10));
      int recoveredValue23 = 0;
      int recoveredValue24 = recoveredValue22[0];
      int recoveredValue25 = com.spire.presentation.packages.sprqlh.spr_u2595__u203C_((int)(recoveredValue24));
      int recoveredValue26 = recoveredValue25;
      int recoveredValue27 = com.spire.presentation.packages.sprqlh.spr_u21C7__u233A_((int)(recoveredValue7));
      int recoveredValue28 = recoveredValue27;
      int recoveredValue29 = 0;
      int recoveredValue30 = (int)(recoveredValue23);
      int recoveredValue31 = (int)(recoveredValue29);
      int recoveredValue32 = (int)(0);
      looprecoveredValue33: while (true) {
         if (recoveredValue32 >= recoveredValue28) {
            int recoveredValue34 = (recoveredValue10 - 1);
            int recoveredValue35 = recoveredValue18[recoveredValue34];
            int recoveredValue36 = (recoveredValue35 >> 31);
            int recoveredValue37 = recoveredValue36;
            com.spire.presentation.packages.sprqlh.spr_u21A0__u233A_((int)(recoveredValue10), (int)(recoveredValue37), (int[])(recoveredValue18));
            com.spire.presentation.packages.sprqlh.spr_u3004__u2339_((int)(recoveredValue10), (int)(recoveredValue37), (int[])(recoveredValue14), (int[])(recoveredValue22));
            com.spire.presentation.packages.sprqlh.spr_u2511__u233A_((int)(recoveredValue7), (int[])(recoveredValue14), (int)(0), (int[])(arg2), (int)(0));
            int recoveredValue38 = com.spire.presentation.packages.sprvih.spr_u2508__u233A_((int)(recoveredValue10), (int[])(recoveredValue18), (int)(1));
            int recoveredValue39 = com.spire.presentation.packages.sprvih.spr_u2591__u233A_((int)(recoveredValue10), (int[])(recoveredValue20));
            int recoveredValue40 = (recoveredValue38 & recoveredValue39);
            return (int)(recoveredValue40);
         } else {
            int recoveredValue41 = recoveredValue18[0];
            int recoveredValue42 = recoveredValue20[0];
            int recoveredValue43 = com.spire.presentation.packages.sprqlh.spr_u250B__u233A_((int)(recoveredValue30), (int)(recoveredValue41), (int)(recoveredValue42), (int[])(recoveredValue12));
            int recoveredValue44 = recoveredValue43;
            com.spire.presentation.packages.sprqlh.spr_u25D1__u233A_((int)(recoveredValue10), (int[])(recoveredValue14), (int[])(recoveredValue16), (int[])(recoveredValue12), (int)(recoveredValue26), (int[])(recoveredValue22));
            int recoveredValue45 = recoveredValue31 + (30);
            com.spire.presentation.packages.sprqlh.spr_u2440__u233A_((int)(recoveredValue10), (int[])(recoveredValue18), (int[])(recoveredValue20), (int[])(recoveredValue12));
            int recoveredValue46 = (int)(recoveredValue44);
            int recoveredValue47 = (int)(recoveredValue45);
            int recoveredValue48 = (int)(recoveredValue45);
            recoveredValue30 = recoveredValue46;
            recoveredValue31 = recoveredValue47;
            recoveredValue32 = recoveredValue48;
            continue looprecoveredValue33;
         }
      }
   }

   public static void spr_u2021__u233A_/* $VF was: spr‡⌺ */(int[] aint, int[] aint1, int[] aint2) {
      if (0 == spr_u00AC__u233A_/* $VF was: spr¬⌺ */(aint, aint1, aint2)) {
         throw new ArithmeticException(sprqnja.spr_u2156__u201C_/* $VF was: spr⅖“ */(":k\u0005`\u0001v\u0016%\u0017j\u0016vSk\u001cqS`\u000bl\u0000q]"));
      }
   }

   public static void spr_u224B__u233A_/* $VF was: spr≋⌺ */(int[] aint, int[] aint1, int[] aint2) {
      if (!spr_u253A__u233A_/* $VF was: spr┺⌺ */(aint, aint1, aint2)) {
         throw new ArithmeticException(sprwtba.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016V)]-K:\u0018;W:K\u007fV0L\u007f]'Q,Lq"));
      }
   }

   public static boolean spr_u253A__u233A_/* $VF was: spr┺⌺ */(int[] aint, int[] aint1, int[] aint2) {
      int i;
      int j;
      int k = ((j = ((i = aint.length) << 5) - spruaf.spr_u2444__u222C_/* $VF was: spr⑄∬ */(aint[i - 1])) + 29) / 30;
      int[] aint9 = new int[4];
      int k3 = 1;
      int[] aint3 = aint9;
      aint9 = new int[k];
      k3 = 1;
      int[] aint4 = aint9;
      aint9 = new int[k];
      k3 = 1;
      int[] aint5 = aint9;
      aint9 = new int[k];
      k3 = 1;
      int[] aint6 = aint9;
      aint9 = new int[k];
      k3 = 1;
      int[] aint7 = aint9;
      aint9 = new int[k];
      k3 = 1;
      int[] aint8 = aint9;
      aint5[0] = 1;
      spr_u215A__u233A_/* $VF was: spr⅚⌺ */(j, aint1, 0, aint7, 0);
      spr_u215A__u233A_/* $VF was: spr⅚⌺ */(j, aint, 0, aint8, 0);
      System.arraycopy(aint8, 0, aint6, 0, k);
      int l = spruaf.spr_u2444__u222C_/* $VF was: spr⑄∬ */(aint7[k - 1] | 1) - (k * 30 + 2 - j);
      int i1 = -1 - l;
      int j1 = k;
      int k1 = k;
      int l1 = spr_u2595__u203C_/* $VF was: spr▕‼ */(aint8[0]);
      int i2 = spr_u21C7__u233A_/* $VF was: spr⇇⌺ */(j);
      byte b0 = 0;

      while (!sprvih.spr_u2578__u2042_/* $VF was: spr╸⁂ */(k1, aint7)) {
         if (b0 >= i2) {
            return false;
         }

         b0 += 30;
         i1 = spr_u2021__u233B_/* $VF was: spr‡⌻ */(i1, aint6[0], aint7[0], aint3);
         spr_u25D1__u233A_/* $VF was: spr◑⌺ */(j1, aint4, aint5, aint3, l1, aint8);
         spr_u2440__u233A_/* $VF was: spr⑀⌺ */(k1, aint6, aint7, aint3);
         int j2 = aint6[k1 - 1];
         int k2 = aint7[k1 - 1];
         if ((k1 - 2 >> 31 | j2 ^ j2 >> 31 | k2 ^ k2 >> 31) == 0) {
            aint6[k1 - 2] = aint6[k1 - 2] | j2 << 30;
            int j3 = k1 - 2;
            k3 = aint7[k1 - 2] | k2 << 30;
            k1--;
            aint7[j3] = k3;
         }
      }

      int l2 = aint6[k1 - 1] >> 31;
      int i3;
      if ((i3 = aint4[j1 - 1] >> 31) < 0) {
         i3 = spr_u251D__u233A_/* $VF was: spr┝⌺ */(j1, aint4, aint8);
      }

      if (l2 < 0) {
         i3 = spr_u25A4__u2339_/* $VF was: spr▤⌹ */(j1, aint4);
         l2 = spr_u25A4__u2339_/* $VF was: spr▤⌹ */(k1, aint6);
      }

      if (!sprvih.spr_u253F__u203C_/* $VF was: spr┿‼ */(k1, aint6)) {
         return false;
      }

      if (i3 < 0) {
         i3 = spr_u251D__u233A_/* $VF was: spr┝⌺ */(j1, aint4, aint8);
      }

      spr_u2511__u233A_/* $VF was: spr┑⌺ */(j, aint4, 0, aint2, 0);
      return true;
   }

   public static int[] spr_u3027__u203B_/* $VF was: spr〧※ */(int[] aint) {
      int i = aint.length;
      Random random = new Random();
      int[] aint1 = sprvih.spr_u25D0__u203C_/* $VF was: spr◐‼ */(i);
      int j;
      int i1 = j = aint[i - 1];
      j = i1
         | i1 >>> 1
         | (i1 | i1 >>> 1) >>> 2
         | (i1 | i1 >>> 1 | (i1 | i1 >>> 1) >>> 2) >>> 4
         | (i1 | i1 >>> 1 | (i1 | i1 >>> 1) >>> 2 | (i1 | i1 >>> 1 | (i1 | i1 >>> 1) >>> 2) >>> 4) >>> 8
         | (
               i1
                  | i1 >>> 1
                  | (i1 | i1 >>> 1) >>> 2
                  | (i1 | i1 >>> 1 | (i1 | i1 >>> 1) >>> 2) >>> 4
                  | (i1 | i1 >>> 1 | (i1 | i1 >>> 1) >>> 2 | (i1 | i1 >>> 1 | (i1 | i1 >>> 1) >>> 2) >>> 4) >>> 8
            )
            >>> 16;

      do {
         int k;
         for (int l = k = 0; l != i; l = k) {
            int j1 = k;
            int k1 = random.nextInt();
            k++;
            aint1[j1] = k1;
         }

         aint1[i - 1] = aint1[i - 1] & j;
      } while (sprvih.spr_u00A7__u203C_/* $VF was: spr§‼ */(i, aint1, aint));

      return aint1;
   }

   private static void spr_u215A__u233A_(int arg0, int[] arg1, int arg2, int[] arg3, int arg4) {
      int var5 = 0;
      long var6 = 0L;

      for(int var10000 = arg0; var10000 > 0; var10000 = arg0) {
         if (var5 < Math.min(30, arg0)) {
            long var10001 = (long)arg1[arg2];
            ++arg2;
            var10001 &= 4294967295L;
            int var10002 = var5;
            var5 += 32;
            var6 |= var10001 << var10002;
         }

         int var9 = arg4;
         int var10 = (int)var6;
         ++arg4;
         arg3[var9] = var10 & 1073741823;
         var5 -= 30;
         var6 >>>= 30;
         arg0 -= 30;
      }

   }


   private static int spr_u21C7__u233A_(int arg0) {
      int recoveredValue0 = (49 * arg0);
      if (arg0 >= 46) {
         int recoveredValue1 = (recoveredValue0 + 47);
         int recoveredValue2 = (recoveredValue1 / 17);
         return (int)(recoveredValue2);
      } else {
         int recoveredValue3 = (recoveredValue0 + 80);
         int recoveredValue4 = (recoveredValue3 / 17);
         return (int)(recoveredValue4);
      }
   }

   private static int spr_u25A4__u2339_(int arg0, int[] arg1) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (arg0 - 1);
      int recoveredValue2 = recoveredValue1;
      int recoveredValue3 = 0;
      int recoveredValue4 = (int)(recoveredValue0);
      int recoveredValue5 = (int)(recoveredValue3);
      int recoveredValue6 = (int)(0);
      looprecoveredValue7: while (true) {
         if (recoveredValue6 >= recoveredValue2) {
            int recoveredValue8 = arg1[recoveredValue2];
            int recoveredValue9 = (recoveredValue4 - recoveredValue8);
            int recoveredValue10 = recoveredValue9;
            arg1[recoveredValue2] = recoveredValue10;
            int recoveredValue11 = (recoveredValue10 >> 30);
            int recoveredValue12 = recoveredValue11;
            return (int)(recoveredValue11);
         } else {
            int recoveredValue13 = arg1[recoveredValue5];
            int recoveredValue14 = (recoveredValue4 - recoveredValue13);
            int recoveredValue15 = recoveredValue14;
            int recoveredValue16 = (recoveredValue15 & 1073741823);
            arg1[recoveredValue5] = recoveredValue16;
            int recoveredValue17 = recoveredValue5 + (1);
            int recoveredValue18 = (recoveredValue15 >> 30);
            int recoveredValue19 = recoveredValue18;
            int recoveredValue20 = (int)(recoveredValue19);
            int recoveredValue21 = (int)(recoveredValue17);
            int recoveredValue22 = (int)(recoveredValue17);
            recoveredValue4 = recoveredValue20;
            recoveredValue5 = recoveredValue21;
            recoveredValue6 = recoveredValue22;
            continue looprecoveredValue7;
         }
      }
   }

   private static void spr_u3004__u2339_(int arg0, int arg1, int[] arg2, int[] arg3) {
      int recoveredValue0 = (arg0 - 1);
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = 0;
      int recoveredValue3 = arg2[recoveredValue1];
      int recoveredValue4 = (recoveredValue3 >> 31);
      int recoveredValue5 = recoveredValue4;
      int recoveredValue6 = 0;
      int recoveredValue7 = (int)(recoveredValue2);
      int recoveredValue8 = (int)(recoveredValue6);
      int recoveredValue9 = (int)(0);
      looprecoveredValue10: while (true) {
         if (recoveredValue9 >= recoveredValue1) {
            int recoveredValue11 = arg2[recoveredValue1];
            int recoveredValue12 = arg3[recoveredValue1];
            int recoveredValue13 = (recoveredValue12 & recoveredValue5);
            int recoveredValue14 = (recoveredValue11 + recoveredValue13);
            int recoveredValue15 = recoveredValue14;
            int recoveredValue16 = (recoveredValue14 ^ arg1);
            int recoveredValue17 = (recoveredValue16 - arg1);
            int recoveredValue18 = recoveredValue17;
            int recoveredValue19 = (recoveredValue7 + recoveredValue18);
            int recoveredValue20 = recoveredValue19;
            arg2[recoveredValue1] = recoveredValue20;
            int recoveredValue21 = 0;
            int recoveredValue22 = arg2[recoveredValue1];
            int recoveredValue23 = (recoveredValue22 >> 31);
            int recoveredValue24 = recoveredValue23;
            int recoveredValue25 = 0;
            int recoveredValue26 = (int)(recoveredValue21);
            int recoveredValue27 = (int)(recoveredValue25);
            int recoveredValue28 = (int)(0);
            looprecoveredValue29: while (true) {
               if (recoveredValue28 >= recoveredValue1) {
                  int recoveredValue30 = arg2[recoveredValue1];
                  int recoveredValue31 = arg3[recoveredValue1];
                  int recoveredValue32 = (recoveredValue31 & recoveredValue24);
                  int recoveredValue33 = (recoveredValue30 + recoveredValue32);
                  int recoveredValue34 = recoveredValue33;
                  int recoveredValue35 = (recoveredValue26 + recoveredValue34);
                  int recoveredValue36 = recoveredValue35;
                  arg2[recoveredValue1] = recoveredValue36;
                  return;
               } else {
                  int recoveredValue37 = arg2[recoveredValue27];
                  int recoveredValue38 = arg3[recoveredValue27];
                  int recoveredValue39 = (recoveredValue38 & recoveredValue24);
                  int recoveredValue40 = (recoveredValue37 + recoveredValue39);
                  int recoveredValue41 = recoveredValue40;
                  int recoveredValue42 = (recoveredValue26 + recoveredValue41);
                  int recoveredValue43 = recoveredValue42;
                  int recoveredValue44 = (recoveredValue43 & 1073741823);
                  arg2[recoveredValue27] = recoveredValue44;
                  int recoveredValue45 = recoveredValue27 + (1);
                  int recoveredValue46 = (recoveredValue43 >> 30);
                  int recoveredValue47 = recoveredValue46;
                  int recoveredValue48 = (int)(recoveredValue47);
                  int recoveredValue49 = (int)(recoveredValue45);
                  int recoveredValue50 = (int)(recoveredValue45);
                  recoveredValue26 = recoveredValue48;
                  recoveredValue27 = recoveredValue49;
                  recoveredValue28 = recoveredValue50;
                  continue looprecoveredValue29;
               }
            }
         } else {
            int recoveredValue51 = arg2[recoveredValue8];
            int recoveredValue52 = arg3[recoveredValue8];
            int recoveredValue53 = (recoveredValue52 & recoveredValue5);
            int recoveredValue54 = (recoveredValue51 + recoveredValue53);
            int recoveredValue55 = recoveredValue54;
            int recoveredValue56 = (recoveredValue54 ^ arg1);
            int recoveredValue57 = (recoveredValue56 - arg1);
            int recoveredValue58 = recoveredValue57;
            int recoveredValue59 = (recoveredValue7 + recoveredValue58);
            int recoveredValue60 = recoveredValue59;
            int recoveredValue61 = (recoveredValue60 & 1073741823);
            arg2[recoveredValue8] = recoveredValue61;
            int recoveredValue62 = recoveredValue8 + (1);
            int recoveredValue63 = (recoveredValue60 >> 30);
            int recoveredValue64 = recoveredValue63;
            int recoveredValue65 = (int)(recoveredValue64);
            int recoveredValue66 = (int)(recoveredValue62);
            int recoveredValue67 = (int)(recoveredValue62);
            recoveredValue7 = recoveredValue65;
            recoveredValue8 = recoveredValue66;
            recoveredValue9 = recoveredValue67;
            continue looprecoveredValue10;
         }
      }
   }

   private static void spr_u25D1__u233A_(int arg0, int[] arg1, int[] arg2, int[] arg3, int arg4, int[] arg5) {
      int recoveredValue0 = arg3[0];
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = arg3[1];
      int recoveredValue3 = recoveredValue2;
      int recoveredValue4 = arg3[2];
      int recoveredValue5 = recoveredValue4;
      int recoveredValue6 = arg3[3];
      int recoveredValue7 = recoveredValue6;
      int recoveredValue8 = (arg0 - 1);
      int recoveredValue9 = arg1[recoveredValue8];
      int recoveredValue10 = (recoveredValue9 >> 31);
      int recoveredValue11 = recoveredValue10;
      int recoveredValue12 = (arg0 - 1);
      int recoveredValue13 = arg2[recoveredValue12];
      int recoveredValue14 = (recoveredValue13 >> 31);
      int recoveredValue15 = recoveredValue14;
      int recoveredValue16 = (recoveredValue1 & recoveredValue11);
      int recoveredValue17 = (recoveredValue3 & recoveredValue15);
      int recoveredValue18 = (recoveredValue16 + recoveredValue17);
      int recoveredValue19 = recoveredValue18;
      int recoveredValue20 = (recoveredValue5 & recoveredValue11);
      int recoveredValue21 = (recoveredValue7 & recoveredValue15);
      int recoveredValue22 = (recoveredValue20 + recoveredValue21);
      int recoveredValue23 = recoveredValue22;
      int recoveredValue24 = arg5[0];
      int recoveredValue25 = recoveredValue24;
      int recoveredValue26 = arg1[0];
      int recoveredValue27 = recoveredValue26;
      int recoveredValue28 = arg2[0];
      int recoveredValue29 = recoveredValue28;
      long recoveredValue30 = (long)(recoveredValue1);
      long recoveredValue31 = (long)(recoveredValue27);
      long recoveredValue32 = (recoveredValue30 * recoveredValue31);
      long recoveredValue33 = (long)(recoveredValue3);
      long recoveredValue34 = (long)(recoveredValue29);
      long recoveredValue35 = (recoveredValue33 * recoveredValue34);
      long recoveredValue36 = (recoveredValue32 + recoveredValue35);
      long recoveredValue37 = recoveredValue36;
      long recoveredValue38 = (long)(recoveredValue5);
      long recoveredValue39 = (long)(recoveredValue27);
      long recoveredValue40 = (recoveredValue38 * recoveredValue39);
      long recoveredValue41 = (long)(recoveredValue7);
      long recoveredValue42 = (long)(recoveredValue29);
      long recoveredValue43 = (recoveredValue41 * recoveredValue42);
      long recoveredValue44 = (recoveredValue40 + recoveredValue43);
      long recoveredValue45 = recoveredValue44;
      int recoveredValue46 = (int)(recoveredValue37);
      int recoveredValue47 = (arg4 * recoveredValue46);
      int recoveredValue48 = (recoveredValue47 + recoveredValue19);
      int recoveredValue49 = (recoveredValue48 & 1073741823);
      int recoveredValue50 = (recoveredValue19 - recoveredValue49);
      int recoveredValue51 = recoveredValue50;
      int recoveredValue52 = (int)(recoveredValue45);
      int recoveredValue53 = (arg4 * recoveredValue52);
      int recoveredValue54 = (recoveredValue53 + recoveredValue23);
      int recoveredValue55 = (recoveredValue54 & 1073741823);
      int recoveredValue56 = (recoveredValue23 - recoveredValue55);
      int recoveredValue57 = recoveredValue56;
      long recoveredValue58 = (long)(recoveredValue25);
      long recoveredValue59 = (long)(recoveredValue51);
      long recoveredValue60 = (recoveredValue58 * recoveredValue59);
      long recoveredValue61 = (recoveredValue37 + recoveredValue60);
      long recoveredValue62 = recoveredValue61;
      long recoveredValue63 = (long)(recoveredValue25);
      long recoveredValue64 = (long)(recoveredValue57);
      long recoveredValue65 = (recoveredValue63 * recoveredValue64);
      long recoveredValue66 = (recoveredValue45 + recoveredValue65);
      long recoveredValue67 = recoveredValue66;
      long recoveredValue68 = (recoveredValue62 >> 30);
      long recoveredValue69 = recoveredValue68;
      long recoveredValue70 = (recoveredValue67 >> 30);
      long recoveredValue71 = recoveredValue70;
      int recoveredValue72 = 1;
      int recoveredValue73 = (int)(recoveredValue27);
      int recoveredValue74 = (int)(recoveredValue29);
      int recoveredValue75 = (int)(recoveredValue72);
      int recoveredValue76 = (int)(recoveredValue25);
      long recoveredValue77 = (long)(recoveredValue69);
      long recoveredValue78 = (long)(recoveredValue71);
      int recoveredValue79 = (int)(1);
      looprecoveredValue80: while (true) {
         if (recoveredValue79 >= arg0) {
            int recoveredValue81 = (arg0 - 1);
            int recoveredValue82 = (int)(recoveredValue77);
            arg1[recoveredValue81] = recoveredValue82;
            int recoveredValue83 = (arg0 - 1);
            int recoveredValue84 = (int)(recoveredValue78);
            arg2[recoveredValue83] = recoveredValue84;
            return;
         } else {
            int recoveredValue85 = arg5[recoveredValue75];
            int recoveredValue86 = recoveredValue85;
            int recoveredValue87 = arg1[recoveredValue75];
            int recoveredValue88 = recoveredValue87;
            int recoveredValue89 = arg2[recoveredValue75];
            int recoveredValue90 = recoveredValue89;
            long recoveredValue91 = (long)(recoveredValue1);
            long recoveredValue92 = (long)(recoveredValue88);
            long recoveredValue93 = (recoveredValue91 * recoveredValue92);
            long recoveredValue94 = (long)(recoveredValue3);
            long recoveredValue95 = (long)(recoveredValue90);
            long recoveredValue96 = (recoveredValue94 * recoveredValue95);
            long recoveredValue97 = (recoveredValue93 + recoveredValue96);
            long recoveredValue98 = (long)(recoveredValue86);
            long recoveredValue99 = (long)(recoveredValue51);
            long recoveredValue100 = (recoveredValue98 * recoveredValue99);
            long recoveredValue101 = (recoveredValue97 + recoveredValue100);
            long recoveredValue102 = (recoveredValue77 + recoveredValue101);
            long recoveredValue103 = recoveredValue102;
            long recoveredValue104 = (long)(recoveredValue5);
            long recoveredValue105 = (long)(recoveredValue88);
            long recoveredValue106 = (recoveredValue104 * recoveredValue105);
            long recoveredValue107 = (long)(recoveredValue7);
            long recoveredValue108 = (long)(recoveredValue90);
            long recoveredValue109 = (recoveredValue107 * recoveredValue108);
            long recoveredValue110 = (recoveredValue106 + recoveredValue109);
            long recoveredValue111 = (long)(recoveredValue86);
            long recoveredValue112 = (long)(recoveredValue57);
            long recoveredValue113 = (recoveredValue111 * recoveredValue112);
            long recoveredValue114 = (recoveredValue110 + recoveredValue113);
            long recoveredValue115 = (recoveredValue78 + recoveredValue114);
            long recoveredValue116 = recoveredValue115;
            int recoveredValue117 = (recoveredValue75 - 1);
            int recoveredValue118 = (int)(recoveredValue103);
            int recoveredValue119 = (recoveredValue118 & 1073741823);
            arg1[recoveredValue117] = recoveredValue119;
            long recoveredValue120 = (recoveredValue103 >> 30);
            long recoveredValue121 = recoveredValue120;
            int recoveredValue122 = (recoveredValue75 - 1);
            int recoveredValue123 = (int)(recoveredValue116);
            int recoveredValue124 = (recoveredValue123 & 1073741823);
            arg2[recoveredValue122] = recoveredValue124;
            int recoveredValue125 = recoveredValue75 + (1);
            long recoveredValue126 = (recoveredValue116 >> 30);
            long recoveredValue127 = recoveredValue126;
            int recoveredValue128 = (int)(recoveredValue88);
            int recoveredValue129 = (int)(recoveredValue90);
            int recoveredValue130 = (int)(recoveredValue125);
            int recoveredValue131 = (int)(recoveredValue86);
            long recoveredValue132 = (long)(recoveredValue121);
            long recoveredValue133 = (long)(recoveredValue127);
            int recoveredValue134 = (int)(recoveredValue125);
            recoveredValue73 = recoveredValue128;
            recoveredValue74 = recoveredValue129;
            recoveredValue75 = recoveredValue130;
            recoveredValue76 = recoveredValue131;
            recoveredValue77 = recoveredValue132;
            recoveredValue78 = recoveredValue133;
            recoveredValue79 = recoveredValue134;
            continue looprecoveredValue80;
         }
      }
   }

   private static void spr_u21A0__u233A_(int arg0, int arg1, int[] arg2) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (arg0 - 1);
      int recoveredValue2 = recoveredValue1;
      int recoveredValue3 = 0;
      int recoveredValue4 = (int)(recoveredValue0);
      int recoveredValue5 = (int)(recoveredValue3);
      int recoveredValue6 = (int)(0);
      looprecoveredValue7: while (true) {
         if (recoveredValue6 >= recoveredValue2) {
            int recoveredValue8 = arg2[recoveredValue2];
            int recoveredValue9 = (recoveredValue8 ^ arg1);
            int recoveredValue10 = (recoveredValue9 - arg1);
            int recoveredValue11 = (recoveredValue4 + recoveredValue10);
            int recoveredValue12 = recoveredValue11;
            arg2[recoveredValue2] = recoveredValue12;
            return;
         } else {
            int recoveredValue13 = arg2[recoveredValue5];
            int recoveredValue14 = (recoveredValue13 ^ arg1);
            int recoveredValue15 = (recoveredValue14 - arg1);
            int recoveredValue16 = (recoveredValue4 + recoveredValue15);
            int recoveredValue17 = recoveredValue16;
            int recoveredValue18 = (recoveredValue17 & 1073741823);
            arg2[recoveredValue5] = recoveredValue18;
            int recoveredValue19 = recoveredValue5 + (1);
            int recoveredValue20 = (recoveredValue17 >> 30);
            int recoveredValue21 = recoveredValue20;
            int recoveredValue22 = (int)(recoveredValue21);
            int recoveredValue23 = (int)(recoveredValue19);
            int recoveredValue24 = (int)(recoveredValue19);
            recoveredValue4 = recoveredValue22;
            recoveredValue5 = recoveredValue23;
            recoveredValue6 = recoveredValue24;
            continue looprecoveredValue7;
         }
      }
   }

   private static int spr_u250B__u233A_(int arg0, int arg1, int arg2, int[] arg3) {
      int recoveredValue0 = 1073741824;
      int recoveredValue1 = 0;
      int recoveredValue2 = 0;
      int recoveredValue3 = 1073741824;
      int recoveredValue4 = arg1;
      int recoveredValue5 = arg2;
      int recoveredValue6 = 0;
      int recoveredValue7 = (int)(arg0);
      int recoveredValue8 = (int)(recoveredValue0);
      int recoveredValue9 = (int)(recoveredValue1);
      int recoveredValue10 = (int)(recoveredValue2);
      int recoveredValue11 = (int)(recoveredValue3);
      int recoveredValue12 = (int)(recoveredValue4);
      int recoveredValue13 = (int)(recoveredValue5);
      int recoveredValue14 = (int)(recoveredValue6);
      int recoveredValue15 = (int)(0);
      looprecoveredValue16: while (true) {
         if (recoveredValue15 >= 30) {
            arg3[0] = recoveredValue8;
            arg3[1] = recoveredValue9;
            arg3[2] = recoveredValue10;
            arg3[3] = recoveredValue11;
            return (int)(recoveredValue7);
         } else {
            int recoveredValue17 = (recoveredValue7 >> 31);
            int recoveredValue18 = recoveredValue17;
            int recoveredValue19 = (recoveredValue13 & 1);
            int recoveredValue20 = -(recoveredValue19);
            int recoveredValue21 = recoveredValue20;
            int recoveredValue22 = (recoveredValue12 ^ recoveredValue18);
            int recoveredValue23 = recoveredValue22;
            int recoveredValue24 = (recoveredValue8 ^ recoveredValue18);
            int recoveredValue25 = recoveredValue24;
            int recoveredValue26 = (recoveredValue9 ^ recoveredValue18);
            int recoveredValue27 = recoveredValue26;
            int recoveredValue28 = (recoveredValue23 & recoveredValue21);
            int recoveredValue29 = (recoveredValue13 - recoveredValue28);
            int recoveredValue30 = recoveredValue29;
            int recoveredValue31 = (recoveredValue25 & recoveredValue21);
            int recoveredValue32 = (recoveredValue10 - recoveredValue31);
            int recoveredValue33 = recoveredValue32;
            int recoveredValue34 = (recoveredValue27 & recoveredValue21);
            int recoveredValue35 = (recoveredValue11 - recoveredValue34);
            int recoveredValue36 = recoveredValue35;
            int recoveredValue37 = (recoveredValue18 ^ -1);
            int recoveredValue38 = (recoveredValue21 & recoveredValue37);
            int recoveredValue39 = recoveredValue38;
            int recoveredValue40 = (recoveredValue7 ^ recoveredValue39);
            int recoveredValue41 = (recoveredValue39 - 1);
            int recoveredValue42 = (recoveredValue40 - recoveredValue41);
            int recoveredValue43 = recoveredValue42;
            int recoveredValue44 = (recoveredValue30 & recoveredValue39);
            int recoveredValue45 = (recoveredValue12 + recoveredValue44);
            int recoveredValue46 = recoveredValue45;
            int recoveredValue47 = (recoveredValue33 & recoveredValue39);
            int recoveredValue48 = (recoveredValue8 + recoveredValue47);
            int recoveredValue49 = recoveredValue48;
            int recoveredValue50 = (recoveredValue36 & recoveredValue39);
            int recoveredValue51 = (recoveredValue9 + recoveredValue50);
            int recoveredValue52 = recoveredValue51;
            int recoveredValue53 = (recoveredValue30 >> 1);
            int recoveredValue54 = recoveredValue53;
            int recoveredValue55 = (recoveredValue33 >> 1);
            int recoveredValue56 = recoveredValue55;
            int recoveredValue57 = recoveredValue14 + (1);
            int recoveredValue58 = (recoveredValue36 >> 1);
            int recoveredValue59 = recoveredValue58;
            int recoveredValue60 = (int)(recoveredValue43);
            int recoveredValue61 = (int)(recoveredValue49);
            int recoveredValue62 = (int)(recoveredValue52);
            int recoveredValue63 = (int)(recoveredValue56);
            int recoveredValue64 = (int)(recoveredValue59);
            int recoveredValue65 = (int)(recoveredValue46);
            int recoveredValue66 = (int)(recoveredValue54);
            int recoveredValue67 = (int)(recoveredValue57);
            int recoveredValue68 = (int)(recoveredValue57);
            recoveredValue7 = recoveredValue60;
            recoveredValue8 = recoveredValue61;
            recoveredValue9 = recoveredValue62;
            recoveredValue10 = recoveredValue63;
            recoveredValue11 = recoveredValue64;
            recoveredValue12 = recoveredValue65;
            recoveredValue13 = recoveredValue66;
            recoveredValue14 = recoveredValue67;
            recoveredValue15 = recoveredValue68;
            continue looprecoveredValue16;
         }
      }
   }

   private static int spr_u251D__u233A_(int arg0, int[] arg1, int[] arg2) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (arg0 - 1);
      int recoveredValue2 = recoveredValue1;
      int recoveredValue3 = 0;
      int recoveredValue4 = (int)(recoveredValue0);
      int recoveredValue5 = (int)(recoveredValue3);
      int recoveredValue6 = (int)(0);
      looprecoveredValue7: while (true) {
         if (recoveredValue6 >= recoveredValue2) {
            int recoveredValue8 = arg1[recoveredValue2];
            int recoveredValue9 = arg2[recoveredValue2];
            int recoveredValue10 = (recoveredValue8 + recoveredValue9);
            int recoveredValue11 = (recoveredValue4 + recoveredValue10);
            int recoveredValue12 = recoveredValue11;
            arg1[recoveredValue2] = recoveredValue12;
            int recoveredValue13 = (recoveredValue12 >> 30);
            int recoveredValue14 = recoveredValue13;
            return (int)(recoveredValue13);
         } else {
            int recoveredValue15 = arg1[recoveredValue5];
            int recoveredValue16 = arg2[recoveredValue5];
            int recoveredValue17 = (recoveredValue15 + recoveredValue16);
            int recoveredValue18 = (recoveredValue4 + recoveredValue17);
            int recoveredValue19 = recoveredValue18;
            int recoveredValue20 = (recoveredValue19 & 1073741823);
            arg1[recoveredValue5] = recoveredValue20;
            int recoveredValue21 = recoveredValue5 + (1);
            int recoveredValue22 = (recoveredValue19 >> 30);
            int recoveredValue23 = recoveredValue22;
            int recoveredValue24 = (int)(recoveredValue23);
            int recoveredValue25 = (int)(recoveredValue21);
            int recoveredValue26 = (int)(recoveredValue21);
            recoveredValue4 = recoveredValue24;
            recoveredValue5 = recoveredValue25;
            recoveredValue6 = recoveredValue26;
            continue looprecoveredValue7;
         }
      }
   }

   private static void spr_u2440__u233A_(int arg0, int[] arg1, int[] arg2, int[] arg3) {
      int recoveredValue0 = arg3[0];
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = arg3[1];
      int recoveredValue3 = recoveredValue2;
      int recoveredValue4 = arg3[2];
      int recoveredValue5 = recoveredValue4;
      int recoveredValue6 = arg3[3];
      int recoveredValue7 = recoveredValue6;
      int recoveredValue8 = arg1[0];
      int recoveredValue9 = recoveredValue8;
      int recoveredValue10 = arg2[0];
      int recoveredValue11 = recoveredValue10;
      long recoveredValue12 = (long)(recoveredValue1);
      long recoveredValue13 = (long)(recoveredValue9);
      long recoveredValue14 = (recoveredValue12 * recoveredValue13);
      long recoveredValue15 = (long)(recoveredValue3);
      long recoveredValue16 = (long)(recoveredValue11);
      long recoveredValue17 = (recoveredValue15 * recoveredValue16);
      long recoveredValue18 = (recoveredValue14 + recoveredValue17);
      long recoveredValue19 = recoveredValue18;
      long recoveredValue20 = (long)(recoveredValue5);
      long recoveredValue21 = (long)(recoveredValue9);
      long recoveredValue22 = (recoveredValue20 * recoveredValue21);
      long recoveredValue23 = (long)(recoveredValue7);
      long recoveredValue24 = (long)(recoveredValue11);
      long recoveredValue25 = (recoveredValue23 * recoveredValue24);
      long recoveredValue26 = (recoveredValue22 + recoveredValue25);
      long recoveredValue27 = recoveredValue26;
      long recoveredValue28 = (recoveredValue19 >> 30);
      long recoveredValue29 = recoveredValue28;
      long recoveredValue30 = (recoveredValue27 >> 30);
      long recoveredValue31 = recoveredValue30;
      int recoveredValue32 = 1;
      int recoveredValue33 = (int)(recoveredValue9);
      int recoveredValue34 = (int)(recoveredValue11);
      int recoveredValue35 = (int)(recoveredValue32);
      long recoveredValue36 = (long)(recoveredValue29);
      long recoveredValue37 = (long)(recoveredValue31);
      int recoveredValue38 = (int)(1);
      looprecoveredValue39: while (true) {
         if (recoveredValue38 >= arg0) {
            int recoveredValue40 = (arg0 - 1);
            int recoveredValue41 = (int)(recoveredValue36);
            arg1[recoveredValue40] = recoveredValue41;
            int recoveredValue42 = (arg0 - 1);
            int recoveredValue43 = (int)(recoveredValue37);
            arg2[recoveredValue42] = recoveredValue43;
            return;
         } else {
            int recoveredValue44 = arg1[recoveredValue35];
            int recoveredValue45 = recoveredValue44;
            int recoveredValue46 = arg2[recoveredValue35];
            int recoveredValue47 = recoveredValue46;
            long recoveredValue48 = (long)(recoveredValue1);
            long recoveredValue49 = (long)(recoveredValue45);
            long recoveredValue50 = (recoveredValue48 * recoveredValue49);
            long recoveredValue51 = (long)(recoveredValue3);
            long recoveredValue52 = (long)(recoveredValue47);
            long recoveredValue53 = (recoveredValue51 * recoveredValue52);
            long recoveredValue54 = (recoveredValue50 + recoveredValue53);
            long recoveredValue55 = (recoveredValue36 + recoveredValue54);
            long recoveredValue56 = recoveredValue55;
            long recoveredValue57 = (long)(recoveredValue5);
            long recoveredValue58 = (long)(recoveredValue45);
            long recoveredValue59 = (recoveredValue57 * recoveredValue58);
            long recoveredValue60 = (long)(recoveredValue7);
            long recoveredValue61 = (long)(recoveredValue47);
            long recoveredValue62 = (recoveredValue60 * recoveredValue61);
            long recoveredValue63 = (recoveredValue59 + recoveredValue62);
            long recoveredValue64 = (recoveredValue37 + recoveredValue63);
            long recoveredValue65 = recoveredValue64;
            int recoveredValue66 = (recoveredValue35 - 1);
            int recoveredValue67 = (int)(recoveredValue56);
            int recoveredValue68 = (recoveredValue67 & 1073741823);
            arg1[recoveredValue66] = recoveredValue68;
            long recoveredValue69 = (recoveredValue56 >> 30);
            long recoveredValue70 = recoveredValue69;
            int recoveredValue71 = (recoveredValue35 - 1);
            int recoveredValue72 = (int)(recoveredValue65);
            int recoveredValue73 = (recoveredValue72 & 1073741823);
            arg2[recoveredValue71] = recoveredValue73;
            int recoveredValue74 = recoveredValue35 + (1);
            long recoveredValue75 = (recoveredValue65 >> 30);
            long recoveredValue76 = recoveredValue75;
            int recoveredValue77 = (int)(recoveredValue45);
            int recoveredValue78 = (int)(recoveredValue47);
            int recoveredValue79 = (int)(recoveredValue74);
            long recoveredValue80 = (long)(recoveredValue70);
            long recoveredValue81 = (long)(recoveredValue76);
            int recoveredValue82 = (int)(recoveredValue74);
            recoveredValue33 = recoveredValue77;
            recoveredValue34 = recoveredValue78;
            recoveredValue35 = recoveredValue79;
            recoveredValue36 = recoveredValue80;
            recoveredValue37 = recoveredValue81;
            recoveredValue38 = recoveredValue82;
            continue looprecoveredValue39;
         }
      }
   }

   private static void spr_u2511__u233A_(int arg0, int[] arg1, int arg2, int[] arg3, int arg4) {
      int recoveredValue0 = 0;
      long recoveredValue1 = 0L;
      int recoveredValue2 = (int)(arg0);
      int recoveredValue3 = (int)(arg2);
      int recoveredValue4 = (int)(arg4);
      int recoveredValue5 = (int)(recoveredValue0);
      long recoveredValue6 = (long)(recoveredValue1);
      int recoveredValue7 = (int)(arg0);
      looprecoveredValue8: while (true) {
         if (recoveredValue7 <= 0) {
            return;
         } else {
            int recoveredValue9 = (int)(recoveredValue3);
            int recoveredValue10 = (int)(recoveredValue5);
            long recoveredValue11 = (long)(recoveredValue6);
            int recoveredValue12 = (int)(recoveredValue5);
            looprecoveredValue13: while (true) {
               int recoveredValue14 = java.lang.Math.min((int)(32), (int)(recoveredValue2));
               if (recoveredValue12 >= recoveredValue14) {
                  int recoveredValue15 = (int)(recoveredValue11);
                  int recoveredValue16 = recoveredValue4 + (1);
                  arg3[recoveredValue4] = recoveredValue15;
                  int recoveredValue17 = recoveredValue10 + (-32);
                  long recoveredValue18 = (recoveredValue11 >>> 32);
                  long recoveredValue19 = recoveredValue18;
                  int recoveredValue20 = recoveredValue2 + (-32);
                  int recoveredValue21 = (int)(recoveredValue20);
                  int recoveredValue22 = (int)(recoveredValue9);
                  int recoveredValue23 = (int)(recoveredValue16);
                  int recoveredValue24 = (int)(recoveredValue17);
                  long recoveredValue25 = (long)(recoveredValue19);
                  int recoveredValue26 = (int)(recoveredValue20);
                  recoveredValue2 = recoveredValue21;
                  recoveredValue3 = recoveredValue22;
                  recoveredValue4 = recoveredValue23;
                  recoveredValue5 = recoveredValue24;
                  recoveredValue6 = recoveredValue25;
                  recoveredValue7 = recoveredValue26;
                  continue looprecoveredValue8;
               } else {
                  int recoveredValue27 = arg1[recoveredValue9];
                  long recoveredValue28 = (long)(recoveredValue27);
                  int recoveredValue29 = recoveredValue9 + (1);
                  int recoveredValue30 = recoveredValue10 + (30);
                  long recoveredValue31 = (recoveredValue28 << recoveredValue10);
                  long recoveredValue32 = (recoveredValue11 | recoveredValue31);
                  long recoveredValue33 = recoveredValue32;
                  int recoveredValue34 = (int)(recoveredValue29);
                  int recoveredValue35 = (int)(recoveredValue30);
                  long recoveredValue36 = (long)(recoveredValue33);
                  int recoveredValue37 = (int)(recoveredValue30);
                  recoveredValue9 = recoveredValue34;
                  recoveredValue10 = recoveredValue35;
                  recoveredValue11 = recoveredValue36;
                  recoveredValue12 = recoveredValue37;
                  continue looprecoveredValue13;
               }
            }
         }
      }
   }

   private static int spr_u2021__u233B_(int arg0, int arg1, int arg2, int[] arg3) {
      int recoveredValue0 = 1;
      int recoveredValue1 = 0;
      int recoveredValue2 = 0;
      int recoveredValue3 = 1;
      int recoveredValue4 = arg1;
      int recoveredValue5 = arg2;
      int recoveredValue6 = 30;
      int recoveredValue7 = (int)(arg0);
      int recoveredValue8 = (int)(recoveredValue0);
      int recoveredValue9 = (int)(recoveredValue1);
      int recoveredValue10 = (int)(recoveredValue2);
      int recoveredValue11 = (int)(recoveredValue3);
      int recoveredValue12 = (int)(recoveredValue4);
      int recoveredValue13 = (int)(recoveredValue5);
      int recoveredValue14 = (int)(recoveredValue6);
      int recoveredValue15 = (int)(recoveredValue5);
      looprecoveredValue16: while (true) {
         int recoveredValue17 = (-1 << recoveredValue14);
         int recoveredValue18 = (recoveredValue15 | recoveredValue17);
         int recoveredValue19 = com.spire.presentation.packages.spruaf.spr_u2506__u222D_((int)(recoveredValue18));
         int recoveredValue20 = recoveredValue19;
         int recoveredValue21 = (recoveredValue13 >> recoveredValue20);
         int recoveredValue22 = recoveredValue21;
         int recoveredValue23 = (recoveredValue8 << recoveredValue20);
         int recoveredValue24 = recoveredValue23;
         int recoveredValue25 = (recoveredValue9 << recoveredValue20);
         int recoveredValue26 = recoveredValue25;
         int recoveredValue27 = (recoveredValue7 - recoveredValue20);
         int recoveredValue28 = recoveredValue27;
         int recoveredValue29 = (recoveredValue14 - recoveredValue20);
         int recoveredValue30 = recoveredValue29;
         if (recoveredValue29 > 0) {
            if (recoveredValue28 >= 0) {
               int recoveredValue31 = (recoveredValue28 + 1);
               if (recoveredValue31 <= recoveredValue30) {
                  int recoveredValue32 = (recoveredValue28 + 1);
                  int recoveredValue33 = recoveredValue32;
                  int recoveredValue34 = (32 - recoveredValue33);
                  int recoveredValue35 = (-1 >>> recoveredValue34);
                  int recoveredValue36 = (recoveredValue35 & 15);
                  int recoveredValue37 = recoveredValue36;
                  int recoveredValue38 = (recoveredValue12 + 1);
                  int recoveredValue39 = (recoveredValue38 & 4);
                  int recoveredValue40 = (recoveredValue39 << 1);
                  int recoveredValue41 = (recoveredValue12 + recoveredValue40);
                  int recoveredValue42 = recoveredValue41;
                  int recoveredValue43 = -(recoveredValue41);
                  int recoveredValue44 = (recoveredValue43 * recoveredValue22);
                  int recoveredValue45 = (recoveredValue44 & recoveredValue37);
                  int recoveredValue46 = recoveredValue45;
                  int recoveredValue47 = (recoveredValue12 * recoveredValue46);
                  int recoveredValue48 = (recoveredValue22 + recoveredValue47);
                  int recoveredValue49 = recoveredValue48;
                  int recoveredValue50 = (recoveredValue24 * recoveredValue46);
                  int recoveredValue51 = (recoveredValue10 + recoveredValue50);
                  int recoveredValue52 = recoveredValue51;
                  int recoveredValue53 = (recoveredValue26 * recoveredValue46);
                  int recoveredValue54 = (recoveredValue11 + recoveredValue53);
                  int recoveredValue55 = recoveredValue54;
                  int recoveredValue56 = (int)(recoveredValue28);
                  int recoveredValue57 = (int)(recoveredValue24);
                  int recoveredValue58 = (int)(recoveredValue26);
                  int recoveredValue59 = (int)(recoveredValue52);
                  int recoveredValue60 = (int)(recoveredValue55);
                  int recoveredValue61 = (int)(recoveredValue12);
                  int recoveredValue62 = (int)(recoveredValue49);
                  int recoveredValue63 = (int)(recoveredValue30);
                  int recoveredValue64 = (int)(recoveredValue49);
                  recoveredValue7 = recoveredValue56;
                  recoveredValue8 = recoveredValue57;
                  recoveredValue9 = recoveredValue58;
                  recoveredValue10 = recoveredValue59;
                  recoveredValue11 = recoveredValue60;
                  recoveredValue12 = recoveredValue61;
                  recoveredValue13 = recoveredValue62;
                  recoveredValue14 = recoveredValue63;
                  recoveredValue15 = recoveredValue64;
                  continue looprecoveredValue16;
               } else {
                  int recoveredValue65 = recoveredValue30;
                  int recoveredValue66 = (32 - recoveredValue65);
                  int recoveredValue67 = (-1 >>> recoveredValue66);
                  int recoveredValue68 = (recoveredValue67 & 15);
                  int recoveredValue69 = recoveredValue68;
                  int recoveredValue70 = (recoveredValue12 + 1);
                  int recoveredValue71 = (recoveredValue70 & 4);
                  int recoveredValue72 = (recoveredValue71 << 1);
                  int recoveredValue73 = (recoveredValue12 + recoveredValue72);
                  int recoveredValue74 = recoveredValue73;
                  int recoveredValue75 = -(recoveredValue73);
                  int recoveredValue76 = (recoveredValue75 * recoveredValue22);
                  int recoveredValue77 = (recoveredValue76 & recoveredValue69);
                  int recoveredValue78 = recoveredValue77;
                  int recoveredValue79 = (recoveredValue12 * recoveredValue78);
                  int recoveredValue80 = (recoveredValue22 + recoveredValue79);
                  int recoveredValue81 = recoveredValue80;
                  int recoveredValue82 = (recoveredValue24 * recoveredValue78);
                  int recoveredValue83 = (recoveredValue10 + recoveredValue82);
                  int recoveredValue84 = recoveredValue83;
                  int recoveredValue85 = (recoveredValue26 * recoveredValue78);
                  int recoveredValue86 = (recoveredValue11 + recoveredValue85);
                  int recoveredValue87 = recoveredValue86;
                  int recoveredValue88 = (int)(recoveredValue28);
                  int recoveredValue89 = (int)(recoveredValue24);
                  int recoveredValue90 = (int)(recoveredValue26);
                  int recoveredValue91 = (int)(recoveredValue84);
                  int recoveredValue92 = (int)(recoveredValue87);
                  int recoveredValue93 = (int)(recoveredValue12);
                  int recoveredValue94 = (int)(recoveredValue81);
                  int recoveredValue95 = (int)(recoveredValue30);
                  int recoveredValue96 = (int)(recoveredValue81);
                  recoveredValue7 = recoveredValue88;
                  recoveredValue8 = recoveredValue89;
                  recoveredValue9 = recoveredValue90;
                  recoveredValue10 = recoveredValue91;
                  recoveredValue11 = recoveredValue92;
                  recoveredValue12 = recoveredValue93;
                  recoveredValue13 = recoveredValue94;
                  recoveredValue14 = recoveredValue95;
                  recoveredValue15 = recoveredValue96;
                  continue looprecoveredValue16;
               }
            } else {
               int recoveredValue97 = -(recoveredValue28);
               int recoveredValue98 = recoveredValue97;
               int recoveredValue99 = recoveredValue12;
               int recoveredValue100 = recoveredValue22;
               int recoveredValue101 = -(recoveredValue99);
               int recoveredValue102 = recoveredValue101;
               int recoveredValue103 = recoveredValue24;
               int recoveredValue104 = recoveredValue10;
               int recoveredValue105 = -(recoveredValue103);
               int recoveredValue106 = recoveredValue105;
               int recoveredValue107 = recoveredValue26;
               int recoveredValue108 = recoveredValue11;
               int recoveredValue109 = -(recoveredValue107);
               int recoveredValue110 = recoveredValue109;
               int recoveredValue111 = (recoveredValue98 + 1);
               if (recoveredValue111 <= recoveredValue30) {
                  int recoveredValue112 = (recoveredValue98 + 1);
                  int recoveredValue113 = recoveredValue112;
                  int recoveredValue114 = (32 - recoveredValue113);
                  int recoveredValue115 = (-1 >>> recoveredValue114);
                  int recoveredValue116 = (recoveredValue115 & 63);
                  int recoveredValue117 = recoveredValue116;
                  int recoveredValue118 = (recoveredValue100 * recoveredValue102);
                  int recoveredValue119 = (recoveredValue100 * recoveredValue100);
                  int recoveredValue120 = (recoveredValue119 - 2);
                  int recoveredValue121 = (recoveredValue118 * recoveredValue120);
                  int recoveredValue122 = (recoveredValue121 & recoveredValue117);
                  int recoveredValue123 = recoveredValue122;
                  int recoveredValue124 = (recoveredValue100 * recoveredValue123);
                  int recoveredValue125 = (recoveredValue102 + recoveredValue124);
                  int recoveredValue126 = recoveredValue125;
                  int recoveredValue127 = (recoveredValue104 * recoveredValue123);
                  int recoveredValue128 = (recoveredValue106 + recoveredValue127);
                  int recoveredValue129 = recoveredValue128;
                  int recoveredValue130 = (recoveredValue108 * recoveredValue123);
                  int recoveredValue131 = (recoveredValue110 + recoveredValue130);
                  int recoveredValue132 = recoveredValue131;
                  int recoveredValue133 = (int)(recoveredValue98);
                  int recoveredValue134 = (int)(recoveredValue104);
                  int recoveredValue135 = (int)(recoveredValue108);
                  int recoveredValue136 = (int)(recoveredValue129);
                  int recoveredValue137 = (int)(recoveredValue132);
                  int recoveredValue138 = (int)(recoveredValue100);
                  int recoveredValue139 = (int)(recoveredValue126);
                  int recoveredValue140 = (int)(recoveredValue30);
                  int recoveredValue141 = (int)(recoveredValue126);
                  recoveredValue7 = recoveredValue133;
                  recoveredValue8 = recoveredValue134;
                  recoveredValue9 = recoveredValue135;
                  recoveredValue10 = recoveredValue136;
                  recoveredValue11 = recoveredValue137;
                  recoveredValue12 = recoveredValue138;
                  recoveredValue13 = recoveredValue139;
                  recoveredValue14 = recoveredValue140;
                  recoveredValue15 = recoveredValue141;
                  continue looprecoveredValue16;
               } else {
                  int recoveredValue142 = recoveredValue30;
                  int recoveredValue143 = (32 - recoveredValue142);
                  int recoveredValue144 = (-1 >>> recoveredValue143);
                  int recoveredValue145 = (recoveredValue144 & 63);
                  int recoveredValue146 = recoveredValue145;
                  int recoveredValue147 = (recoveredValue100 * recoveredValue102);
                  int recoveredValue148 = (recoveredValue100 * recoveredValue100);
                  int recoveredValue149 = (recoveredValue148 - 2);
                  int recoveredValue150 = (recoveredValue147 * recoveredValue149);
                  int recoveredValue151 = (recoveredValue150 & recoveredValue146);
                  int recoveredValue152 = recoveredValue151;
                  int recoveredValue153 = (recoveredValue100 * recoveredValue152);
                  int recoveredValue154 = (recoveredValue102 + recoveredValue153);
                  int recoveredValue155 = recoveredValue154;
                  int recoveredValue156 = (recoveredValue104 * recoveredValue152);
                  int recoveredValue157 = (recoveredValue106 + recoveredValue156);
                  int recoveredValue158 = recoveredValue157;
                  int recoveredValue159 = (recoveredValue108 * recoveredValue152);
                  int recoveredValue160 = (recoveredValue110 + recoveredValue159);
                  int recoveredValue161 = recoveredValue160;
                  int recoveredValue162 = (int)(recoveredValue98);
                  int recoveredValue163 = (int)(recoveredValue104);
                  int recoveredValue164 = (int)(recoveredValue108);
                  int recoveredValue165 = (int)(recoveredValue158);
                  int recoveredValue166 = (int)(recoveredValue161);
                  int recoveredValue167 = (int)(recoveredValue100);
                  int recoveredValue168 = (int)(recoveredValue155);
                  int recoveredValue169 = (int)(recoveredValue30);
                  int recoveredValue170 = (int)(recoveredValue155);
                  recoveredValue7 = recoveredValue162;
                  recoveredValue8 = recoveredValue163;
                  recoveredValue9 = recoveredValue164;
                  recoveredValue10 = recoveredValue165;
                  recoveredValue11 = recoveredValue166;
                  recoveredValue12 = recoveredValue167;
                  recoveredValue13 = recoveredValue168;
                  recoveredValue14 = recoveredValue169;
                  recoveredValue15 = recoveredValue170;
                  continue looprecoveredValue16;
               }
            }
         } else {
            arg3[0] = recoveredValue24;
            arg3[1] = recoveredValue26;
            arg3[2] = recoveredValue10;
            arg3[3] = recoveredValue11;
            return (int)(recoveredValue28);
         }
      }
   }
}
