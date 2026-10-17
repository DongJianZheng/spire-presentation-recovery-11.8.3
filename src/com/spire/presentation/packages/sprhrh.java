package com.spire.presentation.packages;


import com.spire.presentation.packages.sprck;
import com.spire.presentation.packages.sproze;
import com.spire.presentation.packages.sprvxba;
import java.math.BigInteger;

public class sprhrh implements Cloneable {
   private static final int[] spr_u00B6_;
   private long[] spr_u201C_;
   private static final int[] spr_u2018_;
   private static final long[] spr_u2020_;
   private static final String spr_u2026_ = "0000000000000000000000000000000000000000000000000000000000000000";
   public static final byte[] spr_u203C_;
   private static final short[] spr_u201D_;
   private static final int[] spr_u2031_;

   public sprhrh spr_u244A__u233B_/* $VF was: spr⑊⌻ */(sprhrh sprhrh, int i, int[] aint) {
      int j;
      if ((j = this.spr_u25A5__u2020_/* $VF was: spr▥† */()) == 0) {
         return this;
      }

      int k;
      if ((k = sprhrh.spr_u25A5__u2020_/* $VF was: spr▥† */()) == 0) {
         return sprhrh;
      }

      sprhrh sprhrhx = this;
      sprhrh sprhrhxx = sprhrh;
      if (j > k) {
         sprhrhx = sprhrh;
         sprhrhxx = this;
         int i5 = j;
         j = k;
         k = i5;
      }

      int l = j + 63 >>> 6;
      int i1 = k + 63 >>> 6;
      int j1 = j + k + 62 >>> 6;
      if (l == 1) {
         long k3;
         if ((k3 = sprhrhx.spr_u201C_[0]) == 1L) {
            return sprhrhxx;
         }

         long[] along7 = new long[j1];
         boolean flag = true;
         long[] along3 = along7;
         spr_u2449__u203C_/* $VF was: spr⑉‼ */(k3, sprhrhxx.spr_u201C_, i1, along3, 0);
         return spr_u2446__u203C_/* $VF was: spr⑆‼ */(along3, 0, j1, i, aint);
      } else {
         int k1 = k + 7 + 63 >>> 6;
         int[] aint2 = new int[16];
         boolean flag1 = true;
         int[] aint1 = aint2;
         long[] along5 = new long[k1 << 4];
         flag1 = true;
         long[] along = along5;
         int l1 = k1;
         int i4 = 2;
         aint1[1] = l1;
         System.arraycopy(sprhrhxx.spr_u201C_, 0, along, l1, i1);

         for (int i2 = 2; i4 < 16; i4 = ++i2) {
            aint1[i2] = l1 += k1;
            if ((i2 & 1) == 0) {
               spr_u2590__u203B_/* $VF was: spr▐※ */(along, l1 >>> 1, along, l1, k1, 1);
            } else {
               spr_u258E__u203C_/* $VF was: spr▎‼ */(along, k1, along, l1 - k1, along, l1, k1);
            }
         }

         long[] along6 = new long[along.length];
         flag1 = true;
         long[] along4 = along6;
         spr_u2590__u203B_/* $VF was: spr▐※ */(along, 0, along4, 0, along.length, 4);
         long[] along1 = sprhrhx.spr_u201C_;
         long[] along8 = new long[j1 << 3];
         boolean flag2 = true;
         long[] along2 = along8;
         byte b0 = 15;
         int j2 = 0;

         for (int j4 = j2; j4 < l; j4 = ++j2) {
            long k2 = along1[j2];
            int l2 = j2;
            long k4 = k2;

            while (true) {
               int i3 = (int)k4 & b0;
               long l3;
               int j3 = (int)(l3 = k2 >>> 4) & b0;
               spr_u203B__u2030_/* $VF was: spr※‰ */(along2, l2, along, aint1[i3], along4, aint1[j3], k1);
               if ((k2 = l3 >>> 4) == 0L) {
                  break;
               }

               l2 += j1;
               k4 = k2;
            }
         }

         int l4 = j2 = along2.length;

         while ((j2 = l4 - j1) != 0) {
            l4 = j2;
            spr_u2579__u203C_/* $VF was: spr╹‼ */(along2, j2 - j1, along2, j2, j1, 8);
         }

         return spr_u2446__u203C_/* $VF was: spr⑆‼ */(along2, 0, j1, i, aint);
      }
   }

   public void spr_u2102__u233B_/* $VF was: sprℂ⌻ */(sprhrh sprhrh, int i) {
      int j;
      if ((j = sprhrh.spr_u2513__u203C_/* $VF was: spr┓‼ */()) != 0) {
         int k;
         if ((k = j + i) > this.spr_u201C_.length) {
            this.spr_u201C_ = this.spr_u2509__u203C_/* $VF was: spr┉‼ */(k);
         }

         spr_u233B__u203C_/* $VF was: spr⌻‼ */(this.spr_u201C_, i, sprhrh.spr_u201C_, 0, j);
      }
   }

   public boolean spr_u251C__u203C_/* $VF was: spr├‼ */() {
      return this.spr_u201C_.length > 0 && (this.spr_u201C_[0] & 1L) != 0L;
   }

   public int spr_u2513__u203C_/* $VF was: spr┓‼ */() {
      return this.spr_u2031__u203C_/* $VF was: spr‱‼ */(this.spr_u201C_.length);
   }

   public sprhrh spr_u2154__u203B_/* $VF was: spr⅔※ */(int i, int[] aint) {
      int j;
      if ((j = this.spr_u2513__u203C_/* $VF was: spr┓‼ */()) == 0) {
         return this;
      }

      int k;
      long[] along1 = new long[k = j << 1];
      int i2 = 1;
      long[] along = along1;

      int l;
      for (int j1 = l = 0; j1 < k; j1 = l) {
         long i1 = this.spr_u201C_[l >>> 1];
         i2 = l;
         long j2 = spr_u257A__u203C_/* $VF was: spr╺‼ */((int)i1);
         l++;
         along[i2] = j2;
         int l1 = l;
         long k1 = i1 >>> 32;
         l++;
         along[l1] = spr_u257A__u203C_/* $VF was: spr╺‼ */((int)k1);
      }

      return new sprhrh(along, 0, along.length);
   }

   public sprhrh spr_u2518__u203C_/* $VF was: spr┘‼ */(int i, int[] aint) {
      int j;
      if ((j = this.spr_u25A5__u2020_/* $VF was: spr▥† */()) == 0) {
         throw new IllegalStateException();
      }

      if (j == 1) {
         return this;
      }

      sprhrh sprhrhxxx = (sprhrh)this.clone();
      int k = i + 63 >>> 6;
      sprhrh sprhrhx;
      spr_u257B__u203B_/* $VF was: spr╻※ */((sprhrhx = new sprhrh(k)).spr_u201C_, 0, i, i, aint);
      sprhrh sprhrhxx;
      (sprhrhxx = new sprhrh(k)).spr_u201C_[0] = 1L;
      sprhrh sprhrhxxx__local176_14 = new sprhrh(k);
      int[] aint3 = new int[2];
      boolean flag = true;
      aint3[0] = j;
      aint3[1] = i + 1;
      int[] aint1 = aint3;
      sprhrh[] asprhrh2 = new sprhrh[2];
      flag = true;
      asprhrh2[0] = sprhrhxxx__local176_14;
      asprhrh2[1] = sprhrhx;
      sprhrh[] asprhrh = asprhrh2;
      int[] aint2 = new int[]{1, 0};
      sprhrh[] asprhrh3 = new sprhrh[2];
      flag = true;
      asprhrh3[0] = sprhrhxx;
      asprhrh3[1] = sprhrhxxx__local176_14;
      sprhrh[] asprhrh1 = asprhrh3;
      int l = 1;
      int i1 = aint1[l];
      int j1 = aint2[l];
      int k1;
      int j2 = k1 = i1 - aint1[1 - l];

      while (true) {
         if (j2 < 0) {
            k1 = -k1;
            aint1[l] = i1;
            aint2[l] = j1;
            i1 = aint1[l = 1 - l];
            j1 = aint2[l];
         }

         asprhrh[l].spr_u250D__u233B_/* $VF was: spr┍⌻ */(asprhrh[1 - l], aint1[1 - l], k1);
         int l1;
         if ((l1 = asprhrh[l].spr_u25A5__u203C_/* $VF was: spr▥‼ */(i1)) == 0) {
            return asprhrh1[1 - l];
         }

         int i2 = aint2[1 - l];
         asprhrh1[l].spr_u250D__u233B_/* $VF was: spr┍⌻ */(asprhrh1[1 - l], i2, k1);
         int k2;
         if ((i2 = i2 + k1) > j1) {
            j1 = i2;
            k2 = k1;
         } else {
            if (i2 == j1) {
               j1 = asprhrh1[l].spr_u25A5__u203C_/* $VF was: spr▥‼ */(j1);
            }

            k2 = k1;
         }

         k1 = k2 + (l1 - i1);
         i1 = l1;
         j2 = k1;
      }
   }

   public sprhrh spr_u2595__u233B_/* $VF was: spr▕⌻ */(sprhrh sprhrh, int i, int[] aint) {
      int j;
      if ((j = this.spr_u25A5__u2020_/* $VF was: spr▥† */()) == 0) {
         return this;
      }

      int k;
      if ((k = sprhrh.spr_u25A5__u2020_/* $VF was: spr▥† */()) == 0) {
         return sprhrh;
      }

      sprhrh sprhrhx = this;
      sprhrh sprhrhxx = sprhrh;
      if (j > k) {
         sprhrhx = sprhrh;
         sprhrhxx = this;
         int j6 = j;
         j = k;
         k = j6;
      }

      int l = j + 63 >>> 6;
      int i1 = k + 63 >>> 6;
      int j1 = j + k + 62 >>> 6;
      if (l == 1) {
         long i5;
         if ((i5 = sprhrhx.spr_u201C_[0]) == 1L) {
            return sprhrhxx;
         }

         long[] along3 = new long[j1];
         boolean flag = true;
         long[] along = along3;
         spr_u2449__u203C_/* $VF was: spr⑉‼ */(i5, sprhrhxx.spr_u201C_, i1, along, 0);
         return spr_u2446__u203C_/* $VF was: spr⑆‼ */(along, 0, j1, i, aint);
      } else {
         long k1 = (long)4;
         byte b0 = 16;
         byte b1 = 64;
         byte b2 = 8;
         int l1 = b1 < 64 ? b0 : b0 - 1;
         int i2;
         int j2 = (i2 = k + l1 + 63 >>> 6) * b2;
         long k2 = k1 * b2;
         int[] aint2 = new int[1 << k1];
         boolean flag1 = true;
         int[] aint1 = aint2;
         int l2 = l;
         aint1[0] = l2;
         l2 = l + j2;
         aint1[1] = l2;

         int i3;
         for (int k5 = i3 = 2; k5 < aint1.length; k5 = i3) {
            l2 += j1;
            aint1[i3++] = l2;
         }

         l2 += j1;
         long[] along2 = new long[++l2];
         flag1 = true;
         long[] along1 = along2;
         spr_u250B__u2031_/* $VF was: spr┋‱ */(sprhrhx.spr_u201C_, 0, along1, 0, l, (int)k1);
         int j3 = l;
         System.arraycopy(sprhrhxx.spr_u201C_, 0, along1, j3, i1);

         int k3;
         for (int l5 = k3 = 1; l5 < b2; l5 = k3) {
            spr_u2590__u203B_/* $VF was: spr▐※ */(along1, l, along1, j3 += i2, i2, k3++);
         }

         j3 = (1 << k1) - 1;
         long j5 = (long)0;

         label80:
         while (true) {
            int l3 = 0;

            while (true) {
               long i4 = along1[l3] >>> j5;
               int j4 = 0;
               int k4 = l;
               long i6 = i4;

               while (true) {
                  int l4;
                  if ((l4 = (int)i6 & j3) != 0) {
                     spr_u233B__u203C_/* $VF was: spr⌻‼ */(along1, l3 + aint1[l4], along1, k4, i2);
                  }

                  if (++j4 == b2) {
                     if (++l3 >= l) {
                        if ((j5 += k2) >= b1) {
                           if (j5 >= 64) {
                              l3 = aint1.length;

                              while (--l3 > 1) {
                                 if ((l3 & 1L) == 0L) {
                                    spr_u2579__u203C_/* $VF was: spr╹‼ */(along1, aint1[l3 >>> 1], along1, aint1[l3], j1, b0);
                                 } else {
                                    spr_u251B__u203C_/* $VF was: spr┛‼ */(along1, aint1[l3], aint1[l3 - 1], aint1[1], j1);
                                 }
                              }

                              return spr_u2446__u203C_/* $VF was: spr⑆‼ */(along1, aint1[1], j1, i, aint);
                           }

                           j5 = 64 - k1;
                           j3 &= j3 << b1 - j5;
                        }

                        spr_u00A9__u203C_/* $VF was: spr©‼ */(along1, l, j2, b2);
                        continue label80;
                     }
                     break;
                  }

                  k4 += i2;
                  i6 = i4 >>>= k1;
               }
            }
         }
      }
   }

   public void spr_u2579__u203B_/* $VF was: spr╹※ */(int i, int[] aint) {
      long[] along = this.spr_u201C_;
      int j;
      if ((j = spr_u2159__u203C_/* $VF was: spr⅙‼ */(along, 0, along.length, i, aint)) < along.length) {
         long[] along1 = new long[j];
         boolean flag = true;
         this.spr_u201C_ = along1;
         System.arraycopy(along, 0, this.spr_u201C_, 0, j);
      }
   }

   

   

   public sprhrh spr_u201D__u203C_/* $VF was: spr”‼ */(int i, int j, int[] aint) {
      int k;
      if ((k = this.spr_u2513__u203C_/* $VF was: spr┓‼ */()) == 0) {
         return this;
      }

      long[] along1 = new long[j + 63 >>> 6 << 1];
      boolean flag = true;
      long[] along = along1;
      System.arraycopy(this.spr_u201C_, 0, along, 0, k);

      while (--i >= 0) {
         spr_u222D__u203C_/* $VF was: spr∭‼ */(along, k, j, aint);
         k = spr_u2159__u203C_/* $VF was: spr⅙‼ */(along, 0, along.length, j, aint);
      }

      return new sprhrh(along, 0, k);
   }

   @Override
   public boolean equals(Object object) {
      if (!(object instanceof sprhrh)) {
         return false;
      }

      sprhrh sprhrhx;
      sprhrh sprhrhx__local411_14 = sprhrhx = (sprhrh)object;
      int i = this.spr_u2513__u203C_/* $VF was: spr┓‼ */();
      if (sprhrhx__local411_14.spr_u2513__u203C_/* $VF was: spr┓‼ */() != i) {
         return false;
      }

      int j;
      for (int k = j = 0; k < i; k = ++j) {
         if (this.spr_u201C_[j] != sprhrhx__local411_14.spr_u201C_[j]) {
            return false;
         }
      }

      return true;
   }

   public sprhrh spr_u25A4__u233B_/* $VF was: spr▤⌻ */(sprhrh sprhrh, int i, int[] aint) {
      int j;
      if ((j = this.spr_u25A5__u2020_/* $VF was: spr▥† */()) == 0) {
         return this;
      }

      int k;
      if ((k = sprhrh.spr_u25A5__u2020_/* $VF was: spr▥† */()) == 0) {
         return sprhrh;
      }

      sprhrh sprhrhx = this;
      sprhrh sprhrhxx = sprhrh;
      if (j > k) {
         sprhrhx = sprhrh;
         sprhrhxx = this;
         int i5 = j;
         j = k;
         k = i5;
      }

      int l = j + 63 >>> 6;
      int i1 = k + 63 >>> 6;
      int j1 = j + k + 62 >>> 6;
      if (l == 1) {
         long k3;
         if ((k3 = sprhrhx.spr_u201C_[0]) == 1L) {
            return sprhrhxx;
         }

         long[] along7 = new long[j1];
         boolean flag = true;
         long[] along3 = along7;
         spr_u2449__u203C_/* $VF was: spr⑉‼ */(k3, sprhrhxx.spr_u201C_, i1, along3, 0);
         return new sprhrh(along3, 0, j1);
      } else {
         int k1 = k + 7 + 63 >>> 6;
         int[] aint2 = new int[16];
         boolean flag1 = true;
         int[] aint1 = aint2;
         long[] along5 = new long[k1 << 4];
         flag1 = true;
         long[] along = along5;
         int l1 = k1;
         int i4 = 2;
         aint1[1] = l1;
         System.arraycopy(sprhrhxx.spr_u201C_, 0, along, l1, i1);

         for (int i2 = 2; i4 < 16; i4 = ++i2) {
            aint1[i2] = l1 += k1;
            if ((i2 & 1) == 0) {
               spr_u2590__u203B_/* $VF was: spr▐※ */(along, l1 >>> 1, along, l1, k1, 1);
            } else {
               spr_u258E__u203C_/* $VF was: spr▎‼ */(along, k1, along, l1 - k1, along, l1, k1);
            }
         }

         long[] along6 = new long[along.length];
         flag1 = true;
         long[] along4 = along6;
         spr_u2590__u203B_/* $VF was: spr▐※ */(along, 0, along4, 0, along.length, 4);
         long[] along1 = sprhrhx.spr_u201C_;
         long[] along8 = new long[j1 << 3];
         boolean flag2 = true;
         long[] along2 = along8;
         byte b0 = 15;
         int j2 = 0;

         for (int j4 = j2; j4 < l; j4 = ++j2) {
            long k2 = along1[j2];
            int l2 = j2;
            long k4 = k2;

            while (true) {
               int i3 = (int)k4 & b0;
               long l3;
               int j3 = (int)(l3 = k2 >>> 4) & b0;
               spr_u203B__u2030_/* $VF was: spr※‰ */(along2, l2, along, aint1[i3], along4, aint1[j3], k1);
               if ((k2 = l3 >>> 4) == 0L) {
                  break;
               }

               l2 += j1;
               k4 = k2;
            }
         }

         int l4 = j2 = along2.length;

         while ((j2 = l4 - j1) != 0) {
            l4 = j2;
            spr_u2579__u203C_/* $VF was: spr╹‼ */(along2, j2 - j1, along2, j2, j1, 8);
         }

         return new sprhrh(along2, 0, j1);
      }
   }

   @Override
   public int hashCode() {
      int i = this.spr_u2513__u203C_/* $VF was: spr┓‼ */();
      int j = 1;

      int k;
      for (int j1 = k = 0; j1 < i; j1 = k) {
         long l = this.spr_u201C_[k];
         int i1;
         j1 = ((i1 = j * 31) ^ (int)l) * 31;
         long k1 = l >>> 32;
         k++;
         j = j1 ^ (int)k1;
      }

      return j;
   }

