package com.spire.presentation.packages;


import com.spire.presentation.packages.sprabaa;
import com.spire.presentation.packages.sprbyz;
import com.spire.presentation.packages.sprjcaa;
import com.spire.presentation.packages.sprkcaa;
import com.spire.presentation.packages.sprlsz;
import com.spire.presentation.packages.sprstz;
import com.spire.presentation.packages.sprsuz;
import com.spire.presentation.packages.sprtuz;
import com.spire.presentation.packages.sprubaa;
import com.spire.presentation.packages.sprvaaa;
import com.spire.presentation.packages.sprvyz;
import com.spire.presentation.packages.spryrz;
public final class sprpuz {
   private static final int[] spr_u203C_;
   public static final int spr_u201D_ = 32768;
   public static final int spr_u2031_ = 32767;

   public static void spr_u250C__u25A1_/* $VF was: spr┌□ */(sprlsz sprlsz, spryrz spryrz, int i, sprbyz sprbyz, byte[] abyte, int j, int k, int l, char[] achar) {
      int i1 = j - i;
      char[] achar1 = spryrz != null ? spryrz.spr_u2026_ : null;
      if (spryrz != null
         && (achar1[i1] == 0 || spryrz.spr_u2020_[i1] != 0)
         && (l == 258 || achar1[i1] <= l || achar != null && spryrz.spr_u2046__u25A1_/* $VF was: spr⁆□ */(i1) >= l)) {
         if (achar == null || achar1[i1] <= spryrz.spr_u2046__u25A1_/* $VF was: spr⁆□ */(i1)) {
            sprlsz.spr_u00AC_ = Math.min(achar1[i1], l);
            if (achar != null) {
               spryrz.spr_u25A1__u25A0_/* $VF was: spr□■ */(i1, sprlsz.spr_u00AC_, achar);
               sprlsz.spr_u222B_ = achar[sprlsz.spr_u00AC_];
               return;
            } else {
               sprlsz.spr_u222B_ = spryrz.spr_u2020_[i1];
               return;
            }
         }

         l = achar1[i1];
      }

      if (k - j < 3) {
         sprlsz.spr_u00AC_ = 0;
         sprlsz.spr_u222B_ = 0;
      } else {
         if (j + l > k) {
            l = k - j;
         }

         int j1 = 0;
         int k1 = 1;
         int l1 = j + l;
         int i2 = 8192;
         char[] a = sprbyz.spr_u00A9_;
         char[] ax = sprbyz.spr_u2018_;
         int axx = sprbyz.spr_u2019_[sprbyz.spr_u00B6_];
         int axxx = sprbyz.spr_u2031_[axx];
         int[] axxxx = sprbyz.spr_u203C_;
         int axxxxx = axxxx[axx];
         int i3 = a[axx];
         int l4;
         int j3 = (l4 = axx - i3) > 0 ? l4 : l4 + 32768;
         int l5 = j3;

         while (true) {
            if (l5 >= 32768 || i2 <= 0) {
               spryrz = spryrz;
               break;
            }

            int k3 = j;
            int l3 = j - j3;
            if (abyte[k3 + k1] == abyte[l3 + k1]) {
               int axxxxxx;
               if ((axxxxxx = sprbyz.spr_u2031_[j & 32767]) > 2 && abyte[k3] == abyte[l3]) {
                  int j4 = sprbyz.spr_u2031_[l3 & 32767];
                  int k4 = axxxxxx < j4 ? axxxxxx : j4;
                  if (k4 > l) {
                     k4 = l;
                  }

                  k3 += k4;
                  l3 += k4;
               }

               for (int j5 = k3; j5 != l1 && abyte[k3] == abyte[l3]; j5 = ++k3) {
                  l3++;
               }

               if ((k3 = k3 - j) > k1) {
                  int i5;
                  if (achar != null) {
                     for (int k5 = i5 = k1 + 1; k5 <= k3; k5 = i5) {
                        int i6 = i5;
                        char c0 = (char)j3;
                        i5++;
                        achar[i6] = c0;
                     }
                  }

                  j1 = j3;
                  k1 = k3;
                  if (k3 >= l) {
                     spryrz = spryrz;
                     break;
                  }
               }
            }

            if (a != ax && k1 >= axxx && axxxxx == axxxx[i3]) {
               a = ax;
            }

            axx = i3;
            if ((i3 = a[i3]) == axx) {
               spryrz = spryrz;
               break;
            }

            axx -= i3;
            l5 = j3 + (axx > 0 ? axx : 32768 + axx);
            i2--;
            j3 = l5;
            l5 = j3;
         }

         if (spryrz != null && l == 258 && achar != null && achar1[i1] != 0 && spryrz.spr_u2020_[i1] == 0) {
            spryrz spryrzx;
            if (k1 < 3) {
               spryrzx = spryrz;
               spryrz.spr_u2020_[i1] = 0;
               achar1[i1] = 0;
            } else {
               spryrzx = spryrz;
               spryrz.spr_u2020_[i1] = (char)j1;
               achar1[i1] = (char)k1;
            }

            spryrzx.spr_u25CF__u25A0_/* $VF was: spr●■ */(achar, i1, k1);
         }

         sprlsz.spr_u222B_ = j1;
         sprlsz.spr_u00AC_ = k1;
      }
   }

   public static void spr_u2578__u25A0_/* $VF was: spr╸■ */(sprlsz sprlsz, spryrz spryrz, byte[] abyte, int i, int j, sprjcaa sprjcaa) {
      sprbyz a = sprlsz.spr_u2020_;
      a.spr_u2534__u25A1_/* $VF was: spr┴□ */(abyte, Math.max(i - 32768, 0), i, j);
      int k = 0;
      int ax = 0;
      char[] achar = sprlsz.spr_u00B6_;
      int i1 = 0;

      int axx;
      for (int k3 = axx = i; k3 < j; k3 = ++axx) {
         a.spr_u2122__u2447_/* $VF was: spr™⑇ */(abyte, axx, j);
         spr_u250C__u25A1_/* $VF was: spr┌□ */(sprlsz, spryrz, i, a, abyte, axx, j, 258, achar);
         int axxx = sprlsz.spr_u00AC_;
         int axxxx = sprlsz.spr_u222B_;
         int i2 = sprlsz.spr_u222B_ > 1024 ? axxx - 1 : axxx;
         int j2 = ax > 1024 ? k - 1 : k;
         if (i1 != 0) {
            i1 = 0;
            if (i2 <= j2 + 1) {
               sprjcaa.spr_u2514__u25A0_/* $VF was: spr└■ */((char)k, (char)ax);

               int axxxxx;
               for (int i3 = axxxxx = 2; i3 < k; i3 = axxxxx) {
                  axx++;
                  axxxxx++;
                  a.spr_u2122__u2447_/* $VF was: spr™⑇ */(abyte, axx, j);
               }
               continue;
            }

            sprjcaa.spr_u2514__u25A0_/* $VF was: spr└■ */((char)(abyte[axx - 1] & 0xFF), '\u0000');
            if (i2 >= 3 && axxx < 258) {
               i1 = 1;
               k = axxx;
               ax = axxxx;
               continue;
            }
         } else if (i2 >= 3 && axxx < 258) {
            i1 = 1;
            k = axxx;
            ax = axxxx;
            continue;
         }

         if (i2 >= 3) {
            sprjcaa.spr_u2514__u25A0_/* $VF was: spr└■ */((char)axxx, (char)axxxx);
         } else {
            axxx = 1;
            sprjcaa.spr_u2514__u25A0_/* $VF was: spr└■ */((char)(abyte[axx] & 0xFF), '\u0000');
         }

         int l2;
         for (int j3 = l2 = 1; j3 < axxx; j3 = l2) {
            axx++;
            l2++;
            a.spr_u2122__u2447_/* $VF was: spr™⑇ */(abyte, axx, j);
         }
      }
   }

