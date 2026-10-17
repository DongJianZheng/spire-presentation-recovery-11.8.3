package com.spire.presentation.packages;

public final class sprjgn {
   @sprtea
   public int spr_u2042_;
   @sprtea
   public int spr_u2030_;
   @sprtea
   public byte spr_uFE3C_;
   private static final int spr_u2023_ = 3;
   @sprtea
   public int spr_u2013_;
   @sprtea
   public int spr_uFEFF__u2014_;
   @sprtea
   public int[] spr_u00AC_;
   @sprtea
   public int spr_uFE3B_;
   @sprtea
   public int spr_u203B_;
   private static final int spr_u00A7_ = 5;
   @sprtea
   public int spr_u2046_ = 0;
   @sprtea
   public int[] spr_u2122_;
   private static final int spr_u2021_ = 8;
   private static final int spr_u2022_ = 0;
   private static int[] spr_u00AE_;
   private static final int spr_u00A9_ = 1;
   private static final int spr_u2019_ = 7;
   private static final int spr_u00B6_ = 4;
   @sprtea
   public int[] spr_u201C_;
   private static final int spr_u2018_ = 6;
   private static final int spr_u2020_ = 2;
   private static final int spr_u2026_ = 9;
   @sprtea
   public byte spr_u203C_;
   @sprtea
   public int spr_u201D_;
   @sprtea
   public int spr_u2031_;

