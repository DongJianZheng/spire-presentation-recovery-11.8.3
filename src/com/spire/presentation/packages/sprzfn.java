package com.spire.presentation.packages;

public final class sprzfn {
   @sprtea
   public int spr_u21A0_;
   @sprtea
   public int[] spr_u233B_;
   private static final int spr_u224C_ = 0;
   @sprtea
   public static int[] spr_u232D_;
   @sprtea
   public long spr_u222E_;
   @sprtea
   public int spr_u232C_;
   private static final int spr_u224B_ = 5;
   private static final int spr_uFE34_ = 1;
   private static final int spr_u2042_ = 6;
   private static final int spr_u2030_ = 4;
   @sprtea
   public spracn spr_uFE3C_;
   private static final int spr_u2023_ = 8;
   @sprtea
   public sprlxm spr_u2013_;
   private static int[] spr_uFEFF__u2014_;
   @sprtea
   public int spr_u00AC_;
   @sprtea
   public byte[] spr_uFE3B_;
   @sprtea
   public int[] spr_u203B_;
   @sprtea
   public int[] spr_u00A7_;
   @sprtea
   public int[] spr_u2046_;
   private static final int spr_u2122_ = 7;
   @sprtea
   public int spr_u2021_;
   @sprtea
   public sprjgn spr_u2022_;
   @sprtea
   public Object spr_u00AE_;
   private static final int spr_u00A9_ = 2;
   private static final int spr_u2019_ = 3;
   private static final int spr_u00B6_ = 9;
   @sprtea
   public int spr_u201C_;
   @sprtea
   public int spr_u2018_;
   @sprtea
   public int spr_u2020_;
   @sprtea
   public int spr_u2026_;
   private static final int spr_u203C_ = 1440;
   @sprtea
   public int spr_u201D_;
   @sprtea
   public int spr_u2031_;

   @sprtea
   public int spr_u2519__u00B6_/* $VF was: spr┙¶ */(int i) {
      int k = this.spr_uFE3C_.spr_u2046_;
      int l = this.spr_u201C_;
      int i1;
      int j1;
      if (this.spr_u201C_ <= this.spr_u00AC_) {
         i1 = this.spr_u00AC_;
         j1 = l;
      } else {
         i1 = this.spr_u201D_;
         j1 = l;
      }

      int j;
      if ((j = i1 - j1) > this.spr_uFE3C_.spr_u201C_) {
         j = this.spr_uFE3C_.spr_u201C_;
      }

      if (i == -5) {
         i = 0;
      }

      this.spr_uFE3C_.spr_u201C_ -= j;
      this.spr_uFE3C_.spr_u00AE_ += j;
      if (this.spr_u00AE_ != null) {
         this.spr_uFE3C_.spr_u2022_ = this.spr_u222E_ = sprggn.spr_u222C__u2505_/* $VF was: spr∬┅ */(this.spr_u222E_, this.spr_uFE3B_, l, j);
      }

      System.arraycopy(this.spr_uFE3B_, l, this.spr_uFE3C_.spr_u00B6_, k, j);
      k += j;
      if ((l = l + j) == this.spr_u201D_) {
         byte b0 = 0;
         if (this.spr_u00AC_ == this.spr_u201D_) {
            this.spr_u00AC_ = 0;
         }

         if ((j = this.spr_u00AC_ - b0) > this.spr_uFE3C_.spr_u201C_) {
            j = this.spr_uFE3C_.spr_u201C_;
         }

         if (j != 0 && i == -5) {
            i = 0;
         }

         this.spr_uFE3C_.spr_u201C_ -= j;
         this.spr_uFE3C_.spr_u00AE_ += j;
         if (this.spr_u00AE_ != null) {
            this.spr_uFE3C_.spr_u2022_ = this.spr_u222E_ = sprggn.spr_u222C__u2505_/* $VF was: spr∬┅ */(this.spr_u222E_, this.spr_uFE3B_, b0, j);
         }

         System.arraycopy(this.spr_uFE3B_, b0, this.spr_uFE3C_.spr_u00B6_, k, j);
         k += j;
         l = b0 + j;
      }

      this.spr_uFE3C_.spr_u2046_ = k;
      this.spr_u201C_ = l;
      return i;
   }

