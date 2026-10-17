package com.spire.presentation.packages;

public class sprzcg {
   public final int[] spr_u2022_;
   public final int[] spr_u00AE_;
   public spreuf spr_u00A9_;
   public final int spr_u2019_;
   public sprdxf spr_u00B6_;
   public final long[] spr_u201C_;
   public final int[] spr_u2018_;
   public sprqwf spr_u2020_;
   public final int[] spr_u2026_;
   public sprjyf spr_u203C_;
   public sprfzf spr_u201D_;
   private short[] spr_u2031_;

   public void spr_u2500__u2328_/* $VF was: spr─⌨ */(int[] aint, int i, int j, int[] aint1, int k, int l, int i1, int j1) {
      if (l != 0) {
         int l1;
         int k1 = l1 = spr_u2505__u2328_/* $VF was: spr┅⌨ */(l);

         byte b0;
         for (byte b1 = b0 = 1; b1 < l1; b1 = b0 <<= 1) {
            int i2 = k1 >> 1;
            int j2 = 0;
            int k2 = 0;

            for (int j4 = j2; j4 < b0; j4 = j2) {
               int l2 = aint1[k + b0 + j2];
               int j3;
               int k3 = (j3 = i + k2 * j) + i2 * j;

               int i3;
               for (int k4 = i3 = 0; k4 < i2; k4 = i3) {
                  int l3 = aint[j3];
                  int i4 = this.spr_uFE3C__u2328_/* $VF was: spr︼⌨ */(aint[k3], l2, i1, j1);
                  aint[j3] = this.spr_u2521__u2247_/* $VF was: spr┡≇ */(l3, i4, i1);
                  int l4 = this.spr_u2507__u2328_/* $VF was: spr┇⌨ */(l3, i4, i1);
                  i3++;
                  aint[k3] = l4;
                  j3 += j;
                  k3 += j;
               }

               j2++;
               k2 += k1;
            }

            k1 = i2;
         }
      }
   }

   public void spr_u2018__u2328_/* $VF was: spr‘⌨ */(sprmdg[] asprmdg, int i, byte[] abyte, int j, int k) {
      int l = spr_u2505__u2328_/* $VF was: spr┅⌨ */(k);

      int i1;
      for (int j1 = i1 = 0; j1 < l; j1 = i1) {
         int k1 = i + i1;
         sprmdg sprmdg = this.spr_u203C_.spr_u2042__u2328_/* $VF was: spr⁂⌨ */(abyte[j + i1]);
         i1++;
         asprmdg[k1] = sprmdg;
      }
   }

   public void spr_u215F__u2247_/* $VF was: spr⅟≇ */(
      int[] aint, int i, int j, int k, int[] aint1, int l, int i1, int j1, int[] aint2, int k1, int l1, int i2, int j2, int[] aint3, int k2
   ) {
      int j4 = spr_u2505__u2328_/* $VF was: spr┅⌨ */(j2);
      int l4 = i1 + 1;
      int l2 = k2;
      int i3;
      int j3;
      int k3 = (j3 = (i3 = k2 + spr_u2505__u2328_/* $VF was: spr┅⌨ */(j2)) + spr_u2505__u2328_/* $VF was: spr┅⌨ */(j2)) + j4 * l4;
      sprnyf[] asprnyf = sprqwf.spr_u2031_;
      int k4 = 0;

      for (int k8 = k4; k8 < l4; k8 = k4) {
         int i5 = asprnyf[k4].spr_u201D_;
         int j5 = this.spr_u2531__u2328_/* $VF was: spr┱⌨ */(i5);
         int k5 = this.spr_u2511__u2328_/* $VF was: spr┑⌨ */(i5, j5);
         int l5 = this.spr_u251B__u2247_/* $VF was: spr┛≇ */(i1, i5, j5, k5);
         this.spr_u2534__u2328_/* $VF was: spr┴⌨ */(aint3, l2, aint3, i3, j2, asprnyf[k4].spr_u2031_, i5, j5);

         int i6;
         for (int l6 = i6 = 0; l6 < j4; l6 = i6) {
            int l8 = k3 + i6;
            int i9 = this.spr_u252E__u2247_/* $VF was: spr┮≇ */(aint2[k1 + i6], i5);
            i6++;
            aint3[l8] = i9;
         }

         this.spr_u2021__u2328_/* $VF was: spr‡⌨ */(aint3, k3, aint3, l2, j2, i5, j5);
         i6 = 0;
         int i4 = l;
         int l3 = j3 + k4;

         for (int i7 = i6; i7 < j4; i7 = i6) {
            int l7 = this.spr_u215E__u2247_/* $VF was: spr⅞≇ */(aint1, i4, i1, i5, j5, k5, l5);
            i6++;
            aint3[l3] = l7;
            i4 += j1;
            l3 += l4;
         }

         this.spr_u2500__u2328_/* $VF was: spr─⌨ */(aint3, j3 + k4, l4, aint3, l2, j2, i5, j5);
         i6 = 0;
         l3 = j3 + k4;

         for (int j7 = i6; j7 < j4; j7 = i6) {
            int i8 = this.spr_uFE3C__u2328_/* $VF was: spr︼⌨ */(this.spr_uFE3C__u2328_/* $VF was: spr︼⌨ */(aint3[k3 + i6], aint3[l3], i5, j5), k5, i5, j5);
            i6++;
            aint3[l3] = i8;
            l3 += l4;
         }

         int j8 = j3 + k4;
         k4++;
         this.spr_u2501__u2328_/* $VF was: spr━⌨ */(aint3, j8, l4, aint3, i3, j2, i5, j5);
      }

      this.spr_u222F__u2328_/* $VF was: spr∯⌨ */(aint3, j3, l4, l4, j4, asprnyf, 1, aint3, k3);
      k4 = 0;
      int j6 = i;
      int k6 = j3;

      for (int k7 = k4; k7 < j4; k7 = k4) {
         k4++;
         this.spr_u2550__u2247_/* $VF was: spr═≇ */(aint, j6, j, aint3, k6, l4, l1, i2);
         j6 += k;
         k6 += l4;
      }
   }

   public void spr_u2021__u2328_/* $VF was: spr‡⌨ */(int[] aint, int i, int[] aint1, int j, int k, int l, int i1) {
      this.spr_u2500__u2328_/* $VF was: spr─⌨ */(aint, i, 1, aint1, j, k, l, i1);
   }

   public int spr_u251C__u2247_/* $VF was: spr├≇ */(byte[] abyte, int i, int[] aint, int j, int k, int l) {
      int i1 = spr_u2505__u2328_/* $VF was: spr┅⌨ */(l);

      int j1;
      for (int l1 = j1 = 0; l1 < i1; l1 = j1) {
         int k1;
         if ((k1 = this.spr_u2527__u2328_/* $VF was: spr┧⌨ */(aint, j + j1)) < -k || k1 > k) {
            return 0;
         }

         int i2 = i + j1;
         byte b0 = (byte)k1;
         j1++;
         abyte[i2] = b0;
      }

      return 1;
   }

   public int spr_u2531__u2328_/* $VF was: spr┱⌨ */(int i) {
      int j = 2 - i;
      j *= 2 - i * j;
      j *= 2 - i * j;
      j *= 2 - i * j;
      j *= 2 - i * j;
      return 2147483647 & -j;
   }

   public void spr_u2539__u2328_/* $VF was: spr┹⌨ */(int[] aint, int i, int j, int k, int l, int i1) {
      int j1;
      int k1 = (j1 = 1 << j) >> 1;
      int i2 = this.spr_u2022_[k];
      int j2 = this.spr_u2022_[k + 1];
      sprnyf[] asprnyf = sprqwf.spr_u2031_;
      int k2 = i;
      int l2;
      int i3;
      int j3;
      int k3;
      int l3;
      int i4 = (l3 = (k3 = (j3 = (i3 = (l2 = i + k1 * j2) + k1 * j2) + j1 * i2) + j1 * i2) + j1) + j1;
      System.arraycopy(aint, i, aint, i3, 2 * j1 * i2);
      int l1 = 0;

      for (int l13 = l1; l13 < i2; l13 = ++l1) {
         int j4 = asprnyf[l1].spr_u201D_;
         int k4 = this.spr_u2531__u2328_/* $VF was: spr┱⌨ */(j4);
         int l4 = this.spr_u2511__u2328_/* $VF was: spr┑⌨ */(j4, k4);
         this.spr_u2534__u2328_/* $VF was: spr┴⌨ */(aint, k3, aint, l3, j, asprnyf[l1].spr_u2031_, j4, k4);
         int i5 = 0;
         int j5 = i3 + l1;

         for (int i9 = i5; i9 < j1; i9 = i5) {
            int i14 = i4 + i5;
            int j14 = aint[j5];
            i5++;
            aint[i14] = j14;
            j5 += i2;
         }

         if (l == 0) {
            this.spr_u2021__u2328_/* $VF was: spr‡⌨ */(aint, i4, aint, k3, j, j4, k4);
         }

         i5 = 0;
         j5 = k2 + l1;

         for (int j9 = i5; j9 < k1; j9 = i5) {
            int k5 = aint[i4 + (i5 << 1) + 0];
            int l5 = aint[i4 + (i5 << 1) + 1];
            int i12 = this.spr_uFE3C__u2328_/* $VF was: spr︼⌨ */(this.spr_uFE3C__u2328_/* $VF was: spr︼⌨ */(k5, l5, j4, k4), l4, j4, k4);
            i5++;
            aint[j5] = i12;
            j5 += j2;
         }

         if (l != 0) {
            this.spr_u2501__u2328_/* $VF was: spr━⌨ */(aint, i3 + l1, i2, aint, l3, j, j4, k4);
         }

         i5 = 0;
         j5 = j3 + l1;

         for (int k9 = i5; k9 < j1; k9 = i5) {
            int j11 = i4 + i5;
            int j12 = aint[j5];
            i5++;
            aint[j11] = j12;
            j5 += i2;
         }

         if (l == 0) {
            this.spr_u2021__u2328_/* $VF was: spr‡⌨ */(aint, i4, aint, k3, j, j4, k4);
         }

         i5 = 0;
         j5 = l2 + l1;

         for (int l9 = i5; l9 < k1; l9 = i5) {
            int k7 = aint[i4 + (i5 << 1) + 0];
            int i8 = aint[i4 + (i5 << 1) + 1];
            int k12 = this.spr_uFE3C__u2328_/* $VF was: spr︼⌨ */(this.spr_uFE3C__u2328_/* $VF was: spr︼⌨ */(k7, i8, j4, k4), l4, j4, k4);
            i5++;
            aint[j5] = k12;
            j5 += j2;
         }

         if (l != 0) {
            this.spr_u2501__u2328_/* $VF was: spr━⌨ */(aint, j3 + l1, i2, aint, l3, j, j4, k4);
         }

         if (i1 == 0) {
            this.spr_u2501__u2328_/* $VF was: spr━⌨ */(aint, k2 + l1, j2, aint, l3, j - 1, j4, k4);
            this.spr_u2501__u2328_/* $VF was: spr━⌨ */(aint, l2 + l1, j2, aint, l3, j - 1, j4, k4);
         }
      }

      this.spr_u222F__u2328_/* $VF was: spr∯⌨ */(aint, i3, i2, i2, j1, asprnyf, 1, aint, k3);
      this.spr_u222F__u2328_/* $VF was: spr∯⌨ */(aint, j3, i2, i2, j1, asprnyf, 1, aint, k3);

      for (int i10 = l1 = i2; i10 < j2; i10 = ++l1) {
         int j6 = asprnyf[l1].spr_u201D_;
         int k6 = this.spr_u2531__u2328_/* $VF was: spr┱⌨ */(j6);
         int l6 = this.spr_u2511__u2328_/* $VF was: spr┑⌨ */(j6, k6);
         int i7 = this.spr_u251B__u2247_/* $VF was: spr┛≇ */(i2, j6, k6, l6);
         this.spr_u2534__u2328_/* $VF was: spr┴⌨ */(aint, k3, aint, l3, j, asprnyf[l1].spr_u2031_, j6, k6);
         int j7 = 0;
         int l7 = i3;

         for (int j10 = j7; j10 < j1; j10 = j7) {
            int k11 = i4 + j7;
            int l12 = this.spr_u215E__u2247_/* $VF was: spr⅞≇ */(aint, l7, i2, j6, k6, l6, i7);
            j7++;
            aint[k11] = l12;
            l7 += i2;
         }

         this.spr_u2021__u2328_/* $VF was: spr‡⌨ */(aint, i4, aint, k3, j, j6, k6);
         j7 = 0;
         l7 = k2 + l1;

         for (int k10 = j7; k10 < k1; k10 = j7) {
            int j8 = aint[i4 + (j7 << 1) + 0];
            int i6 = aint[i4 + (j7 << 1) + 1];
            int i13 = this.spr_uFE3C__u2328_/* $VF was: spr︼⌨ */(this.spr_uFE3C__u2328_/* $VF was: spr︼⌨ */(j8, i6, j6, k6), l6, j6, k6);
            j7++;
            aint[l7] = i13;
            l7 += j2;
         }

         j7 = 0;
         l7 = j3;

         for (int l10 = j7; l10 < j1; l10 = j7) {
            int l11 = i4 + j7;
            int j13 = this.spr_u215E__u2247_/* $VF was: spr⅞≇ */(aint, l7, i2, j6, k6, l6, i7);
            j7++;
            aint[l11] = j13;
            l7 += i2;
         }

         this.spr_u2021__u2328_/* $VF was: spr‡⌨ */(aint, i4, aint, k3, j, j6, k6);
         j7 = 0;
         l7 = l2 + l1;

         for (int i11 = j7; i11 < k1; i11 = j7) {
            int k8 = aint[i4 + (j7 << 1) + 0];
            int l8 = aint[i4 + (j7 << 1) + 1];
            int k13 = this.spr_uFE3C__u2328_/* $VF was: spr︼⌨ */(this.spr_uFE3C__u2328_/* $VF was: spr︼⌨ */(k8, l8, j6, k6), l6, j6, k6);
            j7++;
            aint[l7] = k13;
            l7 += j2;
         }

         if (i1 == 0) {
            this.spr_u2501__u2328_/* $VF was: spr━⌨ */(aint, k2 + l1, j2, aint, l3, j - 1, j6, k6);
            this.spr_u2501__u2328_/* $VF was: spr━⌨ */(aint, l2 + l1, j2, aint, l3, j - 1, j6, k6);
         }
      }
   }

   public int spr_u252E__u2247_/* $VF was: spr┮≇ */(int i, int j) {
      int k = i;
      int l;
      return l = k + (j & -(k >>> 31));
   }

   public void spr_u257E__u2247_/* $VF was: spr╾≇ */(int[] aint, int i, byte[] abyte, int j, byte[] abyte1, int k, int l, int i1, int j1) {
      int k1 = spr_u2505__u2328_/* $VF was: spr┅⌨ */(l);
      int i2 = i;
      int j2 = i + k1;
      sprnyf[] asprnyf = sprqwf.spr_u2031_;
      int k2 = sprqwf.spr_u2031_[0].spr_u201D_;
      int l1 = 0;

      for (int j4 = l1; j4 < k1; j4 = l1) {
         aint[i2 + l1] = this.spr_u252E__u2247_/* $VF was: spr┮≇ */(abyte[j + l1], k2);
         int k4 = j2 + l1;
         int l4 = this.spr_u252E__u2247_/* $VF was: spr┮≇ */(abyte1[k + l1], k2);
         l1++;
         aint[k4] = l4;
      }

      if (i1 == 0 && j1 != 0) {
         int k3 = asprnyf[0].spr_u201D_;
         int l3 = this.spr_u2531__u2328_/* $VF was: spr┱⌨ */(k3);
         int i3;
         int j3 = (i3 = j2 + k1) + k1;
         this.spr_u2534__u2328_/* $VF was: spr┴⌨ */(aint, i3, aint, j3, l, asprnyf[0].spr_u2031_, k3, l3);
         this.spr_u2021__u2328_/* $VF was: spr‡⌨ */(aint, i2, aint, i3, l, k3, l3);
         this.spr_u2021__u2328_/* $VF was: spr‡⌨ */(aint, j2, aint, i3, l, k3, l3);
      } else {
         int l2;
         for (int i4 = l2 = 0; i4 < i1; i4 = ++l2) {
            int i5 = l - l2;
            byte b0;
            int j5;
            if (l2 != 0) {
               b0 = 1;
               j5 = l2;
            } else {
               b0 = 0;
               j5 = l2;
            }

            this.spr_u2539__u2328_/* $VF was: spr┹⌨ */(aint, i, i5, l2, b0, j5 + 1 >= i1 && j1 == 0 ? 0 : 1);
         }
      }
   }