   @sprtea
   public int spr_u25A5__u2504_/* $VF was: spr▥┄ */(sprzfn sprzfn, int i) {
      int i1 = 0;
      int j1 = 0;
      int k1 = 0;
      spracn spracn = sprzfn.spr_uFE3C_;
      k1 = sprzfn.spr_uFE3C_.spr_u2018_;
      int l1 = sprzfn.spr_uFE3C_.spr_u2020_;
      i1 = sprzfn.spr_u2031_;
      j1 = sprzfn.spr_u232C_;
      int i2 = sprzfn.spr_u00AC_;
      int j2 = sprzfn.spr_u00AC_ < sprzfn.spr_u201C_ ? sprzfn.spr_u201C_ - i2 - 1 : sprzfn.spr_u201D_ - i2;
      sprjgn sprjgn = this;

      while (true) {
         switch (sprjgn.spr_u2031_) {
            case 0:

               if (j2 >= 258 && l1 >= 10) {
                  sprzfn.spr_u2031_ = i1;
                  sprzfn.spr_u232C_ = j1;
                  spracn.spr_u2020_ = l1;
                  spracn.spr_u2019_ = spracn.spr_u2019_ + (k1 - spracn.spr_u2018_);
                  spracn.spr_u2018_ = k1;
                  sprzfn.spr_u00AC_ = i2;
                  i = this.spr_u233C__u2505_/* $VF was: spr⌼┅ */(this.spr_u203C_ & 255, this.spr_uFE3C_ & 255, this.spr_u2122_, this.spr_u201D_, this.spr_u201C_, this.spr_u2013_, sprzfn, spracn);
                  k1 = spracn.spr_u2018_;
                  l1 = spracn.spr_u2020_;
                  i1 = sprzfn.spr_u2031_;
                  j1 = sprzfn.spr_u232C_;
                  i2 = sprzfn.spr_u00AC_;
                  j2 = sprzfn.spr_u00AC_ < sprzfn.spr_u201C_ ? sprzfn.spr_u201C_ - i2 - 1 : sprzfn.spr_u201D_ - i2;
                  if (i != 0) {
                     this.spr_u2031_ = i == 1 ? 7 : 9;
                     sprjgn = this;
                     break;
                  }
               }

               this.spr_uFE3B_ = this.spr_u203C_ & 255;
               this.spr_u00AC_ = this.spr_u2122_;
               this.spr_u2046_ = this.spr_u201D_;
               this.spr_u2031_ = 1;
            case 1:
               int j3 = this.spr_uFE3B_;

               for (int k5 = j1; k5 < j3; k5 = j1) {
                  if (l1 == 0) {
                     sprzfn.spr_u2031_ = i1;
                     sprzfn.spr_u232C_ = j1;
                     spracn.spr_u2020_ = l1;
                     spracn.spr_u2019_ = spracn.spr_u2019_ + (k1 - spracn.spr_u2018_);
                     spracn.spr_u2018_ = k1;
                     sprzfn.spr_u00AC_ = i2;
                     return sprzfn.spr_u2519__u00B6_/* $VF was: spr┙¶ */(i);
                  }

                  i = 0;
                  l1--;
                  int k6 = spracn.spr_u00A9_[k1] & 255;
                  k1++;
                  k6 &= 255;
                  int k7 = j1;
                  j1 += 8;
                  i1 |= k6 << k7;
               }

               int k3 = (this.spr_u2046_ + (i1 & spr_u00AE_[j3])) * 3;
               i1 = sprwxm.spr_u322F__u20E0__u2505_/* $VF was: spr㈯⃠┅ */(i1, this.spr_u00AC_[k3 + 1]);
               j1 -= this.spr_u00AC_[k3 + 1];
               int l3;
               if ((l3 = this.spr_u00AC_[k3]) == 0) {
                  sprjgn = this;
                  this.spr_u2042_ = this.spr_u00AC_[k3 + 2];
                  this.spr_u2031_ = 6;
               } else if ((l3 & 16) != 0) {
                  sprjgn = this;
                  this.spr_u2030_ = l3 & 15;
                  this.spr_u203B_ = this.spr_u00AC_[k3 + 2];
                  this.spr_u2031_ = 2;
               } else if ((l3 & 64) == 0) {
                  sprjgn = this;
                  this.spr_uFE3B_ = l3;
                  this.spr_u2046_ = k3 / 3 + this.spr_u00AC_[k3 + 2];
               } else {
                  if ((l3 & 32) == 0) {
                     this.spr_u2031_ = 9;
                     spracn.spr_u201D_ = "invalid literal/length code";
                     int b3 = -3;
                     sprzfn.spr_u2031_ = i1;
                     sprzfn.spr_u232C_ = j1;
                     spracn.spr_u2020_ = l1;
                     spracn.spr_u2019_ = spracn.spr_u2019_ + (k1 - spracn.spr_u2018_);
                     spracn.spr_u2018_ = k1;
                     sprzfn.spr_u00AC_ = i2;
                     return sprzfn.spr_u2519__u00B6_/* $VF was: spr┙¶ */(b3);
                  }

                  sprjgn = this;
                  this.spr_u2031_ = 7;
               }
               break;
            case 2:
               int l2 = this.spr_u2030_;

               for (int i5 = j1; i5 < l2; i5 = j1) {
                  if (l1 == 0) {
                     sprzfn.spr_u2031_ = i1;
                     sprzfn.spr_u232C_ = j1;
                     spracn.spr_u2020_ = l1;
                     spracn.spr_u2019_ = spracn.spr_u2019_ + (k1 - spracn.spr_u2018_);
                     spracn.spr_u2018_ = k1;
                     sprzfn.spr_u00AC_ = i2;
                     return sprzfn.spr_u2519__u00B6_/* $VF was: spr┙¶ */(i);
                  }

                  i = 0;
                  l1--;
                  int i6 = spracn.spr_u00A9_[k1] & 255;
                  k1++;
                  i6 &= 255;
                  int i7 = j1;
                  j1 += 8;
                  i1 |= i6 << i7;
               }

               this.spr_u203B_ = this.spr_u203B_ + (i1 & spr_u00AE_[l2]);
               i1 >>= l2;
               j1 -= l2;
               this.spr_uFE3B_ = this.spr_uFE3C_ & 255;
               this.spr_u00AC_ = this.spr_u201C_;
               this.spr_u2046_ = this.spr_u2013_;
               this.spr_u2031_ = 3;
            case 3:
               int i3 = this.spr_uFE3B_;

               for (int j5 = j1; j5 < i3; j5 = j1) {
                  if (l1 == 0) {
                     sprzfn.spr_u2031_ = i1;
                     sprzfn.spr_u232C_ = j1;
                     spracn.spr_u2020_ = l1;
                     spracn.spr_u2019_ = spracn.spr_u2019_ + (k1 - spracn.spr_u2018_);
                     spracn.spr_u2018_ = k1;
                     sprzfn.spr_u00AC_ = i2;
                     return sprzfn.spr_u2519__u00B6_/* $VF was: spr┙¶ */(i);
                  }

                  i = 0;
                  l1--;
                  int j6 = spracn.spr_u00A9_[k1] & 255;
                  k1++;
                  j6 &= 255;
                  int j7 = j1;
                  j1 += 8;
                  i1 |= j6 << j7;
               }

               int k = (this.spr_u2046_ + (i1 & spr_u00AE_[i3])) * 3;
               i1 >>= this.spr_u00AC_[k + 1];
               j1 -= this.spr_u00AC_[k + 1];
               int l;
               if (((l = this.spr_u00AC_[k]) & 16) != 0) {
                  sprjgn = this;
                  this.spr_u2030_ = l & 15;
                  this.spr_uFEFF__u2014_ = this.spr_u00AC_[k + 2];
                  this.spr_u2031_ = 4;
               } else {
                  if ((l & 64) != 0) {
                     this.spr_u2031_ = 9;
                     spracn.spr_u201D_ = "invalid distance code";
                     int b2 = -3;
                     sprzfn.spr_u2031_ = i1;
                     sprzfn.spr_u232C_ = j1;
                     spracn.spr_u2020_ = l1;
                     spracn.spr_u2019_ = spracn.spr_u2019_ + (k1 - spracn.spr_u2018_);
                     spracn.spr_u2018_ = k1;
                     sprzfn.spr_u00AC_ = i2;
                     return sprzfn.spr_u2519__u00B6_/* $VF was: spr┙¶ */(b2);
                  }

                  sprjgn = this;
                  this.spr_uFE3B_ = l;
                  this.spr_u2046_ = k / 3 + this.spr_u00AC_[k + 2];
               }
               break;
            case 4:
               int j = this.spr_u2030_;

               for (int k4 = j1; k4 < j; k4 = j1) {
                  if (l1 == 0) {
                     sprzfn.spr_u2031_ = i1;
                     sprzfn.spr_u232C_ = j1;
                     spracn.spr_u2020_ = l1;
                     spracn.spr_u2019_ = spracn.spr_u2019_ + (k1 - spracn.spr_u2018_);
                     spracn.spr_u2018_ = k1;
                     sprzfn.spr_u00AC_ = i2;
                     return sprzfn.spr_u2519__u00B6_/* $VF was: spr┙¶ */(i);
                  }

                  i = 0;
                  l1--;
                  int l7 = spracn.spr_u00A9_[k1] & 255;
                  k1++;
                  l7 &= 255;
                  int l6 = j1;
                  j1 += 8;
                  i1 |= l7 << l6;
               }

               this.spr_uFEFF__u2014_ = this.spr_uFEFF__u2014_ + (i1 & spr_u00AE_[j]);
               i1 >>= j;
               j1 -= j;
               this.spr_u2031_ = 5;
            case 5:
               int k2;
               int l4 = k2 = i2 - this.spr_uFEFF__u2014_;

               while (l4 < 0) {
                  l4 = k2 += sprzfn.spr_u201D_;
               }

               for (sprjgn sprjgnx = this; sprjgnx.spr_u203B_ != 0; this.spr_u203B_--) {
                  if (j2 == 0) {
                     if (i2 == sprzfn.spr_u201D_ && sprzfn.spr_u201C_ != 0) {
                        i2 = 0;
                        j2 = 0 < sprzfn.spr_u201C_ ? sprzfn.spr_u201C_ - i2 - 1 : sprzfn.spr_u201D_ - i2;
                     }

                     if (j2 == 0) {
                        sprzfn.spr_u00AC_ = i2;
                        i = sprzfn.spr_u2519__u00B6_/* $VF was: spr┙¶ */(i);
                        i2 = sprzfn.spr_u00AC_;
                        j2 = sprzfn.spr_u00AC_ < sprzfn.spr_u201C_ ? sprzfn.spr_u201C_ - i2 - 1 : sprzfn.spr_u201D_ - i2;
                        if (i2 == sprzfn.spr_u201D_ && sprzfn.spr_u201C_ != 0) {
                           i2 = 0;
                           j2 = 0 < sprzfn.spr_u201C_ ? sprzfn.spr_u201C_ - i2 - 1 : sprzfn.spr_u201D_ - i2;
                        }

                        if (j2 == 0) {
                           sprzfn.spr_u2031_ = i1;
                           sprzfn.spr_u232C_ = j1;
                           spracn.spr_u2020_ = l1;
                           spracn.spr_u2019_ = spracn.spr_u2019_ + (k1 - spracn.spr_u2018_);
                           spracn.spr_u2018_ = k1;
                           sprzfn.spr_u00AC_ = i2;
                           return sprzfn.spr_u2519__u00B6_/* $VF was: spr┙¶ */(i);
                        }
                     }
                  }

                  int l5 = i2++;
                  byte b4 = sprzfn.spr_uFE3B_[k2];
                  k2++;
                  j2--;
                  sprzfn.spr_uFE3B_[l5] = b4;
                  if (k2 == sprzfn.spr_u201D_) {
                     k2 = 0;
                  }

                  sprjgnx = this;
               }

               sprjgn = this;
               this.spr_u2031_ = 0;
               break;
            case 6:
               if (j2 == 0) {
                  if (i2 == sprzfn.spr_u201D_ && sprzfn.spr_u201C_ != 0) {
                     i2 = 0;
                     j2 = 0 < sprzfn.spr_u201C_ ? sprzfn.spr_u201C_ - i2 - 1 : sprzfn.spr_u201D_ - i2;
                  }

                  if (j2 == 0) {
                     sprzfn.spr_u00AC_ = i2;
                     i = sprzfn.spr_u2519__u00B6_/* $VF was: spr┙¶ */(i);
                     i2 = sprzfn.spr_u00AC_;
                     j2 = sprzfn.spr_u00AC_ < sprzfn.spr_u201C_ ? sprzfn.spr_u201C_ - i2 - 1 : sprzfn.spr_u201D_ - i2;
                     if (i2 == sprzfn.spr_u201D_ && sprzfn.spr_u201C_ != 0) {
                        i2 = 0;
                        j2 = 0 < sprzfn.spr_u201C_ ? sprzfn.spr_u201C_ - i2 - 1 : sprzfn.spr_u201D_ - i2;
                     }

                     if (j2 == 0) {
                        sprzfn.spr_u2031_ = i1;
                        sprzfn.spr_u232C_ = j1;
                        spracn.spr_u2020_ = l1;
                        spracn.spr_u2019_ = spracn.spr_u2019_ + (k1 - spracn.spr_u2018_);
                        spracn.spr_u2018_ = k1;
                        sprzfn.spr_u00AC_ = i2;
                        return sprzfn.spr_u2519__u00B6_/* $VF was: spr┙¶ */(i);
                     }
                  }
               }

               i = 0;
               int i8 = i2;
               sprjgn = this;
               i2++;
               byte b5 = (byte)this.spr_u2042_;
               j2--;
               sprzfn.spr_uFE3B_[i8] = b5;
               this.spr_u2031_ = 0;
               break;
            case 7:
               if (j1 > 7) {
                  l1++;
                  k1--;
                  j1 -= 8;
               }

               sprzfn.spr_u00AC_ = i2;
               i = sprzfn.spr_u2519__u00B6_/* $VF was: spr┙¶ */(i);
               i2 = sprzfn.spr_u00AC_;
               if (sprzfn.spr_u00AC_ < sprzfn.spr_u201C_) {
                  int i4 = sprzfn.spr_u201C_ - i2 - 1;
               } else {
                  int j4 = sprzfn.spr_u201D_ - i2;
               }

               if (sprzfn.spr_u201C_ != sprzfn.spr_u00AC_) {
                  sprzfn.spr_u2031_ = i1;
                  sprzfn.spr_u232C_ = j1;
                  spracn.spr_u2020_ = l1;
                  spracn.spr_u2019_ = spracn.spr_u2019_ + (k1 - spracn.spr_u2018_);
                  spracn.spr_u2018_ = k1;
                  sprzfn.spr_u00AC_ = i2;
                  return sprzfn.spr_u2519__u00B6_/* $VF was: spr┙¶ */(i);
               }

               this.spr_u2031_ = 8;
            case 8:
               boolean flag = true;
               sprzfn.spr_u2031_ = i1;
               sprzfn.spr_u232C_ = j1;
               spracn.spr_u2020_ = l1;
               spracn.spr_u2019_ = spracn.spr_u2019_ + (k1 - spracn.spr_u2018_);
               spracn.spr_u2018_ = k1;
               sprzfn.spr_u00AC_ = i2;
               return sprzfn.spr_u2519__u00B6_/* $VF was: spr┙¶ */(1);
            case 9:
               int b1 = -3;
               sprzfn.spr_u2031_ = i1;
               sprzfn.spr_u232C_ = j1;
               spracn.spr_u2020_ = l1;
               spracn.spr_u2019_ = spracn.spr_u2019_ + (k1 - spracn.spr_u2018_);
               spracn.spr_u2018_ = k1;
               sprzfn.spr_u00AC_ = i2;
               return sprzfn.spr_u2519__u00B6_/* $VF was: spr┙¶ */(-3);
            default:
               int b0 = -2;
               sprzfn.spr_u2031_ = i1;
               sprzfn.spr_u232C_ = j1;
               spracn.spr_u2020_ = l1;
               spracn.spr_u2019_ = spracn.spr_u2019_ + (k1 - spracn.spr_u2018_);
               spracn.spr_u2018_ = k1;
               sprzfn.spr_u00AC_ = i2;
               return sprzfn.spr_u2519__u00B6_/* $VF was: spr┙¶ */(-2);
         }
      }
   }