   public sprhrh spr_u2592__u203C_/* $VF was: spr▒‼ */() {
      if (this.spr_u201C_.length == 0) {
         long[] along1 = new long[1];
         boolean flag = true;
         along1[0] = 1L;
         return new sprhrh(along1);
      } else {
         int i = Math.max(1, this.spr_u2513__u203C_/* $VF was: spr┓‼ */());
         long[] along;
         (along = this.spr_u2509__u203C_/* $VF was: spr┉‼ */(i))[0] ^= 1L;
         return new sprhrh(along);
      }
   }

   public sprhrh spr_u322F__u20E0__u233B_/* $VF was: spr㈯⃠⌻ */(sprhrh sprhrh, int i, int[] aint) {
      int j;
      if ((j = this.spr_u25A5__u2020_/* $VF was: spr▥† */()) == 0) {
         return this;
      }

      int k;
      if ((k = sprhrh.spr_u25A5__u2020_/* $VF was: spr▥† */()) == 0) {
         return sprhrh;
      }

      sprhrh sprhrhx = this;
      sprhrh sprhrhxx = sprhrh;
      if (j > k) {
         sprhrhx = sprhrh;
         sprhrhxx = this;
         int k4 = j;
         j = k;
         k = k4;
      }

      int l = j + 63 >>> 6;
      int i1 = k + 63 >>> 6;
      int j1 = j + k + 62 >>> 6;
      if (l == 1) {
         long i3;
         if ((i3 = sprhrhx.spr_u201C_[0]) == 1L) {
            return sprhrhxx;
         }

         long[] along7 = new long[j1];
         boolean flag = true;
         long[] along3 = along7;
         spr_u2449__u203C_/* $VF was: spr⑉‼ */(i3, sprhrhxx.spr_u201C_, i1, along3, 0);
         return spr_u2446__u203C_/* $VF was: spr⑆‼ */(along3, 0, j1, i, aint);
      } else {
         int k1 = k + 7 + 63 >>> 6;
         int[] aint2 = new int[16];
         boolean flag1 = true;
         int[] aint1 = aint2;
         long[] along5 = new long[k1 << 4];
         flag1 = true;
         long[] along = along5;
         int l1 = k1;
         int i4 = 2;
         aint1[1] = l1;
         System.arraycopy(sprhrhxx.spr_u201C_, 0, along, l1, i1);

         for (int i2 = 2; i4 < 16; i4 = ++i2) {
            aint1[i2] = l1 += k1;
            if ((i2 & 1) == 0) {
               spr_u2590__u203B_/* $VF was: spr▐※ */(along, l1 >>> 1, along, l1, k1, 1);
            } else {
               spr_u258E__u203C_/* $VF was: spr▎‼ */(along, k1, along, l1 - k1, along, l1, k1);
            }
         }

         long[] along6 = new long[along.length];
         flag1 = true;
         long[] along4 = along6;
         spr_u2590__u203B_/* $VF was: spr▐※ */(along, 0, along4, 0, along.length, 4);
         long[] along1 = sprhrhx.spr_u201C_;
         long[] along8 = new long[j1];
         int l4 = 1;
         long[] along2 = along8;
         byte b0 = 15;
         byte b1 = 56;

         for (byte b4 = b1; b4 >= 0; b4 = b1) {
            byte b2;
            for (byte b5 = b2 = 1; b5 < l; b5 = b2) {
               int j2;
               int k2 = (j2 = (int)(along1[b2] >>> b1)) & b0;
               int l2 = j2 >>> 4 & b0;
               int j4 = b2 - 1;
               l4 = aint1[k2];
               b2 += 2;
               spr_u203B__u2030_/* $VF was: spr※‰ */(along2, j4, along, l4, along4, aint1[l2], k1);
            }

            b1 -= 8;
            spr_u00A9__u203C_/* $VF was: spr©‼ */(along2, 0, j1, 8);
         }

         for (byte b6 = b1 = 56; b6 >= 0; b6 = b1) {
            byte b3;
            for (byte b7 = b3 = 0; b7 < l; b7 = b3) {
               int j3;
               int k3 = (j3 = (int)(along1[b3] >>> b1)) & b0;
               int l3 = j3 >>> 4 & b0;
               byte b8 = b3;
               l4 = aint1[k3];
               b3 += 2;
               spr_u203B__u2030_/* $VF was: spr※‰ */(along2, b8, along, l4, along4, aint1[l3], k1);
            }

            if (b1 > 0) {
               spr_u00A9__u203C_/* $VF was: spr©‼ */(along2, 0, j1, 8);
            }

            b1 -= 8;
         }

         return spr_u2446__u203C_/* $VF was: spr⑆‼ */(along2, 0, j1, i, aint);
      }
   }

   public int spr_u2031__u203C_/* $VF was: spr‱‼ */(int i) {
      long[] along = this.spr_u201C_;
      if ((i = Math.min(i, along.length)) < 1) {
         return 0;
      }

      if (along[0] != 0L) {
         long[] along1 = along;

         while (along1[--i] == 0L) {
            along1 = along;
         }

         return i + 1;
      } else {
         while (along[--i] == 0L) {
            if (i <= 0) {
               return 0;
            }
         }

         return i + 1;
      }
   }

   public sprhrh spr_u25A0__u203C_/* $VF was: spr■‼ */(int i, int[] aint) {
      int j;
      if ((j = this.spr_u2513__u203C_/* $VF was: spr┓‼ */()) == 0) {
         return this;
      }

      int k;
      long[] along1 = new long[k = j << 1];
      int i2 = 1;
      long[] along = along1;

      int l;
      for (int j1 = l = 0; j1 < k; j1 = l) {
         long i1 = this.spr_u201C_[l >>> 1];
         i2 = l;
         long j2 = spr_u257A__u203C_/* $VF was: spr╺‼ */((int)i1);
         l++;
         along[i2] = j2;
         int l1 = l;
         long k1 = i1 >>> 32;
         l++;
         along[l1] = spr_u257A__u203C_/* $VF was: spr╺‼ */((int)k1);
      }

      return new sprhrh(along, 0, spr_u2159__u203C_/* $VF was: spr⅙‼ */(along, 0, along.length, i, aint));
   }

   public int spr_u2031__u2013_/* $VF was: spr‱– */() {
      return this.spr_u201C_.length;
   }

   public void spr_u258A__u233B_/* $VF was: spr▊⌻ */(long[] along, int i) {
      System.arraycopy(this.spr_u201C_, 0, along, i, this.spr_u201C_.length);
   }

   

   public BigInteger spr_u2158__u203C_/* $VF was: spr⅘‼ */() {
      int i;
      if ((i = this.spr_u2513__u203C_/* $VF was: spr┓‼ */()) == 0) {
         return sprck.spr_u2020_;
      }

      long j = this.spr_u201C_[i - 1];
      byte[] abyte2 = new byte[8];
      byte b1 = 1;
      byte[] abyte = abyte2;
      int k = 0;
      boolean flag = false;

      int l;
      for (int l1 = l = 7; l1 >= 0; l1 = --l) {
         byte b0 = (byte)(j >>> 8 * l);
         if (flag || b0 != 0) {
            flag = true;
            abyte[k++] = b0;
         }
      }

      abyte2 = new byte[8 * (i - 1) + k];
      byte[] abyte1 = abyte2;

      int i1;
      for (int i2 = i1 = 0; i2 < k; i2 = i1) {
         int l2 = i1;
         b1 = abyte[i1];
         i1++;
         abyte1[l2] = b1;
      }

      for (int j2 = i1 = i - 2; j2 >= 0; j2 = --i1) {
         long j1 = this.spr_u201C_[i1];

         int k1;
         for (int k2 = k1 = 7; k2 >= 0; k2 = k1) {
            int i3 = k++;
            b1 = (byte)(j1 >>> 8 * k1);
            k1--;
            abyte1[i3] = b1;
         }
      }

      return new BigInteger(1, abyte1);
   }

   @Override
   public Object clone() {
      return new sprhrh(sproze.spr_u257E__u201D_/* $VF was: spr╾” */(this.spr_u201C_));
   }

   public sprhrh spr_u322F__u20E0__u203B_/* $VF was: spr㈯⃠※ */(int i, int[] aint) {
      long[] along = sproze.spr_u257E__u201D_/* $VF was: spr╾” */(this.spr_u201C_);
      int j = spr_u2159__u203C_/* $VF was: spr⅙‼ */(along, 0, along.length, i, aint);
      return new sprhrh(along, 0, j);
   }

   public boolean spr_u224C_/* $VF was: spr≌ */() {
      long[] along = this.spr_u201C_;
      if (this.spr_u201C_[0] != 1L) {
         return false;
      }

      int i;
      for (int j = i = 1; j < along.length; j = ++i) {
         if (along[i] != 0L) {
            return false;
         }
      }

      return true;
   }

   public int spr_u25A5__u2020_/* $VF was: spr▥† */() {
      int i = this.spr_u201C_.length;

      while (i != 0) {
         long j;
         if ((j = this.spr_u201C_[--i]) != 0L) {
            return (i << 6) + spr_u2540__u203C_/* $VF was: spr╀‼ */(j);
         }
      }

      return 0;
   }

   @Override
   public String toString() {
      int i;
      if ((i = this.spr_u2513__u203C_/* $VF was: spr┓‼ */()) == 0) {
         return "0";
      }

      StringBuffer stringbuffer = new StringBuffer(Long.toBinaryString(this.spr_u201C_[--i]));

      while (--i >= 0) {
         String s;
         int j;
         if ((j = (s = Long.toBinaryString(this.spr_u201C_[i])).length()) < 64) {
            stringbuffer.append("0000000000000000000000000000000000000000000000000000000000000000".substring(j));
         }

         stringbuffer.append(s);
      }

      return stringbuffer.toString();
   }

   public boolean spr_u21AE_/* $VF was: spr↮ */() {
      long[] along = this.spr_u201C_;

      int i;
      for (int j = i = 0; j < along.length; j = ++i) {
         if (along[i] != 0L) {
            return false;
         }
      }

      return true;
   }

   