   @sprtea
   public sprzfn(spracn spracn, Object object, int i) {
      int[] aint2 = new int[1];
      boolean flag3 = true;
      this.spr_u203B_ = aint2;
      int[] aint1 = new int[1];
      boolean flag1 = true;
      this.spr_u233B_ = aint1;
      this.spr_u2022_ = new sprjgn();
      this.spr_u2013_ = new sprlxm();
      this.spr_uFE3C_ = spracn;
      int[] aint = new int[4320];
      boolean flag2 = true;
      this.spr_u00A7_ = aint;
      byte[] abyte = new byte[i];
      boolean flag = true;
      this.spr_uFE3B_ = abyte;
      this.spr_u201D_ = i;
      this.spr_u00AE_ = object;
      this.spr_u2021_ = 0;
      this.spr_u2122__u2504_/* $VF was: spr™┄ */(null);
   }

   @sprtea
   public int spr_u222D__u2505_/* $VF was: spr∭┅ */() {
      return this.spr_u2021_ == 1 ? 1 : 0;
   }

   static {
      int[] aint = new int[17];
      boolean flag = true;
      aint[0] = 0;
      aint[1] = 1;
      aint[2] = 3;
      aint[3] = 7;
      aint[4] = 15;
      aint[5] = 31;
      aint[6] = 63;
      aint[7] = 127;
      aint[8] = 255;
      aint[9] = 511;
      aint[10] = 1023;
      aint[11] = 2047;
      aint[12] = 4095;
      aint[13] = 8191;
      aint[14] = 16383;
      aint[15] = 32767;
      aint[16] = 65535;
      spr_uFEFF__u2014_ = aint;
      aint = new int[19];
      flag = true;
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
      spr_u232D_ = aint;
   }

   @sprtea
   public void spr_u2588__u2504_/* $VF was: spr█┄ */(byte[] abyte, int i, int j) {
      System.arraycopy(abyte, i, this.spr_uFE3B_, 0, j);
      this.spr_u201C_ = this.spr_u00AC_ = j;
   }

