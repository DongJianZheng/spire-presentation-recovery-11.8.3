package com.spire.presentation.packages;

import java.io.IOException;

public final class sprlgea {
   public final sprhiea[][] spr_u2022_;
   private int spr_u00AE_;
   private final int spr_u00A9_;
   private boolean spr_u2019_;
   private int spr_u00B6_;
   private final int spr_u201C_;
   private int spr_u2018_;
   public final sprhiea[][] spr_u2020_;
   private int spr_u2026_;
   public final sprhiea spr_u203C_;
   private int spr_u201D_;
   public final sprhiea[][] spr_u2031_;

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public sprhiea spr_u2022__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr•﻿—﻿— */(int i, sprcdea sprcdea) {
      switch (sprudea.spr_u2031_[sprcdea.ordinal()]) {
         case 1:

            return this.spr_u2020_[3][i];
         case 2:
            return this.spr_u2031_[1][i];
         case 3:
            return this.spr_u2022_[1][i];
         case 4:
            return this.spr_u203C_;
         default:
            throw new IllegalArgumentException(new StringBuilder().insert(0, sprpnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("Wdq%eitkp?5")).append(sprcdea).toString());
      }
   }

   public void spr_u250C__u2120_/* $VF was: spr┌℠ */(int i) {
      this.spr_u00AE_ = i;
   }

   public sprlgea(int i, int j) {
      this.spr_u00A9_ = i - 1;
      this.spr_u201C_ = j - 1;
      this.spr_u2020_ = new sprhiea[4][4];
      this.spr_u2031_ = new sprhiea[2][2];
      this.spr_u2022_ = new sprhiea[2][2];

      int k;
      int l;
      for (int j2 = k = 0; j2 < 4; j2 = ++k) {
         for (int i1 = l = 0; i1 < 4; i1 = l) {
            sprhiea sprhieaxxxxxxxx = null;
            sprhiea sprhieax = null;
            if (l > 0) {
               sprhieaxxxxxxxx = this.spr_u2020_[l - 1][k];
            }

            if (k > 0) {
               sprhieax = this.spr_u2020_[l][k - 1];
            }

            sprhiea[] asprhiea = this.spr_u2020_[l];
            sprhiea sprhieaxx = new sprhiea(this, sprhieax, sprhieaxxxxxxxx, sprcdea.spr_u2020_);
            l++;
            asprhiea[k] = sprhieaxx;
         }
      }

      for (int j1 = k = 0; j1 < 2; j1 = ++k) {
         for (int k1 = l = 0; k1 < 2; k1 = l) {
            sprhiea sprhieax = null;
            sprhiea sprhieax__local72_21 = null;
            if (l > 0) {
               sprhieax__local72_21 = this.spr_u2031_[l - 1][k];
            }

            if (k > 0) {
               sprhieax__local72_21 = this.spr_u2031_[l][k - 1];
            }

            sprhiea[] asprhiea1 = this.spr_u2031_[l];
            sprhiea sprhieaxx = new sprhiea(this, sprhieax__local72_21, sprhieax__local72_21, sprcdea.spr_u201D_);
            l++;
            asprhiea1[k] = sprhieaxx;
         }
      }

      for (int l1 = k = 0; l1 < 2; l1 = ++k) {
         for (int i2 = l = 0; i2 < 2; i2 = l) {
            sprhiea sprhieaxxxxxx = null;
            sprhiea sprhieax = null;
            if (l > 0) {
               sprhieaxxxxxx = this.spr_u2022_[l - 1][k];
            }

            if (k > 0) {
               sprhieax = this.spr_u2022_[l][k - 1];
            }

            sprhiea[] asprhiea2 = this.spr_u2022_[l];
            sprhiea sprhieaxx = new sprhiea(this, sprhieax, sprhieaxxxxxx, sprcdea.spr_u203C_);
            l++;
            asprhiea2[k] = sprhieaxx;
         }
      }

      this.spr_u203C_ = new sprhiea(this, null, null, sprcdea.spr_u2031_);
   }

   public int spr_u2506__u2120_/* $VF was: spr┆℠ */() {
      return this.spr_u201D_;
   }

   public void spr_u2508__u2120_/* $VF was: spr┈℠ */() {
      int i;
      int j;
      for (int l1 = i = 0; l1 < 4; l1 = ++i) {
         for (int k = j = 0; k < 4; k = j) {
            sprhiea sprhieaxx = this.spr_u2020_[j][i];
            j++;
            sprhieaxx.spr_u2544__u2121_/* $VF was: spr╄℡ */();
         }
      }

      for (int l = i = 0; l < 2; l = ++i) {
         for (int i1 = j = 0; i1 < 2; i1 = j) {
            sprhiea sprhieax = this.spr_u2031_[j][i];
            j++;
            sprhieax.spr_u2544__u2121_/* $VF was: spr╄℡ */();
         }
      }

      for (int j1 = i = 0; j1 < 2; j1 = ++i) {
         for (int k1 = j = 0; k1 < 2; k1 = j) {
            sprhiea sprhiea = this.spr_u2022_[j][i];
            j++;
            sprhiea.spr_u2544__u2121_/* $VF was: spr╄℡ */();
         }
      }
   }

   public int spr_u2528__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr┨﻿—﻿— */() {
      return this.spr_u2018_;
   }

   public sprhiea spr_u2327__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⌧﻿—﻿— */(int i, int j) {
      return this.spr_u2020_[i][j];
   }

   public int spr_u2534__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr┴﻿—﻿— */() {
      return this.spr_u00B6_;
   }