   static {
      short[] recoveredStaticArray0_0 = new short[256];
      boolean flag = true;
      recoveredStaticArray0_0[0] = 0;
      recoveredStaticArray0_0[1] = 1;
      recoveredStaticArray0_0[2] = 4;
      recoveredStaticArray0_0[3] = 5;
      recoveredStaticArray0_0[4] = 16;
      recoveredStaticArray0_0[5] = 17;
      recoveredStaticArray0_0[6] = 20;
      recoveredStaticArray0_0[7] = 21;
      recoveredStaticArray0_0[8] = 64;
      recoveredStaticArray0_0[9] = 65;
      recoveredStaticArray0_0[10] = 68;
      recoveredStaticArray0_0[11] = 69;
      recoveredStaticArray0_0[12] = 80;
      recoveredStaticArray0_0[13] = 81;
      recoveredStaticArray0_0[14] = 84;
      recoveredStaticArray0_0[15] = 85;
      recoveredStaticArray0_0[16] = 256;
      recoveredStaticArray0_0[17] = 257;
      recoveredStaticArray0_0[18] = 260;
      recoveredStaticArray0_0[19] = 261;
      recoveredStaticArray0_0[20] = 272;
      recoveredStaticArray0_0[21] = 273;
      recoveredStaticArray0_0[22] = 276;
      recoveredStaticArray0_0[23] = 277;
      recoveredStaticArray0_0[24] = 320;
      recoveredStaticArray0_0[25] = 321;
      recoveredStaticArray0_0[26] = 324;
      recoveredStaticArray0_0[27] = 325;
      recoveredStaticArray0_0[28] = 336;
      recoveredStaticArray0_0[29] = 337;
      recoveredStaticArray0_0[30] = 340;
      recoveredStaticArray0_0[31] = 341;
      recoveredStaticArray0_0[32] = 1024;
      recoveredStaticArray0_0[33] = 1025;
      recoveredStaticArray0_0[34] = 1028;
      recoveredStaticArray0_0[35] = 1029;
      recoveredStaticArray0_0[36] = 1040;
      recoveredStaticArray0_0[37] = 1041;
      recoveredStaticArray0_0[38] = 1044;
      recoveredStaticArray0_0[39] = 1045;
      recoveredStaticArray0_0[40] = 1088;
      recoveredStaticArray0_0[41] = 1089;
      recoveredStaticArray0_0[42] = 1092;
      recoveredStaticArray0_0[43] = 1093;
      recoveredStaticArray0_0[44] = 1104;
      recoveredStaticArray0_0[45] = 1105;
      recoveredStaticArray0_0[46] = 1108;
      recoveredStaticArray0_0[47] = 1109;
      recoveredStaticArray0_0[48] = 1280;
      recoveredStaticArray0_0[49] = 1281;
      recoveredStaticArray0_0[50] = 1284;
      recoveredStaticArray0_0[51] = 1285;
      recoveredStaticArray0_0[52] = 1296;
      recoveredStaticArray0_0[53] = 1297;
      recoveredStaticArray0_0[54] = 1300;
      recoveredStaticArray0_0[55] = 1301;
      recoveredStaticArray0_0[56] = 1344;
      recoveredStaticArray0_0[57] = 1345;
      recoveredStaticArray0_0[58] = 1348;
      recoveredStaticArray0_0[59] = 1349;
      recoveredStaticArray0_0[60] = 1360;
      recoveredStaticArray0_0[61] = 1361;
      recoveredStaticArray0_0[62] = 1364;
      recoveredStaticArray0_0[63] = 1365;
      recoveredStaticArray0_0[64] = 4096;
      recoveredStaticArray0_0[65] = 4097;
      recoveredStaticArray0_0[66] = 4100;
      recoveredStaticArray0_0[67] = 4101;
      recoveredStaticArray0_0[68] = 4112;
      recoveredStaticArray0_0[69] = 4113;
      recoveredStaticArray0_0[70] = 4116;
      recoveredStaticArray0_0[71] = 4117;
      recoveredStaticArray0_0[72] = 4160;
      recoveredStaticArray0_0[73] = 4161;
      recoveredStaticArray0_0[74] = 4164;
      recoveredStaticArray0_0[75] = 4165;
      recoveredStaticArray0_0[76] = 4176;
      recoveredStaticArray0_0[77] = 4177;
      recoveredStaticArray0_0[78] = 4180;
      recoveredStaticArray0_0[79] = 4181;
      recoveredStaticArray0_0[80] = 4352;
      recoveredStaticArray0_0[81] = 4353;
      recoveredStaticArray0_0[82] = 4356;
      recoveredStaticArray0_0[83] = 4357;
      recoveredStaticArray0_0[84] = 4368;
      recoveredStaticArray0_0[85] = 4369;
      recoveredStaticArray0_0[86] = 4372;
      recoveredStaticArray0_0[87] = 4373;
      recoveredStaticArray0_0[88] = 4416;
      recoveredStaticArray0_0[89] = 4417;
      recoveredStaticArray0_0[90] = 4420;
      recoveredStaticArray0_0[91] = 4421;
      recoveredStaticArray0_0[92] = 4432;
      recoveredStaticArray0_0[93] = 4433;
      recoveredStaticArray0_0[94] = 4436;
      recoveredStaticArray0_0[95] = 4437;
      recoveredStaticArray0_0[96] = 5120;
      recoveredStaticArray0_0[97] = 5121;
      recoveredStaticArray0_0[98] = 5124;
      recoveredStaticArray0_0[99] = 5125;
      recoveredStaticArray0_0[100] = 5136;
      recoveredStaticArray0_0[101] = 5137;
      recoveredStaticArray0_0[102] = 5140;
      recoveredStaticArray0_0[103] = 5141;
      recoveredStaticArray0_0[104] = 5184;
      recoveredStaticArray0_0[105] = 5185;
      recoveredStaticArray0_0[106] = 5188;
      recoveredStaticArray0_0[107] = 5189;
      recoveredStaticArray0_0[108] = 5200;
      recoveredStaticArray0_0[109] = 5201;
      recoveredStaticArray0_0[110] = 5204;
      recoveredStaticArray0_0[111] = 5205;
      recoveredStaticArray0_0[112] = 5376;
      recoveredStaticArray0_0[113] = 5377;
      recoveredStaticArray0_0[114] = 5380;
      recoveredStaticArray0_0[115] = 5381;
      recoveredStaticArray0_0[116] = 5392;
      recoveredStaticArray0_0[117] = 5393;
      recoveredStaticArray0_0[118] = 5396;
      recoveredStaticArray0_0[119] = 5397;
      recoveredStaticArray0_0[120] = 5440;
      recoveredStaticArray0_0[121] = 5441;
      recoveredStaticArray0_0[122] = 5444;
      recoveredStaticArray0_0[123] = 5445;
      recoveredStaticArray0_0[124] = 5456;
      recoveredStaticArray0_0[125] = 5457;
      recoveredStaticArray0_0[126] = 5460;
      recoveredStaticArray0_0[127] = 5461;
      recoveredStaticArray0_0[128] = 16384;
      recoveredStaticArray0_0[129] = 16385;
      recoveredStaticArray0_0[130] = 16388;
      recoveredStaticArray0_0[131] = 16389;
      recoveredStaticArray0_0[132] = 16400;
      recoveredStaticArray0_0[133] = 16401;
      recoveredStaticArray0_0[134] = 16404;
      recoveredStaticArray0_0[135] = 16405;
      recoveredStaticArray0_0[136] = 16448;
      recoveredStaticArray0_0[137] = 16449;
      recoveredStaticArray0_0[138] = 16452;
      recoveredStaticArray0_0[139] = 16453;
      recoveredStaticArray0_0[140] = 16464;
      recoveredStaticArray0_0[141] = 16465;
      recoveredStaticArray0_0[142] = 16468;
      recoveredStaticArray0_0[143] = 16469;
      recoveredStaticArray0_0[144] = 16640;
      recoveredStaticArray0_0[145] = 16641;
      recoveredStaticArray0_0[146] = 16644;
      recoveredStaticArray0_0[147] = 16645;
      recoveredStaticArray0_0[148] = 16656;
      recoveredStaticArray0_0[149] = 16657;
      recoveredStaticArray0_0[150] = 16660;
      recoveredStaticArray0_0[151] = 16661;
      recoveredStaticArray0_0[152] = 16704;
      recoveredStaticArray0_0[153] = 16705;
      recoveredStaticArray0_0[154] = 16708;
      recoveredStaticArray0_0[155] = 16709;
      recoveredStaticArray0_0[156] = 16720;
      recoveredStaticArray0_0[157] = 16721;
      recoveredStaticArray0_0[158] = 16724;
      recoveredStaticArray0_0[159] = 16725;
      recoveredStaticArray0_0[160] = 17408;
      recoveredStaticArray0_0[161] = 17409;
      recoveredStaticArray0_0[162] = 17412;
      recoveredStaticArray0_0[163] = 17413;
      recoveredStaticArray0_0[164] = 17424;
      recoveredStaticArray0_0[165] = 17425;
      recoveredStaticArray0_0[166] = 17428;
      recoveredStaticArray0_0[167] = 17429;
      recoveredStaticArray0_0[168] = 17472;
      recoveredStaticArray0_0[169] = 17473;
      recoveredStaticArray0_0[170] = 17476;
      recoveredStaticArray0_0[171] = 17477;
      recoveredStaticArray0_0[172] = 17488;
      recoveredStaticArray0_0[173] = 17489;
      recoveredStaticArray0_0[174] = 17492;
      recoveredStaticArray0_0[175] = 17493;
      recoveredStaticArray0_0[176] = 17664;
      recoveredStaticArray0_0[177] = 17665;
      recoveredStaticArray0_0[178] = 17668;
      recoveredStaticArray0_0[179] = 17669;
      recoveredStaticArray0_0[180] = 17680;
      recoveredStaticArray0_0[181] = 17681;
      recoveredStaticArray0_0[182] = 17684;
      recoveredStaticArray0_0[183] = 17685;
      recoveredStaticArray0_0[184] = 17728;
      recoveredStaticArray0_0[185] = 17729;
      recoveredStaticArray0_0[186] = 17732;
      recoveredStaticArray0_0[187] = 17733;
      recoveredStaticArray0_0[188] = 17744;
      recoveredStaticArray0_0[189] = 17745;
      recoveredStaticArray0_0[190] = 17748;
      recoveredStaticArray0_0[191] = 17749;
      recoveredStaticArray0_0[192] = 20480;
      recoveredStaticArray0_0[193] = 20481;
      recoveredStaticArray0_0[194] = 20484;
      recoveredStaticArray0_0[195] = 20485;
      recoveredStaticArray0_0[196] = 20496;
      recoveredStaticArray0_0[197] = 20497;
      recoveredStaticArray0_0[198] = 20500;
      recoveredStaticArray0_0[199] = 20501;
      recoveredStaticArray0_0[200] = 20544;
      recoveredStaticArray0_0[201] = 20545;
      recoveredStaticArray0_0[202] = 20548;
      recoveredStaticArray0_0[203] = 20549;
      recoveredStaticArray0_0[204] = 20560;
      recoveredStaticArray0_0[205] = 20561;
      recoveredStaticArray0_0[206] = 20564;
      recoveredStaticArray0_0[207] = 20565;
      recoveredStaticArray0_0[208] = 20736;
      recoveredStaticArray0_0[209] = 20737;
      recoveredStaticArray0_0[210] = 20740;
      recoveredStaticArray0_0[211] = 20741;
      recoveredStaticArray0_0[212] = 20752;
      recoveredStaticArray0_0[213] = 20753;
      recoveredStaticArray0_0[214] = 20756;
      recoveredStaticArray0_0[215] = 20757;
      recoveredStaticArray0_0[216] = 20800;
      recoveredStaticArray0_0[217] = 20801;
      recoveredStaticArray0_0[218] = 20804;
      recoveredStaticArray0_0[219] = 20805;
      recoveredStaticArray0_0[220] = 20816;
      recoveredStaticArray0_0[221] = 20817;
      recoveredStaticArray0_0[222] = 20820;
      recoveredStaticArray0_0[223] = 20821;
      recoveredStaticArray0_0[224] = 21504;
      recoveredStaticArray0_0[225] = 21505;
      recoveredStaticArray0_0[226] = 21508;
      recoveredStaticArray0_0[227] = 21509;
      recoveredStaticArray0_0[228] = 21520;
      recoveredStaticArray0_0[229] = 21521;
      recoveredStaticArray0_0[230] = 21524;
      recoveredStaticArray0_0[231] = 21525;
      recoveredStaticArray0_0[232] = 21568;
      recoveredStaticArray0_0[233] = 21569;
      recoveredStaticArray0_0[234] = 21572;
      recoveredStaticArray0_0[235] = 21573;
      recoveredStaticArray0_0[236] = 21584;
      recoveredStaticArray0_0[237] = 21585;
      recoveredStaticArray0_0[238] = 21588;
      recoveredStaticArray0_0[239] = 21589;
      recoveredStaticArray0_0[240] = 21760;
      recoveredStaticArray0_0[241] = 21761;
      recoveredStaticArray0_0[242] = 21764;
      recoveredStaticArray0_0[243] = 21765;
      recoveredStaticArray0_0[244] = 21776;
      recoveredStaticArray0_0[245] = 21777;
      recoveredStaticArray0_0[246] = 21780;
      recoveredStaticArray0_0[247] = 21781;
      recoveredStaticArray0_0[248] = 21824;
      recoveredStaticArray0_0[249] = 21825;
      recoveredStaticArray0_0[250] = 21828;
      recoveredStaticArray0_0[251] = 21829;
      recoveredStaticArray0_0[252] = 21840;
      recoveredStaticArray0_0[253] = 21841;
      recoveredStaticArray0_0[254] = 21844;
      recoveredStaticArray0_0[255] = 21845;
      spr_u201D_ = (short[])recoveredStaticArray0_0;
      int[] recoveredStaticArray0_1 = new int[128];
      flag = true;
      recoveredStaticArray0_1[0] = 0;
      recoveredStaticArray0_1[1] = 1;
      recoveredStaticArray0_1[2] = 8;
      recoveredStaticArray0_1[3] = 9;
      recoveredStaticArray0_1[4] = 64;
      recoveredStaticArray0_1[5] = 65;
      recoveredStaticArray0_1[6] = 72;
      recoveredStaticArray0_1[7] = 73;
      recoveredStaticArray0_1[8] = 512;
      recoveredStaticArray0_1[9] = 513;
      recoveredStaticArray0_1[10] = 520;
      recoveredStaticArray0_1[11] = 521;
      recoveredStaticArray0_1[12] = 576;
      recoveredStaticArray0_1[13] = 577;
      recoveredStaticArray0_1[14] = 584;
      recoveredStaticArray0_1[15] = 585;
      recoveredStaticArray0_1[16] = 4096;
      recoveredStaticArray0_1[17] = 4097;
      recoveredStaticArray0_1[18] = 4104;
      recoveredStaticArray0_1[19] = 4105;
      recoveredStaticArray0_1[20] = 4160;
      recoveredStaticArray0_1[21] = 4161;
      recoveredStaticArray0_1[22] = 4168;
      recoveredStaticArray0_1[23] = 4169;
      recoveredStaticArray0_1[24] = 4608;
      recoveredStaticArray0_1[25] = 4609;
      recoveredStaticArray0_1[26] = 4616;
      recoveredStaticArray0_1[27] = 4617;
      recoveredStaticArray0_1[28] = 4672;
      recoveredStaticArray0_1[29] = 4673;
      recoveredStaticArray0_1[30] = 4680;
      recoveredStaticArray0_1[31] = 4681;
      recoveredStaticArray0_1[32] = 32768;
      recoveredStaticArray0_1[33] = 32769;
      recoveredStaticArray0_1[34] = 32776;
      recoveredStaticArray0_1[35] = 32777;
      recoveredStaticArray0_1[36] = 32832;
      recoveredStaticArray0_1[37] = 32833;
      recoveredStaticArray0_1[38] = 32840;
      recoveredStaticArray0_1[39] = 32841;
      recoveredStaticArray0_1[40] = 33280;
      recoveredStaticArray0_1[41] = 33281;
      recoveredStaticArray0_1[42] = 33288;
      recoveredStaticArray0_1[43] = 33289;
      recoveredStaticArray0_1[44] = 33344;
      recoveredStaticArray0_1[45] = 33345;
      recoveredStaticArray0_1[46] = 33352;
      recoveredStaticArray0_1[47] = 33353;
      recoveredStaticArray0_1[48] = 36864;
      recoveredStaticArray0_1[49] = 36865;
      recoveredStaticArray0_1[50] = 36872;
      recoveredStaticArray0_1[51] = 36873;
      recoveredStaticArray0_1[52] = 36928;
      recoveredStaticArray0_1[53] = 36929;
      recoveredStaticArray0_1[54] = 36936;
      recoveredStaticArray0_1[55] = 36937;
      recoveredStaticArray0_1[56] = 37376;
      recoveredStaticArray0_1[57] = 37377;
      recoveredStaticArray0_1[58] = 37384;
      recoveredStaticArray0_1[59] = 37385;
      recoveredStaticArray0_1[60] = 37440;
      recoveredStaticArray0_1[61] = 37441;
      recoveredStaticArray0_1[62] = 37448;
      recoveredStaticArray0_1[63] = 37449;
      recoveredStaticArray0_1[64] = 262144;
      recoveredStaticArray0_1[65] = 262145;
      recoveredStaticArray0_1[66] = 262152;
      recoveredStaticArray0_1[67] = 262153;
      recoveredStaticArray0_1[68] = 262208;
      recoveredStaticArray0_1[69] = 262209;
      recoveredStaticArray0_1[70] = 262216;
      recoveredStaticArray0_1[71] = 262217;
      recoveredStaticArray0_1[72] = 262656;
      recoveredStaticArray0_1[73] = 262657;
      recoveredStaticArray0_1[74] = 262664;
      recoveredStaticArray0_1[75] = 262665;
      recoveredStaticArray0_1[76] = 262720;
      recoveredStaticArray0_1[77] = 262721;
      recoveredStaticArray0_1[78] = 262728;
      recoveredStaticArray0_1[79] = 262729;
      recoveredStaticArray0_1[80] = 266240;
      recoveredStaticArray0_1[81] = 266241;
      recoveredStaticArray0_1[82] = 266248;
      recoveredStaticArray0_1[83] = 266249;
      recoveredStaticArray0_1[84] = 266304;
      recoveredStaticArray0_1[85] = 266305;
      recoveredStaticArray0_1[86] = 266312;
      recoveredStaticArray0_1[87] = 266313;
      recoveredStaticArray0_1[88] = 266752;
      recoveredStaticArray0_1[89] = 266753;
      recoveredStaticArray0_1[90] = 266760;
      recoveredStaticArray0_1[91] = 266761;
      recoveredStaticArray0_1[92] = 266816;
      recoveredStaticArray0_1[93] = 266817;
      recoveredStaticArray0_1[94] = 266824;
      recoveredStaticArray0_1[95] = 266825;
      recoveredStaticArray0_1[96] = 294912;
      recoveredStaticArray0_1[97] = 294913;
      recoveredStaticArray0_1[98] = 294920;
      recoveredStaticArray0_1[99] = 294921;
      recoveredStaticArray0_1[100] = 294976;
      recoveredStaticArray0_1[101] = 294977;
      recoveredStaticArray0_1[102] = 294984;
      recoveredStaticArray0_1[103] = 294985;
      recoveredStaticArray0_1[104] = 295424;
      recoveredStaticArray0_1[105] = 295425;
      recoveredStaticArray0_1[106] = 295432;
      recoveredStaticArray0_1[107] = 295433;
      recoveredStaticArray0_1[108] = 295488;
      recoveredStaticArray0_1[109] = 295489;
      recoveredStaticArray0_1[110] = 295496;
      recoveredStaticArray0_1[111] = 295497;
      recoveredStaticArray0_1[112] = 299008;
      recoveredStaticArray0_1[113] = 299009;
      recoveredStaticArray0_1[114] = 299016;
      recoveredStaticArray0_1[115] = 299017;
      recoveredStaticArray0_1[116] = 299072;
      recoveredStaticArray0_1[117] = 299073;
      recoveredStaticArray0_1[118] = 299080;
      recoveredStaticArray0_1[119] = 299081;
      recoveredStaticArray0_1[120] = 299520;
      recoveredStaticArray0_1[121] = 299521;
      recoveredStaticArray0_1[122] = 299528;
      recoveredStaticArray0_1[123] = 299529;
      recoveredStaticArray0_1[124] = 299584;
      recoveredStaticArray0_1[125] = 299585;
      recoveredStaticArray0_1[126] = 299592;
      recoveredStaticArray0_1[127] = 299593;
      spr_u2018_ = recoveredStaticArray0_1;
      int[] recoveredStaticArray0_2 = new int[256];
      flag = true;
      recoveredStaticArray0_2[0] = 0;
      recoveredStaticArray0_2[1] = 1;
      recoveredStaticArray0_2[2] = 16;
      recoveredStaticArray0_2[3] = 17;
      recoveredStaticArray0_2[4] = 256;
      recoveredStaticArray0_2[5] = 257;
      recoveredStaticArray0_2[6] = 272;
      recoveredStaticArray0_2[7] = 273;
      recoveredStaticArray0_2[8] = 4096;
      recoveredStaticArray0_2[9] = 4097;
      recoveredStaticArray0_2[10] = 4112;
      recoveredStaticArray0_2[11] = 4113;
      recoveredStaticArray0_2[12] = 4352;
      recoveredStaticArray0_2[13] = 4353;
      recoveredStaticArray0_2[14] = 4368;
      recoveredStaticArray0_2[15] = 4369;
      recoveredStaticArray0_2[16] = 65536;
      recoveredStaticArray0_2[17] = 65537;
      recoveredStaticArray0_2[18] = 65552;
      recoveredStaticArray0_2[19] = 65553;
      recoveredStaticArray0_2[20] = 65792;
      recoveredStaticArray0_2[21] = 65793;
      recoveredStaticArray0_2[22] = 65808;
      recoveredStaticArray0_2[23] = 65809;
      recoveredStaticArray0_2[24] = 69632;
      recoveredStaticArray0_2[25] = 69633;
      recoveredStaticArray0_2[26] = 69648;
      recoveredStaticArray0_2[27] = 69649;
      recoveredStaticArray0_2[28] = 69888;
      recoveredStaticArray0_2[29] = 69889;
      recoveredStaticArray0_2[30] = 69904;
      recoveredStaticArray0_2[31] = 69905;
      recoveredStaticArray0_2[32] = 1048576;
      recoveredStaticArray0_2[33] = 1048577;
      recoveredStaticArray0_2[34] = 1048592;
      recoveredStaticArray0_2[35] = 1048593;
      recoveredStaticArray0_2[36] = 1048832;
      recoveredStaticArray0_2[37] = 1048833;
      recoveredStaticArray0_2[38] = 1048848;
      recoveredStaticArray0_2[39] = 1048849;
      recoveredStaticArray0_2[40] = 1052672;
      recoveredStaticArray0_2[41] = 1052673;
      recoveredStaticArray0_2[42] = 1052688;
      recoveredStaticArray0_2[43] = 1052689;
      recoveredStaticArray0_2[44] = 1052928;
      recoveredStaticArray0_2[45] = 1052929;
      recoveredStaticArray0_2[46] = 1052944;
      recoveredStaticArray0_2[47] = 1052945;
      recoveredStaticArray0_2[48] = 1114112;
      recoveredStaticArray0_2[49] = 1114113;
      recoveredStaticArray0_2[50] = 1114128;
      recoveredStaticArray0_2[51] = 1114129;
      recoveredStaticArray0_2[52] = 1114368;
      recoveredStaticArray0_2[53] = 1114369;
      recoveredStaticArray0_2[54] = 1114384;
      recoveredStaticArray0_2[55] = 1114385;
      recoveredStaticArray0_2[56] = 1118208;
      recoveredStaticArray0_2[57] = 1118209;
      recoveredStaticArray0_2[58] = 1118224;
      recoveredStaticArray0_2[59] = 1118225;
      recoveredStaticArray0_2[60] = 1118464;
      recoveredStaticArray0_2[61] = 1118465;
      recoveredStaticArray0_2[62] = 1118480;
      recoveredStaticArray0_2[63] = 1118481;
      recoveredStaticArray0_2[64] = 16777216;
      recoveredStaticArray0_2[65] = 16777217;
      recoveredStaticArray0_2[66] = 16777232;
      recoveredStaticArray0_2[67] = 16777233;
      recoveredStaticArray0_2[68] = 16777472;
      recoveredStaticArray0_2[69] = 16777473;
      recoveredStaticArray0_2[70] = 16777488;
      recoveredStaticArray0_2[71] = 16777489;
      recoveredStaticArray0_2[72] = 16781312;
      recoveredStaticArray0_2[73] = 16781313;
      recoveredStaticArray0_2[74] = 16781328;
      recoveredStaticArray0_2[75] = 16781329;
      recoveredStaticArray0_2[76] = 16781568;
      recoveredStaticArray0_2[77] = 16781569;
      recoveredStaticArray0_2[78] = 16781584;
      recoveredStaticArray0_2[79] = 16781585;
      recoveredStaticArray0_2[80] = 16842752;
      recoveredStaticArray0_2[81] = 16842753;
      recoveredStaticArray0_2[82] = 16842768;
      recoveredStaticArray0_2[83] = 16842769;
      recoveredStaticArray0_2[84] = 16843008;
      recoveredStaticArray0_2[85] = 16843009;
      recoveredStaticArray0_2[86] = 16843024;
      recoveredStaticArray0_2[87] = 16843025;
      recoveredStaticArray0_2[88] = 16846848;
      recoveredStaticArray0_2[89] = 16846849;
      recoveredStaticArray0_2[90] = 16846864;
      recoveredStaticArray0_2[91] = 16846865;
      recoveredStaticArray0_2[92] = 16847104;
      recoveredStaticArray0_2[93] = 16847105;
      recoveredStaticArray0_2[94] = 16847120;
      recoveredStaticArray0_2[95] = 16847121;
      recoveredStaticArray0_2[96] = 17825792;
      recoveredStaticArray0_2[97] = 17825793;
      recoveredStaticArray0_2[98] = 17825808;
      recoveredStaticArray0_2[99] = 17825809;
      recoveredStaticArray0_2[100] = 17826048;
      recoveredStaticArray0_2[101] = 17826049;
      recoveredStaticArray0_2[102] = 17826064;
      recoveredStaticArray0_2[103] = 17826065;
      recoveredStaticArray0_2[104] = 17829888;
      recoveredStaticArray0_2[105] = 17829889;
      recoveredStaticArray0_2[106] = 17829904;
      recoveredStaticArray0_2[107] = 17829905;
      recoveredStaticArray0_2[108] = 17830144;
      recoveredStaticArray0_2[109] = 17830145;
      recoveredStaticArray0_2[110] = 17830160;
      recoveredStaticArray0_2[111] = 17830161;
      recoveredStaticArray0_2[112] = 17891328;
      recoveredStaticArray0_2[113] = 17891329;
      recoveredStaticArray0_2[114] = 17891344;
      recoveredStaticArray0_2[115] = 17891345;
      recoveredStaticArray0_2[116] = 17891584;
      recoveredStaticArray0_2[117] = 17891585;
      recoveredStaticArray0_2[118] = 17891600;
      recoveredStaticArray0_2[119] = 17891601;
      recoveredStaticArray0_2[120] = 17895424;
      recoveredStaticArray0_2[121] = 17895425;
      recoveredStaticArray0_2[122] = 17895440;
      recoveredStaticArray0_2[123] = 17895441;
      recoveredStaticArray0_2[124] = 17895680;
      recoveredStaticArray0_2[125] = 17895681;
      recoveredStaticArray0_2[126] = 17895696;
      recoveredStaticArray0_2[127] = 17895697;
      recoveredStaticArray0_2[128] = 268435456;
      recoveredStaticArray0_2[129] = 268435457;
      recoveredStaticArray0_2[130] = 268435472;
      recoveredStaticArray0_2[131] = 268435473;
      recoveredStaticArray0_2[132] = 268435712;
      recoveredStaticArray0_2[133] = 268435713;
      recoveredStaticArray0_2[134] = 268435728;
      recoveredStaticArray0_2[135] = 268435729;
      recoveredStaticArray0_2[136] = 268439552;
      recoveredStaticArray0_2[137] = 268439553;
      recoveredStaticArray0_2[138] = 268439568;
      recoveredStaticArray0_2[139] = 268439569;
      recoveredStaticArray0_2[140] = 268439808;
      recoveredStaticArray0_2[141] = 268439809;
      recoveredStaticArray0_2[142] = 268439824;
      recoveredStaticArray0_2[143] = 268439825;
      recoveredStaticArray0_2[144] = 268500992;
      recoveredStaticArray0_2[145] = 268500993;
      recoveredStaticArray0_2[146] = 268501008;
      recoveredStaticArray0_2[147] = 268501009;
      recoveredStaticArray0_2[148] = 268501248;
      recoveredStaticArray0_2[149] = 268501249;
      recoveredStaticArray0_2[150] = 268501264;
      recoveredStaticArray0_2[151] = 268501265;
      recoveredStaticArray0_2[152] = 268505088;
      recoveredStaticArray0_2[153] = 268505089;
      recoveredStaticArray0_2[154] = 268505104;
      recoveredStaticArray0_2[155] = 268505105;
      recoveredStaticArray0_2[156] = 268505344;
      recoveredStaticArray0_2[157] = 268505345;
      recoveredStaticArray0_2[158] = 268505360;
      recoveredStaticArray0_2[159] = 268505361;
      recoveredStaticArray0_2[160] = 269484032;
      recoveredStaticArray0_2[161] = 269484033;
      recoveredStaticArray0_2[162] = 269484048;
      recoveredStaticArray0_2[163] = 269484049;
      recoveredStaticArray0_2[164] = 269484288;
      recoveredStaticArray0_2[165] = 269484289;
      recoveredStaticArray0_2[166] = 269484304;
      recoveredStaticArray0_2[167] = 269484305;
      recoveredStaticArray0_2[168] = 269488128;
      recoveredStaticArray0_2[169] = 269488129;
      recoveredStaticArray0_2[170] = 269488144;
      recoveredStaticArray0_2[171] = 269488145;
      recoveredStaticArray0_2[172] = 269488384;
      recoveredStaticArray0_2[173] = 269488385;
      recoveredStaticArray0_2[174] = 269488400;
      recoveredStaticArray0_2[175] = 269488401;
      recoveredStaticArray0_2[176] = 269549568;
      recoveredStaticArray0_2[177] = 269549569;
      recoveredStaticArray0_2[178] = 269549584;
      recoveredStaticArray0_2[179] = 269549585;
      recoveredStaticArray0_2[180] = 269549824;
      recoveredStaticArray0_2[181] = 269549825;
      recoveredStaticArray0_2[182] = 269549840;
      recoveredStaticArray0_2[183] = 269549841;
      recoveredStaticArray0_2[184] = 269553664;
      recoveredStaticArray0_2[185] = 269553665;
      recoveredStaticArray0_2[186] = 269553680;
      recoveredStaticArray0_2[187] = 269553681;
      recoveredStaticArray0_2[188] = 269553920;
      recoveredStaticArray0_2[189] = 269553921;
      recoveredStaticArray0_2[190] = 269553936;
      recoveredStaticArray0_2[191] = 269553937;
      recoveredStaticArray0_2[192] = 285212672;
      recoveredStaticArray0_2[193] = 285212673;
      recoveredStaticArray0_2[194] = 285212688;
      recoveredStaticArray0_2[195] = 285212689;
      recoveredStaticArray0_2[196] = 285212928;
      recoveredStaticArray0_2[197] = 285212929;
      recoveredStaticArray0_2[198] = 285212944;
      recoveredStaticArray0_2[199] = 285212945;
      recoveredStaticArray0_2[200] = 285216768;
      recoveredStaticArray0_2[201] = 285216769;
      recoveredStaticArray0_2[202] = 285216784;
      recoveredStaticArray0_2[203] = 285216785;
      recoveredStaticArray0_2[204] = 285217024;
      recoveredStaticArray0_2[205] = 285217025;
      recoveredStaticArray0_2[206] = 285217040;
      recoveredStaticArray0_2[207] = 285217041;
      recoveredStaticArray0_2[208] = 285278208;
      recoveredStaticArray0_2[209] = 285278209;
      recoveredStaticArray0_2[210] = 285278224;
      recoveredStaticArray0_2[211] = 285278225;
      recoveredStaticArray0_2[212] = 285278464;
      recoveredStaticArray0_2[213] = 285278465;
      recoveredStaticArray0_2[214] = 285278480;
      recoveredStaticArray0_2[215] = 285278481;
      recoveredStaticArray0_2[216] = 285282304;
      recoveredStaticArray0_2[217] = 285282305;
      recoveredStaticArray0_2[218] = 285282320;
      recoveredStaticArray0_2[219] = 285282321;
      recoveredStaticArray0_2[220] = 285282560;
      recoveredStaticArray0_2[221] = 285282561;
      recoveredStaticArray0_2[222] = 285282576;
      recoveredStaticArray0_2[223] = 285282577;
      recoveredStaticArray0_2[224] = 286261248;
      recoveredStaticArray0_2[225] = 286261249;
      recoveredStaticArray0_2[226] = 286261264;
      recoveredStaticArray0_2[227] = 286261265;
      recoveredStaticArray0_2[228] = 286261504;
      recoveredStaticArray0_2[229] = 286261505;
      recoveredStaticArray0_2[230] = 286261520;
      recoveredStaticArray0_2[231] = 286261521;
      recoveredStaticArray0_2[232] = 286265344;
      recoveredStaticArray0_2[233] = 286265345;
      recoveredStaticArray0_2[234] = 286265360;
      recoveredStaticArray0_2[235] = 286265361;
      recoveredStaticArray0_2[236] = 286265600;
      recoveredStaticArray0_2[237] = 286265601;
      recoveredStaticArray0_2[238] = 286265616;
      recoveredStaticArray0_2[239] = 286265617;
      recoveredStaticArray0_2[240] = 286326784;
      recoveredStaticArray0_2[241] = 286326785;
      recoveredStaticArray0_2[242] = 286326800;
      recoveredStaticArray0_2[243] = 286326801;
      recoveredStaticArray0_2[244] = 286327040;
      recoveredStaticArray0_2[245] = 286327041;
      recoveredStaticArray0_2[246] = 286327056;
      recoveredStaticArray0_2[247] = 286327057;
      recoveredStaticArray0_2[248] = 286330880;
      recoveredStaticArray0_2[249] = 286330881;
      recoveredStaticArray0_2[250] = 286330896;
      recoveredStaticArray0_2[251] = 286330897;
      recoveredStaticArray0_2[252] = 286331136;
      recoveredStaticArray0_2[253] = 286331137;
      recoveredStaticArray0_2[254] = 286331152;
      recoveredStaticArray0_2[255] = 286331153;
      spr_u2031_ = recoveredStaticArray0_2;
      int[] recoveredStaticArray0_3 = new int[128];
      flag = true;
      recoveredStaticArray0_3[0] = 0;
      recoveredStaticArray0_3[1] = 1;
      recoveredStaticArray0_3[2] = 32;
      recoveredStaticArray0_3[3] = 33;
      recoveredStaticArray0_3[4] = 1024;
      recoveredStaticArray0_3[5] = 1025;
      recoveredStaticArray0_3[6] = 1056;
      recoveredStaticArray0_3[7] = 1057;
      recoveredStaticArray0_3[8] = 32768;
      recoveredStaticArray0_3[9] = 32769;
      recoveredStaticArray0_3[10] = 32800;
      recoveredStaticArray0_3[11] = 32801;
      recoveredStaticArray0_3[12] = 33792;
      recoveredStaticArray0_3[13] = 33793;
      recoveredStaticArray0_3[14] = 33824;
      recoveredStaticArray0_3[15] = 33825;
      recoveredStaticArray0_3[16] = 1048576;
      recoveredStaticArray0_3[17] = 1048577;
      recoveredStaticArray0_3[18] = 1048608;
      recoveredStaticArray0_3[19] = 1048609;
      recoveredStaticArray0_3[20] = 1049600;
      recoveredStaticArray0_3[21] = 1049601;
      recoveredStaticArray0_3[22] = 1049632;
      recoveredStaticArray0_3[23] = 1049633;
      recoveredStaticArray0_3[24] = 1081344;
      recoveredStaticArray0_3[25] = 1081345;
      recoveredStaticArray0_3[26] = 1081376;
      recoveredStaticArray0_3[27] = 1081377;
      recoveredStaticArray0_3[28] = 1082368;
      recoveredStaticArray0_3[29] = 1082369;
      recoveredStaticArray0_3[30] = 1082400;
      recoveredStaticArray0_3[31] = 1082401;
      recoveredStaticArray0_3[32] = 33554432;
      recoveredStaticArray0_3[33] = 33554433;
      recoveredStaticArray0_3[34] = 33554464;
      recoveredStaticArray0_3[35] = 33554465;
      recoveredStaticArray0_3[36] = 33555456;
      recoveredStaticArray0_3[37] = 33555457;
      recoveredStaticArray0_3[38] = 33555488;
      recoveredStaticArray0_3[39] = 33555489;
      recoveredStaticArray0_3[40] = 33587200;
      recoveredStaticArray0_3[41] = 33587201;
      recoveredStaticArray0_3[42] = 33587232;
      recoveredStaticArray0_3[43] = 33587233;
      recoveredStaticArray0_3[44] = 33588224;
      recoveredStaticArray0_3[45] = 33588225;
      recoveredStaticArray0_3[46] = 33588256;
      recoveredStaticArray0_3[47] = 33588257;
      recoveredStaticArray0_3[48] = 34603008;
      recoveredStaticArray0_3[49] = 34603009;
      recoveredStaticArray0_3[50] = 34603040;
      recoveredStaticArray0_3[51] = 34603041;
      recoveredStaticArray0_3[52] = 34604032;
      recoveredStaticArray0_3[53] = 34604033;
      recoveredStaticArray0_3[54] = 34604064;
      recoveredStaticArray0_3[55] = 34604065;
      recoveredStaticArray0_3[56] = 34635776;
      recoveredStaticArray0_3[57] = 34635777;
      recoveredStaticArray0_3[58] = 34635808;
      recoveredStaticArray0_3[59] = 34635809;
      recoveredStaticArray0_3[60] = 34636800;
      recoveredStaticArray0_3[61] = 34636801;
      recoveredStaticArray0_3[62] = 34636832;
      recoveredStaticArray0_3[63] = 34636833;
      recoveredStaticArray0_3[64] = 1073741824;
      recoveredStaticArray0_3[65] = 1073741825;
      recoveredStaticArray0_3[66] = 1073741856;
      recoveredStaticArray0_3[67] = 1073741857;
      recoveredStaticArray0_3[68] = 1073742848;
      recoveredStaticArray0_3[69] = 1073742849;
      recoveredStaticArray0_3[70] = 1073742880;
      recoveredStaticArray0_3[71] = 1073742881;
      recoveredStaticArray0_3[72] = 1073774592;
      recoveredStaticArray0_3[73] = 1073774593;
      recoveredStaticArray0_3[74] = 1073774624;
      recoveredStaticArray0_3[75] = 1073774625;
      recoveredStaticArray0_3[76] = 1073775616;
      recoveredStaticArray0_3[77] = 1073775617;
      recoveredStaticArray0_3[78] = 1073775648;
      recoveredStaticArray0_3[79] = 1073775649;
      recoveredStaticArray0_3[80] = 1074790400;
      recoveredStaticArray0_3[81] = 1074790401;
      recoveredStaticArray0_3[82] = 1074790432;
      recoveredStaticArray0_3[83] = 1074790433;
      recoveredStaticArray0_3[84] = 1074791424;
      recoveredStaticArray0_3[85] = 1074791425;
      recoveredStaticArray0_3[86] = 1074791456;
      recoveredStaticArray0_3[87] = 1074791457;
      recoveredStaticArray0_3[88] = 1074823168;
      recoveredStaticArray0_3[89] = 1074823169;
      recoveredStaticArray0_3[90] = 1074823200;
      recoveredStaticArray0_3[91] = 1074823201;
      recoveredStaticArray0_3[92] = 1074824192;
      recoveredStaticArray0_3[93] = 1074824193;
      recoveredStaticArray0_3[94] = 1074824224;
      recoveredStaticArray0_3[95] = 1074824225;
      recoveredStaticArray0_3[96] = 1107296256;
      recoveredStaticArray0_3[97] = 1107296257;
      recoveredStaticArray0_3[98] = 1107296288;
      recoveredStaticArray0_3[99] = 1107296289;
      recoveredStaticArray0_3[100] = 1107297280;
      recoveredStaticArray0_3[101] = 1107297281;
      recoveredStaticArray0_3[102] = 1107297312;
      recoveredStaticArray0_3[103] = 1107297313;
      recoveredStaticArray0_3[104] = 1107329024;
      recoveredStaticArray0_3[105] = 1107329025;
      recoveredStaticArray0_3[106] = 1107329056;
      recoveredStaticArray0_3[107] = 1107329057;
      recoveredStaticArray0_3[108] = 1107330048;
      recoveredStaticArray0_3[109] = 1107330049;
      recoveredStaticArray0_3[110] = 1107330080;
      recoveredStaticArray0_3[111] = 1107330081;
      recoveredStaticArray0_3[112] = 1108344832;
      recoveredStaticArray0_3[113] = 1108344833;
      recoveredStaticArray0_3[114] = 1108344864;
      recoveredStaticArray0_3[115] = 1108344865;
      recoveredStaticArray0_3[116] = 1108345856;
      recoveredStaticArray0_3[117] = 1108345857;
      recoveredStaticArray0_3[118] = 1108345888;
      recoveredStaticArray0_3[119] = 1108345889;
      recoveredStaticArray0_3[120] = 1108377600;
      recoveredStaticArray0_3[121] = 1108377601;
      recoveredStaticArray0_3[122] = 1108377632;
      recoveredStaticArray0_3[123] = 1108377633;
      recoveredStaticArray0_3[124] = 1108378624;
      recoveredStaticArray0_3[125] = 1108378625;
      recoveredStaticArray0_3[126] = 1108378656;
      recoveredStaticArray0_3[127] = 1108378657;
      spr_u00B6_ = recoveredStaticArray0_3;
      long[] along = new long[512];
      flag = true;
      along[0] = 0L;
      along[1] = 1L;
      along[2] = 128L;
      along[3] = 129L;
      along[4] = 16384L;
      along[5] = 16385L;
      along[6] = 16512L;
      along[7] = 16513L;
      along[8] = 2097152L;
      along[9] = 2097153L;
      along[10] = 2097280L;
      along[11] = 2097281L;
      along[12] = 2113536L;
      along[13] = 2113537L;
      along[14] = 2113664L;
      along[15] = 2113665L;
      along[16] = 268435456L;
      along[17] = 268435457L;
      along[18] = 268435584L;
      along[19] = 268435585L;
      along[20] = 268451840L;
      along[21] = 268451841L;
      along[22] = 268451968L;
      along[23] = 268451969L;
      along[24] = 270532608L;
      along[25] = 270532609L;
      along[26] = 270532736L;
      along[27] = 270532737L;
      along[28] = 270548992L;
      along[29] = 270548993L;
      along[30] = 270549120L;
      along[31] = 270549121L;
      along[32] = 34359738368L;
      along[33] = 34359738369L;
      along[34] = 34359738496L;
      along[35] = 34359738497L;
      along[36] = 34359754752L;
      along[37] = 34359754753L;
      along[38] = 34359754880L;
      along[39] = 34359754881L;
      along[40] = 34361835520L;
      along[41] = 34361835521L;
      along[42] = 34361835648L;
      along[43] = 34361835649L;
      along[44] = 34361851904L;
      along[45] = 34361851905L;
      along[46] = 34361852032L;
      along[47] = 34361852033L;
      along[48] = 34628173824L;
      along[49] = 34628173825L;
      along[50] = 34628173952L;
      along[51] = 34628173953L;
      along[52] = 34628190208L;
      along[53] = 34628190209L;
      along[54] = 34628190336L;
      along[55] = 34628190337L;
      along[56] = 34630270976L;
      along[57] = 34630270977L;
      along[58] = 34630271104L;
      along[59] = 34630271105L;
      along[60] = 34630287360L;
      along[61] = 34630287361L;
      along[62] = 34630287488L;
      along[63] = 34630287489L;
      along[64] = 4398046511104L;
      along[65] = 4398046511105L;
      along[66] = 4398046511232L;
      along[67] = 4398046511233L;
      along[68] = 4398046527488L;
      along[69] = 4398046527489L;
      along[70] = 4398046527616L;
      along[71] = 4398046527617L;
      along[72] = 4398048608256L;
      along[73] = 4398048608257L;
      along[74] = 4398048608384L;
      along[75] = 4398048608385L;
      along[76] = 4398048624640L;
      along[77] = 4398048624641L;
      along[78] = 4398048624768L;
      along[79] = 4398048624769L;
      along[80] = 4398314946560L;
      along[81] = 4398314946561L;
      along[82] = 4398314946688L;
      along[83] = 4398314946689L;
      along[84] = 4398314962944L;
      along[85] = 4398314962945L;
      along[86] = 4398314963072L;
      along[87] = 4398314963073L;
      along[88] = 4398317043712L;
      along[89] = 4398317043713L;
      along[90] = 4398317043840L;
      along[91] = 4398317043841L;
      along[92] = 4398317060096L;
      along[93] = 4398317060097L;
      along[94] = 4398317060224L;
      along[95] = 4398317060225L;
      along[96] = 4432406249472L;
      along[97] = 4432406249473L;
      along[98] = 4432406249600L;
      along[99] = 4432406249601L;
      along[100] = 4432406265856L;
      along[101] = 4432406265857L;
      along[102] = 4432406265984L;
      along[103] = 4432406265985L;
      along[104] = 4432408346624L;
      along[105] = 4432408346625L;
      along[106] = 4432408346752L;
      along[107] = 4432408346753L;
      along[108] = 4432408363008L;
      along[109] = 4432408363009L;
      along[110] = 4432408363136L;
      along[111] = 4432408363137L;
      along[112] = 4432674684928L;
      along[113] = 4432674684929L;
      along[114] = 4432674685056L;
      along[115] = 4432674685057L;
      along[116] = 4432674701312L;
      along[117] = 4432674701313L;
      along[118] = 4432674701440L;
      along[119] = 4432674701441L;
      along[120] = 4432676782080L;
      along[121] = 4432676782081L;
      along[122] = 4432676782208L;
      along[123] = 4432676782209L;
      along[124] = 4432676798464L;
      along[125] = 4432676798465L;
      along[126] = 4432676798592L;
      along[127] = 4432676798593L;
      along[128] = 562949953421312L;
      along[129] = 562949953421313L;
      along[130] = 562949953421440L;
      along[131] = 562949953421441L;
      along[132] = 562949953437696L;
      along[133] = 562949953437697L;
      along[134] = 562949953437824L;
      along[135] = 562949953437825L;
      along[136] = 562949955518464L;
      along[137] = 562949955518465L;
      along[138] = 562949955518592L;
      along[139] = 562949955518593L;
      along[140] = 562949955534848L;
      along[141] = 562949955534849L;
      along[142] = 562949955534976L;
      along[143] = 562949955534977L;
      along[144] = 562950221856768L;
      along[145] = 562950221856769L;
      along[146] = 562950221856896L;
      along[147] = 562950221856897L;
      along[148] = 562950221873152L;
      along[149] = 562950221873153L;
      along[150] = 562950221873280L;
      along[151] = 562950221873281L;
      along[152] = 562950223953920L;
      along[153] = 562950223953921L;
      along[154] = 562950223954048L;
      along[155] = 562950223954049L;
      along[156] = 562950223970304L;
      along[157] = 562950223970305L;
      along[158] = 562950223970432L;
      along[159] = 562950223970433L;
      along[160] = 562984313159680L;
      along[161] = 562984313159681L;
      along[162] = 562984313159808L;
      along[163] = 562984313159809L;
      along[164] = 562984313176064L;
      along[165] = 562984313176065L;
      along[166] = 562984313176192L;
      along[167] = 562984313176193L;
      along[168] = 562984315256832L;
      along[169] = 562984315256833L;
      along[170] = 562984315256960L;
      along[171] = 562984315256961L;
      along[172] = 562984315273216L;
      along[173] = 562984315273217L;
      along[174] = 562984315273344L;
      along[175] = 562984315273345L;
      along[176] = 562984581595136L;
      along[177] = 562984581595137L;
      along[178] = 562984581595264L;
      along[179] = 562984581595265L;
      along[180] = 562984581611520L;
      along[181] = 562984581611521L;
      along[182] = 562984581611648L;
      along[183] = 562984581611649L;
      along[184] = 562984583692288L;
      along[185] = 562984583692289L;
      along[186] = 562984583692416L;
      along[187] = 562984583692417L;
      along[188] = 562984583708672L;
      along[189] = 562984583708673L;
      along[190] = 562984583708800L;
      along[191] = 562984583708801L;
      along[192] = 567347999932416L;
      along[193] = 567347999932417L;
      along[194] = 567347999932544L;
      along[195] = 567347999932545L;
      along[196] = 567347999948800L;
      along[197] = 567347999948801L;
      along[198] = 567347999948928L;
      along[199] = 567347999948929L;
      along[200] = 567348002029568L;
      along[201] = 567348002029569L;
      along[202] = 567348002029696L;
      along[203] = 567348002029697L;
      along[204] = 567348002045952L;
      along[205] = 567348002045953L;
      along[206] = 567348002046080L;
      along[207] = 567348002046081L;
      along[208] = 567348268367872L;
      along[209] = 567348268367873L;
      along[210] = 567348268368000L;
      along[211] = 567348268368001L;
      along[212] = 567348268384256L;
      along[213] = 567348268384257L;
      along[214] = 567348268384384L;
      along[215] = 567348268384385L;
      along[216] = 567348270465024L;
      along[217] = 567348270465025L;
      along[218] = 567348270465152L;
      along[219] = 567348270465153L;
      along[220] = 567348270481408L;
      along[221] = 567348270481409L;
      along[222] = 567348270481536L;
      along[223] = 567348270481537L;
      along[224] = 567382359670784L;
      along[225] = 567382359670785L;
      along[226] = 567382359670912L;
      along[227] = 567382359670913L;
      along[228] = 567382359687168L;
      along[229] = 567382359687169L;
      along[230] = 567382359687296L;
      along[231] = 567382359687297L;
      along[232] = 567382361767936L;
      along[233] = 567382361767937L;
      along[234] = 567382361768064L;
      along[235] = 567382361768065L;
      along[236] = 567382361784320L;
      along[237] = 567382361784321L;
      along[238] = 567382361784448L;
      along[239] = 567382361784449L;
      along[240] = 567382628106240L;
      along[241] = 567382628106241L;
      along[242] = 567382628106368L;
      along[243] = 567382628106369L;
      along[244] = 567382628122624L;
      along[245] = 567382628122625L;
      along[246] = 567382628122752L;
      along[247] = 567382628122753L;
      along[248] = 567382630203392L;
      along[249] = 567382630203393L;
      along[250] = 567382630203520L;
      along[251] = 567382630203521L;
      along[252] = 567382630219776L;
      along[253] = 567382630219777L;
      along[254] = 567382630219904L;
      along[255] = 567382630219905L;
      along[256] = 72057594037927936L;
      along[257] = 72057594037927937L;
      along[258] = 72057594037928064L;
      along[259] = 72057594037928065L;
      along[260] = 72057594037944320L;
      along[261] = 72057594037944321L;
      along[262] = 72057594037944448L;
      along[263] = 72057594037944449L;
      along[264] = 72057594040025088L;
      along[265] = 72057594040025089L;
      along[266] = 72057594040025216L;
      along[267] = 72057594040025217L;
      along[268] = 72057594040041472L;
      along[269] = 72057594040041473L;
      along[270] = 72057594040041600L;
      along[271] = 72057594040041601L;
      along[272] = 72057594306363392L;
      along[273] = 72057594306363393L;
      along[274] = 72057594306363520L;
      along[275] = 72057594306363521L;
      along[276] = 72057594306379776L;
      along[277] = 72057594306379777L;
      along[278] = 72057594306379904L;
      along[279] = 72057594306379905L;
      along[280] = 72057594308460544L;
      along[281] = 72057594308460545L;
      along[282] = 72057594308460672L;
      along[283] = 72057594308460673L;
      along[284] = 72057594308476928L;
      along[285] = 72057594308476929L;
      along[286] = 72057594308477056L;
      along[287] = 72057594308477057L;
      along[288] = 72057628397666304L;
      along[289] = 72057628397666305L;
      along[290] = 72057628397666432L;
      along[291] = 72057628397666433L;
      along[292] = 72057628397682688L;
      along[293] = 72057628397682689L;
      along[294] = 72057628397682816L;
      along[295] = 72057628397682817L;
      along[296] = 72057628399763456L;
      along[297] = 72057628399763457L;
      along[298] = 72057628399763584L;
      along[299] = 72057628399763585L;
      along[300] = 72057628399779840L;
      along[301] = 72057628399779841L;
      along[302] = 72057628399779968L;
      along[303] = 72057628399779969L;
      along[304] = 72057628666101760L;
      along[305] = 72057628666101761L;
      along[306] = 72057628666101888L;
      along[307] = 72057628666101889L;
      along[308] = 72057628666118144L;
      along[309] = 72057628666118145L;
      along[310] = 72057628666118272L;
      along[311] = 72057628666118273L;
      along[312] = 72057628668198912L;
      along[313] = 72057628668198913L;
      along[314] = 72057628668199040L;
      along[315] = 72057628668199041L;
      along[316] = 72057628668215296L;
      along[317] = 72057628668215297L;
      along[318] = 72057628668215424L;
      along[319] = 72057628668215425L;
      along[320] = 72061992084439040L;
      along[321] = 72061992084439041L;
      along[322] = 72061992084439168L;
      along[323] = 72061992084439169L;
      along[324] = 72061992084455424L;
      along[325] = 72061992084455425L;
      along[326] = 72061992084455552L;
      along[327] = 72061992084455553L;
      along[328] = 72061992086536192L;
      along[329] = 72061992086536193L;
      along[330] = 72061992086536320L;
      along[331] = 72061992086536321L;
      along[332] = 72061992086552576L;
      along[333] = 72061992086552577L;
      along[334] = 72061992086552704L;
      along[335] = 72061992086552705L;
      along[336] = 72061992352874496L;
      along[337] = 72061992352874497L;
      along[338] = 72061992352874624L;
      along[339] = 72061992352874625L;
      along[340] = 72061992352890880L;
      along[341] = 72061992352890881L;
      along[342] = 72061992352891008L;
      along[343] = 72061992352891009L;
      along[344] = 72061992354971648L;
      along[345] = 72061992354971649L;
      along[346] = 72061992354971776L;
      along[347] = 72061992354971777L;
      along[348] = 72061992354988032L;
      along[349] = 72061992354988033L;
      along[350] = 72061992354988160L;
      along[351] = 72061992354988161L;
      along[352] = 72062026444177408L;
      along[353] = 72062026444177409L;
      along[354] = 72062026444177536L;
      along[355] = 72062026444177537L;
      along[356] = 72062026444193792L;
      along[357] = 72062026444193793L;
      along[358] = 72062026444193920L;
      along[359] = 72062026444193921L;
      along[360] = 72062026446274560L;
      along[361] = 72062026446274561L;
      along[362] = 72062026446274688L;
      along[363] = 72062026446274689L;
      along[364] = 72062026446290944L;
      along[365] = 72062026446290945L;
      along[366] = 72062026446291072L;
      along[367] = 72062026446291073L;
      along[368] = 72062026712612864L;
      along[369] = 72062026712612865L;
      along[370] = 72062026712612992L;
      along[371] = 72062026712612993L;
      along[372] = 72062026712629248L;
      along[373] = 72062026712629249L;
      along[374] = 72062026712629376L;
      along[375] = 72062026712629377L;
      along[376] = 72062026714710016L;
      along[377] = 72062026714710017L;
      along[378] = 72062026714710144L;
      along[379] = 72062026714710145L;
      along[380] = 72062026714726400L;
      along[381] = 72062026714726401L;
      along[382] = 72062026714726528L;
      along[383] = 72062026714726529L;
      along[384] = 72620543991349248L;
      along[385] = 72620543991349249L;
      along[386] = 72620543991349376L;
      along[387] = 72620543991349377L;
      along[388] = 72620543991365632L;
      along[389] = 72620543991365633L;
      along[390] = 72620543991365760L;
      along[391] = 72620543991365761L;
      along[392] = 72620543993446400L;
      along[393] = 72620543993446401L;
      along[394] = 72620543993446528L;
      along[395] = 72620543993446529L;
      along[396] = 72620543993462784L;
      along[397] = 72620543993462785L;
      along[398] = 72620543993462912L;
      along[399] = 72620543993462913L;
      along[400] = 72620544259784704L;
      along[401] = 72620544259784705L;
      along[402] = 72620544259784832L;
      along[403] = 72620544259784833L;
      along[404] = 72620544259801088L;
      along[405] = 72620544259801089L;
      along[406] = 72620544259801216L;
      along[407] = 72620544259801217L;
      along[408] = 72620544261881856L;
      along[409] = 72620544261881857L;
      along[410] = 72620544261881984L;
      along[411] = 72620544261881985L;
      along[412] = 72620544261898240L;
      along[413] = 72620544261898241L;
      along[414] = 72620544261898368L;
      along[415] = 72620544261898369L;
      along[416] = 72620578351087616L;
      along[417] = 72620578351087617L;
      along[418] = 72620578351087744L;
      along[419] = 72620578351087745L;
      along[420] = 72620578351104000L;
      along[421] = 72620578351104001L;
      along[422] = 72620578351104128L;
      along[423] = 72620578351104129L;
      along[424] = 72620578353184768L;
      along[425] = 72620578353184769L;
      along[426] = 72620578353184896L;
      along[427] = 72620578353184897L;
      along[428] = 72620578353201152L;
      along[429] = 72620578353201153L;
      along[430] = 72620578353201280L;
      along[431] = 72620578353201281L;
      along[432] = 72620578619523072L;
      along[433] = 72620578619523073L;
      along[434] = 72620578619523200L;
      along[435] = 72620578619523201L;
      along[436] = 72620578619539456L;
      along[437] = 72620578619539457L;
      along[438] = 72620578619539584L;
      along[439] = 72620578619539585L;
      along[440] = 72620578621620224L;
      along[441] = 72620578621620225L;
      along[442] = 72620578621620352L;
      along[443] = 72620578621620353L;
      along[444] = 72620578621636608L;
      along[445] = 72620578621636609L;
      along[446] = 72620578621636736L;
      along[447] = 72620578621636737L;
      along[448] = 72624942037860352L;
      along[449] = 72624942037860353L;
      along[450] = 72624942037860480L;
      along[451] = 72624942037860481L;
      along[452] = 72624942037876736L;
      along[453] = 72624942037876737L;
      along[454] = 72624942037876864L;
      along[455] = 72624942037876865L;
      along[456] = 72624942039957504L;
      along[457] = 72624942039957505L;
      along[458] = 72624942039957632L;
      along[459] = 72624942039957633L;
      along[460] = 72624942039973888L;
      along[461] = 72624942039973889L;
      along[462] = 72624942039974016L;
      along[463] = 72624942039974017L;
      along[464] = 72624942306295808L;
      along[465] = 72624942306295809L;
      along[466] = 72624942306295936L;
      along[467] = 72624942306295937L;
      along[468] = 72624942306312192L;
      along[469] = 72624942306312193L;
      along[470] = 72624942306312320L;
      along[471] = 72624942306312321L;
      along[472] = 72624942308392960L;
      along[473] = 72624942308392961L;
      along[474] = 72624942308393088L;
      along[475] = 72624942308393089L;
      along[476] = 72624942308409344L;
      along[477] = 72624942308409345L;
      along[478] = 72624942308409472L;
      along[479] = 72624942308409473L;
      along[480] = 72624976397598720L;
      along[481] = 72624976397598721L;
      along[482] = 72624976397598848L;
      along[483] = 72624976397598849L;
      along[484] = 72624976397615104L;
      along[485] = 72624976397615105L;
      along[486] = 72624976397615232L;
      along[487] = 72624976397615233L;
      along[488] = 72624976399695872L;
      along[489] = 72624976399695873L;
      along[490] = 72624976399696000L;
      along[491] = 72624976399696001L;
      along[492] = 72624976399712256L;
      along[493] = 72624976399712257L;
      along[494] = 72624976399712384L;
      along[495] = 72624976399712385L;
      along[496] = 72624976666034176L;
      along[497] = 72624976666034177L;
      along[498] = 72624976666034304L;
      along[499] = 72624976666034305L;
      along[500] = 72624976666050560L;
      along[501] = 72624976666050561L;
      along[502] = 72624976666050688L;
      along[503] = 72624976666050689L;
      along[504] = 72624976668131328L;
      along[505] = 72624976668131329L;
      along[506] = 72624976668131456L;
      along[507] = 72624976668131457L;
      along[508] = 72624976668147712L;
      along[509] = 72624976668147713L;
      along[510] = 72624976668147840L;
      along[511] = 72624976668147841L;
      spr_u2020_ = along;
      byte[] abyte = new byte[256];
      flag = true;
      abyte[0] = 0;
      abyte[1] = 1;
      abyte[2] = 2;
      abyte[3] = 2;
      abyte[4] = 3;
      abyte[5] = 3;
      abyte[6] = 3;
      abyte[7] = 3;
      abyte[8] = 4;
      abyte[9] = 4;
      abyte[10] = 4;
      abyte[11] = 4;
      abyte[12] = 4;
      abyte[13] = 4;
      abyte[14] = 4;
      abyte[15] = 4;
      abyte[16] = 5;
      abyte[17] = 5;
      abyte[18] = 5;
      abyte[19] = 5;
      abyte[20] = 5;
      abyte[21] = 5;
      abyte[22] = 5;
      abyte[23] = 5;
      abyte[24] = 5;
      abyte[25] = 5;
      abyte[26] = 5;
      abyte[27] = 5;
      abyte[28] = 5;
      abyte[29] = 5;
      abyte[30] = 5;
      abyte[31] = 5;
      abyte[32] = 6;
      abyte[33] = 6;
      abyte[34] = 6;
      abyte[35] = 6;
      abyte[36] = 6;
      abyte[37] = 6;
      abyte[38] = 6;
      abyte[39] = 6;
      abyte[40] = 6;
      abyte[41] = 6;
      abyte[42] = 6;
      abyte[43] = 6;
      abyte[44] = 6;
      abyte[45] = 6;
      abyte[46] = 6;
      abyte[47] = 6;
      abyte[48] = 6;
      abyte[49] = 6;
      abyte[50] = 6;
      abyte[51] = 6;
      abyte[52] = 6;
      abyte[53] = 6;
      abyte[54] = 6;
      abyte[55] = 6;
      abyte[56] = 6;
      abyte[57] = 6;
      abyte[58] = 6;
      abyte[59] = 6;
      abyte[60] = 6;
      abyte[61] = 6;
      abyte[62] = 6;
      abyte[63] = 6;
      abyte[64] = 7;
      abyte[65] = 7;
      abyte[66] = 7;
      abyte[67] = 7;
      abyte[68] = 7;
      abyte[69] = 7;
      abyte[70] = 7;
      abyte[71] = 7;
      abyte[72] = 7;
      abyte[73] = 7;
      abyte[74] = 7;
      abyte[75] = 7;
      abyte[76] = 7;
      abyte[77] = 7;
      abyte[78] = 7;
      abyte[79] = 7;
      abyte[80] = 7;
      abyte[81] = 7;
      abyte[82] = 7;
      abyte[83] = 7;
      abyte[84] = 7;
      abyte[85] = 7;
      abyte[86] = 7;
      abyte[87] = 7;
      abyte[88] = 7;
      abyte[89] = 7;
      abyte[90] = 7;
      abyte[91] = 7;
      abyte[92] = 7;
      abyte[93] = 7;
      abyte[94] = 7;
      abyte[95] = 7;
      abyte[96] = 7;
      abyte[97] = 7;
      abyte[98] = 7;
      abyte[99] = 7;
      abyte[100] = 7;
      abyte[101] = 7;
      abyte[102] = 7;
      abyte[103] = 7;
      abyte[104] = 7;
      abyte[105] = 7;
      abyte[106] = 7;
      abyte[107] = 7;
      abyte[108] = 7;
      abyte[109] = 7;
      abyte[110] = 7;
      abyte[111] = 7;
      abyte[112] = 7;
      abyte[113] = 7;
      abyte[114] = 7;
      abyte[115] = 7;
      abyte[116] = 7;
      abyte[117] = 7;
      abyte[118] = 7;
      abyte[119] = 7;
      abyte[120] = 7;
      abyte[121] = 7;
      abyte[122] = 7;
      abyte[123] = 7;
      abyte[124] = 7;
      abyte[125] = 7;
      abyte[126] = 7;
      abyte[127] = 7;
      abyte[128] = 8;
      abyte[129] = 8;
      abyte[130] = 8;
      abyte[131] = 8;
      abyte[132] = 8;
      abyte[133] = 8;
      abyte[134] = 8;
      abyte[135] = 8;
      abyte[136] = 8;
      abyte[137] = 8;
      abyte[138] = 8;
      abyte[139] = 8;
      abyte[140] = 8;
      abyte[141] = 8;
      abyte[142] = 8;
      abyte[143] = 8;
      abyte[144] = 8;
      abyte[145] = 8;
      abyte[146] = 8;
      abyte[147] = 8;
      abyte[148] = 8;
      abyte[149] = 8;
      abyte[150] = 8;
      abyte[151] = 8;
      abyte[152] = 8;
      abyte[153] = 8;
      abyte[154] = 8;
      abyte[155] = 8;
      abyte[156] = 8;
      abyte[157] = 8;
      abyte[158] = 8;
      abyte[159] = 8;
      abyte[160] = 8;
      abyte[161] = 8;
      abyte[162] = 8;
      abyte[163] = 8;
      abyte[164] = 8;
      abyte[165] = 8;
      abyte[166] = 8;
      abyte[167] = 8;
      abyte[168] = 8;
      abyte[169] = 8;
      abyte[170] = 8;
      abyte[171] = 8;
      abyte[172] = 8;
      abyte[173] = 8;
      abyte[174] = 8;
      abyte[175] = 8;
      abyte[176] = 8;
      abyte[177] = 8;
      abyte[178] = 8;
      abyte[179] = 8;
      abyte[180] = 8;
      abyte[181] = 8;
      abyte[182] = 8;
      abyte[183] = 8;
      abyte[184] = 8;
      abyte[185] = 8;
      abyte[186] = 8;
      abyte[187] = 8;
      abyte[188] = 8;
      abyte[189] = 8;
      abyte[190] = 8;
      abyte[191] = 8;
      abyte[192] = 8;
      abyte[193] = 8;
      abyte[194] = 8;
      abyte[195] = 8;
      abyte[196] = 8;
      abyte[197] = 8;
      abyte[198] = 8;
      abyte[199] = 8;
      abyte[200] = 8;
      abyte[201] = 8;
      abyte[202] = 8;
      abyte[203] = 8;
      abyte[204] = 8;
      abyte[205] = 8;
      abyte[206] = 8;
      abyte[207] = 8;
      abyte[208] = 8;
      abyte[209] = 8;
      abyte[210] = 8;
      abyte[211] = 8;
      abyte[212] = 8;
      abyte[213] = 8;
      abyte[214] = 8;
      abyte[215] = 8;
      abyte[216] = 8;
      abyte[217] = 8;
      abyte[218] = 8;
      abyte[219] = 8;
      abyte[220] = 8;
      abyte[221] = 8;
      abyte[222] = 8;
      abyte[223] = 8;
      abyte[224] = 8;
      abyte[225] = 8;
      abyte[226] = 8;
      abyte[227] = 8;
      abyte[228] = 8;
      abyte[229] = 8;
      abyte[230] = 8;
      abyte[231] = 8;
      abyte[232] = 8;
      abyte[233] = 8;
      abyte[234] = 8;
      abyte[235] = 8;
      abyte[236] = 8;
      abyte[237] = 8;
      abyte[238] = 8;
      abyte[239] = 8;
      abyte[240] = 8;
      abyte[241] = 8;
      abyte[242] = 8;
      abyte[243] = 8;
      abyte[244] = 8;
      abyte[245] = 8;
      abyte[246] = 8;
      abyte[247] = 8;
      abyte[248] = 8;
      abyte[249] = 8;
      abyte[250] = 8;
      abyte[251] = 8;
      abyte[252] = 8;
      abyte[253] = 8;
      abyte[254] = 8;
      abyte[255] = 8;
      spr_u203C_ = abyte;
   }

