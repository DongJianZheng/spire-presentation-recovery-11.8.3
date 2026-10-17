package com.spire.presentation.packages;

public final class sprlyca {
   private static final int spr_u2030_ = 3;
   public int spr_uFE3C_;
   public int spr_u2023_;
   public int spr_u2013_;
   public byte spr_uFEFF__u2014_;
   private static final int spr_u00AC_ = 6;
   public int spr_uFE3B_;
   private static final int spr_u203B_ = 4;
   public int spr_u00A7_;
   private static final int spr_u2046_ = 9;
   public int spr_u2122_ = 0;
   public int spr_u2021_;
   public int spr_u2022_;
   private static final int spr_u00AE_ = 0;
   private static final int spr_u00A9_ = 1;
   private static final int spr_u2019_ = 8;
   public int spr_u00B6_;
   public int[] spr_u201C_;
   private static final int spr_u2018_ = 2;
   private static final int spr_u2020_ = 7;
   public int[] spr_u2026_;
   public byte spr_u203C_;
   private static final int spr_u201D_ = 5;
   public int[] spr_u2031_;

   public void spr_u253E__u2505_/* $VF was: spr┾┅ */(int i, int j, int[] aint, int k, int[] aint1, int l) {
      this.spr_u2013_ = 0;
      this.spr_uFEFF__u2014_ = (byte)i;
      this.spr_u203C_ = (byte)j;
      this.spr_u2031_ = aint;
      this.spr_u2022_ = k;
      this.spr_u2026_ = aint1;
      this.spr_u00A7_ = l;
      this.spr_u201C_ = null;
   }