   public int spr_u2534__u2247_/* $VF was: spr┴≇ */(int[] aint, int i, int[] aint1, int j, int[] aint2, int k, int[] aint3, int l, int i1, int[] aint4, int j1) {
      if (i1 == 0) {
         return 0;
      }

      int k1 = i;
      int i2 = j;
      int l1 = j1;
      int j2;
      int k2;
      int l2 = (k2 = (j2 = j1 + i1) + i1) + i1;
      int i3 = this.spr_u2531__u2328_/* $VF was: spr┱⌨ */(aint2[k + 0]);
      int j3 = this.spr_u2531__u2328_/* $VF was: spr┱⌨ */(aint3[l + 0]);
      System.arraycopy(aint2, k, aint4, k2, i1);
      System.arraycopy(aint3, l, aint4, l2, i1);
      aint[k1 + 0] = 1;
      aint1[i2 + 0] = 0;

      int j4;
      for (int i12 = j4 = 1; i12 < i1; i12 = j4) {
         aint[k1 + j4] = 0;
         int j12 = i2 + j4;
         j4++;
         aint1[j12] = 0;
      }

      System.arraycopy(aint3, l, aint4, l1, i1);
      System.arraycopy(aint2, k, aint4, j2, i1);
      aint4[j2 + 0]--;

      int k3;
      for (int l10 = k3 = 62 * i1 + 30; l10 >= 30; l10 = k3) {
         j4 = -1;
         int k4 = -1;
         int l4 = 0;
         int i5 = 0;
         int j5 = 0;
         int k5 = 0;
         int i4;
         l10 = i4 = i1;

         while (true) {
            i4--;
            if (l10 <= 0) {
               i5 |= l4 & k4;
               l4 &= ~k4;
               k5 |= j5 & k4;
               j5 &= ~k4;
               long l5 = (this.spr_u253F__u224B_/* $VF was: spr┿≋ */(l4) << 31) + this.spr_u253F__u224B_/* $VF was: spr┿≋ */(i5);
               long i6 = (this.spr_u253F__u224B_/* $VF was: spr┿≋ */(j5) << 31) + this.spr_u253F__u224B_/* $VF was: spr┿≋ */(k5);
               int j6 = aint4[k2 + 0];
               int k6 = aint4[l2 + 0];
               long l6 = 1L;
               long i7 = 0L;
               long j7 = 0L;
               long k7 = 1L;

               int l7;
               for (int i11 = l7 = 0; i11 < 31; i11 = l7) {
                  long l9;
                  int j10 = (int)(((l9 = i6 - l5) ^ (l5 ^ i6) & (l5 ^ l9)) >>> 63);
                  int k10 = j6 >> l7 & 1;
                  int l8 = k6 >> l7 & 1;
                  int i9 = k10 & l8 & j10;
                  int j9 = k10 & l8 & ~j10;
                  int k9 = i9 | k10 ^ 1;
                  j6 -= k6 & -i9;
                  l5 -= i6 & -this.spr_u253F__u224B_/* $VF was: spr┿≋ */(i9);
                  l6 -= j7 & -i9;
                  i7 -= k7 & -i9;
                  k6 -= j6 & -j9;
                  i6 -= l5 & -this.spr_u253F__u224B_/* $VF was: spr┿≋ */(j9);
                  j7 -= l6 & -j9;
                  k7 -= i7 & -j9;
                  j6 += j6 & k9 - 1;
                  l6 += l6 & k9 - 1L;
                  i7 += i7 & k9 - 1L;
                  l5 ^= (l5 ^ l5 >> 1) & -this.spr_u253F__u224B_/* $VF was: spr┿≋ */(k9);
                  k6 += k6 & -k9;
                  j7 += j7 & -k9;
                  k7 += k7 & -k9;
                  long k11 = i6 ^ i6 >> 1;
                  long k12 = this.spr_u253F__u224B_/* $VF was: spr┿≋ */(k9) - 1L;
                  l7++;
                  i6 ^= k11 & k12;
               }

               int i8 = this.spr_u251B__u2328_/* $VF was: spr┛⌨ */(aint4, k2, aint4, l2, i1, l6, i7, j7, k7);
               l6 -= l6 + l6 & -(i8 & 1);
               i7 -= i7 + i7 & -(i8 & 1);
               j7 -= j7 + j7 & -(i8 >>> 1);
               k7 -= k7 + k7 & -(i8 >>> 1);
               this.spr_u201C__u2328_/* $VF was: spr“⌨ */(aint, k1, aint4, l1, aint3, l, i1, j3, l6, i7, j7, k7);
               k3 -= 30;
               this.spr_u201C__u2328_/* $VF was: spr“⌨ */(aint1, i2, aint4, j2, aint2, k, i1, i3, l6, i7, j7, k7);
               break;
            }

            int j8 = aint4[k2 + i4];
            int k8 = aint4[l2 + i4];
            l4 ^= (l4 ^ j8) & j4;
            i5 ^= (i5 ^ j8) & k4;
            j5 ^= (j5 ^ k8) & j4;
            k5 ^= (k5 ^ k8) & k4;
            k4 = j4;
            j4 &= ((j8 | k8) + Integer.MAX_VALUE >>> 31) - 1;
            l10 = i4;
         }
      }

      int l3 = aint4[k2 + 0] ^ 1;

      int i10;
      for (int j11 = i10 = 1; j11 < i1; j11 = i10) {
         int l11 = k2 + i10;
         i10++;
         l3 |= aint4[l11];
      }

      return 1 - ((l3 | -l3) >>> 31) & aint2[k + 0] & aint3[l + 0];
   }

   public int spr_u252F__u2247_/* $VF was: spr┯≇ */(int i, byte[] abyte, int j, byte[] abyte1, int k, int[] aint, int l) {
      int i1;
      int j1 = (i1 = 1 << i) >> 1;
      int l1 = sprqwf.spr_u2031_[0].spr_u201D_;
      int i2 = this.spr_u2531__u2328_/* $VF was: spr┱⌨ */(l1);
      int j2 = this.spr_u2511__u2328_/* $VF was: spr┑⌨ */(l1, i2);
      int k2 = l;
      int l2;
      int j4;
      int l4;
      int i5;
      int k4 = (j4 = (i5 = (l4 = (l2 = l + j1) + j1) + i1) + i1) + i1;
      this.spr_u2534__u2328_/* $VF was: spr┴⌨ */(aint, j4, aint, k4, i, sprqwf.spr_u2031_[0].spr_u2031_, l1, i2);
      int k1 = 0;

      for (int k16 = k1; k16 < j1; k16 = k1) {
         aint[k2 + k1] = this.spr_u252E__u2247_/* $VF was: spr┮≇ */(this.spr_u2527__u2328_/* $VF was: spr┧⌨ */(aint, k2 + k1), l1);
         int l16 = l2 + k1;
         int i17 = this.spr_u252E__u2247_/* $VF was: spr┮≇ */(this.spr_u2527__u2328_/* $VF was: spr┧⌨ */(aint, l2 + k1), l1);
         k1++;
         aint[l16] = i17;
      }

      this.spr_u2021__u2328_/* $VF was: spr‡⌨ */(aint, k2, aint, j4, i - 1, l1, i2);
      this.spr_u2021__u2328_/* $VF was: spr‡⌨ */(aint, l2, aint, j4, i - 1, l1, i2);

      for (int j8 = k1 = 0; j8 < i1; j8 = k1) {
         aint[l4 + k1] = this.spr_u252E__u2247_/* $VF was: spr┮≇ */(abyte[j + k1], l1);
         int j11 = i5 + k1;
         int k14 = this.spr_u252E__u2247_/* $VF was: spr┮≇ */(abyte1[k + k1], l1);
         k1++;
         aint[j11] = k14;
      }

      this.spr_u2021__u2328_/* $VF was: spr‡⌨ */(aint, l4, aint, j4, i, l1, i2);
      this.spr_u2021__u2328_/* $VF was: spr‡⌨ */(aint, i5, aint, j4, i, l1, i2);

      for (byte b1 = 0; b1 < i1; b1 = b1) {
         int l5 = aint[l4 + b1 + 0];
         int i6 = aint[l4 + b1 + 1];
         int j6 = aint[i5 + b1 + 0];
         int k6 = aint[i5 + b1 + 1];
         int l6 = this.spr_uFE3C__u2328_/* $VF was: spr︼⌨ */(aint[k2 + (b1 >> 1)], j2, l1, i2);
         int i7 = this.spr_uFE3C__u2328_/* $VF was: spr︼⌨ */(aint[l2 + (b1 >> 1)], j2, l1, i2);
         aint[l4 + b1 + 0] = this.spr_uFE3C__u2328_/* $VF was: spr︼⌨ */(k6, l6, l1, i2);
         aint[l4 + b1 + 1] = this.spr_uFE3C__u2328_/* $VF was: spr︼⌨ */(j6, l6, l1, i2);
         aint[i5 + b1 + 0] = this.spr_uFE3C__u2328_/* $VF was: spr︼⌨ */(i6, i7, l1, i2);
         int k11 = i5 + b1 + 1;
         int l14 = this.spr_uFE3C__u2328_/* $VF was: spr︼⌨ */(l5, i7, l1, i2);
         b1 += 2;
         aint[k11] = l14;
      }

      this.spr_u233A__u2328_/* $VF was: spr⌺⌨ */(aint, l4, aint, k4, i, l1, i2);
      this.spr_u233A__u2328_/* $VF was: spr⌺⌨ */(aint, i5, aint, k4, i, l1, i2);
      int i3;
      int j17 = i3 = (l2 = k2 + i1) + i1;
      System.arraycopy(aint, l4, aint, k2, 2 * i1);
      int j3;
      int k3;
      int l3;
      int i4 = (l3 = (k3 = (j3 = j17 + i1) + i1) + i1) + i1;
      this.spr_u2534__u2328_/* $VF was: spr┴⌨ */(aint, i3, aint, j3, i, sprqwf.spr_u2031_[0].spr_u2031_, l1, i2);
      this.spr_u2021__u2328_/* $VF was: spr‡⌨ */(aint, k2, aint, i3, i, l1, i2);
      this.spr_u2021__u2328_/* $VF was: spr‡⌨ */(aint, l2, aint, i3, i, l1, i2);
      aint[l3 + 0] = aint[i4 + 0] = this.spr_u252E__u2247_/* $VF was: spr┮≇ */(abyte[j + 0], l1);

      for (int k8 = k1 = 1; k8 < i1; k8 = k1) {
         aint[l3 + k1] = this.spr_u252E__u2247_/* $VF was: spr┮≇ */(abyte[j + k1], l1);
         int l11 = i4 + i1 - k1;
         int i15 = this.spr_u252E__u2247_/* $VF was: spr┮≇ */(-abyte[j + k1], l1);
         k1++;
         aint[l11] = i15;
      }

      this.spr_u2021__u2328_/* $VF was: spr‡⌨ */(aint, l3, aint, i3, i, l1, i2);
      this.spr_u2021__u2328_/* $VF was: spr‡⌨ */(aint, i4, aint, i3, i, l1, i2);

      for (int l8 = k1 = 0; l8 < i1; l8 = k1) {
         int k7 = this.spr_uFE3C__u2328_/* $VF was: spr︼⌨ */(aint[i4 + k1], j2, l1, i2);
         aint[j3 + k1] = this.spr_uFE3C__u2328_/* $VF was: spr︼⌨ */(k7, aint[k2 + k1], l1, i2);
         int i12 = k3 + k1;
         int j15 = this.spr_uFE3C__u2328_/* $VF was: spr︼⌨ */(k7, aint[l3 + k1], l1, i2);
         k1++;
         aint[i12] = j15;
      }

      aint[l3 + 0] = aint[i4 + 0] = this.spr_u252E__u2247_/* $VF was: spr┮≇ */(abyte1[k + 0], l1);

      for (int i9 = k1 = 1; i9 < i1; i9 = k1) {
         aint[l3 + k1] = this.spr_u252E__u2247_/* $VF was: spr┮≇ */(abyte1[k + k1], l1);
         int j12 = i4 + i1 - k1;
         int k15 = this.spr_u252E__u2247_/* $VF was: spr┮≇ */(-abyte1[k + k1], l1);
         k1++;
         aint[j12] = k15;
      }

      this.spr_u2021__u2328_/* $VF was: spr‡⌨ */(aint, l3, aint, i3, i, l1, i2);
      this.spr_u2021__u2328_/* $VF was: spr‡⌨ */(aint, i4, aint, i3, i, l1, i2);

      for (int j9 = k1 = 0; j9 < i1; j9 = k1) {
         int l7 = this.spr_uFE3C__u2328_/* $VF was: spr︼⌨ */(aint[i4 + k1], j2, l1, i2);
         aint[j3 + k1] = this.spr_u2521__u2247_/* $VF was: spr┡≇ */(aint[j3 + k1], this.spr_uFE3C__u2328_/* $VF was: spr︼⌨ */(l7, aint[l2 + k1], l1, i2), l1);
         int k12 = k3 + k1;
         int l15 = this.spr_u2521__u2247_/* $VF was: spr┡≇ */(aint[k3 + k1], this.spr_uFE3C__u2328_/* $VF was: spr︼⌨ */(l7, aint[l3 + k1], l1, i2), l1);
         k1++;
         aint[k12] = l15;
      }

      this.spr_u2534__u2328_/* $VF was: spr┴⌨ */(aint, i3, aint, l3, i, sprqwf.spr_u2031_[0].spr_u2031_, l1, i2);
      this.spr_u233A__u2328_/* $VF was: spr⌺⌨ */(aint, j3, aint, l3, i, l1, i2);
      this.spr_u233A__u2328_/* $VF was: spr⌺⌨ */(aint, k3, aint, l3, i, l1, i2);

      for (int k9 = k1 = 0; k9 < i1; k9 = k1) {
         aint[i3 + k1] = this.spr_u2103__u2247_/* $VF was: spr℃≇ */(aint[j3 + k1], l1);
         int l12 = j3 + k1;
         int i16 = this.spr_u2103__u2247_/* $VF was: spr℃≇ */(aint[k3 + k1], l1);
         k1++;
         aint[l12] = i16;
      }

      sprmdg[] asprmdg1 = new sprmdg[3 * i1];
      int j16 = 1;
      sprmdg[] asprmdg = asprmdg1;
      int j5;
      int k5 = (j5 = 0 + i1) + i1;

      for (int l9 = k1 = 0; l9 < i1; l9 = k1) {
         int i13 = k5 + k1;
         sprmdg sprmdg = this.spr_u203C_.spr_u2042__u2328_/* $VF was: spr⁂⌨ */(aint[j3 + k1]);
         k1++;
         asprmdg[i13] = sprmdg;
      }

      this.spr_u00A9_.spr_u2502__u2328_/* $VF was: spr│⌨ */(asprmdg, k5, i);
      System.arraycopy(asprmdg, k5, asprmdg, j5, j1);
      k5 = j5 + j1;

      for (int i10 = k1 = 0; i10 < i1; i10 = k1) {
         int j13 = k5 + k1;
         sprmdg sprmdgx = this.spr_u203C_.spr_u2042__u2328_/* $VF was: spr⁂⌨ */(aint[i3 + k1]);
         k1++;
         asprmdg[j13] = sprmdgx;
      }

      this.spr_u00A9_.spr_u2502__u2328_/* $VF was: spr│⌨ */(asprmdg, k5, i);
      this.spr_u00A9_.spr_u2530__u2247_/* $VF was: spr┰≇ */(asprmdg, k5, asprmdg, j5, i);
      this.spr_u00A9_.spr_u233B__u2328_/* $VF was: spr⌻⌨ */(asprmdg, k5, i);

      for (int j10 = k1 = 0; j10 < i1; j10 = k1) {
         int k13 = i3 + k1;
         j16 = this.spr_u252E__u2247_/* $VF was: spr┮≇ */((int)this.spr_u203C_.spr_u2544__u2247_/* $VF was: spr╄≇ */(asprmdg[k5 + k1]), l1);
         k1++;
         aint[k13] = j16;
      }

      i4 = (l3 = (k3 = (j3 = i3 + i1) + i1) + i1) + i1;
      int k10 = 0;
      this.spr_u2534__u2328_/* $VF was: spr┴⌨ */(aint, j3, aint, k3, i, sprqwf.spr_u2031_[0].spr_u2031_, l1, i2);

      for (int j7 = 0; k10 < i1; k10 = j7) {
         aint[l3 + j7] = this.spr_u252E__u2247_/* $VF was: spr┮≇ */(abyte[j + j7], l1);
         int l13 = i4 + j7;
         j16 = this.spr_u252E__u2247_/* $VF was: spr┮≇ */(abyte1[k + j7], l1);
         j7++;
         aint[l13] = j16;
      }

      this.spr_u2021__u2328_/* $VF was: spr‡⌨ */(aint, i3, aint, j3, i, l1, i2);
      this.spr_u2021__u2328_/* $VF was: spr‡⌨ */(aint, l3, aint, j3, i, l1, i2);
      this.spr_u2021__u2328_/* $VF was: spr‡⌨ */(aint, i4, aint, j3, i, l1, i2);

      for (int l10 = k1 = 0; l10 < i1; l10 = k1) {
         int i8 = this.spr_uFE3C__u2328_/* $VF was: spr︼⌨ */(aint[i3 + k1], j2, l1, i2);
         aint[k2 + k1] = this.spr_u2507__u2328_/* $VF was: spr┇⌨ */(aint[k2 + k1], this.spr_uFE3C__u2328_/* $VF was: spr︼⌨ */(i8, aint[l3 + k1], l1, i2), l1);
         int i14 = l2 + k1;
         j16 = this.spr_u2507__u2328_/* $VF was: spr┇⌨ */(aint[l2 + k1], this.spr_uFE3C__u2328_/* $VF was: spr︼⌨ */(i8, aint[i4 + k1], l1, i2), l1);
         k1++;
         aint[i14] = j16;
      }

      this.spr_u233A__u2328_/* $VF was: spr⌺⌨ */(aint, k2, aint, k3, i, l1, i2);
      this.spr_u233A__u2328_/* $VF was: spr⌺⌨ */(aint, l2, aint, k3, i, l1, i2);

      for (int i11 = k1 = 0; i11 < i1; i11 = k1) {
         aint[k2 + k1] = this.spr_u2103__u2247_/* $VF was: spr℃≇ */(aint[k2 + k1], l1);
         int j14 = l2 + k1;
         j16 = this.spr_u2103__u2247_/* $VF was: spr℃≇ */(aint[l2 + k1], l1);
         k1++;
         aint[j14] = j16;
      }

      return 1;
   }