   private static long spr_u2590__u203B_(long[] arg0, int arg1, long[] arg2, int arg3, int arg4, int arg5) {
      int var6 = 64 - arg5;
      long var7 = 0L;

      int var9;
      for(int var10000 = var9 = 0; var10000 < arg4; var10000 = var9) {
         long var10 = arg0[arg1 + var9];
         arg2[arg3 + var9] = var10 << arg5 | var7;
         ++var9;
         var7 = var10 >>> var6;
      }

      return var7;
   }

   private static sprhrh spr_u2446__u203C_(long[] arg0, int arg1, int arg2, int arg3, int[] arg4) {
      int var5 = spr_u2159__u203C_(arg0, arg1, arg2, arg3, arg4);
      return new sprhrh(arg0, arg1, var5);
   }

   private static int spr_u2159__u203C_(long[] arg0, int arg1, int arg2, int arg3, int[] arg4) {
      int var5 = arg3 + 63 >>> 6;
      if (arg2 < var5) {
         return arg2;
      } else {
         int var6 = Math.min(arg2 << 6, (arg3 << 1) - 1);

         int var7;
         for(int var10000 = var7 = (arg2 << 6) - var6; var10000 >= 64; --arg2) {
            var7 -= 64;
            var10000 = var7;
         }

         int var8 = arg4.length;
         int var9 = arg4[var8 - 1];
         int var10 = var8 > 1 ? arg4[var8 - 2] : 0;
         int var11 = Math.max(arg3, var9 + 64);
         int var12;
         if ((var12 = var7 + Math.min(var6 - var11, arg3 - var10) >> 6) > 1) {
            int var13 = arg2 - var12;
            int var14 = arg2;
            spr_u2339__u203C_(arg0, arg1, arg2, var13, arg3, arg4);

            while(var14 > var13) {
               --arg2;
               arg0[arg1 + arg2] = 0L;
               var14 = arg2;
            }

            var6 = var13 << 6;
         }

         if (var6 > var11) {
            spr_u2589__u203B_(arg0, arg1, arg2, var11, arg3, arg4);
            var6 = var11;
         }

         if (var6 > arg3) {
            spr_u232B__u203C_(arg0, arg1, var6, arg3, arg4);
         }

         return var5;
      }
   }

