package com.spire.presentation.packages;

import java.util.Arrays;

public final class sprjeda {
   public sprhbda spr_u2023_;
   public int spr_u2013_;
   public int[] spr_uFEFF__u2014_;
   public int spr_u00AC_;
   public int spr_uFE3B_;
   public sprlyca spr_u203B_;
   public int spr_u00A7_;
   private static final int spr_u2046_ = 1440;
   public int[] spr_u2122_;
   public long spr_u2021_;
   public int[] spr_u2022_;
   public sprzqca spr_u00AE_;
   public static int[] spr_u00A9_;
   public byte[] spr_u2019_;
   public int spr_u00B6_;
   public int spr_u201C_;
   public int spr_u2018_;
   public int spr_u2020_;
   public int[] spr_u2026_;
   public int spr_u203C_;
   private int spr_u201D_;
   public Object spr_u2031_;

   public void spr_u2588__u2504_/* $VF was: spr█┄ */(byte[] abyte, int i, int j) {
      System.arraycopy(abyte, i, this.spr_u2019_, 0, j);
      this.spr_u2018_ = this.spr_uFE3B_ = j;
   }

   public int spr_u222D__u2505_/* $VF was: spr∭┅ */() {
      return this.spr_u201D_ == 1 ? 1 : 0;
   }

   public sprjeda(sprzqca sprzqca, Object object, int i) {
      int[] aint2 = new int[1];
      boolean flag3 = true;
      this.spr_u2026_ = aint2;
      int[] aint1 = new int[1];
      boolean flag1 = true;
      this.spr_u2122_ = aint1;
      this.spr_u203B_ = new sprlyca();
      this.spr_u2023_ = new sprhbda();
      this.spr_u00AE_ = sprzqca;
      int[] aint = new int[4320];
      boolean flag2 = true;
      this.spr_uFEFF__u2014_ = aint;
      byte[] abyte = new byte[i];
      boolean flag = true;
      this.spr_u2019_ = abyte;
      this.spr_u2013_ = i;
      this.spr_u2031_ = object;
      this.spr_u201D_ = 0;
      this.spr_u2504_/* $VF was: spr┄ */();
   }

   public void spr_u25CF__u2505_/* $VF was: spr●┅ */() {
      this.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u2019_ = null;
      this.spr_uFEFF__u2014_ = null;
   }

   public int spr_u2519__u00B6_/* $VF was: spr┙¶ */(int i) {
      int k;
      for (int l = k = 0; l < 2; l = ++k) {
         int j;
         if (k == 0) {
            sprjeda sprjeda;
            if (this.spr_u2018_ <= this.spr_uFE3B_) {
               l = this.spr_uFE3B_;
               sprjeda = this;
            } else {
               l = this.spr_u2013_;
               sprjeda = this;
            }

            l = j = l - sprjeda.spr_u2018_;
         } else {
            l = j = this.spr_uFE3B_ - this.spr_u2018_;
         }

         if (l == 0) {
            if (i == -5) {
               i = 0;
            }

            return i;
         }

         if (j > this.spr_u00AE_.spr_u00B6_) {
            j = this.spr_u00AE_.spr_u00B6_;
         }

         if (j != 0 && i == -5) {
            i = 0;
         }

         this.spr_u00AE_.spr_u00B6_ -= j;
         this.spr_u00AE_.spr_u00AE_ += j;
         if (this.spr_u2031_ != null) {
            this.spr_u00AE_.spr_u2031_ = this.spr_u2021_ = sprqvca.spr_u222C__u2505_/* $VF was: spr∬┅ */(this.spr_u2021_, this.spr_u2019_, this.spr_u2018_, j);
         }

         System.arraycopy(this.spr_u2019_, this.spr_u2018_, this.spr_u00AE_.spr_u2046_, this.spr_u00AE_.spr_u2026_, j);
         this.spr_u00AE_.spr_u2026_ += j;
         this.spr_u2018_ += j;
         if (this.spr_u2018_ == this.spr_u2013_ && k == 0) {
            this.spr_u2018_ = 0;
            if (this.spr_uFE3B_ == this.spr_u2013_) {
               this.spr_uFE3B_ = 0;
            }
         } else {
            k++;
         }
      }

      return i;
   }