   @sprtea
   public int spr_u258F__u2505_/* $VF was: spr▏┅ */(int i) {
      int i1 = this.spr_uFE3C_.spr_u2018_;
      int j1 = this.spr_uFE3C_.spr_u2020_;
      int k = this.spr_u2031_;
      int l = this.spr_u232C_;
      int k1 = this.spr_u00AC_;
      int l1 = this.spr_u00AC_ < this.spr_u201C_ ? this.spr_u201C_ - k1 - 1 : this.spr_u201D_ - k1;

      label357:
      while (true) {
         sprzfn sprzfnxx = this;

         label350:
         while (true) {
            label344:
            while (true) {
               label342: {
                  switch (sprzfnxx.spr_u2021_) {
                     case 0:
                        int j6 = l;


                        while (j6 < 3) {
                           if (j1 == 0) {
                              this.spr_u2031_ = k;
                              this.spr_u232C_ = l;
                              this.spr_uFE3C_.spr_u2020_ = j1;
                              this.spr_uFE3C_.spr_u2019_ = this.spr_uFE3C_.spr_u2019_ + (i1 - this.spr_uFE3C_.spr_u2018_);
                              this.spr_uFE3C_.spr_u2018_ = i1;
                              this.spr_u00AC_ = k1;
                              return this.spr_u2519__u00B6_/* $VF was: spr┙¶ */(i);
                           }

                           i = 0;
                           j1--;
                           int l7 = this.spr_uFE3C_.spr_u00A9_[i1] & 255;
                           i1++;
                           l7 &= 255;
                           int i9 = l;
                           l += 8;
                           k |= l7 << i9;
                           j6 = l;
                        }

                        int k3 = k & 7;
                        this.spr_u21A0_ = k3 & 1;
                        switch (sprwxm.spr_u322F__u20E0__u2505_/* $VF was: spr㈯⃠┅ */(k3, 1)) {
                           case 0:

                              l -= 3;
                              k = sprwxm.spr_u322F__u20E0__u2505_/* $VF was: spr㈯⃠┅ */(k, 3);
                              k3 = l & 7;
                              k = sprwxm.spr_u322F__u20E0__u2505_/* $VF was: spr㈯⃠┅ */(k, k3);
                              l -= k3;
                              this.spr_u2021_ = 1;
                              continue label357;
                           case 1:
                              int[] aint12 = new int[1];
                              boolean flag2 = true;
                              int[] aint2 = aint12;
                              int[] aint13 = new int[1];
                              flag2 = true;
                              int[] aint4 = aint13;
                              int[][] aint14 = new int[1][];
                              flag2 = true;
                              int[][] aint6 = aint14;
                              int[][] aint15 = new int[1][];
                              flag2 = true;
                              int[][] aint7 = aint15;
                              sprlxm.spr_u250B__u2505_/* $VF was: spr┋┅ */(aint2, aint4, aint6, aint7, this.spr_uFE3C_);
                              this.spr_u2022_.spr_u253E__u2505_/* $VF was: spr┾┅ */(aint2[0], aint4[0], aint6[0], 0, aint7[0], 0);
                              l -= 3;
                              k = sprwxm.spr_u322F__u20E0__u2505_/* $VF was: spr㈯⃠┅ */(k, 3);
                              this.spr_u2021_ = 6;
                              continue label357;
                           case 2:
                              l -= 3;
                              k = sprwxm.spr_u322F__u20E0__u2505_/* $VF was: spr㈯⃠┅ */(k, 3);
                              this.spr_u2021_ = 3;
                              continue label357;
                           case 3:
                              l -= 3;
                              k = sprwxm.spr_u322F__u20E0__u2505_/* $VF was: spr㈯⃠┅ */(k, 3);
                              this.spr_u2021_ = 9;
                              this.spr_uFE3C_.spr_u201D_ = "invalid block type";
                              int b5 = -3;
                              this.spr_u2031_ = k;
                              this.spr_u232C_ = l;
                              this.spr_uFE3C_.spr_u2020_ = j1;
                              this.spr_uFE3C_.spr_u2019_ = this.spr_uFE3C_.spr_u2019_ + (i1 - this.spr_uFE3C_.spr_u2018_);
                              this.spr_uFE3C_.spr_u2018_ = i1;
                              this.spr_u00AC_ = k1;
                              return this.spr_u2519__u00B6_/* $VF was: spr┙¶ */(b5);
                           default:
                              continue label357;
                        }
                     case 1:
                        for (int i6 = l; i6 < 32; i6 = l) {
                           if (j1 == 0) {
                              this.spr_u2031_ = k;
                              this.spr_u232C_ = l;
                              this.spr_uFE3C_.spr_u2020_ = j1;
                              this.spr_uFE3C_.spr_u2019_ = this.spr_uFE3C_.spr_u2019_ + (i1 - this.spr_uFE3C_.spr_u2018_);
                              this.spr_uFE3C_.spr_u2018_ = i1;
                              this.spr_u00AC_ = k1;
                              return this.spr_u2519__u00B6_/* $VF was: spr┙¶ */(i);
                           }

                           i = 0;
                           j1--;
                           int k7 = this.spr_uFE3C_.spr_u00A9_[i1] & 255;
                           i1++;
                           k7 &= 255;
                           int l8 = l;
                           l += 8;
                           k |= k7 << l8;
                        }

                        if ((sprwxm.spr_u322F__u20E0__u2505_/* $VF was: spr㈯⃠┅ */(~k, 16) & 65535) != (k & 65535)) {
                           this.spr_u2021_ = 9;
                           this.spr_uFE3C_.spr_u201D_ = "invalid stored block lengths";
                           int b4 = -3;
                           this.spr_u2031_ = k;
                           this.spr_u232C_ = l;
                           this.spr_uFE3C_.spr_u2020_ = j1;
                           this.spr_uFE3C_.spr_u2019_ = this.spr_uFE3C_.spr_u2019_ + (i1 - this.spr_uFE3C_.spr_u2018_);
                           this.spr_uFE3C_.spr_u2018_ = i1;
                           this.spr_u00AC_ = k1;
                           return this.spr_u2519__u00B6_/* $VF was: spr┙¶ */(b4);
                        }

                        this.spr_u2020_ = k & 65535;
                        l = 0;
                        k = 0;
                        this.spr_u2021_ = this.spr_u2020_ != 0 ? 2 : (this.spr_u21A0_ != 0 ? 7 : 0);
                        sprzfnxx = this;
                        continue;
                     case 2:
                        if (j1 == 0) {
                           this.spr_u2031_ = k;
                           this.spr_u232C_ = l;
                           this.spr_uFE3C_.spr_u2020_ = j1;
                           this.spr_uFE3C_.spr_u2019_ = this.spr_uFE3C_.spr_u2019_ + (i1 - this.spr_uFE3C_.spr_u2018_);
                           this.spr_uFE3C_.spr_u2018_ = i1;
                           this.spr_u00AC_ = k1;
                           return this.spr_u2519__u00B6_/* $VF was: spr┙¶ */(i);
                        }

                        if (l1 == 0) {
                           if (k1 == this.spr_u201D_ && this.spr_u201C_ != 0) {
                              k1 = 0;
                              l1 = 0 < this.spr_u201C_ ? this.spr_u201C_ - k1 - 1 : this.spr_u201D_ - k1;
                           }

                           if (l1 == 0) {
                              this.spr_u00AC_ = k1;
                              i = this.spr_u2519__u00B6_/* $VF was: spr┙¶ */(i);
                              k1 = this.spr_u00AC_;
                              l1 = this.spr_u00AC_ < this.spr_u201C_ ? this.spr_u201C_ - k1 - 1 : this.spr_u201D_ - k1;
                              if (k1 == this.spr_u201D_ && this.spr_u201C_ != 0) {
                                 k1 = 0;
                                 l1 = 0 < this.spr_u201C_ ? this.spr_u201C_ - k1 - 1 : this.spr_u201D_ - k1;
                              }

                              if (l1 == 0) {
                                 this.spr_u2031_ = k;
                                 this.spr_u232C_ = l;
                                 this.spr_uFE3C_.spr_u2020_ = j1;
                                 this.spr_uFE3C_.spr_u2019_ = this.spr_uFE3C_.spr_u2019_ + (i1 - this.spr_uFE3C_.spr_u2018_);
                                 this.spr_uFE3C_.spr_u2018_ = i1;
                                 this.spr_u00AC_ = k1;
                                 return this.spr_u2519__u00B6_/* $VF was: spr┙¶ */(i);
                              }
                           }
                        }

                        i = 0;
                        int j3 = this.spr_u2020_;
                        if (this.spr_u2020_ > j1) {
                           j3 = j1;
                        }

                        if (j3 > l1) {
                           j3 = l1;
                        }

                        System.arraycopy(this.spr_uFE3C_.spr_u00A9_, i1, this.spr_uFE3B_, k1, j3);
                        i1 += j3;
                        j1 -= j3;
                        k1 += j3;
                        l1 -= j3;
                        if ((this.spr_u2020_ -= j3) != 0) {
                           sprzfnxx = this;
                        } else {
                           this.spr_u2021_ = this.spr_u21A0_ != 0 ? 7 : 0;
                           sprzfnxx = this;
                        }
                        continue;
                     case 3:
                        for (int i4 = l; i4 < 14; i4 = l) {
                           if (j1 == 0) {
                              this.spr_u2031_ = k;
                              this.spr_u232C_ = l;
                              this.spr_uFE3C_.spr_u2020_ = j1;
                              this.spr_uFE3C_.spr_u2019_ = this.spr_uFE3C_.spr_u2019_ + (i1 - this.spr_uFE3C_.spr_u2018_);
                              this.spr_uFE3C_.spr_u2018_ = i1;
                              this.spr_u00AC_ = k1;
                              return this.spr_u2519__u00B6_/* $VF was: spr┙¶ */(i);
                           }

                           i = 0;
                           j1--;
                           int j9 = this.spr_uFE3C_.spr_u00A9_[i1] & 255;
                           i1++;
                           j9 &= 255;
                           int k9 = l;
                           l += 8;
                           k |= j9 << k9;
                        }

                        int j;
                        this.spr_u2026_ = j = k & 16383;
                        if ((j & 31) > 29 || (j >> 5 & 31) > 29) {
                           this.spr_u2021_ = 9;
                           this.spr_uFE3C_.spr_u201D_ = "too many length or distance symbols";
                           int b3 = -3;
                           this.spr_u2031_ = k;
                           this.spr_u232C_ = l;
                           this.spr_uFE3C_.spr_u2020_ = j1;
                           this.spr_uFE3C_.spr_u2019_ = this.spr_uFE3C_.spr_u2019_ + (i1 - this.spr_uFE3C_.spr_u2018_);
                           this.spr_uFE3C_.spr_u2018_ = i1;
                           this.spr_u00AC_ = k1;
                           return this.spr_u2519__u00B6_/* $VF was: spr┙¶ */(b3);
                        }

                        j = 258 + (j & 31) + (j >> 5 & 31);
                        int j4;
                        if (this.spr_u2046_ != null && this.spr_u2046_.length >= j) {
                           int i2;
                           for (int k4 = i2 = 0; k4 < j; k4 = i2) {
                              this.spr_u2046_[i2++] = 0;
                           }

                           j4 = k;
                        } else {
                           int[] aint16 = new int[j];
                           boolean flag3 = true;
                           this.spr_u2046_ = aint16;
                           j4 = k;
                        }

                        k = sprwxm.spr_u322F__u20E0__u2505_/* $VF was: spr㈯⃠┅ */(j4, 14);
                        l -= 14;
                        this.spr_u2018_ = 0;
                        this.spr_u2021_ = 4;
                     case 4:
                        for (sprzfn sprzfnx = this; sprzfnx.spr_u2018_ < 4 + sprwxm.spr_u322F__u20E0__u2505_/* $VF was: spr㈯⃠┅ */(this.spr_u2026_, 10); sprzfnx = this) {
                           for (int l4 = l; l4 < 3; l4 = l) {
                              if (j1 == 0) {
                                 this.spr_u2031_ = k;
                                 this.spr_u232C_ = l;
                                 this.spr_uFE3C_.spr_u2020_ = j1;
                                 this.spr_uFE3C_.spr_u2019_ = this.spr_uFE3C_.spr_u2019_ + (i1 - this.spr_uFE3C_.spr_u2018_);
                                 this.spr_uFE3C_.spr_u2018_ = i1;
                                 this.spr_u00AC_ = k1;
                                 return this.spr_u2519__u00B6_/* $VF was: spr┙¶ */(i);
                              }

                              i = 0;
                              j1--;
                              int k6 = this.spr_uFE3C_.spr_u00A9_[i1] & 255;
                              i1++;
                              k6 &= 255;
                              int i8 = l;
                              l += 8;
                              k |= k6 << i8;
                           }

                           this.spr_u2046_[spr_u232D_[this.spr_u2018_++]] = k & 7;
                           l -= 3;
                           k = sprwxm.spr_u322F__u20E0__u2505_/* $VF was: spr㈯⃠┅ */(k, 3);
                        }

                        for (sprzfn sprzfnx = this; sprzfnx.spr_u2018_ < 19; sprzfnx = this) {
                           this.spr_u2046_[spr_u232D_[this.spr_u2018_++]] = 0;
                        }

                        this.spr_u203B_[0] = 7;
                        int l2;
                        if ((l2 = this.spr_u2013_.spr_u2501__u2505_/* $VF was: spr━┅ */(this.spr_u2046_, this.spr_u203B_, this.spr_u233B_, this.spr_u00A7_, this.spr_uFE3C_)) != 0) {
                           i = l2;
                           if (l2 == -3) {
                              this.spr_u2046_ = null;
                              this.spr_u2021_ = 9;
                           }

                           this.spr_u2031_ = k;
                           this.spr_u232C_ = l;
                           this.spr_uFE3C_.spr_u2020_ = j1;
                           this.spr_uFE3C_.spr_u2019_ = this.spr_uFE3C_.spr_u2019_ + (i1 - this.spr_uFE3C_.spr_u2018_);
                           this.spr_uFE3C_.spr_u2018_ = i1;
                           this.spr_u00AC_ = k1;
                           return this.spr_u2519__u00B6_/* $VF was: spr┙¶ */(i);
                        }

                        this.spr_u2018_ = 0;
                        this.spr_u2021_ = 5;
                     case 5:
                        break;
                     case 6:
                        break label342;
                     case 7:
                        break label344;
                     case 8:
                        break label350;
                     case 9:
                        int b1 = -3;
                        this.spr_u2031_ = k;
                        this.spr_u232C_ = l;
                        this.spr_uFE3C_.spr_u2020_ = j1;
                        this.spr_uFE3C_.spr_u2019_ = this.spr_uFE3C_.spr_u2019_ + (i1 - this.spr_uFE3C_.spr_u2018_);
                        this.spr_uFE3C_.spr_u2018_ = i1;
                        this.spr_u00AC_ = k1;
                        return this.spr_u2519__u00B6_/* $VF was: spr┙¶ */(-3);
                     default:
                        int b0 = -2;
                        this.spr_u2031_ = k;
                        this.spr_u232C_ = l;
                        this.spr_uFE3C_.spr_u2020_ = j1;
                        this.spr_uFE3C_.spr_u2019_ = this.spr_uFE3C_.spr_u2019_ + (i1 - this.spr_uFE3C_.spr_u2018_);
                        this.spr_uFE3C_.spr_u2018_ = i1;
                        this.spr_u00AC_ = k1;
                        return this.spr_u2519__u00B6_/* $VF was: spr┙¶ */(-2);
                  }

                  while (true) {
                     int i3 = this.spr_u2026_;
                     if (this.spr_u2018_ >= 258 + (i3 & 31) + (i3 >> 5 & 31)) {
                        this.spr_u233B_[0] = -1;
                        int[] aint8 = new int[1];
                        boolean flag1 = true;
                        aint8[0] = 9;
                        int[] aint1 = aint8;
                        int[] aint9 = new int[1];
                        flag1 = true;
                        aint9[0] = 6;
                        int[] aint3 = aint9;
                        int[] aint10 = new int[1];
                        flag1 = true;
                        int[] aint5 = aint10;
                        int[] aint11 = new int[1];
                        flag1 = true;
                        int[] aint = aint11;
                        i3 = this.spr_u2026_;
                        if ((
                              i3 = this.spr_u2013_
                                 .spr_u2502__u2505_/* $VF was: spr│┅ */(257 + (i3 & 31), 1 + (i3 >> 5 & 31), this.spr_u2046_, aint1, aint3, aint5, aint, this.spr_u00A7_, this.spr_uFE3C_)
                           )
                           != 0) {
                           if (i3 == -3) {
                              this.spr_u2046_ = null;
                              this.spr_u2021_ = 9;
                           }

                           this.spr_u2031_ = k;
                           this.spr_u232C_ = l;
                           this.spr_uFE3C_.spr_u2020_ = j1;
                           this.spr_uFE3C_.spr_u2019_ = this.spr_uFE3C_.spr_u2019_ + (i1 - this.spr_uFE3C_.spr_u2018_);
                           this.spr_uFE3C_.spr_u2018_ = i1;
                           this.spr_u00AC_ = k1;
                           return this.spr_u2519__u00B6_/* $VF was: spr┙¶ */(i3);
                        }

                        this.spr_u2022_.spr_u253E__u2505_/* $VF was: spr┾┅ */(aint1[0], aint3[0], this.spr_u00A7_, aint5[0], this.spr_u00A7_, aint[0]);
                        this.spr_u2021_ = 6;
                        break;
                     }

                     i3 = this.spr_u203B_[0];

                     for (int i5 = l; i5 < i3; i5 = l) {
                        if (j1 == 0) {
                           this.spr_u2031_ = k;
                           this.spr_u232C_ = l;
                           this.spr_uFE3C_.spr_u2020_ = j1;
                           this.spr_uFE3C_.spr_u2019_ = this.spr_uFE3C_.spr_u2019_ + (i1 - this.spr_uFE3C_.spr_u2018_);
                           this.spr_uFE3C_.spr_u2018_ = i1;
                           this.spr_u00AC_ = k1;
                           return this.spr_u2519__u00B6_/* $VF was: spr┙¶ */(i);
                        }

                        i = 0;
                        j1--;
                        int l6 = this.spr_uFE3C_.spr_u00A9_[i1] & 255;
                        i1++;
                        l6 &= 255;
                        int j8 = l;
                        l += 8;
                        k |= l6 << j8;
                     }

                     i3 = this.spr_u00A7_[(this.spr_u233B_[0] + (k & spr_uFEFF__u2014_[i3])) * 3 + 1];
                     int k2;
                     if ((k2 = this.spr_u00A7_[(this.spr_u233B_[0] + (k & spr_uFEFF__u2014_[i3])) * 3 + 2]) < 16) {
                        k = sprwxm.spr_u322F__u20E0__u2505_/* $VF was: spr㈯⃠┅ */(k, i3);
                        l -= i3;
                        this.spr_u2046_[this.spr_u2018_++] = k2;
                     } else {
                        int l3 = k2 == 18 ? 7 : k2 - 14;
                        int j2 = k2 == 18 ? 11 : 3;

                        for (int j5 = l; j5 < i3 + l3; j5 = l) {
                           if (j1 == 0) {
                              this.spr_u2031_ = k;
                              this.spr_u232C_ = l;
                              this.spr_uFE3C_.spr_u2020_ = j1;
                              this.spr_uFE3C_.spr_u2019_ = this.spr_uFE3C_.spr_u2019_ + (i1 - this.spr_uFE3C_.spr_u2018_);
                              this.spr_uFE3C_.spr_u2018_ = i1;
                              this.spr_u00AC_ = k1;
                              return this.spr_u2519__u00B6_/* $VF was: spr┙¶ */(i);
                           }

                           i = 0;
                           j1--;
                           int i7 = this.spr_uFE3C_.spr_u00A9_[i1] & 255;
                           i1++;
                           i7 &= 255;
                           int k8 = l;
                           l += 8;
                           k |= i7 << k8;
                        }

                        k = sprwxm.spr_u322F__u20E0__u2505_/* $VF was: spr㈯⃠┅ */(k, i3);
                        l -= i3;
                        j2 += k & spr_uFEFF__u2014_[l3];
                        k = sprwxm.spr_u322F__u20E0__u2505_/* $VF was: spr㈯⃠┅ */(k, l3);
                        l -= l3;
                        l3 = this.spr_u2018_;
                        i3 = this.spr_u2026_;
                        if (l3 + j2 > 258 + (i3 & 31) + (i3 >> 5 & 31) || k2 == 16 && l3 < 1) {
                           this.spr_u2046_ = null;
                           this.spr_u2021_ = 9;
                           this.spr_uFE3C_.spr_u201D_ = "invalid bit length repeat";
                           int b2 = -3;
                           this.spr_u2031_ = k;
                           this.spr_u232C_ = l;
                           this.spr_uFE3C_.spr_u2020_ = j1;
                           this.spr_uFE3C_.spr_u2019_ = this.spr_uFE3C_.spr_u2019_ + (i1 - this.spr_uFE3C_.spr_u2018_);
                           this.spr_uFE3C_.spr_u2018_ = i1;
                           this.spr_u00AC_ = k1;
                           return this.spr_u2519__u00B6_/* $VF was: spr┙¶ */(b2);
                        }

                        k2 = k2 == 16 ? this.spr_u2046_[l3 - 1] : 0;

                        do {
                           int j7 = l3++;
                           j2--;
                           this.spr_u2046_[j7] = k2;
                        } while (j2 != 0);

                        this.spr_u2018_ = l3;
                     }
                  }
               }

               this.spr_u2031_ = k;
               this.spr_u232C_ = l;
               this.spr_uFE3C_.spr_u2020_ = j1;
               this.spr_uFE3C_.spr_u2019_ = this.spr_uFE3C_.spr_u2019_ + (i1 - this.spr_uFE3C_.spr_u2018_);
               this.spr_uFE3C_.spr_u2018_ = i1;
               this.spr_u00AC_ = k1;
               if ((i = this.spr_u2022_.spr_u25A5__u2504_/* $VF was: spr▥┄ */(this, i)) != 1) {
                  return this.spr_u2519__u00B6_/* $VF was: spr┙¶ */(i);
               }

               i = 0;
               i1 = this.spr_uFE3C_.spr_u2018_;
               j1 = this.spr_uFE3C_.spr_u2020_;
               k = this.spr_u2031_;
               l = this.spr_u232C_;
               k1 = this.spr_u00AC_;
               l1 = this.spr_u00AC_ < this.spr_u201C_ ? this.spr_u201C_ - k1 - 1 : this.spr_u201D_ - k1;
               if (this.spr_u21A0_ != 0) {
                  this.spr_u2021_ = 7;
                  break;
               }

               sprzfnxx = this;
               this.spr_u2021_ = 0;
            }

            this.spr_u00AC_ = k1;
            i = this.spr_u2519__u00B6_/* $VF was: spr┙¶ */(i);
            k1 = this.spr_u00AC_;
            if (this.spr_u00AC_ < this.spr_u201C_) {
               int k5 = this.spr_u201C_ - k1 - 1;
            } else {
               int l5 = this.spr_u201D_ - k1;
            }

            if (this.spr_u201C_ != this.spr_u00AC_) {
               this.spr_u2031_ = k;
               this.spr_u232C_ = l;
               this.spr_uFE3C_.spr_u2020_ = j1;
               this.spr_uFE3C_.spr_u2019_ = this.spr_uFE3C_.spr_u2019_ + (i1 - this.spr_uFE3C_.spr_u2018_);
               this.spr_uFE3C_.spr_u2018_ = i1;
               this.spr_u00AC_ = k1;
               return this.spr_u2519__u00B6_/* $VF was: spr┙¶ */(i);
            }

            this.spr_u2021_ = 8;
            break;
         }

         boolean flag = true;
         this.spr_u2031_ = k;
         this.spr_u232C_ = l;
         this.spr_uFE3C_.spr_u2020_ = j1;
         this.spr_uFE3C_.spr_u2019_ = this.spr_uFE3C_.spr_u2019_ + (i1 - this.spr_uFE3C_.spr_u2018_);
         this.spr_uFE3C_.spr_u2018_ = i1;
         this.spr_u00AC_ = k1;
         return this.spr_u2519__u00B6_/* $VF was: spr┙¶ */(1);
      }
   }

   @sprtea
   public void spr_u2122__u2504_/* $VF was: spr™┄ */(long[] along) {
      if (along != null) {
         along[0] = this.spr_u222E_;
      }

      this.spr_u2021_ = 0;
      this.spr_u232C_ = 0;
      this.spr_u2031_ = 0;
      this.spr_u201C_ = this.spr_u00AC_ = 0;
      if (this.spr_u00AE_ != null) {
         this.spr_uFE3C_.spr_u2022_ = this.spr_u222E_ = sprggn.spr_u222C__u2505_/* $VF was: spr∬┅ */(0L, null, 0, 0);
      }
   }

   @sprtea
   public void spr_u25CF__u2505_/* $VF was: spr●┅ */() {
      this.spr_u2122__u2504_/* $VF was: spr™┄ */(null);
      this.spr_uFE3B_ = null;
      this.spr_u00A7_ = null;
   }
}