   private static void spr_u2449__u203C_(long arg0, long[] arg1, int arg2, long[] arg3, int arg4) {
      if ((arg0 & 1L) != 0L) {
         spr_u233B__u203C_(arg3, arg4, arg1, 0, arg2);
      }

      int var6 = 1;

      for(long var10000 = arg0; (arg0 = var10000 >>> 1) != 0L; var10000 = arg0) {
         long var7;
         if ((arg0 & 1L) != 0L && (var7 = spr_u2579__u203C_(arg3, arg4, arg1, 0, arg2, var6)) != 0L) {
            arg3[arg4 + arg2] ^= var7;
         }

         ++var6;
      }

   }

   private static void spr_u203B__u2030_(long[] arg0, int arg1, long[] arg2, int arg3, long[] arg4, int arg5, int arg6) {
      int var7;
      for(int var10000 = var7 = 0; var10000 < arg6; var10000 = var7) {
         int var10001 = arg1 + var7;
         long var10002 = arg0[arg1 + var7] ^ arg2[arg3 + var7] ^ arg4[arg5 + var7];
         ++var7;
         arg0[var10001] = var10002;
      }

   }

   private static long spr_u257A__u203C_(int arg0) {
      int var1 = spr_u201D_[arg0 & 255] | spr_u201D_[arg0 >>> 8 & 255] << 16;
      return ((long)(spr_u201D_[arg0 >>> 16 & 255] | spr_u201D_[arg0 >>> 24] << 16) & 4294967295L) << 32 | (long)var1 & 4294967295L;
   }