   public long spr_u2504_/* $VF was: spr┄ */() {
      long i = this.spr_u2021_;
      this.spr_u201D_ = 0;
      this.spr_u00AC_ = 0;
      this.spr_u203C_ = 0;
      this.spr_u2018_ = this.spr_uFE3B_ = 0;
      if (this.spr_u2031_ != null) {
         this.spr_u00AE_.spr_u2031_ = this.spr_u2021_ = sprqvca.spr_u222C__u2505_/* $VF was: spr∬┅ */(0L, null, 0, 0);
      }

      return i;
   }

   static {
      int[] aint = new int[19];
      boolean flag = true;
      aint[0] = 16;
      aint[1] = 17;
      aint[2] = 18;
      aint[3] = 0;
      aint[4] = 8;
      aint[5] = 7;
      aint[6] = 9;
      aint[7] = 6;
      aint[8] = 10;
      aint[9] = 5;
      aint[10] = 11;
      aint[11] = 4;
      aint[12] = 12;
      aint[13] = 3;
      aint[14] = 13;
      aint[15] = 2;
      aint[16] = 14;
      aint[17] = 1;
      aint[18] = 15;
      spr_u00A9_ = aint;
   }

   public int spr_u258F__u2505_/* $VF was: spr▏┅ */(int i) {
      int i1 = this.spr_u00AE_.spr_u2122_;
      int j1 = this.spr_u00AE_.spr_u2020_;
      int k = this.spr_u203C_;
      int l = this.spr_u00AC_;
      int k1 = this.spr_uFE3B_;
      int l1 = this.spr_uFE3B_ < this.spr_u2018_ ? this.spr_u2018_ - k1 - 1 : this.spr_u2013_ - k1;

      label335:
      while (true) {
         label328:
         while (true) {
            label326: {
               switch (this.spr_u201D_) {
                  case 0:
                     int l5 = l;


                     while (l5 < 3) {
                        if (j1 == 0) {
                           this.spr_u203C_ = k;
                           this.spr_u00AC_ = l;
                           this.spr_u00AE_.spr_u2020_ = j1;
                           this.spr_u00AE_.spr_u2022_ = this.spr_u00AE_.spr_u2022_ + (i1 - this.spr_u00AE_.spr_u2122_);
                           this.spr_u00AE_.spr_u2122_ = i1;
                           this.spr_uFE3B_ = k1;
                           return this.spr_u2519__u00B6_/* $VF was: spr┙¶ */(i);
                        }

                        i = 0;
                        j1--;
                        int j7 = this.spr_u00AE_.spr_u203C_[i1] & 255;
                        i1++;
                        j7 &= 255;
                        int k8 = l;
                        l += 8;
                        k |= j7 << k8;
                        l5 = l;
                     }

                     int l3 = k & 7;
                     this.spr_u2020_ = l3 & 1;
                     long i2;
                     if ((i2 = (l3 & 4294967295L) >> 1) == 0L) {
                        l -= 3;
                        k >>= 3;
                        l3 = l & 7;
                        k >>= l3;
                        l -= l3;
                        this.spr_u201D_ = 1;
                     } else if (i2 == 1L) {
                        int[] aint9 = new int[1];
                        boolean flag2 = true;
                        int[] aint2 = aint9;
                        int[] aint10 = new int[1];
                        flag2 = true;
                        int[] aint4 = aint10;
                        int[][] aint11 = new int[1][];
                        flag2 = true;
                        int[][] aint6 = aint11;
                        int[][] aint12 = new int[1][];
                        flag2 = true;
                        int[][] aint7 = aint12;
                        sprhbda.spr_u25A6__u2159_/* $VF was: spr▦⅙ */(aint2, aint4, aint6, aint7, this.spr_u00AE_);
                        this.spr_u203B_.spr_u253E__u2505_/* $VF was: spr┾┅ */(aint2[0], aint4[0], aint6[0], 0, aint7[0], 0);
                        l -= 3;
                        k >>= 3;
                        this.spr_u201D_ = 6;
                     } else if (i2 == 2L) {
                        l -= 3;
                        k >>= 3;
                        this.spr_u201D_ = 3;
                     } else if (i2 == 3L) {
                        l -= 3;
                        k >>= 3;
                        this.spr_u201D_ = 9;
                        this.spr_u00AE_.spr_u2019_ = "invalid block type";
                        int b5 = -3;
                        this.spr_u203C_ = k;
                        this.spr_u00AC_ = l;
                        this.spr_u00AE_.spr_u2020_ = j1;
                        this.spr_u00AE_.spr_u2022_ = this.spr_u00AE_.spr_u2022_ + (i1 - this.spr_u00AE_.spr_u2122_);
                        this.spr_u00AE_.spr_u2122_ = i1;
                        this.spr_uFE3B_ = k1;
                        return this.spr_u2519__u00B6_/* $VF was: spr┙¶ */(b5);
                     }
                     continue;
                  case 1:
                     for (int k5 = l; k5 < 32; k5 = l) {
                        if (j1 == 0) {
                           this.spr_u203C_ = k;
                           this.spr_u00AC_ = l;
                           this.spr_u00AE_.spr_u2020_ = j1;
                           this.spr_u00AE_.spr_u2022_ = this.spr_u00AE_.spr_u2022_ + (i1 - this.spr_u00AE_.spr_u2122_);
                           this.spr_u00AE_.spr_u2122_ = i1;
                           this.spr_uFE3B_ = k1;
                           return this.spr_u2519__u00B6_/* $VF was: spr┙¶ */(i);
                        }

                        i = 0;
                        j1--;
                        int i7 = this.spr_u00AE_.spr_u203C_[i1] & 255;
                        i1++;
                        i7 &= 255;
                        int j8 = l;
                        l += 8;
                        k |= i7 << j8;
                     }

                     if ((~k >> 16 & 65535) != (k & 65535)) {
                        this.spr_u201D_ = 9;
                        this.spr_u00AE_.spr_u2019_ = "invalid stored block lengths";
                        int b4 = -3;
                        this.spr_u203C_ = k;
                        this.spr_u00AC_ = l;
                        this.spr_u00AE_.spr_u2020_ = j1;
                        this.spr_u00AE_.spr_u2022_ = this.spr_u00AE_.spr_u2022_ + (i1 - this.spr_u00AE_.spr_u2122_);
                        this.spr_u00AE_.spr_u2122_ = i1;
                        this.spr_uFE3B_ = k1;
                        return this.spr_u2519__u00B6_/* $VF was: spr┙¶ */(b4);
                     }

                     this.spr_u201C_ = k & 65535;
                     l = 0;
                     k = 0;
                     this.spr_u201D_ = this.spr_u201C_ != 0 ? 2 : (this.spr_u2020_ != 0 ? 7 : 0);
                     continue;
                  case 2:
                     if (j1 == 0) {
                        this.spr_u203C_ = k;
                        this.spr_u00AC_ = l;
                        this.spr_u00AE_.spr_u2020_ = j1;
                        this.spr_u00AE_.spr_u2022_ = this.spr_u00AE_.spr_u2022_ + (i1 - this.spr_u00AE_.spr_u2122_);
                        this.spr_u00AE_.spr_u2122_ = i1;
                        this.spr_uFE3B_ = k1;
                        return this.spr_u2519__u00B6_/* $VF was: spr┙¶ */(i);
                     }

                     if (l1 == 0) {
                        if (k1 == this.spr_u2013_ && this.spr_u2018_ != 0) {
                           k1 = 0;
                           l1 = 0 < this.spr_u2018_ ? this.spr_u2018_ - k1 - 1 : this.spr_u2013_ - k1;
                        }

                        if (l1 == 0) {
                           this.spr_uFE3B_ = k1;
                           i = this.spr_u2519__u00B6_/* $VF was: spr┙¶ */(i);
                           k1 = this.spr_uFE3B_;
                           l1 = this.spr_uFE3B_ < this.spr_u2018_ ? this.spr_u2018_ - k1 - 1 : this.spr_u2013_ - k1;
                           if (k1 == this.spr_u2013_ && this.spr_u2018_ != 0) {
                              k1 = 0;
                              l1 = 0 < this.spr_u2018_ ? this.spr_u2018_ - k1 - 1 : this.spr_u2013_ - k1;
                           }

                           if (l1 == 0) {
                              this.spr_u203C_ = k;
                              this.spr_u00AC_ = l;
                              this.spr_u00AE_.spr_u2020_ = j1;
                              this.spr_u00AE_.spr_u2022_ = this.spr_u00AE_.spr_u2022_ + (i1 - this.spr_u00AE_.spr_u2122_);
                              this.spr_u00AE_.spr_u2122_ = i1;
                              this.spr_uFE3B_ = k1;
                              return this.spr_u2519__u00B6_/* $VF was: spr┙¶ */(i);
                           }
                        }
                     }

                     i = 0;
                     int k3 = this.spr_u201C_;
                     if (this.spr_u201C_ > j1) {
                        k3 = j1;
                     }

                     if (k3 > l1) {
                        k3 = l1;
                     }

                     System.arraycopy(this.spr_u00AE_.spr_u203C_, i1, this.spr_u2019_, k1, k3);
                     i1 += k3;
                     j1 -= k3;
                     k1 += k3;
                     l1 -= k3;
                     if ((this.spr_u201C_ -= k3) == 0) {
                        this.spr_u201D_ = this.spr_u2020_ != 0 ? 7 : 0;
                     }
                     continue;
                  case 3:
                     for (int l8 = l; l8 < 14; l8 = l) {
                        if (j1 == 0) {
                           this.spr_u203C_ = k;
                           this.spr_u00AC_ = l;
                           this.spr_u00AE_.spr_u2020_ = j1;
                           this.spr_u00AE_.spr_u2022_ = this.spr_u00AE_.spr_u2022_ + (i1 - this.spr_u00AE_.spr_u2122_);
                           this.spr_u00AE_.spr_u2122_ = i1;
                           this.spr_uFE3B_ = k1;
                           return this.spr_u2519__u00B6_/* $VF was: spr┙¶ */(i);
                        }

                        i = 0;
                        j1--;
                        int i9 = this.spr_u00AE_.spr_u203C_[i1] & 255;
                        i1++;
                        i9 &= 255;
                        int j9 = l;
                        l += 8;
                        k |= i9 << j9;
                     }

                     int j;
                     this.spr_u00B6_ = j = k & 16383;
                     if ((j & 31) > 29 || (j >> 5 & 31) > 29) {
                        this.spr_u201D_ = 9;
                        this.spr_u00AE_.spr_u2019_ = "too many length or distance symbols";
                        int b3 = -3;
                        this.spr_u203C_ = k;
                        this.spr_u00AC_ = l;
                        this.spr_u00AE_.spr_u2020_ = j1;
                        this.spr_u00AE_.spr_u2022_ = this.spr_u00AE_.spr_u2022_ + (i1 - this.spr_u00AE_.spr_u2122_);
                        this.spr_u00AE_.spr_u2122_ = i1;
                        this.spr_uFE3B_ = k1;
                        return this.spr_u2519__u00B6_/* $VF was: spr┙¶ */(b3);
                     }

                     j = 258 + (j & 31) + (j >> 5 & 31);
                     int i4;
                     if (this.spr_u2022_ != null && this.spr_u2022_.length >= j) {
                        Arrays.fill(this.spr_u2022_, 0, j, 0);
                        i4 = k;
                     } else {
                        int[] aint13 = new int[j];
                        boolean flag3 = true;
                        this.spr_u2022_ = aint13;
                        i4 = k;
                     }

                     k = i4 >> 14;
                     l -= 14;
                     this.spr_u00A7_ = 0;
                     this.spr_u201D_ = 4;
                  case 4:
                     for (sprjeda sprjeda = this; sprjeda.spr_u00A7_ < 4 + (this.spr_u00B6_ >> 10); sprjeda = this) {
                        for (int j4 = l; j4 < 3; j4 = l) {
                           if (j1 == 0) {
                              this.spr_u203C_ = k;
                              this.spr_u00AC_ = l;
                              this.spr_u00AE_.spr_u2020_ = j1;
                              this.spr_u00AE_.spr_u2022_ = this.spr_u00AE_.spr_u2022_ + (i1 - this.spr_u00AE_.spr_u2122_);
                              this.spr_u00AE_.spr_u2122_ = i1;
                              this.spr_uFE3B_ = k1;
                              return this.spr_u2519__u00B6_/* $VF was: spr┙¶ */(i);
                           }

                           i = 0;
                           j1--;
                           int i6 = this.spr_u00AE_.spr_u203C_[i1] & 255;
                           i1++;
                           i6 &= 255;
                           int k7 = l;
                           l += 8;
                           k |= i6 << k7;
                        }

                        this.spr_u2022_[spr_u00A9_[this.spr_u00A7_++]] = k & 7;
                        l -= 3;
                        k >>= 3;
                     }

                     for (sprjeda sprjedax = this; sprjedax.spr_u00A7_ < 19; sprjedax = this) {
                        this.spr_u2022_[spr_u00A9_[this.spr_u00A7_++]] = 0;
                     }

                     this.spr_u2026_[0] = 7;
                     int i3;
                     if ((i3 = this.spr_u2023_.spr_u250F__u2159_/* $VF was: spr┏⅙ */(this.spr_u2022_, this.spr_u2026_, this.spr_u2122_, this.spr_uFEFF__u2014_, this.spr_u00AE_)) != 0) {
                        i = i3;
                        if (i3 == -3) {
                           this.spr_u2022_ = null;
                           this.spr_u201D_ = 9;
                        }

                        this.spr_u203C_ = k;
                        this.spr_u00AC_ = l;
                        this.spr_u00AE_.spr_u2020_ = j1;
                        this.spr_u00AE_.spr_u2022_ = this.spr_u00AE_.spr_u2022_ + (i1 - this.spr_u00AE_.spr_u2122_);
                        this.spr_u00AE_.spr_u2122_ = i1;
                        this.spr_uFE3B_ = k1;
                        return this.spr_u2519__u00B6_/* $VF was: spr┙¶ */(i);
                     }

                     this.spr_u00A7_ = 0;
                     this.spr_u201D_ = 5;
                  case 5:
                     break;
                  case 6:
                     break label326;
                  case 7:
                     break label328;
                  case 8:
                     break label335;
                  case 9:
                     int b1 = -3;
                     this.spr_u203C_ = k;
                     this.spr_u00AC_ = l;
                     this.spr_u00AE_.spr_u2020_ = j1;
                     this.spr_u00AE_.spr_u2022_ = this.spr_u00AE_.spr_u2022_ + (i1 - this.spr_u00AE_.spr_u2122_);
                     this.spr_u00AE_.spr_u2122_ = i1;
                     this.spr_uFE3B_ = k1;
                     return this.spr_u2519__u00B6_/* $VF was: spr┙¶ */(-3);
                  default:
                     int b0 = -2;
                     this.spr_u203C_ = k;
                     this.spr_u00AC_ = l;
                     this.spr_u00AE_.spr_u2020_ = j1;
                     this.spr_u00AE_.spr_u2022_ = this.spr_u00AE_.spr_u2022_ + (i1 - this.spr_u00AE_.spr_u2122_);
                     this.spr_u00AE_.spr_u2122_ = i1;
                     this.spr_uFE3B_ = k1;
                     return this.spr_u2519__u00B6_/* $VF was: spr┙¶ */(-2);
               }

               while (true) {
                  int j3 = this.spr_u00B6_;
                  if (this.spr_u00A7_ >= 258 + (j3 & 31) + (j3 >> 5 & 31)) {
                     this.spr_u2122_[0] = -1;
                     int[] aint8 = new int[1];
                     boolean flag1 = true;
                     aint8[0] = 9;
                     int[] aint1 = aint8;
                     aint8 = new int[1];
                     flag1 = true;
                     aint8[0] = 6;
                     int[] aint3 = aint8;
                     aint8 = new int[1];
                     flag1 = true;
                     int[] aint5 = aint8;
                     aint8 = new int[1];
                     flag1 = true;
                     int[] aint = aint8;
                     j3 = this.spr_u00B6_;
                     if ((
                           j3 = this.spr_u2023_
                              .spr_u2158__u2158_/* $VF was: spr⅘⅘ */(257 + (j3 & 31), 1 + (j3 >> 5 & 31), this.spr_u2022_, aint1, aint3, aint5, aint, this.spr_uFEFF__u2014_, this.spr_u00AE_)
                        )
                        != 0) {
                        if (j3 == -3) {
                           this.spr_u2022_ = null;
                           this.spr_u201D_ = 9;
                        }

                        this.spr_u203C_ = k;
                        this.spr_u00AC_ = l;
                        this.spr_u00AE_.spr_u2020_ = j1;
                        this.spr_u00AE_.spr_u2022_ = this.spr_u00AE_.spr_u2022_ + (i1 - this.spr_u00AE_.spr_u2122_);
                        this.spr_u00AE_.spr_u2122_ = i1;
                        this.spr_uFE3B_ = k1;
                        return this.spr_u2519__u00B6_/* $VF was: spr┙¶ */(j3);
                     }

                     this.spr_u203B_.spr_u253E__u2505_/* $VF was: spr┾┅ */(aint1[0], aint3[0], this.spr_uFEFF__u2014_, aint5[0], this.spr_uFEFF__u2014_, aint[0]);
                     this.spr_u201D_ = 6;
                     break;
                  }

                  j3 = this.spr_u2026_[0];

                  for (int k4 = l; k4 < j3; k4 = l) {
                     if (j1 == 0) {
                        this.spr_u203C_ = k;
                        this.spr_u00AC_ = l;
                        this.spr_u00AE_.spr_u2020_ = j1;
                        this.spr_u00AE_.spr_u2022_ = this.spr_u00AE_.spr_u2022_ + (i1 - this.spr_u00AE_.spr_u2122_);
                        this.spr_u00AE_.spr_u2122_ = i1;
                        this.spr_uFE3B_ = k1;
                        return this.spr_u2519__u00B6_/* $VF was: spr┙¶ */(i);
                     }

                     i = 0;
                     j1--;
                     int j6 = this.spr_u00AE_.spr_u203C_[i1] & 255;
                     i1++;
                     j6 &= 255;
                     int l7 = l;
                     l += 8;
                     k |= j6 << l7;
                  }

                  j3 = this.spr_uFEFF__u2014_[(this.spr_u2122_[0] + (k & sprtyca.spr_u2031_[j3])) * 3 + 1];
                  int l2;
                  if ((l2 = this.spr_uFEFF__u2014_[(this.spr_u2122_[0] + (k & sprtyca.spr_u2031_[j3])) * 3 + 2]) < 16) {
                     k >>= j3;
                     l -= j3;
                     this.spr_u2022_[this.spr_u00A7_++] = l2;
                  } else {
                     int j2 = l2 == 18 ? 7 : l2 - 14;
                     int k2 = l2 == 18 ? 11 : 3;

                     for (int l4 = l; l4 < j3 + j2; l4 = l) {
                        if (j1 == 0) {
                           this.spr_u203C_ = k;
                           this.spr_u00AC_ = l;
                           this.spr_u00AE_.spr_u2020_ = j1;
                           this.spr_u00AE_.spr_u2022_ = this.spr_u00AE_.spr_u2022_ + (i1 - this.spr_u00AE_.spr_u2122_);
                           this.spr_u00AE_.spr_u2122_ = i1;
                           this.spr_uFE3B_ = k1;
                           return this.spr_u2519__u00B6_/* $VF was: spr┙¶ */(i);
                        }

                        i = 0;
                        j1--;
                        int k6 = this.spr_u00AE_.spr_u203C_[i1] & 255;
                        i1++;
                        k6 &= 255;
                        int i8 = l;
                        l += 8;
                        k |= k6 << i8;
                     }

                     k >>= j3;
                     l -= j3;
                     k2 += k & sprtyca.spr_u2031_[j2];
                     k >>= j2;
                     l -= j2;
                     j2 = this.spr_u00A7_;
                     j3 = this.spr_u00B6_;
                     if (j2 + k2 > 258 + (j3 & 31) + (j3 >> 5 & 31) || l2 == 16 && j2 < 1) {
                        this.spr_u2022_ = null;
                        this.spr_u201D_ = 9;
                        this.spr_u00AE_.spr_u2019_ = "invalid bit length repeat";
                        int b2 = -3;
                        this.spr_u203C_ = k;
                        this.spr_u00AC_ = l;
                        this.spr_u00AE_.spr_u2020_ = j1;
                        this.spr_u00AE_.spr_u2022_ = this.spr_u00AE_.spr_u2022_ + (i1 - this.spr_u00AE_.spr_u2122_);
                        this.spr_u00AE_.spr_u2122_ = i1;
                        this.spr_uFE3B_ = k1;
                        return this.spr_u2519__u00B6_/* $VF was: spr┙¶ */(b2);
                     }

                     l2 = l2 == 16 ? this.spr_u2022_[j2 - 1] : 0;

                     do {
                        int l6 = j2++;
                        k2--;
                        this.spr_u2022_[l6] = l2;
                     } while (k2 != 0);

                     this.spr_u00A7_ = j2;
                  }
               }
            }

            this.spr_u203C_ = k;
            this.spr_u00AC_ = l;
            this.spr_u00AE_.spr_u2020_ = j1;
            this.spr_u00AE_.spr_u2022_ = this.spr_u00AE_.spr_u2022_ + (i1 - this.spr_u00AE_.spr_u2122_);
            this.spr_u00AE_.spr_u2122_ = i1;
            this.spr_uFE3B_ = k1;
            if ((i = this.spr_u203B_.spr_u203B__u2159_/* $VF was: spr※⅙ */(this, i)) != 1) {
               return this.spr_u2519__u00B6_/* $VF was: spr┙¶ */(i);
            }

            i = 0;
            i1 = this.spr_u00AE_.spr_u2122_;
            j1 = this.spr_u00AE_.spr_u2020_;
            k = this.spr_u203C_;
            l = this.spr_u00AC_;
            k1 = this.spr_uFE3B_;
            l1 = this.spr_uFE3B_ < this.spr_u2018_ ? this.spr_u2018_ - k1 - 1 : this.spr_u2013_ - k1;
            if (this.spr_u2020_ != 0) {
               this.spr_u201D_ = 7;
               break;
            }

            this.spr_u201D_ = 0;
         }

         this.spr_uFE3B_ = k1;
         i = this.spr_u2519__u00B6_/* $VF was: spr┙¶ */(i);
         k1 = this.spr_uFE3B_;
         if (this.spr_uFE3B_ < this.spr_u2018_) {
            int i5 = this.spr_u2018_ - k1 - 1;
         } else {
            int j5 = this.spr_u2013_ - k1;
         }

         if (this.spr_u2018_ != this.spr_uFE3B_) {
            this.spr_u203C_ = k;
            this.spr_u00AC_ = l;
            this.spr_u00AE_.spr_u2020_ = j1;
            this.spr_u00AE_.spr_u2022_ = this.spr_u00AE_.spr_u2022_ + (i1 - this.spr_u00AE_.spr_u2122_);
            this.spr_u00AE_.spr_u2122_ = i1;
            this.spr_uFE3B_ = k1;
            return this.spr_u2519__u00B6_/* $VF was: spr┙¶ */(i);
         }

         this.spr_u201D_ = 8;
         break;
      }

      boolean flag = true;
      this.spr_u203C_ = k;
      this.spr_u00AC_ = l;
      this.spr_u00AE_.spr_u2020_ = j1;
      this.spr_u00AE_.spr_u2022_ = this.spr_u00AE_.spr_u2022_ + (i1 - this.spr_u00AE_.spr_u2122_);
      this.spr_u00AE_.spr_u2122_ = i1;
      this.spr_uFE3B_ = k1;
      return this.spr_u2519__u00B6_/* $VF was: spr┙¶ */(1);
   }
}