   public void spr_u252E__u2328_/* $VF was: spr┮⌨ */(sprnvf sprnvf, byte[] abyte, int i, int j) {
      int k = spr_u2505__u2328_/* $VF was: spr┅⌨ */(j);
      int i1 = 0;

      int l;
      for (int k1 = l = 0; k1 < k; k1 = ++l) {
         int j1;
         label31:
         while (true) {
            sprzcg sprzcg = this;

            while ((j1 = sprzcg.spr_u215C__u2247_/* $VF was: spr⅜≇ */(sprnvf, j)) >= -127) {
               if (j1 > 127) {
                  sprzcg = this;
               } else {
                  if (l != k - 1) {
                     i1 ^= j1 & 1;
                     break label31;
                  }

                  if ((i1 ^ j1 & 1) != 0) {
                     break label31;
                  }

                  sprzcg = this;
               }
            }
         }

         abyte[i + l] = (byte)j1;
      }
   }

   public void spr_u233A__u2328_/* $VF was: spr⌺⌨ */(int[] aint, int i, int[] aint1, int j, int k, int l, int i1) {
      this.spr_u2501__u2328_/* $VF was: spr━⌨ */(aint, i, 1, aint1, j, k, l, i1);
   }

   public void spr_u2534__u2328_/* $VF was: spr┴⌨ */(int[] aint, int i, int[] aint1, int j, int k, int l, int i1, int j1) {
      int l1 = spr_u2505__u2328_/* $VF was: spr┅⌨ */(k);
      int i3 = this.spr_u2511__u2328_/* $VF was: spr┑⌨ */(i1, j1);
      l = this.spr_uFE3C__u2328_/* $VF was: spr︼⌨ */(l, i3, i1, j1);

      int i2;
      for (int k3 = i2 = k; k3 < 10; k3 = i2) {
         i2++;
         l = this.spr_uFE3C__u2328_/* $VF was: spr︼⌨ */(l, l, i1, j1);
      }

      int j2 = this.spr_u2540__u2328_/* $VF was: spr╀⌨ */(i3, l, i1, j1, this.spr_u258F__u2247_/* $VF was: spr▏≇ */(i1));
      i2 = 10 - k;
      int l2;
      int k2 = l2 = this.spr_u258F__u2247_/* $VF was: spr▏≇ */(i1);

      int k1;
      for (int j3 = k1 = 0; j3 < l1; j3 = k1) {
         short short1 = this.spr_u2031_[k1 << i2];
         aint[i + short1] = k2;
         aint1[j + short1] = l2;
         k2 = this.spr_uFE3C__u2328_/* $VF was: spr︼⌨ */(k2, l, i1, j1);
         k1++;
         l2 = this.spr_uFE3C__u2328_/* $VF was: spr︼⌨ */(l2, j2, i1, j1);
      }
   }

   public void spr_u222F__u2328_/* $VF was: spr∯⌨ */(int[] aint, int i, int j, int k, int l, sprnyf[] asprnyf, int i1, int[] aint1, int j1) {
      int i5 = 1;
      aint1[j1 + 0] = asprnyf[0].spr_u201D_;

      for (int k1 = 1; i5 < j; i5 = k1) {
         int i2 = asprnyf[k1].spr_u201D_;
         int k2 = asprnyf[k1].spr_u203C_;
         int j2 = this.spr_u2531__u2328_/* $VF was: spr┱⌨ */(i2);
         int l2 = this.spr_u2511__u2328_/* $VF was: spr┑⌨ */(i2, j2);
         int i3 = 0;
         int l1 = i;

         for (int k4 = i3; k4 < l; k4 = i3) {
            int j3 = aint[l1 + k1];
            int k3 = this.spr_u250D__u2328_/* $VF was: spr┍⌨ */(aint, l1, k1, i2, j2, l2);
            int l3 = this.spr_uFE3C__u2328_/* $VF was: spr︼⌨ */(k2, this.spr_u2507__u2328_/* $VF was: spr┇⌨ */(j3, k3, i2), i2, j2);
            i3++;
            this.spr_u251A__u2328_/* $VF was: spr┚⌨ */(aint, l1, aint1, j1, k1, l3);
            l1 += k;
         }

         int j5 = j1 + k1;
         int k5 = this.spr_u2581__u2247_/* $VF was: spr▁≇ */(aint1, j1, k1, i2);
         k1++;
         aint1[j5] = k5;
      }

      if (i1 != 0) {
         int i4 = 0;
         int j4 = i;

         for (int l4 = i4; l4 < l; l4 = i4) {
            i4++;
            this.spr_u253B__u2328_/* $VF was: spr┻⌨ */(aint, j4, aint1, j1, j);
            j4 += k;
         }
      }
   }

   public void spr_u253B__u2328_/* $VF was: spr┻⌨ */(int[] aint, int i, int[] aint1, int j, int k) {
      int i1 = 0;
      int j1 = 0;
      int l;
      int j2 = l = k;

      while (true) {
         l--;
         if (j2 <= 0) {
            this.spr_u2527__u2247_/* $VF was: spr┧≇ */(aint, i, aint1, j, k, i1 >>> 31);
            return;
         }

         int k1 = aint[i + l];
         int l1 = aint1[j + l] >>> 1 | j1 << 30;
         j1 = aint1[j + l] & 1;
         int i2;
         i1 |= (-(i2 = l1 - k1) >>> 31 | -(i2 >>> 31)) & (i1 & 1) - 1;
         j2 = l;
      }
   }

   public int spr_u25CD__u2247_/* $VF was: spr◍≇ */(int i, byte[] abyte, int j, byte[] abyte1, int k, int[] aint, int l) {
      int i1 = this.spr_u2022_[i];
      sprnyf[] asprnyf = sprqwf.spr_u2031_;
      int j1 = l;
      int k1;
      int l1;
      int i2;
      int j2 = (i2 = (l1 = (k1 = l + i1) + i1) + i1) + i1;
      this.spr_u257E__u2247_/* $VF was: spr╾≇ */(aint, l1, abyte, j, abyte1, k, i, i, 0);
      this.spr_u222F__u2328_/* $VF was: spr∯⌨ */(aint, l1, i1, i1, 2, asprnyf, 0, aint, j2);
      if (this.spr_u2534__u2247_/* $VF was: spr┴≇ */(aint, k1, aint, j1, aint, l1, aint, i2, i1, aint, j2) == 0) {
         return 0;
      }

      short short1 = 12289;
      return this.spr_u2581__u2247_/* $VF was: spr▁≇ */(aint, j1, i1, short1) == 0 && this.spr_u2581__u2247_/* $VF was: spr▁≇ */(aint, k1, i1, short1) == 0 ? 1 : 0;
   }

   public int spr_u251B__u2247_/* $VF was: spr┛≇ */(int i, int j, int k, int l) {
      int j1 = l;
      i--;
      int k1 = this.spr_u258F__u2247_/* $VF was: spr▏≇ */(j);
      int i1 = 0;

      while (1 << i1 <= i) {
         if ((i & 1 << i1) != 0) {
            k1 = this.spr_uFE3C__u2328_/* $VF was: spr︼⌨ */(k1, j1, j, k);
         }

         i1++;
         j1 = this.spr_uFE3C__u2328_/* $VF was: spr︼⌨ */(j1, j1, j, k);
      }

      return k1;
   }

   public int spr_u2540__u2328_/* $VF was: spr╀⌨ */(int i, int j, int k, int l, int i1) {
      int k1 = k - 2;
      int j1 = i1;

      int l1;
      for (int k2 = l1 = 30; k2 >= 0; k2 = l1) {
         int j2;
         int i2 = this.spr_uFE3C__u2328_/* $VF was: spr︼⌨ */(j2 = this.spr_uFE3C__u2328_/* $VF was: spr︼⌨ */(j1, j1, k, l), j, k, l);
         int l2 = j2 ^ i2;
         int i3 = -(k1 >>> l1 & 1);
         l1--;
         j1 = j2 ^ l2 & i3;
      }

      j1 = this.spr_uFE3C__u2328_/* $VF was: spr︼⌨ */(j1, 1, k, l);
      return this.spr_uFE3C__u2328_/* $VF was: spr︼⌨ */(i, j1, k, l);
   }

   public void spr_u2501__u2328_/* $VF was: spr━⌨ */(int[] aint, int i, int j, int[] aint1, int k, int l, int i1, int j1) {
      if (l != 0) {
         int i2 = spr_u2505__u2328_/* $VF was: spr┅⌨ */(l);
         int k1 = 1;

         int l1;
         for (int k6 = l1 = i2; k6 > 1; k6 = l1 >>= 1) {
            int i3 = l1 >> 1;
            int j3 = k1 << 1;
            int k3 = 0;
            int l3 = 0;

            for (int k5 = k3; k5 < i3; k5 = k3) {
               int i4 = aint1[k + i3 + k3];
               int k4;
               int l4 = (k4 = i + l3 * j) + k1 * j;

               int j4;
               for (int l5 = j4 = 0; l5 < k1; l5 = j4) {
                  int i5 = aint[k4];
                  int j5 = aint[l4];
                  aint[k4] = this.spr_u2521__u2247_/* $VF was: spr┡≇ */(i5, j5, i1);
                  int l6 = this.spr_uFE3C__u2328_/* $VF was: spr︼⌨ */(this.spr_u2507__u2328_/* $VF was: spr┇⌨ */(i5, j5, i1), i4, i1, j1);
                  j4++;
                  aint[l4] = l6;
                  k4 += j;
                  l4 += j;
               }

               k3++;
               l3 += j3;
            }

            k1 = j3;
         }

         int k2 = 1 << 31 - l;
         int j2 = 0;
         int l2 = i;

         for (int i6 = j2; i6 < i2; i6 = j2) {
            int j6 = this.spr_uFE3C__u2328_/* $VF was: spr︼⌨ */(aint[l2], k2, i1, j1);
            j2++;
            aint[l2] = j6;
            l2 += j;
         }
      }
   }

   public int spr_u2103__u2247_/* $VF was: spr℃≇ */(int i, int j) {
      return i - (j & (i - (j + 1 >>> 1) >>> 31) - 1);
   }

   public void spr_u2585__u2247_/* $VF was: spr▅≇ */(sprmdg[] asprmdg, int i, int[] aint, int j, int k, int l, int i1) {
      int j1 = spr_u2505__u2328_/* $VF was: spr┅⌨ */(i1);
      if (k == 0) {
         int i3;
         for (int k3 = i3 = 0; k3 < j1; k3 = i3) {
            int i4 = i + i3;
            i3++;
            asprmdg[i4] = this.spr_u203C_.spr_u2122_;
         }
      } else {
         int k1;
         for (int j4 = k1 = 0; j4 < j1; j4 = k1) {
            int i2;
            int k2 = (i2 = -(aint[j + k - 1] >>> 30)) >>> 1;
            int j2 = i2 & 1;
            sprmdg sprmdgxx = this.spr_u203C_.spr_u2122_;
            sprmdg sprmdgx = this.spr_u203C_.spr_u2018_;

            int l1;
            for (j4 = l1 = 0; j4 < k; j4 = l1) {
               int l2;
               j2 = (l2 = (aint[j + l1] ^ k2) + j2) >>> 31;
               int j3;
               j4 = j3 = l2 & 2147483647;
               l2 = j4 - (j4 << 1 & i2);
               sprjyf sprjyfx = this.spr_u203C_;
               sprjyf sprjyfx__local944_23 = this.spr_u203C_;
               sprmdg sprmdgxx__local945_23 = this.spr_u203C_.spr_u2042__u2328_/* $VF was: spr⁂⌨ */(l2);
               l1++;
               sprmdgxx__local945_23 = sprjyfx__local944_23.spr_u00B6__u2328_/* $VF was: spr¶⌨ */(sprmdgxx__local945_23, sprjyfx__local944_23.spr_u322E__u20DE__u2247_/* $VF was: spr㈮⃞≇ */(sprmdgxx__local945_23, sprmdgx));
               sprmdgx = this.spr_u203C_.spr_u322E__u20DE__u2247_/* $VF was: spr㈮⃞≇ */(sprmdgx, this.spr_u203C_.spr_u2042_);
            }

            int l3 = i + k1;
            k1++;
            asprmdg[l3] = sprmdgxx;
            j += l;
         }
      }
   }

   public void spr_u2551__u2247_/* $VF was: spr║≇ */(int[] aint, int i, int j, int k, int l, int i1) {
      int j1 = 1 << j - 1;

      int k1;
      for (int j2 = k1 = 0; j2 < j1; j2 = k1) {
         int l1 = aint[i + (k1 << 1) + 0];
         int i2 = aint[i + (k1 << 1) + 1];
         int k2 = i + k1;
         int l2 = this.spr_uFE3C__u2328_/* $VF was: spr︼⌨ */(this.spr_uFE3C__u2328_/* $VF was: spr︼⌨ */(l1, i2, k, l), i1, k, l);
         k1++;
         aint[k2] = l2;
      }
   }

   public int spr_u2511__u2328_/* $VF was: spr┑⌨ */(int i, int j) {
      int i2 = this.spr_u258F__u2247_/* $VF was: spr▏≇ */(i);
      int l1 = this.spr_u2521__u2247_/* $VF was: spr┡≇ */(i2, i2, i);
      int k1 = this.spr_uFE3C__u2328_/* $VF was: spr︼⌨ */(l1, l1, i, j);
      int j1 = this.spr_uFE3C__u2328_/* $VF was: spr︼⌨ */(k1, k1, i, j);
      int i1 = this.spr_uFE3C__u2328_/* $VF was: spr︼⌨ */(j1, j1, i, j);
      int l = this.spr_uFE3C__u2328_/* $VF was: spr︼⌨ */(i1, i1, i, j);
      int k = this.spr_uFE3C__u2328_/* $VF was: spr︼⌨ */(l, l, i, j);
      return k + (i & -(k & 1)) >>> 1;
   }

   public void spr_u2588__u2247_/* $VF was: spr█≇ */(int[] aint, int i, int j, int k) {
      int i1 = k;
      int j1 = -k >>> 1;

      int l;
      for (int l1 = l = 0; l1 < j; l1 = l) {
         int k1;
         k1 = ((k1 = aint[i + l]) ^ j1) + i1;
         aint[i + l] = k1 & 2147483647;
         l++;
         i1 = k1 >>> 31;
      }
   }

   public int spr_u2507__u2328_/* $VF was: spr┇⌨ */(int i, int j, int k) {
      int l = i - j;
      int i1;
      return i1 = l + (k & -(l >>> 31));
   }

   public long spr_u2247__u2328_/* $VF was: spr≇⌨ */(sprnvf sprnvf) {
      byte[] abyte1 = new byte[8];
      boolean flag = true;
      byte[] abyte = abyte1;
      sprnvf.spr_u2593__u224C_/* $VF was: spr▓≌ */(abyte, 0, abyte.length);
      return abyte[0] & 255L
         | (abyte[1] & 255L) << 8
         | (abyte[2] & 255L) << 16
         | (abyte[3] & 255L) << 24
         | (abyte[4] & 255L) << 32
         | (abyte[5] & 255L) << 40
         | (abyte[6] & 255L) << 48
         | (abyte[7] & 255L) << 56;
   }