   public int spr_uFE3C__u2159_/* $VF was: spr︼⅙ */(int i, int j, int[] aint, int k, int[] aint1, int l, sprjeda sprjeda, sprzqca sprzqca) {
      int j2 = sprzqca.spr_u2122_;
      int k2 = sprzqca.spr_u2020_;
      int l1 = sprjeda.spr_u203C_;
      int i2 = sprjeda.spr_u00AC_;
      int l2 = sprjeda.spr_uFE3B_;
      int i3 = sprjeda.spr_uFE3B_ < sprjeda.spr_u2018_ ? sprjeda.spr_u2018_ - l2 - 1 : sprjeda.spr_u2013_ - l2;
      int j3 = sprtyca.spr_u2031_[i];
      int k3 = sprtyca.spr_u2031_[j];

      int i6;
      label153:
      do {
         for (int j9 = i2; j9 < 20; j9 = i2) {
            k2--;
            int k9 = sprzqca.spr_u203C_[j2] & 255;
            j2++;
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
            sprjeda.spr_u2019_[j8] = b4;
            i6 = i3;
         } else {
            do {
               l1 >>= aint2[k4 + 1];
               i2 -= aint2[k4 + 1];
               if ((k1 & 16) != 0) {
                  k1 &= 15;
                  int k5 = aint2[k4 + 2] + (l1 & sprtyca.spr_u2031_[k1]);
                  l1 >>= k1;

                  for (int j6 = i2 = i2 - k1; j6 < 15; j6 = i2) {
                     k2--;
                     int i7 = sprzqca.spr_u203C_[j2] & 255;
                     j2++;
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
                           int j7 = sprzqca.spr_u203C_[j2] & 255;
                           j2++;
                           int l8 = i2;
                           i2 += 8;
                           l1 |= j7 << l8;
                        }

                        int i4 = aint2[k4 + 2] + (l1 & sprtyca.spr_u2031_[k1]);
                        l1 >>= k1;
                        i2 -= k1;
                        i3 -= k5;
                        int j4;
                        if (l2 >= i4) {
                           j4 = l2 - i4;
                           if (l2 - j4 > 0 && 2 > l2 - j4) {
                              int i9 = l2++;
                              byte b5 = sprjeda.spr_u2019_[j4];
                              j4++;
                              sprjeda.spr_u2019_[i9] = b5;
                              int k7 = l2++;
                              byte b1 = sprjeda.spr_u2019_[j4];
                              j4++;
                              k5 -= 2;
                              sprjeda.spr_u2019_[k7] = b1;
                              i6 = l2;
                           } else {
                              int i10 = l2;
                              l2 += 2;
                              k5 -= 2;
                              System.arraycopy(sprjeda.spr_u2019_, j4, sprjeda.spr_u2019_, i10, 2);
                              j4 += 2;
                              i6 = l2;
                           }
                        } else {
                           j4 = l2 - i4;

                           while ((j4 += sprjeda.spr_u2013_) < 0) {
                           }

                           k1 = sprjeda.spr_u2013_ - j4;
                           if (k5 > k1) {
                              k5 -= k1;
                              if (l2 - j4 > 0 && k1 > l2 - j4) {
                                 do {
                                    int l7 = l2++;
                                    byte b2 = sprjeda.spr_u2019_[j4];
                                    j4++;
                                    k1--;
                                    sprjeda.spr_u2019_[l7] = b2;
                                 } while (k1 != 0);
                              } else {
                                 System.arraycopy(sprjeda.spr_u2019_, j4, sprjeda.spr_u2019_, l2, k1);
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
                              byte b3 = sprjeda.spr_u2019_[j4];
                              j4++;
                              k5--;
                              sprjeda.spr_u2019_[i8] = b3;
                           } while (k5 != 0);

                           i6 = i3;
                        } else {
                           System.arraycopy(sprjeda.spr_u2019_, j4, sprjeda.spr_u2019_, l2, k5);
                           l2 += k5;
                           j4 += k5;
                           boolean flag1 = false;
                           i6 = i3;
                        }
                        continue label153;
                     }

                     if ((k1 & 64) != 0) {
                        sprzqca.spr_u2019_ = "invalid distance code";
                        k5 = sprzqca.spr_u2020_ - k2;
                        k5 = i2 >> 3 < k5 ? i2 >> 3 : k5;
                        k2 += k5;
                        j2 -= k5;
                        i2 -= k5 << 3;
                        sprjeda.spr_u203C_ = l1;
                        sprjeda.spr_u00AC_ = i2;
                        sprzqca.spr_u2020_ = k2;
                        sprzqca.spr_u2022_ = sprzqca.spr_u2022_ + (j2 - sprzqca.spr_u2122_);
                        sprzqca.spr_u2122_ = j2;
                        sprjeda.spr_uFE3B_ = l2;
                        return -3;
                     }

                     int i5;
                     i1 = (i5 = i1 + aint2[k4 + 2]) + (l1 & sprtyca.spr_u2031_[k1]);
                     k4 = (j1 + i1) * 3;
                     k1 = aint2[k4];
                     i6 = l1;
                  }
               }

               if ((k1 & 64) != 0) {
                  if ((k1 & 32) != 0) {
                     int j5 = sprzqca.spr_u2020_ - k2;
                     j5 = i2 >> 3 < j5 ? i2 >> 3 : j5;
                     k2 += j5;
                     j2 -= j5;
                     i2 -= j5 << 3;
                     sprjeda.spr_u203C_ = l1;
                     sprjeda.spr_u00AC_ = i2;
                     sprzqca.spr_u2020_ = k2;
                     sprzqca.spr_u2022_ = sprzqca.spr_u2022_ + (j2 - sprzqca.spr_u2122_);
                     sprzqca.spr_u2122_ = j2;
                     sprjeda.spr_uFE3B_ = l2;
                     return 1;
                  }

                  sprzqca.spr_u2019_ = "invalid literal/length code";
                  int l3 = sprzqca.spr_u2020_ - k2;
                  l3 = i2 >> 3 < l3 ? i2 >> 3 : l3;
                  k2 += l3;
                  j2 -= l3;
                  i2 -= l3 << 3;
                  sprjeda.spr_u203C_ = l1;
                  sprjeda.spr_u00AC_ = i2;
                  sprzqca.spr_u2020_ = k2;
                  sprzqca.spr_u2022_ = sprzqca.spr_u2022_ + (j2 - sprzqca.spr_u2122_);
                  sprzqca.spr_u2122_ = j2;
                  sprjeda.spr_uFE3B_ = l2;
                  return -3;
               }

               int l4;
               i1 = (l4 = i1 + aint2[k4 + 2]) + (l1 & sprtyca.spr_u2031_[k1]);
               k4 = (j1 + i1) * 3;
            } while ((k1 = aint2[k4]) != 0);

            l1 >>= aint2[k4 + 1];
            i2 -= aint2[k4 + 1];
            int l6 = l2++;
            byte b0 = (byte)aint2[k4 + 2];
            i3--;
            sprjeda.spr_u2019_[l6] = b0;
            i6 = i3;
         }
      } while (i6 >= 258 && k2 >= 10);

