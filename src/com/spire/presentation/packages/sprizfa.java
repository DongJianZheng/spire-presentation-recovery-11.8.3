package com.spire.presentation.packages;

import java.io.Serializable;

public final class sprizfa implements Serializable {
   private final double[][] spr_u2020_;
   private final double[] spr_u2026_;
   private final int spr_u203C_;
   private final int spr_u201D_;
   private final double[][] spr_u2031_;

   public double spr_u222B__u2046__uFEFF__u2014_/* $VF was: spr∫⁆﻿— */() {
      return this.spr_u2026_[0];
   }

   public sprjfga spr_u2154__u06E9_/* $VF was: spr⅔۩ */() {
      return new sprjfga(this.spr_u2031_, this.spr_u203C_, this.spr_u203C_);
   }

   public sprjfga spr_u2536__u2013_/* $VF was: spr┶– */() {
      return new sprjfga(this.spr_u2020_, this.spr_u201D_, Math.min(this.spr_u201D_ + 1, this.spr_u203C_));
   }

   public double spr_u2156__u2046__uFEFF__u2014_/* $VF was: spr⅖⁆﻿— */() {
      return this.spr_u2026_[0] / this.spr_u2026_[Math.min(this.spr_u201D_, this.spr_u203C_) - 1];
   }

   public int spr_u2328__u2046__uFEFF__u2014_/* $VF was: spr⌨⁆﻿— */() {
      double d0 = Math.pow(2.0, -52.0);
      double d1 = Math.max(this.spr_u201D_, this.spr_u203C_) * this.spr_u2026_[0] * d0;
      int i = 0;

      int j;
      for (int k = j = 0; k < this.spr_u2026_.length; k = ++j) {
         if (this.spr_u2026_[j] > d1) {
            i++;
         }
      }

      return i;
   }

   public sprjfga spr_u2030__u2328_/* $VF was: spr‰⌨ */() {
      sprjfga sprjfga;
      double[][] adouble = (sprjfga = new sprjfga(this.spr_u203C_, this.spr_u203C_)).spr_u2339__u224C_/* $VF was: spr⌹≌ */();

      int i;
      for (int i1 = i = 0; i1 < this.spr_u203C_; i1 = i) {
         int j;
         for (int k = j = 0; k < this.spr_u203C_; k = j) {
            adouble[i][j++] = 0.0;
         }

         double[] adouble1 = adouble[i];
         int l = i;
         double d0 = this.spr_u2026_[i];
         i++;
         adouble1[l] = d0;
      }

      return sprjfga;
   }

   public double[] spr_u00AE__u2046__uFEFF__u2014_/* $VF was: spr®⁆﻿— */() {
      return this.spr_u2026_;
   }