   public int spr_u2518__u2328_/* $VF was: spr┘⌨ */(int i, byte[] abyte, int j, byte[] abyte1, int k, int l, int[] aint, int i1) {
      int j1 = i - l;
      int k1;
      int l1 = (k1 = 1 << j1) >> 1;
      int i2 = this.spr_u2022_[l];
      int j2 = this.spr_u2022_[l + 1];
      int k2 = this.spr_u00AE_[l];
      sprnyf[] asprnyf = sprqwf.spr_u2031_;
      int k3 = i1;
      int l3;
      int k4 = (l3 = i1 + j2 * l1) + j2 * l1;
      this.spr_u257E__u2247_/* $VF was: spr╾≇ */(aint, k4, abyte, j, abyte1, k, i, l, 1);
      int i4 = i1;
      int j4;
      int i5;
      int j22 = i5 = (j4 = i1 + k1 * k2) + k1 * k2;
      System.arraycopy(aint, k4, aint, i5, 2 * k1 * i2);
      k4 = j22;
      int l4;
      i5 = (l4 = j22 + i2 * k1) + i2 * k1;
      System.arraycopy(aint, k3, aint, i5, 2 * l1 * j2);
      k3 = i5;
      l3 = i5 + l1 * j2;
      int j3 = 0;

      for (int l21 = j3; l21 < k2; l21 = ++j3) {
         int i7 = asprnyf[j3].spr_u201D_;
         int j7 = this.spr_u2531__u2328_/* $VF was: spr┱⌨ */(i7);
         int k7 = this.spr_u2511__u2328_/* $VF was: spr┑⌨ */(i7, j7);
         int l7 = this.spr_u251B__u2247_/* $VF was: spr┛≇ */(j2, i7, j7, k7);
         int i8 = 0;
         int j8 = k3;
         int k8 = l3;
         int l8 = i4 + j3;
         int i9 = j4 + j3;

         for (int l16 = i8; l16 < l1; l16 = i8) {
            aint[l8] = this.spr_u215E__u2247_/* $VF was: spr⅞≇ */(aint, j8, j2, i7, j7, k7, l7);
            j22 = this.spr_u215E__u2247_/* $VF was: spr⅞≇ */(aint, k8, j2, i7, j7, k7, l7);
            i8++;
            aint[i9] = j22;
            j8 += j2;
            k8 += j2;
            l8 += k2;
            i9 += k2;
         }
      }

      for (int i17 = j3 = 0; i17 < k2; i17 = j3) {
         int k12 = asprnyf[j3].spr_u201D_;
         int i13 = this.spr_u2531__u2328_/* $VF was: spr┱⌨ */(k12);
         int k13 = this.spr_u2511__u2328_/* $VF was: spr┑⌨ */(k12, i13);
         if (j3 == i2) {
            this.spr_u222F__u2328_/* $VF was: spr∯⌨ */(aint, k4, i2, i2, k1, asprnyf, 1, aint, i5);
            this.spr_u222F__u2328_/* $VF was: spr∯⌨ */(aint, l4, i2, i2, k1, asprnyf, 1, aint, i5);
         }

         int i14 = i5;
         int k14;
         int i15;
         int j15 = (i15 = (k14 = i5 + k1) + k1) + k1;
         this.spr_u2534__u2328_/* $VF was: spr┴⌨ */(aint, i14, aint, k14, j1, asprnyf[j3].spr_u2031_, k12, i13);
         if (j3 < i2) {
            int j9 = 0;
            int k6 = k4 + j3;
            int l6 = l4 + j3;

            for (int j17 = j9; j17 < k1; j17 = j9) {
               aint[i15 + j9] = aint[k6];
               int i22 = j15 + j9;
               j22 = aint[l6];
               j9++;
               aint[i22] = j22;
               k6 += i2;
               l6 += i2;
            }

            this.spr_u2501__u2328_/* $VF was: spr━⌨ */(aint, k4 + j3, i2, aint, k14, j1, k12, i13);
            this.spr_u2501__u2328_/* $VF was: spr━⌨ */(aint, l4 + j3, i2, aint, k14, j1, k12, i13);
            i17 = j15;
         } else {
            int k9 = this.spr_u251B__u2247_/* $VF was: spr┛≇ */(i2, k12, i13, k13);
            int i16 = 0;
            int i11 = k4;
            int l11 = l4;

            for (int k17 = i16; k17 < k1; k17 = i16) {
               aint[i15 + i16] = this.spr_u215E__u2247_/* $VF was: spr⅞≇ */(aint, i11, i2, k12, i13, k13, k9);
               int i20 = j15 + i16;
               j22 = this.spr_u215E__u2247_/* $VF was: spr⅞≇ */(aint, l11, i2, k12, i13, k13, k9);
               i16++;
               aint[i20] = j22;
               i11 += i2;
               l11 += i2;
            }

            this.spr_u2021__u2328_/* $VF was: spr‡⌨ */(aint, i15, aint, i14, j1, k12, i13);
            this.spr_u2021__u2328_/* $VF was: spr‡⌨ */(aint, j15, aint, i14, j1, k12, i13);
            i17 = j15;
         }

         int k15;
         int l15 = (k15 = i17 + k1) + l1;
         int j16 = 0;
         int j11 = i4 + j3;
         int i12 = j4 + j3;

         for (int l17 = j16; l17 < l1; l17 = j16) {
            aint[k15 + j16] = aint[j11];
            int j20 = l15 + j16;
            j22 = aint[i12];
            j16++;
            aint[j20] = j22;
            j11 += k2;
            i12 += k2;
         }

         this.spr_u2021__u2328_/* $VF was: spr‡⌨ */(aint, k15, aint, i14, j1 - 1, k12, i13);
         this.spr_u2021__u2328_/* $VF was: spr‡⌨ */(aint, l15, aint, i14, j1 - 1, k12, i13);
         j16 = 0;
         j11 = i4 + j3;
         i12 = j4 + j3;

         for (int i18 = j16; i18 < l1; i18 = j16) {
            int k16 = aint[i15 + (j16 << 1) + 0];
            int l9 = aint[i15 + (j16 << 1) + 1];
            int i10 = aint[j15 + (j16 << 1) + 0];
            int j10 = aint[j15 + (j16 << 1) + 1];
            int k10 = this.spr_uFE3C__u2328_/* $VF was: spr︼⌨ */(aint[k15 + j16], k13, k12, i13);
            int l10 = this.spr_uFE3C__u2328_/* $VF was: spr︼⌨ */(aint[l15 + j16], k13, k12, i13);
            aint[j11 + 0] = this.spr_uFE3C__u2328_/* $VF was: spr︼⌨ */(j10, k10, k12, i13);
            aint[j11 + k2] = this.spr_uFE3C__u2328_/* $VF was: spr︼⌨ */(i10, k10, k12, i13);
            aint[i12 + 0] = this.spr_uFE3C__u2328_/* $VF was: spr︼⌨ */(l9, l10, k12, i13);
            int k20 = i12 + k2;
            j22 = this.spr_uFE3C__u2328_/* $VF was: spr︼⌨ */(k16, l10, k12, i13);
            j16++;
            aint[k20] = j22;
            j11 += k2 << 1;
            i12 += k2 << 1;
         }

         this.spr_u2501__u2328_/* $VF was: spr━⌨ */(aint, i4 + j3, k2, aint, k14, j1, k12, i13);
         j22 = j4 + j3;
         j3++;
         this.spr_u2501__u2328_/* $VF was: spr━⌨ */(aint, j22, k2, aint, k14, j1, k12, i13);
      }

      this.spr_u222F__u2328_/* $VF was: spr∯⌨ */(aint, i4, k2, k2, k1, asprnyf, 1, aint, i5);
      this.spr_u222F__u2328_/* $VF was: spr∯⌨ */(aint, j4, k2, k2, k1, asprnyf, 1, aint, i5);
      sprmdg[] asprmdg5 = new sprmdg[k1];
      int k21 = 1;
      sprmdg[] asprmdg = asprmdg5;
      asprmdg5 = new sprmdg[k1];
      k21 = 1;
      sprmdg[] asprmdg1 = asprmdg5;
      asprmdg5 = new sprmdg[k1];
      k21 = 1;
      sprmdg[] asprmdg2 = asprmdg5;
      asprmdg5 = new sprmdg[k1];
      k21 = 1;
      sprmdg[] asprmdg3 = asprmdg5;
      asprmdg5 = new sprmdg[k1 >> 1];
      k21 = 1;
      sprmdg[] asprmdg4 = asprmdg5;
      int[] aint2 = new int[k1];
      k21 = 1;
      int[] aint1 = aint2;
      int l2 = i2 > 10 ? 10 : i2;
      this.spr_u2585__u2247_/* $VF was: spr▅≇ */(asprmdg2, 0, aint, k4 + i2 - l2, l2, i2, j1);
      this.spr_u2585__u2247_/* $VF was: spr▅≇ */(asprmdg3, 0, aint, l4 + i2 - l2, l2, i2, j1);
      int j5 = 31 * (i2 - l2);
      int k5 = this.spr_u2026_[l] - 6 * this.spr_u2018_[l];
      int l5 = this.spr_u2026_[l] + 6 * this.spr_u2018_[l];
      this.spr_u00A9_.spr_u2502__u2328_/* $VF was: spr│⌨ */(asprmdg2, 0, j1);
      this.spr_u00A9_.spr_u2502__u2328_/* $VF was: spr│⌨ */(asprmdg3, 0, j1);
      this.spr_u00A9_.spr_u232B__u2328_/* $VF was: spr⌫⌨ */(asprmdg4, 0, asprmdg2, 0, asprmdg3, 0, j1);
      this.spr_u00A9_.spr_uFE34__u2328_/* $VF was: spr︴⌨ */(asprmdg2, 0, j1);
      this.spr_u00A9_.spr_uFE34__u2328_/* $VF was: spr︴⌨ */(asprmdg3, 0, j1);
      int i3 = k2;
      int i6;
      int j6 = (i6 = 31 * k2) - k5;

      while (true) {
         l2 = i3 > 10 ? 10 : i3;
         int l12 = 31 * (i3 - l2);
         this.spr_u2585__u2247_/* $VF was: spr▅≇ */(asprmdg, 0, aint, i4 + i3 - l2, l2, k2, j1);
         this.spr_u2585__u2247_/* $VF was: spr▅≇ */(asprmdg1, 0, aint, j4 + i3 - l2, l2, k2, j1);
         this.spr_u00A9_.spr_u2502__u2328_/* $VF was: spr│⌨ */(asprmdg, 0, j1);
         this.spr_u00A9_.spr_u2502__u2328_/* $VF was: spr│⌨ */(asprmdg1, 0, j1);
         this.spr_u00A9_.spr_u215B__u2247_/* $VF was: spr⅛≇ */(asprmdg, 0, asprmdg2, 0, j1);
         this.spr_u00A9_.spr_u215B__u2247_/* $VF was: spr⅛≇ */(asprmdg1, 0, asprmdg3, 0, j1);
         this.spr_u00A9_.spr_u257C__u2247_/* $VF was: spr╼≇ */(asprmdg1, 0, asprmdg, 0, j1);
         this.spr_u00A9_.spr_u252A__u2328_/* $VF was: spr┪⌨ */(asprmdg1, 0, asprmdg4, 0, j1);
         this.spr_u00A9_.spr_u233B__u2328_/* $VF was: spr⌻⌨ */(asprmdg1, 0, j1);
         int j13;
         sprmdg sprmdgxx;
         sprzcg sprzcg;
         if ((j13 = j6 - l12 + j5) < 0) {
            j13 = -j13;
            sprzcg = this;
            sprmdgxx = this.spr_u203C_.spr_uFE3C_;
         } else {
            sprzcg = this;
            sprmdgxx = this.spr_u203C_.spr_u2022_;
         }

         sprmdg sprmdgx = sprzcg.spr_u203C_.spr_u2018_;

         for (int j18 = j13; j18 != 0; j18 = j13) {
            if ((j13 & 1) != 0) {
               sprmdgx = this.spr_u203C_.spr_u322E__u20DE__u2247_/* $VF was: spr㈮⃞≇ */(sprmdgx, sprmdgxx);
            }

            j13 >>= 1;
            sprmdgxx = this.spr_u203C_.spr_u2026__u2328_/* $VF was: spr…⌨ */(sprmdgxx);
         }

         for (int k18 = j3 = 0; k18 < k1; k18 = j3) {
            sprmdg sprmdgxx__local1237_20 = this.spr_u203C_.spr_u322E__u20DE__u2247_/* $VF was: spr㈮⃞≇ */(asprmdg1[j3], sprmdgx);
            if (!this.spr_u203C_.spr_u00A9__u2328_/* $VF was: spr©⌨ */(this.spr_u203C_.spr_u2013_, sprmdgxx__local1237_20) || !this.spr_u203C_.spr_u00A9__u2328_/* $VF was: spr©⌨ */(sprmdgxx__local1237_20, this.spr_u203C_.spr_u00A7_)) {
               return 0;
            }

            int l20 = j3;
            k21 = (int)this.spr_u203C_.spr_u2544__u2247_/* $VF was: spr╄≇ */(sprmdgxx__local1237_20);
            j3++;
            aint1[l20] = k21;
         }

         int l14 = j6 / 31;
         int j14 = j6 % 31;
         int l18;
         if (l <= 4) {
            l18 = j6;
            this.spr_u215F__u2247_/* $VF was: spr⅟≇ */(aint, i4, i3, k2, aint, k4, i2, i2, aint1, 0, l14, j14, j1, aint, i5);
            this.spr_u215F__u2247_/* $VF was: spr⅟≇ */(aint, j4, i3, k2, aint, l4, i2, i2, aint1, 0, l14, j14, j1, aint, i5);
         } else {
            this.spr_u2447__u2328_/* $VF was: spr⑇⌨ */(aint, i4, i3, k2, aint, k4, i2, i2, aint1, 0, l14, j14, j1);
            this.spr_u2447__u2328_/* $VF was: spr⑇⌨ */(aint, j4, i3, k2, aint, l4, i2, i2, aint1, 0, l14, j14, j1);
            l18 = j6;
         }

         int l13;
         if ((l13 = l18 + l5 + 10) < i6) {
            i6 = l13;
            if (i3 * 31 >= i6 + 31) {
               i3--;
            }
         }

         if (j6 <= 0) {
            if (i3 < i2) {
               for (int i19 = j3 = 0; i19 < k1; i19 = j3) {
                  j13 = -(aint[i4 + i3 - 1] >>> 30) >>> 1;

                  for (int j19 = l12 = i3; j19 < i2; j19 = l12) {
                     int i21 = i4 + l12;
                     l12++;
                     aint[i21] = j13;
                  }

                  j13 = -(aint[j4 + i3 - 1] >>> 30) >>> 1;

                  for (int k19 = l12 = i3; k19 < i2; k19 = l12) {
                     int j21 = j4 + l12;
                     l12++;
                     aint[j21] = j13;
                  }

                  j3++;
                  i4 += k2;
                  j4 += k2;
               }
            }

            j3 = 0;
            int k11 = i1;
            int j12 = i1;

            for (int l19 = j3; l19 < k1 << 1; l19 = j3) {
               j3++;
               System.arraycopy(aint, j12, aint, k11, i2);
               k11 += i2;
               j12 += k2;
            }

            return 1;
         }

         j6 -= 25;
         if (j6 < 0) {
            j6 = 0;
         }
      }
   }

   public int spr_u215C__u2247_/* $VF was: spr⅜≇ */(sprnvf sprnvf, int i) {
      int k = 1 << 10 - i;
      int l = 0;

      int j;
      for (int i3 = j = 0; i3 < k; i3 = j) {
         long i1;
         int i2 = (int)((i1 = this.spr_u2247__u2328_/* $VF was: spr≇⌨ */(sprnvf)) >>> 63);
         long k2;
         int j1 = (int)((k2 = i1 & Long.MAX_VALUE) - this.spr_u201C_[0] >>> 63);
         int k1 = 0;
         i1 = this.spr_u2247__u2328_/* $VF was: spr≇⌨ */(sprnvf) & Long.MAX_VALUE;

         int l1;
         for (int l2 = l1 = 1; l2 < this.spr_u201C_.length; l2 = l1) {
            int j2 = (int)(i1 - this.spr_u201C_[l1] >>> 63) ^ 1;
            k1 |= l1 & -(j2 & (j1 ^ 1));
            l1++;
            j1 |= j2;
         }

         k1 = (k1 ^ -i2) + i2;
         j++;
         l += k1;
      }

      return l;
   }