   private static long spr_u2579__u203C_(long[] arg0, int arg1, long[] arg2, int arg3, int arg4, int arg5) {
      int var6 = 64 - arg5;
      long var7 = 0L;

      int var9;
      for(int var10000 = var9 = 0; var10000 < arg4; var10000 = var9) {
         long var10 = arg2[arg3 + var9];
         arg0[arg1 + var9] ^= var10 << arg5 | var7;
         ++var9;
         var7 = var10 >>> var6;
      }

      return var7;
   }

   private static void spr_u258E__u203C_(long[] arg0, int arg1, long[] arg2, int arg3, long[] arg4, int arg5, int arg6) {
      int var7;
      for(int var10000 = var7 = 0; var10000 < arg6; var10000 = var7) {
         int var10001 = arg5 + var7;
         long var10002 = arg0[arg1 + var7] ^ arg2[arg3 + var7];
         ++var7;
         arg4[var10001] = var10002;
      }

   }

   private static void spr_u233B__u203C_(long[] arg0, int arg1, long[] arg2, int arg3, int arg4) {
      int var5;
      for(int var10000 = var5 = 0; var10000 < arg4; var10000 = var5) {
         int var10001 = arg1 + var5;
         long var10002 = arg0[arg1 + var5] ^ arg2[arg3 + var5];
         ++var5;
         arg0[var10001] = var10002;
      }

   }

   private static long spr_u00A9__u203C_(long[] arg0, int arg1, int arg2, int arg3) {
      int var4 = 64 - arg3;
      long var5 = 0L;

      int var7;
      for(int var10000 = var7 = 0; var10000 < arg2; var10000 = var7) {
         long var8 = arg0[arg1 + var7];
         arg0[arg1 + var7] = var8 << arg3 | var5;
         ++var7;
         var5 = var8 >>> var4;
      }

      return var5;
   }

   private /* synthetic */ long[] spr_u2509__u203C_(int arg0) {
        long[] lArray = new long[arg0];
        System.arraycopy(this.spr_u201C_, 0, lArray, 0, Math.min(this.spr_u201C_.length, arg0));
        return lArray;
    }

   private /* synthetic */ void spr_u250D__u233B_(sprhrh arg0, int arg1, int arg2) {
        int n = arg1 + 63 >>> 6;
        int n2 = arg2 >>> 6;
        int n3 = arg2 & 0x3F;
        if (n3 == 0) {
            sprhrh.spr_u233B__u203C_(this.spr_u201C_, n2, arg0.spr_u201C_, 0, n);
            return;
        }
        long l = sprhrh.spr_u2579__u203C_(this.spr_u201C_, n2, arg0.spr_u201C_, 0, n, n3);
        if (l != 0L) {
            int n4 = n + n2;
            this.spr_u201C_[n4] = this.spr_u201C_[n4] ^ l;
        }
    }

   private /* synthetic */ int spr_u25A5__u203C_(int arg0) {
        long l;
        int n = arg0 + 62 >>> 6;
        do {
            if (n != 0) continue;
            return 0;
        } while ((l = this.spr_u201C_[--n]) == 0L);
        return (n << 6) + sprhrh.spr_u2540__u203C_(l);
    }

   private static /* synthetic */ int spr_u2540__u203C_(long arg0) {
        int n;
        int n2;
        int n3;
        int n4;
        int n5 = (int)(arg0 >>> 32);
        if (n5 == 0) {
            n5 = (int)arg0;
            n4 = 0;
            n3 = n5;
        } else {
            n4 = 32;
            n3 = n5;
        }
        int n6 = n3 >>> 16;
        if (n6 == 0) {
            n6 = n5 >>> 8;
            n2 = n6 == 0 ? spr_u203C_[n5] : 8 + spr_u203C_[n6];
            n = n4;
        } else {
            int n7 = n6 >>> 8;
            n2 = n7 == 0 ? 16 + spr_u203C_[n6] : 24 + spr_u203C_[n7];
            n = n4;
        }
        return n + n2;
    }

   private static void spr_u2339__u203C_(long[] arg0, int arg1, int arg2, int arg3, int arg4, int[] arg5) {
      int recoveredValue0 = (arg3 << 6);
      int recoveredValue1 = (recoveredValue0 - arg4);
      int recoveredValue2 = recoveredValue1;
      int recoveredValue3 = arg5.length;
      int recoveredValue4 = recoveredValue3;
      int recoveredValue5 = (int)(recoveredValue4);
      looprecoveredValue6: while (true) {
         int recoveredValue7 = recoveredValue5 + (-1);
         if (recoveredValue7 < 0) {
            int recoveredValue8 = (arg1 + arg3);
            int recoveredValue9 = (arg2 - arg3);
            com.spire.presentation.packages.sprhrh.spr_u257E__u203C_((long[])(arg0), (int)(arg1), (long[])(arg0), (int)(recoveredValue8), (int)(recoveredValue9), (int)(recoveredValue2));
            return;
         } else {
            int recoveredValue10 = (arg1 + arg3);
            int recoveredValue11 = (arg2 - arg3);
            int recoveredValue12 = arg5[recoveredValue7];
            int recoveredValue13 = (recoveredValue2 + recoveredValue12);
            com.spire.presentation.packages.sprhrh.spr_u257E__u203C_((long[])(arg0), (int)(arg1), (long[])(arg0), (int)(recoveredValue10), (int)(recoveredValue11), (int)(recoveredValue13));
            int recoveredValue14 = (int)(recoveredValue7);
            recoveredValue5 = recoveredValue14;
            continue looprecoveredValue6;
         }
      }
   }

   private static void spr_u232B__u203C_(long[] arg0, int arg1, int arg2, int arg3, int[] arg4) {
      int recoveredValue0 = (int)(arg2);
      looprecoveredValue1: while (true) {
         int recoveredValue2 = recoveredValue0 + (-1);
         if (recoveredValue2 < arg3) {
            return;
         } else {
            boolean recoveredValue3 = com.spire.presentation.packages.sprhrh.spr_u3028__u203C_((long[])(arg0), (int)(arg1), (int)(recoveredValue2));
            if ((recoveredValue3 ? 1 : 0) == 0) {
               int recoveredValue4 = (int)(recoveredValue2);
               recoveredValue0 = recoveredValue4;
               continue looprecoveredValue1;
            } else {
               com.spire.presentation.packages.sprhrh.spr_u257B__u203B_((long[])(arg0), (int)(arg1), (int)(recoveredValue2), (int)(arg3), (int[])(arg4));
               int recoveredValue5 = (int)(recoveredValue2);
               recoveredValue0 = recoveredValue5;
               continue looprecoveredValue1;
            }
         }
      }
   }

   private static void spr_u257B__u203B_(long[] arg0, int arg1, int arg2, int arg3, int[] arg4) {
      com.spire.presentation.packages.sprhrh.spr_u2554__u203C_((long[])(arg0), (int)(arg1), (int)(arg2));
      int recoveredValue0 = (arg2 - arg3);
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = arg4.length;
      int recoveredValue3 = recoveredValue2;
      int recoveredValue4 = (int)(recoveredValue3);
      looprecoveredValue5: while (true) {
         int recoveredValue6 = recoveredValue4 + (-1);
         if (recoveredValue6 < 0) {
            com.spire.presentation.packages.sprhrh.spr_u2554__u203C_((long[])(arg0), (int)(arg1), (int)(recoveredValue1));
            return;
         } else {
            int recoveredValue7 = arg4[recoveredValue6];
            int recoveredValue8 = (recoveredValue7 + recoveredValue1);
            com.spire.presentation.packages.sprhrh.spr_u2554__u203C_((long[])(arg0), (int)(arg1), (int)(recoveredValue8));
            int recoveredValue9 = (int)(recoveredValue6);
            recoveredValue4 = recoveredValue9;
            continue looprecoveredValue5;
         }
      }
   }

   private static void spr_u222D__u203C_(long[] arg0, int arg1, int arg2, int[] arg3) {
      int recoveredValue0 = (arg1 << 1);
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = (int)(arg1);
      int recoveredValue3 = (int)(recoveredValue1);
      looprecoveredValue4: while (true) {
         int recoveredValue5 = recoveredValue2 + (-1);
         if (recoveredValue5 < 0) {
            return;
         } else {
            int recoveredValue6 = recoveredValue3 + (-1);
            long recoveredValue7 = arg0[recoveredValue5];
            long recoveredValue8 = recoveredValue7;
            long recoveredValue9 = (recoveredValue8 >>> 32);
            int recoveredValue10 = (int)(recoveredValue9);
            long recoveredValue11 = com.spire.presentation.packages.sprhrh.spr_u257A__u203C_((int)(recoveredValue10));
            int recoveredValue12 = recoveredValue6 + (-1);
            arg0[recoveredValue6] = recoveredValue11;
            int recoveredValue13 = (int)(recoveredValue8);
            long recoveredValue14 = com.spire.presentation.packages.sprhrh.spr_u257A__u203C_((int)(recoveredValue13));
            arg0[recoveredValue12] = recoveredValue14;
            int recoveredValue15 = (int)(recoveredValue5);
            int recoveredValue16 = (int)(recoveredValue12);
            recoveredValue2 = recoveredValue15;
            recoveredValue3 = recoveredValue16;
            continue looprecoveredValue4;
         }
      }
   }