   static {
      int[] aint = new int[32];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 16;
      aint[2] = 8;
      aint[3] = 24;
      aint[4] = 4;
      aint[5] = 20;
      aint[6] = 12;
      aint[7] = 28;
      aint[8] = 2;
      aint[9] = 18;
      aint[10] = 10;
      aint[11] = 26;
      aint[12] = 6;
      aint[13] = 22;
      aint[14] = 14;
      aint[15] = 30;
      aint[16] = 1;
      aint[17] = 17;
      aint[18] = 9;
      aint[19] = 25;
      aint[20] = 5;
      aint[21] = 21;
      aint[22] = 13;
      aint[23] = 29;
      aint[24] = 3;
      aint[25] = 19;
      aint[26] = 11;
      aint[27] = 27;
      aint[28] = 7;
      aint[29] = 23;
      aint[30] = 15;
      aint[31] = 31;
      spr_u203C_ = aint;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void spr_u2543__u25A1_/* $VF was: spr╃□ */(sprlsz sprlsz, sprabaa sprabaa, byte[] abyte, int i, int j, boolean k, sprtuz sprtuz) {
      switch (sprstz.spr_u2031_[sprabaa.spr_u203C_.ordinal()]) {
         case 1:

            spr_u2042__u25A1_/* $VF was: spr⁂□ */(sprlsz, sprabaa, (boolean)k, abyte, i, j, sprtuz);
            return;
         case 2:
            spr_u222B__u25A1_/* $VF was: spr∫□ */(sprlsz, sprabaa, (boolean)k, abyte, i, j, sprtuz);
            return;
         case 3:
            spr_u252F__u25A0_/* $VF was: spr┯■ */(sprlsz, sprabaa, (boolean)k, abyte, i, j, sprtuz);
      }
   }

   public static int spr_u252E__u25A0_/* $VF was: spr┮■ */(sprlsz sprlsz, char[] achar, char[] achar1, int i, int j) {
      int[] aint = sprlsz.spr_u2022_;
      System.arraycopy(sprlsz.spr_u00A7_, 0, aint, 0, 288);
      int[] aint1 = sprlsz.spr_u2030_;
      System.arraycopy(sprlsz.spr_u00A7_, 0, aint1, 0, 32);
      int a = 3;
      int[] aint2 = sprlsz.spr_u201D_;
      System.arraycopy(sprlsz.spr_u00A7_, 0, aint2, 0, 288);
      int[] aint3 = sprlsz.spr_u2122_;
      System.arraycopy(sprlsz.spr_u00A7_, 0, aint3, 0, 32);
      int[] aint4 = sprsuz.spr_u2020_;
      int[] aint5 = sprsuz.spr_u2031_;
      int[] aint6 = sprsuz.spr_u201D_;

      int ax;
      for (int l2 = ax = i; l2 < j; l2 = ++ax) {
         int axx = achar1[ax];
         int i1 = achar[ax];
         if (axx == 0) {
            aint2[i1]++;
         } else {
            aint2[aint4[i1]]++;
            int axxx;
            aint3[axxx = aint5[axx]]++;
            a += aint6[i1];
            if (axxx > 3) {
               a += axxx / 2 - 1;
            }
         }
      }

      aint2[256] = 1;
      int[] aint7 = sprlsz.spr_u2327_;
      System.arraycopy(aint2, 0, sprlsz.spr_u2327_, 0, 288);
      spr_uFEFF__u2014__u25A1_/* $VF was: spr﻿—□ */(sprlsz, aint7);
      sprubaa.spr_u2242__u25A1_/* $VF was: spr≂□ */(sprlsz, aint7, 15, aint);
      int[] aint8 = sprlsz.spr_uFE34_;
      System.arraycopy(aint3, 0, aint8, 0, 32);
      spr_uFEFF__u2014__u25A1_/* $VF was: spr﻿—□ */(sprlsz, aint8);
      sprubaa.spr_u2242__u25A1_/* $VF was: spr≂□ */(sprlsz, aint8, 15, aint1);
      spr_u222D__u25A1_/* $VF was: spr∭□ */(aint1);
      a += spr_u258C__u25A0_/* $VF was: spr▌■ */(sprlsz, aint, aint1);

      int k1;
      for (int l1 = k1 = 0; l1 < 288; l1 = k1) {
         int i3 = aint2[k1];
         int j3 = aint[k1];
         k1++;
         a += i3 * j3;
      }

      for (int i2 = k1 = 0; i2 < 32; i2 = k1) {
         int j2 = aint3[k1];
         int k2 = aint1[k1];
         k1++;
         a += j2 * k2;
      }

      return a;
   }

   private static /* synthetic */ void spr_uFEFF__u2014__u25A1_(sprlsz cookie, int[] counts) {
        int a;
        int a2;
        int a3;
        int a4;
        int[] a5 = cookie.spr_u2328_;
        int n = a4 = counts.length;
        while (n >= 0) {
            if (a4 == 0) {
                return;
            }
            if (counts[a4 - 1] != 0) break;
            n = --a4;
        }
        System.arraycopy(sprlsz.spr_u00A7_, 0, a5, 0, a4 + 1);
        int a6 = counts[0];
        int a7 = 0;
        int n2 = a3 = 0;
        while (n2 < a4 + 1) {
            if (a3 == a4 || counts[a3] != a6) {
                if (a6 == 0 && a7 >= 5 || a6 != 0 && a7 >= 7) {
                    int n3 = a2 = 0;
                    while (n3 < a7) {
                        int n4 = a3 - a2 - 1;
                        a5[n4] = 1;
                        n3 = ++a2;
                    }
                }
                a7 = 1;
                if (a3 != a4) {
                    a6 = counts[a3];
                }
            } else {
                ++a7;
            }
            n2 = ++a3;
        }
        a7 = 0;
        a3 = counts[0];
        a2 = 0;
        int n5 = a = 0;
        while (n5 < a4 + 1) {
            if (a == a4 || a5[a] != 0 || counts[a] - a3 >= 4 || a3 - counts[a] >= 4) {
                if (a7 >= 4 || a7 >= 3 && a2 == 0) {
                    int a8;
                    int a9 = (a2 + a7 / 2) / a7;
                    if (a9 < 1) {
                        a9 = 1;
                    }
                    if (a2 == 0) {
                        a9 = 0;
                    }
                    int n6 = a8 = 0;
                    while (n6 < a7) {
                        int n7 = a - a8 - 1;
                        counts[n7] = a9;
                        n6 = ++a8;
                    }
                }
                a7 = 0;
                a2 = 0;
                a3 = a < a4 - 3 ? (counts[a] + counts[a + 1] + counts[a + 2] + counts[a + 3] + 2) / 4 : (a < a4 ? counts[a] : 0);
            }
            ++a7;
            if (a != a4) {
                a2 += counts[a];
            }
            n5 = ++a;
        }
    }

   private static void spr_u252F__u25A0_(com.spire.presentation.packages.sprlsz arg0, com.spire.presentation.packages.sprabaa arg1, boolean arg2, byte[] arg3, int arg4, int arg5, com.spire.presentation.packages.sprtuz arg6) {
      com.spire.presentation.packages.spryrz recoveredValue0 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u201C_;
      com.spire.presentation.packages.spryrz recoveredValue1 = recoveredValue0;
      int recoveredValue2 = (arg5 - arg4);
      ((com.spire.presentation.packages.spryrz)(recoveredValue0)).spr_u2122__u06E9_((int)(recoveredValue2));
      com.spire.presentation.packages.sprvyz recoveredValue3 = com.spire.presentation.packages.sprvyz.spr_u2031_;
      com.spire.presentation.packages.sprvyz recoveredValue4 = recoveredValue3;
      int recoveredValue5 = ((com.spire.presentation.packages.sprabaa)(arg1)).spr_u201D_;
      com.spire.presentation.packages.sprjcaa recoveredValue6 = com.spire.presentation.packages.sprkcaa.spr_u2440__u25A1_((com.spire.presentation.packages.sprlsz)(arg0), (int)(recoveredValue5), (com.spire.presentation.packages.spryrz)(recoveredValue1), (byte[])(arg3), (int)(arg4), (int)(arg5));
      com.spire.presentation.packages.sprjcaa recoveredValue7 = recoveredValue6;
      int recoveredValue8 = ((com.spire.presentation.packages.sprjcaa)(recoveredValue6)).spr_u2031_;
      if (recoveredValue8 >= 1000) {
         char[] recoveredValue9 = ((com.spire.presentation.packages.sprjcaa)(recoveredValue7)).spr_u201D_;
         char[] recoveredValue10 = ((com.spire.presentation.packages.sprjcaa)(recoveredValue7)).spr_u203C_;
         int recoveredValue11 = ((com.spire.presentation.packages.sprjcaa)(recoveredValue7)).spr_u2031_;
         com.spire.presentation.packages.sprpuz.spr_u2476__u25A1_((com.spire.presentation.packages.sprlsz)(arg0), (com.spire.presentation.packages.sprvyz)(recoveredValue4), (boolean)(arg2), (char[])(recoveredValue9), (char[])(recoveredValue10), (int)(0), (int)(recoveredValue11), (com.spire.presentation.packages.sprtuz)(arg6));
         return;
      } else {
         com.spire.presentation.packages.sprjcaa recoveredValue12 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u233B_;
         com.spire.presentation.packages.sprjcaa recoveredValue13 = recoveredValue12;
         ((com.spire.presentation.packages.sprjcaa)(recoveredValue13)).spr_u2504_();
         char[] recoveredValue14 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u222D_;
         long[] recoveredValue15 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u224B_;
         com.spire.presentation.packages.sprkcaa.spr_u2528__u25A0_((com.spire.presentation.packages.sprlsz)(arg0), (com.spire.presentation.packages.spryrz)(recoveredValue1), (byte[])(arg3), (int)(arg4), (int)(arg5), (char[])(recoveredValue14), (long[])(recoveredValue15));
         char[] recoveredValue16 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u222D_;
         com.spire.presentation.packages.sprkcaa.spr_u252B__u25A1_((com.spire.presentation.packages.sprlsz)(arg0), (com.spire.presentation.packages.spryrz)(recoveredValue1), (byte[])(arg3), (int)(arg4), (int)(arg5), (char[])(recoveredValue16), (com.spire.presentation.packages.sprjcaa)(recoveredValue13));
         char[] recoveredValue17 = ((com.spire.presentation.packages.sprjcaa)(recoveredValue7)).spr_u201D_;
         char[] recoveredValue18 = ((com.spire.presentation.packages.sprjcaa)(recoveredValue7)).spr_u203C_;
         int recoveredValue19 = ((com.spire.presentation.packages.sprjcaa)(recoveredValue7)).spr_u2031_;
         int recoveredValue20 = com.spire.presentation.packages.sprpuz.spr_u252E__u25A0_((com.spire.presentation.packages.sprlsz)(arg0), (char[])(recoveredValue17), (char[])(recoveredValue18), (int)(0), (int)(recoveredValue19));
         int recoveredValue21 = recoveredValue20;
         char[] recoveredValue22 = ((com.spire.presentation.packages.sprjcaa)(recoveredValue13)).spr_u201D_;
         char[] recoveredValue23 = ((com.spire.presentation.packages.sprjcaa)(recoveredValue13)).spr_u203C_;
         int recoveredValue24 = ((com.spire.presentation.packages.sprjcaa)(recoveredValue13)).spr_u2031_;
         int recoveredValue25 = com.spire.presentation.packages.sprpuz.spr_u2504__u25A1_((com.spire.presentation.packages.sprlsz)(arg0), (char[])(recoveredValue22), (char[])(recoveredValue23), (int)(recoveredValue24));
         if (recoveredValue25 >= recoveredValue21) {
            char[] recoveredValue26 = ((com.spire.presentation.packages.sprjcaa)(recoveredValue7)).spr_u201D_;
            char[] recoveredValue27 = ((com.spire.presentation.packages.sprjcaa)(recoveredValue7)).spr_u203C_;
            int recoveredValue28 = ((com.spire.presentation.packages.sprjcaa)(recoveredValue7)).spr_u2031_;
            com.spire.presentation.packages.sprpuz.spr_u2476__u25A1_((com.spire.presentation.packages.sprlsz)(arg0), (com.spire.presentation.packages.sprvyz)(recoveredValue4), (boolean)(arg2), (char[])(recoveredValue26), (char[])(recoveredValue27), (int)(0), (int)(recoveredValue28), (com.spire.presentation.packages.sprtuz)(arg6));
            return;
         } else {
            com.spire.presentation.packages.sprvyz recoveredValue29 = com.spire.presentation.packages.sprvyz.spr_u201D_;
            com.spire.presentation.packages.sprvyz recoveredValue30 = recoveredValue29;
            com.spire.presentation.packages.sprjcaa recoveredValue31 = recoveredValue13;
            char[] recoveredValue32 = ((com.spire.presentation.packages.sprjcaa)(recoveredValue31)).spr_u201D_;
            char[] recoveredValue33 = ((com.spire.presentation.packages.sprjcaa)(recoveredValue31)).spr_u203C_;
            int recoveredValue34 = ((com.spire.presentation.packages.sprjcaa)(recoveredValue31)).spr_u2031_;
            com.spire.presentation.packages.sprpuz.spr_u2476__u25A1_((com.spire.presentation.packages.sprlsz)(arg0), (com.spire.presentation.packages.sprvyz)(recoveredValue30), (boolean)(arg2), (char[])(recoveredValue32), (char[])(recoveredValue33), (int)(0), (int)(recoveredValue34), (com.spire.presentation.packages.sprtuz)(arg6));
            return;
         }
      }
   }

   private static int spr_u258C__u25A0_(com.spire.presentation.packages.sprlsz arg0, int[] arg1, int[] arg2) {
      int recoveredValue0 = 2147483647;
      int recoveredValue1 = 0;
      int recoveredValue2 = (int)(recoveredValue0);
      int recoveredValue3 = (int)(recoveredValue1);
      int recoveredValue4 = (int)(0);
      looprecoveredValue5: while (true) {
         if (recoveredValue4 >= 8) {
            return (int)(recoveredValue2);
         } else {
            int recoveredValue6 = (recoveredValue3 & 1);
            if (recoveredValue6 == 0) {
               int recoveredValue7 = (recoveredValue3 & 2);
               if (recoveredValue7 == 0) {
                  int recoveredValue8 = (recoveredValue3 & 4);
                  if (recoveredValue8 == 0) {
                     int recoveredValue9 = com.spire.presentation.packages.sprpuz.spr_u2582__u25A0_((com.spire.presentation.packages.sprlsz)(arg0), (int[])(arg1), (int[])(arg2), (boolean)(((0 & 1) != 0)), (boolean)(((0 & 1) != 0)), (boolean)(((0 & 1) != 0)));
                     int recoveredValue10 = recoveredValue9;
                     if (recoveredValue9 >= recoveredValue2) {
                        int recoveredValue11 = recoveredValue3 + (1);
                        int recoveredValue12 = (int)(recoveredValue2);
                        int recoveredValue13 = (int)(recoveredValue11);
                        int recoveredValue14 = (int)(recoveredValue11);
                        recoveredValue2 = recoveredValue12;
                        recoveredValue3 = recoveredValue13;
                        recoveredValue4 = recoveredValue14;
                        continue looprecoveredValue5;
                     } else {
                        int recoveredValue15 = recoveredValue10;
                        int recoveredValue16 = recoveredValue3 + (1);
                        int recoveredValue17 = (int)(recoveredValue15);
                        int recoveredValue18 = (int)(recoveredValue16);
                        int recoveredValue19 = (int)(recoveredValue16);
                        recoveredValue2 = recoveredValue17;
                        recoveredValue3 = recoveredValue18;
                        recoveredValue4 = recoveredValue19;
                        continue looprecoveredValue5;
                     }
                  } else {
                     int recoveredValue20 = com.spire.presentation.packages.sprpuz.spr_u2582__u25A0_((com.spire.presentation.packages.sprlsz)(arg0), (int[])(arg1), (int[])(arg2), (boolean)(((0 & 1) != 0)), (boolean)(((0 & 1) != 0)), (boolean)(((1 & 1) != 0)));
                     int recoveredValue21 = recoveredValue20;
                     if (recoveredValue20 >= recoveredValue2) {
                        int recoveredValue22 = recoveredValue3 + (1);
                        int recoveredValue23 = (int)(recoveredValue2);
                        int recoveredValue24 = (int)(recoveredValue22);
                        int recoveredValue25 = (int)(recoveredValue22);
                        recoveredValue2 = recoveredValue23;
                        recoveredValue3 = recoveredValue24;
                        recoveredValue4 = recoveredValue25;
                        continue looprecoveredValue5;
                     } else {
                        int recoveredValue26 = recoveredValue21;
                        int recoveredValue27 = recoveredValue3 + (1);
                        int recoveredValue28 = (int)(recoveredValue26);
                        int recoveredValue29 = (int)(recoveredValue27);
                        int recoveredValue30 = (int)(recoveredValue27);
                        recoveredValue2 = recoveredValue28;
                        recoveredValue3 = recoveredValue29;
                        recoveredValue4 = recoveredValue30;
                        continue looprecoveredValue5;
                     }
                  }
               } else {
                  int recoveredValue31 = (recoveredValue3 & 4);
                  if (recoveredValue31 == 0) {
                     int recoveredValue32 = com.spire.presentation.packages.sprpuz.spr_u2582__u25A0_((com.spire.presentation.packages.sprlsz)(arg0), (int[])(arg1), (int[])(arg2), (boolean)(((0 & 1) != 0)), (boolean)(((1 & 1) != 0)), (boolean)(((0 & 1) != 0)));
                     int recoveredValue33 = recoveredValue32;
                     if (recoveredValue32 >= recoveredValue2) {
                        int recoveredValue34 = recoveredValue3 + (1);
                        int recoveredValue35 = (int)(recoveredValue2);
                        int recoveredValue36 = (int)(recoveredValue34);
                        int recoveredValue37 = (int)(recoveredValue34);
                        recoveredValue2 = recoveredValue35;
                        recoveredValue3 = recoveredValue36;
                        recoveredValue4 = recoveredValue37;
                        continue looprecoveredValue5;
                     } else {
                        int recoveredValue38 = recoveredValue33;
                        int recoveredValue39 = recoveredValue3 + (1);
                        int recoveredValue40 = (int)(recoveredValue38);
                        int recoveredValue41 = (int)(recoveredValue39);
                        int recoveredValue42 = (int)(recoveredValue39);
                        recoveredValue2 = recoveredValue40;
                        recoveredValue3 = recoveredValue41;
                        recoveredValue4 = recoveredValue42;
                        continue looprecoveredValue5;
                     }
                  } else {
                     int recoveredValue43 = com.spire.presentation.packages.sprpuz.spr_u2582__u25A0_((com.spire.presentation.packages.sprlsz)(arg0), (int[])(arg1), (int[])(arg2), (boolean)(((0 & 1) != 0)), (boolean)(((1 & 1) != 0)), (boolean)(((1 & 1) != 0)));
                     int recoveredValue44 = recoveredValue43;
                     if (recoveredValue43 >= recoveredValue2) {
                        int recoveredValue45 = recoveredValue3 + (1);
                        int recoveredValue46 = (int)(recoveredValue2);
                        int recoveredValue47 = (int)(recoveredValue45);
                        int recoveredValue48 = (int)(recoveredValue45);
                        recoveredValue2 = recoveredValue46;
                        recoveredValue3 = recoveredValue47;
                        recoveredValue4 = recoveredValue48;
                        continue looprecoveredValue5;
                     } else {
                        int recoveredValue49 = recoveredValue44;
                        int recoveredValue50 = recoveredValue3 + (1);
                        int recoveredValue51 = (int)(recoveredValue49);
                        int recoveredValue52 = (int)(recoveredValue50);
                        int recoveredValue53 = (int)(recoveredValue50);
                        recoveredValue2 = recoveredValue51;
                        recoveredValue3 = recoveredValue52;
                        recoveredValue4 = recoveredValue53;
                        continue looprecoveredValue5;
                     }
                  }
               }
            } else {
               int recoveredValue54 = (recoveredValue3 & 2);
               if (recoveredValue54 == 0) {
                  int recoveredValue55 = (recoveredValue3 & 4);
                  if (recoveredValue55 == 0) {
                     int recoveredValue56 = com.spire.presentation.packages.sprpuz.spr_u2582__u25A0_((com.spire.presentation.packages.sprlsz)(arg0), (int[])(arg1), (int[])(arg2), (boolean)(((1 & 1) != 0)), (boolean)(((0 & 1) != 0)), (boolean)(((0 & 1) != 0)));
                     int recoveredValue57 = recoveredValue56;
                     if (recoveredValue56 >= recoveredValue2) {
                        int recoveredValue58 = recoveredValue3 + (1);
                        int recoveredValue59 = (int)(recoveredValue2);
                        int recoveredValue60 = (int)(recoveredValue58);
                        int recoveredValue61 = (int)(recoveredValue58);
                        recoveredValue2 = recoveredValue59;
                        recoveredValue3 = recoveredValue60;
                        recoveredValue4 = recoveredValue61;
                        continue looprecoveredValue5;
                     } else {
                        int recoveredValue62 = recoveredValue57;
                        int recoveredValue63 = recoveredValue3 + (1);
                        int recoveredValue64 = (int)(recoveredValue62);
                        int recoveredValue65 = (int)(recoveredValue63);
                        int recoveredValue66 = (int)(recoveredValue63);
                        recoveredValue2 = recoveredValue64;
                        recoveredValue3 = recoveredValue65;
                        recoveredValue4 = recoveredValue66;
                        continue looprecoveredValue5;
                     }
                  } else {
                     int recoveredValue67 = com.spire.presentation.packages.sprpuz.spr_u2582__u25A0_((com.spire.presentation.packages.sprlsz)(arg0), (int[])(arg1), (int[])(arg2), (boolean)(((1 & 1) != 0)), (boolean)(((0 & 1) != 0)), (boolean)(((1 & 1) != 0)));
                     int recoveredValue68 = recoveredValue67;
                     if (recoveredValue67 >= recoveredValue2) {
                        int recoveredValue69 = recoveredValue3 + (1);
                        int recoveredValue70 = (int)(recoveredValue2);
                        int recoveredValue71 = (int)(recoveredValue69);
                        int recoveredValue72 = (int)(recoveredValue69);
                        recoveredValue2 = recoveredValue70;
                        recoveredValue3 = recoveredValue71;
                        recoveredValue4 = recoveredValue72;
                        continue looprecoveredValue5;
                     } else {
                        int recoveredValue73 = recoveredValue68;
                        int recoveredValue74 = recoveredValue3 + (1);
                        int recoveredValue75 = (int)(recoveredValue73);
                        int recoveredValue76 = (int)(recoveredValue74);
                        int recoveredValue77 = (int)(recoveredValue74);
                        recoveredValue2 = recoveredValue75;
                        recoveredValue3 = recoveredValue76;
                        recoveredValue4 = recoveredValue77;
                        continue looprecoveredValue5;
                     }
                  }
               } else {
                  int recoveredValue78 = (recoveredValue3 & 4);
                  if (recoveredValue78 == 0) {
                     int recoveredValue79 = com.spire.presentation.packages.sprpuz.spr_u2582__u25A0_((com.spire.presentation.packages.sprlsz)(arg0), (int[])(arg1), (int[])(arg2), (boolean)(((1 & 1) != 0)), (boolean)(((1 & 1) != 0)), (boolean)(((0 & 1) != 0)));
                     int recoveredValue80 = recoveredValue79;
                     if (recoveredValue79 >= recoveredValue2) {
                        int recoveredValue81 = recoveredValue3 + (1);
                        int recoveredValue82 = (int)(recoveredValue2);
                        int recoveredValue83 = (int)(recoveredValue81);
                        int recoveredValue84 = (int)(recoveredValue81);
                        recoveredValue2 = recoveredValue82;
                        recoveredValue3 = recoveredValue83;
                        recoveredValue4 = recoveredValue84;
                        continue looprecoveredValue5;
                     } else {
                        int recoveredValue85 = recoveredValue80;
                        int recoveredValue86 = recoveredValue3 + (1);
                        int recoveredValue87 = (int)(recoveredValue85);
                        int recoveredValue88 = (int)(recoveredValue86);
                        int recoveredValue89 = (int)(recoveredValue86);
                        recoveredValue2 = recoveredValue87;
                        recoveredValue3 = recoveredValue88;
                        recoveredValue4 = recoveredValue89;
                        continue looprecoveredValue5;
                     }
                  } else {
                     int recoveredValue90 = com.spire.presentation.packages.sprpuz.spr_u2582__u25A0_((com.spire.presentation.packages.sprlsz)(arg0), (int[])(arg1), (int[])(arg2), (boolean)(((1 & 1) != 0)), (boolean)(((1 & 1) != 0)), (boolean)(((1 & 1) != 0)));
                     int recoveredValue91 = recoveredValue90;
                     if (recoveredValue90 >= recoveredValue2) {
                        int recoveredValue92 = recoveredValue3 + (1);
                        int recoveredValue93 = (int)(recoveredValue2);
                        int recoveredValue94 = (int)(recoveredValue92);
                        int recoveredValue95 = (int)(recoveredValue92);
                        recoveredValue2 = recoveredValue93;
                        recoveredValue3 = recoveredValue94;
                        recoveredValue4 = recoveredValue95;
                        continue looprecoveredValue5;
                     } else {
                        int recoveredValue96 = recoveredValue91;
                        int recoveredValue97 = recoveredValue3 + (1);
                        int recoveredValue98 = (int)(recoveredValue96);
                        int recoveredValue99 = (int)(recoveredValue97);
                        int recoveredValue100 = (int)(recoveredValue97);
                        recoveredValue2 = recoveredValue98;
                        recoveredValue3 = recoveredValue99;
                        recoveredValue4 = recoveredValue100;
                        continue looprecoveredValue5;
                     }
                  }
               }
            }
         }
      }
   }

   private static int spr_u2504__u25A1_(com.spire.presentation.packages.sprlsz arg0, char[] arg1, char[] arg2, int arg3) {
      int[] recoveredValue0 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u2022_;
      int[] recoveredValue1 = recoveredValue0;
      int[] recoveredValue2 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u2030_;
      int[] recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprpuz.spr_u21A0__u25A1_((int[])(recoveredValue1), (int[])(recoveredValue3));
      int recoveredValue4 = 3;
      int[] recoveredValue5 = com.spire.presentation.packages.sprsuz.spr_u203C_;
      int[] recoveredValue6 = recoveredValue5;
      int[] recoveredValue7 = com.spire.presentation.packages.sprsuz.spr_u201D_;
      int[] recoveredValue8 = recoveredValue7;
      int[] recoveredValue9 = com.spire.presentation.packages.sprsuz.spr_u2020_;
      int[] recoveredValue10 = recoveredValue9;
      int recoveredValue11 = 0;
      int recoveredValue12 = (int)(recoveredValue4);
      int recoveredValue13 = (int)(recoveredValue11);
      int recoveredValue14 = (int)(0);
      looprecoveredValue15: while (true) {
         if (recoveredValue14 >= arg3) {
            int recoveredValue16 = recoveredValue1[256];
            int recoveredValue17 = (recoveredValue12 + recoveredValue16);
            int recoveredValue18 = recoveredValue17;
            return (int)(recoveredValue17);
         } else {
            char recoveredValue19 = arg2[recoveredValue13];
            char recoveredValue20 = recoveredValue19;
            char recoveredValue21 = arg1[recoveredValue13];
            char recoveredValue22 = recoveredValue21;
            if (recoveredValue20 != 0) {
               int recoveredValue23 = recoveredValue10[recoveredValue22];
               int recoveredValue24 = recoveredValue1[recoveredValue23];
               int recoveredValue25 = (recoveredValue12 + recoveredValue24);
               int recoveredValue26 = recoveredValue25;
               int recoveredValue27 = recoveredValue8[recoveredValue22];
               int recoveredValue28 = (recoveredValue25 + recoveredValue27);
               int recoveredValue29 = recoveredValue28;
               int recoveredValue30 = recoveredValue29 + (5);
               if (recoveredValue20 >= 4097) {
                  if (recoveredValue20 >= 16385) {
                     int recoveredValue31 = (recoveredValue30 + 13);
                     int recoveredValue32 = recoveredValue31;
                     int recoveredValue33 = recoveredValue13 + (1);
                     int recoveredValue34 = (int)(recoveredValue32);
                     int recoveredValue35 = (int)(recoveredValue33);
                     int recoveredValue36 = (int)(recoveredValue33);
                     recoveredValue12 = recoveredValue34;
                     recoveredValue13 = recoveredValue35;
                     recoveredValue14 = recoveredValue36;
                     continue looprecoveredValue15;
                  } else {
                     if (recoveredValue20 >= 8193) {
                        int recoveredValue37 = (recoveredValue30 + 12);
                        int recoveredValue38 = recoveredValue37;
                        int recoveredValue39 = recoveredValue13 + (1);
                        int recoveredValue40 = (int)(recoveredValue38);
                        int recoveredValue41 = (int)(recoveredValue39);
                        int recoveredValue42 = (int)(recoveredValue39);
                        recoveredValue12 = recoveredValue40;
                        recoveredValue13 = recoveredValue41;
                        recoveredValue14 = recoveredValue42;
                        continue looprecoveredValue15;
                     } else {
                        int recoveredValue43 = (recoveredValue30 + 11);
                        int recoveredValue44 = recoveredValue43;
                        int recoveredValue45 = recoveredValue13 + (1);
                        int recoveredValue46 = (int)(recoveredValue44);
                        int recoveredValue47 = (int)(recoveredValue45);
                        int recoveredValue48 = (int)(recoveredValue45);
                        recoveredValue12 = recoveredValue46;
                        recoveredValue13 = recoveredValue47;
                        recoveredValue14 = recoveredValue48;
                        continue looprecoveredValue15;
                     }
                  }
               } else {
                  int recoveredValue49 = recoveredValue6[recoveredValue20];
                  int recoveredValue50 = (recoveredValue30 + recoveredValue49);
                  int recoveredValue51 = recoveredValue50;
                  int recoveredValue52 = recoveredValue13 + (1);
                  int recoveredValue53 = (int)(recoveredValue51);
                  int recoveredValue54 = (int)(recoveredValue52);
                  int recoveredValue55 = (int)(recoveredValue52);
                  recoveredValue12 = recoveredValue53;
                  recoveredValue13 = recoveredValue54;
                  recoveredValue14 = recoveredValue55;
                  continue looprecoveredValue15;
               }
            } else {
               int recoveredValue56 = recoveredValue1[recoveredValue22];
               int recoveredValue57 = (recoveredValue12 + recoveredValue56);
               int recoveredValue58 = recoveredValue57;
               int recoveredValue59 = recoveredValue13 + (1);
               int recoveredValue60 = (int)(recoveredValue58);
               int recoveredValue61 = (int)(recoveredValue59);
               int recoveredValue62 = (int)(recoveredValue59);
               recoveredValue12 = recoveredValue60;
               recoveredValue13 = recoveredValue61;
               recoveredValue14 = recoveredValue62;
               continue looprecoveredValue15;
            }
         }
      }
   }

   private static void spr_u222B__u25A1_(com.spire.presentation.packages.sprlsz arg0, com.spire.presentation.packages.sprabaa arg1, boolean arg2, byte[] arg3, int arg4, int arg5, com.spire.presentation.packages.sprtuz arg6) {
      com.spire.presentation.packages.spryrz recoveredValue0 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u201C_;
      com.spire.presentation.packages.spryrz recoveredValue1 = recoveredValue0;
      int recoveredValue2 = (arg5 - arg4);
      ((com.spire.presentation.packages.spryrz)(recoveredValue1)).spr_u2122__u06E9_((int)(recoveredValue2));
      int recoveredValue3 = ((com.spire.presentation.packages.sprabaa)(arg1)).spr_u201D_;
      com.spire.presentation.packages.sprjcaa recoveredValue4 = com.spire.presentation.packages.sprkcaa.spr_u2440__u25A1_((com.spire.presentation.packages.sprlsz)(arg0), (int)(recoveredValue3), (com.spire.presentation.packages.spryrz)(recoveredValue1), (byte[])(arg3), (int)(arg4), (int)(arg5));
      com.spire.presentation.packages.sprjcaa recoveredValue5 = recoveredValue4;
      char[] recoveredValue6 = ((com.spire.presentation.packages.sprjcaa)(recoveredValue4)).spr_u201D_;
      char[] recoveredValue7 = ((com.spire.presentation.packages.sprjcaa)(recoveredValue4)).spr_u203C_;
      int recoveredValue8 = ((com.spire.presentation.packages.sprjcaa)(recoveredValue5)).spr_u2031_;
      int recoveredValue9 = com.spire.presentation.packages.sprvaaa.spr_u25A7__u25A0_((com.spire.presentation.packages.sprlsz)(arg0), (char[])(recoveredValue6), (char[])(recoveredValue7), (int)(recoveredValue8));
      int recoveredValue10 = recoveredValue9;
      int[] recoveredValue11 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u2042_;
      int[] recoveredValue12 = recoveredValue11;
      int recoveredValue13 = 1;
      int recoveredValue14 = (int)(recoveredValue13);
      int recoveredValue15 = (int)(1);
      looprecoveredValue16: while (true) {
         if (recoveredValue15 > recoveredValue10) {
            return;
         } else {
            int recoveredValue17 = (recoveredValue14 - 1);
            int recoveredValue18 = recoveredValue12[recoveredValue17];
            int recoveredValue19 = recoveredValue18;
            int recoveredValue20 = recoveredValue12[recoveredValue14];
            int recoveredValue21 = recoveredValue20;
            com.spire.presentation.packages.sprvyz recoveredValue22 = com.spire.presentation.packages.sprvyz.spr_u2031_;
            if (recoveredValue14 != recoveredValue10) {
               char[] recoveredValue23 = ((com.spire.presentation.packages.sprjcaa)(recoveredValue5)).spr_u201D_;
               char[] recoveredValue24 = ((com.spire.presentation.packages.sprjcaa)(recoveredValue5)).spr_u203C_;
               int recoveredValue25 = recoveredValue14 + (1);
               com.spire.presentation.packages.sprpuz.spr_u2476__u25A1_((com.spire.presentation.packages.sprlsz)(arg0), (com.spire.presentation.packages.sprvyz)(recoveredValue22), (boolean)(((0 & 1) != 0)), (char[])(recoveredValue23), (char[])(recoveredValue24), (int)(recoveredValue19), (int)(recoveredValue21), (com.spire.presentation.packages.sprtuz)(arg6));
               int recoveredValue26 = (int)(recoveredValue25);
               int recoveredValue27 = (int)(recoveredValue25);
               recoveredValue14 = recoveredValue26;
               recoveredValue15 = recoveredValue27;
               continue looprecoveredValue16;
            } else {
               if ((arg2 ? 1 : 0) == 0) {
                  char[] recoveredValue28 = ((com.spire.presentation.packages.sprjcaa)(recoveredValue5)).spr_u201D_;
                  char[] recoveredValue29 = ((com.spire.presentation.packages.sprjcaa)(recoveredValue5)).spr_u203C_;
                  int recoveredValue30 = recoveredValue14 + (1);
                  com.spire.presentation.packages.sprpuz.spr_u2476__u25A1_((com.spire.presentation.packages.sprlsz)(arg0), (com.spire.presentation.packages.sprvyz)(recoveredValue22), (boolean)(((0 & 1) != 0)), (char[])(recoveredValue28), (char[])(recoveredValue29), (int)(recoveredValue19), (int)(recoveredValue21), (com.spire.presentation.packages.sprtuz)(arg6));
                  int recoveredValue31 = (int)(recoveredValue30);
                  int recoveredValue32 = (int)(recoveredValue30);
                  recoveredValue14 = recoveredValue31;
                  recoveredValue15 = recoveredValue32;
                  continue looprecoveredValue16;
               } else {
                  char[] recoveredValue33 = ((com.spire.presentation.packages.sprjcaa)(recoveredValue5)).spr_u201D_;
                  char[] recoveredValue34 = ((com.spire.presentation.packages.sprjcaa)(recoveredValue5)).spr_u203C_;
                  int recoveredValue35 = recoveredValue14 + (1);
                  com.spire.presentation.packages.sprpuz.spr_u2476__u25A1_((com.spire.presentation.packages.sprlsz)(arg0), (com.spire.presentation.packages.sprvyz)(recoveredValue22), (boolean)(((1 & 1) != 0)), (char[])(recoveredValue33), (char[])(recoveredValue34), (int)(recoveredValue19), (int)(recoveredValue21), (com.spire.presentation.packages.sprtuz)(arg6));
                  int recoveredValue36 = (int)(recoveredValue35);
                  int recoveredValue37 = (int)(recoveredValue35);
                  recoveredValue14 = recoveredValue36;
                  recoveredValue15 = recoveredValue37;
                  continue looprecoveredValue16;
               }
            }
         }
      }
   }

   private static void spr_u222D__u25A1_(int[] arg0) {
      int recoveredValue0 = 0;
      int recoveredValue1 = 0;
      int recoveredValue2 = (int)(recoveredValue0);
      int recoveredValue3 = (int)(recoveredValue1);
      int recoveredValue4 = (int)(0);
      looprecoveredValue5: while (true) {
         if (recoveredValue4 >= 30) {
            if (recoveredValue2 != 0) {
               if (recoveredValue2 != 1) {
                  return;
               } else {
                  int recoveredValue6 = arg0[0];
                  if (recoveredValue6 == 0) {
                     arg0[0] = 1;
                     return;
                  } else {
                     arg0[1] = 1;
                     return;
                  }
               }
            } else {
               arg0[0] = 1;
               arg0[1] = 1;
               return;
            }
         } else {
            int recoveredValue7 = arg0[recoveredValue3];
            if (recoveredValue7 == 0) {
               int recoveredValue8 = recoveredValue3 + (1);
               int recoveredValue9 = (int)(recoveredValue2);
               int recoveredValue10 = (int)(recoveredValue8);
               int recoveredValue11 = (int)(recoveredValue8);
               recoveredValue2 = recoveredValue9;
               recoveredValue3 = recoveredValue10;
               recoveredValue4 = recoveredValue11;
               continue looprecoveredValue5;
            } else {
               int recoveredValue12 = recoveredValue2 + (1);
               if (recoveredValue12 != 2) {
                  int recoveredValue13 = recoveredValue3 + (1);
                  int recoveredValue14 = (int)(recoveredValue12);
                  int recoveredValue15 = (int)(recoveredValue13);
                  int recoveredValue16 = (int)(recoveredValue13);
                  recoveredValue2 = recoveredValue14;
                  recoveredValue3 = recoveredValue15;
                  recoveredValue4 = recoveredValue16;
                  continue looprecoveredValue5;
               } else {
                  return;
               }
            }
         }
      }
   }

   private static void spr_u2042__u25A1_(com.spire.presentation.packages.sprlsz arg0, com.spire.presentation.packages.sprabaa arg1, boolean arg2, byte[] arg3, int arg4, int arg5, com.spire.presentation.packages.sprtuz arg6) {
      int recoveredValue0 = com.spire.presentation.packages.sprvaaa.spr_u2514__u25A1_((com.spire.presentation.packages.sprlsz)(arg0), (byte[])(arg3), (int)(arg4), (int)(arg5));
      int recoveredValue1 = recoveredValue0;
      int[] recoveredValue2 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u2042_;
      int[] recoveredValue3 = recoveredValue2;
      int recoveredValue4 = 1;
      int recoveredValue5 = (int)(recoveredValue4);
      int recoveredValue6 = (int)(1);
      looprecoveredValue7: while (true) {
         if (recoveredValue6 > recoveredValue1) {
            return;
         } else {
            if (recoveredValue5 != recoveredValue1) {
               int recoveredValue8 = (recoveredValue5 - 1);
               int recoveredValue9 = recoveredValue3[recoveredValue8];
               int recoveredValue10 = recoveredValue5 + (1);
               int recoveredValue11 = recoveredValue3[recoveredValue5];
               com.spire.presentation.packages.sprpuz.spr_u252F__u25A0_((com.spire.presentation.packages.sprlsz)(arg0), (com.spire.presentation.packages.sprabaa)(arg1), (boolean)(((0 & 1) != 0)), (byte[])(arg3), (int)(recoveredValue9), (int)(recoveredValue11), (com.spire.presentation.packages.sprtuz)(arg6));
               int recoveredValue12 = (int)(recoveredValue10);
               int recoveredValue13 = (int)(recoveredValue10);
               recoveredValue5 = recoveredValue12;
               recoveredValue6 = recoveredValue13;
               continue looprecoveredValue7;
            } else {
               if ((arg2 ? 1 : 0) == 0) {
                  int recoveredValue14 = (recoveredValue5 - 1);
                  int recoveredValue15 = recoveredValue3[recoveredValue14];
                  int recoveredValue16 = recoveredValue5 + (1);
                  int recoveredValue17 = recoveredValue3[recoveredValue5];
                  com.spire.presentation.packages.sprpuz.spr_u252F__u25A0_((com.spire.presentation.packages.sprlsz)(arg0), (com.spire.presentation.packages.sprabaa)(arg1), (boolean)(((0 & 1) != 0)), (byte[])(arg3), (int)(recoveredValue15), (int)(recoveredValue17), (com.spire.presentation.packages.sprtuz)(arg6));
                  int recoveredValue18 = (int)(recoveredValue16);
                  int recoveredValue19 = (int)(recoveredValue16);
                  recoveredValue5 = recoveredValue18;
                  recoveredValue6 = recoveredValue19;
                  continue looprecoveredValue7;
               } else {
                  int recoveredValue20 = (recoveredValue5 - 1);
                  int recoveredValue21 = recoveredValue3[recoveredValue20];
                  int recoveredValue22 = recoveredValue5 + (1);
                  int recoveredValue23 = recoveredValue3[recoveredValue5];
                  com.spire.presentation.packages.sprpuz.spr_u252F__u25A0_((com.spire.presentation.packages.sprlsz)(arg0), (com.spire.presentation.packages.sprabaa)(arg1), (boolean)(((1 & 1) != 0)), (byte[])(arg3), (int)(recoveredValue21), (int)(recoveredValue23), (com.spire.presentation.packages.sprtuz)(arg6));
                  int recoveredValue24 = (int)(recoveredValue22);
                  int recoveredValue25 = (int)(recoveredValue22);
                  recoveredValue5 = recoveredValue24;
                  recoveredValue6 = recoveredValue25;
                  continue looprecoveredValue7;
               }
            }
         }
      }
   }

   private static void spr_u2476__u25A1_(com.spire.presentation.packages.sprlsz arg0, com.spire.presentation.packages.sprvyz arg1, boolean arg2, char[] arg3, char[] arg4, int arg5, int arg6, com.spire.presentation.packages.sprtuz arg7) {
      int[] recoveredValue0 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u2022_;
      int[] recoveredValue1 = recoveredValue0;
      int[] recoveredValue2 = com.spire.presentation.packages.sprlsz.spr_u00A7_;
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue2), (int)(0), (java.lang.Object)(recoveredValue1), (int)(0), (int)(288));
      int[] recoveredValue3 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u2030_;
      int[] recoveredValue4 = recoveredValue3;
      int[] recoveredValue5 = com.spire.presentation.packages.sprlsz.spr_u00A7_;
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue5), (int)(0), (java.lang.Object)(recoveredValue4), (int)(0), (int)(32));
      int[] recoveredValue6 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u201D_;
      int[] recoveredValue7 = recoveredValue6;
      int[] recoveredValue8 = com.spire.presentation.packages.sprlsz.spr_u00A7_;
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue8), (int)(0), (java.lang.Object)(recoveredValue7), (int)(0), (int)(288));
      int[] recoveredValue9 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u2122_;
      int[] recoveredValue10 = recoveredValue9;
      int[] recoveredValue11 = com.spire.presentation.packages.sprlsz.spr_u00A7_;
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue11), (int)(0), (java.lang.Object)(recoveredValue10), (int)(0), (int)(32));
      if ((arg2 ? 1 : 0) == 0) {
         ((com.spire.presentation.packages.sprtuz)(arg7)).spr_u2544__u25A0_((int)(0), (int)(1));
         com.spire.presentation.packages.sprvyz recoveredValue12 = com.spire.presentation.packages.sprvyz.spr_u201D_;
         if (((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue12))) {
            ((com.spire.presentation.packages.sprtuz)(arg7)).spr_u2544__u25A0_((int)(2), (int)(2));
            com.spire.presentation.packages.sprvyz recoveredValue13 = com.spire.presentation.packages.sprvyz.spr_u201D_;
            if (((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue13))) {
               com.spire.presentation.packages.sprpuz.spr_u2523__u25A0_((char[])(arg3), (char[])(arg4), (int)(arg5), (int)(arg6), (int[])(recoveredValue7), (int[])(recoveredValue10));
               com.spire.presentation.packages.sprpuz.spr_uFEFF__u2014__u25A1_((com.spire.presentation.packages.sprlsz)(arg0), (int[])(recoveredValue7));
               com.spire.presentation.packages.sprubaa.spr_u2242__u25A1_((com.spire.presentation.packages.sprlsz)(arg0), (int[])(recoveredValue7), (int)(15), (int[])(recoveredValue1));
               com.spire.presentation.packages.sprpuz.spr_uFEFF__u2014__u25A1_((com.spire.presentation.packages.sprlsz)(arg0), (int[])(recoveredValue10));
               com.spire.presentation.packages.sprubaa.spr_u2242__u25A1_((com.spire.presentation.packages.sprlsz)(arg0), (int[])(recoveredValue10), (int)(15), (int[])(recoveredValue4));
               com.spire.presentation.packages.sprpuz.spr_u222D__u25A1_((int[])(recoveredValue4));
               com.spire.presentation.packages.sprpuz.spr_u232B__u25A1_((com.spire.presentation.packages.sprlsz)(arg0), (int[])(recoveredValue1), (int[])(recoveredValue4), (com.spire.presentation.packages.sprtuz)(arg7));
               int[] recoveredValue14 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u2327_;
               int[] recoveredValue15 = recoveredValue14;
               int[] recoveredValue16 = com.spire.presentation.packages.sprlsz.spr_u00A7_;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue16), (int)(0), (java.lang.Object)(recoveredValue15), (int)(0), (int)(288));
               int[] recoveredValue17 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_uFE3B_;
               int[] recoveredValue18 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u222E_;
               com.spire.presentation.packages.sprpuz.spr_u253B__u25A0_((int[])(recoveredValue1), (int)(288), (int)(15), (int[])(recoveredValue15), (int[])(recoveredValue17), (int[])(recoveredValue18));
               int[] recoveredValue19 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u2122_;
               int[] recoveredValue20 = recoveredValue19;
               int[] recoveredValue21 = com.spire.presentation.packages.sprlsz.spr_u00A7_;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue21), (int)(0), (java.lang.Object)(recoveredValue20), (int)(0), (int)(32));
               int[] recoveredValue22 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_uFE3B_;
               int[] recoveredValue23 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u222E_;
               com.spire.presentation.packages.sprpuz.spr_u253B__u25A0_((int[])(recoveredValue4), (int)(32), (int)(15), (int[])(recoveredValue20), (int[])(recoveredValue22), (int[])(recoveredValue23));
               com.spire.presentation.packages.sprpuz.spr_u2557__u25A1_((char[])(arg3), (char[])(arg4), (int)(arg5), (int)(arg6), (int[])(recoveredValue15), (int[])(recoveredValue1), (int[])(recoveredValue20), (int[])(recoveredValue4), (com.spire.presentation.packages.sprtuz)(arg7));
               int recoveredValue24 = recoveredValue15[256];
               int recoveredValue25 = recoveredValue1[256];
               ((com.spire.presentation.packages.sprtuz)(arg7)).spr_u2544__u25A0_((int)(recoveredValue24), (int)(recoveredValue25));
               return;
            } else {
               com.spire.presentation.packages.sprpuz.spr_u21A0__u25A1_((int[])(recoveredValue1), (int[])(recoveredValue4));
               int[] recoveredValue26 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u2327_;
               int[] recoveredValue27 = recoveredValue26;
               int[] recoveredValue28 = com.spire.presentation.packages.sprlsz.spr_u00A7_;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue28), (int)(0), (java.lang.Object)(recoveredValue27), (int)(0), (int)(288));
               int[] recoveredValue29 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_uFE3B_;
               int[] recoveredValue30 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u222E_;
               com.spire.presentation.packages.sprpuz.spr_u253B__u25A0_((int[])(recoveredValue1), (int)(288), (int)(15), (int[])(recoveredValue27), (int[])(recoveredValue29), (int[])(recoveredValue30));
               int[] recoveredValue31 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u2122_;
               int[] recoveredValue32 = recoveredValue31;
               int[] recoveredValue33 = com.spire.presentation.packages.sprlsz.spr_u00A7_;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue33), (int)(0), (java.lang.Object)(recoveredValue32), (int)(0), (int)(32));
               int[] recoveredValue34 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_uFE3B_;
               int[] recoveredValue35 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u222E_;
               com.spire.presentation.packages.sprpuz.spr_u253B__u25A0_((int[])(recoveredValue4), (int)(32), (int)(15), (int[])(recoveredValue32), (int[])(recoveredValue34), (int[])(recoveredValue35));
               com.spire.presentation.packages.sprpuz.spr_u2557__u25A1_((char[])(arg3), (char[])(arg4), (int)(arg5), (int)(arg6), (int[])(recoveredValue27), (int[])(recoveredValue1), (int[])(recoveredValue32), (int[])(recoveredValue4), (com.spire.presentation.packages.sprtuz)(arg7));
               int recoveredValue36 = recoveredValue27[256];
               int recoveredValue37 = recoveredValue1[256];
               ((com.spire.presentation.packages.sprtuz)(arg7)).spr_u2544__u25A0_((int)(recoveredValue36), (int)(recoveredValue37));
               return;
            }
         } else {
            ((com.spire.presentation.packages.sprtuz)(arg7)).spr_u2544__u25A0_((int)(1), (int)(2));
            com.spire.presentation.packages.sprvyz recoveredValue38 = com.spire.presentation.packages.sprvyz.spr_u201D_;
            if (((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue38))) {
               com.spire.presentation.packages.sprpuz.spr_u2523__u25A0_((char[])(arg3), (char[])(arg4), (int)(arg5), (int)(arg6), (int[])(recoveredValue7), (int[])(recoveredValue10));
               com.spire.presentation.packages.sprpuz.spr_uFEFF__u2014__u25A1_((com.spire.presentation.packages.sprlsz)(arg0), (int[])(recoveredValue7));
               com.spire.presentation.packages.sprubaa.spr_u2242__u25A1_((com.spire.presentation.packages.sprlsz)(arg0), (int[])(recoveredValue7), (int)(15), (int[])(recoveredValue1));
               com.spire.presentation.packages.sprpuz.spr_uFEFF__u2014__u25A1_((com.spire.presentation.packages.sprlsz)(arg0), (int[])(recoveredValue10));
               com.spire.presentation.packages.sprubaa.spr_u2242__u25A1_((com.spire.presentation.packages.sprlsz)(arg0), (int[])(recoveredValue10), (int)(15), (int[])(recoveredValue4));
               com.spire.presentation.packages.sprpuz.spr_u222D__u25A1_((int[])(recoveredValue4));
               com.spire.presentation.packages.sprpuz.spr_u232B__u25A1_((com.spire.presentation.packages.sprlsz)(arg0), (int[])(recoveredValue1), (int[])(recoveredValue4), (com.spire.presentation.packages.sprtuz)(arg7));
               int[] recoveredValue39 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u2327_;
               int[] recoveredValue40 = recoveredValue39;
               int[] recoveredValue41 = com.spire.presentation.packages.sprlsz.spr_u00A7_;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue41), (int)(0), (java.lang.Object)(recoveredValue40), (int)(0), (int)(288));
               int[] recoveredValue42 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_uFE3B_;
               int[] recoveredValue43 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u222E_;
               com.spire.presentation.packages.sprpuz.spr_u253B__u25A0_((int[])(recoveredValue1), (int)(288), (int)(15), (int[])(recoveredValue40), (int[])(recoveredValue42), (int[])(recoveredValue43));
               int[] recoveredValue44 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u2122_;
               int[] recoveredValue45 = recoveredValue44;
               int[] recoveredValue46 = com.spire.presentation.packages.sprlsz.spr_u00A7_;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue46), (int)(0), (java.lang.Object)(recoveredValue45), (int)(0), (int)(32));
               int[] recoveredValue47 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_uFE3B_;
               int[] recoveredValue48 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u222E_;
               com.spire.presentation.packages.sprpuz.spr_u253B__u25A0_((int[])(recoveredValue4), (int)(32), (int)(15), (int[])(recoveredValue45), (int[])(recoveredValue47), (int[])(recoveredValue48));
               com.spire.presentation.packages.sprpuz.spr_u2557__u25A1_((char[])(arg3), (char[])(arg4), (int)(arg5), (int)(arg6), (int[])(recoveredValue40), (int[])(recoveredValue1), (int[])(recoveredValue45), (int[])(recoveredValue4), (com.spire.presentation.packages.sprtuz)(arg7));
               int recoveredValue49 = recoveredValue40[256];
               int recoveredValue50 = recoveredValue1[256];
               ((com.spire.presentation.packages.sprtuz)(arg7)).spr_u2544__u25A0_((int)(recoveredValue49), (int)(recoveredValue50));
               return;
            } else {
               com.spire.presentation.packages.sprpuz.spr_u21A0__u25A1_((int[])(recoveredValue1), (int[])(recoveredValue4));
               int[] recoveredValue51 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u2327_;
               int[] recoveredValue52 = recoveredValue51;
               int[] recoveredValue53 = com.spire.presentation.packages.sprlsz.spr_u00A7_;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue53), (int)(0), (java.lang.Object)(recoveredValue52), (int)(0), (int)(288));
               int[] recoveredValue54 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_uFE3B_;
               int[] recoveredValue55 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u222E_;
               com.spire.presentation.packages.sprpuz.spr_u253B__u25A0_((int[])(recoveredValue1), (int)(288), (int)(15), (int[])(recoveredValue52), (int[])(recoveredValue54), (int[])(recoveredValue55));
               int[] recoveredValue56 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u2122_;
               int[] recoveredValue57 = recoveredValue56;
               int[] recoveredValue58 = com.spire.presentation.packages.sprlsz.spr_u00A7_;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue58), (int)(0), (java.lang.Object)(recoveredValue57), (int)(0), (int)(32));
               int[] recoveredValue59 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_uFE3B_;
               int[] recoveredValue60 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u222E_;
               com.spire.presentation.packages.sprpuz.spr_u253B__u25A0_((int[])(recoveredValue4), (int)(32), (int)(15), (int[])(recoveredValue57), (int[])(recoveredValue59), (int[])(recoveredValue60));
               com.spire.presentation.packages.sprpuz.spr_u2557__u25A1_((char[])(arg3), (char[])(arg4), (int)(arg5), (int)(arg6), (int[])(recoveredValue52), (int[])(recoveredValue1), (int[])(recoveredValue57), (int[])(recoveredValue4), (com.spire.presentation.packages.sprtuz)(arg7));
               int recoveredValue61 = recoveredValue52[256];
               int recoveredValue62 = recoveredValue1[256];
               ((com.spire.presentation.packages.sprtuz)(arg7)).spr_u2544__u25A0_((int)(recoveredValue61), (int)(recoveredValue62));
               return;
            }
         }
      } else {
         ((com.spire.presentation.packages.sprtuz)(arg7)).spr_u2544__u25A0_((int)(1), (int)(1));
         com.spire.presentation.packages.sprvyz recoveredValue63 = com.spire.presentation.packages.sprvyz.spr_u201D_;
         if (((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue63))) {
            ((com.spire.presentation.packages.sprtuz)(arg7)).spr_u2544__u25A0_((int)(2), (int)(2));
            com.spire.presentation.packages.sprvyz recoveredValue64 = com.spire.presentation.packages.sprvyz.spr_u201D_;
            if (((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue64))) {
               com.spire.presentation.packages.sprpuz.spr_u2523__u25A0_((char[])(arg3), (char[])(arg4), (int)(arg5), (int)(arg6), (int[])(recoveredValue7), (int[])(recoveredValue10));
               com.spire.presentation.packages.sprpuz.spr_uFEFF__u2014__u25A1_((com.spire.presentation.packages.sprlsz)(arg0), (int[])(recoveredValue7));
               com.spire.presentation.packages.sprubaa.spr_u2242__u25A1_((com.spire.presentation.packages.sprlsz)(arg0), (int[])(recoveredValue7), (int)(15), (int[])(recoveredValue1));
               com.spire.presentation.packages.sprpuz.spr_uFEFF__u2014__u25A1_((com.spire.presentation.packages.sprlsz)(arg0), (int[])(recoveredValue10));
               com.spire.presentation.packages.sprubaa.spr_u2242__u25A1_((com.spire.presentation.packages.sprlsz)(arg0), (int[])(recoveredValue10), (int)(15), (int[])(recoveredValue4));
               com.spire.presentation.packages.sprpuz.spr_u222D__u25A1_((int[])(recoveredValue4));
               com.spire.presentation.packages.sprpuz.spr_u232B__u25A1_((com.spire.presentation.packages.sprlsz)(arg0), (int[])(recoveredValue1), (int[])(recoveredValue4), (com.spire.presentation.packages.sprtuz)(arg7));
               int[] recoveredValue65 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u2327_;
               int[] recoveredValue66 = recoveredValue65;
               int[] recoveredValue67 = com.spire.presentation.packages.sprlsz.spr_u00A7_;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue67), (int)(0), (java.lang.Object)(recoveredValue66), (int)(0), (int)(288));
               int[] recoveredValue68 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_uFE3B_;
               int[] recoveredValue69 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u222E_;
               com.spire.presentation.packages.sprpuz.spr_u253B__u25A0_((int[])(recoveredValue1), (int)(288), (int)(15), (int[])(recoveredValue66), (int[])(recoveredValue68), (int[])(recoveredValue69));
               int[] recoveredValue70 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u2122_;
               int[] recoveredValue71 = recoveredValue70;
               int[] recoveredValue72 = com.spire.presentation.packages.sprlsz.spr_u00A7_;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue72), (int)(0), (java.lang.Object)(recoveredValue71), (int)(0), (int)(32));
               int[] recoveredValue73 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_uFE3B_;
               int[] recoveredValue74 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u222E_;
               com.spire.presentation.packages.sprpuz.spr_u253B__u25A0_((int[])(recoveredValue4), (int)(32), (int)(15), (int[])(recoveredValue71), (int[])(recoveredValue73), (int[])(recoveredValue74));
               com.spire.presentation.packages.sprpuz.spr_u2557__u25A1_((char[])(arg3), (char[])(arg4), (int)(arg5), (int)(arg6), (int[])(recoveredValue66), (int[])(recoveredValue1), (int[])(recoveredValue71), (int[])(recoveredValue4), (com.spire.presentation.packages.sprtuz)(arg7));
               int recoveredValue75 = recoveredValue66[256];
               int recoveredValue76 = recoveredValue1[256];
               ((com.spire.presentation.packages.sprtuz)(arg7)).spr_u2544__u25A0_((int)(recoveredValue75), (int)(recoveredValue76));
               return;
            } else {
               com.spire.presentation.packages.sprpuz.spr_u21A0__u25A1_((int[])(recoveredValue1), (int[])(recoveredValue4));
               int[] recoveredValue77 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u2327_;
               int[] recoveredValue78 = recoveredValue77;
               int[] recoveredValue79 = com.spire.presentation.packages.sprlsz.spr_u00A7_;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue79), (int)(0), (java.lang.Object)(recoveredValue78), (int)(0), (int)(288));
               int[] recoveredValue80 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_uFE3B_;
               int[] recoveredValue81 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u222E_;
               com.spire.presentation.packages.sprpuz.spr_u253B__u25A0_((int[])(recoveredValue1), (int)(288), (int)(15), (int[])(recoveredValue78), (int[])(recoveredValue80), (int[])(recoveredValue81));
               int[] recoveredValue82 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u2122_;
               int[] recoveredValue83 = recoveredValue82;
               int[] recoveredValue84 = com.spire.presentation.packages.sprlsz.spr_u00A7_;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue84), (int)(0), (java.lang.Object)(recoveredValue83), (int)(0), (int)(32));
               int[] recoveredValue85 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_uFE3B_;
               int[] recoveredValue86 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u222E_;
               com.spire.presentation.packages.sprpuz.spr_u253B__u25A0_((int[])(recoveredValue4), (int)(32), (int)(15), (int[])(recoveredValue83), (int[])(recoveredValue85), (int[])(recoveredValue86));
               com.spire.presentation.packages.sprpuz.spr_u2557__u25A1_((char[])(arg3), (char[])(arg4), (int)(arg5), (int)(arg6), (int[])(recoveredValue78), (int[])(recoveredValue1), (int[])(recoveredValue83), (int[])(recoveredValue4), (com.spire.presentation.packages.sprtuz)(arg7));
               int recoveredValue87 = recoveredValue78[256];
               int recoveredValue88 = recoveredValue1[256];
               ((com.spire.presentation.packages.sprtuz)(arg7)).spr_u2544__u25A0_((int)(recoveredValue87), (int)(recoveredValue88));
               return;
            }
         } else {
            ((com.spire.presentation.packages.sprtuz)(arg7)).spr_u2544__u25A0_((int)(1), (int)(2));
            com.spire.presentation.packages.sprvyz recoveredValue89 = com.spire.presentation.packages.sprvyz.spr_u201D_;
            if (((java.lang.Object)(arg1)) != ((java.lang.Object)(recoveredValue89))) {
               com.spire.presentation.packages.sprpuz.spr_u2523__u25A0_((char[])(arg3), (char[])(arg4), (int)(arg5), (int)(arg6), (int[])(recoveredValue7), (int[])(recoveredValue10));
               com.spire.presentation.packages.sprpuz.spr_uFEFF__u2014__u25A1_((com.spire.presentation.packages.sprlsz)(arg0), (int[])(recoveredValue7));
               com.spire.presentation.packages.sprubaa.spr_u2242__u25A1_((com.spire.presentation.packages.sprlsz)(arg0), (int[])(recoveredValue7), (int)(15), (int[])(recoveredValue1));
               com.spire.presentation.packages.sprpuz.spr_uFEFF__u2014__u25A1_((com.spire.presentation.packages.sprlsz)(arg0), (int[])(recoveredValue10));
               com.spire.presentation.packages.sprubaa.spr_u2242__u25A1_((com.spire.presentation.packages.sprlsz)(arg0), (int[])(recoveredValue10), (int)(15), (int[])(recoveredValue4));
               com.spire.presentation.packages.sprpuz.spr_u222D__u25A1_((int[])(recoveredValue4));
               com.spire.presentation.packages.sprpuz.spr_u232B__u25A1_((com.spire.presentation.packages.sprlsz)(arg0), (int[])(recoveredValue1), (int[])(recoveredValue4), (com.spire.presentation.packages.sprtuz)(arg7));
               int[] recoveredValue90 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u2327_;
               int[] recoveredValue91 = recoveredValue90;
               int[] recoveredValue92 = com.spire.presentation.packages.sprlsz.spr_u00A7_;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue92), (int)(0), (java.lang.Object)(recoveredValue91), (int)(0), (int)(288));
               int[] recoveredValue93 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_uFE3B_;
               int[] recoveredValue94 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u222E_;
               com.spire.presentation.packages.sprpuz.spr_u253B__u25A0_((int[])(recoveredValue1), (int)(288), (int)(15), (int[])(recoveredValue91), (int[])(recoveredValue93), (int[])(recoveredValue94));
               int[] recoveredValue95 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u2122_;
               int[] recoveredValue96 = recoveredValue95;
               int[] recoveredValue97 = com.spire.presentation.packages.sprlsz.spr_u00A7_;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue97), (int)(0), (java.lang.Object)(recoveredValue96), (int)(0), (int)(32));
               int[] recoveredValue98 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_uFE3B_;
               int[] recoveredValue99 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u222E_;
               com.spire.presentation.packages.sprpuz.spr_u253B__u25A0_((int[])(recoveredValue4), (int)(32), (int)(15), (int[])(recoveredValue96), (int[])(recoveredValue98), (int[])(recoveredValue99));
               com.spire.presentation.packages.sprpuz.spr_u2557__u25A1_((char[])(arg3), (char[])(arg4), (int)(arg5), (int)(arg6), (int[])(recoveredValue91), (int[])(recoveredValue1), (int[])(recoveredValue96), (int[])(recoveredValue4), (com.spire.presentation.packages.sprtuz)(arg7));
               int recoveredValue100 = recoveredValue91[256];
               int recoveredValue101 = recoveredValue1[256];
               ((com.spire.presentation.packages.sprtuz)(arg7)).spr_u2544__u25A0_((int)(recoveredValue100), (int)(recoveredValue101));
               return;
            } else {
               com.spire.presentation.packages.sprpuz.spr_u21A0__u25A1_((int[])(recoveredValue1), (int[])(recoveredValue4));
               int[] recoveredValue102 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u2327_;
               int[] recoveredValue103 = recoveredValue102;
               int[] recoveredValue104 = com.spire.presentation.packages.sprlsz.spr_u00A7_;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue104), (int)(0), (java.lang.Object)(recoveredValue103), (int)(0), (int)(288));
               int[] recoveredValue105 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_uFE3B_;
               int[] recoveredValue106 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u222E_;
               com.spire.presentation.packages.sprpuz.spr_u253B__u25A0_((int[])(recoveredValue1), (int)(288), (int)(15), (int[])(recoveredValue103), (int[])(recoveredValue105), (int[])(recoveredValue106));
               int[] recoveredValue107 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u2122_;
               int[] recoveredValue108 = recoveredValue107;
               int[] recoveredValue109 = com.spire.presentation.packages.sprlsz.spr_u00A7_;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue109), (int)(0), (java.lang.Object)(recoveredValue108), (int)(0), (int)(32));
               int[] recoveredValue110 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_uFE3B_;
               int[] recoveredValue111 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u222E_;
               com.spire.presentation.packages.sprpuz.spr_u253B__u25A0_((int[])(recoveredValue4), (int)(32), (int)(15), (int[])(recoveredValue108), (int[])(recoveredValue110), (int[])(recoveredValue111));
               com.spire.presentation.packages.sprpuz.spr_u2557__u25A1_((char[])(arg3), (char[])(arg4), (int)(arg5), (int)(arg6), (int[])(recoveredValue103), (int[])(recoveredValue1), (int[])(recoveredValue108), (int[])(recoveredValue4), (com.spire.presentation.packages.sprtuz)(arg7));
               int recoveredValue112 = recoveredValue103[256];
               int recoveredValue113 = recoveredValue1[256];
               ((com.spire.presentation.packages.sprtuz)(arg7)).spr_u2544__u25A0_((int)(recoveredValue112), (int)(recoveredValue113));
               return;
            }
         }
      }
   }

   private static void spr_u253B__u25A0_(int[] arg0, int arg1, int arg2, int[] arg3, int[] arg4, int[] arg5) {
      int[] recoveredValue0 = com.spire.presentation.packages.sprlsz.spr_u00A7_;
      int recoveredValue1 = (arg2 + 1);
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue0), (int)(0), (java.lang.Object)(arg4), (int)(0), (int)(recoveredValue1));
      int[] recoveredValue2 = com.spire.presentation.packages.sprlsz.spr_u00A7_;
      int recoveredValue3 = (arg2 + 1);
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue2), (int)(0), (java.lang.Object)(arg5), (int)(0), (int)(recoveredValue3));
      int recoveredValue4 = 0;
      int recoveredValue5 = (int)(recoveredValue4);
      int recoveredValue6 = (int)(0);
      looprecoveredValue7: while (true) {
         if (recoveredValue6 >= arg1) {
            int recoveredValue8 = 0;
            arg4[0] = 0;
            int recoveredValue9 = 1;
            int recoveredValue10 = (int)(recoveredValue8);
            int recoveredValue11 = (int)(recoveredValue9);
            int recoveredValue12 = (int)(1);
            looprecoveredValue13: while (true) {
               if (recoveredValue12 > arg2) {
                  int recoveredValue14 = 0;
                  int recoveredValue15 = (int)(recoveredValue14);
                  int recoveredValue16 = (int)(0);
                  looprecoveredValue17: while (true) {
                     if (recoveredValue16 >= arg1) {
                        return;
                     } else {
                        int recoveredValue18 = arg0[recoveredValue15];
                        int recoveredValue19 = recoveredValue18;
                        if (recoveredValue18 == 0) {
                           int recoveredValue20 = recoveredValue15 + (1);
                           int recoveredValue21 = (int)(recoveredValue20);
                           int recoveredValue22 = (int)(recoveredValue20);
                           recoveredValue15 = recoveredValue21;
                           recoveredValue16 = recoveredValue22;
                           continue looprecoveredValue17;
                        } else {
                           int recoveredValue23 = arg5[recoveredValue19];
                           int recoveredValue24 = com.spire.presentation.packages.sprpuz.spr_u2544__u25A1_((int)(recoveredValue23), (int)(recoveredValue19));
                           arg3[recoveredValue15] = recoveredValue24;
                           int recoveredValue25 = arg5[recoveredValue19];
                           int recoveredValue26 = (recoveredValue25 + 1);
                           arg5[recoveredValue19] = recoveredValue26;
                           int recoveredValue27 = recoveredValue15 + (1);
                           int recoveredValue28 = (int)(recoveredValue27);
                           int recoveredValue29 = (int)(recoveredValue27);
                           recoveredValue15 = recoveredValue28;
                           recoveredValue16 = recoveredValue29;
                           continue looprecoveredValue17;
                        }
                     }
                  }
               } else {
                  int recoveredValue30 = (recoveredValue11 - 1);
                  int recoveredValue31 = arg4[recoveredValue30];
                  int recoveredValue32 = (recoveredValue10 + recoveredValue31);
                  int recoveredValue33 = (recoveredValue32 << 1);
                  int recoveredValue34 = recoveredValue33;
                  int recoveredValue35 = recoveredValue11 + (1);
                  arg5[recoveredValue11] = recoveredValue34;
                  int recoveredValue36 = (int)(recoveredValue34);
                  int recoveredValue37 = (int)(recoveredValue35);
                  int recoveredValue38 = (int)(recoveredValue35);
                  recoveredValue10 = recoveredValue36;
                  recoveredValue11 = recoveredValue37;
                  recoveredValue12 = recoveredValue38;
                  continue looprecoveredValue13;
               }
            }
         } else {
            int recoveredValue39 = arg0[recoveredValue5];
            int recoveredValue40 = arg4[recoveredValue39];
            int recoveredValue41 = (recoveredValue40 + 1);
            int recoveredValue42 = recoveredValue5 + (1);
            arg4[recoveredValue39] = recoveredValue41;
            int recoveredValue43 = (int)(recoveredValue42);
            int recoveredValue44 = (int)(recoveredValue42);
            recoveredValue5 = recoveredValue43;
            recoveredValue6 = recoveredValue44;
            continue looprecoveredValue7;
         }
      }
   }

   private static void spr_u2557__u25A1_(char[] arg0, char[] arg1, int arg2, int arg3, int[] arg4, int[] arg5, int[] arg6, int[] arg7, com.spire.presentation.packages.sprtuz arg8) {
      int[] recoveredValue0 = com.spire.presentation.packages.sprsuz.spr_u203C_;
      int[] recoveredValue1 = recoveredValue0;
      int[] recoveredValue2 = com.spire.presentation.packages.sprsuz.spr_u201D_;
      int[] recoveredValue3 = recoveredValue2;
      int[] recoveredValue4 = com.spire.presentation.packages.sprsuz.spr_u2018_;
      int[] recoveredValue5 = recoveredValue4;
      int[] recoveredValue6 = com.spire.presentation.packages.sprsuz.spr_u2020_;
      int[] recoveredValue7 = recoveredValue6;
      int[] recoveredValue8 = com.spire.presentation.packages.sprsuz.spr_u2031_;
      int[] recoveredValue9 = recoveredValue8;
      int recoveredValue10 = arg2;
      int recoveredValue11 = (int)(recoveredValue10);
      int recoveredValue12 = (int)(arg2);
      looprecoveredValue13: while (true) {
         if (recoveredValue12 >= arg3) {
            return;
         } else {
            char recoveredValue14 = arg1[recoveredValue11];
            char recoveredValue15 = recoveredValue14;
            char recoveredValue16 = arg0[recoveredValue11];
            char recoveredValue17 = recoveredValue16;
            if (recoveredValue15 != 0) {
               int recoveredValue18 = recoveredValue7[recoveredValue17];
               int recoveredValue19 = recoveredValue18;
               int recoveredValue20 = recoveredValue9[recoveredValue15];
               int recoveredValue21 = recoveredValue20;
               int recoveredValue22 = arg4[recoveredValue19];
               int recoveredValue23 = arg5[recoveredValue19];
               ((com.spire.presentation.packages.sprtuz)(arg8)).spr_u2544__u25A0_((int)(recoveredValue22), (int)(recoveredValue23));
               int recoveredValue24 = recoveredValue5[recoveredValue17];
               int recoveredValue25 = recoveredValue3[recoveredValue17];
               ((com.spire.presentation.packages.sprtuz)(arg8)).spr_u2544__u25A0_((int)(recoveredValue24), (int)(recoveredValue25));
               int recoveredValue26 = arg6[recoveredValue21];
               int recoveredValue27 = arg7[recoveredValue21];
               ((com.spire.presentation.packages.sprtuz)(arg8)).spr_u2544__u25A0_((int)(recoveredValue26), (int)(recoveredValue27));
               int recoveredValue28 = com.spire.presentation.packages.sprsuz.spr_u2109__u25A0_((int)(recoveredValue15));
               if (recoveredValue15 >= 4097) {
                  if (recoveredValue15 >= 16385) {
                     ((com.spire.presentation.packages.sprtuz)(arg8)).spr_u2544__u25A0_((int)(recoveredValue28), (int)(13));
                     int recoveredValue29 = recoveredValue11 + (1);
                     int recoveredValue30 = (int)(recoveredValue29);
                     int recoveredValue31 = (int)(recoveredValue29);
                     recoveredValue11 = recoveredValue30;
                     recoveredValue12 = recoveredValue31;
                     continue looprecoveredValue13;
                  } else {
                     if (recoveredValue15 >= 8193) {
                        ((com.spire.presentation.packages.sprtuz)(arg8)).spr_u2544__u25A0_((int)(recoveredValue28), (int)(12));
                        int recoveredValue32 = recoveredValue11 + (1);
                        int recoveredValue33 = (int)(recoveredValue32);
                        int recoveredValue34 = (int)(recoveredValue32);
                        recoveredValue11 = recoveredValue33;
                        recoveredValue12 = recoveredValue34;
                        continue looprecoveredValue13;
                     } else {
                        ((com.spire.presentation.packages.sprtuz)(arg8)).spr_u2544__u25A0_((int)(recoveredValue28), (int)(11));
                        int recoveredValue35 = recoveredValue11 + (1);
                        int recoveredValue36 = (int)(recoveredValue35);
                        int recoveredValue37 = (int)(recoveredValue35);
                        recoveredValue11 = recoveredValue36;
                        recoveredValue12 = recoveredValue37;
                        continue looprecoveredValue13;
                     }
                  }
               } else {
                  int recoveredValue38 = recoveredValue1[recoveredValue15];
                  ((com.spire.presentation.packages.sprtuz)(arg8)).spr_u2544__u25A0_((int)(recoveredValue28), (int)(recoveredValue38));
                  int recoveredValue39 = recoveredValue11 + (1);
                  int recoveredValue40 = (int)(recoveredValue39);
                  int recoveredValue41 = (int)(recoveredValue39);
                  recoveredValue11 = recoveredValue40;
                  recoveredValue12 = recoveredValue41;
                  continue looprecoveredValue13;
               }
            } else {
               int recoveredValue42 = arg4[recoveredValue17];
               int recoveredValue43 = arg5[recoveredValue17];
               ((com.spire.presentation.packages.sprtuz)(arg8)).spr_u2544__u25A0_((int)(recoveredValue42), (int)(recoveredValue43));
               int recoveredValue44 = recoveredValue11 + (1);
               int recoveredValue45 = (int)(recoveredValue44);
               int recoveredValue46 = (int)(recoveredValue44);
               recoveredValue11 = recoveredValue45;
               recoveredValue12 = recoveredValue46;
               continue looprecoveredValue13;
            }
         }
      }
   }

   private static void spr_u232B__u25A1_(com.spire.presentation.packages.sprlsz arg0, int[] arg1, int[] arg2, com.spire.presentation.packages.sprtuz arg3) {
      int recoveredValue0 = 0;
      int recoveredValue1 = 2147483647;
      int recoveredValue2 = 0;
      int recoveredValue3 = (int)(recoveredValue0);
      int recoveredValue4 = (int)(recoveredValue1);
      int recoveredValue5 = (int)(recoveredValue2);
      int recoveredValue6 = (int)(0);
      looprecoveredValue7: while (true) {
         if (recoveredValue6 >= 8) {
            int recoveredValue8 = (recoveredValue3 & 1);
            if (recoveredValue8 == 0) {
               int recoveredValue9 = (recoveredValue3 & 2);
               if (recoveredValue9 == 0) {
                  int recoveredValue10 = (recoveredValue3 & 4);
                  if (recoveredValue10 == 0) {
                     com.spire.presentation.packages.sprpuz.spr_u2328__u25A1_((com.spire.presentation.packages.sprlsz)(arg0), (int[])(arg1), (int[])(arg2), (boolean)(((0 & 1) != 0)), (boolean)(((0 & 1) != 0)), (boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprtuz)(arg3));
                     return;
                  } else {
                     com.spire.presentation.packages.sprpuz.spr_u2328__u25A1_((com.spire.presentation.packages.sprlsz)(arg0), (int[])(arg1), (int[])(arg2), (boolean)(((0 & 1) != 0)), (boolean)(((0 & 1) != 0)), (boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprtuz)(arg3));
                     return;
                  }
               } else {
                  int recoveredValue11 = (recoveredValue3 & 4);
                  if (recoveredValue11 == 0) {
                     com.spire.presentation.packages.sprpuz.spr_u2328__u25A1_((com.spire.presentation.packages.sprlsz)(arg0), (int[])(arg1), (int[])(arg2), (boolean)(((0 & 1) != 0)), (boolean)(((1 & 1) != 0)), (boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprtuz)(arg3));
                     return;
                  } else {
                     com.spire.presentation.packages.sprpuz.spr_u2328__u25A1_((com.spire.presentation.packages.sprlsz)(arg0), (int[])(arg1), (int[])(arg2), (boolean)(((0 & 1) != 0)), (boolean)(((1 & 1) != 0)), (boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprtuz)(arg3));
                     return;
                  }
               }
            } else {
               int recoveredValue12 = (recoveredValue3 & 2);
               if (recoveredValue12 == 0) {
                  int recoveredValue13 = (recoveredValue3 & 4);
                  if (recoveredValue13 == 0) {
                     com.spire.presentation.packages.sprpuz.spr_u2328__u25A1_((com.spire.presentation.packages.sprlsz)(arg0), (int[])(arg1), (int[])(arg2), (boolean)(((1 & 1) != 0)), (boolean)(((0 & 1) != 0)), (boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprtuz)(arg3));
                     return;
                  } else {
                     com.spire.presentation.packages.sprpuz.spr_u2328__u25A1_((com.spire.presentation.packages.sprlsz)(arg0), (int[])(arg1), (int[])(arg2), (boolean)(((1 & 1) != 0)), (boolean)(((0 & 1) != 0)), (boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprtuz)(arg3));
                     return;
                  }
               } else {
                  int recoveredValue14 = (recoveredValue3 & 4);
                  if (recoveredValue14 == 0) {
                     com.spire.presentation.packages.sprpuz.spr_u2328__u25A1_((com.spire.presentation.packages.sprlsz)(arg0), (int[])(arg1), (int[])(arg2), (boolean)(((1 & 1) != 0)), (boolean)(((1 & 1) != 0)), (boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprtuz)(arg3));
                     return;
                  } else {
                     com.spire.presentation.packages.sprpuz.spr_u2328__u25A1_((com.spire.presentation.packages.sprlsz)(arg0), (int[])(arg1), (int[])(arg2), (boolean)(((1 & 1) != 0)), (boolean)(((1 & 1) != 0)), (boolean)(((1 & 1) != 0)), (com.spire.presentation.packages.sprtuz)(arg3));
                     return;
                  }
               }
            }
         } else {
            int recoveredValue15 = (recoveredValue5 & 1);
            if (recoveredValue15 == 0) {
               int recoveredValue16 = (recoveredValue5 & 2);
               if (recoveredValue16 == 0) {
                  int recoveredValue17 = (recoveredValue5 & 4);
                  if (recoveredValue17 == 0) {
                     int recoveredValue18 = com.spire.presentation.packages.sprpuz.spr_u2582__u25A0_((com.spire.presentation.packages.sprlsz)(arg0), (int[])(arg1), (int[])(arg2), (boolean)(((0 & 1) != 0)), (boolean)(((0 & 1) != 0)), (boolean)(((0 & 1) != 0)));
                     int recoveredValue19 = recoveredValue18;
                     if (recoveredValue18 >= recoveredValue4) {
                        int recoveredValue20 = recoveredValue5 + (1);
                        int recoveredValue21 = (int)(recoveredValue3);
                        int recoveredValue22 = (int)(recoveredValue4);
                        int recoveredValue23 = (int)(recoveredValue20);
                        int recoveredValue24 = (int)(recoveredValue20);
                        recoveredValue3 = recoveredValue21;
                        recoveredValue4 = recoveredValue22;
                        recoveredValue5 = recoveredValue23;
                        recoveredValue6 = recoveredValue24;
                        continue looprecoveredValue7;
                     } else {
                        int recoveredValue25 = recoveredValue19;
                        int recoveredValue26 = recoveredValue5;
                        int recoveredValue27 = recoveredValue5 + (1);
                        int recoveredValue28 = (int)(recoveredValue26);
                        int recoveredValue29 = (int)(recoveredValue25);
                        int recoveredValue30 = (int)(recoveredValue27);
                        int recoveredValue31 = (int)(recoveredValue27);
                        recoveredValue3 = recoveredValue28;
                        recoveredValue4 = recoveredValue29;
                        recoveredValue5 = recoveredValue30;
                        recoveredValue6 = recoveredValue31;
                        continue looprecoveredValue7;
                     }
                  } else {
                     int recoveredValue32 = com.spire.presentation.packages.sprpuz.spr_u2582__u25A0_((com.spire.presentation.packages.sprlsz)(arg0), (int[])(arg1), (int[])(arg2), (boolean)(((0 & 1) != 0)), (boolean)(((0 & 1) != 0)), (boolean)(((1 & 1) != 0)));
                     int recoveredValue33 = recoveredValue32;
                     if (recoveredValue32 >= recoveredValue4) {
                        int recoveredValue34 = recoveredValue5 + (1);
                        int recoveredValue35 = (int)(recoveredValue3);
                        int recoveredValue36 = (int)(recoveredValue4);
                        int recoveredValue37 = (int)(recoveredValue34);
                        int recoveredValue38 = (int)(recoveredValue34);
                        recoveredValue3 = recoveredValue35;
                        recoveredValue4 = recoveredValue36;
                        recoveredValue5 = recoveredValue37;
                        recoveredValue6 = recoveredValue38;
                        continue looprecoveredValue7;
                     } else {
                        int recoveredValue39 = recoveredValue33;
                        int recoveredValue40 = recoveredValue5;
                        int recoveredValue41 = recoveredValue5 + (1);
                        int recoveredValue42 = (int)(recoveredValue40);
                        int recoveredValue43 = (int)(recoveredValue39);
                        int recoveredValue44 = (int)(recoveredValue41);
                        int recoveredValue45 = (int)(recoveredValue41);
                        recoveredValue3 = recoveredValue42;
                        recoveredValue4 = recoveredValue43;
                        recoveredValue5 = recoveredValue44;
                        recoveredValue6 = recoveredValue45;
                        continue looprecoveredValue7;
                     }
                  }
               } else {
                  int recoveredValue46 = (recoveredValue5 & 4);
                  if (recoveredValue46 == 0) {
                     int recoveredValue47 = com.spire.presentation.packages.sprpuz.spr_u2582__u25A0_((com.spire.presentation.packages.sprlsz)(arg0), (int[])(arg1), (int[])(arg2), (boolean)(((0 & 1) != 0)), (boolean)(((1 & 1) != 0)), (boolean)(((0 & 1) != 0)));
                     int recoveredValue48 = recoveredValue47;
                     if (recoveredValue47 >= recoveredValue4) {
                        int recoveredValue49 = recoveredValue5 + (1);
                        int recoveredValue50 = (int)(recoveredValue3);
                        int recoveredValue51 = (int)(recoveredValue4);
                        int recoveredValue52 = (int)(recoveredValue49);
                        int recoveredValue53 = (int)(recoveredValue49);
                        recoveredValue3 = recoveredValue50;
                        recoveredValue4 = recoveredValue51;
                        recoveredValue5 = recoveredValue52;
                        recoveredValue6 = recoveredValue53;
                        continue looprecoveredValue7;
                     } else {
                        int recoveredValue54 = recoveredValue48;
                        int recoveredValue55 = recoveredValue5;
                        int recoveredValue56 = recoveredValue5 + (1);
                        int recoveredValue57 = (int)(recoveredValue55);
                        int recoveredValue58 = (int)(recoveredValue54);
                        int recoveredValue59 = (int)(recoveredValue56);
                        int recoveredValue60 = (int)(recoveredValue56);
                        recoveredValue3 = recoveredValue57;
                        recoveredValue4 = recoveredValue58;
                        recoveredValue5 = recoveredValue59;
                        recoveredValue6 = recoveredValue60;
                        continue looprecoveredValue7;
                     }
                  } else {
                     int recoveredValue61 = com.spire.presentation.packages.sprpuz.spr_u2582__u25A0_((com.spire.presentation.packages.sprlsz)(arg0), (int[])(arg1), (int[])(arg2), (boolean)(((0 & 1) != 0)), (boolean)(((1 & 1) != 0)), (boolean)(((1 & 1) != 0)));
                     int recoveredValue62 = recoveredValue61;
                     if (recoveredValue61 >= recoveredValue4) {
                        int recoveredValue63 = recoveredValue5 + (1);
                        int recoveredValue64 = (int)(recoveredValue3);
                        int recoveredValue65 = (int)(recoveredValue4);
                        int recoveredValue66 = (int)(recoveredValue63);
                        int recoveredValue67 = (int)(recoveredValue63);
                        recoveredValue3 = recoveredValue64;
                        recoveredValue4 = recoveredValue65;
                        recoveredValue5 = recoveredValue66;
                        recoveredValue6 = recoveredValue67;
                        continue looprecoveredValue7;
                     } else {
                        int recoveredValue68 = recoveredValue62;
                        int recoveredValue69 = recoveredValue5;
                        int recoveredValue70 = recoveredValue5 + (1);
                        int recoveredValue71 = (int)(recoveredValue69);
                        int recoveredValue72 = (int)(recoveredValue68);
                        int recoveredValue73 = (int)(recoveredValue70);
                        int recoveredValue74 = (int)(recoveredValue70);
                        recoveredValue3 = recoveredValue71;
                        recoveredValue4 = recoveredValue72;
                        recoveredValue5 = recoveredValue73;
                        recoveredValue6 = recoveredValue74;
                        continue looprecoveredValue7;
                     }
                  }
               }
            } else {
               int recoveredValue75 = (recoveredValue5 & 2);
               if (recoveredValue75 == 0) {
                  int recoveredValue76 = (recoveredValue5 & 4);
                  if (recoveredValue76 == 0) {
                     int recoveredValue77 = com.spire.presentation.packages.sprpuz.spr_u2582__u25A0_((com.spire.presentation.packages.sprlsz)(arg0), (int[])(arg1), (int[])(arg2), (boolean)(((1 & 1) != 0)), (boolean)(((0 & 1) != 0)), (boolean)(((0 & 1) != 0)));
                     int recoveredValue78 = recoveredValue77;
                     if (recoveredValue77 >= recoveredValue4) {
                        int recoveredValue79 = recoveredValue5 + (1);
                        int recoveredValue80 = (int)(recoveredValue3);
                        int recoveredValue81 = (int)(recoveredValue4);
                        int recoveredValue82 = (int)(recoveredValue79);
                        int recoveredValue83 = (int)(recoveredValue79);
                        recoveredValue3 = recoveredValue80;
                        recoveredValue4 = recoveredValue81;
                        recoveredValue5 = recoveredValue82;
                        recoveredValue6 = recoveredValue83;
                        continue looprecoveredValue7;
                     } else {
                        int recoveredValue84 = recoveredValue78;
                        int recoveredValue85 = recoveredValue5;
                        int recoveredValue86 = recoveredValue5 + (1);
                        int recoveredValue87 = (int)(recoveredValue85);
                        int recoveredValue88 = (int)(recoveredValue84);
                        int recoveredValue89 = (int)(recoveredValue86);
                        int recoveredValue90 = (int)(recoveredValue86);
                        recoveredValue3 = recoveredValue87;
                        recoveredValue4 = recoveredValue88;
                        recoveredValue5 = recoveredValue89;
                        recoveredValue6 = recoveredValue90;
                        continue looprecoveredValue7;
                     }
                  } else {
                     int recoveredValue91 = com.spire.presentation.packages.sprpuz.spr_u2582__u25A0_((com.spire.presentation.packages.sprlsz)(arg0), (int[])(arg1), (int[])(arg2), (boolean)(((1 & 1) != 0)), (boolean)(((0 & 1) != 0)), (boolean)(((1 & 1) != 0)));
                     int recoveredValue92 = recoveredValue91;
                     if (recoveredValue91 >= recoveredValue4) {
                        int recoveredValue93 = recoveredValue5 + (1);
                        int recoveredValue94 = (int)(recoveredValue3);
                        int recoveredValue95 = (int)(recoveredValue4);
                        int recoveredValue96 = (int)(recoveredValue93);
                        int recoveredValue97 = (int)(recoveredValue93);
                        recoveredValue3 = recoveredValue94;
                        recoveredValue4 = recoveredValue95;
                        recoveredValue5 = recoveredValue96;
                        recoveredValue6 = recoveredValue97;
                        continue looprecoveredValue7;
                     } else {
                        int recoveredValue98 = recoveredValue92;
                        int recoveredValue99 = recoveredValue5;
                        int recoveredValue100 = recoveredValue5 + (1);
                        int recoveredValue101 = (int)(recoveredValue99);
                        int recoveredValue102 = (int)(recoveredValue98);
                        int recoveredValue103 = (int)(recoveredValue100);
                        int recoveredValue104 = (int)(recoveredValue100);
                        recoveredValue3 = recoveredValue101;
                        recoveredValue4 = recoveredValue102;
                        recoveredValue5 = recoveredValue103;
                        recoveredValue6 = recoveredValue104;
                        continue looprecoveredValue7;
                     }
                  }
               } else {
                  int recoveredValue105 = (recoveredValue5 & 4);
                  if (recoveredValue105 == 0) {
                     int recoveredValue106 = com.spire.presentation.packages.sprpuz.spr_u2582__u25A0_((com.spire.presentation.packages.sprlsz)(arg0), (int[])(arg1), (int[])(arg2), (boolean)(((1 & 1) != 0)), (boolean)(((1 & 1) != 0)), (boolean)(((0 & 1) != 0)));
                     int recoveredValue107 = recoveredValue106;
                     if (recoveredValue106 >= recoveredValue4) {
                        int recoveredValue108 = recoveredValue5 + (1);
                        int recoveredValue109 = (int)(recoveredValue3);
                        int recoveredValue110 = (int)(recoveredValue4);
                        int recoveredValue111 = (int)(recoveredValue108);
                        int recoveredValue112 = (int)(recoveredValue108);
                        recoveredValue3 = recoveredValue109;
                        recoveredValue4 = recoveredValue110;
                        recoveredValue5 = recoveredValue111;
                        recoveredValue6 = recoveredValue112;
                        continue looprecoveredValue7;
                     } else {
                        int recoveredValue113 = recoveredValue107;
                        int recoveredValue114 = recoveredValue5;
                        int recoveredValue115 = recoveredValue5 + (1);
                        int recoveredValue116 = (int)(recoveredValue114);
                        int recoveredValue117 = (int)(recoveredValue113);
                        int recoveredValue118 = (int)(recoveredValue115);
                        int recoveredValue119 = (int)(recoveredValue115);
                        recoveredValue3 = recoveredValue116;
                        recoveredValue4 = recoveredValue117;
                        recoveredValue5 = recoveredValue118;
                        recoveredValue6 = recoveredValue119;
                        continue looprecoveredValue7;
                     }
                  } else {
                     int recoveredValue120 = com.spire.presentation.packages.sprpuz.spr_u2582__u25A0_((com.spire.presentation.packages.sprlsz)(arg0), (int[])(arg1), (int[])(arg2), (boolean)(((1 & 1) != 0)), (boolean)(((1 & 1) != 0)), (boolean)(((1 & 1) != 0)));
                     int recoveredValue121 = recoveredValue120;
                     if (recoveredValue120 >= recoveredValue4) {
                        int recoveredValue122 = recoveredValue5 + (1);
                        int recoveredValue123 = (int)(recoveredValue3);
                        int recoveredValue124 = (int)(recoveredValue4);
                        int recoveredValue125 = (int)(recoveredValue122);
                        int recoveredValue126 = (int)(recoveredValue122);
                        recoveredValue3 = recoveredValue123;
                        recoveredValue4 = recoveredValue124;
                        recoveredValue5 = recoveredValue125;
                        recoveredValue6 = recoveredValue126;
                        continue looprecoveredValue7;
                     } else {
                        int recoveredValue127 = recoveredValue121;
                        int recoveredValue128 = recoveredValue5;
                        int recoveredValue129 = recoveredValue5 + (1);
                        int recoveredValue130 = (int)(recoveredValue128);
                        int recoveredValue131 = (int)(recoveredValue127);
                        int recoveredValue132 = (int)(recoveredValue129);
                        int recoveredValue133 = (int)(recoveredValue129);
                        recoveredValue3 = recoveredValue130;
                        recoveredValue4 = recoveredValue131;
                        recoveredValue5 = recoveredValue132;
                        recoveredValue6 = recoveredValue133;
                        continue looprecoveredValue7;
                     }
                  }
               }
            }
         }
      }
   }

   private static void spr_u21A0__u25A1_(int[] arg0, int[] arg1) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         if (recoveredValue2 >= 144) {
            int recoveredValue4 = 144;
            int recoveredValue5 = (int)(recoveredValue4);
            int recoveredValue6 = (int)(144);
            looprecoveredValue7: while (true) {
               if (recoveredValue6 >= 256) {
                  int recoveredValue8 = 256;
                  int recoveredValue9 = (int)(recoveredValue8);
                  int recoveredValue10 = (int)(256);
                  looprecoveredValue11: while (true) {
                     if (recoveredValue10 >= 280) {
                        int recoveredValue12 = 280;
                        int recoveredValue13 = (int)(recoveredValue12);
                        int recoveredValue14 = (int)(280);
                        looprecoveredValue15: while (true) {
                           if (recoveredValue14 >= 288) {
                              int recoveredValue16 = 0;
                              int recoveredValue17 = (int)(recoveredValue16);
                              int recoveredValue18 = (int)(0);
                              looprecoveredValue19: while (true) {
                                 if (recoveredValue18 >= 32) {
                                    return;
                                 } else {
                                    int recoveredValue20 = recoveredValue17 + (1);
                                    arg1[recoveredValue17] = 5;
                                    int recoveredValue21 = (int)(recoveredValue20);
                                    int recoveredValue22 = (int)(recoveredValue20);
                                    recoveredValue17 = recoveredValue21;
                                    recoveredValue18 = recoveredValue22;
                                    continue looprecoveredValue19;
                                 }
                              }
                           } else {
                              int recoveredValue23 = recoveredValue13 + (1);
                              arg0[recoveredValue13] = 8;
                              int recoveredValue24 = (int)(recoveredValue23);
                              int recoveredValue25 = (int)(recoveredValue23);
                              recoveredValue13 = recoveredValue24;
                              recoveredValue14 = recoveredValue25;
                              continue looprecoveredValue15;
                           }
                        }
                     } else {
                        int recoveredValue26 = recoveredValue9 + (1);
                        arg0[recoveredValue9] = 7;
                        int recoveredValue27 = (int)(recoveredValue26);
                        int recoveredValue28 = (int)(recoveredValue26);
                        recoveredValue9 = recoveredValue27;
                        recoveredValue10 = recoveredValue28;
                        continue looprecoveredValue11;
                     }
                  }
               } else {
                  int recoveredValue29 = recoveredValue5 + (1);
                  arg0[recoveredValue5] = 9;
                  int recoveredValue30 = (int)(recoveredValue29);
                  int recoveredValue31 = (int)(recoveredValue29);
                  recoveredValue5 = recoveredValue30;
                  recoveredValue6 = recoveredValue31;
                  continue looprecoveredValue7;
               }
            }
         } else {
            int recoveredValue32 = recoveredValue1 + (1);
            arg0[recoveredValue1] = 8;
            int recoveredValue33 = (int)(recoveredValue32);
            int recoveredValue34 = (int)(recoveredValue32);
            recoveredValue1 = recoveredValue33;
            recoveredValue2 = recoveredValue34;
            continue looprecoveredValue3;
         }
      }
   }

   private static void spr_u2523__u25A0_(char[] arg0, char[] arg1, int arg2, int arg3, int[] arg4, int[] arg5) {
      int[] recoveredValue0 = com.spire.presentation.packages.sprsuz.spr_u2020_;
      int[] recoveredValue1 = recoveredValue0;
      int[] recoveredValue2 = com.spire.presentation.packages.sprsuz.spr_u2031_;
      int[] recoveredValue3 = recoveredValue2;
      int recoveredValue4 = arg2;
      int recoveredValue5 = (int)(recoveredValue4);
      int recoveredValue6 = (int)(arg2);
      looprecoveredValue7: while (true) {
         if (recoveredValue6 >= arg3) {
            arg4[256] = 1;
            return;
         } else {
            char recoveredValue8 = arg1[recoveredValue5];
            char recoveredValue9 = recoveredValue8;
            char recoveredValue10 = arg0[recoveredValue5];
            char recoveredValue11 = recoveredValue10;
            if (recoveredValue9 != 0) {
               int recoveredValue12 = recoveredValue1[recoveredValue11];
               int recoveredValue13 = arg4[recoveredValue12];
               int recoveredValue14 = (recoveredValue13 + 1);
               arg4[recoveredValue12] = recoveredValue14;
               int recoveredValue15 = recoveredValue3[recoveredValue9];
               int recoveredValue16 = arg5[recoveredValue15];
               int recoveredValue17 = (recoveredValue16 + 1);
               arg5[recoveredValue15] = recoveredValue17;
               int recoveredValue18 = recoveredValue5 + (1);
               int recoveredValue19 = (int)(recoveredValue18);
               int recoveredValue20 = (int)(recoveredValue18);
               recoveredValue5 = recoveredValue19;
               recoveredValue6 = recoveredValue20;
               continue looprecoveredValue7;
            } else {
               int recoveredValue21 = arg4[recoveredValue11];
               int recoveredValue22 = (recoveredValue21 + 1);
               arg4[recoveredValue11] = recoveredValue22;
               int recoveredValue23 = recoveredValue5 + (1);
               int recoveredValue24 = (int)(recoveredValue23);
               int recoveredValue25 = (int)(recoveredValue23);
               recoveredValue5 = recoveredValue24;
               recoveredValue6 = recoveredValue25;
               continue looprecoveredValue7;
            }
         }
      }
   }

   private static int spr_u2544__u25A1_(int arg0, int arg1) {
      int[] recoveredValue0 = com.spire.presentation.packages.sprpuz.spr_u203C_;
      int recoveredValue1 = (arg0 & 31);
      int recoveredValue2 = recoveredValue0[recoveredValue1];
      int recoveredValue3 = recoveredValue2;
      int[] recoveredValue4 = com.spire.presentation.packages.sprpuz.spr_u203C_;
      int recoveredValue5 = (arg0 >> 5);
      int recoveredValue6 = (recoveredValue5 & 31);
      int recoveredValue7 = recoveredValue4[recoveredValue6];
      int recoveredValue8 = recoveredValue7;
      int[] recoveredValue9 = com.spire.presentation.packages.sprpuz.spr_u203C_;
      int recoveredValue10 = (arg0 >> 10);
      int recoveredValue11 = (recoveredValue10 & 31);
      int recoveredValue12 = recoveredValue9[recoveredValue11];
      int recoveredValue13 = recoveredValue12;
      int recoveredValue14 = (recoveredValue3 << 10);
      int recoveredValue15 = (recoveredValue8 << 5);
      int recoveredValue16 = (recoveredValue14 | recoveredValue15);
      int recoveredValue17 = (recoveredValue16 | recoveredValue13);
      int recoveredValue18 = recoveredValue17;
      if (arg1 != 15) {
         int recoveredValue19 = (15 - arg1);
         int recoveredValue20 = (recoveredValue18 >> recoveredValue19);
         return (int)(recoveredValue20);
      } else {
         return (int)(recoveredValue18);
      }
   }


   public sprpuz() {
      super();
      return;
   }

   private static void spr_u2328__u25A1_(com.spire.presentation.packages.sprlsz arg0, int[] arg1, int[] arg2, boolean arg3, boolean arg4, boolean arg5, com.spire.presentation.packages.sprtuz arg6) {
      int recoveredValue0 = 29;
      int recoveredValue1 = 29;
      int recoveredValue3 = (int)(recoveredValue0);
      int recoveredValue4 = (int)(recoveredValue0);
      int recoveredValue13;
      loopExitrecoveredValue2: {
looprecoveredValue5: while (true) {
         if (recoveredValue4 <= 0) {
            recoveredValue13 = (int)(recoveredValue3);
            break loopExitrecoveredValue2;
         } else {
            int recoveredValue7 = (256 + recoveredValue3);
            int recoveredValue8 = arg1[recoveredValue7];
            if (recoveredValue8 != 0) {
               recoveredValue13 = (int)(recoveredValue3);
               break loopExitrecoveredValue2;
            } else {
               int recoveredValue10 = recoveredValue3 + (-1);
               int recoveredValue11 = (int)(recoveredValue10);
               int recoveredValue12 = (int)(recoveredValue10);
               recoveredValue3 = recoveredValue11;
               recoveredValue4 = recoveredValue12;
               continue looprecoveredValue5;
            }
         }
      }
      }
      int recoveredValue15 = (int)(recoveredValue1);
      int recoveredValue16 = (int)(recoveredValue1);
      int recoveredValue24;
      loopExitrecoveredValue14: {
looprecoveredValue17: while (true) {
         if (recoveredValue16 <= 0) {
            recoveredValue24 = (int)(recoveredValue15);
            break loopExitrecoveredValue14;
         } else {
            int recoveredValue19 = arg2[recoveredValue15];
            if (recoveredValue19 != 0) {
               recoveredValue24 = (int)(recoveredValue15);
               break loopExitrecoveredValue14;
            } else {
               int recoveredValue21 = recoveredValue15 + (-1);
               int recoveredValue22 = (int)(recoveredValue21);
               int recoveredValue23 = (int)(recoveredValue21);
               recoveredValue15 = recoveredValue22;
               recoveredValue16 = recoveredValue23;
               continue looprecoveredValue17;
            }
         }
      }
      }
      int recoveredValue25 = (recoveredValue13 + 258);
      int recoveredValue26 = (recoveredValue25 + recoveredValue24);
      int recoveredValue27 = recoveredValue26;
      int[] recoveredValue28 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u21A1_;
      int[] recoveredValue29 = recoveredValue28;
      int recoveredValue30 = (257 + recoveredValue13);
      java.lang.System.arraycopy((java.lang.Object)(arg1), (int)(0), (java.lang.Object)(recoveredValue29), (int)(0), (int)(recoveredValue30));
      int recoveredValue31 = (257 + recoveredValue13);
      int recoveredValue32 = (recoveredValue24 + 1);
      java.lang.System.arraycopy((java.lang.Object)(arg2), (int)(0), (java.lang.Object)(recoveredValue29), (int)(recoveredValue31), (int)(recoveredValue32));
      int recoveredValue33 = 0;
      int[] recoveredValue34 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_uFE3C_;
      int[] recoveredValue35 = recoveredValue34;
      int[] recoveredValue36 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u21AE_;
      int[] recoveredValue37 = recoveredValue36;
      int recoveredValue38 = 0;
      int recoveredValue40 = (int)(recoveredValue33);
      int recoveredValue41 = (int)(recoveredValue38);
      int recoveredValue42 = (int)(0);
      int recoveredValue203;
      int recoveredValue204;
      loopExitrecoveredValue39: {
looprecoveredValue43: while (true) {
         if (recoveredValue42 >= recoveredValue27) {
            recoveredValue203 = (int)(recoveredValue40);
recoveredValue204 = (int)(recoveredValue41);
            break loopExitrecoveredValue39;
         } else {
            int recoveredValue45 = 1;
            int recoveredValue46 = recoveredValue29[recoveredValue41];
            int recoveredValue47 = recoveredValue46;
            int recoveredValue102;
            joinrecoveredValue48: {
      if ((arg3 ? 1 : 0) != 0) {
               int recoveredValue49 = (recoveredValue41 + 1);
               int recoveredValue50 = recoveredValue49;
               int recoveredValue52 = (int)(recoveredValue45);
               int recoveredValue53 = (int)(recoveredValue50);
               int recoveredValue54 = (int)(recoveredValue49);
               int recoveredValue64;
               loopExitrecoveredValue51: {
         looprecoveredValue55: while (true) {
                  if (recoveredValue54 >= recoveredValue27) {
                     recoveredValue64 = (int)(recoveredValue52);
                     break loopExitrecoveredValue51;
                  } else {
                     int recoveredValue57 = recoveredValue29[recoveredValue53];
                     if (recoveredValue47 != recoveredValue57) {
                        recoveredValue64 = (int)(recoveredValue52);
                        break loopExitrecoveredValue51;
                     } else {
                        int recoveredValue59 = recoveredValue53 + (1);
                        int recoveredValue60 = recoveredValue52 + (1);
                        int recoveredValue61 = (int)(recoveredValue60);
                        int recoveredValue62 = (int)(recoveredValue59);
                        int recoveredValue63 = (int)(recoveredValue59);
                        recoveredValue52 = recoveredValue61;
                        recoveredValue53 = recoveredValue62;
                        recoveredValue54 = recoveredValue63;
                        continue looprecoveredValue55;
                     }
                  }
               }
               }
               recoveredValue102 = (int)(recoveredValue64);
               break joinrecoveredValue48;
            } else {
               if (recoveredValue47 != 0) {
                  recoveredValue102 = (int)(recoveredValue45);
                  break joinrecoveredValue48;
               } else {
                  if ((arg4 ? 1 : 0) != 0) {
                     int recoveredValue67 = (recoveredValue41 + 1);
                     int recoveredValue68 = recoveredValue67;
                     int recoveredValue70 = (int)(recoveredValue45);
                     int recoveredValue71 = (int)(recoveredValue68);
                     int recoveredValue72 = (int)(recoveredValue67);
                     int recoveredValue82;
                     loopExitrecoveredValue69: {
               looprecoveredValue73: while (true) {
                        if (recoveredValue72 >= recoveredValue27) {
                           recoveredValue82 = (int)(recoveredValue70);
                           break loopExitrecoveredValue69;
                        } else {
                           int recoveredValue75 = recoveredValue29[recoveredValue71];
                           if (recoveredValue47 != recoveredValue75) {
                              recoveredValue82 = (int)(recoveredValue70);
                              break loopExitrecoveredValue69;
                           } else {
                              int recoveredValue77 = recoveredValue71 + (1);
                              int recoveredValue78 = recoveredValue70 + (1);
                              int recoveredValue79 = (int)(recoveredValue78);
                              int recoveredValue80 = (int)(recoveredValue77);
                              int recoveredValue81 = (int)(recoveredValue77);
                              recoveredValue70 = recoveredValue79;
                              recoveredValue71 = recoveredValue80;
                              recoveredValue72 = recoveredValue81;
                              continue looprecoveredValue73;
                           }
                        }
                     }
                     }
                     recoveredValue102 = (int)(recoveredValue82);
                     break joinrecoveredValue48;
                  } else {
                     if ((arg5 ? 1 : 0) == 0) {
                        recoveredValue102 = (int)(recoveredValue45);
                        break joinrecoveredValue48;
                     } else {
                        int recoveredValue85 = (recoveredValue41 + 1);
                        int recoveredValue86 = recoveredValue85;
                        int recoveredValue88 = (int)(recoveredValue45);
                        int recoveredValue89 = (int)(recoveredValue86);
                        int recoveredValue90 = (int)(recoveredValue85);
                        int recoveredValue100;
                        loopExitrecoveredValue87: {
                  looprecoveredValue91: while (true) {
                           if (recoveredValue90 >= recoveredValue27) {
                              recoveredValue100 = (int)(recoveredValue88);
                              break loopExitrecoveredValue87;
                           } else {
                              int recoveredValue93 = recoveredValue29[recoveredValue89];
                              if (recoveredValue47 != recoveredValue93) {
                                 recoveredValue100 = (int)(recoveredValue88);
                                 break loopExitrecoveredValue87;
                              } else {
                                 int recoveredValue95 = recoveredValue89 + (1);
                                 int recoveredValue96 = recoveredValue88 + (1);
                                 int recoveredValue97 = (int)(recoveredValue96);
                                 int recoveredValue98 = (int)(recoveredValue95);
                                 int recoveredValue99 = (int)(recoveredValue95);
                                 recoveredValue88 = recoveredValue97;
                                 recoveredValue89 = recoveredValue98;
                                 recoveredValue90 = recoveredValue99;
                                 continue looprecoveredValue91;
                              }
                           }
                        }
                        }
                        recoveredValue102 = (int)(recoveredValue100);
                        break joinrecoveredValue48;
                     }
                  }
               }
            }
            }
            int recoveredValue103 = (recoveredValue102 - 1);
            int recoveredValue104 = (recoveredValue41 + recoveredValue103);
            int recoveredValue105 = recoveredValue104;
            int recoveredValue156;
            int recoveredValue157;
            joinrecoveredValue106: {
      if (recoveredValue47 != 0) {
               recoveredValue156 = (int)(recoveredValue40);
      recoveredValue157 = (int)(recoveredValue102);
               break joinrecoveredValue106;
            } else {
               if (recoveredValue102 <= 2) {
                  recoveredValue156 = (int)(recoveredValue40);
      recoveredValue157 = (int)(recoveredValue102);
                  break joinrecoveredValue106;
               } else {
                  int recoveredValue132;
                  int recoveredValue133;
                  joinrecoveredValue109: {
            if ((arg5 ? 1 : 0) == 0) {
                     recoveredValue132 = (int)(recoveredValue40);
            recoveredValue133 = (int)(recoveredValue102);
                     break joinrecoveredValue109;
                  } else {
                     int recoveredValue112 = (int)(recoveredValue40);
                     int recoveredValue113 = (int)(recoveredValue102);
                     int recoveredValue114 = (int)(recoveredValue102);
                     int recoveredValue129;
                     int recoveredValue130;
                     loopExitrecoveredValue111: {
               looprecoveredValue115: while (true) {
                        if (recoveredValue114 <= 10) {
                           recoveredValue129 = (int)(recoveredValue112);
               recoveredValue130 = (int)(recoveredValue113);
                           break loopExitrecoveredValue111;
                        } else {
                           int recoveredValue120;
                           joinrecoveredValue117: {
                     if (recoveredValue113 <= 138) {
                              recoveredValue120 = (int)(recoveredValue113);
                              break joinrecoveredValue117;
                           } else {
                              recoveredValue120 = (int)(138);
                              break joinrecoveredValue117;
                           }
                           }
                           int recoveredValue121 = recoveredValue120;
                           int recoveredValue122 = recoveredValue112 + (1);
                           recoveredValue35[recoveredValue112] = 18;
                           int recoveredValue123 = (recoveredValue121 - 11);
                           recoveredValue37[recoveredValue112] = recoveredValue123;
                           int recoveredValue124 = (recoveredValue113 - recoveredValue121);
                           int recoveredValue125 = recoveredValue124;
                           int recoveredValue126 = (int)(recoveredValue122);
                           int recoveredValue127 = (int)(recoveredValue125);
                           int recoveredValue128 = (int)(recoveredValue124);
                           recoveredValue112 = recoveredValue126;
                           recoveredValue113 = recoveredValue127;
                           recoveredValue114 = recoveredValue128;
                           continue looprecoveredValue115;
                        }
                     }
                     }
                     recoveredValue132 = (int)(recoveredValue129);
            recoveredValue133 = (int)(recoveredValue130);
                     break joinrecoveredValue109;
                  }
                  }
                  if ((arg4 ? 1 : 0) == 0) {
                     recoveredValue156 = (int)(recoveredValue132);
      recoveredValue157 = (int)(recoveredValue133);
                     break joinrecoveredValue106;
                  } else {
                     int recoveredValue136 = (int)(recoveredValue132);
                     int recoveredValue137 = (int)(recoveredValue133);
                     int recoveredValue138 = (int)(recoveredValue133);
                     int recoveredValue153;
                     int recoveredValue154;
                     loopExitrecoveredValue135: {
               looprecoveredValue139: while (true) {
                        if (recoveredValue138 <= 2) {
                           recoveredValue153 = (int)(recoveredValue136);
               recoveredValue154 = (int)(recoveredValue137);
                           break loopExitrecoveredValue135;
                        } else {
                           int recoveredValue144;
                           joinrecoveredValue141: {
                     if (recoveredValue137 <= 10) {
                              recoveredValue144 = (int)(recoveredValue137);
                              break joinrecoveredValue141;
                           } else {
                              recoveredValue144 = (int)(10);
                              break joinrecoveredValue141;
                           }
                           }
                           int recoveredValue145 = recoveredValue144;
                           int recoveredValue146 = recoveredValue136 + (1);
                           recoveredValue35[recoveredValue136] = 17;
                           int recoveredValue147 = (recoveredValue145 - 3);
                           recoveredValue37[recoveredValue136] = recoveredValue147;
                           int recoveredValue148 = (recoveredValue137 - recoveredValue145);
                           int recoveredValue149 = recoveredValue148;
                           int recoveredValue150 = (int)(recoveredValue146);
                           int recoveredValue151 = (int)(recoveredValue149);
                           int recoveredValue152 = (int)(recoveredValue148);
                           recoveredValue136 = recoveredValue150;
                           recoveredValue137 = recoveredValue151;
                           recoveredValue138 = recoveredValue152;
                           continue looprecoveredValue139;
                        }
                     }
                     }
                     recoveredValue156 = (int)(recoveredValue153);
      recoveredValue157 = (int)(recoveredValue154);
                     break joinrecoveredValue106;
                  }
               }
            }
            }
            int recoveredValue184;
            int recoveredValue185;
            joinrecoveredValue158: {
      if ((arg3 ? 1 : 0) == 0) {
               recoveredValue184 = (int)(recoveredValue156);
      recoveredValue185 = (int)(recoveredValue157);
               break joinrecoveredValue158;
            } else {
               if (recoveredValue157 <= 3) {
                  recoveredValue184 = (int)(recoveredValue156);
      recoveredValue185 = (int)(recoveredValue157);
                  break joinrecoveredValue158;
               } else {
                  int recoveredValue161 = recoveredValue157 + (-1);
                  int recoveredValue162 = recoveredValue156 + (1);
                  recoveredValue35[recoveredValue156] = recoveredValue47;
                  recoveredValue37[recoveredValue156] = 0;
                  int recoveredValue164 = (int)(recoveredValue162);
                  int recoveredValue165 = (int)(recoveredValue161);
                  int recoveredValue166 = (int)(recoveredValue161);
                  int recoveredValue181;
                  int recoveredValue182;
                  loopExitrecoveredValue163: {
            looprecoveredValue167: while (true) {
                     if (recoveredValue166 <= 2) {
                        recoveredValue181 = (int)(recoveredValue164);
            recoveredValue182 = (int)(recoveredValue165);
                        break loopExitrecoveredValue163;
                     } else {
                        int recoveredValue172;
                        joinrecoveredValue169: {
                  if (recoveredValue165 <= 6) {
                           recoveredValue172 = (int)(recoveredValue165);
                           break joinrecoveredValue169;
                        } else {
                           recoveredValue172 = (int)(6);
                           break joinrecoveredValue169;
                        }
                        }
                        int recoveredValue173 = recoveredValue172;
                        int recoveredValue174 = recoveredValue164 + (1);
                        recoveredValue35[recoveredValue164] = 16;
                        int recoveredValue175 = (recoveredValue173 - 3);
                        recoveredValue37[recoveredValue164] = recoveredValue175;
                        int recoveredValue176 = (recoveredValue165 - recoveredValue173);
                        int recoveredValue177 = recoveredValue176;
                        int recoveredValue178 = (int)(recoveredValue174);
                        int recoveredValue179 = (int)(recoveredValue177);
                        int recoveredValue180 = (int)(recoveredValue176);
                        recoveredValue164 = recoveredValue178;
                        recoveredValue165 = recoveredValue179;
                        recoveredValue166 = recoveredValue180;
                        continue looprecoveredValue167;
                     }
                  }
                  }
                  recoveredValue184 = (int)(recoveredValue181);
      recoveredValue185 = (int)(recoveredValue182);
                  break joinrecoveredValue158;
               }
            }
            }
            int recoveredValue187 = (int)(recoveredValue184);
            int recoveredValue188 = (int)(recoveredValue185);
            int recoveredValue189 = (int)(recoveredValue185);
            int recoveredValue197;
            int recoveredValue198;
            loopExitrecoveredValue186: {
      looprecoveredValue190: while (true) {
               if (recoveredValue189 == 0) {
                  recoveredValue197 = (int)(recoveredValue187);
      recoveredValue198 = (int)(recoveredValue188);
                  break loopExitrecoveredValue186;
               } else {
                  int recoveredValue192 = recoveredValue187 + (1);
                  recoveredValue35[recoveredValue187] = recoveredValue47;
                  int recoveredValue193 = recoveredValue188 + (-1);
                  recoveredValue37[recoveredValue187] = 0;
                  int recoveredValue194 = (int)(recoveredValue192);
                  int recoveredValue195 = (int)(recoveredValue193);
                  int recoveredValue196 = (int)(recoveredValue193);
                  recoveredValue187 = recoveredValue194;
                  recoveredValue188 = recoveredValue195;
                  recoveredValue189 = recoveredValue196;
                  continue looprecoveredValue190;
               }
            }
            }
            int recoveredValue199 = recoveredValue105 + (1);
            int recoveredValue200 = (int)(recoveredValue197);
            int recoveredValue201 = (int)(recoveredValue199);
            int recoveredValue202 = (int)(recoveredValue199);
            recoveredValue40 = recoveredValue200;
            recoveredValue41 = recoveredValue201;
            recoveredValue42 = recoveredValue202;
            continue looprecoveredValue43;
         }
      }
      }
      int[] recoveredValue205 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u2046_;
      int[] recoveredValue206 = recoveredValue205;
      int[] recoveredValue207 = com.spire.presentation.packages.sprlsz.spr_u00A7_;
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue207), (int)(0), (java.lang.Object)(recoveredValue206), (int)(0), (int)(19));
      int recoveredValue208 = 0;
      int recoveredValue209 = (int)(recoveredValue208);
      int recoveredValue210 = (int)(0);
      looprecoveredValue211: while (true) {
         joinrecoveredValue212: {
   if (recoveredValue210 >= recoveredValue203) {
            
            break joinrecoveredValue212;
         } else {
            int recoveredValue214 = recoveredValue35[recoveredValue209];
            int recoveredValue215 = recoveredValue206[recoveredValue214];
            int recoveredValue216 = (recoveredValue215 + 1);
            int recoveredValue217 = recoveredValue209 + (1);
            recoveredValue206[recoveredValue214] = recoveredValue216;
            int recoveredValue218 = (int)(recoveredValue217);
            int recoveredValue219 = (int)(recoveredValue217);
            recoveredValue209 = recoveredValue218;
            recoveredValue210 = recoveredValue219;
            continue looprecoveredValue211;
         }
         }
         int[] recoveredValue220 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u2326_;
         int[] recoveredValue221 = recoveredValue220;
         int[] recoveredValue222 = com.spire.presentation.packages.sprlsz.spr_u00A7_;
         java.lang.System.arraycopy((java.lang.Object)(recoveredValue222), (int)(0), (java.lang.Object)(recoveredValue221), (int)(0), (int)(19));
         com.spire.presentation.packages.sprubaa.spr_u2242__u25A1_((com.spire.presentation.packages.sprlsz)(arg0), (int[])(recoveredValue206), (int)(7), (int[])(recoveredValue221));
         int[] recoveredValue223 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u2026_;
         int[] recoveredValue224 = recoveredValue223;
         int[] recoveredValue225 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_uFE3B_;
         int[] recoveredValue226 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u222E_;
         com.spire.presentation.packages.sprpuz.spr_u253B__u25A0_((int[])(recoveredValue221), (int)(19), (int)(7), (int[])(recoveredValue224), (int[])(recoveredValue225), (int[])(recoveredValue226));
         int[] recoveredValue227 = com.spire.presentation.packages.sprsuz.spr_u2026_;
         int[] recoveredValue228 = recoveredValue227;
         int recoveredValue229 = 15;
         int recoveredValue230 = (int)(recoveredValue229);
         int recoveredValue231 = (int)(15);
         looprecoveredValue232: while (true) {
            joinrecoveredValue233: {
      if (recoveredValue231 <= 0) {
               
               break joinrecoveredValue233;
            } else {
               int recoveredValue235 = (recoveredValue230 + 3);
               int recoveredValue236 = recoveredValue228[recoveredValue235];
               int recoveredValue237 = recoveredValue206[recoveredValue236];
               if (recoveredValue237 != 0) {
                  
                  break joinrecoveredValue233;
               } else {
                  int recoveredValue239 = recoveredValue230 + (-1);
                  int recoveredValue240 = (int)(recoveredValue239);
                  int recoveredValue241 = (int)(recoveredValue239);
                  recoveredValue230 = recoveredValue240;
                  recoveredValue231 = recoveredValue241;
                  continue looprecoveredValue232;
               }
            }
            }
            ((com.spire.presentation.packages.sprtuz)(arg6)).spr_u2544__u25A0_((int)(recoveredValue13), (int)(5));
            ((com.spire.presentation.packages.sprtuz)(arg6)).spr_u2544__u25A0_((int)(recoveredValue24), (int)(5));
            ((com.spire.presentation.packages.sprtuz)(arg6)).spr_u2544__u25A0_((int)(recoveredValue230), (int)(4));
            int recoveredValue242 = 0;
            int recoveredValue243 = (int)(recoveredValue242);
            int recoveredValue244 = (int)(0);
            looprecoveredValue245: while (true) {
               int recoveredValue246 = (recoveredValue230 + 4);
               joinrecoveredValue247: {
         if (recoveredValue244 >= recoveredValue246) {
                  
                  break joinrecoveredValue247;
               } else {
                  int recoveredValue249 = recoveredValue228[recoveredValue243];
                  int recoveredValue250 = recoveredValue243 + (1);
                  int recoveredValue251 = recoveredValue221[recoveredValue249];
                  ((com.spire.presentation.packages.sprtuz)(arg6)).spr_u2544__u25A0_((int)(recoveredValue251), (int)(3));
                  int recoveredValue252 = (int)(recoveredValue250);
                  int recoveredValue253 = (int)(recoveredValue250);
                  recoveredValue243 = recoveredValue252;
                  recoveredValue244 = recoveredValue253;
                  continue looprecoveredValue245;
               }
               }
               int recoveredValue254 = 0;
               int recoveredValue255 = (int)(recoveredValue254);
               int recoveredValue256 = (int)(0);
               looprecoveredValue257: while (true) {
                  joinrecoveredValue258: {
            if (recoveredValue256 >= recoveredValue203) {
                     
                     break joinrecoveredValue258;
                  } else {
                     int recoveredValue260 = recoveredValue35[recoveredValue255];
                     int recoveredValue261 = recoveredValue224[recoveredValue260];
                     int recoveredValue262 = recoveredValue35[recoveredValue255];
                     int recoveredValue263 = recoveredValue221[recoveredValue262];
                     ((com.spire.presentation.packages.sprtuz)(arg6)).spr_u2544__u25A0_((int)(recoveredValue261), (int)(recoveredValue263));
                     int recoveredValue264 = recoveredValue35[recoveredValue255];
                     joinrecoveredValue265: {
               switch ((int)(recoveredValue264)) {
                        case 16: {
                        com.spire.presentation.packages.sprtuz recoveredValue266 = (com.spire.presentation.packages.sprtuz)(arg6);
                        looprecoveredValue267: while (true) {
                           int recoveredValue268 = recoveredValue37[recoveredValue255];
                           ((com.spire.presentation.packages.sprtuz)(recoveredValue266)).spr_u2544__u25A0_((int)(recoveredValue268), (int)(2));
                           
                           break joinrecoveredValue265;
                        }
                        }
                        case 17: {
                        int recoveredValue270 = recoveredValue37[recoveredValue255];
                        ((com.spire.presentation.packages.sprtuz)(arg6)).spr_u2544__u25A0_((int)(recoveredValue270), (int)(3));
                        
                        break joinrecoveredValue265;
                        }
                        case 18: {
                        int recoveredValue272 = recoveredValue37[recoveredValue255];
                        ((com.spire.presentation.packages.sprtuz)(arg6)).spr_u2544__u25A0_((int)(recoveredValue272), (int)(7));
                        
                        break joinrecoveredValue265;
                        }
                        default: {
                        
                        break joinrecoveredValue265;
                        }
                     }
                     }
                     int recoveredValue275 = recoveredValue255 + (1);
                     int recoveredValue276 = (int)(recoveredValue275);
                     int recoveredValue277 = (int)(recoveredValue275);
                     recoveredValue255 = recoveredValue276;
                     recoveredValue256 = recoveredValue277;
                     continue looprecoveredValue257;
                  }
                  }
                  return;
               }
            }
         }
      }
   }

   private static int spr_u2582__u25A0_(com.spire.presentation.packages.sprlsz arg0, int[] arg1, int[] arg2, boolean arg3, boolean arg4, boolean arg5) {
      int recoveredValue0 = 29;
      int recoveredValue1 = 29;
      int recoveredValue3 = (int)(recoveredValue0);
      int recoveredValue4 = (int)(recoveredValue0);
      int recoveredValue13;
      loopExitrecoveredValue2: {
looprecoveredValue5: while (true) {
         if (recoveredValue4 <= 0) {
            recoveredValue13 = (int)(recoveredValue3);
            break loopExitrecoveredValue2;
         } else {
            int recoveredValue7 = (256 + recoveredValue3);
            int recoveredValue8 = arg1[recoveredValue7];
            if (recoveredValue8 != 0) {
               recoveredValue13 = (int)(recoveredValue3);
               break loopExitrecoveredValue2;
            } else {
               int recoveredValue10 = recoveredValue3 + (-1);
               int recoveredValue11 = (int)(recoveredValue10);
               int recoveredValue12 = (int)(recoveredValue10);
               recoveredValue3 = recoveredValue11;
               recoveredValue4 = recoveredValue12;
               continue looprecoveredValue5;
            }
         }
      }
      }
      int recoveredValue15 = (int)(recoveredValue1);
      int recoveredValue16 = (int)(recoveredValue1);
      int recoveredValue24;
      loopExitrecoveredValue14: {
looprecoveredValue17: while (true) {
         if (recoveredValue16 <= 0) {
            recoveredValue24 = (int)(recoveredValue15);
            break loopExitrecoveredValue14;
         } else {
            int recoveredValue19 = arg2[recoveredValue15];
            if (recoveredValue19 != 0) {
               recoveredValue24 = (int)(recoveredValue15);
               break loopExitrecoveredValue14;
            } else {
               int recoveredValue21 = recoveredValue15 + (-1);
               int recoveredValue22 = (int)(recoveredValue21);
               int recoveredValue23 = (int)(recoveredValue21);
               recoveredValue15 = recoveredValue22;
               recoveredValue16 = recoveredValue23;
               continue looprecoveredValue17;
            }
         }
      }
      }
      int recoveredValue25 = (recoveredValue13 + 258);
      int recoveredValue26 = (recoveredValue25 + recoveredValue24);
      int recoveredValue27 = recoveredValue26;
      int[] recoveredValue28 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u21A1_;
      int[] recoveredValue29 = recoveredValue28;
      int recoveredValue30 = (257 + recoveredValue13);
      java.lang.System.arraycopy((java.lang.Object)(arg1), (int)(0), (java.lang.Object)(recoveredValue29), (int)(0), (int)(recoveredValue30));
      int recoveredValue31 = (257 + recoveredValue13);
      int recoveredValue32 = (recoveredValue24 + 1);
      java.lang.System.arraycopy((java.lang.Object)(arg2), (int)(0), (java.lang.Object)(recoveredValue29), (int)(recoveredValue31), (int)(recoveredValue32));
      int[] recoveredValue33 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_uFE3C_;
      int[] recoveredValue34 = recoveredValue33;
      int recoveredValue35 = 0;
      int recoveredValue36 = 0;
      int recoveredValue38 = (int)(recoveredValue35);
      int recoveredValue39 = (int)(recoveredValue36);
      int recoveredValue40 = (int)(0);
      int recoveredValue182;
      int recoveredValue183;
      loopExitrecoveredValue37: {
looprecoveredValue41: while (true) {
         if (recoveredValue40 >= recoveredValue27) {
            recoveredValue182 = (int)(recoveredValue38);
recoveredValue183 = (int)(recoveredValue39);
            break loopExitrecoveredValue37;
         } else {
            int recoveredValue43 = 1;
            int recoveredValue44 = recoveredValue29[recoveredValue39];
            int recoveredValue45 = recoveredValue44;
            int recoveredValue91;
            joinrecoveredValue46: {
      if ((arg3 ? 1 : 0) != 0) {
               int recoveredValue47 = (recoveredValue39 + 1);
               int recoveredValue48 = recoveredValue47;
               int recoveredValue49 = (int)(recoveredValue43);
               int recoveredValue50 = (int)(recoveredValue48);
               int recoveredValue51 = (int)(recoveredValue47);
               looprecoveredValue52: while (true) {
                  if (recoveredValue51 >= recoveredValue27) {
                     recoveredValue91 = (int)(recoveredValue49);
                     break joinrecoveredValue46;
                  } else {
                     int recoveredValue54 = recoveredValue29[recoveredValue50];
                     if (recoveredValue45 != recoveredValue54) {
                        recoveredValue91 = (int)(recoveredValue49);
                        break joinrecoveredValue46;
                     } else {
                        int recoveredValue56 = recoveredValue50 + (1);
                        int recoveredValue57 = recoveredValue49 + (1);
                        int recoveredValue58 = (int)(recoveredValue57);
                        int recoveredValue59 = (int)(recoveredValue56);
                        int recoveredValue60 = (int)(recoveredValue56);
                        recoveredValue49 = recoveredValue58;
                        recoveredValue50 = recoveredValue59;
                        recoveredValue51 = recoveredValue60;
                        continue looprecoveredValue52;
                     }
                  }
               }
            } else {
               if (recoveredValue45 != 0) {
                  recoveredValue91 = (int)(recoveredValue43);
                  break joinrecoveredValue46;
               } else {
                  if ((arg4 ? 1 : 0) != 0) {
                     int recoveredValue62 = (recoveredValue39 + 1);
                     int recoveredValue63 = recoveredValue62;
                     int recoveredValue64 = (int)(recoveredValue43);
                     int recoveredValue65 = (int)(recoveredValue63);
                     int recoveredValue66 = (int)(recoveredValue62);
                     looprecoveredValue67: while (true) {
                        if (recoveredValue66 >= recoveredValue27) {
                           recoveredValue91 = (int)(recoveredValue64);
                           break joinrecoveredValue46;
                        } else {
                           int recoveredValue69 = recoveredValue29[recoveredValue65];
                           if (recoveredValue45 != recoveredValue69) {
                              recoveredValue91 = (int)(recoveredValue64);
                              break joinrecoveredValue46;
                           } else {
                              int recoveredValue71 = recoveredValue65 + (1);
                              int recoveredValue72 = recoveredValue64 + (1);
                              int recoveredValue73 = (int)(recoveredValue72);
                              int recoveredValue74 = (int)(recoveredValue71);
                              int recoveredValue75 = (int)(recoveredValue71);
                              recoveredValue64 = recoveredValue73;
                              recoveredValue65 = recoveredValue74;
                              recoveredValue66 = recoveredValue75;
                              continue looprecoveredValue67;
                           }
                        }
                     }
                  } else {
                     if ((arg5 ? 1 : 0) == 0) {
                        recoveredValue91 = (int)(recoveredValue43);
                        break joinrecoveredValue46;
                     } else {
                        int recoveredValue77 = (recoveredValue39 + 1);
                        int recoveredValue78 = recoveredValue77;
                        int recoveredValue79 = (int)(recoveredValue43);
                        int recoveredValue80 = (int)(recoveredValue78);
                        int recoveredValue81 = (int)(recoveredValue77);
                        looprecoveredValue82: while (true) {
                           if (recoveredValue81 >= recoveredValue27) {
                              recoveredValue91 = (int)(recoveredValue79);
                              break joinrecoveredValue46;
                           } else {
                              int recoveredValue84 = recoveredValue29[recoveredValue80];
                              if (recoveredValue45 != recoveredValue84) {
                                 recoveredValue91 = (int)(recoveredValue79);
                                 break joinrecoveredValue46;
                              } else {
                                 int recoveredValue86 = recoveredValue80 + (1);
                                 int recoveredValue87 = recoveredValue79 + (1);
                                 int recoveredValue88 = (int)(recoveredValue87);
                                 int recoveredValue89 = (int)(recoveredValue86);
                                 int recoveredValue90 = (int)(recoveredValue86);
                                 recoveredValue79 = recoveredValue88;
                                 recoveredValue80 = recoveredValue89;
                                 recoveredValue81 = recoveredValue90;
                                 continue looprecoveredValue82;
                              }
                           }
                        }
                     }
                  }
               }
            }
            }
            int recoveredValue92 = (recoveredValue91 - 1);
            int recoveredValue93 = (recoveredValue39 + recoveredValue92);
            int recoveredValue94 = recoveredValue93;
            int recoveredValue141;
            int recoveredValue142;
            joinrecoveredValue95: {
      if (recoveredValue45 != 0) {
               recoveredValue141 = (int)(recoveredValue38);
      recoveredValue142 = (int)(recoveredValue91);
               break joinrecoveredValue95;
            } else {
               if (recoveredValue91 <= 2) {
                  recoveredValue141 = (int)(recoveredValue38);
      recoveredValue142 = (int)(recoveredValue91);
                  break joinrecoveredValue95;
               } else {
                  int recoveredValue119;
                  int recoveredValue120;
                  joinrecoveredValue98: {
            if ((arg5 ? 1 : 0) == 0) {
                     recoveredValue119 = (int)(recoveredValue38);
            recoveredValue120 = (int)(recoveredValue91);
                     break joinrecoveredValue98;
                  } else {
                     int recoveredValue101 = (int)(recoveredValue38);
                     int recoveredValue102 = (int)(recoveredValue91);
                     int recoveredValue103 = (int)(recoveredValue91);
                     int recoveredValue116;
                     int recoveredValue117;
                     loopExitrecoveredValue100: {
               looprecoveredValue104: while (true) {
                        if (recoveredValue103 <= 10) {
                           recoveredValue116 = (int)(recoveredValue101);
               recoveredValue117 = (int)(recoveredValue102);
                           break loopExitrecoveredValue100;
                        } else {
                           int recoveredValue106 = recoveredValue101 + (1);
                           recoveredValue34[recoveredValue101] = 18;
                           int recoveredValue110;
                           joinrecoveredValue107: {
                     if (recoveredValue102 <= 138) {
                              recoveredValue110 = (int)(recoveredValue102);
                              break joinrecoveredValue107;
                           } else {
                              recoveredValue110 = (int)(138);
                              break joinrecoveredValue107;
                           }
                           }
                           int recoveredValue111 = (recoveredValue102 - recoveredValue110);
                           int recoveredValue112 = recoveredValue111;
                           int recoveredValue113 = (int)(recoveredValue106);
                           int recoveredValue114 = (int)(recoveredValue112);
                           int recoveredValue115 = (int)(recoveredValue111);
                           recoveredValue101 = recoveredValue113;
                           recoveredValue102 = recoveredValue114;
                           recoveredValue103 = recoveredValue115;
                           continue looprecoveredValue104;
                        }
                     }
                     }
                     recoveredValue119 = (int)(recoveredValue116);
            recoveredValue120 = (int)(recoveredValue117);
                     break joinrecoveredValue98;
                  }
                  }
                  if ((arg4 ? 1 : 0) == 0) {
                     recoveredValue141 = (int)(recoveredValue119);
      recoveredValue142 = (int)(recoveredValue120);
                     break joinrecoveredValue95;
                  } else {
                     int recoveredValue123 = (int)(recoveredValue119);
                     int recoveredValue124 = (int)(recoveredValue120);
                     int recoveredValue125 = (int)(recoveredValue120);
                     int recoveredValue138;
                     int recoveredValue139;
                     loopExitrecoveredValue122: {
               looprecoveredValue126: while (true) {
                        if (recoveredValue125 <= 2) {
                           recoveredValue138 = (int)(recoveredValue123);
               recoveredValue139 = (int)(recoveredValue124);
                           break loopExitrecoveredValue122;
                        } else {
                           int recoveredValue128 = recoveredValue123 + (1);
                           recoveredValue34[recoveredValue123] = 17;
                           int recoveredValue132;
                           joinrecoveredValue129: {
                     if (recoveredValue124 <= 10) {
                              recoveredValue132 = (int)(recoveredValue124);
                              break joinrecoveredValue129;
                           } else {
                              recoveredValue132 = (int)(10);
                              break joinrecoveredValue129;
                           }
                           }
                           int recoveredValue133 = (recoveredValue124 - recoveredValue132);
                           int recoveredValue134 = recoveredValue133;
                           int recoveredValue135 = (int)(recoveredValue128);
                           int recoveredValue136 = (int)(recoveredValue134);
                           int recoveredValue137 = (int)(recoveredValue133);
                           recoveredValue123 = recoveredValue135;
                           recoveredValue124 = recoveredValue136;
                           recoveredValue125 = recoveredValue137;
                           continue looprecoveredValue126;
                        }
                     }
                     }
                     recoveredValue141 = (int)(recoveredValue138);
      recoveredValue142 = (int)(recoveredValue139);
                     break joinrecoveredValue95;
                  }
               }
            }
            }
            int recoveredValue163;
            int recoveredValue164;
            joinrecoveredValue143: {
      if ((arg3 ? 1 : 0) == 0) {
               recoveredValue163 = (int)(recoveredValue141);
      recoveredValue164 = (int)(recoveredValue142);
               break joinrecoveredValue143;
            } else {
               if (recoveredValue142 <= 3) {
                  recoveredValue163 = (int)(recoveredValue141);
      recoveredValue164 = (int)(recoveredValue142);
                  break joinrecoveredValue143;
               } else {
                  int recoveredValue146 = recoveredValue141 + (1);
                  int recoveredValue147 = recoveredValue142 + (-1);
                  recoveredValue34[recoveredValue141] = recoveredValue45;
                  int recoveredValue148 = (int)(recoveredValue146);
                  int recoveredValue149 = (int)(recoveredValue147);
                  int recoveredValue150 = (int)(recoveredValue147);
                  looprecoveredValue151: while (true) {
                     if (recoveredValue150 <= 2) {
                        recoveredValue163 = (int)(recoveredValue148);
      recoveredValue164 = (int)(recoveredValue149);
                        break joinrecoveredValue143;
                     } else {
                        int recoveredValue153 = recoveredValue148 + (1);
                        recoveredValue34[recoveredValue148] = 16;
                        int recoveredValue157;
                        joinrecoveredValue154: {
                  if (recoveredValue149 <= 6) {
                           recoveredValue157 = (int)(recoveredValue149);
                           break joinrecoveredValue154;
                        } else {
                           recoveredValue157 = (int)(6);
                           break joinrecoveredValue154;
                        }
                        }
                        int recoveredValue158 = (recoveredValue149 - recoveredValue157);
                        int recoveredValue159 = recoveredValue158;
                        int recoveredValue160 = (int)(recoveredValue153);
                        int recoveredValue161 = (int)(recoveredValue159);
                        int recoveredValue162 = (int)(recoveredValue158);
                        recoveredValue148 = recoveredValue160;
                        recoveredValue149 = recoveredValue161;
                        recoveredValue150 = recoveredValue162;
                        continue looprecoveredValue151;
                     }
                  }
               }
            }
            }
            int recoveredValue166 = (int)(recoveredValue163);
            int recoveredValue167 = (int)(recoveredValue164);
            int recoveredValue168 = (int)(recoveredValue164);
            int recoveredValue176;
            int recoveredValue177;
            loopExitrecoveredValue165: {
      looprecoveredValue169: while (true) {
               if (recoveredValue168 == 0) {
                  recoveredValue176 = (int)(recoveredValue166);
      recoveredValue177 = (int)(recoveredValue167);
                  break loopExitrecoveredValue165;
               } else {
                  int recoveredValue171 = recoveredValue166 + (1);
                  int recoveredValue172 = recoveredValue167 + (-1);
                  recoveredValue34[recoveredValue166] = recoveredValue45;
                  int recoveredValue173 = (int)(recoveredValue171);
                  int recoveredValue174 = (int)(recoveredValue172);
                  int recoveredValue175 = (int)(recoveredValue172);
                  recoveredValue166 = recoveredValue173;
                  recoveredValue167 = recoveredValue174;
                  recoveredValue168 = recoveredValue175;
                  continue looprecoveredValue169;
               }
            }
            }
            int recoveredValue178 = recoveredValue94 + (1);
            int recoveredValue179 = (int)(recoveredValue176);
            int recoveredValue180 = (int)(recoveredValue178);
            int recoveredValue181 = (int)(recoveredValue178);
            recoveredValue38 = recoveredValue179;
            recoveredValue39 = recoveredValue180;
            recoveredValue40 = recoveredValue181;
            continue looprecoveredValue41;
         }
      }
      }
      int[] recoveredValue184 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u2046_;
      int[] recoveredValue185 = recoveredValue184;
      int[] recoveredValue186 = com.spire.presentation.packages.sprlsz.spr_u00A7_;
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue186), (int)(0), (java.lang.Object)(recoveredValue185), (int)(0), (int)(19));
      int recoveredValue187 = 0;
      int recoveredValue188 = (int)(recoveredValue187);
      int recoveredValue189 = (int)(0);
      looprecoveredValue190: while (true) {
         joinrecoveredValue191: {
   if (recoveredValue189 >= recoveredValue182) {
            
            break joinrecoveredValue191;
         } else {
            int recoveredValue193 = recoveredValue34[recoveredValue188];
            int recoveredValue194 = recoveredValue185[recoveredValue193];
            int recoveredValue195 = (recoveredValue194 + 1);
            int recoveredValue196 = recoveredValue188 + (1);
            recoveredValue185[recoveredValue193] = recoveredValue195;
            int recoveredValue197 = (int)(recoveredValue196);
            int recoveredValue198 = (int)(recoveredValue196);
            recoveredValue188 = recoveredValue197;
            recoveredValue189 = recoveredValue198;
            continue looprecoveredValue190;
         }
         }
         int[] recoveredValue199 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u2326_;
         int[] recoveredValue200 = recoveredValue199;
         int[] recoveredValue201 = com.spire.presentation.packages.sprlsz.spr_u00A7_;
         java.lang.System.arraycopy((java.lang.Object)(recoveredValue201), (int)(0), (java.lang.Object)(recoveredValue200), (int)(0), (int)(19));
         com.spire.presentation.packages.sprubaa.spr_u2242__u25A1_((com.spire.presentation.packages.sprlsz)(arg0), (int[])(recoveredValue185), (int)(7), (int[])(recoveredValue200));
         int recoveredValue202 = recoveredValue200[16];
         int recoveredValue203 = (recoveredValue202 + 2);
         recoveredValue200[16] = recoveredValue203;
         int recoveredValue204 = recoveredValue200[17];
         int recoveredValue205 = (recoveredValue204 + 3);
         recoveredValue200[17] = recoveredValue205;
         int recoveredValue206 = recoveredValue200[18];
         int recoveredValue207 = (recoveredValue206 + 7);
         recoveredValue200[18] = recoveredValue207;
         int[] recoveredValue208 = com.spire.presentation.packages.sprsuz.spr_u2026_;
         int[] recoveredValue209 = recoveredValue208;
         int recoveredValue210 = 15;
         int recoveredValue211 = (int)(recoveredValue210);
         int recoveredValue212 = (int)(15);
         looprecoveredValue213: while (true) {
            joinrecoveredValue214: {
      if (recoveredValue212 <= 0) {
               
               break joinrecoveredValue214;
            } else {
               int recoveredValue216 = (recoveredValue211 + 3);
               int recoveredValue217 = recoveredValue209[recoveredValue216];
               int recoveredValue218 = recoveredValue185[recoveredValue217];
               if (recoveredValue218 != 0) {
                  
                  break joinrecoveredValue214;
               } else {
                  int recoveredValue220 = recoveredValue211 + (-1);
                  int recoveredValue221 = (int)(recoveredValue220);
                  int recoveredValue222 = (int)(recoveredValue220);
                  recoveredValue211 = recoveredValue221;
                  recoveredValue212 = recoveredValue222;
                  continue looprecoveredValue213;
               }
            }
            }
            int recoveredValue223 = (recoveredValue211 + 4);
            int recoveredValue224 = (recoveredValue223 * 3);
            int recoveredValue225 = (14 + recoveredValue224);
            int recoveredValue226 = recoveredValue225;
            int recoveredValue227 = 0;
            int recoveredValue228 = (int)(recoveredValue226);
            int recoveredValue229 = (int)(recoveredValue227);
            int recoveredValue230 = (int)(0);
            looprecoveredValue231: while (true) {
               joinrecoveredValue232: {
         if (recoveredValue230 >= 19) {
                  
                  break joinrecoveredValue232;
               } else {
                  int recoveredValue234 = recoveredValue200[recoveredValue229];
                  int recoveredValue235 = recoveredValue185[recoveredValue229];
                  int recoveredValue236 = recoveredValue229 + (1);
                  int recoveredValue237 = (recoveredValue234 * recoveredValue235);
                  int recoveredValue238 = (recoveredValue228 + recoveredValue237);
                  int recoveredValue239 = recoveredValue238;
                  int recoveredValue240 = (int)(recoveredValue239);
                  int recoveredValue241 = (int)(recoveredValue236);
                  int recoveredValue242 = (int)(recoveredValue236);
                  recoveredValue228 = recoveredValue240;
                  recoveredValue229 = recoveredValue241;
                  recoveredValue230 = recoveredValue242;
                  continue looprecoveredValue231;
               }
               }
               return (int)(recoveredValue228);
            }
         }
      }
   }
}