   public void spr_u2517__u2328_/* $VF was: spr┗⌨ */(int[] aint, int i, int j, int[] aint1, int k, int l) {
      int j1 = 0;

      int i1;
      for (int l2 = i1 = 0; l2 < j; l2 = i1) {
         l2 = aint[i + i1] - aint1[k + i1] - j1;
         i1++;
         j1 = l2 >>> 31;
      }

      int k1 = -l >>> 1;
      int l1 = -(l | 1 - j1);
      j1 = l;

      for (int k2 = i1 = 0; k2 < j; k2 = i1) {
         int i2 = aint[i + i1];
         int j2 = (aint1[k + i1] ^ k1) & l1;
         i2 = i2 - j2 - j1;
         aint[i + i1] = i2 & 2147483647;
         i1++;
         j1 = i2 >>> 31;
      }
   }

   public void spr_u251A__u2328_/* $VF was: spr┚⌨ */(int[] aint, int i, int[] aint1, int j, int k, int l) {
      int j1 = 0;

      int i1;
      for (int i2 = i1 = 0; i2 < k; i2 = i1) {
         int k1 = aint[i + i1];
         long l1 = this.spr_u253F__u224B_/* $VF was: spr┿≋ */(aint1[j + i1]) * this.spr_u253F__u224B_/* $VF was: spr┿≋ */(l)
            + this.spr_u253F__u224B_/* $VF was: spr┿≋ */(k1)
            + this.spr_u253F__u224B_/* $VF was: spr┿≋ */(j1);
         aint[i + i1] = (int)l1 & 2147483647;
         i1++;
         j1 = (int)(l1 >>> 31);
      }

      aint[i + k] = j1;
   }

   public int spr_u2527__u2328_/* $VF was: spr┧⌨ */(int[] aint, int i) {
      int j;
      int k = j = aint[i + 0];
      return k | (k & 1073741824) << 1;
   }

   public int spr_uFE3C__u2328_/* $VF was: spr︼⌨ */(int i, int j, int k, int l) {
      long i1;
      long j1 = ((i1 = this.spr_u253F__u224B_/* $VF was: spr┿≋ */(i) * this.spr_u253F__u224B_/* $VF was: spr┿≋ */(j)) * l & this.spr_u253F__u224B_/* $VF was: spr┿≋ */(Integer.MAX_VALUE)) * k;
      int k1 = (int)(i1 + j1 >>> 31) - k;
      int l1;
      return l1 = k1 + (k & -(k1 >>> 31));
   }