   @sprtea
   public int spr_u233C__u2505_/* $VF was: spr⌼┅ */(int i, int j, int[] aint, int k, int[] aint1, int l, sprzfn sprzfn, spracn spracn) {
      int j2 = spracn.spr_u2018_;
      int k2 = spracn.spr_u2020_;
      int l1 = sprzfn.spr_u2031_;
      int i2 = sprzfn.spr_u232C_;
      int l2 = sprzfn.spr_u00AC_;
      int i3 = sprzfn.spr_u00AC_ < sprzfn.spr_u201C_ ? sprzfn.spr_u201C_ - l2 - 1 : sprzfn.spr_u201D_ - l2;
      int j3 = spr_u00AE_[i];
      int k3 = spr_u00AE_[j];

      int i6;
      label153:
      do {
         for (int j9 = i2; j9 < 20; j9 = i2) {
            k2--;
            int k9 = spracn.spr_u00A9_[j2] & 255;
            j2++;
            k9 &= 255;
            int l9 = i2;
            i2 += 8;
            l1 |= k9 << l9;
         }

         int i1 = l1 & j3;
         int[] aint2 = aint;
         int j1 = k;
         int k4 = (k + i1) * 3;
         int k1;
         if ((k1 = aint2[k4]) == 0) {
            l1 >>= aint2[k4 + 1];
            i2 -= aint2[k4 + 1];
            int j8 = l2++;
            byte b4 = (byte)aint2[k4 + 2];
            i3--;
            sprzfn.spr_uFE3B_[j8] = b4;
            i6 = i3;
         } else {
            do {
               l1 >>= aint2[k4 + 1];
               i2 -= aint2[k4 + 1];
               if ((k1 & 16) != 0) {
                  k1 &= 15;
                  int k5 = aint2[k4 + 2] + (l1 & spr_u00AE_[k1]);
                  l1 >>= k1;

                  for (int j6 = i2 = i2 - k1; j6 < 15; j6 = i2) {
                     k2--;
                     int i7 = spracn.spr_u00A9_[j2] & 255;
                     j2++;
                     i7 &= 255;
                     int k8 = i2;
                     i2 += 8;
                     l1 |= i7 << k8;
                  }

                  i1 = l1 & k3;
                  aint2 = aint1;
                  j1 = l;
                  k4 = (l + i1) * 3;
                  k1 = aint2[k4];
                  i6 = l1;

                  while (true) {
                     l1 = i6 >> aint2[k4 + 1];
                     i2 -= aint2[k4 + 1];
                     if ((k1 & 16) != 0) {
                        k1 &= 15;

                        for (int k6 = i2; k6 < k1; k6 = i2) {
                           k2--;
                           int j7 = spracn.spr_u00A9_[j2] & 255;
                           j2++;
                           j7 &= 255;
                           int l8 = i2;
                           i2 += 8;
                           l1 |= j7 << l8;
                        }

                        int i4 = aint2[k4 + 2] + (l1 & spr_u00AE_[k1]);
                        l1 >>= k1;
                        i2 -= k1;
                        i3 -= k5;
                        int j4;
                        if (l2 >= i4) {
                           j4 = l2 - i4;
                           if (l2 - j4 > 0 && 2 > l2 - j4) {
                              int i9 = l2++;
                              byte b5 = sprzfn.spr_uFE3B_[j4];
                              j4++;
                              sprzfn.spr_uFE3B_[i9] = b5;
                              int k7 = l2++;
                              byte b1 = sprzfn.spr_uFE3B_[j4];
                              j4++;
                              k5 -= 2;
                              sprzfn.spr_uFE3B_[k7] = b1;
                              i6 = l2;
                           } else {
                              int i10 = l2;
                              l2 += 2;
                              k5 -= 2;
                              System.arraycopy(sprzfn.spr_uFE3B_, j4, sprzfn.spr_uFE3B_, i10, 2);
                              j4 += 2;
                              i6 = l2;
                           }
                        } else {
                           j4 = l2 - i4;

                           while ((j4 += sprzfn.spr_u201D_) < 0) {
                           }

                           k1 = sprzfn.spr_u201D_ - j4;
                           if (k5 > k1) {
                              k5 -= k1;
                              if (l2 - j4 > 0 && k1 > l2 - j4) {
                                 do {
                                    int l7 = l2++;
                                    byte b2 = sprzfn.spr_uFE3B_[j4];
                                    j4++;
                                    k1--;
                                    sprzfn.spr_uFE3B_[l7] = b2;
                                 } while (k1 != 0);
                              } else {
                                 System.arraycopy(sprzfn.spr_uFE3B_, j4, sprzfn.spr_uFE3B_, l2, k1);
                                 l2 += k1;
                                 j4 += k1;
                                 boolean flag = false;
                              }

                              j4 = 0;
                           }

                           i6 = l2;
                        }

                        if (i6 - j4 > 0 && k5 > l2 - j4) {
                           do {
                              int i8 = l2++;
                              byte b3 = sprzfn.spr_uFE3B_[j4];
                              j4++;
                              k5--;
                              sprzfn.spr_uFE3B_[i8] = b3;
                           } while (k5 != 0);

                           i6 = i3;
                        } else {
                           System.arraycopy(sprzfn.spr_uFE3B_, j4, sprzfn.spr_uFE3B_, l2, k5);
                           l2 += k5;
                           j4 += k5;
                           boolean flag1 = false;
                           i6 = i3;
                        }
                        continue label153;
                     }

                     if ((k1 & 64) != 0) {
                        spracn.spr_u201D_ = "invalid distance code";
                        k5 = spracn.spr_u2020_ - k2;
                        k5 = i2 >> 3 < k5 ? i2 >> 3 : k5;
                        k2 += k5;
                        j2 -= k5;
                        i2 -= k5 << 3;
                        sprzfn.spr_u2031_ = l1;
                        sprzfn.spr_u232C_ = i2;
                        spracn.spr_u2020_ = k2;
                        spracn.spr_u2019_ = spracn.spr_u2019_ + (j2 - spracn.spr_u2018_);
                        spracn.spr_u2018_ = j2;
                        sprzfn.spr_u00AC_ = l2;
                        return -3;
                     }

                     int i5;
                     i1 = (i5 = i1 + aint2[k4 + 2]) + (l1 & spr_u00AE_[k1]);
                     k4 = (j1 + i1) * 3;
                     k1 = aint2[k4];
                     i6 = l1;
                  }
               }

               if ((k1 & 64) != 0) {
                  if ((k1 & 32) != 0) {
                     int j5 = spracn.spr_u2020_ - k2;
                     j5 = i2 >> 3 < j5 ? i2 >> 3 : j5;
                     k2 += j5;
                     j2 -= j5;
                     i2 -= j5 << 3;
                     sprzfn.spr_u2031_ = l1;
                     sprzfn.spr_u232C_ = i2;
                     spracn.spr_u2020_ = k2;
                     spracn.spr_u2019_ = spracn.spr_u2019_ + (j2 - spracn.spr_u2018_);
                     spracn.spr_u2018_ = j2;
                     sprzfn.spr_u00AC_ = l2;
                     return 1;
                  }

                  spracn.spr_u201D_ = "invalid literal/length code";
                  int l3 = spracn.spr_u2020_ - k2;
                  l3 = i2 >> 3 < l3 ? i2 >> 3 : l3;
                  k2 += l3;
                  j2 -= l3;
                  i2 -= l3 << 3;
                  sprzfn.spr_u2031_ = l1;
                  sprzfn.spr_u232C_ = i2;
                  spracn.spr_u2020_ = k2;
                  spracn.spr_u2019_ = spracn.spr_u2019_ + (j2 - spracn.spr_u2018_);
                  spracn.spr_u2018_ = j2;
                  sprzfn.spr_u00AC_ = l2;
                  return -3;
               }

               int l4;
               i1 = (l4 = i1 + aint2[k4 + 2]) + (l1 & spr_u00AE_[k1]);
               k4 = (j1 + i1) * 3;
            } while ((k1 = aint2[k4]) != 0);

            l1 >>= aint2[k4 + 1];
            i2 -= aint2[k4 + 1];
            int l6 = l2++;
            byte b0 = (byte)aint2[k4 + 2];
            i3--;
            sprzfn.spr_uFE3B_[l6] = b0;
            i6 = i3;
         }
      } while (i6 >= 258 && k2 >= 10);

      int l5 = spracn.spr_u2020_ - k2;
      l5 = i2 >> 3 < l5 ? i2 >> 3 : l5;
      k2 += l5;
      j2 -= l5;
      i2 -= l5 << 3;
      sprzfn.spr_u2031_ = l1;
      sprzfn.spr_u232C_ = i2;
      spracn.spr_u2020_ = k2;
      spracn.spr_u2019_ = spracn.spr_u2019_ + (j2 - spracn.spr_u2018_);
      spracn.spr_u2018_ = j2;
      sprzfn.spr_u00AC_ = l2;
      return 0;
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
      spr_u00AE_ = aint;
   }

   @sprtea
   public void spr_u253E__u2505_/* $VF was: spr┾┅ */(int i, int j, int[] aint, int k, int[] aint1, int l) {
      this.spr_u2031_ = 0;
      this.spr_u203C_ = (byte)i;
      this.spr_uFE3C_ = (byte)j;
      this.spr_u2122_ = aint;
      this.spr_u201D_ = k;
      this.spr_u201C_ = aint1;
      this.spr_u2013_ = l;
      this.spr_u00AC_ = null;
   }
}