   public sprizfa(sprjfga sprjfga) {
      double[][] adouble = sprjfga.spr_u3004__u2046__uFEFF__u2014_/* $VF was: spr〄⁆﻿— */();
      this.spr_u201D_ = sprjfga.spr_u2520__u2046__uFEFF__u2014_/* $VF was: spr┠⁆﻿— */();
      this.spr_u203C_ = sprjfga.spr_u2517__u2046__uFEFF__u2014_/* $VF was: spr┗⁆﻿— */();
      int i = Math.min(this.spr_u201D_, this.spr_u203C_);
      double[] adouble25 = new double[Math.min(this.spr_u201D_ + 1, this.spr_u203C_)];
      boolean flag8 = true;
      this.spr_u2026_ = adouble25;
      this.spr_u2020_ = new double[this.spr_u201D_][i];
      this.spr_u2031_ = new double[this.spr_u203C_][this.spr_u203C_];
      double[] adouble24 = new double[this.spr_u203C_];
      boolean flag7 = true;
      double[] adouble1 = adouble24;
      double[] adouble23 = new double[this.spr_u201D_];
      boolean flag6 = true;
      double[] adouble2 = adouble23;
      boolean flag = true;
      boolean flag1 = true;
      int j = Math.min(this.spr_u201D_ - 1, this.spr_u203C_);
      int k = Math.max(0, Math.min(this.spr_u203C_ - 2, this.spr_u201D_));

      int l;
      for (int i18 = l = 0; i18 < Math.max(j, k); i18 = ++l) {
         if (l < j) {
            i18 = l;
            this.spr_u2026_[l] = 0.0;

            for (int i1 = l; i18 < this.spr_u201D_; i18 = i1) {
               double[] adouble3 = this.spr_u2026_;
               double d35 = spradga.spr_u21A1__u2046__uFEFF__u2014_/* $VF was: spr↡⁆﻿— */(this.spr_u2026_[l], adouble[i1][l]);
               i1++;
               adouble3[l] = d35;
            }

            if (this.spr_u2026_[l] != 0.0) {
               if (adouble[l][l] < 0.0) {
                  this.spr_u2026_[l] = -this.spr_u2026_[l];
               }

               int j3;
               for (int j7 = j3 = l; j7 < this.spr_u201D_; j7 = j3) {
                  double[] adouble4 = adouble[j3];
                  double d36 = adouble[j3][l] / this.spr_u2026_[l];
                  j3++;
                  adouble4[l] = d36;
               }

               adouble[l][l]++;
            }

            this.spr_u2026_[l] = -this.spr_u2026_[l];
         }

         int k3;
         for (int k7 = k3 = l + 1; k7 < this.spr_u203C_; k7 = k3) {
            boolean flag2;
            sprizfa sprizfa;
            if (l < j) {
               flag2 = true;
               sprizfa = this;
            } else {
               flag2 = false;
               sprizfa = this;
            }

            if (flag2 & sprizfa.spr_u2026_[l] != 0.0) {
               double d0 = 0.0;

               int j1;
               for (int l7 = j1 = l; l7 < this.spr_u201D_; l7 = j1) {
                  double d31 = adouble[j1][l];
                  double d37 = adouble[j1][k3];
                  j1++;
                  d0 += d31 * d37;
               }

               d0 = -d0 / adouble[l][l];

               for (int i8 = j1 = l; i8 < this.spr_u201D_; i8 = j1) {
                  double[] adouble5 = adouble[j1];
                  double d38 = adouble[j1][k3] + d0 * adouble[j1][l];
                  j1++;
                  adouble5[k3] = d38;
               }
            }

            adouble24 = adouble[l];
            int i17 = k3;
            double d39 = adouble24[k3];
            k3++;
            adouble1[i17] = d39;
         }

         if (flag & l < j) {
            for (int j8 = k3 = l; j8 < this.spr_u201D_; j8 = k3) {
               double[] adouble6 = this.spr_u2020_[k3];
               double d40 = adouble[k3][l];
               k3++;
               adouble6[l] = d40;
            }
         }

         if (l < k) {
            adouble1[l] = 0.0;

            for (int k8 = k3 = l + 1; k8 < this.spr_u203C_; k8 = k3) {
               double d41 = spradga.spr_u21A1__u2046__uFEFF__u2014_/* $VF was: spr↡⁆﻿— */(adouble1[l], adouble1[k3]);
               k3++;
               adouble1[l] = d41;
            }

            if (adouble1[l] != 0.0) {
               if (adouble1[l + 1] < 0.0) {
                  adouble1[l] = -adouble1[l];
               }

               for (int l8 = k3 = l + 1; l8 < this.spr_u203C_; l8 = k3) {
                  int j17 = k3;
                  double d42 = adouble1[k3] / adouble1[l];
                  k3++;
                  adouble1[j17] = d42;
               }

               adouble1[l + 1]++;
            }

            adouble1[l] = -adouble1[l];
            boolean flag3;
            if (l + 1 < this.spr_u201D_) {
               flag3 = true;
               adouble23 = adouble1;
            } else {
               flag3 = false;
               adouble23 = adouble1;
            }

            if (flag3 & adouble23[l] != 0.0) {
               for (int i9 = k3 = l + 1; i9 < this.spr_u201D_; i9 = k3) {
                  adouble2[k3++] = 0.0;
               }

               int j4;
               for (int j9 = k3 = l + 1; j9 < this.spr_u203C_; j9 = ++k3) {
                  for (int k9 = j4 = l + 1; k9 < this.spr_u201D_; k9 = j4) {
                     int k17 = j4;
                     double d43 = adouble2[j4] + adouble1[k3] * adouble[j4][k3];
                     j4++;
                     adouble2[k17] = d43;
                  }
               }

               for (int l9 = k3 = l + 1; l9 < this.spr_u203C_; l9 = ++k3) {
                  double d18 = -adouble1[k3] / adouble1[l + 1];

                  int l5;
                  for (int i10 = l5 = l + 1; i10 < this.spr_u201D_; i10 = l5) {
                     double[] adouble7 = adouble[l5];
                     double d44 = adouble[l5][k3] + d18 * adouble2[l5];
                     l5++;
                     adouble7[k3] = d44;
                  }
               }
            }

            if (flag1) {
               for (int j10 = k3 = l + 1; j10 < this.spr_u203C_; j10 = k3) {
                  double[] adouble8 = this.spr_u2031_[k3];
                  double d45 = adouble1[k3];
                  k3++;
                  adouble8[l] = d45;
               }
            }
         }
      }

      l = Math.min(this.spr_u203C_, this.spr_u201D_ + 1);
      if (j < this.spr_u203C_) {
         this.spr_u2026_[j] = adouble[j][j];
      }

      if (this.spr_u201D_ < l) {
         this.spr_u2026_[l - 1] = 0.0;
      }

      if (k + 1 < l) {
         adouble1[k] = adouble[k][l - 1];
      }

      adouble1[l - 1] = 0.0;
      if (flag) {
         int l3;
         for (int k10 = l3 = j; k10 < i; k10 = l3) {
            int k4;
            for (int l10 = k4 = 0; l10 < this.spr_u201D_; l10 = k4) {
               double[] adouble9 = this.spr_u2020_[k4];
               k4++;
               adouble9[l3] = 0.0;
            }

            this.spr_u2020_[l3][l3++] = 1.0;
         }

         for (int i11 = l3 = j - 1; i11 >= 0; i11 = --l3) {
            if (this.spr_u2026_[l3] != 0.0) {
               int i5;
               for (int k11 = i5 = l3 + 1; k11 < i; k11 = ++i5) {
                  double d1 = 0.0;

                  int k1;
                  for (int l11 = k1 = l3; l11 < this.spr_u201D_; l11 = k1) {
                     double d32 = this.spr_u2020_[k1][l3];
                     double d46 = this.spr_u2020_[k1][i5];
                     k1++;
                     d1 += d32 * d46;
                  }

                  d1 = -d1 / this.spr_u2020_[l3][l3];

                  for (int i12 = k1 = l3; i12 < this.spr_u201D_; i12 = k1) {
                     double[] adouble11 = this.spr_u2020_[k1];
                     double d47 = this.spr_u2020_[k1][i5] + d1 * this.spr_u2020_[k1][l3];
                     k1++;
                     adouble11[i5] = d47;
                  }
               }

               for (int j12 = i5 = l3; j12 < this.spr_u201D_; j12 = i5) {
                  double[] adouble12 = this.spr_u2020_[i5];
                  double d48 = -this.spr_u2020_[i5][l3];
                  i5++;
                  adouble12[l3] = d48;
               }

               this.spr_u2020_[l3][l3]++;

               for (int k12 = i5 = 0; k12 < l3 - 1; k12 = i5) {
                  double[] adouble13 = this.spr_u2020_[i5];
                  i5++;
                  adouble13[l3] = 0.0;
               }
            } else {
               int l4;
               for (int j11 = l4 = 0; j11 < this.spr_u201D_; j11 = l4) {
                  double[] adouble10 = this.spr_u2020_[l4];
                  l4++;
                  adouble10[l3] = 0.0;
               }

               this.spr_u2020_[l3][l3] = 1.0;
            }
         }
      }

      int i4;
      if (flag1) {
         for (int l12 = i4 = this.spr_u203C_ - 1; l12 >= 0; l12 = i4) {
            boolean flag4;
            if (i4 < k) {
               flag4 = true;
               adouble23 = adouble1;
            } else {
               flag4 = false;
               adouble23 = adouble1;
            }

            int j5;
            if (flag4 & adouble23[i4] != 0.0) {
               for (int i13 = j5 = i4 + 1; i13 < i; i13 = ++j5) {
                  double d19 = 0.0;

                  int i6;
                  for (int j13 = i6 = i4 + 1; j13 < this.spr_u203C_; j13 = i6) {
                     double d33 = this.spr_u2031_[i6][i4];
                     double d49 = this.spr_u2031_[i6][j5];
                     i6++;
                     d19 += d33 * d49;
                  }

                  d19 = -d19 / this.spr_u2031_[i4 + 1][i4];

                  for (int k13 = i6 = i4 + 1; k13 < this.spr_u203C_; k13 = i6) {
                     double[] adouble14 = this.spr_u2031_[i6];
                     double d50 = this.spr_u2031_[i6][j5] + d19 * this.spr_u2031_[i6][i4];
                     i6++;
                     adouble14[j5] = d50;
                  }
               }
            }

            for (int l13 = j5 = 0; l13 < this.spr_u203C_; l13 = j5) {
               double[] adouble15 = this.spr_u2031_[j5];
               j5++;
               adouble15[i4] = 0.0;
            }

            this.spr_u2031_[i4][i4--] = 1.0;
         }
      }

      i4 = l - 1;
      int k5 = 0;
      double d20 = Math.pow(2.0, -52.0);
      double d21 = Math.pow(2.0, -966.0);

      while (l > 0) {
         int l1;
         int i14 = l1 = l - 2;

         while (true) {
            if (i14 < -1) {
               i14 = l1;
               break;
            }

            if (l1 == -1) {
               i14 = l1;
               break;
            }

            if (Math.abs(adouble1[l1]) <= d21 + d20 * (Math.abs(this.spr_u2026_[l1]) + Math.abs(this.spr_u2026_[l1 + 1]))) {
               i14 = l1;
               adouble1[l1] = 0.0;
               break;
            }

            i14 = --l1;
         }

         byte b0;
         if (i14 == l - 2) {
            b0 = 4;
         } else {
            int i2;
            i14 = i2 = l - 1;

            while (true) {
               if (i14 < l1) {
                  i14 = i2;
                  break;
               }

               if (i2 == l1) {
                  i14 = i2;
                  break;
               }

               double d30;
               int l17;
               if (i2 != l) {
                  d30 = Math.abs(adouble1[i2]);
                  l17 = i2;
               } else {
                  d30 = 0.0;
                  l17 = i2;
               }

               double d2 = d30 + (l17 != l1 + 1 ? Math.abs(adouble1[i2 - 1]) : 0.0);
               if (Math.abs(this.spr_u2026_[i2]) <= d21 + d20 * d2) {
                  i14 = i2;
                  this.spr_u2026_[i2] = 0.0;
                  break;
               }

               i14 = --i2;
            }

            if (i14 == l1) {
               b0 = 3;
            } else if (i2 == l - 1) {
               b0 = 1;
            } else {
               b0 = 2;
               l1 = i2;
            }
         }

         l1++;
         switch (b0) {
            case 1:

               double d25 = adouble1[l - 2];
               adouble1[l - 2] = 0.0;

               int l6;
               for (int k16 = l6 = l - 2; k16 >= l1; k16 = --l6) {
                  double d27 = spradga.spr_u21A1__u2046__uFEFF__u2014_/* $VF was: spr↡⁆﻿— */(this.spr_u2026_[l6], d25);
                  double d28 = this.spr_u2026_[l6] / d27;
                  double d29 = d25 / d27;
                  this.spr_u2026_[l6] = d27;
                  if (l6 != l1) {
                     d25 = -d29 * adouble1[l6 - 1];
                     adouble1[l6 - 1] = d28 * adouble1[l6 - 1];
                  }

                  int i7;
                  if (flag1) {
                     for (int l16 = i7 = 0; l16 < this.spr_u203C_; l16 = i7) {
                        d27 = d28 * this.spr_u2031_[i7][l6] + d29 * this.spr_u2031_[i7][l - 1];
                        this.spr_u2031_[i7][l - 1] = -d29 * this.spr_u2031_[i7][l6] + d28 * this.spr_u2031_[i7][l - 1];
                        double[] adouble22 = this.spr_u2031_[i7];
                        i7++;
                        adouble22[l6] = d27;
                     }
                  }
               }
               break;
            case 2:
               double d24 = adouble1[l1 - 1];
               adouble1[l1 - 1] = 0.0;

               int k6;
               for (int i16 = k6 = l1; i16 < l; i16 = ++k6) {
                  double d3 = spradga.spr_u21A1__u2046__uFEFF__u2014_/* $VF was: spr↡⁆﻿— */(this.spr_u2026_[k6], d24);
                  double d5 = this.spr_u2026_[k6] / d3;
                  double d7 = d24 / d3;
                  this.spr_u2026_[k6] = d3;
                  d24 = -d7 * adouble1[k6];
                  adouble1[k6] = d5 * adouble1[k6];
                  int k2;
                  if (flag) {
                     for (int j16 = k2 = 0; j16 < this.spr_u201D_; j16 = k2) {
                        d3 = d5 * this.spr_u2020_[k2][k6] + d7 * this.spr_u2020_[k2][l1 - 1];
                        this.spr_u2020_[k2][l1 - 1] = -d7 * this.spr_u2020_[k2][k6] + d5 * this.spr_u2020_[k2][l1 - 1];
                        double[] adouble21 = this.spr_u2020_[k2];
                        k2++;
                        adouble21[k6] = d3;
                     }
                  }
               }
               break;
            case 3:
               double d23 = Math.max(
                  Math.max(Math.max(Math.max(Math.abs(this.spr_u2026_[l - 1]), Math.abs(this.spr_u2026_[l - 2])), Math.abs(adouble1[l - 2])), Math.abs(this.spr_u2026_[l1])),
                  Math.abs(adouble1[l1])
               );
               double d26 = this.spr_u2026_[l - 1] / d23;
               double d4 = this.spr_u2026_[l - 2] / d23;
               double d6 = adouble1[l - 2] / d23;
               double d8 = this.spr_u2026_[l1] / d23;
               double d9 = adouble1[l1] / d23;
               double d10 = ((d4 + d26) * (d4 - d26) + d6 * d6) / 2.0;
               double d11 = d26 * d6 * (d26 * d6);
               double d12 = 0.0;
               boolean flag5;
               double d34;
               if (d10 != 0.0) {
                  flag5 = true;
                  d34 = d11;
               } else {
                  flag5 = false;
                  d34 = d11;
               }

               if (flag5 | d34 != 0.0) {
                  d12 = Math.sqrt(d10 * d10 + d11);
                  if (d10 < 0.0) {
                     d12 = -d12;
                  }

                  d12 = d11 / (d10 + d12);
               }

               double d13 = (d8 + d26) * (d8 - d26) + d12;
               double d14 = d8 * d9;

               int l2;
               for (int j15 = l2 = l1; j15 < l - 1; j15 = ++l2) {
                  double d15 = spradga.spr_u21A1__u2046__uFEFF__u2014_/* $VF was: spr↡⁆﻿— */(d13, d14);
                  double d16 = d13 / d15;
                  double d17 = d14 / d15;
                  if (l2 != l1) {
                     adouble1[l2 - 1] = d15;
                  }

                  d13 = d16 * this.spr_u2026_[l2] + d17 * adouble1[l2];
                  adouble1[l2] = d16 * adouble1[l2] - d17 * this.spr_u2026_[l2];
                  d14 = d17 * this.spr_u2026_[l2 + 1];
                  this.spr_u2026_[l2 + 1] = d16 * this.spr_u2026_[l2 + 1];
                  int i3;
                  if (flag1) {
                     for (int k15 = i3 = 0; k15 < this.spr_u203C_; k15 = i3) {
                        d15 = d16 * this.spr_u2031_[i3][l2] + d17 * this.spr_u2031_[i3][l2 + 1];
                        this.spr_u2031_[i3][l2 + 1] = -d17 * this.spr_u2031_[i3][l2] + d16 * this.spr_u2031_[i3][l2 + 1];
                        double[] adouble19 = this.spr_u2031_[i3];
                        i3++;
                        adouble19[l2] = d15;
                     }
                  }

                  d15 = spradga.spr_u21A1__u2046__uFEFF__u2014_/* $VF was: spr↡⁆﻿— */(d13, d14);
                  d16 = d13 / d15;
                  d17 = d14 / d15;
                  this.spr_u2026_[l2] = d15;
                  d13 = d16 * adouble1[l2] + d17 * this.spr_u2026_[l2 + 1];
                  this.spr_u2026_[l2 + 1] = -d17 * adouble1[l2] + d16 * this.spr_u2026_[l2 + 1];
                  d14 = d17 * adouble1[l2 + 1];
                  adouble1[l2 + 1] = d16 * adouble1[l2 + 1];
                  if (flag && l2 < this.spr_u201D_ - 1) {
                     for (int l15 = i3 = 0; l15 < this.spr_u201D_; l15 = i3) {
                        d15 = d16 * this.spr_u2020_[i3][l2] + d17 * this.spr_u2020_[i3][l2 + 1];
                        this.spr_u2020_[i3][l2 + 1] = -d17 * this.spr_u2020_[i3][l2] + d16 * this.spr_u2020_[i3][l2 + 1];
                        double[] adouble20 = this.spr_u2020_[i3];
                        i3++;
                        adouble20[l2] = d15;
                     }
                  }
               }

               adouble1[l - 2] = d13;
               k5++;
               break;
            case 4:
               if (this.spr_u2026_[l1] <= 0.0) {
                  this.spr_u2026_[l1] = this.spr_u2026_[l1] < 0.0 ? -this.spr_u2026_[l1] : 0.0;
                  int j6;
                  if (flag1) {
                     for (int j14 = j6 = 0; j14 <= i4; j14 = j6) {
                        double[] adouble16 = this.spr_u2031_[j6];
                        double d51 = -this.spr_u2031_[j6][l1];
                        j6++;
                        adouble16[l1] = d51;
                     }
                  }
               }

               for (int k14 = l1; k14 < i4 && !(this.spr_u2026_[l1] >= this.spr_u2026_[l1 + 1]); k14 = ++l1) {
                  double d22 = this.spr_u2026_[l1];
                  this.spr_u2026_[l1] = this.spr_u2026_[l1 + 1];
                  this.spr_u2026_[l1 + 1] = d22;
                  int j2;
                  if (flag1 && l1 < this.spr_u203C_ - 1) {
                     for (int l14 = j2 = 0; l14 < this.spr_u203C_; l14 = j2) {
                        d22 = this.spr_u2031_[j2][l1 + 1];
                        this.spr_u2031_[j2][l1 + 1] = this.spr_u2031_[j2][l1];
                        double[] adouble17 = this.spr_u2031_[j2];
                        j2++;
                        adouble17[l1] = d22;
                     }
                  }

                  if (flag && l1 < this.spr_u201D_ - 1) {
                     for (int i15 = j2 = 0; i15 < this.spr_u201D_; i15 = j2) {
                        d22 = this.spr_u2020_[j2][l1 + 1];
                        this.spr_u2020_[j2][l1 + 1] = this.spr_u2020_[j2][l1];
                        double[] adouble18 = this.spr_u2020_[j2];
                        j2++;
                        adouble18[l1] = d22;
                     }
                  }
               }

               l--;
               k5 = 0;
         }
      }
   }
}