   public sprzcg() {
      short[] ashort = new short[1024];
      boolean flag2 = true;
      ashort[0] = 0;
      ashort[1] = 512;
      ashort[2] = 256;
      ashort[3] = 768;
      ashort[4] = 128;
      ashort[5] = 640;
      ashort[6] = 384;
      ashort[7] = 896;
      ashort[8] = 64;
      ashort[9] = 576;
      ashort[10] = 320;
      ashort[11] = 832;
      ashort[12] = 192;
      ashort[13] = 704;
      ashort[14] = 448;
      ashort[15] = 960;
      ashort[16] = 32;
      ashort[17] = 544;
      ashort[18] = 288;
      ashort[19] = 800;
      ashort[20] = 160;
      ashort[21] = 672;
      ashort[22] = 416;
      ashort[23] = 928;
      ashort[24] = 96;
      ashort[25] = 608;
      ashort[26] = 352;
      ashort[27] = 864;
      ashort[28] = 224;
      ashort[29] = 736;
      ashort[30] = 480;
      ashort[31] = 992;
      ashort[32] = 16;
      ashort[33] = 528;
      ashort[34] = 272;
      ashort[35] = 784;
      ashort[36] = 144;
      ashort[37] = 656;
      ashort[38] = 400;
      ashort[39] = 912;
      ashort[40] = 80;
      ashort[41] = 592;
      ashort[42] = 336;
      ashort[43] = 848;
      ashort[44] = 208;
      ashort[45] = 720;
      ashort[46] = 464;
      ashort[47] = 976;
      ashort[48] = 48;
      ashort[49] = 560;
      ashort[50] = 304;
      ashort[51] = 816;
      ashort[52] = 176;
      ashort[53] = 688;
      ashort[54] = 432;
      ashort[55] = 944;
      ashort[56] = 112;
      ashort[57] = 624;
      ashort[58] = 368;
      ashort[59] = 880;
      ashort[60] = 240;
      ashort[61] = 752;
      ashort[62] = 496;
      ashort[63] = 1008;
      ashort[64] = 8;
      ashort[65] = 520;
      ashort[66] = 264;
      ashort[67] = 776;
      ashort[68] = 136;
      ashort[69] = 648;
      ashort[70] = 392;
      ashort[71] = 904;
      ashort[72] = 72;
      ashort[73] = 584;
      ashort[74] = 328;
      ashort[75] = 840;
      ashort[76] = 200;
      ashort[77] = 712;
      ashort[78] = 456;
      ashort[79] = 968;
      ashort[80] = 40;
      ashort[81] = 552;
      ashort[82] = 296;
      ashort[83] = 808;
      ashort[84] = 168;
      ashort[85] = 680;
      ashort[86] = 424;
      ashort[87] = 936;
      ashort[88] = 104;
      ashort[89] = 616;
      ashort[90] = 360;
      ashort[91] = 872;
      ashort[92] = 232;
      ashort[93] = 744;
      ashort[94] = 488;
      ashort[95] = 1000;
      ashort[96] = 24;
      ashort[97] = 536;
      ashort[98] = 280;
      ashort[99] = 792;
      ashort[100] = 152;
      ashort[101] = 664;
      ashort[102] = 408;
      ashort[103] = 920;
      ashort[104] = 88;
      ashort[105] = 600;
      ashort[106] = 344;
      ashort[107] = 856;
      ashort[108] = 216;
      ashort[109] = 728;
      ashort[110] = 472;
      ashort[111] = 984;
      ashort[112] = 56;
      ashort[113] = 568;
      ashort[114] = 312;
      ashort[115] = 824;
      ashort[116] = 184;
      ashort[117] = 696;
      ashort[118] = 440;
      ashort[119] = 952;
      ashort[120] = 120;
      ashort[121] = 632;
      ashort[122] = 376;
      ashort[123] = 888;
      ashort[124] = 248;
      ashort[125] = 760;
      ashort[126] = 504;
      ashort[127] = 1016;
      ashort[128] = 4;
      ashort[129] = 516;
      ashort[130] = 260;
      ashort[131] = 772;
      ashort[132] = 132;
      ashort[133] = 644;
      ashort[134] = 388;
      ashort[135] = 900;
      ashort[136] = 68;
      ashort[137] = 580;
      ashort[138] = 324;
      ashort[139] = 836;
      ashort[140] = 196;
      ashort[141] = 708;
      ashort[142] = 452;
      ashort[143] = 964;
      ashort[144] = 36;
      ashort[145] = 548;
      ashort[146] = 292;
      ashort[147] = 804;
      ashort[148] = 164;
      ashort[149] = 676;
      ashort[150] = 420;
      ashort[151] = 932;
      ashort[152] = 100;
      ashort[153] = 612;
      ashort[154] = 356;
      ashort[155] = 868;
      ashort[156] = 228;
      ashort[157] = 740;
      ashort[158] = 484;
      ashort[159] = 996;
      ashort[160] = 20;
      ashort[161] = 532;
      ashort[162] = 276;
      ashort[163] = 788;
      ashort[164] = 148;
      ashort[165] = 660;
      ashort[166] = 404;
      ashort[167] = 916;
      ashort[168] = 84;
      ashort[169] = 596;
      ashort[170] = 340;
      ashort[171] = 852;
      ashort[172] = 212;
      ashort[173] = 724;
      ashort[174] = 468;
      ashort[175] = 980;
      ashort[176] = 52;
      ashort[177] = 564;
      ashort[178] = 308;
      ashort[179] = 820;
      ashort[180] = 180;
      ashort[181] = 692;
      ashort[182] = 436;
      ashort[183] = 948;
      ashort[184] = 116;
      ashort[185] = 628;
      ashort[186] = 372;
      ashort[187] = 884;
      ashort[188] = 244;
      ashort[189] = 756;
      ashort[190] = 500;
      ashort[191] = 1012;
      ashort[192] = 12;
      ashort[193] = 524;
      ashort[194] = 268;
      ashort[195] = 780;
      ashort[196] = 140;
      ashort[197] = 652;
      ashort[198] = 396;
      ashort[199] = 908;
      ashort[200] = 76;
      ashort[201] = 588;
      ashort[202] = 332;
      ashort[203] = 844;
      ashort[204] = 204;
      ashort[205] = 716;
      ashort[206] = 460;
      ashort[207] = 972;
      ashort[208] = 44;
      ashort[209] = 556;
      ashort[210] = 300;
      ashort[211] = 812;
      ashort[212] = 172;
      ashort[213] = 684;
      ashort[214] = 428;
      ashort[215] = 940;
      ashort[216] = 108;
      ashort[217] = 620;
      ashort[218] = 364;
      ashort[219] = 876;
      ashort[220] = 236;
      ashort[221] = 748;
      ashort[222] = 492;
      ashort[223] = 1004;
      ashort[224] = 28;
      ashort[225] = 540;
      ashort[226] = 284;
      ashort[227] = 796;
      ashort[228] = 156;
      ashort[229] = 668;
      ashort[230] = 412;
      ashort[231] = 924;
      ashort[232] = 92;
      ashort[233] = 604;
      ashort[234] = 348;
      ashort[235] = 860;
      ashort[236] = 220;
      ashort[237] = 732;
      ashort[238] = 476;
      ashort[239] = 988;
      ashort[240] = 60;
      ashort[241] = 572;
      ashort[242] = 316;
      ashort[243] = 828;
      ashort[244] = 188;
      ashort[245] = 700;
      ashort[246] = 444;
      ashort[247] = 956;
      ashort[248] = 124;
      ashort[249] = 636;
      ashort[250] = 380;
      ashort[251] = 892;
      ashort[252] = 252;
      ashort[253] = 764;
      ashort[254] = 508;
      ashort[255] = 1020;
      ashort[256] = 2;
      ashort[257] = 514;
      ashort[258] = 258;
      ashort[259] = 770;
      ashort[260] = 130;
      ashort[261] = 642;
      ashort[262] = 386;
      ashort[263] = 898;
      ashort[264] = 66;
      ashort[265] = 578;
      ashort[266] = 322;
      ashort[267] = 834;
      ashort[268] = 194;
      ashort[269] = 706;
      ashort[270] = 450;
      ashort[271] = 962;
      ashort[272] = 34;
      ashort[273] = 546;
      ashort[274] = 290;
      ashort[275] = 802;
      ashort[276] = 162;
      ashort[277] = 674;
      ashort[278] = 418;
      ashort[279] = 930;
      ashort[280] = 98;
      ashort[281] = 610;
      ashort[282] = 354;
      ashort[283] = 866;
      ashort[284] = 226;
      ashort[285] = 738;
      ashort[286] = 482;
      ashort[287] = 994;
      ashort[288] = 18;
      ashort[289] = 530;
      ashort[290] = 274;
      ashort[291] = 786;
      ashort[292] = 146;
      ashort[293] = 658;
      ashort[294] = 402;
      ashort[295] = 914;
      ashort[296] = 82;
      ashort[297] = 594;
      ashort[298] = 338;
      ashort[299] = 850;
      ashort[300] = 210;
      ashort[301] = 722;
      ashort[302] = 466;
      ashort[303] = 978;
      ashort[304] = 50;
      ashort[305] = 562;
      ashort[306] = 306;
      ashort[307] = 818;
      ashort[308] = 178;
      ashort[309] = 690;
      ashort[310] = 434;
      ashort[311] = 946;
      ashort[312] = 114;
      ashort[313] = 626;
      ashort[314] = 370;
      ashort[315] = 882;
      ashort[316] = 242;
      ashort[317] = 754;
      ashort[318] = 498;
      ashort[319] = 1010;
      ashort[320] = 10;
      ashort[321] = 522;
      ashort[322] = 266;
      ashort[323] = 778;
      ashort[324] = 138;
      ashort[325] = 650;
      ashort[326] = 394;
      ashort[327] = 906;
      ashort[328] = 74;
      ashort[329] = 586;
      ashort[330] = 330;
      ashort[331] = 842;
      ashort[332] = 202;
      ashort[333] = 714;
      ashort[334] = 458;
      ashort[335] = 970;
      ashort[336] = 42;
      ashort[337] = 554;
      ashort[338] = 298;
      ashort[339] = 810;
      ashort[340] = 170;
      ashort[341] = 682;
      ashort[342] = 426;
      ashort[343] = 938;
      ashort[344] = 106;
      ashort[345] = 618;
      ashort[346] = 362;
      ashort[347] = 874;
      ashort[348] = 234;
      ashort[349] = 746;
      ashort[350] = 490;
      ashort[351] = 1002;
      ashort[352] = 26;
      ashort[353] = 538;
      ashort[354] = 282;
      ashort[355] = 794;
      ashort[356] = 154;
      ashort[357] = 666;
      ashort[358] = 410;
      ashort[359] = 922;
      ashort[360] = 90;
      ashort[361] = 602;
      ashort[362] = 346;
      ashort[363] = 858;
      ashort[364] = 218;
      ashort[365] = 730;
      ashort[366] = 474;
      ashort[367] = 986;
      ashort[368] = 58;
      ashort[369] = 570;
      ashort[370] = 314;
      ashort[371] = 826;
      ashort[372] = 186;
      ashort[373] = 698;
      ashort[374] = 442;
      ashort[375] = 954;
      ashort[376] = 122;
      ashort[377] = 634;
      ashort[378] = 378;
      ashort[379] = 890;
      ashort[380] = 250;
      ashort[381] = 762;
      ashort[382] = 506;
      ashort[383] = 1018;
      ashort[384] = 6;
      ashort[385] = 518;
      ashort[386] = 262;
      ashort[387] = 774;
      ashort[388] = 134;
      ashort[389] = 646;
      ashort[390] = 390;
      ashort[391] = 902;
      ashort[392] = 70;
      ashort[393] = 582;
      ashort[394] = 326;
      ashort[395] = 838;
      ashort[396] = 198;
      ashort[397] = 710;
      ashort[398] = 454;
      ashort[399] = 966;
      ashort[400] = 38;
      ashort[401] = 550;
      ashort[402] = 294;
      ashort[403] = 806;
      ashort[404] = 166;
      ashort[405] = 678;
      ashort[406] = 422;
      ashort[407] = 934;
      ashort[408] = 102;
      ashort[409] = 614;
      ashort[410] = 358;
      ashort[411] = 870;
      ashort[412] = 230;
      ashort[413] = 742;
      ashort[414] = 486;
      ashort[415] = 998;
      ashort[416] = 22;
      ashort[417] = 534;
      ashort[418] = 278;
      ashort[419] = 790;
      ashort[420] = 150;
      ashort[421] = 662;
      ashort[422] = 406;
      ashort[423] = 918;
      ashort[424] = 86;
      ashort[425] = 598;
      ashort[426] = 342;
      ashort[427] = 854;
      ashort[428] = 214;
      ashort[429] = 726;
      ashort[430] = 470;
      ashort[431] = 982;
      ashort[432] = 54;
      ashort[433] = 566;
      ashort[434] = 310;
      ashort[435] = 822;
      ashort[436] = 182;
      ashort[437] = 694;
      ashort[438] = 438;
      ashort[439] = 950;
      ashort[440] = 118;
      ashort[441] = 630;
      ashort[442] = 374;
      ashort[443] = 886;
      ashort[444] = 246;
      ashort[445] = 758;
      ashort[446] = 502;
      ashort[447] = 1014;
      ashort[448] = 14;
      ashort[449] = 526;
      ashort[450] = 270;
      ashort[451] = 782;
      ashort[452] = 142;
      ashort[453] = 654;
      ashort[454] = 398;
      ashort[455] = 910;
      ashort[456] = 78;
      ashort[457] = 590;
      ashort[458] = 334;
      ashort[459] = 846;
      ashort[460] = 206;
      ashort[461] = 718;
      ashort[462] = 462;
      ashort[463] = 974;
      ashort[464] = 46;
      ashort[465] = 558;
      ashort[466] = 302;
      ashort[467] = 814;
      ashort[468] = 174;
      ashort[469] = 686;
      ashort[470] = 430;
      ashort[471] = 942;
      ashort[472] = 110;
      ashort[473] = 622;
      ashort[474] = 366;
      ashort[475] = 878;
      ashort[476] = 238;
      ashort[477] = 750;
      ashort[478] = 494;
      ashort[479] = 1006;
      ashort[480] = 30;
      ashort[481] = 542;
      ashort[482] = 286;
      ashort[483] = 798;
      ashort[484] = 158;
      ashort[485] = 670;
      ashort[486] = 414;
      ashort[487] = 926;
      ashort[488] = 94;
      ashort[489] = 606;
      ashort[490] = 350;
      ashort[491] = 862;
      ashort[492] = 222;
      ashort[493] = 734;
      ashort[494] = 478;
      ashort[495] = 990;
      ashort[496] = 62;
      ashort[497] = 574;
      ashort[498] = 318;
      ashort[499] = 830;
      ashort[500] = 190;
      ashort[501] = 702;
      ashort[502] = 446;
      ashort[503] = 958;
      ashort[504] = 126;
      ashort[505] = 638;
      ashort[506] = 382;
      ashort[507] = 894;
      ashort[508] = 254;
      ashort[509] = 766;
      ashort[510] = 510;
      ashort[511] = 1022;
      ashort[512] = 1;
      ashort[513] = 513;
      ashort[514] = 257;
      ashort[515] = 769;
      ashort[516] = 129;
      ashort[517] = 641;
      ashort[518] = 385;
      ashort[519] = 897;
      ashort[520] = 65;
      ashort[521] = 577;
      ashort[522] = 321;
      ashort[523] = 833;
      ashort[524] = 193;
      ashort[525] = 705;
      ashort[526] = 449;
      ashort[527] = 961;
      ashort[528] = 33;
      ashort[529] = 545;
      ashort[530] = 289;
      ashort[531] = 801;
      ashort[532] = 161;
      ashort[533] = 673;
      ashort[534] = 417;
      ashort[535] = 929;
      ashort[536] = 97;
      ashort[537] = 609;
      ashort[538] = 353;
      ashort[539] = 865;
      ashort[540] = 225;
      ashort[541] = 737;
      ashort[542] = 481;
      ashort[543] = 993;
      ashort[544] = 17;
      ashort[545] = 529;
      ashort[546] = 273;
      ashort[547] = 785;
      ashort[548] = 145;
      ashort[549] = 657;
      ashort[550] = 401;
      ashort[551] = 913;
      ashort[552] = 81;
      ashort[553] = 593;
      ashort[554] = 337;
      ashort[555] = 849;
      ashort[556] = 209;
      ashort[557] = 721;
      ashort[558] = 465;
      ashort[559] = 977;
      ashort[560] = 49;
      ashort[561] = 561;
      ashort[562] = 305;
      ashort[563] = 817;
      ashort[564] = 177;
      ashort[565] = 689;
      ashort[566] = 433;
      ashort[567] = 945;
      ashort[568] = 113;
      ashort[569] = 625;
      ashort[570] = 369;
      ashort[571] = 881;
      ashort[572] = 241;
      ashort[573] = 753;
      ashort[574] = 497;
      ashort[575] = 1009;
      ashort[576] = 9;
      ashort[577] = 521;
      ashort[578] = 265;
      ashort[579] = 777;
      ashort[580] = 137;
      ashort[581] = 649;
      ashort[582] = 393;
      ashort[583] = 905;
      ashort[584] = 73;
      ashort[585] = 585;
      ashort[586] = 329;
      ashort[587] = 841;
      ashort[588] = 201;
      ashort[589] = 713;
      ashort[590] = 457;
      ashort[591] = 969;
      ashort[592] = 41;
      ashort[593] = 553;
      ashort[594] = 297;
      ashort[595] = 809;
      ashort[596] = 169;
      ashort[597] = 681;
      ashort[598] = 425;
      ashort[599] = 937;
      ashort[600] = 105;
      ashort[601] = 617;
      ashort[602] = 361;
      ashort[603] = 873;
      ashort[604] = 233;
      ashort[605] = 745;
      ashort[606] = 489;
      ashort[607] = 1001;
      ashort[608] = 25;
      ashort[609] = 537;
      ashort[610] = 281;
      ashort[611] = 793;
      ashort[612] = 153;
      ashort[613] = 665;
      ashort[614] = 409;
      ashort[615] = 921;
      ashort[616] = 89;
      ashort[617] = 601;
      ashort[618] = 345;
      ashort[619] = 857;
      ashort[620] = 217;
      ashort[621] = 729;
      ashort[622] = 473;
      ashort[623] = 985;
      ashort[624] = 57;
      ashort[625] = 569;
      ashort[626] = 313;
      ashort[627] = 825;
      ashort[628] = 185;
      ashort[629] = 697;
      ashort[630] = 441;
      ashort[631] = 953;
      ashort[632] = 121;
      ashort[633] = 633;
      ashort[634] = 377;
      ashort[635] = 889;
      ashort[636] = 249;
      ashort[637] = 761;
      ashort[638] = 505;
      ashort[639] = 1017;
      ashort[640] = 5;
      ashort[641] = 517;
      ashort[642] = 261;
      ashort[643] = 773;
      ashort[644] = 133;
      ashort[645] = 645;
      ashort[646] = 389;
      ashort[647] = 901;
      ashort[648] = 69;
      ashort[649] = 581;
      ashort[650] = 325;
      ashort[651] = 837;
      ashort[652] = 197;
      ashort[653] = 709;
      ashort[654] = 453;
      ashort[655] = 965;
      ashort[656] = 37;
      ashort[657] = 549;
      ashort[658] = 293;
      ashort[659] = 805;
      ashort[660] = 165;
      ashort[661] = 677;
      ashort[662] = 421;
      ashort[663] = 933;
      ashort[664] = 101;
      ashort[665] = 613;
      ashort[666] = 357;
      ashort[667] = 869;
      ashort[668] = 229;
      ashort[669] = 741;
      ashort[670] = 485;
      ashort[671] = 997;
      ashort[672] = 21;
      ashort[673] = 533;
      ashort[674] = 277;
      ashort[675] = 789;
      ashort[676] = 149;
      ashort[677] = 661;
      ashort[678] = 405;
      ashort[679] = 917;
      ashort[680] = 85;
      ashort[681] = 597;
      ashort[682] = 341;
      ashort[683] = 853;
      ashort[684] = 213;
      ashort[685] = 725;
      ashort[686] = 469;
      ashort[687] = 981;
      ashort[688] = 53;
      ashort[689] = 565;
      ashort[690] = 309;
      ashort[691] = 821;
      ashort[692] = 181;
      ashort[693] = 693;
      ashort[694] = 437;
      ashort[695] = 949;
      ashort[696] = 117;
      ashort[697] = 629;
      ashort[698] = 373;
      ashort[699] = 885;
      ashort[700] = 245;
      ashort[701] = 757;
      ashort[702] = 501;
      ashort[703] = 1013;
      ashort[704] = 13;
      ashort[705] = 525;
      ashort[706] = 269;
      ashort[707] = 781;
      ashort[708] = 141;
      ashort[709] = 653;
      ashort[710] = 397;
      ashort[711] = 909;
      ashort[712] = 77;
      ashort[713] = 589;
      ashort[714] = 333;
      ashort[715] = 845;
      ashort[716] = 205;
      ashort[717] = 717;
      ashort[718] = 461;
      ashort[719] = 973;
      ashort[720] = 45;
      ashort[721] = 557;
      ashort[722] = 301;
      ashort[723] = 813;
      ashort[724] = 173;
      ashort[725] = 685;
      ashort[726] = 429;
      ashort[727] = 941;
      ashort[728] = 109;
      ashort[729] = 621;
      ashort[730] = 365;
      ashort[731] = 877;
      ashort[732] = 237;
      ashort[733] = 749;
      ashort[734] = 493;
      ashort[735] = 1005;
      ashort[736] = 29;
      ashort[737] = 541;
      ashort[738] = 285;
      ashort[739] = 797;
      ashort[740] = 157;
      ashort[741] = 669;
      ashort[742] = 413;
      ashort[743] = 925;
      ashort[744] = 93;
      ashort[745] = 605;
      ashort[746] = 349;
      ashort[747] = 861;
      ashort[748] = 221;
      ashort[749] = 733;
      ashort[750] = 477;
      ashort[751] = 989;
      ashort[752] = 61;
      ashort[753] = 573;
      ashort[754] = 317;
      ashort[755] = 829;
      ashort[756] = 189;
      ashort[757] = 701;
      ashort[758] = 445;
      ashort[759] = 957;
      ashort[760] = 125;
      ashort[761] = 637;
      ashort[762] = 381;
      ashort[763] = 893;
      ashort[764] = 253;
      ashort[765] = 765;
      ashort[766] = 509;
      ashort[767] = 1021;
      ashort[768] = 3;
      ashort[769] = 515;
      ashort[770] = 259;
      ashort[771] = 771;
      ashort[772] = 131;
      ashort[773] = 643;
      ashort[774] = 387;
      ashort[775] = 899;
      ashort[776] = 67;
      ashort[777] = 579;
      ashort[778] = 323;
      ashort[779] = 835;
      ashort[780] = 195;
      ashort[781] = 707;
      ashort[782] = 451;
      ashort[783] = 963;
      ashort[784] = 35;
      ashort[785] = 547;
      ashort[786] = 291;
      ashort[787] = 803;
      ashort[788] = 163;
      ashort[789] = 675;
      ashort[790] = 419;
      ashort[791] = 931;
      ashort[792] = 99;
      ashort[793] = 611;
      ashort[794] = 355;
      ashort[795] = 867;
      ashort[796] = 227;
      ashort[797] = 739;
      ashort[798] = 483;
      ashort[799] = 995;
      ashort[800] = 19;
      ashort[801] = 531;
      ashort[802] = 275;
      ashort[803] = 787;
      ashort[804] = 147;
      ashort[805] = 659;
      ashort[806] = 403;
      ashort[807] = 915;
      ashort[808] = 83;
      ashort[809] = 595;
      ashort[810] = 339;
      ashort[811] = 851;
      ashort[812] = 211;
      ashort[813] = 723;
      ashort[814] = 467;
      ashort[815] = 979;
      ashort[816] = 51;
      ashort[817] = 563;
      ashort[818] = 307;
      ashort[819] = 819;
      ashort[820] = 179;
      ashort[821] = 691;
      ashort[822] = 435;
      ashort[823] = 947;
      ashort[824] = 115;
      ashort[825] = 627;
      ashort[826] = 371;
      ashort[827] = 883;
      ashort[828] = 243;
      ashort[829] = 755;
      ashort[830] = 499;
      ashort[831] = 1011;
      ashort[832] = 11;
      ashort[833] = 523;
      ashort[834] = 267;
      ashort[835] = 779;
      ashort[836] = 139;
      ashort[837] = 651;
      ashort[838] = 395;
      ashort[839] = 907;
      ashort[840] = 75;
      ashort[841] = 587;
      ashort[842] = 331;
      ashort[843] = 843;
      ashort[844] = 203;
      ashort[845] = 715;
      ashort[846] = 459;
      ashort[847] = 971;
      ashort[848] = 43;
      ashort[849] = 555;
      ashort[850] = 299;
      ashort[851] = 811;
      ashort[852] = 171;
      ashort[853] = 683;
      ashort[854] = 427;
      ashort[855] = 939;
      ashort[856] = 107;
      ashort[857] = 619;
      ashort[858] = 363;
      ashort[859] = 875;
      ashort[860] = 235;
      ashort[861] = 747;
      ashort[862] = 491;
      ashort[863] = 1003;
      ashort[864] = 27;
      ashort[865] = 539;
      ashort[866] = 283;
      ashort[867] = 795;
      ashort[868] = 155;
      ashort[869] = 667;
      ashort[870] = 411;
      ashort[871] = 923;
      ashort[872] = 91;
      ashort[873] = 603;
      ashort[874] = 347;
      ashort[875] = 859;
      ashort[876] = 219;
      ashort[877] = 731;
      ashort[878] = 475;
      ashort[879] = 987;
      ashort[880] = 59;
      ashort[881] = 571;
      ashort[882] = 315;
      ashort[883] = 827;
      ashort[884] = 187;
      ashort[885] = 699;
      ashort[886] = 443;
      ashort[887] = 955;
      ashort[888] = 123;
      ashort[889] = 635;
      ashort[890] = 379;
      ashort[891] = 891;
      ashort[892] = 251;
      ashort[893] = 763;
      ashort[894] = 507;
      ashort[895] = 1019;
      ashort[896] = 7;
      ashort[897] = 519;
      ashort[898] = 263;
      ashort[899] = 775;
      ashort[900] = 135;
      ashort[901] = 647;
      ashort[902] = 391;
      ashort[903] = 903;
      ashort[904] = 71;
      ashort[905] = 583;
      ashort[906] = 327;
      ashort[907] = 839;
      ashort[908] = 199;
      ashort[909] = 711;
      ashort[910] = 455;
      ashort[911] = 967;
      ashort[912] = 39;
      ashort[913] = 551;
      ashort[914] = 295;
      ashort[915] = 807;
      ashort[916] = 167;
      ashort[917] = 679;
      ashort[918] = 423;
      ashort[919] = 935;
      ashort[920] = 103;
      ashort[921] = 615;
      ashort[922] = 359;
      ashort[923] = 871;
      ashort[924] = 231;
      ashort[925] = 743;
      ashort[926] = 487;
      ashort[927] = 999;
      ashort[928] = 23;
      ashort[929] = 535;
      ashort[930] = 279;
      ashort[931] = 791;
      ashort[932] = 151;
      ashort[933] = 663;
      ashort[934] = 407;
      ashort[935] = 919;
      ashort[936] = 87;
      ashort[937] = 599;
      ashort[938] = 343;
      ashort[939] = 855;
      ashort[940] = 215;
      ashort[941] = 727;
      ashort[942] = 471;
      ashort[943] = 983;
      ashort[944] = 55;
      ashort[945] = 567;
      ashort[946] = 311;
      ashort[947] = 823;
      ashort[948] = 183;
      ashort[949] = 695;
      ashort[950] = 439;
      ashort[951] = 951;
      ashort[952] = 119;
      ashort[953] = 631;
      ashort[954] = 375;
      ashort[955] = 887;
      ashort[956] = 247;
      ashort[957] = 759;
      ashort[958] = 503;
      ashort[959] = 1015;
      ashort[960] = 15;
      ashort[961] = 527;
      ashort[962] = 271;
      ashort[963] = 783;
      ashort[964] = 143;
      ashort[965] = 655;
      ashort[966] = 399;
      ashort[967] = 911;
      ashort[968] = 79;
      ashort[969] = 591;
      ashort[970] = 335;
      ashort[971] = 847;
      ashort[972] = 207;
      ashort[973] = 719;
      ashort[974] = 463;
      ashort[975] = 975;
      ashort[976] = 47;
      ashort[977] = 559;
      ashort[978] = 303;
      ashort[979] = 815;
      ashort[980] = 175;
      ashort[981] = 687;
      ashort[982] = 431;
      ashort[983] = 943;
      ashort[984] = 111;
      ashort[985] = 623;
      ashort[986] = 367;
      ashort[987] = 879;
      ashort[988] = 239;
      ashort[989] = 751;
      ashort[990] = 495;
      ashort[991] = 1007;
      ashort[992] = 31;
      ashort[993] = 543;
      ashort[994] = 287;
      ashort[995] = 799;
      ashort[996] = 159;
      ashort[997] = 671;
      ashort[998] = 415;
      ashort[999] = 927;
      ashort[1000] = 95;
      ashort[1001] = 607;
      ashort[1002] = 351;
      ashort[1003] = 863;
      ashort[1004] = 223;
      ashort[1005] = 735;
      ashort[1006] = 479;
      ashort[1007] = 991;
      ashort[1008] = 63;
      ashort[1009] = 575;
      ashort[1010] = 319;
      ashort[1011] = 831;
      ashort[1012] = 191;
      ashort[1013] = 703;
      ashort[1014] = 447;
      ashort[1015] = 959;
      ashort[1016] = 127;
      ashort[1017] = 639;
      ashort[1018] = 383;
      ashort[1019] = 895;
      ashort[1020] = 255;
      ashort[1021] = 767;
      ashort[1022] = 511;
      ashort[1023] = 1023;
      this.spr_u2031_ = ashort;
      long[] along = new long[27];
      boolean flag4 = true;
      along[0] = 1283868770400643928L;
      along[1] = 6416574995475331444L;
      along[2] = 4078260278032692663L;
      along[3] = 2353523259288686585L;
      along[4] = 1227179971273316331L;
      along[5] = 575931623374121527L;
      along[6] = 242543240509105209L;
      along[7] = 91437049221049666L;
      along[8] = 30799446349977173L;
      along[9] = 9255276791179340L;
      along[10] = 2478152334826140L;
      along[11] = 590642893610164L;
      along[12] = 125206034929641L;
      along[13] = 23590435911403L;
      along[14] = 3948334035941L;
      along[15] = 586753615614L;
      along[16] = 77391054539L;
      along[17] = 9056793210L;
      along[18] = 940121950L;
      along[19] = 86539696L;
      along[20] = 7062824L;
      along[21] = 510971L;
      along[22] = 32764L;
      along[23] = 1862L;
      along[24] = 94L;
      along[25] = 4L;
      along[26] = 0L;
      this.spr_u201C_ = along;
      this.spr_u2022_ = new int[]{1, 1, 2, 2, 4, 7, 14, 27, 53, 106, 209};
      int[] aint2 = new int[10];
      boolean flag3 = true;
      aint2[0] = 2;
      aint2[1] = 2;
      aint2[2] = 5;
      aint2[3] = 7;
      aint2[4] = 12;
      aint2[5] = 21;
      aint2[6] = 40;
      aint2[7] = 78;
      aint2[8] = 157;
      aint2[9] = 308;
      this.spr_u00AE_ = aint2;
      int[] aint1 = new int[11];
      boolean flag1 = true;
      aint1[0] = 4;
      aint1[1] = 11;
      aint1[2] = 24;
      aint1[3] = 50;
      aint1[4] = 102;
      aint1[5] = 202;
      aint1[6] = 401;
      aint1[7] = 794;
      aint1[8] = 1577;
      aint1[9] = 3138;
      aint1[10] = 6308;
      this.spr_u2026_ = aint1;
      int[] aint = new int[11];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 1;
      aint[3] = 1;
      aint[4] = 1;
      aint[5] = 2;
      aint[6] = 4;
      aint[7] = 5;
      aint[8] = 8;
      aint[9] = 13;
      aint[10] = 25;
      this.spr_u2018_ = aint;
      this.spr_u2019_ = 4;
      this.spr_u203C_ = new sprjyf();
      this.spr_u2020_ = new sprqwf();
      this.spr_u00A9_ = new spreuf();
      this.spr_u201D_ = new sprfzf();
      this.spr_u00B6_ = new sprdxf();
   }

