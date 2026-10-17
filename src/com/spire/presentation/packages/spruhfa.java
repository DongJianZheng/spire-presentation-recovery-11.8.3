package com.spire.presentation.packages;

public class spruhfa {
   private static final int spr_u203B_ = 2;
   private static final int spr_u00A7_ = 20995;
   private static final int spr_u2046_ = 13;
   private static final int spr_u2122_ = 6270;
   private static final int spr_u2021_ = 16069;
   private static final int spr_u2022_ = 9633;
   private static final int spr_u00AE_ = 16819;
   private final sprtyo<Integer, sprbcfa> spr_u00A9_;
   private static final int spr_u2019_ = 25172;
   private static final int spr_u00B6_ = 4433;
   private static final int spr_u201C_ = 2446;
   private static final int spr_u2018_ = 7373;
   private static final int spr_u2020_ = 15137;
   private static final int spr_u2026_ = 12299;
   private static final int spr_u203C_ = 1023;
   private static final int spr_u201D_ = 3196;
   private final sprjjfa spr_u2031_;

   public spruhfa(sprjjfa sprjjfa) {
      this.spr_u2031_ = sprjjfa;
      this.spr_u00A9_ = new sprtyo<>();
      sprgffa[] asprgffa;
      int i = (asprgffa = this.spr_u2031_.spr_u2546__u2026__uFEFF__u2014_/* $VF was: spr╆…﻿— */().spr_u2026__u2026__uFEFF__u2014_/* $VF was: spr……﻿— */()).length;

      int j;
      for (int k = j = 0; k < i; k = ++j) {
         sprgffa sprgffa = asprgffa[j];
         this.spr_u00A9_.spr_u257A__u00AC_/* $VF was: spr╺¬ */(sprgffa.spr_u2539__u2018_/* $VF was: spr┹‘ */() & 255, new sprbcfa(null));
         sprhgka sprhgkax;
         sprhgka sprhgkax__local33_18 = sprhgkax = this.spr_u2031_.spr_u224B__u2026__uFEFF__u2014_/* $VF was: spr≋…﻿— */().spr_u2551__u00AC_/* $VF was: spr║¬ */().spr_u222D__u00AC_/* $VF was: spr∭¬ */();

         while (sprhgkax__local33_18.hasNext()) {
            sprkzea sprkzea;
            if ((sprkzea = (sprkzea)sprhgkax__local33_18.next()) == null) {
               sprhgkax__local33_18 = sprhgkax__local33_18;
            } else {
               boolean flag = (sprkzea.spr_u2501__u00B6__uFEFF__u2014_/* $VF was: spr━¶﻿— */() & 255) != (sprgffa.spr_u2512__u2026__uFEFF__u2014_/* $VF was: spr┒…﻿— */() & 255);
               if (!flag) {
                  System.arraycopy(sprkzea.spr_u2031_, 0, this.spr_u00A9_.spr_u2447__u00A9_/* $VF was: spr⑇© */(sprgffa.spr_u2539__u2018_/* $VF was: spr┹‘ */() & 255).spr_u2031_, 0, sprnafa.spr_u2031_);
                  break;
               }

               sprhgkax__local33_18 = sprhgkax__local33_18;
            }
         }
      }
   }