   public int spr_u3181_() {
      return this.spr_u201C_;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public sprhiea spr_u2122__u2120_/* $VF was: spr™℠ */(sprcdea sprcdea, int i, int j) {
      switch (sprudea.spr_u2031_[sprcdea.ordinal()]) {
         case 1:

            return this.spr_u2327__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⌧﻿—﻿— */(i, j);
         case 2:
            return this.spr_u2515__u2120_/* $VF was: spr┕℠ */(i, j);
         case 3:
            return this.spr_u252C__u2120_/* $VF was: spr┬℠ */(i, j);
         case 4:
            return this.spr_u2516__u2121_/* $VF was: spr┖℡ */();
         default:
            throw new IllegalArgumentException(new StringBuilder().insert(0, sprxll.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001254t 81:5np")).append(sprcdea).toString());
      }
   }

   public sprhiea spr_u2515__u2120_/* $VF was: spr┕℠ */(int i, int j) {
      return this.spr_u2031_[i][j];
   }

   public int spr_u2513__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr┓﻿—﻿— */(sprhiea sprhiea) {
      int i;
      if (sprhiea.spr_u00B6__u2120_/* $VF was: spr¶℠ */() == sprcdea.spr_u2020_) {
         int j;
         for (int j2 = i = 0; j2 < 4; j2 = ++i) {
            for (int i1 = j = 0; i1 < 4; i1 = ++j) {
               if (this.spr_u2020_[j][i] == sprhiea) {
                  return j;
               }
            }
         }
      } else if (sprhiea.spr_u00B6__u2120_/* $VF was: spr¶℠ */() == sprcdea.spr_u201D_) {
         int k;
         for (int j1 = i = 0; j1 < 2; j1 = ++i) {
            for (int k1 = k = 0; k1 < 2; k1 = ++k) {
               if (this.spr_u2031_[k][i] == sprhiea) {
                  return k;
               }
            }
         }
      } else if (sprhiea.spr_u00B6__u2120_/* $VF was: spr¶℠ */() == sprcdea.spr_u203C_) {
         int l;
         for (int l1 = i = 0; l1 < 2; l1 = ++i) {
            for (int i2 = l = 0; i2 < 2; i2 = ++l) {
               if (this.spr_u2022_[l][i] == sprhiea) {
                  return l;
               }
            }
         }
      } else if (sprhiea.spr_u00B6__u2120_/* $VF was: spr¶℠ */() == sprcdea.spr_u2031_) {
         return 0;
      }

      return -100;
   }

   public void spr_u215B__u2120_/* $VF was: spr⅛℠ */(sprimea sprimea) {
      sprlgea sprlgea = sprimea.spr_u222E__u2121_/* $VF was: spr∮℡ */(this.spr_u00A9_, this.spr_u201C_ - 1);
      sprlgea sprlgeax = sprimea.spr_u222E__u2121_/* $VF was: spr∮℡ */(this.spr_u00A9_ - 1, this.spr_u201C_);
      switch (this.spr_u00AE_) {
         case 0:

            boolean flag = false;
            boolean flag1 = false;
            int i = 0;
            int j = 0;
            if (this.spr_u00A9_ > 0) {
               flag1 = true;
            }

            if (this.spr_u201C_ > 0) {
               flag = true;
            }

            int k;
            int l;
            if (!flag && !flag1) {
               k = 128;
               l = 128;
            } else {
               int i1;
               if (flag) {
                  for (int j10 = i1 = 0; j10 < 2; j10 = ++i1) {
                     sprhiea sprhieaxxxxxxx = sprlgea.spr_u2515__u2120_/* $VF was: spr┕℠ */(i1, 1);
                     sprhiea sprhieax = sprlgea.spr_u252C__u2120_/* $VF was: spr┬℠ */(i1, 1);

                     int j4;
                     for (int k10 = j4 = 0; k10 < 4; k10 = j4) {
                        i += sprhieaxxxxxxx.spr_u2587__u250F_/* $VF was: spr▇┏ */()[j4][3];
                        int[] aint10 = sprhieax.spr_u2587__u250F_/* $VF was: spr▇┏ */()[j4];
                        j4++;
                        j += aint10[3];
                     }
                  }
               }

               if (flag1) {
                  for (int l10 = i1 = 0; l10 < 2; l10 = ++i1) {
                     sprhiea sprhieaxxxxxxxxxx = sprlgeax.spr_u2515__u2120_/* $VF was: spr┕℠ */(1, i1);
                     sprhiea sprhieax = sprlgeax.spr_u252C__u2120_/* $VF was: spr┬℠ */(1, i1);

                     int k4;
                     for (int i11 = k4 = 0; i11 < 4; i11 = k4) {
                        i += sprhieaxxxxxxxxxx.spr_u2587__u250F_/* $VF was: spr▇┏ */()[3][k4];
                        j += sprhieax.spr_u2587__u250F_/* $VF was: spr▇┏ */()[3][k4++];
                     }
                  }
               }

               i1 = 2;
               if (flag) {
                  i1++;
               }

               if (flag1) {
                  i1++;
               }

               k = i + (1 << i1 - 1) >> i1;
               l = j + (1 << i1 - 1) >> i1;
            }

            int[][] aint = new int[4][4];

            int l3;
            int i4;
            for (int j11 = l3 = 0; j11 < 4; j11 = ++l3) {
               for (int k11 = i4 = 0; k11 < 4; k11 = i4) {
                  int[] aint8 = aint[i4];
                  i4++;
                  aint8[l3] = k;
               }
            }

            int[][] aint1 = new int[4][4];

            int l4;
            for (int l11 = i4 = 0; l11 < 4; l11 = ++i4) {
               for (int i12 = l4 = 0; i12 < 4; i12 = l4) {
                  int[] aint9 = aint1[l4];
                  l4++;
                  aint9[i4] = l;
               }
            }

            for (int j12 = i4 = 0; j12 < 2; j12 = ++i4) {
               for (int k12 = l4 = 0; k12 < 2; k12 = l4) {
                  sprhiea sprhieaxxxxxxxxxxx = this.spr_u2031_[l4][i4];
                  sprhiea sprhieax = this.spr_u2022_[l4][i4];
                  l4++;
                  sprhieaxxxxxxxxxxx.spr_u215D__u2122_/* $VF was: spr⅝™ */(aint);
                  sprhieax.spr_u215D__u2122_/* $VF was: spr⅝™ */(aint1);
               }
            }
            break;
         case 1:
            sprhiea[] asprhiea13 = new sprhiea[2];
            int l13 = 1;
            sprhiea[] asprhiea4 = asprhiea13;
            asprhiea13 = new sprhiea[2];
            l13 = 1;
            sprhiea[] asprhiea5 = asprhiea13;

            int i5;
            for (int i9 = i5 = 0; i9 < 2; i9 = i5) {
               asprhiea4[i5] = sprlgea.spr_u2515__u2120_/* $VF was: spr┕℠ */(i5, 1);
               int i13 = i5;
               sprhiea sprhieaxxxx = sprlgea.spr_u252C__u2120_/* $VF was: spr┬℠ */(i5, 1);
               i5++;
               asprhiea5[i13] = sprhieaxxxx;
            }

            int j5;
            for (int j9 = i5 = 0; j9 < 2; j9 = ++i5) {
               for (int k9 = j5 = 0; k9 < 2; k9 = j5) {
                  sprhiea sprhieax = this.spr_u2031_[i5][j5];
                  sprhiea sprhieax__local336_27 = this.spr_u2022_[i5][j5];
                  int[][] aint2 = new int[4][4];
                  int[][] aint3 = new int[4][4];

                  int k5;
                  int l5;
                  for (int l9 = k5 = 0; l9 < 4; l9 = ++k5) {
                     for (int i10 = l5 = 0; i10 < 4; i10 = l5) {
                        aint2[k5][l5] = asprhiea4[i5].spr_u3028__u2121_/* $VF was: spr〨℡ */(1)[k5][3];
                        int[] aint7 = aint3[k5];
                        int j13 = l5;
                        l13 = asprhiea5[i5].spr_u3028__u2121_/* $VF was: spr〨℡ */(1)[k5][3];
                        l5++;
                        aint7[j13] = l13;
                     }
                  }

                  sprhieax__local336_27.spr_u215D__u2122_/* $VF was: spr⅝™ */(aint2);
                  j5++;
                  sprhieax__local336_27.spr_u215D__u2122_/* $VF was: spr⅝™ */(aint3);
               }
            }
            break;
         case 2:
            sprhiea[] asprhiea12 = new sprhiea[2];
            int k13 = 1;
            sprhiea[] asprhiea6 = asprhiea12;
            asprhiea12 = new sprhiea[2];
            k13 = 1;
            sprhiea[] asprhiea7 = asprhiea12;

            int j1;
            for (int l7 = j1 = 0; l7 < 2; l7 = j1) {
               asprhiea6[j1] = sprlgeax.spr_u2515__u2120_/* $VF was: spr┕℠ */(1, j1);
               int l12 = j1;
               sprhiea sprhieaxxxxxxxxxxxx = sprlgeax.spr_u252C__u2120_/* $VF was: spr┬℠ */(1, j1);
               j1++;
               asprhiea7[l12] = sprhieaxxxxxxxxxxxx;
            }

            int k1;
            for (int i8 = j1 = 0; i8 < 2; i8 = ++j1) {
               for (int j8 = k1 = 0; j8 < 2; j8 = k1) {
                  sprhiea sprhieaxxxxxxxx = this.spr_u2031_[k1][j1];
                  sprhiea sprhieax = this.spr_u2022_[k1][j1];
                  int[][] aint4 = new int[4][4];
                  int[][] aint5 = new int[4][4];

                  int i6;
                  int j6;
                  for (int k8 = i6 = 0; k8 < 4; k8 = ++i6) {
                     for (int l8 = j6 = 0; l8 < 4; l8 = j6) {
                        aint4[j6][i6] = asprhiea6[j1].spr_u3028__u2121_/* $VF was: spr〨℡ */(2)[3][i6];
                        int[] aint6 = aint5[j6];
                        k13 = asprhiea7[j1].spr_u3028__u2121_/* $VF was: spr〨℡ */(2)[3][i6];
                        j6++;
                        aint6[i6] = k13;
                     }
                  }

                  sprhieaxxxxxxxx.spr_u215D__u2122_/* $VF was: spr⅝™ */(aint4);
                  k1++;
                  sprhieax.spr_u215D__u2122_/* $VF was: spr⅝™ */(aint5);
               }
            }
            break;
         case 3:
            sprlgea sprlgeaxx = sprimea.spr_u222E__u2121_/* $VF was: spr∮℡ */(this.spr_u00A9_ - 1, this.spr_u201C_ - 1);
            int l1 = sprlgeaxx.spr_u2515__u2120_/* $VF was: spr┕℠ */(1, 1).spr_u2587__u250F_/* $VF was: spr▇┏ */()[3][3];
            int i2 = sprlgeaxx.spr_u252C__u2120_/* $VF was: spr┬℠ */(1, 1).spr_u2587__u250F_/* $VF was: spr▇┏ */()[3][3];
            sprhiea[] asprhiea8 = new sprhiea[2];
            boolean flag2 = true;
            sprhiea[] asprhiea = asprhiea8;
            sprhiea[] asprhiea9 = new sprhiea[2];
            flag2 = true;
            sprhiea[] asprhiea2 = asprhiea9;
            sprhiea[] asprhiea10 = new sprhiea[2];
            flag2 = true;
            sprhiea[] asprhiea1 = asprhiea10;
            sprhiea[] asprhiea11 = new sprhiea[2];
            flag2 = true;
            sprhiea[] asprhiea3 = asprhiea11;

            int j2;
            for (int k6 = j2 = 0; k6 < 2; k6 = j2) {
               asprhiea[j2] = sprlgea.spr_u2515__u2120_/* $VF was: spr┕℠ */(j2, 1);
               asprhiea2[j2] = sprlgeax.spr_u2515__u2120_/* $VF was: spr┕℠ */(1, j2);
               asprhiea1[j2] = sprlgea.spr_u252C__u2120_/* $VF was: spr┬℠ */(j2, 1);
               int i14 = j2;
               sprhiea sprhieaxxxxxxxxx = sprlgeax.spr_u252C__u2120_/* $VF was: spr┬℠ */(1, j2);
               j2++;
               asprhiea3[i14] = sprhieaxxxxxxxxx;
            }

            int k2;
            for (int l6 = j2 = 0; l6 < 2; l6 = ++j2) {
               int l2;
               for (int i7 = k2 = 0; i7 < 4; i7 = ++k2) {
                  int i3;
                  for (int j7 = l2 = 0; j7 < 2; j7 = ++l2) {
                     for (int k7 = i3 = 0; k7 < 4; k7 = i3) {
                        int j3 = sprbkea.spr_u2031__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr‱﻿—﻿— */(
                           asprhiea2[j2].spr_u2587__u250F_/* $VF was: spr▇┏ */()[3][k2] + asprhiea[l2].spr_u2587__u250F_/* $VF was: spr▇┏ */()[i3][3] - l1, 255
                        );
                        this.spr_u2031_[l2][j2].spr_u215A__u2517_/* $VF was: spr⅚┗ */(i3, k2, j3);
                        int k3 = sprbkea.spr_u2031__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr‱﻿—﻿— */(
                           asprhiea3[j2].spr_u2587__u250F_/* $VF was: spr▇┏ */()[3][k2] + asprhiea1[l2].spr_u2587__u250F_/* $VF was: spr▇┏ */()[i3][3] - i2, 255
                        );
                        this.spr_u2022_[l2][j2].spr_u215A__u2517_/* $VF was: spr⅚┗ */(i3++, k2, k3);
                     }
                  }
               }
            }
            break;
         default:
            throw new AssertionError(new StringBuilder().insert(0, sprpnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("QZAZ%ewpa|faZxgJpc?5")).append(this.spr_u201D_).toString());
      }
   }

   public void spr_u2519__u2120_/* $VF was: spr┙℠ */(int i) {
      this.spr_u2026_ = i;
   }

   public sprhiea spr_u252C__u2120_/* $VF was: spr┬℠ */(int i, int j) {
      return this.spr_u2022_[i][j];
   }

   public int spr_u2153__u2120_/* $VF was: spr⅓℠ */() {
      return this.spr_u2026_;
   }

   public int spr_u2157__u2121_/* $VF was: spr⅗℡ */(sprhiea sprhiea) {
      int i;
      if (sprhiea.spr_u00B6__u2120_/* $VF was: spr¶℠ */() == sprcdea.spr_u2020_) {
         int j;
         for (int j2 = i = 0; j2 < 4; j2 = ++i) {
            for (int i1 = j = 0; i1 < 4; i1 = ++j) {
               if (this.spr_u2020_[j][i] == sprhiea) {
                  return i;
               }
            }
         }
      } else if (sprhiea.spr_u00B6__u2120_/* $VF was: spr¶℠ */() == sprcdea.spr_u201D_) {
         int k;
         for (int j1 = i = 0; j1 < 2; j1 = ++i) {
            for (int k1 = k = 0; k1 < 2; k1 = ++k) {
               if (this.spr_u2031_[k][i] == sprhiea) {
                  return i;
               }
            }
         }
      } else if (sprhiea.spr_u00B6__u2120_/* $VF was: spr¶℠ */() == sprcdea.spr_u203C_) {
         int l;
         for (int l1 = i = 0; l1 < 2; l1 = ++i) {
            for (int i2 = l = 0; i2 < 2; i2 = ++l) {
               if (this.spr_u2022_[l][i] == sprhiea) {
                  return i;
               }
            }
         }
      } else if (sprhiea.spr_u00B6__u2120_/* $VF was: spr¶℠ */() == sprcdea.spr_u2031_) {
         return 0;
      }

      return -100;
   }

   public void spr_u215E__u2122_/* $VF was: spr⅞™ */(sprimea sprimea) {
      sprlgea sprlgea = this;
      if (this.spr_u2506__u2120_/* $VF was: spr┆℠ */() != 4) {
         sprhiea sprhieaxxxxxx = sprlgea.spr_u2516__u2121_/* $VF was: spr┖℡ */();
         int i1 = sprimea.spr_u2592__u2121_/* $VF was: spr▒℡ */().spr_u2539__u2121_/* $VF was: spr┹℡ */()[this.spr_u2534__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr┴﻿—﻿— */()].spr_u2520__u2121_/* $VF was: spr┠℡ */();
         int j1 = sprimea.spr_u2592__u2121_/* $VF was: spr▒℡ */().spr_u2539__u2121_/* $VF was: spr┹℡ */()[this.spr_u2534__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr┴﻿—﻿— */()].spr_u21C7__u2121_/* $VF was: spr⇇℡ */();
         int[] aint1 = new int[16];
         int l4 = 1;
         int[] aint = aint1;
         int i3 = 1;
         aint[0] = sprhieaxxxxxx.spr_u222C__u2121_/* $VF was: spr∬℡ */()[0] * j1;

         for (int k = 1; i3 < 16; i3 = k) {
            int[] aint2 = sprhieaxxxxxx.spr_u222C__u2121_/* $VF was: spr∬℡ */();
            int k4 = k;
            l4 = aint2[k] * i1;
            k++;
            aint[k4] = l4;
         }

         sprhieaxxxxxx.spr_u3027__u2121_/* $VF was: spr〧℡ */(sprlmea.spr_u2339__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⌹﻿—﻿— */(aint));

         int l;
         int k1;
         for (int j3 = k1 = 0; j3 < 4; j3 = ++k1) {
            for (int k3 = l = 0; k3 < 4; k3 = l) {
               sprhiea sprhieax = sprlgea.spr_u2327__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⌧﻿—﻿— */(l, k1);
               int[] aint3 = sprhieaxxxxxx.spr_u2122__u2121_/* $VF was: spr™℡ */()[l];
               l++;
               sprhieax.spr_u21A0__u2120_/* $VF was: spr↠℠ */(sprimea, aint3[k1]);
            }
         }

         sprlgea.spr_u2512__u2121_/* $VF was: spr┒℡ */(sprimea);
         sprlgea.spr_u215B__u2120_/* $VF was: spr⅛℠ */(sprimea);

         for (int l3 = k1 = 0; l3 < 2; l3 = ++k1) {
            for (int i4 = l = 0; i4 < 2; i4 = l) {
               sprhiea sprhieax = sprlgea.spr_u2515__u2120_/* $VF was: spr┕℠ */(l, k1);
               sprhieax.spr_u21A0__u2120_/* $VF was: spr↠℠ */(sprimea, null);
               sprhiea sprhieaxx = sprlgea.spr_u252C__u2120_/* $VF was: spr┬℠ */(k1, l);
               l++;
               sprhieaxx.spr_u21A0__u2120_/* $VF was: spr↠℠ */(sprimea, null);
            }
         }

         sprlgea.spr_u2508__u2120_/* $VF was: spr┈℠ */();
      } else {
         int i;
         int j;
         for (int j4 = i = 0; j4 < 4; j4 = ++i) {
            for (int l1 = j = 0; l1 < 4; l1 = j) {
               sprhiea sprhieaxxx = sprlgea.spr_u2327__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⌧﻿—﻿— */(j, i);
               j++;
               sprhieaxxx.spr_u21A0__u2120_/* $VF was: spr↠℠ */(sprimea, null);
               sprhieaxxx.spr_u2122__u2122_/* $VF was: spr™™ */(sprimea);
               sprhieaxxx.spr_u2544__u2121_/* $VF was: spr╄℡ */();
            }
         }

         sprlgea.spr_u215B__u2120_/* $VF was: spr⅛℠ */(sprimea);

         for (int i2 = i = 0; i2 < 2; i2 = ++i) {
            for (int j2 = j = 0; j2 < 2; j2 = j) {
               sprhiea sprhieax = sprlgea.spr_u2515__u2120_/* $VF was: spr┕℠ */(j, i);
               j++;
               sprhieax.spr_u21A0__u2120_/* $VF was: spr↠℠ */(sprimea, null);
               sprhieax.spr_u2544__u2121_/* $VF was: spr╄℡ */();
            }
         }

         for (int k2 = i = 0; k2 < 2; k2 = ++i) {
            for (int l2 = j = 0; l2 < 2; l2 = j) {
               sprhiea sprhieaxxxxx = sprlgea.spr_u252C__u2120_/* $VF was: spr┬℠ */(j, i);
               j++;
               sprhieaxxxxx.spr_u21A0__u2120_/* $VF was: spr↠℠ */(sprimea, null);
               sprhieaxxxxx.spr_u2544__u2121_/* $VF was: spr╄℡ */();
            }
         }
      }
   }

   public boolean spr_u2440__u2121_/* $VF was: spr⑀℡ */() {
      return this.spr_u2019_;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public sprhiea spr_u233B__u2120_/* $VF was: spr⌻℠ */(int i, sprcdea sprcdea) {
      switch (sprudea.spr_u2031_[sprcdea.ordinal()]) {
         case 1:

            return this.spr_u2020_[i][3];
         case 2:
            return this.spr_u2031_[i][1];
         case 3:
            return this.spr_u2022_[i][1];
         case 4:
            return this.spr_u203C_;
         default:
            throw new IllegalArgumentException(new StringBuilder().insert(0, sprxll.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001254t 81:5np")).append(sprcdea).toString());
      }
   }

   public void spr_u222F__u2121_(com.spire.presentation.packages.sprimea arg0) throws java.io.IOException {
      com.spire.presentation.packages.sprlgea recoveredValue0 = this;
      int recoveredValue1 = ((com.spire.presentation.packages.sprlgea)(this)).spr_u2153__u2120_();
      if (recoveredValue1 <= 0) {
         int recoveredValue2 = ((com.spire.presentation.packages.sprlgea)(recoveredValue0)).spr_u2506__u2120_();
         if (recoveredValue2 == 4) {
            this.spr_u258C__u2120_((com.spire.presentation.packages.sprimea)(arg0), (boolean)(((0 & 1) != 0)));
            return;
         } else {
            this.spr_u258C__u2120_((com.spire.presentation.packages.sprimea)(arg0), (boolean)(((1 & 1) != 0)));
            return;
         }
      } else {
         int recoveredValue3 = ((com.spire.presentation.packages.sprlgea)(recoveredValue0)).spr_u2506__u2120_();
         if (recoveredValue3 == 4) {
            return;
         } else {
            recoveredValue0.spr_u2019_ = ((1 & 1) != 0);
            return;
         }
      }
   }

   public void spr_u2018__u2120_/* $VF was: spr‘℠ */(int i) {
      this.spr_u00B6_ = i;
   }

   public int spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() {
      return this.spr_u00A9_;
   }

   public void spr_u2512__u2121_/* $VF was: spr┒℡ */(sprimea sprimea) {
      sprlgea sprlgea = sprimea.spr_u222E__u2121_/* $VF was: spr∮℡ */(this.spr_u00A9_, this.spr_u201C_ - 1);
      sprlgea sprlgeax = sprimea.spr_u222E__u2121_/* $VF was: spr∮℡ */(this.spr_u00A9_ - 1, this.spr_u201C_);
      switch (this.spr_u201D_) {
         case 0:

            boolean flag = false;
            boolean flag1 = false;
            int i = 0;
            if (this.spr_u00A9_ > 0) {
               flag1 = true;
            }

            if (this.spr_u201C_ > 0) {
               flag = true;
            }

            int j;
            if (!flag && !flag1) {
               j = 128;
            } else {
               int k;
               if (flag) {
                  for (int j9 = k = 0; j9 < 4; j9 = ++k) {
                     sprhiea sprhieaxx = sprlgea.spr_u2327__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⌧﻿—﻿— */(k, 3);

                     int j3;
                     for (int k9 = j3 = 0; k9 < 4; k9 = j3) {
                        int[] aint6 = sprhieaxx.spr_u2587__u250F_/* $VF was: spr▇┏ */()[j3];
                        j3++;
                        i += aint6[3];
                     }
                  }
               }

               if (flag1) {
                  for (int l9 = k = 0; l9 < 4; l9 = ++k) {
                     sprhiea sprhieaxxxxxx = sprlgeax.spr_u2327__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⌧﻿—﻿— */(3, k);

                     int k3;
                     for (int i10 = k3 = 0; i10 < 4; i10 = k3) {
                        i += sprhieaxxxxxx.spr_u2587__u250F_/* $VF was: spr▇┏ */()[3][k3++];
                     }
                  }
               }

               k = 3;
               if (flag) {
                  k++;
               }

               if (flag1) {
                  k++;
               }

               j = i + (1 << k - 1) >> k;
            }

            int[][] aint = new int[4][4];

            int l2;
            int l3;
            for (int j10 = l2 = 0; j10 < 4; j10 = ++l2) {
               for (int k10 = l3 = 0; k10 < 4; k10 = l3) {
                  int[] aint5 = aint[l3];
                  l3++;
                  aint5[l2] = j;
               }
            }

            for (int l10 = l2 = 0; l10 < 4; l10 = ++l2) {
               for (int i11 = l3 = 0; i11 < 4; i11 = l3) {
                  sprhiea sprhieaxxxx = this.spr_u2020_[l3][l2];
                  l3++;
                  sprhieaxxxx.spr_u215D__u2122_/* $VF was: spr⅝™ */(aint);
               }
            }
            break;
         case 1:
            sprhiea[] asprhiea5 = new sprhiea[4];
            int j12 = 1;
            sprhiea[] asprhiea2 = asprhiea5;

            int i3;
            for (int i8 = i3 = 0; i8 < 4; i8 = i3) {
               int l11 = i3;
               sprhiea sprhiea = sprlgea.spr_u2327__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⌧﻿—﻿— */(i3, 3);
               i3++;
               asprhiea2[l11] = sprhiea;
            }

            int i4;
            for (int j8 = i3 = 0; j8 < 4; j8 = ++i3) {
               for (int k8 = i4 = 0; k8 < 4; k8 = i4) {
                  sprhiea sprhieaxxxxx = this.spr_u2020_[i4][i3];
                  int[][] aint1 = new int[4][4];

                  int j4;
                  int l4;
                  for (int l8 = j4 = 0; l8 < 4; l8 = ++j4) {
                     for (int i9 = l4 = 0; i9 < 4; i9 = l4) {
                        int[] aint4 = aint1[l4];
                        j12 = asprhiea2[i4].spr_u2590__u2121_/* $VF was: spr▐℡ */(2, false)[l4][3];
                        l4++;
                        aint4[j4] = j12;
                     }
                  }

                  i4++;
                  sprhieaxxxxx.spr_u215D__u2122_/* $VF was: spr⅝™ */(aint1);
               }
            }
            break;
         case 2:
            sprhiea[] asprhiea4 = new sprhiea[4];
            int i12 = 1;
            sprhiea[] asprhiea3 = asprhiea4;

            int l;
            for (int l6 = l = 0; l6 < 4; l6 = l) {
               int k11 = l;
               sprhiea sprhieax = sprlgeax.spr_u2327__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⌧﻿—﻿— */(3, l);
               l++;
               asprhiea3[k11] = sprhieax;
            }

            int i1;
            for (int i7 = l = 0; i7 < 4; i7 = ++l) {
               for (int j7 = i1 = 0; j7 < 4; j7 = i1) {
                  sprhiea sprhieaxxxxxxxx = this.spr_u2020_[i1][l];
                  int[][] aint2 = new int[4][4];

                  int k4;
                  int i5;
                  for (int k7 = k4 = 0; k7 < 4; k7 = ++k4) {
                     for (int l7 = i5 = 0; l7 < 4; l7 = i5) {
                        int[] aint3 = aint2[i5];
                        i12 = asprhiea3[l].spr_u2590__u2121_/* $VF was: spr▐℡ */(0, true)[3][k4];
                        i5++;
                        aint3[k4] = i12;
                     }
                  }

                  i1++;
                  sprhieaxxxxxxxx.spr_u215D__u2122_/* $VF was: spr⅝™ */(aint2);
               }
            }
            break;
         case 3:
            int j1 = sprimea.spr_u222E__u2121_/* $VF was: spr∮℡ */(this.spr_u00A9_ - 1, this.spr_u201C_ - 1).spr_u2327__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⌧﻿—﻿— */(3, 3).spr_u2587__u250F_/* $VF was: spr▇┏ */()[3][3];
            sprhiea[] asprhiea6 = new sprhiea[4];
            boolean flag2 = true;
            sprhiea[] asprhiea = asprhiea6;
            asprhiea6 = new sprhiea[4];
            flag2 = true;
            sprhiea[] asprhiea1 = asprhiea6;

            int k1;
            for (int j5 = k1 = 0; j5 < 4; j5 = k1) {
               int k12 = k1;
               sprhiea sprhieaxxx = sprlgea.spr_u2327__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⌧﻿—﻿— */(k1, 3);
               k1++;
               asprhiea[k12] = sprhieaxxx;
            }

            for (int k5 = k1 = 0; k5 < 4; k5 = k1) {
               int j11 = k1;
               sprhiea sprhieaxxxxxxx = sprlgeax.spr_u2327__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⌧﻿—﻿— */(3, k1);
               k1++;
               asprhiea1[j11] = sprhieaxxxxxxx;
            }

            int l1;
            for (int l5 = k1 = 0; l5 < 4; l5 = ++k1) {
               int i2;
               for (int i6 = l1 = 0; i6 < 4; i6 = ++l1) {
                  int j2;
                  for (int j6 = i2 = 0; j6 < 4; j6 = ++i2) {
                     for (int k6 = j2 = 0; k6 < 4; k6 = j2) {
                        int k2 = asprhiea1[k1].spr_u2587__u250F_/* $VF was: spr▇┏ */()[3][l1] + asprhiea[i2].spr_u2587__u250F_/* $VF was: spr▇┏ */()[j2][3] - j1;
                        this.spr_u2020_[i2][k1].spr_u215A__u2517_/* $VF was: spr⅚┗ */(j2++, l1, sprbkea.spr_u2031__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr‱﻿—﻿— */(k2, 255));
                     }
                  }
               }
            }
            break;
         default:
            System.out.println(new StringBuilder().insert(0, sprpnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("AJQJ5ug`qlvqJhwZl?5")).append(this.spr_u201D_).toString());
            System.exit(0);
      }
   }

   public sprhiea spr_u2516__u2121_/* $VF was: spr┖℡ */() {
      return this.spr_u203C_;
   }

   public void spr_u2580__u2121_/* $VF was: spr▀℡ */(int i) {
      this.spr_u2018_ = i;
   }

   public void spr_u201D__u2120_/* $VF was: spr”℠ */(int i) {
      this.spr_u201D_ = i;
   }

   @Override
   public String toString() {
      return new StringBuilder()
         .insert(0, sprxll.spr_u2156__u201C_/* $VF was: spr⅖“ */("(np"))
         .append(this.spr_u00A9_)
         .append(sprpnn.spr_u2156__u201C_/* $VF was: spr⅖“ */("l?5"))
         .append(this.spr_u201C_)
         .toString();
   }

   private void spr_u258C__u2120_(com.spire.presentation.packages.sprimea arg0, boolean arg1) throws java.io.IOException {
      if ((arg1 ? 1 : 0) == 0) {
         boolean recoveredValue0 = ((com.spire.presentation.packages.sprlgea)(this)).spr_u2019_;
         com.spire.presentation.packages.sprcdea recoveredValue1 = com.spire.presentation.packages.sprcdea.spr_u2020_;
         boolean recoveredValue2 = this.spr_u2102__u2121_((com.spire.presentation.packages.sprimea)(arg0), (int)(4), (com.spire.presentation.packages.sprcdea)(recoveredValue1), (boolean)(arg1));
         int recoveredValue3 = ((recoveredValue0 ? 1 : 0) | (recoveredValue2 ? 1 : 0));
         ((com.spire.presentation.packages.sprlgea)(this)).spr_u2019_ = ((recoveredValue3 & 1) != 0);
         boolean recoveredValue4 = ((com.spire.presentation.packages.sprlgea)(this)).spr_u2019_;
         com.spire.presentation.packages.sprcdea recoveredValue5 = com.spire.presentation.packages.sprcdea.spr_u201D_;
         boolean recoveredValue6 = this.spr_u2102__u2121_((com.spire.presentation.packages.sprimea)(arg0), (int)(2), (com.spire.presentation.packages.sprcdea)(recoveredValue5), (boolean)(((0 & 1) != 0)));
         int recoveredValue7 = ((recoveredValue4 ? 1 : 0) | (recoveredValue6 ? 1 : 0));
         ((com.spire.presentation.packages.sprlgea)(this)).spr_u2019_ = ((recoveredValue7 & 1) != 0);
         boolean recoveredValue8 = ((com.spire.presentation.packages.sprlgea)(this)).spr_u2019_;
         com.spire.presentation.packages.sprcdea recoveredValue9 = com.spire.presentation.packages.sprcdea.spr_u203C_;
         boolean recoveredValue10 = this.spr_u2102__u2121_((com.spire.presentation.packages.sprimea)(arg0), (int)(2), (com.spire.presentation.packages.sprcdea)(recoveredValue9), (boolean)(((0 & 1) != 0)));
         int recoveredValue11 = ((recoveredValue8 ? 1 : 0) | (recoveredValue10 ? 1 : 0));
         ((com.spire.presentation.packages.sprlgea)(this)).spr_u2019_ = ((recoveredValue11 & 1) != 0);
         boolean recoveredValue12 = ((com.spire.presentation.packages.sprlgea)(this)).spr_u2019_;
         if ((recoveredValue12 ? 1 : 0) != 0) {
            ((com.spire.presentation.packages.sprlgea)(this)).spr_u2019_ = ((0 & 1) != 0);
            return;
         } else {
            ((com.spire.presentation.packages.sprlgea)(this)).spr_u2019_ = ((1 & 1) != 0);
            return;
         }
      } else {
         com.spire.presentation.packages.sprcdea recoveredValue13 = com.spire.presentation.packages.sprcdea.spr_u2031_;
         boolean recoveredValue14 = this.spr_u2102__u2121_((com.spire.presentation.packages.sprimea)(arg0), (int)(1), (com.spire.presentation.packages.sprcdea)(recoveredValue13), (boolean)(((0 & 1) != 0)));
         ((com.spire.presentation.packages.sprlgea)(this)).spr_u2019_ = recoveredValue14;
         boolean recoveredValue15 = ((com.spire.presentation.packages.sprlgea)(this)).spr_u2019_;
         com.spire.presentation.packages.sprcdea recoveredValue16 = com.spire.presentation.packages.sprcdea.spr_u2020_;
         boolean recoveredValue17 = this.spr_u2102__u2121_((com.spire.presentation.packages.sprimea)(arg0), (int)(4), (com.spire.presentation.packages.sprcdea)(recoveredValue16), (boolean)(arg1));
         int recoveredValue18 = ((recoveredValue15 ? 1 : 0) | (recoveredValue17 ? 1 : 0));
         ((com.spire.presentation.packages.sprlgea)(this)).spr_u2019_ = ((recoveredValue18 & 1) != 0);
         boolean recoveredValue19 = ((com.spire.presentation.packages.sprlgea)(this)).spr_u2019_;
         com.spire.presentation.packages.sprcdea recoveredValue20 = com.spire.presentation.packages.sprcdea.spr_u201D_;
         boolean recoveredValue21 = this.spr_u2102__u2121_((com.spire.presentation.packages.sprimea)(arg0), (int)(2), (com.spire.presentation.packages.sprcdea)(recoveredValue20), (boolean)(((0 & 1) != 0)));
         int recoveredValue22 = ((recoveredValue19 ? 1 : 0) | (recoveredValue21 ? 1 : 0));
         ((com.spire.presentation.packages.sprlgea)(this)).spr_u2019_ = ((recoveredValue22 & 1) != 0);
         boolean recoveredValue23 = ((com.spire.presentation.packages.sprlgea)(this)).spr_u2019_;
         com.spire.presentation.packages.sprcdea recoveredValue24 = com.spire.presentation.packages.sprcdea.spr_u203C_;
         boolean recoveredValue25 = this.spr_u2102__u2121_((com.spire.presentation.packages.sprimea)(arg0), (int)(2), (com.spire.presentation.packages.sprcdea)(recoveredValue24), (boolean)(((0 & 1) != 0)));
         int recoveredValue26 = ((recoveredValue23 ? 1 : 0) | (recoveredValue25 ? 1 : 0));
         ((com.spire.presentation.packages.sprlgea)(this)).spr_u2019_ = ((recoveredValue26 & 1) != 0);
         boolean recoveredValue27 = ((com.spire.presentation.packages.sprlgea)(this)).spr_u2019_;
         if ((recoveredValue27 ? 1 : 0) != 0) {
            ((com.spire.presentation.packages.sprlgea)(this)).spr_u2019_ = ((0 & 1) != 0);
            return;
         } else {
            ((com.spire.presentation.packages.sprlgea)(this)).spr_u2019_ = ((1 & 1) != 0);
            return;
         }
      }
   }

   private boolean spr_u2102__u2121_(com.spire.presentation.packages.sprimea arg0, int arg1, com.spire.presentation.packages.sprcdea arg2, boolean arg3) throws java.io.IOException {
      com.spire.presentation.packages.sprlgea recoveredValue0 = this;
      int recoveredValue1 = 0;
      int recoveredValue2 = 0;
      int recoveredValue3 = (int)(recoveredValue1);
      int recoveredValue4 = (int)(recoveredValue2);
      int recoveredValue5 = (int)(0);
      looprecoveredValue6: while (true) {
         if (recoveredValue5 >= arg1) {
            return ((recoveredValue3 & 1) != 0);
         } else {
            int recoveredValue7 = 0;
            int recoveredValue8 = (int)(recoveredValue3);
            int recoveredValue9 = (int)(recoveredValue7);
            int recoveredValue10 = (int)(0);
            looprecoveredValue11: while (true) {
               if (recoveredValue10 >= arg1) {
                  int recoveredValue12 = recoveredValue4 + (1);
                  int recoveredValue13 = (int)(recoveredValue8);
                  int recoveredValue14 = (int)(recoveredValue12);
                  int recoveredValue15 = (int)(recoveredValue12);
                  recoveredValue3 = recoveredValue13;
                  recoveredValue4 = recoveredValue14;
                  recoveredValue5 = recoveredValue15;
                  continue looprecoveredValue6;
               } else {
                  int recoveredValue16 = 0;
                  int recoveredValue17 = 0;
                  int recoveredValue18 = 0;
                  com.spire.presentation.packages.sprhiea recoveredValue19 = ((com.spire.presentation.packages.sprlgea)(recoveredValue0)).spr_u2122__u2120_((com.spire.presentation.packages.sprcdea)(arg2), (int)(recoveredValue9), (int)(recoveredValue4));
                  com.spire.presentation.packages.sprhiea recoveredValue20 = recoveredValue19;
                  com.spire.presentation.packages.sprhiea recoveredValue21 = ((com.spire.presentation.packages.sprimea)(arg0)).spr_u3180__u2121_((com.spire.presentation.packages.sprhiea)(recoveredValue20), (com.spire.presentation.packages.sprcdea)(arg2));
                  com.spire.presentation.packages.sprhiea recoveredValue22 = recoveredValue21;
                  com.spire.presentation.packages.sprhiea recoveredValue23 = ((com.spire.presentation.packages.sprimea)(arg0)).spr_u215A__u2122_((com.spire.presentation.packages.sprhiea)(recoveredValue20), (com.spire.presentation.packages.sprcdea)(arg2));
                  com.spire.presentation.packages.sprhiea recoveredValue24 = recoveredValue23;
                  boolean recoveredValue25 = ((com.spire.presentation.packages.sprhiea)(recoveredValue22)).spr_u2519__u2121_();
                  if ((recoveredValue25 ? 1 : 0) == 0) {
                     int recoveredValue26 = (recoveredValue18 + recoveredValue16);
                     int recoveredValue27 = recoveredValue26;
                     boolean recoveredValue28 = ((com.spire.presentation.packages.sprhiea)(recoveredValue24)).spr_u2519__u2121_();
                     if ((recoveredValue28 ? 1 : 0) == 0) {
                        int recoveredValue29 = (recoveredValue27 + recoveredValue17);
                        int recoveredValue30 = recoveredValue29;
                        com.spire.presentation.packages.sprvfea recoveredValue31 = ((com.spire.presentation.packages.sprimea)(arg0)).spr_u2594__u2121_();
                        int[][][][] recoveredValue32 = ((com.spire.presentation.packages.sprimea)(arg0)).spr_u250B__u2121_();
                        int recoveredValue33 = com.spire.presentation.packages.sprhiea.spr_u253A__u2121_((com.spire.presentation.packages.sprcdea)(arg2), (boolean)(arg3));
                        ((com.spire.presentation.packages.sprhiea)(recoveredValue20)).spr_uFEFF__u2014__u2120_((com.spire.presentation.packages.sprvfea)(recoveredValue31), (int[][][][])(recoveredValue32), (int)(recoveredValue30), (int)(recoveredValue33), (boolean)(arg3));
                        int recoveredValue34 = recoveredValue9 + (1);
                        boolean recoveredValue35 = ((com.spire.presentation.packages.sprhiea)(recoveredValue20)).spr_u2519__u2121_();
                        int recoveredValue36 = (recoveredValue8 | (recoveredValue35 ? 1 : 0));
                        int recoveredValue37 = recoveredValue36;
                        int recoveredValue38 = (int)(recoveredValue37);
                        int recoveredValue39 = (int)(recoveredValue34);
                        int recoveredValue40 = (int)(recoveredValue34);
                        recoveredValue8 = recoveredValue38;
                        recoveredValue9 = recoveredValue39;
                        recoveredValue10 = recoveredValue40;
                        continue looprecoveredValue11;
                     } else {
                        int recoveredValue41 = 1;
                        int recoveredValue42 = (recoveredValue27 + recoveredValue41);
                        int recoveredValue43 = recoveredValue42;
                        com.spire.presentation.packages.sprvfea recoveredValue44 = ((com.spire.presentation.packages.sprimea)(arg0)).spr_u2594__u2121_();
                        int[][][][] recoveredValue45 = ((com.spire.presentation.packages.sprimea)(arg0)).spr_u250B__u2121_();
                        int recoveredValue46 = com.spire.presentation.packages.sprhiea.spr_u253A__u2121_((com.spire.presentation.packages.sprcdea)(arg2), (boolean)(arg3));
                        ((com.spire.presentation.packages.sprhiea)(recoveredValue20)).spr_uFEFF__u2014__u2120_((com.spire.presentation.packages.sprvfea)(recoveredValue44), (int[][][][])(recoveredValue45), (int)(recoveredValue43), (int)(recoveredValue46), (boolean)(arg3));
                        int recoveredValue47 = recoveredValue9 + (1);
                        boolean recoveredValue48 = ((com.spire.presentation.packages.sprhiea)(recoveredValue20)).spr_u2519__u2121_();
                        int recoveredValue49 = (recoveredValue8 | (recoveredValue48 ? 1 : 0));
                        int recoveredValue50 = recoveredValue49;
                        int recoveredValue51 = (int)(recoveredValue50);
                        int recoveredValue52 = (int)(recoveredValue47);
                        int recoveredValue53 = (int)(recoveredValue47);
                        recoveredValue8 = recoveredValue51;
                        recoveredValue9 = recoveredValue52;
                        recoveredValue10 = recoveredValue53;
                        continue looprecoveredValue11;
                     }
                  } else {
                     int recoveredValue54 = 1;
                     int recoveredValue55 = (recoveredValue18 + recoveredValue54);
                     int recoveredValue56 = recoveredValue55;
                     boolean recoveredValue57 = ((com.spire.presentation.packages.sprhiea)(recoveredValue24)).spr_u2519__u2121_();
                     if ((recoveredValue57 ? 1 : 0) == 0) {
                        int recoveredValue58 = (recoveredValue56 + recoveredValue17);
                        int recoveredValue59 = recoveredValue58;
                        com.spire.presentation.packages.sprvfea recoveredValue60 = ((com.spire.presentation.packages.sprimea)(arg0)).spr_u2594__u2121_();
                        int[][][][] recoveredValue61 = ((com.spire.presentation.packages.sprimea)(arg0)).spr_u250B__u2121_();
                        int recoveredValue62 = com.spire.presentation.packages.sprhiea.spr_u253A__u2121_((com.spire.presentation.packages.sprcdea)(arg2), (boolean)(arg3));
                        ((com.spire.presentation.packages.sprhiea)(recoveredValue20)).spr_uFEFF__u2014__u2120_((com.spire.presentation.packages.sprvfea)(recoveredValue60), (int[][][][])(recoveredValue61), (int)(recoveredValue59), (int)(recoveredValue62), (boolean)(arg3));
                        int recoveredValue63 = recoveredValue9 + (1);
                        boolean recoveredValue64 = ((com.spire.presentation.packages.sprhiea)(recoveredValue20)).spr_u2519__u2121_();
                        int recoveredValue65 = (recoveredValue8 | (recoveredValue64 ? 1 : 0));
                        int recoveredValue66 = recoveredValue65;
                        int recoveredValue67 = (int)(recoveredValue66);
                        int recoveredValue68 = (int)(recoveredValue63);
                        int recoveredValue69 = (int)(recoveredValue63);
                        recoveredValue8 = recoveredValue67;
                        recoveredValue9 = recoveredValue68;
                        recoveredValue10 = recoveredValue69;
                        continue looprecoveredValue11;
                     } else {
                        int recoveredValue70 = 1;
                        int recoveredValue71 = (recoveredValue56 + recoveredValue70);
                        int recoveredValue72 = recoveredValue71;
                        com.spire.presentation.packages.sprvfea recoveredValue73 = ((com.spire.presentation.packages.sprimea)(arg0)).spr_u2594__u2121_();
                        int[][][][] recoveredValue74 = ((com.spire.presentation.packages.sprimea)(arg0)).spr_u250B__u2121_();
                        int recoveredValue75 = com.spire.presentation.packages.sprhiea.spr_u253A__u2121_((com.spire.presentation.packages.sprcdea)(arg2), (boolean)(arg3));
                        ((com.spire.presentation.packages.sprhiea)(recoveredValue20)).spr_uFEFF__u2014__u2120_((com.spire.presentation.packages.sprvfea)(recoveredValue73), (int[][][][])(recoveredValue74), (int)(recoveredValue72), (int)(recoveredValue75), (boolean)(arg3));
                        int recoveredValue76 = recoveredValue9 + (1);
                        boolean recoveredValue77 = ((com.spire.presentation.packages.sprhiea)(recoveredValue20)).spr_u2519__u2121_();
                        int recoveredValue78 = (recoveredValue8 | (recoveredValue77 ? 1 : 0));
                        int recoveredValue79 = recoveredValue78;
                        int recoveredValue80 = (int)(recoveredValue79);
                        int recoveredValue81 = (int)(recoveredValue76);
                        int recoveredValue82 = (int)(recoveredValue76);
                        recoveredValue8 = recoveredValue80;
                        recoveredValue9 = recoveredValue81;
                        recoveredValue10 = recoveredValue82;
                        continue looprecoveredValue11;
                     }
                  }
               }
            }
         }
      }
   }
}