   public int spr_u2527__u2247_/* $VF was: spr┧≇ */(int[] aint, int i, int[] aint1, int j, int k, int l) {
      int j1 = 0;
      int k1 = -l;

      int i1;
      for (int j2 = i1 = 0; j2 < k; j2 = i1) {
         int l1;
         int i2;
         j1 = (i2 = (l1 = aint[i + i1]) - aint1[j + i1] - j1) >>> 31;
         l1 ^= (i2 & 2147483647 ^ l1) & k1;
         int k2 = i + i1;
         i1++;
         aint[k2] = l1;
      }

      return j1;
   }

   public void spr_u2447__u2328_/* $VF was: spr⑇⌨ */(int[] aint, int i, int j, int k, int[] aint1, int l, int i1, int j1, int[] aint2, int k1, int l1, int i2, int j2) {
      int k2 = spr_u2505__u2328_/* $VF was: spr┅⌨ */(j2);

      int l2;
      for (int i4 = l2 = 0; i4 < k2; i4 = ++l2) {
         int i3 = -aint2[k1 + l2];
         int k3 = i + l2 * k;
         int l3 = l;

         int j3;
         for (i4 = j3 = 0; i4 < k2; i4 = j3) {
            this.spr_u2592__u2247_/* $VF was: spr▒≇ */(aint, k3, j, aint1, l3, i1, i3, l1, i2);
            if (l2 + j3 == k2 - 1) {
               k3 = i;
               i3 = -i3;
               i4 = l3;
            } else {
               k3 += k;
               i4 = l3;
            }

            j3++;
            l3 = i4 + j1;
         }
      }
   }

   public void spr_u2550__u2247_/* $VF was: spr═≇ */(int[] aint, int i, int j, int[] aint1, int k, int l, int i1, int j1) {
      if (l != 0) {
         int l1 = -(aint1[k + l - 1] >>> 30) >>> 1;
         int i2 = 0;
         int j2 = 0;

         int k1;
         for (int k3 = k1 = i1; k3 < j; k3 = k1) {
            int k2;
            int i3 = (k2 = k1 - i1) < l ? aint1[k + k2] : l1;
            int j3 = i3 << j1 & 2147483647 | i2;
            i2 = i3 >>> 31 - j1;
            int l2 = aint[i + k1] - j3 - j2;
            aint[i + k1] = l2 & 2147483647;
            k1++;
            j2 = l2 >>> 31;
         }
      }
   }

   public int spr_u2521__u2247_/* $VF was: spr┡≇ */(int i, int j, int k) {
      int l = i + j - k;
      int i1;
      return i1 = l + (k & -(l >>> 31));
   }

   public void spr_u2592__u2247_/* $VF was: spr▒≇ */(int[] aint, int i, int j, int[] aint1, int k, int l, int i1, int j1, int k1) {
      if (l != 0) {
         int i2 = -(aint1[k + l - 1] >>> 30) >>> 1;
         int j2 = 0;
         int k2 = 0;

         int l1;
         for (int l3 = l1 = j1; l3 < j; l3 = l1) {
            int l2;
            int i3 = (l2 = l1 - j1) < l ? aint1[k + l2] : i2;
            int j3 = i3 << k1 & 2147483647 | j2;
            j2 = i3 >>> 31 - k1;
            long k3 = this.spr_u253F__u224B_/* $VF was: spr┿≋ */(j3) * i1 + this.spr_u253F__u224B_/* $VF was: spr┿≋ */(aint[i + l1]) + k2;
            aint[i + l1] = (int)k3 & 2147483647;
            l1++;
            k2 = (int)(k3 >>> 31);
         }
      }
   }

   public int spr_u250D__u2328_/* $VF was: spr┍⌨ */(int[] aint, int i, int j, int k, int l, int i1) {
      int j1 = 0;
      int k1;
      int i2 = k1 = j;

      while (true) {
         k1--;
         if (i2 <= 0) {
            return j1;
         }

         j1 = this.spr_uFE3C__u2328_/* $VF was: spr︼⌨ */(j1, i1, k, l);
         int l1 = aint[i + k1] - k;
         l1 += k & -(l1 >>> 31);
         j1 = this.spr_u2521__u2247_/* $VF was: spr┡≇ */(j1, l1, k);
         i2 = k1;
      }
   }

   public int spr_u2581__u2247_/* $VF was: spr▁≇ */(int[] aint, int i, int j, int k) {
      int i1 = 0;

      int l;
      for (int k1 = l = 0; k1 < j; k1 = l) {
         long j1 = this.spr_u253F__u224B_/* $VF was: spr┿≋ */(aint[i + l]) * this.spr_u253F__u224B_/* $VF was: spr┿≋ */(k) + i1;
         aint[i + l] = (int)j1 & 2147483647;
         l++;
         i1 = (int)(j1 >> 31);
      }

      return i1;
   }

   public int spr_u2587__u2247_/* $VF was: spr▇≇ */(byte[] abyte, int i, int j) {
      int k = spr_u2505__u2328_/* $VF was: spr┅⌨ */(j);
      int i1 = 0;
      int j1 = 0;

      int l;
      for (int k1 = l = 0; k1 < k; k1 = l) {
         byte b0 = abyte[i + l];
         i1 += b0 * b0;
         l++;
         j1 |= i1;
      }

      return i1 | -(j1 >>> 31);
   }

   public void spr_u2516__u2328_/* $VF was: spr┖⌨ */(
      sprnvf sprnvf, byte[] abyte, int i, byte[] abyte1, int j, byte[] abyte2, int k, byte[] abyte3, int l, short[] ashort, int i1, int j1
   ) {
      int k1 = spr_u2505__u2328_/* $VF was: spr┅⌨ */(j1);
      sprnvf sprnvfx = sprnvf;

      while (true) {
         sprmdg[] asprmdg1 = new sprmdg[3 * k1];
         boolean flag = true;
         sprmdg[] asprmdg = asprmdg1;
         this.spr_u252E__u2328_/* $VF was: spr┮⌨ */(sprnvfx, abyte, i, j1);
         this.spr_u252E__u2328_/* $VF was: spr┮⌨ */(sprnvfx, abyte1, j, j1);
         int k3 = 1 << this.spr_u201D_.spr_u203C_[j1] - 1;
         int l1;
         int l3 = l1 = 0;

         while (true) {
            if (l3 >= k1) {
               /* same bytecode slot as k3 */
               break;
            }

            if (abyte[i + l1] >= k3 || abyte[i + l1] <= -k3 || abyte1[j + l1] >= k3 || abyte1[j + l1] <= -k3) {
               byte b1;
               k3 = -1;
               break;
            }

            l3 = ++l1;
         }

         if (k3 >= 0) {
            int i3 = this.spr_u2587__u2247_/* $VF was: spr▇≇ */(abyte, i, j1);
            int j3 = this.spr_u2587__u2247_/* $VF was: spr▇≇ */(abyte1, j, j1);
            if (((i3 + j3 | -((i3 | j3) >>> 31)) & 4294967295L) < 16823L) {
               byte b0 = 0;
               int k2;
               int l2 = (k2 = 0 + k1) + k1;
               this.spr_u2018__u2328_/* $VF was: spr‘⌨ */(asprmdg, b0, abyte, i, j1);
               this.spr_u2018__u2328_/* $VF was: spr‘⌨ */(asprmdg, k2, abyte1, j, j1);
               this.spr_u00A9_.spr_u2502__u2328_/* $VF was: spr│⌨ */(asprmdg, b0, j1);
               this.spr_u00A9_.spr_u2502__u2328_/* $VF was: spr│⌨ */(asprmdg, k2, j1);
               this.spr_u00A9_.spr_u232B__u2328_/* $VF was: spr⌫⌨ */(asprmdg, l2, asprmdg, b0, asprmdg, k2, j1);
               this.spr_u00A9_.spr_uFE34__u2328_/* $VF was: spr︴⌨ */(asprmdg, b0, j1);
               this.spr_u00A9_.spr_uFE34__u2328_/* $VF was: spr︴⌨ */(asprmdg, k2, j1);
               this.spr_u00A9_.spr_u25A1__u2247_/* $VF was: spr□≇ */(asprmdg, b0, this.spr_u203C_.spr_u2031_, j1);
               this.spr_u00A9_.spr_u25A1__u2247_/* $VF was: spr□≇ */(asprmdg, k2, this.spr_u203C_.spr_u2031_, j1);
               this.spr_u00A9_.spr_u252A__u2328_/* $VF was: spr┪⌨ */(asprmdg, b0, asprmdg, l2, j1);
               this.spr_u00A9_.spr_u252A__u2328_/* $VF was: spr┪⌨ */(asprmdg, k2, asprmdg, l2, j1);
               this.spr_u00A9_.spr_u233B__u2328_/* $VF was: spr⌻⌨ */(asprmdg, b0, j1);
               this.spr_u00A9_.spr_u233B__u2328_/* $VF was: spr⌻⌨ */(asprmdg, k2, j1);
               sprmdg sprmdg = this.spr_u203C_.spr_u2122_;

               for (int j4 = l1 = 0; j4 < k1; j4 = l1) {
                  sprmdg = this.spr_u203C_.spr_u00B6__u2328_/* $VF was: spr¶⌨ */(sprmdg, this.spr_u203C_.spr_u2026__u2328_/* $VF was: spr…⌨ */(asprmdg[b0 + l1]));
                  sprmdg sprmdgx = asprmdg[k2 + l1];
                  l1++;
                  sprmdg = this.spr_u203C_.spr_u00B6__u2328_/* $VF was: spr¶⌨ */(sprmdg, this.spr_u203C_.spr_u2026__u2328_/* $VF was: spr…⌨ */(sprmdgx));
               }

               if (this.spr_u203C_.spr_u00A9__u2328_/* $VF was: spr©⌨ */(sprmdg, this.spr_u203C_.spr_u2019_)) {
                  short[] ashort2 = new short[2 * k1];
                  flag = true;
                  short[] ashort1 = ashort2;
                  int i2;
                  int j2;
                  sprzcg sprzcg;
                  if (ashort == null) {
                     i2 = 0;
                     ashort = ashort1;
                     j2 = i2 + k1;
                     sprzcg = this;
                  } else {
                     i2 = i1;
                     j2 = 0;
                     sprzcg = this;
                  }

                  if (sprzcg.spr_u00B6_.spr_u246B__u2247_/* $VF was: spr⑫≇ */(ashort, i2, abyte, i, abyte1, j, j1, ashort1, j2) != 0) {
                     int[] aint1;
                     if (j1 > 2) {
                        aint1 = new int[28 * k1];
                        flag = true;
                     } else {
                        aint1 = new int[28 * k1 * 3];
                        flag = true;
                     }

                     int[] aint = aint1;
                     k3 = (1 << this.spr_u201D_.spr_u2031_[j1] - 1) - 1;
                     if (this.spr_u2242__u2328_/* $VF was: spr≂⌨ */(j1, abyte2, k, abyte3, l, abyte, i, abyte1, j, k3, aint, 0) != 0) {
                        return;
                     }
                  }
               }
            }
         }
      }
   }

   public int spr_u2242__u2328_/* $VF was: spr≂⌨ */(
      int i, byte[] abyte, int j, byte[] abyte1, int k, byte[] abyte2, int l, byte[] abyte3, int i1, int j1, int[] aint, int k1
   ) {
      int l1 = spr_u2505__u2328_/* $VF was: spr┅⌨ */(i);
      if (this.spr_u25CD__u2247_/* $VF was: spr◍≇ */(i, abyte2, l, abyte3, i1, aint, k1) == 0) {
         return 0;
      }

      if (i <= 2) {
         int j4 = i;

         while (j4-- > 0) {
            if (this.spr_u2518__u2328_/* $VF was: spr┘⌨ */(i, abyte2, l, abyte3, i1, j4, aint, k1) == 0) {
               return 0;
            }
         }
      } else {
         int k4 = i;

         while (k4-- > 2) {
            if (this.spr_u2518__u2328_/* $VF was: spr┘⌨ */(i, abyte2, l, abyte3, i1, k4, aint, k1) == 0) {
               return 0;
            }
         }

         if (this.spr_u25A8__u2247_/* $VF was: spr▨≇ */(i, abyte2, l, abyte3, i1, aint, k1) == 0) {
            return 0;
         }

         if (this.spr_u252F__u2247_/* $VF was: spr┯≇ */(i, abyte2, l, abyte3, i1, aint, k1) == 0) {
            return 0;
         }
      }

      if (abyte1 == null) {
         k = 0;
         byte[] abyte4 = new byte[l1];
         boolean flag = true;
         abyte1 = abyte4;
      }

      if (this.spr_u251C__u2247_/* $VF was: spr├≇ */(abyte, j, aint, k1, j1, i) != 0 && this.spr_u251C__u2247_/* $VF was: spr├≇ */(abyte1, k, aint, k1 + l1, j1, i) != 0) {
         int i3 = k1;
         int j2;
         int k2;
         int l2;
         int j3 = (l2 = (k2 = (j2 = k1 + l1) + l1) + l1) + l1;
         sprnyf[] asprnyf = sprqwf.spr_u2031_;
         int k3 = sprqwf.spr_u2031_[0].spr_u201D_;
         int l3 = this.spr_u2531__u2328_/* $VF was: spr┱⌨ */(k3);
         this.spr_u2534__u2328_/* $VF was: spr┴⌨ */(aint, j3, aint, k1, i, asprnyf[0].spr_u2031_, k3, l3);
         int i2 = 0;

         for (int l4 = i2; l4 < l1; l4 = i2) {
            int j6 = i3 + i2;
            int l5 = this.spr_u252E__u2247_/* $VF was: spr┮≇ */(abyte1[k + i2], k3);
            i2++;
            aint[j6] = l5;
         }

         for (int i5 = i2 = 0; i5 < l1; i5 = i2) {
            aint[j2 + i2] = this.spr_u252E__u2247_/* $VF was: spr┮≇ */(abyte2[l + i2], k3);
            aint[k2 + i2] = this.spr_u252E__u2247_/* $VF was: spr┮≇ */(abyte3[i1 + i2], k3);
            int k5 = l2 + i2;
            int i6 = this.spr_u252E__u2247_/* $VF was: spr┮≇ */(abyte[j + i2], k3);
            i2++;
            aint[k5] = i6;
         }

         this.spr_u2021__u2328_/* $VF was: spr‡⌨ */(aint, j2, aint, j3, i, k3, l3);
         this.spr_u2021__u2328_/* $VF was: spr‡⌨ */(aint, k2, aint, j3, i, k3, l3);
         this.spr_u2021__u2328_/* $VF was: spr‡⌨ */(aint, l2, aint, j3, i, k3, l3);
         this.spr_u2021__u2328_/* $VF was: spr‡⌨ */(aint, i3, aint, j3, i, k3, l3);
         int i4 = this.spr_uFE3C__u2328_/* $VF was: spr︼⌨ */(12289, 1, k3, l3);

         for (int j5 = i2 = 0; j5 < l1; j5 = ++i2) {
            if (this.spr_u2507__u2328_/* $VF was: spr┇⌨ */(
                  this.spr_uFE3C__u2328_/* $VF was: spr︼⌨ */(aint[j2 + i2], aint[i3 + i2], k3, l3),
                  this.spr_uFE3C__u2328_/* $VF was: spr︼⌨ */(aint[k2 + i2], aint[l2 + i2], k3, l3),
                  k3
               )
               != i4) {
               return 0;
            }
         }

         return 1;
      } else {
         return 0;
      }
   }