   private static void spr_u251B__u203C_(long[] arg0, int arg1, int arg2, int arg3, int arg4) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         if (recoveredValue2 >= arg4) {
            return;
         } else {
            int recoveredValue4 = (arg1 + recoveredValue1);
            long recoveredValue5 = arg0[recoveredValue4];
            long recoveredValue6 = recoveredValue5;
            int recoveredValue7 = (arg2 + recoveredValue1);
            long recoveredValue8 = arg0[recoveredValue7];
            long recoveredValue9 = (recoveredValue8 ^ recoveredValue6);
            arg0[recoveredValue7] = recoveredValue9;
            int recoveredValue10 = (arg3 + recoveredValue1);
            long recoveredValue11 = arg0[recoveredValue10];
            long recoveredValue12 = (recoveredValue11 ^ recoveredValue6);
            int recoveredValue13 = recoveredValue1 + (1);
            arg0[recoveredValue10] = recoveredValue12;
            int recoveredValue14 = (int)(recoveredValue13);
            int recoveredValue15 = (int)(recoveredValue13);
            recoveredValue1 = recoveredValue14;
            recoveredValue2 = recoveredValue15;
            continue looprecoveredValue3;
         }
      }
   }

   private static void spr_u2589__u203B_(long[] arg0, int arg1, int arg2, int arg3, int arg4, int[] arg5) {
      int recoveredValue0 = (arg3 >>> 6);
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = (int)(arg2);
      looprecoveredValue3: while (true) {
         int recoveredValue4 = recoveredValue2 + (-1);
         if (recoveredValue4 <= recoveredValue1) {
            int recoveredValue5 = (arg3 & 63);
            int recoveredValue6 = recoveredValue5;
            int recoveredValue7 = (arg1 + recoveredValue1);
            long recoveredValue8 = arg0[recoveredValue7];
            long recoveredValue9 = (recoveredValue8 >>> recoveredValue6);
            long recoveredValue10 = recoveredValue9;
            int recoveredValue11 = (recoveredValue9 > 0L ? 1 : recoveredValue9 == 0L ? 0 : -1);
            if (recoveredValue11 == 0) {
               return;
            } else {
               int recoveredValue12 = (arg1 + recoveredValue1);
               long recoveredValue13 = arg0[recoveredValue12];
               long recoveredValue14 = (recoveredValue10 << recoveredValue6);
               long recoveredValue15 = (recoveredValue13 ^ recoveredValue14);
               arg0[recoveredValue12] = recoveredValue15;
               com.spire.presentation.packages.sprhrh.spr_u2521__u203C_((long[])(arg0), (int)(arg1), (int)(arg3), (long)(recoveredValue10), (int)(arg4), (int[])(arg5));
               return;
            }
         } else {
            int recoveredValue16 = (arg1 + recoveredValue4);
            long recoveredValue17 = arg0[recoveredValue16];
            long recoveredValue18 = recoveredValue17;
            int recoveredValue19 = (recoveredValue17 > 0L ? 1 : recoveredValue17 == 0L ? 0 : -1);
            if (recoveredValue19 == 0) {
               int recoveredValue20 = (int)(recoveredValue4);
               recoveredValue2 = recoveredValue20;
               continue looprecoveredValue3;
            } else {
               int recoveredValue21 = (arg1 + recoveredValue4);
               arg0[recoveredValue21] = 0L;
               int recoveredValue22 = (recoveredValue4 << 6);
               com.spire.presentation.packages.sprhrh.spr_u2521__u203C_((long[])(arg0), (int)(arg1), (int)(recoveredValue22), (long)(recoveredValue18), (int)(arg4), (int[])(arg5));
               int recoveredValue23 = (int)(recoveredValue4);
               recoveredValue2 = recoveredValue23;
               continue looprecoveredValue3;
            }
         }
      }
   }

   private static boolean spr_u3028__u203C_(long[] arg0, int arg1, int arg2) {
      int recoveredValue0 = (arg2 >>> 6);
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = (arg2 & 63);
      int recoveredValue3 = recoveredValue2;
      long recoveredValue4 = (1L << recoveredValue3);
      long recoveredValue5 = recoveredValue4;
      int recoveredValue6 = (arg1 + recoveredValue1);
      long recoveredValue7 = arg0[recoveredValue6];
      long recoveredValue8 = (recoveredValue7 & recoveredValue5);
      int recoveredValue9 = (recoveredValue8 > 0L ? 1 : recoveredValue8 == 0L ? 0 : -1);
      if (recoveredValue9 == 0) {
         return ((0 & 1) != 0);
      } else {
         return ((1 & 1) != 0);
      }
   }

   private static void spr_u257E__u203C_(long[] arg0, int arg1, long[] arg2, int arg3, int arg4, int arg5) {
      int recoveredValue0 = (arg5 >>> 6);
      int recoveredValue1 = (arg1 + recoveredValue0);
      int recoveredValue2 = recoveredValue1;
      int recoveredValue3 = (arg5 & 63);
      int recoveredValue4 = recoveredValue3;
      if (recoveredValue3 != 0) {
         int recoveredValue5 = (recoveredValue2 + 1);
         int recoveredValue6 = (64 - recoveredValue4);
         long recoveredValue7 = com.spire.presentation.packages.sprhrh.spr_u2502__u2030_((long[])(arg0), (int)(recoveredValue5), (long[])(arg2), (int)(arg3), (int)(arg4), (int)(recoveredValue6));
         long recoveredValue8 = recoveredValue7;
         long recoveredValue9 = arg0[recoveredValue2];
         long recoveredValue10 = (recoveredValue9 ^ recoveredValue8);
         arg0[recoveredValue2] = recoveredValue10;
         return;
      } else {
         com.spire.presentation.packages.sprhrh.spr_u233B__u203C_((long[])(arg0), (int)(recoveredValue2), (long[])(arg2), (int)(arg3), (int)(arg4));
         return;
      }
   }

   private static void spr_u2554__u203C_(long[] arg0, int arg1, int arg2) {
      int recoveredValue0 = (arg2 >>> 6);
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = (arg2 & 63);
      int recoveredValue3 = recoveredValue2;
      long recoveredValue4 = (1L << recoveredValue3);
      long recoveredValue5 = recoveredValue4;
      int recoveredValue6 = (arg1 + recoveredValue1);
      long recoveredValue7 = arg0[recoveredValue6];
      long recoveredValue8 = (recoveredValue7 ^ recoveredValue5);
      arg0[recoveredValue6] = recoveredValue8;
      return;
   }

   private static void spr_u250B__u2031_(long[] arg0, int arg1, long[] arg2, int arg3, int arg4, int arg5) {
      switch (arg5) {
         case 3: {
         long[] recoveredValue0 = (long[])(arg0);
         looprecoveredValue1: while (true) {
            if (0 != 0) {
               long[] recoveredValue2 = (long[])(recoveredValue0);
               recoveredValue0 = recoveredValue2;
               continue looprecoveredValue1;
            } else {
               com.spire.presentation.packages.sprhrh.spr_u2243__u203C_((long[])(recoveredValue0), (int)(arg1), (long[])(arg2), (int)(arg3), (int)(arg4));
               return;
            }
         }
         }
         case 4: case 6: default: {
         byte[] recoveredValue3 = com.spire.presentation.packages.sprhrh.spr_u203C_;
         byte recoveredValue4 = recoveredValue3[arg5];
         int recoveredValue5 = (recoveredValue4 - 1);
         com.spire.presentation.packages.sprhrh.spr_u21AE__u203C_((long[])(arg0), (int)(arg1), (long[])(arg2), (int)(arg3), (int)(arg4), (int)(recoveredValue5));
         return;
         }
         case 5: {
         com.spire.presentation.packages.sprhrh.spr_u2578__u203B_((long[])(arg0), (int)(arg1), (long[])(arg2), (int)(arg3), (int)(arg4));
         return;
         }
         case 7: {
         com.spire.presentation.packages.sprhrh.spr_u258B__u203C_((long[])(arg0), (int)(arg1), (long[])(arg2), (int)(arg3), (int)(arg4));
         return;
         }
      }
   }

   private static void spr_u2521__u203C_(long[] arg0, int arg1, int arg2, long arg3, int arg4, int[] arg5) {
      int recoveredValue0 = (arg2 - arg4);
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = arg5.length;
      int recoveredValue3 = recoveredValue2;
      int recoveredValue4 = (int)(recoveredValue3);
      looprecoveredValue5: while (true) {
         int recoveredValue6 = recoveredValue4 + (-1);
         if (recoveredValue6 < 0) {
            com.spire.presentation.packages.sprhrh.spr_u2327__u203C_((long[])(arg0), (int)(arg1), (int)(recoveredValue1), (long)(arg3));
            return;
         } else {
            int recoveredValue7 = arg5[recoveredValue6];
            int recoveredValue8 = (recoveredValue1 + recoveredValue7);
            com.spire.presentation.packages.sprhrh.spr_u2327__u203C_((long[])(arg0), (int)(arg1), (int)(recoveredValue8), (long)(arg3));
            int recoveredValue9 = (int)(recoveredValue6);
            recoveredValue4 = recoveredValue9;
            continue looprecoveredValue5;
         }
      }
   }

   private static long spr_u2502__u2030_(long[] arg0, int arg1, long[] arg2, int arg3, int arg4, int arg5) {
      int recoveredValue0 = (64 - arg5);
      int recoveredValue1 = recoveredValue0;
      long recoveredValue2 = 0L;
      int recoveredValue3 = arg4;
      long recoveredValue4 = (long)(recoveredValue2);
      int recoveredValue5 = (int)(recoveredValue3);
      looprecoveredValue6: while (true) {
         int recoveredValue7 = recoveredValue5 + (-1);
         if (recoveredValue7 < 0) {
            return (long)(recoveredValue4);
         } else {
            int recoveredValue8 = (arg3 + recoveredValue7);
            long recoveredValue9 = arg2[recoveredValue8];
            long recoveredValue10 = recoveredValue9;
            int recoveredValue11 = (arg1 + recoveredValue7);
            long recoveredValue12 = arg0[recoveredValue11];
            long recoveredValue13 = (recoveredValue10 >>> arg5);
            long recoveredValue14 = (recoveredValue13 | recoveredValue4);
            long recoveredValue15 = (recoveredValue12 ^ recoveredValue14);
            arg0[recoveredValue11] = recoveredValue15;
            long recoveredValue16 = (recoveredValue10 << recoveredValue1);
            long recoveredValue17 = recoveredValue16;
            long recoveredValue18 = (long)(recoveredValue17);
            int recoveredValue19 = (int)(recoveredValue7);
            recoveredValue4 = recoveredValue18;
            recoveredValue5 = recoveredValue19;
            continue looprecoveredValue6;
         }
      }
   }

   private static void spr_u2327__u203C_(long[] arg0, int arg1, int arg2, long arg3) {
      int recoveredValue0 = (arg2 >>> 6);
      int recoveredValue1 = (arg1 + recoveredValue0);
      int recoveredValue2 = recoveredValue1;
      int recoveredValue3 = (arg2 & 63);
      int recoveredValue4 = recoveredValue3;
      if (recoveredValue3 != 0) {
         long recoveredValue5 = arg0[recoveredValue2];
         long recoveredValue6 = (arg3 << recoveredValue4);
         long recoveredValue7 = (recoveredValue5 ^ recoveredValue6);
         arg0[recoveredValue2] = recoveredValue7;
         int recoveredValue8 = (64 - recoveredValue4);
         long recoveredValue9 = (arg3 >>> recoveredValue8);
         long recoveredValue10 = recoveredValue9;
         int recoveredValue11 = (recoveredValue9 > 0L ? 1 : recoveredValue9 == 0L ? 0 : -1);
         if (recoveredValue11 == 0) {
            return;
         } else {
            int recoveredValue12 = recoveredValue2 + (1);
            long recoveredValue13 = arg0[recoveredValue12];
            long recoveredValue14 = (recoveredValue13 ^ recoveredValue10);
            arg0[recoveredValue12] = recoveredValue14;
            return;
         }
      } else {
         long recoveredValue15 = arg0[recoveredValue2];
         long recoveredValue16 = (recoveredValue15 ^ arg3);
         arg0[recoveredValue2] = recoveredValue16;
         return;
      }
   }

   private static void spr_u2243__u203C_(long[] arg0, int arg1, long[] arg2, int arg3, int arg4) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         if (recoveredValue2 >= arg4) {
            return;
         } else {
            int recoveredValue4 = (arg3 + recoveredValue1);
            int recoveredValue5 = (arg1 + recoveredValue1);
            long recoveredValue6 = arg0[recoveredValue5];
            long recoveredValue7 = com.spire.presentation.packages.sprhrh.spr_u2514__u203C_((long)(recoveredValue6));
            int recoveredValue8 = recoveredValue1 + (1);
            arg2[recoveredValue4] = recoveredValue7;
            int recoveredValue9 = (int)(recoveredValue8);
            int recoveredValue10 = (int)(recoveredValue8);
            recoveredValue1 = recoveredValue9;
            recoveredValue2 = recoveredValue10;
            continue looprecoveredValue3;
         }
      }
   }

   private static void spr_u21AE__u203C_(long[] arg0, int arg1, long[] arg2, int arg3, int arg4, int arg5) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         if (recoveredValue2 >= arg4) {
            return;
         } else {
            int recoveredValue4 = (arg3 + recoveredValue1);
            int recoveredValue5 = (arg1 + recoveredValue1);
            long recoveredValue6 = arg0[recoveredValue5];
            long recoveredValue7 = com.spire.presentation.packages.sprhrh.spr_u251C__u2031_((long)(recoveredValue6), (int)(arg5));
            int recoveredValue8 = recoveredValue1 + (1);
            arg2[recoveredValue4] = recoveredValue7;
            int recoveredValue9 = (int)(recoveredValue8);
            int recoveredValue10 = (int)(recoveredValue8);
            recoveredValue1 = recoveredValue9;
            recoveredValue2 = recoveredValue10;
            continue looprecoveredValue3;
         }
      }
   }

   private static void spr_u258B__u203C_(long[] arg0, int arg1, long[] arg2, int arg3, int arg4) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         if (recoveredValue2 >= arg4) {
            return;
         } else {
            int recoveredValue4 = (arg3 + recoveredValue1);
            int recoveredValue5 = (arg1 + recoveredValue1);
            long recoveredValue6 = arg0[recoveredValue5];
            long recoveredValue7 = com.spire.presentation.packages.sprhrh.spr_u2326__u203C_((long)(recoveredValue6));
            int recoveredValue8 = recoveredValue1 + (1);
            arg2[recoveredValue4] = recoveredValue7;
            int recoveredValue9 = (int)(recoveredValue8);
            int recoveredValue10 = (int)(recoveredValue8);
            recoveredValue1 = recoveredValue9;
            recoveredValue2 = recoveredValue10;
            continue looprecoveredValue3;
         }
      }
   }

   private static void spr_u2578__u203B_(long[] arg0, int arg1, long[] arg2, int arg3, int arg4) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         if (recoveredValue2 >= arg4) {
            return;
         } else {
            int recoveredValue4 = (arg3 + recoveredValue1);
            int recoveredValue5 = (arg1 + recoveredValue1);
            long recoveredValue6 = arg0[recoveredValue5];
            long recoveredValue7 = com.spire.presentation.packages.sprhrh.spr_u3004__u2030_((long)(recoveredValue6));
            int recoveredValue8 = recoveredValue1 + (1);
            arg2[recoveredValue4] = recoveredValue7;
            int recoveredValue9 = (int)(recoveredValue8);
            int recoveredValue10 = (int)(recoveredValue8);
            recoveredValue1 = recoveredValue9;
            recoveredValue2 = recoveredValue10;
            continue looprecoveredValue3;
         }
      }
   }

   private static long spr_u2514__u203C_(long arg0) {
      long recoveredValue0 = (arg0 & -9223372036854775808L);
      int recoveredValue1 = (int)(arg0);
      int recoveredValue2 = (recoveredValue1 & 2097151);
      long recoveredValue3 = com.spire.presentation.packages.sprhrh.spr_uFE34__u2030_((int)(recoveredValue2));
      long recoveredValue4 = (recoveredValue0 | recoveredValue3);
      long recoveredValue5 = (arg0 >>> 21);
      int recoveredValue6 = (int)(recoveredValue5);
      int recoveredValue7 = (recoveredValue6 & 2097151);
      long recoveredValue8 = com.spire.presentation.packages.sprhrh.spr_uFE34__u2030_((int)(recoveredValue7));
      long recoveredValue9 = (recoveredValue8 << 1);
      long recoveredValue10 = (recoveredValue4 | recoveredValue9);
      long recoveredValue11 = (arg0 >>> 42);
      int recoveredValue12 = (int)(recoveredValue11);
      int recoveredValue13 = (recoveredValue12 & 2097151);
      long recoveredValue14 = com.spire.presentation.packages.sprhrh.spr_uFE34__u2030_((int)(recoveredValue13));
      long recoveredValue15 = (recoveredValue14 << 2);
      long recoveredValue16 = (recoveredValue10 | recoveredValue15);
      return (long)(recoveredValue16);
   }

   private static long spr_u2326__u203C_(long arg0) {
      long recoveredValue0 = (arg0 & -9223372036854775808L);
      long[] recoveredValue1 = com.spire.presentation.packages.sprhrh.spr_u2020_;
      int recoveredValue2 = (int)(arg0);
      int recoveredValue3 = (recoveredValue2 & 511);
      long recoveredValue4 = recoveredValue1[recoveredValue3];
      long recoveredValue5 = (recoveredValue0 | recoveredValue4);
      long[] recoveredValue6 = com.spire.presentation.packages.sprhrh.spr_u2020_;
      long recoveredValue7 = (arg0 >>> 9);
      int recoveredValue8 = (int)(recoveredValue7);
      int recoveredValue9 = (recoveredValue8 & 511);
      long recoveredValue10 = recoveredValue6[recoveredValue9];
      long recoveredValue11 = (recoveredValue10 << 1);
      long recoveredValue12 = (recoveredValue5 | recoveredValue11);
      long[] recoveredValue13 = com.spire.presentation.packages.sprhrh.spr_u2020_;
      long recoveredValue14 = (arg0 >>> 18);
      int recoveredValue15 = (int)(recoveredValue14);
      int recoveredValue16 = (recoveredValue15 & 511);
      long recoveredValue17 = recoveredValue13[recoveredValue16];
      long recoveredValue18 = (recoveredValue17 << 2);
      long recoveredValue19 = (recoveredValue12 | recoveredValue18);
      long[] recoveredValue20 = com.spire.presentation.packages.sprhrh.spr_u2020_;
      long recoveredValue21 = (arg0 >>> 27);
      int recoveredValue22 = (int)(recoveredValue21);
      int recoveredValue23 = (recoveredValue22 & 511);
      long recoveredValue24 = recoveredValue20[recoveredValue23];
      long recoveredValue25 = (recoveredValue24 << 3);
      long recoveredValue26 = (recoveredValue19 | recoveredValue25);
      long[] recoveredValue27 = com.spire.presentation.packages.sprhrh.spr_u2020_;
      long recoveredValue28 = (arg0 >>> 36);
      int recoveredValue29 = (int)(recoveredValue28);
      int recoveredValue30 = (recoveredValue29 & 511);
      long recoveredValue31 = recoveredValue27[recoveredValue30];
      long recoveredValue32 = (recoveredValue31 << 4);
      long recoveredValue33 = (recoveredValue26 | recoveredValue32);
      long[] recoveredValue34 = com.spire.presentation.packages.sprhrh.spr_u2020_;
      long recoveredValue35 = (arg0 >>> 45);
      int recoveredValue36 = (int)(recoveredValue35);
      int recoveredValue37 = (recoveredValue36 & 511);
      long recoveredValue38 = recoveredValue34[recoveredValue37];
      long recoveredValue39 = (recoveredValue38 << 5);
      long recoveredValue40 = (recoveredValue33 | recoveredValue39);
      long[] recoveredValue41 = com.spire.presentation.packages.sprhrh.spr_u2020_;
      long recoveredValue42 = (arg0 >>> 54);
      int recoveredValue43 = (int)(recoveredValue42);
      int recoveredValue44 = (recoveredValue43 & 511);
      long recoveredValue45 = recoveredValue41[recoveredValue44];
      long recoveredValue46 = (recoveredValue45 << 6);
      long recoveredValue47 = (recoveredValue40 | recoveredValue46);
      return (long)(recoveredValue47);
   }

   private static long spr_u3004__u2030_(long arg0) {
      int recoveredValue0 = (int)(arg0);
      int recoveredValue1 = (recoveredValue0 & 8191);
      long recoveredValue2 = com.spire.presentation.packages.sprhrh.spr_u25A6__u203B_((int)(recoveredValue1));
      long recoveredValue3 = (arg0 >>> 13);
      int recoveredValue4 = (int)(recoveredValue3);
      int recoveredValue5 = (recoveredValue4 & 8191);
      long recoveredValue6 = com.spire.presentation.packages.sprhrh.spr_u25A6__u203B_((int)(recoveredValue5));
      long recoveredValue7 = (recoveredValue6 << 1);
      long recoveredValue8 = (recoveredValue2 | recoveredValue7);
      long recoveredValue9 = (arg0 >>> 26);
      int recoveredValue10 = (int)(recoveredValue9);
      int recoveredValue11 = (recoveredValue10 & 8191);
      long recoveredValue12 = com.spire.presentation.packages.sprhrh.spr_u25A6__u203B_((int)(recoveredValue11));
      long recoveredValue13 = (recoveredValue12 << 2);
      long recoveredValue14 = (recoveredValue8 | recoveredValue13);
      long recoveredValue15 = (arg0 >>> 39);
      int recoveredValue16 = (int)(recoveredValue15);
      int recoveredValue17 = (recoveredValue16 & 8191);
      long recoveredValue18 = com.spire.presentation.packages.sprhrh.spr_u25A6__u203B_((int)(recoveredValue17));
      long recoveredValue19 = (recoveredValue18 << 3);
      long recoveredValue20 = (recoveredValue14 | recoveredValue19);
      long recoveredValue21 = (arg0 >>> 52);
      int recoveredValue22 = (int)(recoveredValue21);
      int recoveredValue23 = (recoveredValue22 & 8191);
      long recoveredValue24 = com.spire.presentation.packages.sprhrh.spr_u25A6__u203B_((int)(recoveredValue23));
      long recoveredValue25 = (recoveredValue24 << 4);
      long recoveredValue26 = (recoveredValue20 | recoveredValue25);
      return (long)(recoveredValue26);
   }

   private static long spr_u251C__u2031_(long arg0, int arg1) {
      long recoveredValue0 = (long)(arg0);
      int recoveredValue1 = (int)(arg1);
      int recoveredValue2 = (int)(arg1);
      looprecoveredValue3: while (true) {
         if (recoveredValue2 <= 1) {
            if (recoveredValue1 <= 0) {
               return (long)(recoveredValue0);
            } else {
               int recoveredValue4 = (int)(recoveredValue0);
               long recoveredValue5 = com.spire.presentation.packages.sprhrh.spr_u257A__u203C_((int)(recoveredValue4));
               long recoveredValue6 = (recoveredValue0 >>> 32);
               int recoveredValue7 = (int)(recoveredValue6);
               long recoveredValue8 = com.spire.presentation.packages.sprhrh.spr_u257A__u203C_((int)(recoveredValue7));
               long recoveredValue9 = (recoveredValue8 << 1);
               long recoveredValue10 = (recoveredValue5 | recoveredValue9);
               long recoveredValue11 = recoveredValue10;
               return (long)(recoveredValue11);
            }
         } else {
            int recoveredValue12 = (int)(recoveredValue0);
            int recoveredValue13 = recoveredValue1 + (-2);
            int recoveredValue14 = (recoveredValue12 & 65535);
            long recoveredValue15 = com.spire.presentation.packages.sprhrh.spr_u258C__u2030_((int)(recoveredValue14));
            long recoveredValue16 = (recoveredValue0 >>> 16);
            int recoveredValue17 = (int)(recoveredValue16);
            int recoveredValue18 = (recoveredValue17 & 65535);
            long recoveredValue19 = com.spire.presentation.packages.sprhrh.spr_u258C__u2030_((int)(recoveredValue18));
            long recoveredValue20 = (recoveredValue19 << 1);
            long recoveredValue21 = (recoveredValue15 | recoveredValue20);
            long recoveredValue22 = (recoveredValue0 >>> 32);
            int recoveredValue23 = (int)(recoveredValue22);
            int recoveredValue24 = (recoveredValue23 & 65535);
            long recoveredValue25 = com.spire.presentation.packages.sprhrh.spr_u258C__u2030_((int)(recoveredValue24));
            long recoveredValue26 = (recoveredValue25 << 2);
            long recoveredValue27 = (recoveredValue21 | recoveredValue26);
            long recoveredValue28 = (recoveredValue0 >>> 48);
            int recoveredValue29 = (int)(recoveredValue28);
            int recoveredValue30 = (recoveredValue29 & 65535);
            long recoveredValue31 = com.spire.presentation.packages.sprhrh.spr_u258C__u2030_((int)(recoveredValue30));
            long recoveredValue32 = (recoveredValue31 << 3);
            long recoveredValue33 = (recoveredValue27 | recoveredValue32);
            long recoveredValue34 = recoveredValue33;
            long recoveredValue35 = (long)(recoveredValue34);
            int recoveredValue36 = (int)(recoveredValue13);
            int recoveredValue37 = (int)(recoveredValue13);
            recoveredValue0 = recoveredValue35;
            recoveredValue1 = recoveredValue36;
            recoveredValue2 = recoveredValue37;
            continue looprecoveredValue3;
         }
      }
   }

   private static long spr_uFE34__u2030_(int arg0) {
      int[] recoveredValue0 = com.spire.presentation.packages.sprhrh.spr_u2018_;
      int recoveredValue1 = (arg0 & 127);
      int recoveredValue2 = recoveredValue0[recoveredValue1];
      int recoveredValue3 = recoveredValue2;
      int[] recoveredValue4 = com.spire.presentation.packages.sprhrh.spr_u2018_;
      int recoveredValue5 = (arg0 >>> 7);
      int recoveredValue6 = (recoveredValue5 & 127);
      int recoveredValue7 = recoveredValue4[recoveredValue6];
      int recoveredValue8 = recoveredValue7;
      int[] recoveredValue9 = com.spire.presentation.packages.sprhrh.spr_u2018_;
      int recoveredValue10 = (arg0 >>> 14);
      int recoveredValue11 = recoveredValue9[recoveredValue10];
      long recoveredValue12 = (long)(recoveredValue11);
      long recoveredValue13 = (recoveredValue12 & 4294967295L);
      long recoveredValue14 = (recoveredValue13 << 42);
      long recoveredValue15 = (long)(recoveredValue8);
      long recoveredValue16 = (recoveredValue15 & 4294967295L);
      long recoveredValue17 = (recoveredValue16 << 21);
      long recoveredValue18 = (recoveredValue14 | recoveredValue17);
      long recoveredValue19 = (long)(recoveredValue3);
      long recoveredValue20 = (recoveredValue19 & 4294967295L);
      long recoveredValue21 = (recoveredValue18 | recoveredValue20);
      return (long)(recoveredValue21);
   }

   private static long spr_u25A6__u203B_(int arg0) {
      int[] recoveredValue0 = com.spire.presentation.packages.sprhrh.spr_u00B6_;
      int recoveredValue1 = (arg0 & 127);
      int recoveredValue2 = recoveredValue0[recoveredValue1];
      int recoveredValue3 = recoveredValue2;
      int[] recoveredValue4 = com.spire.presentation.packages.sprhrh.spr_u00B6_;
      int recoveredValue5 = (arg0 >>> 7);
      int recoveredValue6 = recoveredValue4[recoveredValue5];
      long recoveredValue7 = (long)(recoveredValue6);
      long recoveredValue8 = (recoveredValue7 & 4294967295L);
      long recoveredValue9 = (recoveredValue8 << 35);
      long recoveredValue10 = (long)(recoveredValue3);
      long recoveredValue11 = (recoveredValue10 & 4294967295L);
      long recoveredValue12 = (recoveredValue9 | recoveredValue11);
      return (long)(recoveredValue12);
   }

   private static long spr_u258C__u2030_(int arg0) {
      int[] recoveredValue0 = com.spire.presentation.packages.sprhrh.spr_u2031_;
      int recoveredValue1 = (arg0 & 255);
      int recoveredValue2 = recoveredValue0[recoveredValue1];
      int recoveredValue3 = recoveredValue2;
      int[] recoveredValue4 = com.spire.presentation.packages.sprhrh.spr_u2031_;
      int recoveredValue5 = (arg0 >>> 8);
      int recoveredValue6 = recoveredValue4[recoveredValue5];
      long recoveredValue7 = (long)(recoveredValue6);
      long recoveredValue8 = (recoveredValue7 & 4294967295L);
      long recoveredValue9 = (recoveredValue8 << 32);
      long recoveredValue10 = (long)(recoveredValue3);
      long recoveredValue11 = (recoveredValue10 & 4294967295L);
      long recoveredValue12 = (recoveredValue9 | recoveredValue11);
      return (long)(recoveredValue12);
   }


   public sprhrh(long[] arg0) {
      super();
      this.spr_u201C_ = arg0;
      return;
   }

   public sprhrh(long[] arg0, int arg1, int arg2) {
      super();
      if (arg1 != 0) {
         long[] recoveredValue0 = new long[arg2];
         this.spr_u201C_ = recoveredValue0;
         long[] recoveredValue1 = ((com.spire.presentation.packages.sprhrh)(this)).spr_u201C_;
         java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(arg1), (java.lang.Object)(recoveredValue1), (int)(0), (int)(arg2));
         return;
      } else {
         int recoveredValue2 = arg0.length;
         if (!(arg2 != recoveredValue2)) {
            this.spr_u201C_ = arg0;
            return;
         }
         long[] recoveredValue3 = new long[arg2];
         this.spr_u201C_ = recoveredValue3;
         long[] recoveredValue4 = ((com.spire.presentation.packages.sprhrh)(this)).spr_u201C_;
         java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(arg1), (java.lang.Object)(recoveredValue4), (int)(0), (int)(arg2));
         return;
      }
   }

   public sprhrh(int arg0) {
      super();
      long[] recoveredValue0 = new long[arg0];
      this.spr_u201C_ = recoveredValue0;
      return;
   }

   public sprhrh(java.math.BigInteger arg0) {
      super();
      if (arg0 == null) {
         java.lang.IllegalArgumentException recoveredValue3 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprvxba.spr_u2156__u201C_((java.lang.String)(("\u0002\u001e\u001d\u0011\u0007\u0019\u000fP-B\u0006P\r\u0019\u000e\u001c\u000fP\u001d\u0011\u0007\u0005\u000e"))))));
         throw recoveredValue3;
      } else {
         int recoveredValue4 = ((java.math.BigInteger)(arg0)).signum();
         if (!(recoveredValue4 >= 0)) {
            java.lang.IllegalArgumentException recoveredValue8 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprvxba.spr_u2156__u201C_((java.lang.String)(("\u0002\u001e\u001d\u0011\u0007\u0019\u000fP-B\u0006P\r\u0019\u000e\u001c\u000fP\u001d\u0011\u0007\u0005\u000e"))))));
            throw recoveredValue8;
         }
         int recoveredValue9 = ((java.math.BigInteger)(arg0)).signum();
         if (!(recoveredValue9 != 0)) {
            long[] recoveredValue10 = new long[1];
            recoveredValue10[0] = 0L;
            this.spr_u201C_ = recoveredValue10;
            return;
         }
         byte[] recoveredValue11 = ((java.math.BigInteger)(arg0)).toByteArray();
         byte[] recoveredValue12 = recoveredValue11;
         int recoveredValue13 = recoveredValue11.length;
         int recoveredValue14 = recoveredValue13;
         int recoveredValue15 = 0;
         byte recoveredValue16 = recoveredValue12[0];
         int recoveredValue22;
         int recoveredValue23;
         joinrecoveredValue17: {
   if (recoveredValue16 != 0) {
            recoveredValue22 = (int)(recoveredValue14);
   recoveredValue23 = (int)(recoveredValue15);
            break joinrecoveredValue17;
         } else {
            int recoveredValue19 = 1;
            int recoveredValue20 = recoveredValue14 + (-1);
            recoveredValue22 = (int)(recoveredValue20);
   recoveredValue23 = (int)(recoveredValue19);
            break joinrecoveredValue17;
         }
         }
         int recoveredValue24 = (recoveredValue22 + 7);
         int recoveredValue25 = (recoveredValue24 / 8);
         int recoveredValue26 = recoveredValue25;
         long[] recoveredValue27 = new long[recoveredValue26];
         this.spr_u201C_ = recoveredValue27;
         int recoveredValue28 = (recoveredValue26 - 1);
         int recoveredValue29 = recoveredValue28;
         int recoveredValue30 = (recoveredValue22 % 8);
         int recoveredValue31 = (recoveredValue30 + recoveredValue23);
         int recoveredValue32 = recoveredValue31;
         long recoveredValue33 = 0L;
         int recoveredValue34 = recoveredValue23;
         if (recoveredValue23 >= recoveredValue32) {
            int recoveredValue35 = (int)(recoveredValue29);
            long recoveredValue36 = (long)(recoveredValue33);
            int recoveredValue37 = (int)(recoveredValue34);
            int recoveredValue38 = (int)(recoveredValue29);
            looprecoveredValue39: while (true) {
               if (recoveredValue38 < 0) {
                  return;
               } else {
                  long recoveredValue40 = 0L;
                  int recoveredValue41 = 0;
                  long recoveredValue42 = (long)(recoveredValue40);
                  int recoveredValue43 = (int)(recoveredValue37);
                  int recoveredValue44 = (int)(recoveredValue41);
                  int recoveredValue45 = (int)(0);
                  looprecoveredValue46: while (true) {
                     if (recoveredValue45 >= 8) {
                        long[] recoveredValue47 = ((com.spire.presentation.packages.sprhrh)(this)).spr_u201C_;
                        int recoveredValue48 = recoveredValue35 + (-1);
                        recoveredValue47[recoveredValue35] = recoveredValue42;
                        int recoveredValue49 = (int)(recoveredValue48);
                        long recoveredValue50 = (long)(recoveredValue42);
                        int recoveredValue51 = (int)(recoveredValue43);
                        int recoveredValue52 = (int)(recoveredValue48);
                        recoveredValue35 = recoveredValue49;
                        recoveredValue36 = recoveredValue50;
                        recoveredValue37 = recoveredValue51;
                        recoveredValue38 = recoveredValue52;
                        continue looprecoveredValue39;
                     } else {
                        long recoveredValue53 = (recoveredValue42 << 8);
                        long recoveredValue54 = recoveredValue53;
                        byte recoveredValue55 = recoveredValue12[recoveredValue43];
                        int recoveredValue56 = (recoveredValue55 & 255);
                        int recoveredValue57 = recoveredValue43 + (1);
                        int recoveredValue58 = recoveredValue56;
                        int recoveredValue59 = recoveredValue44 + (1);
                        long recoveredValue60 = (long)(recoveredValue58);
                        long recoveredValue61 = (recoveredValue54 | recoveredValue60);
                        long recoveredValue62 = recoveredValue61;
                        long recoveredValue63 = (long)(recoveredValue62);
                        int recoveredValue64 = (int)(recoveredValue57);
                        int recoveredValue65 = (int)(recoveredValue59);
                        int recoveredValue66 = (int)(recoveredValue59);
                        recoveredValue42 = recoveredValue63;
                        recoveredValue43 = recoveredValue64;
                        recoveredValue44 = recoveredValue65;
                        recoveredValue45 = recoveredValue66;
                        continue looprecoveredValue46;
                     }
                  }
               }
            }
         } else {
            long recoveredValue67 = (long)(recoveredValue33);
            int recoveredValue68 = (int)(recoveredValue34);
            int recoveredValue69 = (int)(recoveredValue34);
            looprecoveredValue70: while (true) {
               if (recoveredValue69 >= recoveredValue32) {
                  long[] recoveredValue71 = ((com.spire.presentation.packages.sprhrh)(this)).spr_u201C_;
                  int recoveredValue72 = recoveredValue29 + (-1);
                  recoveredValue71[recoveredValue29] = recoveredValue67;
                  int recoveredValue73 = (int)(recoveredValue72);
                  long recoveredValue74 = (long)(recoveredValue67);
                  int recoveredValue75 = (int)(recoveredValue68);
                  int recoveredValue76 = (int)(recoveredValue72);
                  looprecoveredValue77: while (true) {
                     if (recoveredValue76 < 0) {
                        return;
                     } else {
                        long recoveredValue78 = 0L;
                        int recoveredValue79 = 0;
                        long recoveredValue80 = (long)(recoveredValue78);
                        int recoveredValue81 = (int)(recoveredValue75);
                        int recoveredValue82 = (int)(recoveredValue79);
                        int recoveredValue83 = (int)(0);
                        looprecoveredValue84: while (true) {
                           if (recoveredValue83 >= 8) {
                              long[] recoveredValue85 = ((com.spire.presentation.packages.sprhrh)(this)).spr_u201C_;
                              int recoveredValue86 = recoveredValue73 + (-1);
                              recoveredValue85[recoveredValue73] = recoveredValue80;
                              int recoveredValue87 = (int)(recoveredValue86);
                              long recoveredValue88 = (long)(recoveredValue80);
                              int recoveredValue89 = (int)(recoveredValue81);
                              int recoveredValue90 = (int)(recoveredValue86);
                              recoveredValue73 = recoveredValue87;
                              recoveredValue74 = recoveredValue88;
                              recoveredValue75 = recoveredValue89;
                              recoveredValue76 = recoveredValue90;
                              continue looprecoveredValue77;
                           } else {
                              long recoveredValue91 = (recoveredValue80 << 8);
                              long recoveredValue92 = recoveredValue91;
                              byte recoveredValue93 = recoveredValue12[recoveredValue81];
                              int recoveredValue94 = (recoveredValue93 & 255);
                              int recoveredValue95 = recoveredValue81 + (1);
                              int recoveredValue96 = recoveredValue94;
                              int recoveredValue97 = recoveredValue82 + (1);
                              long recoveredValue98 = (long)(recoveredValue96);
                              long recoveredValue99 = (recoveredValue92 | recoveredValue98);
                              long recoveredValue100 = recoveredValue99;
                              long recoveredValue101 = (long)(recoveredValue100);
                              int recoveredValue102 = (int)(recoveredValue95);
                              int recoveredValue103 = (int)(recoveredValue97);
                              int recoveredValue104 = (int)(recoveredValue97);
                              recoveredValue80 = recoveredValue101;
                              recoveredValue81 = recoveredValue102;
                              recoveredValue82 = recoveredValue103;
                              recoveredValue83 = recoveredValue104;
                              continue looprecoveredValue84;
                           }
                        }
                     }
                  }
               } else {
                  long recoveredValue105 = (recoveredValue67 << 8);
                  long recoveredValue106 = recoveredValue105;
                  byte recoveredValue107 = recoveredValue12[recoveredValue68];
                  int recoveredValue108 = (recoveredValue107 & 255);
                  int recoveredValue109 = recoveredValue108;
                  int recoveredValue110 = recoveredValue68 + (1);
                  long recoveredValue111 = (long)(recoveredValue109);
                  long recoveredValue112 = (recoveredValue106 | recoveredValue111);
                  long recoveredValue113 = recoveredValue112;
                  long recoveredValue114 = (long)(recoveredValue113);
                  int recoveredValue115 = (int)(recoveredValue110);
                  int recoveredValue116 = (int)(recoveredValue110);
                  recoveredValue67 = recoveredValue114;
                  recoveredValue68 = recoveredValue115;
                  recoveredValue69 = recoveredValue116;
                  continue looprecoveredValue70;
               }
            }
         }
      }
   }
}