   public byte[] spr_u232E__u00B6__uFEFF__u2014_/* $VF was: spr⌮¶﻿— */(short[] ashort, int i) {
      byte[] aint2 = new byte[sprnafa.spr_u2031_];
      int l9 = 1;
      byte[] abyte = (byte[])aint2;
      int[] aint2__int_array_735_53 = new int[sprnafa.spr_u2031_];
      l9 = 1;
      int[] aint = aint2__int_array_735_53;
      int j = 0;
      int[] aint1 = this.spr_u00A9_.spr_u2447__u00A9_/* $VF was: spr⑇© */(i).spr_u2031_;
      int k = 0;
      int l = 0;

      int i1;
      for (int l8 = i1 = sprnafa.spr_u201C_; l8 > 0; l8 = --i1) {
         if (ashort[j + sprnafa.spr_u201C_ * 1] == 0
            && ashort[j + sprnafa.spr_u201C_ * 2] == 0
            && ashort[j + sprnafa.spr_u201C_ * 3] == 0
            && ashort[j + sprnafa.spr_u201C_ * 4] == 0
            && ashort[j + sprnafa.spr_u201C_ * 5] == 0
            && ashort[j + sprnafa.spr_u201C_ * 6] == 0
            && ashort[j + sprnafa.spr_u201C_ * 7] == 0) {
            int j5 = this.spr_u2555__u00A7__uFEFF__u2014_/* $VF was: spr╕§﻿— */(ashort[j + sprnafa.spr_u201C_ * 0], aint1[k + sprnafa.spr_u201C_ * 0]) << 2;
            aint[l + sprnafa.spr_u201C_ * 0] = j5;
            aint[l + sprnafa.spr_u201C_ * 1] = j5;
            aint[l + sprnafa.spr_u201C_ * 2] = j5;
            aint[l + sprnafa.spr_u201C_ * 3] = j5;
            aint[l + sprnafa.spr_u201C_ * 4] = j5;
            aint[l + sprnafa.spr_u201C_ * 5] = j5;
            aint[l + sprnafa.spr_u201C_ * 6] = j5;
            int j9 = l + sprnafa.spr_u201C_ * 7;
            j++;
            l++;
            aint[j9] = j5;
            k++;
         } else {
            int j1 = this.spr_u2555__u00A7__uFEFF__u2014_/* $VF was: spr╕§﻿— */(ashort[j + sprnafa.spr_u201C_ * 2], aint1[k + sprnafa.spr_u201C_ * 2]);
            int k1 = this.spr_u2555__u00A7__uFEFF__u2014_/* $VF was: spr╕§﻿— */(ashort[j + sprnafa.spr_u201C_ * 6], aint1[k + sprnafa.spr_u201C_ * 6]);
            int l1;
            int i2 = (l1 = (j1 + k1) * 4433) + k1 * -15137;
            int j2 = l1 + j1 * 6270;
            j1 = this.spr_u2555__u00A7__uFEFF__u2014_/* $VF was: spr╕§﻿— */(ashort[j + sprnafa.spr_u201C_ * 0], aint1[k + sprnafa.spr_u201C_ * 0]);
            k1 = this.spr_u2555__u00A7__uFEFF__u2014_/* $VF was: spr╕§﻿— */(ashort[j + sprnafa.spr_u201C_ * 4], aint1[k + sprnafa.spr_u201C_ * 4]);
            int k2 = j1 + k1 << 13;
            int l2 = j1 - k1 << 13;
            int i3 = k2 + j2;
            int j3 = k2 - j2;
            int k3 = l2 + i2;
            int l3 = l2 - i2;
            k2 = this.spr_u2555__u00A7__uFEFF__u2014_/* $VF was: spr╕§﻿— */(ashort[j + sprnafa.spr_u201C_ * 7], aint1[k + sprnafa.spr_u201C_ * 7]);
            l2 = this.spr_u2555__u00A7__uFEFF__u2014_/* $VF was: spr╕§﻿— */(ashort[j + sprnafa.spr_u201C_ * 5], aint1[k + sprnafa.spr_u201C_ * 5]);
            i2 = this.spr_u2555__u00A7__uFEFF__u2014_/* $VF was: spr╕§﻿— */(ashort[j + sprnafa.spr_u201C_ * 3], aint1[k + sprnafa.spr_u201C_ * 3]);
            j2 = this.spr_u2555__u00A7__uFEFF__u2014_/* $VF was: spr╕§﻿— */(ashort[j + sprnafa.spr_u201C_ * 1], aint1[k + sprnafa.spr_u201C_ * 1]);
            l1 = k2 + j2;
            j1 = l2 + i2;
            k1 = k2 + i2;
            int i4 = l2 + j2;
            int j4 = (k1 + i4) * 9633;
            k2 *= 2446;
            l2 *= 16819;
            i2 *= 25172;
            j2 *= 12299;
            l1 *= -7373;
            j1 *= -20995;
            k1 *= -16069;
            i4 *= -3196;
            k1 += j4;
            i4 += j4;
            k2 += l1 + k1;
            l2 += j1 + i4;
            i2 += j1 + k1;
            j2 += l1 + i4;
            aint[l + sprnafa.spr_u201C_ * 0] = sprogfa.spr_uFEFF__u2014__u00B6__uFEFF__u2014_/* $VF was: spr﻿—¶﻿— */(i3 + j2, 11);
            aint[l + sprnafa.spr_u201C_ * 7] = sprogfa.spr_uFEFF__u2014__u00B6__uFEFF__u2014_/* $VF was: spr﻿—¶﻿— */(i3 - j2, 11);
            aint[l + sprnafa.spr_u201C_ * 1] = sprogfa.spr_uFEFF__u2014__u00B6__uFEFF__u2014_/* $VF was: spr﻿—¶﻿— */(k3 + i2, 11);
            aint[l + sprnafa.spr_u201C_ * 6] = sprogfa.spr_uFEFF__u2014__u00B6__uFEFF__u2014_/* $VF was: spr﻿—¶﻿— */(k3 - i2, 11);
            aint[l + sprnafa.spr_u201C_ * 2] = sprogfa.spr_uFEFF__u2014__u00B6__uFEFF__u2014_/* $VF was: spr﻿—¶﻿— */(l3 + l2, 11);
            aint[l + sprnafa.spr_u201C_ * 5] = sprogfa.spr_uFEFF__u2014__u00B6__uFEFF__u2014_/* $VF was: spr﻿—¶﻿— */(l3 - l2, 11);
            aint[l + sprnafa.spr_u201C_ * 3] = sprogfa.spr_uFEFF__u2014__u00B6__uFEFF__u2014_/* $VF was: spr﻿—¶﻿— */(j3 + k2, 11);
            int k9 = l + sprnafa.spr_u201C_ * 4;
            l9 = sprogfa.spr_uFEFF__u2014__u00B6__uFEFF__u2014_/* $VF was: spr﻿—¶﻿— */(j3 - k2, 11);
            j++;
            l++;
            aint[k9] = l9;
            k++;
         }
      }

      l = 0;
      byte[] abyte1 = spriifa.spr_u2520__u00B6__uFEFF__u2014_/* $VF was: spr┠¶﻿— */().spr_u3004__u2557_/* $VF was: spr〄╗ */();
      int k5 = spriifa.spr_u2520__u00B6__uFEFF__u2014_/* $VF was: spr┠¶﻿— */().spr_u258F__u00B6__uFEFF__u2014_/* $VF was: spr▏¶﻿— */() + 128;

      int l5;
      for (int i9 = l5 = 0; i9 < sprnafa.spr_u201C_; i9 = ++l5) {
         int i6 = l5;
         if (aint[l + 1] == 0 && aint[l + 2] == 0 && aint[l + 3] == 0 && aint[l + 4] == 0 && aint[l + 5] == 0 && aint[l + 6] == 0 && aint[l + 7] == 0) {
            byte b0 = abyte1[k5 + sprogfa.spr_uFEFF__u2014__u00B6__uFEFF__u2014_/* $VF was: spr﻿—¶﻿— */(aint[l + 0], 5) & 1023];
            abyte[i6] = b0;
            abyte[i6 + sprnafa.spr_u201C_] = b0;
            abyte[i6 + sprnafa.spr_u201C_ * 2] = b0;
            abyte[i6 + sprnafa.spr_u201C_ * 3] = b0;
            abyte[i6 + sprnafa.spr_u201C_ * 4] = b0;
            abyte[i6 + sprnafa.spr_u201C_ * 5] = b0;
            abyte[i6 + sprnafa.spr_u201C_ * 6] = b0;
            abyte[i6 + sprnafa.spr_u201C_ * 7] = b0;
            l += sprnafa.spr_u201C_;
         } else {
            int j6 = aint[l + 2];
            int k6 = aint[l + 6];
            int l6;
            int i7 = (l6 = (j6 + k6) * 4433) + k6 * -15137;
            int j7 = l6 + j6 * 6270;
            int k7 = aint[l + 0] + aint[l + 4] << 13;
            int l7 = aint[l + 0] - aint[l + 4] << 13;
            int i8 = k7 + j7;
            int j8 = k7 - j7;
            int k8 = l7 + i7;
            int k4 = l7 - i7;
            k7 = aint[l + 7];
            l7 = aint[l + 5];
            i7 = aint[l + 3];
            j7 = aint[l + 1];
            l6 = k7 + j7;
            j6 = l7 + i7;
            k6 = k7 + i7;
            int l4 = l7 + j7;
            int i5 = (k6 + l4) * 9633;
            k7 *= 2446;
            l7 *= 16819;
            i7 *= 25172;
            j7 *= 12299;
            l6 *= -7373;
            j6 *= -20995;
            k6 *= -16069;
            l4 *= -3196;
            k6 += i5;
            l4 += i5;
            k7 += l6 + k6;
            l7 += j6 + l4;
            i7 += j6 + k6;
            j7 += l6 + l4;
            abyte[i6] = abyte1[k5 + sprogfa.spr_uFEFF__u2014__u00B6__uFEFF__u2014_/* $VF was: spr﻿—¶﻿— */(i8 + j7, 18) & 1023];
            abyte[i6 + sprnafa.spr_u201C_ * 7] = abyte1[k5 + sprogfa.spr_uFEFF__u2014__u00B6__uFEFF__u2014_/* $VF was: spr﻿—¶﻿— */(i8 - j7, 18) & 1023];
            abyte[i6 + sprnafa.spr_u201C_] = abyte1[k5 + sprogfa.spr_uFEFF__u2014__u00B6__uFEFF__u2014_/* $VF was: spr﻿—¶﻿— */(k8 + i7, 18) & 1023];
            abyte[i6 + sprnafa.spr_u201C_ * 6] = abyte1[k5 + sprogfa.spr_uFEFF__u2014__u00B6__uFEFF__u2014_/* $VF was: spr﻿—¶﻿— */(k8 - i7, 18) & 1023];
            abyte[i6 + sprnafa.spr_u201C_ * 2] = abyte1[k5 + sprogfa.spr_uFEFF__u2014__u00B6__uFEFF__u2014_/* $VF was: spr﻿—¶﻿— */(k4 + l7, 18) & 1023];
            abyte[i6 + sprnafa.spr_u201C_ * 5] = abyte1[k5 + sprogfa.spr_uFEFF__u2014__u00B6__uFEFF__u2014_/* $VF was: spr﻿—¶﻿— */(k4 - l7, 18) & 1023];
            abyte[i6 + sprnafa.spr_u201C_ * 3] = abyte1[k5 + sprogfa.spr_uFEFF__u2014__u00B6__uFEFF__u2014_/* $VF was: spr﻿—¶﻿— */(j8 + k7, 18) & 1023];
            abyte[i6 + sprnafa.spr_u201C_ * 4] = abyte1[k5 + sprogfa.spr_uFEFF__u2014__u00B6__uFEFF__u2014_/* $VF was: spr﻿—¶﻿— */(j8 - k7, 18) & 1023];
            l += sprnafa.spr_u201C_;
         }
      }

      return abyte;
   }

   private int spr_u2555__u00A7__uFEFF__u2014_(int arg0, int arg1) {
      return arg0 * arg1;
   }
}