      int l5 = sprzqca.spr_u2020_ - k2;
      l5 = i2 >> 3 < l5 ? i2 >> 3 : l5;
      k2 += l5;
      j2 -= l5;
      i2 -= l5 << 3;
      sprjeda.spr_u203C_ = l1;
      sprjeda.spr_u00AC_ = i2;
      sprzqca.spr_u2020_ = k2;
      sprzqca.spr_u2022_ = sprzqca.spr_u2022_ + (j2 - sprzqca.spr_u2122_);
      sprzqca.spr_u2122_ = j2;
      sprjeda.spr_uFE3B_ = l2;
      return 0;
   }

   public int spr_u203B__u2159_/* $VF was: spr※⅙ */(sprjeda sprjeda, int i) {
      int i1 = 0;
      int j1 = 0;
      int k1 = 0;
      sprzqca sprzqca = sprjeda.spr_u00AE_;
      k1 = sprjeda.spr_u00AE_.spr_u2122_;
      int l1 = sprjeda.spr_u00AE_.spr_u2020_;
      i1 = sprjeda.spr_u203C_;
      j1 = sprjeda.spr_u00AC_;
      int i2 = sprjeda.spr_uFE3B_;
      int j2 = sprjeda.spr_uFE3B_ < sprjeda.spr_u2018_ ? sprjeda.spr_u2018_ - i2 - 1 : sprjeda.spr_u2013_ - i2;
      sprlyca sprlyca = this;

      while (true) {
         switch (sprlyca.spr_u2013_) {
            case 0:

               if (j2 >= 258 && l1 >= 10) {
                  sprjeda.spr_u203C_ = i1;
                  sprjeda.spr_u00AC_ = j1;
                  sprzqca.spr_u2020_ = l1;
                  sprzqca.spr_u2022_ = sprzqca.spr_u2022_ + (k1 - sprzqca.spr_u2122_);
                  sprzqca.spr_u2122_ = k1;
                  sprjeda.spr_uFE3B_ = i2;
                  i = this.spr_uFE3C__u2159_/* $VF was: spr︼⅙ */(this.spr_uFEFF__u2014_ & 255, this.spr_u203C_ & 255, this.spr_u2031_, this.spr_u2022_, this.spr_u2026_, this.spr_u00A7_, sprjeda, sprzqca);
                  k1 = sprzqca.spr_u2122_;
                  l1 = sprzqca.spr_u2020_;
                  i1 = sprjeda.spr_u203C_;
                  j1 = sprjeda.spr_u00AC_;
                  i2 = sprjeda.spr_uFE3B_;
                  j2 = sprjeda.spr_uFE3B_ < sprjeda.spr_u2018_ ? sprjeda.spr_u2018_ - i2 - 1 : sprjeda.spr_u2013_ - i2;
                  if (i != 0) {
                     this.spr_u2013_ = i == 1 ? 7 : 9;
                     sprlyca = this;
                     break;
                  }
               }

               this.spr_u00B6_ = this.spr_uFEFF__u2014_ & 255;
               this.spr_u201C_ = this.spr_u2031_;
               this.spr_u2122_ = this.spr_u2022_;
               this.spr_u2013_ = 1;
            case 1:
               int j3 = this.spr_u00B6_;

               for (int k5 = j1; k5 < j3; k5 = j1) {
                  if (l1 == 0) {
                     sprjeda.spr_u203C_ = i1;
                     sprjeda.spr_u00AC_ = j1;
                     sprzqca.spr_u2020_ = l1;
                     sprzqca.spr_u2022_ = sprzqca.spr_u2022_ + (k1 - sprzqca.spr_u2122_);
                     sprzqca.spr_u2122_ = k1;
                     sprjeda.spr_uFE3B_ = i2;
                     return sprjeda.spr_u2519__u00B6_/* $VF was: spr┙¶ */(i);
                  }

                  i = 0;
                  l1--;
                  int k6 = sprzqca.spr_u203C_[k1] & 255;
                  k1++;
                  k6 &= 255;
                  int k7 = j1;
                  j1 += 8;
                  i1 |= k6 << k7;
               }

               int k3 = (this.spr_u2122_ + (i1 & sprtyca.spr_u2031_[j3])) * 3;
               i1 >>= this.spr_u201C_[k3 + 1];
               j1 -= this.spr_u201C_[k3 + 1];
               int l3;
               if ((l3 = this.spr_u201C_[k3]) == 0) {
                  sprlyca = this;
                  this.spr_u2021_ = this.spr_u201C_[k3 + 2];
                  this.spr_u2013_ = 6;
               } else if ((l3 & 16) != 0) {
                  sprlyca = this;
                  this.spr_uFE3B_ = l3 & 15;
                  this.spr_uFE3C_ = this.spr_u201C_[k3 + 2];
                  this.spr_u2013_ = 2;
               } else if ((l3 & 64) == 0) {
                  sprlyca = this;
                  this.spr_u00B6_ = l3;
                  this.spr_u2122_ = k3 / 3 + this.spr_u201C_[k3 + 2];
               } else {
                  if ((l3 & 32) == 0) {
                     this.spr_u2013_ = 9;
                     sprzqca.spr_u2019_ = "invalid literal/length code";
                     int b3 = -3;
                     sprjeda.spr_u203C_ = i1;
                     sprjeda.spr_u00AC_ = j1;
                     sprzqca.spr_u2020_ = l1;
                     sprzqca.spr_u2022_ = sprzqca.spr_u2022_ + (k1 - sprzqca.spr_u2122_);
                     sprzqca.spr_u2122_ = k1;
                     sprjeda.spr_uFE3B_ = i2;
                     return sprjeda.spr_u2519__u00B6_/* $VF was: spr┙¶ */(b3);
                  }

                  sprlyca = this;
                  this.spr_u2013_ = 7;
               }
               break;
            case 2:
               int l2 = this.spr_uFE3B_;

               for (int i5 = j1; i5 < l2; i5 = j1) {
                  if (l1 == 0) {
                     sprjeda.spr_u203C_ = i1;
                     sprjeda.spr_u00AC_ = j1;
                     sprzqca.spr_u2020_ = l1;
                     sprzqca.spr_u2022_ = sprzqca.spr_u2022_ + (k1 - sprzqca.spr_u2122_);
                     sprzqca.spr_u2122_ = k1;
                     sprjeda.spr_uFE3B_ = i2;
                     return sprjeda.spr_u2519__u00B6_/* $VF was: spr┙¶ */(i);
                  }

                  i = 0;
                  l1--;
                  int i6 = sprzqca.spr_u203C_[k1] & 255;
                  k1++;
                  i6 &= 255;
                  int i7 = j1;
                  j1 += 8;
                  i1 |= i6 << i7;
               }

               this.spr_uFE3C_ = this.spr_uFE3C_ + (i1 & sprtyca.spr_u2031_[l2]);
               i1 >>= l2;
               j1 -= l2;
               this.spr_u00B6_ = this.spr_u203C_ & 255;
               this.spr_u201C_ = this.spr_u2026_;
               this.spr_u2122_ = this.spr_u00A7_;
               this.spr_u2013_ = 3;
            case 3:
               int i3 = this.spr_u00B6_;

               for (int j5 = j1; j5 < i3; j5 = j1) {
                  if (l1 == 0) {
                     sprjeda.spr_u203C_ = i1;
                     sprjeda.spr_u00AC_ = j1;
                     sprzqca.spr_u2020_ = l1;
                     sprzqca.spr_u2022_ = sprzqca.spr_u2022_ + (k1 - sprzqca.spr_u2122_);
                     sprzqca.spr_u2122_ = k1;
                     sprjeda.spr_uFE3B_ = i2;
                     return sprjeda.spr_u2519__u00B6_/* $VF was: spr┙¶ */(i);
                  }

                  i = 0;
                  l1--;
                  int j6 = sprzqca.spr_u203C_[k1] & 255;
                  k1++;
                  j6 &= 255;
                  int j7 = j1;
                  j1 += 8;
                  i1 |= j6 << j7;
               }

               int k = (this.spr_u2122_ + (i1 & sprtyca.spr_u2031_[i3])) * 3;
               i1 >>= this.spr_u201C_[k + 1];
               j1 -= this.spr_u201C_[k + 1];
               int l;
               if (((l = this.spr_u201C_[k]) & 16) != 0) {
                  sprlyca = this;
                  this.spr_uFE3B_ = l & 15;
                  this.spr_u2023_ = this.spr_u201C_[k + 2];
                  this.spr_u2013_ = 4;
               } else {
                  if ((l & 64) != 0) {
                     this.spr_u2013_ = 9;
                     sprzqca.spr_u2019_ = "invalid distance code";
                     int b2 = -3;
                     sprjeda.spr_u203C_ = i1;
                     sprjeda.spr_u00AC_ = j1;
                     sprzqca.spr_u2020_ = l1;
                     sprzqca.spr_u2022_ = sprzqca.spr_u2022_ + (k1 - sprzqca.spr_u2122_);
                     sprzqca.spr_u2122_ = k1;
                     sprjeda.spr_uFE3B_ = i2;
                     return sprjeda.spr_u2519__u00B6_/* $VF was: spr┙¶ */(b2);
                  }

                  sprlyca = this;
                  this.spr_u00B6_ = l;
                  this.spr_u2122_ = k / 3 + this.spr_u201C_[k + 2];
               }
               break;
            case 4:
               int j = this.spr_uFE3B_;

               for (int k4 = j1; k4 < j; k4 = j1) {
                  if (l1 == 0) {
                     sprjeda.spr_u203C_ = i1;
                     sprjeda.spr_u00AC_ = j1;
                     sprzqca.spr_u2020_ = l1;
                     sprzqca.spr_u2022_ = sprzqca.spr_u2022_ + (k1 - sprzqca.spr_u2122_);
                     sprzqca.spr_u2122_ = k1;
                     sprjeda.spr_uFE3B_ = i2;
                     return sprjeda.spr_u2519__u00B6_/* $VF was: spr┙¶ */(i);
                  }

                  i = 0;
                  l1--;
                  int l7 = sprzqca.spr_u203C_[k1] & 255;
                  k1++;
                  l7 &= 255;
                  int l6 = j1;
                  j1 += 8;
                  i1 |= l7 << l6;
               }

               this.spr_u2023_ = this.spr_u2023_ + (i1 & sprtyca.spr_u2031_[j]);
               i1 >>= j;
               j1 -= j;
               this.spr_u2013_ = 5;
            case 5:
               int k2;
               int l4 = k2 = i2 - this.spr_u2023_;

               while (l4 < 0) {
                  l4 = k2 += sprjeda.spr_u2013_;
               }

               for (sprlyca sprlycax = this; sprlycax.spr_uFE3C_ != 0; this.spr_uFE3C_--) {
                  if (j2 == 0) {
                     if (i2 == sprjeda.spr_u2013_ && sprjeda.spr_u2018_ != 0) {
                        i2 = 0;
                        j2 = 0 < sprjeda.spr_u2018_ ? sprjeda.spr_u2018_ - i2 - 1 : sprjeda.spr_u2013_ - i2;
                     }

                     if (j2 == 0) {
                        sprjeda.spr_uFE3B_ = i2;
                        i = sprjeda.spr_u2519__u00B6_/* $VF was: spr┙¶ */(i);
                        i2 = sprjeda.spr_uFE3B_;
                        j2 = sprjeda.spr_uFE3B_ < sprjeda.spr_u2018_ ? sprjeda.spr_u2018_ - i2 - 1 : sprjeda.spr_u2013_ - i2;
                        if (i2 == sprjeda.spr_u2013_ && sprjeda.spr_u2018_ != 0) {
                           i2 = 0;
                           j2 = 0 < sprjeda.spr_u2018_ ? sprjeda.spr_u2018_ - i2 - 1 : sprjeda.spr_u2013_ - i2;
                        }

                        if (j2 == 0) {
                           sprjeda.spr_u203C_ = i1;
                           sprjeda.spr_u00AC_ = j1;
                           sprzqca.spr_u2020_ = l1;
                           sprzqca.spr_u2022_ = sprzqca.spr_u2022_ + (k1 - sprzqca.spr_u2122_);
                           sprzqca.spr_u2122_ = k1;
                           sprjeda.spr_uFE3B_ = i2;
                           return sprjeda.spr_u2519__u00B6_/* $VF was: spr┙¶ */(i);
                        }
                     }
                  }

                  int l5 = i2++;
                  byte b4 = sprjeda.spr_u2019_[k2];
                  k2++;
                  j2--;
                  sprjeda.spr_u2019_[l5] = b4;
                  if (k2 == sprjeda.spr_u2013_) {
                     k2 = 0;
                  }

                  sprlycax = this;
               }

               sprlyca = this;
               this.spr_u2013_ = 0;
               break;
            case 6:
               if (j2 == 0) {
                  if (i2 == sprjeda.spr_u2013_ && sprjeda.spr_u2018_ != 0) {
                     i2 = 0;
                     j2 = 0 < sprjeda.spr_u2018_ ? sprjeda.spr_u2018_ - i2 - 1 : sprjeda.spr_u2013_ - i2;
                  }

                  if (j2 == 0) {
                     sprjeda.spr_uFE3B_ = i2;
                     i = sprjeda.spr_u2519__u00B6_/* $VF was: spr┙¶ */(i);
                     i2 = sprjeda.spr_uFE3B_;
                     j2 = sprjeda.spr_uFE3B_ < sprjeda.spr_u2018_ ? sprjeda.spr_u2018_ - i2 - 1 : sprjeda.spr_u2013_ - i2;
                     if (i2 == sprjeda.spr_u2013_ && sprjeda.spr_u2018_ != 0) {
                        i2 = 0;
                        j2 = 0 < sprjeda.spr_u2018_ ? sprjeda.spr_u2018_ - i2 - 1 : sprjeda.spr_u2013_ - i2;
                     }

                     if (j2 == 0) {
                        sprjeda.spr_u203C_ = i1;
                        sprjeda.spr_u00AC_ = j1;
                        sprzqca.spr_u2020_ = l1;
                        sprzqca.spr_u2022_ = sprzqca.spr_u2022_ + (k1 - sprzqca.spr_u2122_);
                        sprzqca.spr_u2122_ = k1;
                        sprjeda.spr_uFE3B_ = i2;
                        return sprjeda.spr_u2519__u00B6_/* $VF was: spr┙¶ */(i);
                     }
                  }
               }

               i = 0;
               int i8 = i2;
               sprlyca = this;
               i2++;
               byte b5 = (byte)this.spr_u2021_;
               j2--;
               sprjeda.spr_u2019_[i8] = b5;
               this.spr_u2013_ = 0;
               break;
            case 7:
               if (j1 > 7) {
                  l1++;
                  k1--;
                  j1 -= 8;
               }

               sprjeda.spr_uFE3B_ = i2;
               i = sprjeda.spr_u2519__u00B6_/* $VF was: spr┙¶ */(i);
               i2 = sprjeda.spr_uFE3B_;
               if (sprjeda.spr_uFE3B_ < sprjeda.spr_u2018_) {
                  int i4 = sprjeda.spr_u2018_ - i2 - 1;
               } else {
                  int j4 = sprjeda.spr_u2013_ - i2;
               }

               if (sprjeda.spr_u2018_ != sprjeda.spr_uFE3B_) {
                  sprjeda.spr_u203C_ = i1;
                  sprjeda.spr_u00AC_ = j1;
                  sprzqca.spr_u2020_ = l1;
                  sprzqca.spr_u2022_ = sprzqca.spr_u2022_ + (k1 - sprzqca.spr_u2122_);
                  sprzqca.spr_u2122_ = k1;
                  sprjeda.spr_uFE3B_ = i2;
                  return sprjeda.spr_u2519__u00B6_/* $VF was: spr┙¶ */(i);
               }

               this.spr_u2013_ = 8;
            case 8:
               boolean flag = true;
               sprjeda.spr_u203C_ = i1;
               sprjeda.spr_u00AC_ = j1;
               sprzqca.spr_u2020_ = l1;
               sprzqca.spr_u2022_ = sprzqca.spr_u2022_ + (k1 - sprzqca.spr_u2122_);
               sprzqca.spr_u2122_ = k1;
               sprjeda.spr_uFE3B_ = i2;
               return sprjeda.spr_u2519__u00B6_/* $VF was: spr┙¶ */(1);
            case 9:
               int b1 = -3;
               sprjeda.spr_u203C_ = i1;
               sprjeda.spr_u00AC_ = j1;
               sprzqca.spr_u2020_ = l1;
               sprzqca.spr_u2022_ = sprzqca.spr_u2022_ + (k1 - sprzqca.spr_u2122_);
               sprzqca.spr_u2122_ = k1;
               sprjeda.spr_uFE3B_ = i2;
               return sprjeda.spr_u2519__u00B6_/* $VF was: spr┙¶ */(-3);
            default:
               int b0 = -2;
               sprjeda.spr_u203C_ = i1;
               sprjeda.spr_u00AC_ = j1;
               sprzqca.spr_u2020_ = l1;
               sprzqca.spr_u2022_ = sprzqca.spr_u2022_ + (k1 - sprzqca.spr_u2122_);
               sprzqca.spr_u2122_ = k1;
               sprjeda.spr_uFE3B_ = i2;
               return sprjeda.spr_u2519__u00B6_/* $VF was: spr┙¶ */(-2);
         }
      }
   }
}