   public void spr_u201C__u2328_/* $VF was: spr“⌨ */(int[] aint, int i, int[] aint1, int j, int[] aint2, int k, int l, int i1, long j1, long k1, long l1, long i2) {
      long k2 = 0L;
      long l2 = 0L;
      int i3 = (aint[i + 0] * (int)j1 + aint1[j + 0] * (int)k1) * i1 & 2147483647;
      int j3 = (aint[i + 0] * (int)l1 + aint1[j + 0] * (int)i2) * i1 & 2147483647;

      int j2;
      for (int k4 = j2 = 0; k4 < l; k4 = j2) {
         int k3 = aint[i + j2];
         int l3 = aint1[j + j2];
         long i4 = k3 * j1 + l3 * k1 + aint2[k + j2] * this.spr_u253F__u224B_/* $VF was: spr┿≋ */(i3) + k2;
         long j4 = k3 * l1 + l3 * i2 + aint2[k + j2] * this.spr_u253F__u224B_/* $VF was: spr┿≋ */(j3) + l2;
         if (j2 > 0) {
            aint[i + j2 - 1] = (int)i4 & 2147483647;
            aint1[j + j2 - 1] = (int)j4 & 2147483647;
         }

         k2 = i4 >> 31;
         j2++;
         l2 = j4 >> 31;
      }

      aint[i + l - 1] = (int)k2;
      aint1[j + l - 1] = (int)l2;
      this.spr_u2517__u2328_/* $VF was: spr┗⌨ */(aint, i, l, aint2, k, (int)(k2 >>> 63));
      this.spr_u2517__u2328_/* $VF was: spr┗⌨ */(aint1, j, l, aint2, k, (int)(l2 >>> 63));
   }

   public int spr_u258F__u2247_/* $VF was: spr▏≇ */(int i) {
      return Integer.MIN_VALUE - i;
   }

   public int spr_u251B__u2328_/* $VF was: spr┛⌨ */(int[] aint, int i, int[] aint1, int j, int k, long l, long i1, long j1, long k1) {
      long i2 = 0L;
      long j2 = 0L;

      int l1;
      for (int i4 = l1 = 0; i4 < k; i4 = l1) {
         int i3 = aint[i + l1];
         int j3 = aint1[j + l1];
         long k3 = i3 * l + j3 * i1 + i2;
         long l3 = i3 * j1 + j3 * k1 + j2;
         if (l1 > 0) {
            aint[i + l1 - 1] = (int)k3 & 2147483647;
            aint1[j + l1 - 1] = (int)l3 & 2147483647;
         }

         i2 = k3 >> 31;
         l1++;
         j2 = l3 >> 31;
      }

      aint[i + k - 1] = (int)i2;
      aint1[j + k - 1] = (int)j2;
      int k2 = (int)(i2 >>> 63);
      int l2 = (int)(j2 >>> 63);
      this.spr_u2588__u2247_/* $VF was: spr█≇ */(aint, i, k, k2);
      this.spr_u2588__u2247_/* $VF was: spr█≇ */(aint1, j, k, l2);
      return k2 | l2 << 1;
   }

   public int spr_u25A8__u2247_/* $VF was: spr▨≇ */(int i, byte[] abyte, int j, byte[] abyte1, int k, int[] aint, int l) {
      byte b0 = 1;
      int j1 = 1 << i;
      int i1 = i - b0;
      int k1;
      int l1 = (k1 = 1 << i1) >> 1;
      int i2 = this.spr_u2022_[b0];
      int j2 = this.spr_u2022_[b0 + 1];
      int k2 = this.spr_u00AE_[b0];
      int i3 = l;
      int j3;
      int k3;
      int l3 = (k3 = (j3 = l + j2 * l1) + j2 * l1) + k2 * k1;

      int l2;
      for (int k16 = l2 = 0; k16 < k2; k16 = ++l2) {
         int j5 = sprqwf.spr_u2031_[l2].spr_u201D_;
         int k5 = this.spr_u2531__u2328_/* $VF was: spr┱⌨ */(j5);
         int l5 = this.spr_u2511__u2328_/* $VF was: spr┑⌨ */(j5, k5);
         int i6 = this.spr_u251B__u2247_/* $VF was: spr┛≇ */(j2, j5, k5, l5);
         int j6 = 0;
         int k6 = i3;
         int l6 = j3;
         int i7 = k3 + l2;
         int j7 = l3 + l2;

         for (int i12 = j6; i12 < l1; i12 = j6) {
            aint[i7] = this.spr_u215E__u2247_/* $VF was: spr⅞≇ */(aint, k6, j2, j5, k5, l5, i6);
            int i17 = this.spr_u215E__u2247_/* $VF was: spr⅞≇ */(aint, l6, j2, j5, k5, l5, i6);
            j6++;
            aint[j7] = i17;
            k6 += j2;
            l6 += j2;
            i7 += k2;
            j7 += k2;
         }
      }

      System.arraycopy(aint, k3, aint, l, k2 * k1);
      k3 = l;
      System.arraycopy(aint, l3, aint, k3 + k2 * k1, k2 * k1);
      int i4;
      int j4;
      int k4 = (j4 = (i4 = (l3 = k3 + k2 * k1) + k2 * k1) + i2 * k1) + i2 * k1;

      for (int j12 = l2 = 0; j12 < k2; j12 = ++l2) {
         int l9 = sprqwf.spr_u2031_[l2].spr_u201D_;
         int i10 = this.spr_u2531__u2328_/* $VF was: spr┱⌨ */(l9);
         int j10 = this.spr_u2511__u2328_/* $VF was: spr┑⌨ */(l9, i10);
         int k10 = k4;
         int l10;
         int i11;
         int j11 = (i11 = (l10 = k4 + j1) + k1) + j1;
         this.spr_u2534__u2328_/* $VF was: spr┴⌨ */(aint, k10, aint, l10, i, sprqwf.spr_u2031_[l2].spr_u2031_, l9, i10);
         int l7 = 0;

         for (int k12 = l7; k12 < j1; k12 = l7) {
            aint[i11 + l7] = this.spr_u252E__u2247_/* $VF was: spr┮≇ */(abyte[j + l7], l9);
            int l16 = j11 + l7;
            int j15 = this.spr_u252E__u2247_/* $VF was: spr┮≇ */(abyte1[k + l7], l9);
            l7++;
            aint[l16] = j15;
         }

         this.spr_u2021__u2328_/* $VF was: spr‡⌨ */(aint, i11, aint, k10, i, l9, i10);
         this.spr_u2021__u2328_/* $VF was: spr‡⌨ */(aint, j11, aint, k10, i, l9, i10);

         int k7;
         for (int l12 = k7 = i; l12 > i1; l12 = k7) {
            this.spr_u2551__u2247_/* $VF was: spr║≇ */(aint, i11, k7, l9, i10, j10);
            this.spr_u2551__u2247_/* $VF was: spr║≇ */(aint, j11, k7--, l9, i10, j10);
         }

         if (b0 > 0) {
            System.arraycopy(aint, l10, aint, k10 + k1, k1);
            l10 = k10 + k1;
            System.arraycopy(aint, i11, aint, l10 + k1, k1);
            i11 = l10 + k1;
            System.arraycopy(aint, j11, aint, i11 + k1, k1);
            j11 = i11 + k1;
         }

         int k11;
         int l11 = (k11 = j11 + k1) + l1;
         l7 = 0;
         int l4 = k3 + l2;
         int i5 = l3 + l2;

         for (int i13 = l7; i13 < l1; i13 = l7) {
            aint[k11 + l7] = aint[l4];
            int j14 = l11 + l7;
            int k15 = aint[i5];
            l7++;
            aint[j14] = k15;
            l4 += k2;
            i5 += k2;
         }

         this.spr_u2021__u2328_/* $VF was: spr‡⌨ */(aint, k11, aint, k10, i1 - 1, l9, i10);
         this.spr_u2021__u2328_/* $VF was: spr‡⌨ */(aint, l11, aint, k10, i1 - 1, l9, i10);
         l7 = 0;
         l4 = k3 + l2;
         i5 = l3 + l2;

         for (int j13 = l7; j13 < l1; j13 = l7) {
            int i8 = aint[i11 + (l7 << 1) + 0];
            int j8 = aint[i11 + (l7 << 1) + 1];
            int k8 = aint[j11 + (l7 << 1) + 0];
            int l8 = aint[j11 + (l7 << 1) + 1];
            int i9 = this.spr_uFE3C__u2328_/* $VF was: spr︼⌨ */(aint[k11 + l7], j10, l9, i10);
            int j9 = this.spr_uFE3C__u2328_/* $VF was: spr︼⌨ */(aint[l11 + l7], j10, l9, i10);
            aint[l4 + 0] = this.spr_uFE3C__u2328_/* $VF was: spr︼⌨ */(l8, i9, l9, i10);
            aint[l4 + k2] = this.spr_uFE3C__u2328_/* $VF was: spr︼⌨ */(k8, i9, l9, i10);
            aint[i5 + 0] = this.spr_uFE3C__u2328_/* $VF was: spr︼⌨ */(j8, j9, l9, i10);
            int k14 = i5 + k2;
            int l15 = this.spr_uFE3C__u2328_/* $VF was: spr︼⌨ */(i8, j9, l9, i10);
            l7++;
            aint[k14] = l15;
            l4 += k2 << 1;
            i5 += k2 << 1;
         }

         this.spr_u2501__u2328_/* $VF was: spr━⌨ */(aint, k3 + l2, k2, aint, l10, i1, l9, i10);
         this.spr_u2501__u2328_/* $VF was: spr━⌨ */(aint, l3 + l2, k2, aint, l10, i1, l9, i10);
         if (l2 < i2) {
            this.spr_u233A__u2328_/* $VF was: spr⌺⌨ */(aint, i11, aint, l10, i1, l9, i10);
            this.spr_u233A__u2328_/* $VF was: spr⌺⌨ */(aint, j11, aint, l10, i1, l9, i10);
            l7 = 0;
            l4 = i4 + l2;
            i5 = j4 + l2;

            for (int k13 = l7; k13 < k1; k13 = l7) {
               aint[l4] = aint[i11 + l7];
               int i16 = aint[j11 + l7];
               l7++;
               aint[i5] = i16;
               l4 += i2;
               i5 += i2;
            }
         }
      }

      this.spr_u222F__u2328_/* $VF was: spr∯⌨ */(aint, k3, k2, k2, k1 << 1, sprqwf.spr_u2031_, 1, aint, k4);
      this.spr_u222F__u2328_/* $VF was: spr∯⌨ */(aint, i4, i2, i2, k1 << 1, sprqwf.spr_u2031_, 1, aint, k4);
      sprmdg[] asprmdg6 = new sprmdg[k1];
      int j16 = 1;
      sprmdg[] asprmdg = asprmdg6;
      asprmdg6 = new sprmdg[k1];
      j16 = 1;
      sprmdg[] asprmdg1 = asprmdg6;
      this.spr_u2585__u2247_/* $VF was: spr▅≇ */(asprmdg, 0, aint, k3, k2, k2, i1);
      this.spr_u2585__u2247_/* $VF was: spr▅≇ */(asprmdg1, 0, aint, l3, k2, k2, i1);
      System.arraycopy(aint, i4, aint, l, 2 * i2 * k1);
      i4 = l;
      j4 = l + i2 * k1;
      asprmdg6 = new sprmdg[k1];
      j16 = 1;
      sprmdg[] asprmdg2 = asprmdg6;
      asprmdg6 = new sprmdg[k1];
      j16 = 1;
      sprmdg[] asprmdg3 = asprmdg6;
      this.spr_u2585__u2247_/* $VF was: spr▅≇ */(asprmdg2, 0, aint, i4, i2, i2, i1);
      this.spr_u2585__u2247_/* $VF was: spr▅≇ */(asprmdg3, 0, aint, j4, i2, i2, i1);
      this.spr_u00A9_.spr_u2502__u2328_/* $VF was: spr│⌨ */(asprmdg, 0, i1);
      this.spr_u00A9_.spr_u2502__u2328_/* $VF was: spr│⌨ */(asprmdg1, 0, i1);
      this.spr_u00A9_.spr_u2502__u2328_/* $VF was: spr│⌨ */(asprmdg2, 0, i1);
      this.spr_u00A9_.spr_u2502__u2328_/* $VF was: spr│⌨ */(asprmdg3, 0, i1);
      asprmdg6 = new sprmdg[k1];
      j16 = 1;
      sprmdg[] asprmdg4 = asprmdg6;
      asprmdg6 = new sprmdg[k1 >> 1];
      j16 = 1;
      sprmdg[] asprmdg5 = asprmdg6;
      this.spr_u00A9_.spr_u2530__u2328_/* $VF was: spr┰⌨ */(asprmdg4, 0, asprmdg, 0, asprmdg1, 0, asprmdg2, 0, asprmdg3, 0, i1);
      this.spr_u00A9_.spr_u232B__u2328_/* $VF was: spr⌫⌨ */(asprmdg5, 0, asprmdg2, 0, asprmdg3, 0, i1);
      this.spr_u00A9_.spr_u252A__u2328_/* $VF was: spr┪⌨ */(asprmdg4, 0, asprmdg5, 0, i1);
      int l13 = 0;
      this.spr_u00A9_.spr_u233B__u2328_/* $VF was: spr⌻⌨ */(asprmdg4, 0, i1);

      for (int k9 = 0; l13 < k1; l13 = k9) {
         sprmdg sprmdgx = asprmdg4[k9];
         if (!this.spr_u203C_.spr_u00A9__u2328_/* $VF was: spr©⌨ */(sprmdgx, this.spr_u203C_.spr_u203B_) || !this.spr_u203C_.spr_u00A9__u2328_/* $VF was: spr©⌨ */(this.spr_u203C_.spr_u2020_, sprmdgx)) {
            return 0;
         }

         int l14 = k9;
         sprmdg sprmdgx__local3086_17 = this.spr_u203C_.spr_u2042__u2328_/* $VF was: spr⁂⌨ */(this.spr_u203C_.spr_u2544__u2247_/* $VF was: spr╄≇ */(sprmdgx));
         k9++;
         asprmdg4[l14] = sprmdgx__local3086_17;
      }

      this.spr_u00A9_.spr_u2502__u2328_/* $VF was: spr│⌨ */(asprmdg4, 0, i1);
      this.spr_u00A9_.spr_u215B__u2247_/* $VF was: spr⅛≇ */(asprmdg2, 0, asprmdg4, 0, i1);
      this.spr_u00A9_.spr_u215B__u2247_/* $VF was: spr⅛≇ */(asprmdg3, 0, asprmdg4, 0, i1);
      this.spr_u00A9_.spr_u258E__u2247_/* $VF was: spr▎≇ */(asprmdg, 0, asprmdg2, 0, i1);
      this.spr_u00A9_.spr_u258E__u2247_/* $VF was: spr▎≇ */(asprmdg1, 0, asprmdg3, 0, i1);
      this.spr_u00A9_.spr_u233B__u2328_/* $VF was: spr⌻⌨ */(asprmdg, 0, i1);
      this.spr_u00A9_.spr_u233B__u2328_/* $VF was: spr⌻⌨ */(asprmdg1, 0, i1);
      k3 = l;
      l3 = l + k1;

      for (int i14 = l2 = 0; i14 < k1; i14 = l2) {
         aint[k3 + l2] = (int)this.spr_u203C_.spr_u2544__u2247_/* $VF was: spr╄≇ */(asprmdg[l2]);
         int i15 = l3 + l2;
         j16 = (int)this.spr_u203C_.spr_u2544__u2247_/* $VF was: spr╄≇ */(asprmdg1[l2]);
         l2++;
         aint[i15] = j16;
      }

      return 1;
   }

   public int spr_u215E__u2247_/* $VF was: spr⅞≇ */(int[] aint, int i, int j, int k, int l, int i1, int j1) {
      return j == 0 ? 0 : this.spr_u2507__u2328_/* $VF was: spr┇⌨ */(this.spr_u250D__u2328_/* $VF was: spr┍⌨ */(aint, i, j, k, l, i1), j1 & -(aint[i + j - 1] >>> 30), k);
   }

   private static int spr_u2505__u2328_(int arg0) {
      return 1 << arg0;
   }

   private long spr_u253F__u224B_(int arg0) {
      return (long)arg0 & 4294967295L;
   }
}
