package com.spire.presentation.packages;

import java.security.SecureRandom;

public class sprjta extends sprnra {
   private int spr_u203C_;
   private int[][] spr_u2031_;

   public sprula spr_u250A__u2046_/* $VF was: spr┊⁆ */(sprula sprula) {
      if (!(sprula instanceof sprsma)) {
         throw new ArithmeticException(sprqap.spr_u2156__u201C_/* $VF was: spr⅖“ */("FkSz_|\u0010gC.^aD.TkVg^kT._xU|\u0010Iv&\u0002'"));
      }

      if (sprula.spr_u2031_ != this.spr_u2020_ + this.spr_u201D_) {
         throw new ArithmeticException(sprudy.spr_u2156__u201C_/* $VF was: spr⅖“ */("4\u00046\u0006,\tx\f1\u00125\u0000,\u00020"));
      }

      int[] aint = ((sprsma)sprula).spr_u252D__u2046_/* $VF was: spr┭⁆ */();
      int[] aint2 = new int[this.spr_u201D_ + 31 >>> 5];
      boolean flag = true;
      int[] aint1 = aint2;
      int i = this.spr_u201D_ >> 5;
      int j = this.spr_u201D_ & 31;

      int k;
      for (int i3 = k = 0; i3 < this.spr_u201D_; i3 = ++k) {
         int l = aint[k >> 5] >>> (k & 31) & 1;
         int i1 = i;
         int l1;
         if (j == 0) {
            for (i3 = l1 = 0; i3 < this.spr_u203C_; i3 = l1) {
               int l2 = this.spr_u2031_[k][l1] & aint[i1];
               l1++;
               i3 = l ^ l2;
               i1++;
               l = i3;
            }
         } else {
            int j1 = 0;

            int k1;
            for (int j2 = k1 = 0; j2 < this.spr_u203C_ - 1; j2 = k1) {
               j1 = aint[i1] >>> j | aint[++i1] << 32 - j;
               int j3 = this.spr_u2031_[k][k1];
               k1++;
               l ^= j3 & j1;
            }

            i3 = aint[i1] >>> j;
            i1++;
            j1 = i3;
            if (i1 < aint.length) {
               j1 |= aint[i1] << 32 - j;
            }

            l ^= this.spr_u2031_[k][this.spr_u203C_ - 1] & j1;
         }

         l1 = 0;

         int i2;
         for (int k2 = i2 = 0; k2 < 32; k2 = i2) {
            l1 ^= l & 1;
            i2++;
            l >>>= 1;
         }

         if (l1 == 1) {
            aint1[k >> 5] = aint1[k >> 5] | 1 << (k & 31);
         }
      }

      return new sprsma(aint1, this.spr_u201D_);
   }

   public sprnra spr_u2557__u2046_/* $VF was: spr╗⁆ */() {
      int[][] aint = new int[this.spr_u2020_][this.spr_u201D_ + 31 >>> 5];

      int i;
      int j;
      for (int i2 = i = 0; i2 < this.spr_u201D_; i2 = ++i) {
         for (int l1 = j = 0; l1 < this.spr_u2020_; l1 = ++j) {
            int k = j >>> 5;
            int l = j & 31;
            int i1 = this.spr_u2031_[i][k] >>> l & 1;
            int j1 = i >>> 5;
            int k1 = i & 31;
            if (i1 == 1) {
               aint[j][j1] = aint[j][j1] | 1 << k1;
            }
         }
      }

      return new sprjta(this.spr_u201D_, aint);
   }

   public double spr_u2595__u2046_/* $VF was: spr▕⁆ */() {
      double d0 = 0.0;
      double d1 = 0.0;
      int i;
      int j;
      if ((i = this.spr_u2020_ & 31) == 0) {
         j = this.spr_u203C_;
      } else {
         j = this.spr_u203C_ - 1;
      }

      int k;
      for (int i3 = k = 0; i3 < this.spr_u201D_; i3 = ++k) {
         int l;
         for (int j2 = l = 0; j2 < j; j2 = ++l) {
            int i1 = this.spr_u2031_[k][l];

            int j1;
            for (int k2 = j1 = 0; k2 < 32; k2 = j1) {
               int k1 = i1 >>> j1 & 1;
               d0 += k1;
               j1++;
               d1++;
            }
         }

         l = this.spr_u2031_[k][this.spr_u203C_ - 1];

         int l1;
         for (int l2 = l1 = 0; l2 < i; l2 = l1) {
            int i2 = l >>> l1 & 1;
            d0 += i2;
            l1++;
            d1++;
         }
      }

      return d0 / d1;
   }

   public sprnra spr_u257A__u2046_/* $VF was: spr╺⁆ */(sprkqa sprkqa) {
      int[] aint;
      if ((aint = sprkqa.spr_u322F__u20E0__u2021_/* $VF was: spr㈯⃠‡ */()).length != this.spr_u201D_) {
         throw new ArithmeticException(sprqap.spr_u2156__u201C_/* $VF was: spr⅖“ */("bU`WzX.]gCcQzSf"));
      }

      int[][] aint3 = new int[this.spr_u201D_][];
      boolean flag = true;
      int[][] aint1 = aint3;

      int i;
      for (int j = i = this.spr_u201D_ - 1; j >= 0; j = i) {
         int k = i;
         int[] aint2 = sprhva.spr_u2247__u2021_/* $VF was: spr≇‡ */(this.spr_u2031_[aint[i]]);
         i--;
         aint1[k] = aint2;
      }

      return new sprjta(this.spr_u201D_, aint1);
   }

   public int[] spr_u2501__u2046_/* $VF was: spr━⁆ */(int i) {
      return this.spr_u2031_[i];
   }

   @Override
   public sprula spr_u203C__u2046_/* $VF was: spr‼⁆ */(sprula sprula) {
      if (!(sprula instanceof sprsma)) {
         throw new ArithmeticException(
            sprudy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017=\u0002,\u000e*A1\u0012x\u000f7\u0015x\u0005=\u00071\u000f=\u0005x\u000e.\u0004*A\u001f'pSq")
         );
      }

      if (sprula.spr_u2031_ != this.spr_u201D_) {
         throw new ArithmeticException(sprqap.spr_u2156__u201C_/* $VF was: spr⅖“ */("bU`WzX.]gCcQzSf"));
      }

      int[] aint = ((sprsma)sprula).spr_u252D__u2046_/* $VF was: spr┭⁆ */();
      int[] aint2 = new int[this.spr_u203C_];
      boolean flag = true;
      int[] aint1 = aint2;
      int i = this.spr_u201D_ >> 5;
      int j = 1 << (this.spr_u201D_ & 31);
      int k = 0;

      int l;
      for (int l2 = l = 0; l2 < i; l2 = ++l) {
         byte b0 = 1;

         do {
            int j1;
            if ((aint[l] & b0) != 0) {
               for (int k1 = j1 = 0; k1 < this.spr_u203C_; k1 = j1) {
                  int i2 = j1;
                  int i3 = aint1[j1] ^ this.spr_u2031_[k][j1];
                  j1++;
                  aint1[i2] = i3;
               }
            }

            k++;
         } while ((b0 <<= 1) != 0);
      }

      for (int b2 = 1; b2 != j; b2 <<= 1) {
         int i1;
         if ((aint[i] & b2) != 0) {
            for (int l1 = i1 = 0; l1 < this.spr_u203C_; l1 = i1) {
               int j2 = i1;
               int k2 = aint1[i1] ^ this.spr_u2031_[k][i1];
               i1++;
               aint1[j2] = k2;
            }
         }

         k++;
      }

      return new sprsma(aint1, this.spr_u2020_);
   }

   

   public sprjta spr_u2159__u2046_/* $VF was: spr⅙⁆ */() {
      if (this.spr_u2020_ <= this.spr_u201D_) {
         throw new ArithmeticException(sprqap.spr_u2156__u201C_/* $VF was: spr⅖“ */("k]~Dw\u0010}El]oD|Yv"));
      }

      int i = this.spr_u201D_ + 31 >> 5;
      int[][] aint = new int[this.spr_u201D_][i];
      int j;
      if ((j = (1 << (this.spr_u201D_ & 31)) - 1) == 0) {
         j = -1;
      }

      int k;
      for (int l = k = this.spr_u201D_ - 1; l >= 0; l = k) {
         System.arraycopy(this.spr_u2031_[k], 0, aint[k], 0, i);
         int[] aint1 = aint[k];
         int i1 = i - 1;
         int j1 = aint1[i - 1] & j;
         k--;
         aint1[i1] = j1;
      }

      return new sprjta(this.spr_u201D_, aint);
   }

   public int spr_u2031__u2013_/* $VF was: spr‱– */() {
      return this.spr_u203C_;
   }

   public int[][] spr_u2592__u2046_/* $VF was: spr▒⁆ */() {
      return this.spr_u2031_;
   }

   public com.spire.presentation.packages.sprjta spr_u3180__u2046_() {
      int recoveredValue0 = ((com.spire.presentation.packages.sprnra)(this)).spr_u2020_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprnra)(this)).spr_u201D_;
      int recoveredValue2 = (recoveredValue0 + recoveredValue1);
      int recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprjta recoveredValue6 = new com.spire.presentation.packages.sprjta((int)((((com.spire.presentation.packages.sprnra)(this)).spr_u201D_)), (int)(recoveredValue3));
      com.spire.presentation.packages.sprjta recoveredValue7 = recoveredValue6;
      int recoveredValue8 = ((com.spire.presentation.packages.sprnra)(this)).spr_u201D_;
      int recoveredValue9 = (recoveredValue8 - 1);
      int recoveredValue10 = ((com.spire.presentation.packages.sprnra)(this)).spr_u2020_;
      int recoveredValue11 = (recoveredValue9 + recoveredValue10);
      int recoveredValue12 = recoveredValue11;
      int recoveredValue13 = ((com.spire.presentation.packages.sprnra)(this)).spr_u201D_;
      int recoveredValue14 = (recoveredValue13 - 1);
      int recoveredValue15 = recoveredValue14;
      int recoveredValue16 = (int)(recoveredValue12);
      int recoveredValue17 = (int)(recoveredValue15);
      int recoveredValue18 = (int)(recoveredValue14);
      looprecoveredValue19: while (true) {
         if (recoveredValue18 < 0) {
            return (com.spire.presentation.packages.sprjta)(recoveredValue7);
         } else {
            int[][] recoveredValue20 = ((com.spire.presentation.packages.sprjta)(this)).spr_u2031_;
            int[] recoveredValue21 = recoveredValue20[recoveredValue17];
            int[][] recoveredValue22 = ((com.spire.presentation.packages.sprjta)(recoveredValue7)).spr_u2031_;
            int[] recoveredValue23 = recoveredValue22[recoveredValue17];
            int recoveredValue24 = ((com.spire.presentation.packages.sprjta)(this)).spr_u203C_;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue21), (int)(0), (java.lang.Object)(recoveredValue23), (int)(0), (int)(recoveredValue24));
            int[][] recoveredValue25 = ((com.spire.presentation.packages.sprjta)(recoveredValue7)).spr_u2031_;
            int[] recoveredValue26 = recoveredValue25[recoveredValue17];
            int recoveredValue27 = (recoveredValue16 >> 5);
            int recoveredValue28 = recoveredValue26[recoveredValue27];
            int recoveredValue29 = (recoveredValue16 & 31);
            int recoveredValue30 = (1 << recoveredValue29);
            int recoveredValue31 = (recoveredValue28 | recoveredValue30);
            int recoveredValue32 = recoveredValue17 + (-1);
            recoveredValue26[recoveredValue27] = recoveredValue31;
            int recoveredValue33 = recoveredValue16 + (-1);
            int recoveredValue34 = (int)(recoveredValue33);
            int recoveredValue35 = (int)(recoveredValue32);
            int recoveredValue36 = (int)(recoveredValue32);
            recoveredValue16 = recoveredValue34;
            recoveredValue17 = recoveredValue35;
            recoveredValue18 = recoveredValue36;
            continue looprecoveredValue19;
         }
      }
   }

   @Override
   public boolean equals(Object object) {
      if (!(object instanceof sprjta)) {
         return false;
      }

      sprjta sprjta = (sprjta)object;
      if (this.spr_u201D_ == sprjta.spr_u201D_ && this.spr_u2020_ == sprjta.spr_u2020_ && this.spr_u203C_ == sprjta.spr_u203C_) {
         int i;
         for (int j = i = 0; j < this.spr_u201D_; j = ++i) {
            if (!sprhva.spr_u2529__u2020_/* $VF was: spr┩† */(this.spr_u2031_[i], sprjta.spr_u2031_[i])) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   @Override
   public com.spire.presentation.packages.sprnra spr_u257F__u2046_(com.spire.presentation.packages.sprnra arg0) {
      boolean recoveredValue0 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprjta);
      if (!((recoveredValue0 ? 1 : 0) != 0)) {
         java.lang.ArithmeticException recoveredValue4 = new java.lang.ArithmeticException((java.lang.String)((com.spire.presentation.packages.sprqap.spr_u2156__u201C_((java.lang.String)(("]oD|Yv\u0010gC.^aD.TkVg^kT._xU|\u0010Iv&\u0002'"))))));
         throw recoveredValue4;
      }
      int recoveredValue5 = ((com.spire.presentation.packages.sprnra)(arg0)).spr_u201D_;
      int recoveredValue6 = ((com.spire.presentation.packages.sprnra)(this)).spr_u2020_;
      if (!(recoveredValue5 == recoveredValue6)) {
         java.lang.ArithmeticException recoveredValue10 = new java.lang.ArithmeticException((java.lang.String)((com.spire.presentation.packages.sprudy.spr_u2156__u201C_((java.lang.String)(("4\u00046\u0006,\tx\f1\u00125\u0000,\u00020"))))));
         throw recoveredValue10;
      }
      com.spire.presentation.packages.sprjta recoveredValue11 = (com.spire.presentation.packages.sprjta)((java.lang.Object)(arg0));
      com.spire.presentation.packages.sprjta recoveredValue12 = recoveredValue11;
      com.spire.presentation.packages.sprjta recoveredValue16 = new com.spire.presentation.packages.sprjta((int)((((com.spire.presentation.packages.sprnra)(this)).spr_u201D_)), (int)((((com.spire.presentation.packages.sprnra)(arg0)).spr_u2020_)));
      com.spire.presentation.packages.sprjta recoveredValue17 = recoveredValue16;
      int recoveredValue18 = ((com.spire.presentation.packages.sprnra)(this)).spr_u2020_;
      int recoveredValue19 = (recoveredValue18 & 31);
      int recoveredValue20 = recoveredValue19;
      if (recoveredValue19 != 0) {
         int recoveredValue21 = ((com.spire.presentation.packages.sprjta)(this)).spr_u203C_;
         int recoveredValue22 = (recoveredValue21 - 1);
         int recoveredValue23 = recoveredValue22;
         int recoveredValue24 = 0;
         int recoveredValue25 = (int)(recoveredValue24);
         int recoveredValue26 = (int)(0);
         looprecoveredValue27: while (true) {
            int recoveredValue28 = ((com.spire.presentation.packages.sprnra)(this)).spr_u201D_;
            if (recoveredValue26 >= recoveredValue28) {
               return (com.spire.presentation.packages.sprnra)(recoveredValue17);
            } else {
               int recoveredValue29 = 0;
               int recoveredValue30 = 0;
               int recoveredValue31 = (int)(recoveredValue29);
               int recoveredValue32 = (int)(recoveredValue30);
               int recoveredValue33 = (int)(0);
               looprecoveredValue34: while (true) {
                  if (recoveredValue33 >= recoveredValue23) {
                     int[][] recoveredValue35 = ((com.spire.presentation.packages.sprjta)(this)).spr_u2031_;
                     int[] recoveredValue36 = recoveredValue35[recoveredValue25];
                     int recoveredValue37 = ((com.spire.presentation.packages.sprjta)(this)).spr_u203C_;
                     int recoveredValue38 = (recoveredValue37 - 1);
                     int recoveredValue39 = recoveredValue36[recoveredValue38];
                     int recoveredValue40 = recoveredValue39;
                     int recoveredValue41 = 0;
                     int recoveredValue42 = (int)(recoveredValue31);
                     int recoveredValue43 = (int)(recoveredValue41);
                     int recoveredValue44 = (int)(0);
                     looprecoveredValue45: while (true) {
                        if (recoveredValue44 >= recoveredValue20) {
                           int recoveredValue46 = recoveredValue25 + (1);
                           int recoveredValue47 = (int)(recoveredValue46);
                           int recoveredValue48 = (int)(recoveredValue46);
                           recoveredValue25 = recoveredValue47;
                           recoveredValue26 = recoveredValue48;
                           continue looprecoveredValue27;
                        } else {
                           int recoveredValue49 = (1 << recoveredValue43);
                           int recoveredValue50 = (recoveredValue40 & recoveredValue49);
                           int recoveredValue51 = recoveredValue50;
                           if (recoveredValue50 == 0) {
                              int recoveredValue52 = recoveredValue42 + (1);
                              int recoveredValue53 = recoveredValue43 + (1);
                              int recoveredValue54 = (int)(recoveredValue52);
                              int recoveredValue55 = (int)(recoveredValue53);
                              int recoveredValue56 = (int)(recoveredValue53);
                              recoveredValue42 = recoveredValue54;
                              recoveredValue43 = recoveredValue55;
                              recoveredValue44 = recoveredValue56;
                              continue looprecoveredValue45;
                           } else {
                              int recoveredValue57 = 0;
                              int recoveredValue58 = (int)(recoveredValue57);
                              int recoveredValue59 = (int)(0);
                              looprecoveredValue60: while (true) {
                                 int recoveredValue61 = ((com.spire.presentation.packages.sprjta)(recoveredValue12)).spr_u203C_;
                                 if (recoveredValue59 >= recoveredValue61) {
                                    int recoveredValue62 = recoveredValue42 + (1);
                                    int recoveredValue63 = recoveredValue43 + (1);
                                    int recoveredValue64 = (int)(recoveredValue62);
                                    int recoveredValue65 = (int)(recoveredValue63);
                                    int recoveredValue66 = (int)(recoveredValue63);
                                    recoveredValue42 = recoveredValue64;
                                    recoveredValue43 = recoveredValue65;
                                    recoveredValue44 = recoveredValue66;
                                    continue looprecoveredValue45;
                                 } else {
                                    int[][] recoveredValue67 = ((com.spire.presentation.packages.sprjta)(recoveredValue17)).spr_u2031_;
                                    int[] recoveredValue68 = recoveredValue67[recoveredValue25];
                                    int recoveredValue69 = recoveredValue68[recoveredValue58];
                                    int[][] recoveredValue70 = ((com.spire.presentation.packages.sprjta)(recoveredValue12)).spr_u2031_;
                                    int[] recoveredValue71 = recoveredValue70[recoveredValue42];
                                    int recoveredValue72 = recoveredValue71[recoveredValue58];
                                    int recoveredValue73 = (recoveredValue69 ^ recoveredValue72);
                                    int recoveredValue74 = recoveredValue58 + (1);
                                    recoveredValue68[recoveredValue58] = recoveredValue73;
                                    int recoveredValue75 = (int)(recoveredValue74);
                                    int recoveredValue76 = (int)(recoveredValue74);
                                    recoveredValue58 = recoveredValue75;
                                    recoveredValue59 = recoveredValue76;
                                    continue looprecoveredValue60;
                                 }
                              }
                           }
                        }
                     }
                  } else {
                     int[][] recoveredValue77 = ((com.spire.presentation.packages.sprjta)(this)).spr_u2031_;
                     int[] recoveredValue78 = recoveredValue77[recoveredValue25];
                     int recoveredValue79 = recoveredValue78[recoveredValue32];
                     int recoveredValue80 = recoveredValue79;
                     int recoveredValue81 = 0;
                     int recoveredValue82 = (int)(recoveredValue31);
                     int recoveredValue83 = (int)(recoveredValue81);
                     int recoveredValue84 = (int)(0);
                     looprecoveredValue85: while (true) {
                        if (recoveredValue84 >= 32) {
                           int recoveredValue86 = recoveredValue32 + (1);
                           int recoveredValue87 = (int)(recoveredValue82);
                           int recoveredValue88 = (int)(recoveredValue86);
                           int recoveredValue89 = (int)(recoveredValue86);
                           recoveredValue31 = recoveredValue87;
                           recoveredValue32 = recoveredValue88;
                           recoveredValue33 = recoveredValue89;
                           continue looprecoveredValue34;
                        } else {
                           int recoveredValue90 = (1 << recoveredValue83);
                           int recoveredValue91 = (recoveredValue80 & recoveredValue90);
                           int recoveredValue92 = recoveredValue91;
                           if (recoveredValue91 == 0) {
                              int recoveredValue93 = recoveredValue82 + (1);
                              int recoveredValue94 = recoveredValue83 + (1);
                              int recoveredValue95 = (int)(recoveredValue93);
                              int recoveredValue96 = (int)(recoveredValue94);
                              int recoveredValue97 = (int)(recoveredValue94);
                              recoveredValue82 = recoveredValue95;
                              recoveredValue83 = recoveredValue96;
                              recoveredValue84 = recoveredValue97;
                              continue looprecoveredValue85;
                           } else {
                              int recoveredValue98 = 0;
                              int recoveredValue99 = (int)(recoveredValue98);
                              int recoveredValue100 = (int)(0);
                              looprecoveredValue101: while (true) {
                                 int recoveredValue102 = ((com.spire.presentation.packages.sprjta)(recoveredValue12)).spr_u203C_;
                                 if (recoveredValue100 >= recoveredValue102) {
                                    int recoveredValue103 = recoveredValue82 + (1);
                                    int recoveredValue104 = recoveredValue83 + (1);
                                    int recoveredValue105 = (int)(recoveredValue103);
                                    int recoveredValue106 = (int)(recoveredValue104);
                                    int recoveredValue107 = (int)(recoveredValue104);
                                    recoveredValue82 = recoveredValue105;
                                    recoveredValue83 = recoveredValue106;
                                    recoveredValue84 = recoveredValue107;
                                    continue looprecoveredValue85;
                                 } else {
                                    int[][] recoveredValue108 = ((com.spire.presentation.packages.sprjta)(recoveredValue17)).spr_u2031_;
                                    int[] recoveredValue109 = recoveredValue108[recoveredValue25];
                                    int recoveredValue110 = recoveredValue109[recoveredValue99];
                                    int[][] recoveredValue111 = ((com.spire.presentation.packages.sprjta)(recoveredValue12)).spr_u2031_;
                                    int[] recoveredValue112 = recoveredValue111[recoveredValue82];
                                    int recoveredValue113 = recoveredValue112[recoveredValue99];
                                    int recoveredValue114 = (recoveredValue110 ^ recoveredValue113);
                                    int recoveredValue115 = recoveredValue99 + (1);
                                    recoveredValue109[recoveredValue99] = recoveredValue114;
                                    int recoveredValue116 = (int)(recoveredValue115);
                                    int recoveredValue117 = (int)(recoveredValue115);
                                    recoveredValue99 = recoveredValue116;
                                    recoveredValue100 = recoveredValue117;
                                    continue looprecoveredValue101;
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      } else {
         int recoveredValue118 = ((com.spire.presentation.packages.sprjta)(this)).spr_u203C_;
         int recoveredValue119 = recoveredValue118;
         int recoveredValue120 = 0;
         int recoveredValue121 = (int)(recoveredValue120);
         int recoveredValue122 = (int)(0);
         looprecoveredValue123: while (true) {
            int recoveredValue124 = ((com.spire.presentation.packages.sprnra)(this)).spr_u201D_;
            if (recoveredValue122 >= recoveredValue124) {
               return (com.spire.presentation.packages.sprnra)(recoveredValue17);
            } else {
               int recoveredValue125 = 0;
               int recoveredValue126 = 0;
               int recoveredValue127 = (int)(recoveredValue125);
               int recoveredValue128 = (int)(recoveredValue126);
               int recoveredValue129 = (int)(0);
               looprecoveredValue130: while (true) {
                  if (recoveredValue129 >= recoveredValue119) {
                     int[][] recoveredValue131 = ((com.spire.presentation.packages.sprjta)(this)).spr_u2031_;
                     int[] recoveredValue132 = recoveredValue131[recoveredValue121];
                     int recoveredValue133 = ((com.spire.presentation.packages.sprjta)(this)).spr_u203C_;
                     int recoveredValue134 = (recoveredValue133 - 1);
                     int recoveredValue135 = recoveredValue132[recoveredValue134];
                     int recoveredValue136 = recoveredValue135;
                     int recoveredValue137 = 0;
                     int recoveredValue138 = (int)(recoveredValue127);
                     int recoveredValue139 = (int)(recoveredValue137);
                     int recoveredValue140 = (int)(0);
                     looprecoveredValue141: while (true) {
                        if (recoveredValue140 >= recoveredValue20) {
                           int recoveredValue142 = recoveredValue121 + (1);
                           int recoveredValue143 = (int)(recoveredValue142);
                           int recoveredValue144 = (int)(recoveredValue142);
                           recoveredValue121 = recoveredValue143;
                           recoveredValue122 = recoveredValue144;
                           continue looprecoveredValue123;
                        } else {
                           int recoveredValue145 = (1 << recoveredValue139);
                           int recoveredValue146 = (recoveredValue136 & recoveredValue145);
                           int recoveredValue147 = recoveredValue146;
                           if (recoveredValue146 == 0) {
                              int recoveredValue148 = recoveredValue138 + (1);
                              int recoveredValue149 = recoveredValue139 + (1);
                              int recoveredValue150 = (int)(recoveredValue148);
                              int recoveredValue151 = (int)(recoveredValue149);
                              int recoveredValue152 = (int)(recoveredValue149);
                              recoveredValue138 = recoveredValue150;
                              recoveredValue139 = recoveredValue151;
                              recoveredValue140 = recoveredValue152;
                              continue looprecoveredValue141;
                           } else {
                              int recoveredValue153 = 0;
                              int recoveredValue154 = (int)(recoveredValue153);
                              int recoveredValue155 = (int)(0);
                              looprecoveredValue156: while (true) {
                                 int recoveredValue157 = ((com.spire.presentation.packages.sprjta)(recoveredValue12)).spr_u203C_;
                                 if (recoveredValue155 >= recoveredValue157) {
                                    int recoveredValue158 = recoveredValue138 + (1);
                                    int recoveredValue159 = recoveredValue139 + (1);
                                    int recoveredValue160 = (int)(recoveredValue158);
                                    int recoveredValue161 = (int)(recoveredValue159);
                                    int recoveredValue162 = (int)(recoveredValue159);
                                    recoveredValue138 = recoveredValue160;
                                    recoveredValue139 = recoveredValue161;
                                    recoveredValue140 = recoveredValue162;
                                    continue looprecoveredValue141;
                                 } else {
                                    int[][] recoveredValue163 = ((com.spire.presentation.packages.sprjta)(recoveredValue17)).spr_u2031_;
                                    int[] recoveredValue164 = recoveredValue163[recoveredValue121];
                                    int recoveredValue165 = recoveredValue164[recoveredValue154];
                                    int[][] recoveredValue166 = ((com.spire.presentation.packages.sprjta)(recoveredValue12)).spr_u2031_;
                                    int[] recoveredValue167 = recoveredValue166[recoveredValue138];
                                    int recoveredValue168 = recoveredValue167[recoveredValue154];
                                    int recoveredValue169 = (recoveredValue165 ^ recoveredValue168);
                                    int recoveredValue170 = recoveredValue154 + (1);
                                    recoveredValue164[recoveredValue154] = recoveredValue169;
                                    int recoveredValue171 = (int)(recoveredValue170);
                                    int recoveredValue172 = (int)(recoveredValue170);
                                    recoveredValue154 = recoveredValue171;
                                    recoveredValue155 = recoveredValue172;
                                    continue looprecoveredValue156;
                                 }
                              }
                           }
                        }
                     }
                  } else {
                     int[][] recoveredValue173 = ((com.spire.presentation.packages.sprjta)(this)).spr_u2031_;
                     int[] recoveredValue174 = recoveredValue173[recoveredValue121];
                     int recoveredValue175 = recoveredValue174[recoveredValue128];
                     int recoveredValue176 = recoveredValue175;
                     int recoveredValue177 = 0;
                     int recoveredValue178 = (int)(recoveredValue127);
                     int recoveredValue179 = (int)(recoveredValue177);
                     int recoveredValue180 = (int)(0);
                     looprecoveredValue181: while (true) {
                        if (recoveredValue180 >= 32) {
                           int recoveredValue182 = recoveredValue128 + (1);
                           int recoveredValue183 = (int)(recoveredValue178);
                           int recoveredValue184 = (int)(recoveredValue182);
                           int recoveredValue185 = (int)(recoveredValue182);
                           recoveredValue127 = recoveredValue183;
                           recoveredValue128 = recoveredValue184;
                           recoveredValue129 = recoveredValue185;
                           continue looprecoveredValue130;
                        } else {
                           int recoveredValue186 = (1 << recoveredValue179);
                           int recoveredValue187 = (recoveredValue176 & recoveredValue186);
                           int recoveredValue188 = recoveredValue187;
                           if (recoveredValue187 == 0) {
                              int recoveredValue189 = recoveredValue178 + (1);
                              int recoveredValue190 = recoveredValue179 + (1);
                              int recoveredValue191 = (int)(recoveredValue189);
                              int recoveredValue192 = (int)(recoveredValue190);
                              int recoveredValue193 = (int)(recoveredValue190);
                              recoveredValue178 = recoveredValue191;
                              recoveredValue179 = recoveredValue192;
                              recoveredValue180 = recoveredValue193;
                              continue looprecoveredValue181;
                           } else {
                              int recoveredValue194 = 0;
                              int recoveredValue195 = (int)(recoveredValue194);
                              int recoveredValue196 = (int)(0);
                              looprecoveredValue197: while (true) {
                                 int recoveredValue198 = ((com.spire.presentation.packages.sprjta)(recoveredValue12)).spr_u203C_;
                                 if (recoveredValue196 >= recoveredValue198) {
                                    int recoveredValue199 = recoveredValue178 + (1);
                                    int recoveredValue200 = recoveredValue179 + (1);
                                    int recoveredValue201 = (int)(recoveredValue199);
                                    int recoveredValue202 = (int)(recoveredValue200);
                                    int recoveredValue203 = (int)(recoveredValue200);
                                    recoveredValue178 = recoveredValue201;
                                    recoveredValue179 = recoveredValue202;
                                    recoveredValue180 = recoveredValue203;
                                    continue looprecoveredValue181;
                                 } else {
                                    int[][] recoveredValue204 = ((com.spire.presentation.packages.sprjta)(recoveredValue17)).spr_u2031_;
                                    int[] recoveredValue205 = recoveredValue204[recoveredValue121];
                                    int recoveredValue206 = recoveredValue205[recoveredValue195];
                                    int[][] recoveredValue207 = ((com.spire.presentation.packages.sprjta)(recoveredValue12)).spr_u2031_;
                                    int[] recoveredValue208 = recoveredValue207[recoveredValue178];
                                    int recoveredValue209 = recoveredValue208[recoveredValue195];
                                    int recoveredValue210 = (recoveredValue206 ^ recoveredValue209);
                                    int recoveredValue211 = recoveredValue195 + (1);
                                    recoveredValue205[recoveredValue195] = recoveredValue210;
                                    int recoveredValue212 = (int)(recoveredValue211);
                                    int recoveredValue213 = (int)(recoveredValue211);
                                    recoveredValue195 = recoveredValue212;
                                    recoveredValue196 = recoveredValue213;
                                    continue looprecoveredValue197;
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   @Override
   public String toString() {
      int i;
      int j;
      if ((i = this.spr_u2020_ & 31) == 0) {
         j = this.spr_u203C_;
      } else {
         j = this.spr_u203C_ - 1;
      }

      StringBuffer stringbuffer = new StringBuffer();

      int k;
      for (int k2 = k = 0; k2 < this.spr_u201D_; k2 = k) {
         stringbuffer.append(k + ": ");
         int l = 0;

         for (int l1 = l; l1 < j; l1 = l) {
            int i1 = this.spr_u2031_[k][l];

            int j1;
            for (int i2 = j1 = 0; i2 < 32; i2 = ++j1) {
               if ((i1 >>> j1 & 1) == 0) {
                  stringbuffer.append('0');
               } else {
                  stringbuffer.append('1');
               }
            }

            l++;
            stringbuffer.append(' ');
         }

         l = this.spr_u2031_[k][this.spr_u203C_ - 1];

         int k1;
         for (int j2 = k1 = 0; j2 < i; j2 = ++k1) {
            if ((l >>> k1 & 1) == 0) {
               stringbuffer.append('0');
            } else {
               stringbuffer.append('1');
            }
         }

         k++;
         stringbuffer.append('\n');
      }

      return stringbuffer.toString();
   }

   

   @Override
   public com.spire.presentation.packages.sprnra spr_u2590__u2020_(com.spire.presentation.packages.sprkqa arg0) {
      int[] recoveredValue0 = ((com.spire.presentation.packages.sprkqa)(arg0)).spr_u322F__u20E0__u2021_();
      int[] recoveredValue1 = recoveredValue0;
      int recoveredValue2 = recoveredValue0.length;
      int recoveredValue3 = ((com.spire.presentation.packages.sprnra)(this)).spr_u2020_;
      if (!(recoveredValue2 == recoveredValue3)) {
         java.lang.ArithmeticException recoveredValue7 = new java.lang.ArithmeticException((java.lang.String)((com.spire.presentation.packages.sprqap.spr_u2156__u201C_((java.lang.String)(("bU`WzX.]gCcQzSf"))))));
         throw recoveredValue7;
      }
      com.spire.presentation.packages.sprjta recoveredValue11 = new com.spire.presentation.packages.sprjta((int)((((com.spire.presentation.packages.sprnra)(this)).spr_u201D_)), (int)((((com.spire.presentation.packages.sprnra)(this)).spr_u2020_)));
      com.spire.presentation.packages.sprjta recoveredValue12 = recoveredValue11;
      int recoveredValue13 = ((com.spire.presentation.packages.sprnra)(this)).spr_u2020_;
      int recoveredValue14 = (recoveredValue13 - 1);
      int recoveredValue15 = recoveredValue14;
      int recoveredValue16 = (int)(recoveredValue15);
      int recoveredValue17 = (int)(recoveredValue14);
      looprecoveredValue18: while (true) {
         if (recoveredValue17 < 0) {
            return (com.spire.presentation.packages.sprnra)(recoveredValue12);
         } else {
            int recoveredValue19 = (recoveredValue16 >>> 5);
            int recoveredValue20 = recoveredValue19;
            int recoveredValue21 = (recoveredValue16 & 31);
            int recoveredValue22 = recoveredValue21;
            int recoveredValue23 = recoveredValue1[recoveredValue16];
            int recoveredValue24 = (recoveredValue23 >>> 5);
            int recoveredValue25 = recoveredValue24;
            int recoveredValue26 = recoveredValue1[recoveredValue16];
            int recoveredValue27 = (recoveredValue26 & 31);
            int recoveredValue28 = recoveredValue27;
            int recoveredValue29 = ((com.spire.presentation.packages.sprnra)(this)).spr_u201D_;
            int recoveredValue30 = (recoveredValue29 - 1);
            int recoveredValue31 = recoveredValue30;
            int recoveredValue32 = (int)(recoveredValue31);
            int recoveredValue33 = (int)(recoveredValue30);
            looprecoveredValue34: while (true) {
               if (recoveredValue33 < 0) {
                  int recoveredValue35 = recoveredValue16 + (-1);
                  int recoveredValue36 = (int)(recoveredValue35);
                  int recoveredValue37 = (int)(recoveredValue35);
                  recoveredValue16 = recoveredValue36;
                  recoveredValue17 = recoveredValue37;
                  continue looprecoveredValue18;
               } else {
                  int[][] recoveredValue38 = ((com.spire.presentation.packages.sprjta)(recoveredValue12)).spr_u2031_;
                  int[] recoveredValue39 = recoveredValue38[recoveredValue32];
                  int recoveredValue40 = recoveredValue39[recoveredValue20];
                  int[][] recoveredValue41 = ((com.spire.presentation.packages.sprjta)(this)).spr_u2031_;
                  int[] recoveredValue42 = recoveredValue41[recoveredValue32];
                  int recoveredValue43 = recoveredValue42[recoveredValue25];
                  int recoveredValue44 = (recoveredValue43 >>> recoveredValue28);
                  int recoveredValue45 = (recoveredValue44 & 1);
                  int recoveredValue46 = (recoveredValue45 << recoveredValue22);
                  int recoveredValue47 = (recoveredValue40 | recoveredValue46);
                  int recoveredValue48 = recoveredValue32 + (-1);
                  recoveredValue39[recoveredValue20] = recoveredValue47;
                  int recoveredValue49 = (int)(recoveredValue48);
                  int recoveredValue50 = (int)(recoveredValue48);
                  recoveredValue32 = recoveredValue49;
                  recoveredValue33 = recoveredValue50;
                  continue looprecoveredValue34;
               }
            }
         }
      }
   }

   public com.spire.presentation.packages.sprjta spr_u257C__u2046_() {
      int recoveredValue0 = ((com.spire.presentation.packages.sprnra)(this)).spr_u2020_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprnra)(this)).spr_u201D_;
      if (!(recoveredValue0 > recoveredValue1)) {
         java.lang.ArithmeticException recoveredValue5 = new java.lang.ArithmeticException((java.lang.String)((com.spire.presentation.packages.sprudy.spr_u2156__u201C_((java.lang.String)(("=\f(\u0015!A+\u0014:\f9\u0015*\b "))))));
         throw recoveredValue5;
      }
      int recoveredValue6 = ((com.spire.presentation.packages.sprnra)(this)).spr_u201D_;
      int recoveredValue7 = (recoveredValue6 >> 5);
      int recoveredValue8 = recoveredValue7;
      int recoveredValue9 = ((com.spire.presentation.packages.sprnra)(this)).spr_u201D_;
      int recoveredValue10 = (recoveredValue9 & 31);
      int recoveredValue11 = recoveredValue10;
      com.spire.presentation.packages.sprjta recoveredValue17 = new com.spire.presentation.packages.sprjta((int)((((com.spire.presentation.packages.sprnra)(this)).spr_u201D_)), (int)((((((com.spire.presentation.packages.sprnra)(this)).spr_u2020_) - (((com.spire.presentation.packages.sprnra)(this)).spr_u201D_)))));
      com.spire.presentation.packages.sprjta recoveredValue18 = recoveredValue17;
      int recoveredValue19 = ((com.spire.presentation.packages.sprnra)(this)).spr_u201D_;
      int recoveredValue20 = (recoveredValue19 - 1);
      int recoveredValue21 = recoveredValue20;
      int recoveredValue22 = (int)(recoveredValue21);
      int recoveredValue23 = (int)(recoveredValue20);
      looprecoveredValue24: while (true) {
         if (recoveredValue23 < 0) {
            return (com.spire.presentation.packages.sprjta)(recoveredValue18);
         } else {
            if (recoveredValue11 == 0) {
               int[][] recoveredValue25 = ((com.spire.presentation.packages.sprjta)(this)).spr_u2031_;
               int[] recoveredValue26 = recoveredValue25[recoveredValue22];
               int[][] recoveredValue27 = ((com.spire.presentation.packages.sprjta)(recoveredValue18)).spr_u2031_;
               int[] recoveredValue28 = recoveredValue27[recoveredValue22];
               int recoveredValue29 = ((com.spire.presentation.packages.sprjta)(recoveredValue18)).spr_u203C_;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue26), (int)(recoveredValue8), (java.lang.Object)(recoveredValue28), (int)(0), (int)(recoveredValue29));
               int recoveredValue30 = recoveredValue22 + (-1);
               int recoveredValue31 = (int)(recoveredValue30);
               int recoveredValue32 = (int)(recoveredValue30);
               recoveredValue22 = recoveredValue31;
               recoveredValue23 = recoveredValue32;
               continue looprecoveredValue24;
            } else {
               int recoveredValue33 = recoveredValue8;
               int recoveredValue34 = 0;
               int recoveredValue35 = (int)(recoveredValue33);
               int recoveredValue36 = (int)(recoveredValue34);
               int recoveredValue37 = (int)(0);
               looprecoveredValue38: while (true) {
                  int recoveredValue39 = ((com.spire.presentation.packages.sprjta)(recoveredValue18)).spr_u203C_;
                  int recoveredValue40 = (recoveredValue39 - 1);
                  if (recoveredValue37 >= recoveredValue40) {
                     int[][] recoveredValue41 = ((com.spire.presentation.packages.sprjta)(recoveredValue18)).spr_u2031_;
                     int[] recoveredValue42 = recoveredValue41[recoveredValue22];
                     int recoveredValue43 = ((com.spire.presentation.packages.sprjta)(recoveredValue18)).spr_u203C_;
                     int recoveredValue44 = (recoveredValue43 - 1);
                     int[][] recoveredValue45 = ((com.spire.presentation.packages.sprjta)(this)).spr_u2031_;
                     int[] recoveredValue46 = recoveredValue45[recoveredValue22];
                     int recoveredValue47 = recoveredValue46[recoveredValue35];
                     int recoveredValue48 = (recoveredValue47 >>> recoveredValue11);
                     int recoveredValue49 = recoveredValue35 + (1);
                     recoveredValue42[recoveredValue44] = recoveredValue48;
                     int recoveredValue50 = ((com.spire.presentation.packages.sprjta)(this)).spr_u203C_;
                     if (recoveredValue49 >= recoveredValue50) {
                        int recoveredValue51 = recoveredValue22 + (-1);
                        int recoveredValue52 = (int)(recoveredValue51);
                        int recoveredValue53 = (int)(recoveredValue51);
                        recoveredValue22 = recoveredValue52;
                        recoveredValue23 = recoveredValue53;
                        continue looprecoveredValue24;
                     } else {
                        int[][] recoveredValue54 = ((com.spire.presentation.packages.sprjta)(recoveredValue18)).spr_u2031_;
                        int[] recoveredValue55 = recoveredValue54[recoveredValue22];
                        int recoveredValue56 = ((com.spire.presentation.packages.sprjta)(recoveredValue18)).spr_u203C_;
                        int recoveredValue57 = (recoveredValue56 - 1);
                        int recoveredValue58 = recoveredValue55[recoveredValue57];
                        int[][] recoveredValue59 = ((com.spire.presentation.packages.sprjta)(this)).spr_u2031_;
                        int[] recoveredValue60 = recoveredValue59[recoveredValue22];
                        int recoveredValue61 = recoveredValue60[recoveredValue49];
                        int recoveredValue62 = (32 - recoveredValue11);
                        int recoveredValue63 = (recoveredValue61 << recoveredValue62);
                        int recoveredValue64 = (recoveredValue58 | recoveredValue63);
                        recoveredValue55[recoveredValue57] = recoveredValue64;
                        int recoveredValue65 = recoveredValue22 + (-1);
                        int recoveredValue66 = (int)(recoveredValue65);
                        int recoveredValue67 = (int)(recoveredValue65);
                        recoveredValue22 = recoveredValue66;
                        recoveredValue23 = recoveredValue67;
                        continue looprecoveredValue24;
                     }
                  } else {
                     int[][] recoveredValue68 = ((com.spire.presentation.packages.sprjta)(recoveredValue18)).spr_u2031_;
                     int[] recoveredValue69 = recoveredValue68[recoveredValue22];
                     int[][] recoveredValue70 = ((com.spire.presentation.packages.sprjta)(this)).spr_u2031_;
                     int[] recoveredValue71 = recoveredValue70[recoveredValue22];
                     int recoveredValue72 = recoveredValue71[recoveredValue35];
                     int recoveredValue73 = (recoveredValue72 >>> recoveredValue11);
                     int recoveredValue74 = recoveredValue35 + (1);
                     int[][] recoveredValue75 = ((com.spire.presentation.packages.sprjta)(this)).spr_u2031_;
                     int[] recoveredValue76 = recoveredValue75[recoveredValue22];
                     int recoveredValue77 = recoveredValue76[recoveredValue74];
                     int recoveredValue78 = (32 - recoveredValue11);
                     int recoveredValue79 = (recoveredValue77 << recoveredValue78);
                     int recoveredValue80 = (recoveredValue73 | recoveredValue79);
                     int recoveredValue81 = recoveredValue36 + (1);
                     recoveredValue69[recoveredValue36] = recoveredValue80;
                     int recoveredValue82 = (int)(recoveredValue74);
                     int recoveredValue83 = (int)(recoveredValue81);
                     int recoveredValue84 = (int)(recoveredValue81);
                     recoveredValue35 = recoveredValue82;
                     recoveredValue36 = recoveredValue83;
                     recoveredValue37 = recoveredValue84;
                     continue looprecoveredValue38;
                  }
               }
            }
         }
      }
   }

   

   @Override
   public boolean spr_u21AE_/* $VF was: spr↮ */() {
      int i;
      int j;
      for (int l = i = 0; l < this.spr_u201D_; l = ++i) {
         for (int k = j = 0; k < this.spr_u203C_; k = ++j) {
            if (this.spr_u2031_[i][j] != 0) {
               return false;
            }
         }
      }

      return true;
   }

   public sprula spr_u2031__u2046_/* $VF was: spr‱⁆ */(sprula sprula) {
      if (!(sprula instanceof sprsma)) {
         throw new ArithmeticException(sprqap.spr_u2156__u201C_/* $VF was: spr⅖“ */("FkSz_|\u0010gC.^aD.TkVg^kT._xU|\u0010Iv&\u0002'"));
      }

      if (sprula.spr_u2031_ != this.spr_u201D_) {
         throw new ArithmeticException(sprudy.spr_u2156__u201C_/* $VF was: spr⅖“ */("4\u00046\u0006,\tx\f1\u00125\u0000,\u00020"));
      }

      int[] aint = ((sprsma)sprula).spr_u252D__u2046_/* $VF was: spr┭⁆ */();
      int[] aint2 = new int[this.spr_u201D_ + this.spr_u2020_ + 31 >>> 5];
      boolean flag = true;
      int[] aint1 = aint2;
      int i = this.spr_u201D_ >>> 5;
      int j = 0;

      int k;
      for (int i3 = k = 0; i3 < i; i3 = ++k) {
         byte b0 = 1;

         do {
            if ((aint[k] & b0) != 0) {
               int l;
               for (int l1 = l = 0; l1 < this.spr_u203C_; l1 = l) {
                  int j2 = l;
                  int j3 = aint1[l] ^ this.spr_u2031_[j][l];
                  l++;
                  aint1[j2] = j3;
               }

               l = this.spr_u2020_ + j >>> 5;
               int i1 = this.spr_u2020_ + j & 31;
               aint1[l] |= 1 << i1;
            }

            j++;
         } while ((b0 <<= 1) != 0);
      }

      k = 1 << (this.spr_u201D_ & 31);

      byte b1;
      for (byte b2 = b1 = 1; b2 != k; b2 = b1 <<= 1) {
         if ((aint[i] & b1) != 0) {
            int j1;
            for (int i2 = j1 = 0; i2 < this.spr_u203C_; i2 = j1) {
               int k2 = j1;
               int l2 = aint1[j1] ^ this.spr_u2031_[j][j1];
               j1++;
               aint1[k2] = l2;
            }

            j1 = this.spr_u2020_ + j >>> 5;
            int k1 = this.spr_u2020_ + j & 31;
            aint1[j1] |= 1 << k1;
         }

         j++;
      }

      return new sprsma(aint1, this.spr_u201D_ + this.spr_u2020_);
   }

   @Override
   public byte[] spr_u2018_/* $VF was: spr‘ */() {
      int i = (this.spr_u2020_ + 7 >>> 3) * this.spr_u201D_;
      i += 8;
      byte[] abyte1 = new byte[i];
      boolean flag = true;
      byte[] abyte = abyte1;
      sprpoa.spr_u2534__u2020_/* $VF was: spr┴† */(this.spr_u201D_, abyte, 0);
      sprpoa.spr_u2534__u2020_/* $VF was: spr┴† */(this.spr_u2020_, abyte, 4);
      int j = this.spr_u2020_ >>> 5;
      int k = this.spr_u2020_ & 31;
      int l = 8;

      int i1;
      for (int k1 = i1 = 0; k1 < this.spr_u201D_; k1 = ++i1) {
         int j1;
         for (k1 = j1 = 0; k1 < j; k1 = j1) {
            k1 = this.spr_u2031_[i1][j1];
            j1++;
            sprpoa.spr_u2534__u2020_/* $VF was: spr┴† */(k1, abyte, l);
            l += 4;
         }

         for (int b1 = 0; b1 < k; b1 += 8) {
            int l1 = l++;
            byte b2 = (byte)(this.spr_u2031_[i1][j] >>> b1 & 0xFF);
            b1 += 8;
            abyte[l1] = b2;
         }
      }

      return abyte;
   }

   @Override
   public sprnra spr_u2586__u2021_/* $VF was: spr▆‡ */() {
      if (this.spr_u201D_ != this.spr_u2020_) {
         throw new ArithmeticException(sprqap.spr_u2156__u201C_/* $VF was: spr⅖“ */("CQzBgH.Y}\u0010`_z\u0010g^xU|DgRbU "));
      }

      int[][] aint = new int[this.spr_u201D_][this.spr_u203C_];

      int i;
      for (int j3 = i = this.spr_u201D_ - 1; j3 >= 0; j3 = i) {
         int k3 = i;
         int[] aint3 = sprhva.spr_u2247__u2021_/* $VF was: spr≇‡ */(this.spr_u2031_[i]);
         i--;
         aint[k3] = aint3;
      }

      int[][] aint1 = new int[this.spr_u201D_][this.spr_u203C_];

      int j;
      for (int i2 = j = this.spr_u201D_ - 1; i2 >= 0; i2 = j) {
         int k = j >> 5;
         int l = j & 31;
         int[] aint2 = aint1[j];
         int i3 = 1 << l;
         j--;
         aint2[k] = i3;
      }

      for (int j2 = j = 0; j2 < this.spr_u201D_; j2 = ++j) {
         int j1 = j >> 5;
         int k1 = 1 << (j & 31);
         if ((aint[j][j1] & k1) == 0) {
            boolean flag = false;

            int i1;
            for (int k2 = i1 = j + 1; k2 < this.spr_u201D_; k2 = ++i1) {
               if ((aint[i1][j1] & k1) != 0) {
                  flag = true;
                  spr_u252E__u2046_/* $VF was: spr┮⁆ */(aint, j, i1);
                  spr_u252E__u2046_/* $VF was: spr┮⁆ */(aint1, j, i1);
                  i1 = this.spr_u201D_;
               }
            }

            if (!flag) {
               throw new ArithmeticException(sprudy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015\u0000,\u00131\u0019x\b+A6\u000e,A1\u000f.\u0004*\u00151\u00034\u0004v"));
            }
         }

         int l1;
         for (int l2 = l1 = this.spr_u201D_ - 1; l2 >= 0; l2 = --l1) {
            if (l1 != j && (aint[l1][j1] & k1) != 0) {
               spr_u233A__u2042_/* $VF was: spr⌺⁂ */(aint[j], aint[l1], j1);
               spr_u233A__u2042_/* $VF was: spr⌺⁂ */(aint1[j], aint1[l1], 0);
            }
         }
      }

      return new sprjta(this.spr_u2020_, aint1);
   }

   

   public com.spire.presentation.packages.sprjta spr_u233E__u2046_() {
      com.spire.presentation.packages.sprjta recoveredValue5 = new com.spire.presentation.packages.sprjta((int)((((com.spire.presentation.packages.sprnra)(this)).spr_u201D_)), (int)((((((com.spire.presentation.packages.sprnra)(this)).spr_u201D_) + (((com.spire.presentation.packages.sprnra)(this)).spr_u2020_)))));
      com.spire.presentation.packages.sprjta recoveredValue6 = recoveredValue5;
      int recoveredValue7 = ((com.spire.presentation.packages.sprnra)(this)).spr_u201D_;
      int recoveredValue8 = (recoveredValue7 >> 5);
      int recoveredValue9 = recoveredValue8;
      int recoveredValue10 = ((com.spire.presentation.packages.sprnra)(this)).spr_u201D_;
      int recoveredValue11 = (recoveredValue10 & 31);
      int recoveredValue12 = recoveredValue11;
      int recoveredValue13 = ((com.spire.presentation.packages.sprnra)(this)).spr_u201D_;
      int recoveredValue14 = (recoveredValue13 - 1);
      int recoveredValue15 = recoveredValue14;
      int recoveredValue16 = (int)(recoveredValue15);
      int recoveredValue17 = (int)(recoveredValue14);
      looprecoveredValue18: while (true) {
         if (recoveredValue17 < 0) {
            return (com.spire.presentation.packages.sprjta)(recoveredValue6);
         } else {
            int[][] recoveredValue19 = ((com.spire.presentation.packages.sprjta)(recoveredValue6)).spr_u2031_;
            int[] recoveredValue20 = recoveredValue19[recoveredValue16];
            int recoveredValue21 = (recoveredValue16 >> 5);
            int recoveredValue22 = recoveredValue20[recoveredValue21];
            int recoveredValue23 = (recoveredValue16 & 31);
            int recoveredValue24 = (1 << recoveredValue23);
            int recoveredValue25 = (recoveredValue22 | recoveredValue24);
            recoveredValue20[recoveredValue21] = recoveredValue25;
            if (recoveredValue12 == 0) {
               int[][] recoveredValue26 = ((com.spire.presentation.packages.sprjta)(this)).spr_u2031_;
               int[] recoveredValue27 = recoveredValue26[recoveredValue16];
               int[][] recoveredValue28 = ((com.spire.presentation.packages.sprjta)(recoveredValue6)).spr_u2031_;
               int[] recoveredValue29 = recoveredValue28[recoveredValue16];
               int recoveredValue30 = ((com.spire.presentation.packages.sprjta)(this)).spr_u203C_;
               java.lang.System.arraycopy((java.lang.Object)(recoveredValue27), (int)(0), (java.lang.Object)(recoveredValue29), (int)(recoveredValue9), (int)(recoveredValue30));
               int recoveredValue31 = recoveredValue16 + (-1);
               int recoveredValue32 = (int)(recoveredValue31);
               int recoveredValue33 = (int)(recoveredValue31);
               recoveredValue16 = recoveredValue32;
               recoveredValue17 = recoveredValue33;
               continue looprecoveredValue18;
            } else {
               int recoveredValue34 = recoveredValue9;
               int recoveredValue35 = 0;
               int recoveredValue36 = (int)(recoveredValue34);
               int recoveredValue37 = (int)(recoveredValue35);
               int recoveredValue38 = (int)(0);
               looprecoveredValue39: while (true) {
                  int recoveredValue40 = ((com.spire.presentation.packages.sprjta)(this)).spr_u203C_;
                  int recoveredValue41 = (recoveredValue40 - 1);
                  if (recoveredValue38 >= recoveredValue41) {
                     int[][] recoveredValue42 = ((com.spire.presentation.packages.sprjta)(this)).spr_u2031_;
                     int[] recoveredValue43 = recoveredValue42[recoveredValue16];
                     int recoveredValue44 = ((com.spire.presentation.packages.sprjta)(this)).spr_u203C_;
                     int recoveredValue45 = (recoveredValue44 - 1);
                     int recoveredValue46 = recoveredValue43[recoveredValue45];
                     int recoveredValue47 = recoveredValue46;
                     int[][] recoveredValue48 = ((com.spire.presentation.packages.sprjta)(recoveredValue6)).spr_u2031_;
                     int[] recoveredValue49 = recoveredValue48[recoveredValue16];
                     int recoveredValue50 = recoveredValue36 + (1);
                     int recoveredValue51 = recoveredValue49[recoveredValue36];
                     int recoveredValue52 = (recoveredValue47 << recoveredValue12);
                     int recoveredValue53 = (recoveredValue51 | recoveredValue52);
                     recoveredValue49[recoveredValue36] = recoveredValue53;
                     int recoveredValue54 = ((com.spire.presentation.packages.sprjta)(recoveredValue6)).spr_u203C_;
                     if (recoveredValue50 >= recoveredValue54) {
                        int recoveredValue55 = recoveredValue16 + (-1);
                        int recoveredValue56 = (int)(recoveredValue55);
                        int recoveredValue57 = (int)(recoveredValue55);
                        recoveredValue16 = recoveredValue56;
                        recoveredValue17 = recoveredValue57;
                        continue looprecoveredValue18;
                     } else {
                        int[][] recoveredValue58 = ((com.spire.presentation.packages.sprjta)(recoveredValue6)).spr_u2031_;
                        int[] recoveredValue59 = recoveredValue58[recoveredValue16];
                        int recoveredValue60 = recoveredValue59[recoveredValue50];
                        int recoveredValue61 = (32 - recoveredValue12);
                        int recoveredValue62 = (recoveredValue47 >>> recoveredValue61);
                        int recoveredValue63 = (recoveredValue60 | recoveredValue62);
                        recoveredValue59[recoveredValue50] = recoveredValue63;
                        int recoveredValue64 = recoveredValue16 + (-1);
                        int recoveredValue65 = (int)(recoveredValue64);
                        int recoveredValue66 = (int)(recoveredValue64);
                        recoveredValue16 = recoveredValue65;
                        recoveredValue17 = recoveredValue66;
                        continue looprecoveredValue18;
                     }
                  } else {
                     int[][] recoveredValue67 = ((com.spire.presentation.packages.sprjta)(this)).spr_u2031_;
                     int[] recoveredValue68 = recoveredValue67[recoveredValue16];
                     int recoveredValue69 = recoveredValue68[recoveredValue37];
                     int recoveredValue70 = recoveredValue69;
                     int[][] recoveredValue71 = ((com.spire.presentation.packages.sprjta)(recoveredValue6)).spr_u2031_;
                     int[] recoveredValue72 = recoveredValue71[recoveredValue16];
                     int recoveredValue73 = recoveredValue36 + (1);
                     int recoveredValue74 = recoveredValue72[recoveredValue36];
                     int recoveredValue75 = (recoveredValue70 << recoveredValue12);
                     int recoveredValue76 = (recoveredValue74 | recoveredValue75);
                     recoveredValue72[recoveredValue36] = recoveredValue76;
                     int[][] recoveredValue77 = ((com.spire.presentation.packages.sprjta)(recoveredValue6)).spr_u2031_;
                     int[] recoveredValue78 = recoveredValue77[recoveredValue16];
                     int recoveredValue79 = recoveredValue78[recoveredValue73];
                     int recoveredValue80 = (32 - recoveredValue12);
                     int recoveredValue81 = (recoveredValue70 >>> recoveredValue80);
                     int recoveredValue82 = (recoveredValue79 | recoveredValue81);
                     int recoveredValue83 = recoveredValue37 + (1);
                     recoveredValue78[recoveredValue73] = recoveredValue82;
                     int recoveredValue84 = (int)(recoveredValue73);
                     int recoveredValue85 = (int)(recoveredValue83);
                     int recoveredValue86 = (int)(recoveredValue83);
                     recoveredValue36 = recoveredValue84;
                     recoveredValue37 = recoveredValue85;
                     recoveredValue38 = recoveredValue86;
                     continue looprecoveredValue39;
                  }
               }
            }
         }
      }
   }

   @Override
   public int hashCode() {
      int i = (this.spr_u201D_ * 31 + this.spr_u2020_) * 31 + this.spr_u203C_;

      int j;
      for (int k = j = 0; k < this.spr_u201D_; k = j) {
         k = i * 31;
         int[] aint = this.spr_u2031_[j];
         j++;
         i = k + aint.hashCode();
      }

      return i;
   }

   public static sprjta[] spr_u224C__u2046_/* $VF was: spr≌⁆ */(int i, SecureRandom securerandom) {
      sprjta[] asprjta1 = new sprjta[2];
      int i6 = 1;
      sprjta[] asprjta = asprjta1;
      int j = i + 31 >> 5;
      sprjta sprjtaxxxx = new sprjta(i, 'L', securerandom);
      sprjta sprjtax = new sprjta(i, 'U', securerandom);
      sprjta sprjtaxx = (sprjta)sprjtaxxxx.spr_u257F__u2046_/* $VF was: spr╿⁆ */(sprjtax);
      sprkqa sprkqa;
      int[] aint = (sprkqa = new sprkqa(i, securerandom)).spr_u322F__u20E0__u2021_/* $VF was: spr㈯⃠‡ */();
      int[][] aint1 = new int[i][j];

      int k;
      for (int l3 = k = 0; l3 < i; l3 = k) {
         int[] aint2 = sprjtaxx.spr_u2031_[aint[k]];
         int[] aint5 = aint1[k];
         k++;
         System.arraycopy(aint2, 0, aint5, 0, j);
      }

      boolean flag = false;
      asprjta[0] = new sprjta(i, aint1);
      sprjta sprjtaxxx = new sprjta(i, 'I');

      int l;
      for (int i4 = l = 0; i4 < i; i4 = ++l) {
         int i1 = l & 31;
         int j1 = l >>> 5;
         int k1 = 1 << i1;

         int l1;
         for (int j4 = l1 = l + 1; j4 < i; j4 = ++l1) {
            int j2;
            if ((sprjtaxxxx.spr_u2031_[l1][j1] & k1) != 0) {
               for (int k4 = j2 = 0; k4 <= j1; k4 = j2) {
                  int[] aint3 = sprjtaxxx.spr_u2031_[l1];
                  int k5 = j2;
                  i6 = aint3[j2] ^ sprjtaxxx.spr_u2031_[l][j2];
                  j2++;
                  aint3[k5] = i6;
               }
            }
         }
      }

      sprjta sprjtaxxxx__local826_14 = new sprjta(i, 'I');

      int l2;
      for (int l4 = l2 = i - 1; l4 >= 0; l4 = --l2) {
         int i3 = l2 & 31;
         int j3 = l2 >>> 5;
         int k3 = 1 << i3;

         int i2;
         for (int i5 = i2 = l2 - 1; i5 >= 0; i5 = --i2) {
            int k2;
            if ((sprjtax.spr_u2031_[i2][j3] & k3) != 0) {
               for (int j5 = k2 = j3; j5 < j; j5 = k2) {
                  int[] aint4 = sprjtaxxxx__local826_14.spr_u2031_[i2];
                  int l5 = k2;
                  i6 = aint4[k2] ^ sprjtaxxxx__local826_14.spr_u2031_[l2][k2];
                  k2++;
                  aint4[l5] = i6;
               }
            }
         }
      }

      asprjta[1] = (sprjta)sprjtaxxxx__local826_14.spr_u257F__u2046_/* $VF was: spr╿⁆ */(sprjtaxxx.spr_u2590__u2020_/* $VF was: spr▐† */(sprkqa));
      return asprjta;
   }

   

   @Override
   public sprula spr_u2553__u2046_/* $VF was: spr╓⁆ */(sprula sprula) {
      if (!(sprula instanceof sprsma)) {
         throw new ArithmeticException(sprqap.spr_u2156__u201C_/* $VF was: spr⅖“ */("FkSz_|\u0010gC.^aD.TkVg^kT._xU|\u0010Iv&\u0002'"));
      }

      if (sprula.spr_u2031_ != this.spr_u2020_) {
         throw new ArithmeticException(sprudy.spr_u2156__u201C_/* $VF was: spr⅖“ */("4\u00046\u0006,\tx\f1\u00125\u0000,\u00020"));
      }

      int[] aint = ((sprsma)sprula).spr_u252D__u2046_/* $VF was: spr┭⁆ */();
      int[] aint2 = new int[this.spr_u201D_ + 31 >>> 5];
      int j2 = 1;
      int[] aint1 = aint2;

      int i;
      for (int i1 = i = 0; i1 < this.spr_u201D_; i1 = ++i) {
         int j = 0;

         int k;
         for (int j1 = k = 0; j1 < this.spr_u203C_; j1 = k) {
            int i2 = this.spr_u2031_[i][k];
            j2 = aint[k];
            k++;
            j ^= i2 & j2;
         }

         k = 0;

         int l;
         for (int k1 = l = 0; k1 < 32; k1 = l) {
            int l1 = j >>> l;
            l++;
            k ^= l1 & 1;
         }

         if (k == 1) {
            aint1[i >>> 5] = aint1[i >>> 5] | 1 << (i & 31);
         }
      }

      return new sprsma(aint1, this.spr_u201D_);
   }

   private static void spr_u252E__u2046_(int[][] arg0, int arg1, int arg2) {
      int[] var3 = arg0[arg1];
      arg0[arg1] = arg0[arg2];
      arg0[arg2] = var3;
   }

   private static void spr_u233A__u2042_(int[] arg0, int[] arg1, int arg2) {
      int var3;
      for(int var10000 = var3 = arg1.length - 1; var10000 >= arg2; var10000 = var3) {
         int var10002 = arg0[var3];
         int var10001 = var3;
         var10002 ^= arg1[var3];
         --var3;
         arg1[var10001] = var10002;
      }

   }

   private void spr_u2550__u2046_(int arg0, java.security.SecureRandom arg1) {
      ((com.spire.presentation.packages.sprnra)(this)).spr_u201D_ = arg0;
      ((com.spire.presentation.packages.sprnra)(this)).spr_u2020_ = arg0;
      int recoveredValue0 = (arg0 + 31);
      int recoveredValue1 = (recoveredValue0 >>> 5);
      ((com.spire.presentation.packages.sprjta)(this)).spr_u203C_ = recoveredValue1;
      int recoveredValue2 = ((com.spire.presentation.packages.sprnra)(this)).spr_u201D_;
      int recoveredValue3 = ((com.spire.presentation.packages.sprjta)(this)).spr_u203C_;
      int[][] recoveredValue4 = new int[recoveredValue2][recoveredValue3];
      ((com.spire.presentation.packages.sprjta)(this)).spr_u2031_ = recoveredValue4;
      com.spire.presentation.packages.sprjta recoveredValue6 = new com.spire.presentation.packages.sprjta((int)(arg0), (char)((char)(76)), (java.security.SecureRandom)(arg1));
      com.spire.presentation.packages.sprjta recoveredValue7 = recoveredValue6;
      com.spire.presentation.packages.sprjta recoveredValue9 = new com.spire.presentation.packages.sprjta((int)(arg0), (char)((char)(85)), (java.security.SecureRandom)(arg1));
      com.spire.presentation.packages.sprjta recoveredValue10 = recoveredValue9;
      com.spire.presentation.packages.sprnra recoveredValue11 = ((com.spire.presentation.packages.sprjta)(recoveredValue7)).spr_u257F__u2046_((com.spire.presentation.packages.sprnra)(recoveredValue10));
      com.spire.presentation.packages.sprjta recoveredValue12 = (com.spire.presentation.packages.sprjta)(recoveredValue11);
      com.spire.presentation.packages.sprjta recoveredValue13 = recoveredValue12;
      com.spire.presentation.packages.sprkqa recoveredValue15 = new com.spire.presentation.packages.sprkqa((int)(arg0), (java.security.SecureRandom)(arg1));
      int[] recoveredValue16 = ((com.spire.presentation.packages.sprkqa)(recoveredValue15)).spr_u322F__u20E0__u2021_();
      int[] recoveredValue17 = recoveredValue16;
      int recoveredValue18 = 0;
      int recoveredValue19 = (int)(recoveredValue18);
      int recoveredValue20 = (int)(0);
      looprecoveredValue21: while (true) {
         if (recoveredValue20 >= arg0) {
            return;
         } else {
            int[][] recoveredValue22 = ((com.spire.presentation.packages.sprjta)(recoveredValue13)).spr_u2031_;
            int[] recoveredValue23 = recoveredValue22[recoveredValue19];
            int[][] recoveredValue24 = ((com.spire.presentation.packages.sprjta)(this)).spr_u2031_;
            int recoveredValue25 = recoveredValue17[recoveredValue19];
            int[] recoveredValue26 = recoveredValue24[recoveredValue25];
            int recoveredValue27 = recoveredValue19 + (1);
            int recoveredValue28 = ((com.spire.presentation.packages.sprjta)(this)).spr_u203C_;
            java.lang.System.arraycopy((java.lang.Object)(recoveredValue23), (int)(0), (java.lang.Object)(recoveredValue26), (int)(0), (int)(recoveredValue28));
            int recoveredValue29 = (int)(recoveredValue27);
            int recoveredValue30 = (int)(recoveredValue27);
            recoveredValue19 = recoveredValue29;
            recoveredValue20 = recoveredValue30;
            continue looprecoveredValue21;
         }
      }
   }

   private void spr_u322E__u20DE__u2020_(int arg0, java.security.SecureRandom arg1) {
      ((com.spire.presentation.packages.sprnra)(this)).spr_u201D_ = arg0;
      ((com.spire.presentation.packages.sprnra)(this)).spr_u2020_ = arg0;
      int recoveredValue0 = (arg0 + 31);
      int recoveredValue1 = (recoveredValue0 >>> 5);
      ((com.spire.presentation.packages.sprjta)(this)).spr_u203C_ = recoveredValue1;
      int recoveredValue2 = ((com.spire.presentation.packages.sprnra)(this)).spr_u201D_;
      int recoveredValue3 = ((com.spire.presentation.packages.sprjta)(this)).spr_u203C_;
      int[][] recoveredValue4 = new int[recoveredValue2][recoveredValue3];
      ((com.spire.presentation.packages.sprjta)(this)).spr_u2031_ = recoveredValue4;
      int recoveredValue5 = (arg0 & 31);
      int recoveredValue6 = recoveredValue5;
      if (recoveredValue5 != 0) {
         int recoveredValue7 = (1 << recoveredValue6);
         int recoveredValue8 = (recoveredValue7 - 1);
         int recoveredValue9 = recoveredValue8;
         int recoveredValue10 = 0;
         int recoveredValue11 = (int)(recoveredValue10);
         int recoveredValue12 = (int)(0);
         looprecoveredValue13: while (true) {
            int recoveredValue14 = ((com.spire.presentation.packages.sprnra)(this)).spr_u201D_;
            if (recoveredValue12 >= recoveredValue14) {
               return;
            } else {
               int recoveredValue15 = (recoveredValue11 >>> 5);
               int recoveredValue16 = recoveredValue15;
               int recoveredValue17 = (recoveredValue11 & 31);
               int recoveredValue18 = recoveredValue17;
               int recoveredValue19 = recoveredValue17;
               int recoveredValue20 = (1 << recoveredValue18);
               int recoveredValue21 = recoveredValue20;
               int recoveredValue22 = 0;
               int recoveredValue23 = (int)(recoveredValue22);
               int recoveredValue24 = (int)(0);
               looprecoveredValue25: while (true) {
                  if (recoveredValue24 >= recoveredValue16) {
                     int[][] recoveredValue26 = ((com.spire.presentation.packages.sprjta)(this)).spr_u2031_;
                     int[] recoveredValue27 = recoveredValue26[recoveredValue11];
                     int recoveredValue28 = ((java.security.SecureRandom)(arg1)).nextInt();
                     int recoveredValue29 = (recoveredValue28 << recoveredValue19);
                     int recoveredValue30 = (recoveredValue29 | recoveredValue21);
                     recoveredValue27[recoveredValue16] = recoveredValue30;
                     int recoveredValue31 = (recoveredValue16 + 1);
                     int recoveredValue32 = recoveredValue31;
                     int recoveredValue33 = (int)(recoveredValue32);
                     int recoveredValue34 = (int)(recoveredValue31);
                     looprecoveredValue35: while (true) {
                        int recoveredValue36 = ((com.spire.presentation.packages.sprjta)(this)).spr_u203C_;
                        if (recoveredValue34 >= recoveredValue36) {
                           int[][] recoveredValue37 = ((com.spire.presentation.packages.sprjta)(this)).spr_u2031_;
                           int[] recoveredValue38 = recoveredValue37[recoveredValue11];
                           int recoveredValue39 = ((com.spire.presentation.packages.sprjta)(this)).spr_u203C_;
                           int recoveredValue40 = (recoveredValue39 - 1);
                           int recoveredValue41 = recoveredValue38[recoveredValue40];
                           int recoveredValue42 = (recoveredValue41 & recoveredValue9);
                           int recoveredValue43 = recoveredValue11 + (1);
                           recoveredValue38[recoveredValue40] = recoveredValue42;
                           int recoveredValue44 = (int)(recoveredValue43);
                           int recoveredValue45 = (int)(recoveredValue43);
                           recoveredValue11 = recoveredValue44;
                           recoveredValue12 = recoveredValue45;
                           continue looprecoveredValue13;
                        } else {
                           int[][] recoveredValue46 = ((com.spire.presentation.packages.sprjta)(this)).spr_u2031_;
                           int[] recoveredValue47 = recoveredValue46[recoveredValue11];
                           int recoveredValue48 = ((java.security.SecureRandom)(arg1)).nextInt();
                           int recoveredValue49 = recoveredValue33 + (1);
                           recoveredValue47[recoveredValue33] = recoveredValue48;
                           int recoveredValue50 = (int)(recoveredValue49);
                           int recoveredValue51 = (int)(recoveredValue49);
                           recoveredValue33 = recoveredValue50;
                           recoveredValue34 = recoveredValue51;
                           continue looprecoveredValue35;
                        }
                     }
                  } else {
                     int[][] recoveredValue52 = ((com.spire.presentation.packages.sprjta)(this)).spr_u2031_;
                     int[] recoveredValue53 = recoveredValue52[recoveredValue11];
                     int recoveredValue54 = recoveredValue23 + (1);
                     recoveredValue53[recoveredValue23] = 0;
                     int recoveredValue55 = (int)(recoveredValue54);
                     int recoveredValue56 = (int)(recoveredValue54);
                     recoveredValue23 = recoveredValue55;
                     recoveredValue24 = recoveredValue56;
                     continue looprecoveredValue25;
                  }
               }
            }
         }
      } else {
         int recoveredValue57 = -1;
         int recoveredValue58 = 0;
         int recoveredValue59 = (int)(recoveredValue58);
         int recoveredValue60 = (int)(0);
         looprecoveredValue61: while (true) {
            int recoveredValue62 = ((com.spire.presentation.packages.sprnra)(this)).spr_u201D_;
            if (recoveredValue60 >= recoveredValue62) {
               return;
            } else {
               int recoveredValue63 = (recoveredValue59 >>> 5);
               int recoveredValue64 = recoveredValue63;
               int recoveredValue65 = (recoveredValue59 & 31);
               int recoveredValue66 = recoveredValue65;
               int recoveredValue67 = recoveredValue65;
               int recoveredValue68 = (1 << recoveredValue66);
               int recoveredValue69 = recoveredValue68;
               int recoveredValue70 = 0;
               int recoveredValue71 = (int)(recoveredValue70);
               int recoveredValue72 = (int)(0);
               looprecoveredValue73: while (true) {
                  if (recoveredValue72 >= recoveredValue64) {
                     int[][] recoveredValue74 = ((com.spire.presentation.packages.sprjta)(this)).spr_u2031_;
                     int[] recoveredValue75 = recoveredValue74[recoveredValue59];
                     int recoveredValue76 = ((java.security.SecureRandom)(arg1)).nextInt();
                     int recoveredValue77 = (recoveredValue76 << recoveredValue67);
                     int recoveredValue78 = (recoveredValue77 | recoveredValue69);
                     recoveredValue75[recoveredValue64] = recoveredValue78;
                     int recoveredValue79 = (recoveredValue64 + 1);
                     int recoveredValue80 = recoveredValue79;
                     int recoveredValue81 = (int)(recoveredValue80);
                     int recoveredValue82 = (int)(recoveredValue79);
                     looprecoveredValue83: while (true) {
                        int recoveredValue84 = ((com.spire.presentation.packages.sprjta)(this)).spr_u203C_;
                        if (recoveredValue82 >= recoveredValue84) {
                           int[][] recoveredValue85 = ((com.spire.presentation.packages.sprjta)(this)).spr_u2031_;
                           int[] recoveredValue86 = recoveredValue85[recoveredValue59];
                           int recoveredValue87 = ((com.spire.presentation.packages.sprjta)(this)).spr_u203C_;
                           int recoveredValue88 = (recoveredValue87 - 1);
                           int recoveredValue89 = recoveredValue86[recoveredValue88];
                           int recoveredValue90 = (recoveredValue89 & recoveredValue57);
                           int recoveredValue91 = recoveredValue59 + (1);
                           recoveredValue86[recoveredValue88] = recoveredValue90;
                           int recoveredValue92 = (int)(recoveredValue91);
                           int recoveredValue93 = (int)(recoveredValue91);
                           recoveredValue59 = recoveredValue92;
                           recoveredValue60 = recoveredValue93;
                           continue looprecoveredValue61;
                        } else {
                           int[][] recoveredValue94 = ((com.spire.presentation.packages.sprjta)(this)).spr_u2031_;
                           int[] recoveredValue95 = recoveredValue94[recoveredValue59];
                           int recoveredValue96 = ((java.security.SecureRandom)(arg1)).nextInt();
                           int recoveredValue97 = recoveredValue81 + (1);
                           recoveredValue95[recoveredValue81] = recoveredValue96;
                           int recoveredValue98 = (int)(recoveredValue97);
                           int recoveredValue99 = (int)(recoveredValue97);
                           recoveredValue81 = recoveredValue98;
                           recoveredValue82 = recoveredValue99;
                           continue looprecoveredValue83;
                        }
                     }
                  } else {
                     int[][] recoveredValue100 = ((com.spire.presentation.packages.sprjta)(this)).spr_u2031_;
                     int[] recoveredValue101 = recoveredValue100[recoveredValue59];
                     int recoveredValue102 = recoveredValue71 + (1);
                     recoveredValue101[recoveredValue71] = 0;
                     int recoveredValue103 = (int)(recoveredValue102);
                     int recoveredValue104 = (int)(recoveredValue102);
                     recoveredValue71 = recoveredValue103;
                     recoveredValue72 = recoveredValue104;
                     continue looprecoveredValue73;
                  }
               }
            }
         }
      }
   }

   private void spr_uFEFF__u2014__u2042_(int arg0, java.security.SecureRandom arg1) {
      ((com.spire.presentation.packages.sprnra)(this)).spr_u201D_ = arg0;
      ((com.spire.presentation.packages.sprnra)(this)).spr_u2020_ = arg0;
      int recoveredValue0 = (arg0 + 31);
      int recoveredValue1 = (recoveredValue0 >>> 5);
      ((com.spire.presentation.packages.sprjta)(this)).spr_u203C_ = recoveredValue1;
      int recoveredValue2 = ((com.spire.presentation.packages.sprnra)(this)).spr_u201D_;
      int recoveredValue3 = ((com.spire.presentation.packages.sprjta)(this)).spr_u203C_;
      int[][] recoveredValue4 = new int[recoveredValue2][recoveredValue3];
      ((com.spire.presentation.packages.sprjta)(this)).spr_u2031_ = recoveredValue4;
      int recoveredValue5 = 0;
      int recoveredValue6 = (int)(recoveredValue5);
      int recoveredValue7 = (int)(0);
      looprecoveredValue8: while (true) {
         int recoveredValue9 = ((com.spire.presentation.packages.sprnra)(this)).spr_u201D_;
         if (recoveredValue7 >= recoveredValue9) {
            return;
         } else {
            int recoveredValue10 = (recoveredValue6 >>> 5);
            int recoveredValue11 = recoveredValue10;
            int recoveredValue12 = (recoveredValue6 & 31);
            int recoveredValue13 = recoveredValue12;
            int recoveredValue14 = (31 - recoveredValue13);
            int recoveredValue15 = recoveredValue14;
            int recoveredValue16 = (1 << recoveredValue13);
            int recoveredValue17 = recoveredValue16;
            int recoveredValue18 = 0;
            int recoveredValue19 = (int)(recoveredValue18);
            int recoveredValue20 = (int)(0);
            looprecoveredValue21: while (true) {
               if (recoveredValue20 >= recoveredValue11) {
                  int[][] recoveredValue22 = ((com.spire.presentation.packages.sprjta)(this)).spr_u2031_;
                  int[] recoveredValue23 = recoveredValue22[recoveredValue6];
                  int recoveredValue24 = ((java.security.SecureRandom)(arg1)).nextInt();
                  int recoveredValue25 = (recoveredValue24 >>> recoveredValue15);
                  int recoveredValue26 = (recoveredValue25 | recoveredValue17);
                  recoveredValue23[recoveredValue11] = recoveredValue26;
                  int recoveredValue27 = (recoveredValue11 + 1);
                  int recoveredValue28 = recoveredValue27;
                  int recoveredValue29 = (int)(recoveredValue28);
                  int recoveredValue30 = (int)(recoveredValue27);
                  looprecoveredValue31: while (true) {
                     int recoveredValue32 = ((com.spire.presentation.packages.sprjta)(this)).spr_u203C_;
                     if (recoveredValue30 >= recoveredValue32) {
                        int recoveredValue33 = recoveredValue6 + (1);
                        int recoveredValue34 = (int)(recoveredValue33);
                        int recoveredValue35 = (int)(recoveredValue33);
                        recoveredValue6 = recoveredValue34;
                        recoveredValue7 = recoveredValue35;
                        continue looprecoveredValue8;
                     } else {
                        int[][] recoveredValue36 = ((com.spire.presentation.packages.sprjta)(this)).spr_u2031_;
                        int[] recoveredValue37 = recoveredValue36[recoveredValue6];
                        int recoveredValue38 = recoveredValue29 + (1);
                        recoveredValue37[recoveredValue29] = 0;
                        int recoveredValue39 = (int)(recoveredValue38);
                        int recoveredValue40 = (int)(recoveredValue38);
                        recoveredValue29 = recoveredValue39;
                        recoveredValue30 = recoveredValue40;
                        continue looprecoveredValue31;
                     }
                  }
               } else {
                  int[][] recoveredValue41 = ((com.spire.presentation.packages.sprjta)(this)).spr_u2031_;
                  int[] recoveredValue42 = recoveredValue41[recoveredValue6];
                  int recoveredValue43 = ((java.security.SecureRandom)(arg1)).nextInt();
                  int recoveredValue44 = recoveredValue19 + (1);
                  recoveredValue42[recoveredValue19] = recoveredValue43;
                  int recoveredValue45 = (int)(recoveredValue44);
                  int recoveredValue46 = (int)(recoveredValue44);
                  recoveredValue19 = recoveredValue45;
                  recoveredValue20 = recoveredValue46;
                  continue looprecoveredValue21;
               }
            }
         }
      }
   }

   private void spr_u2554__u2046_(int arg0, int arg1) {
      ((com.spire.presentation.packages.sprnra)(this)).spr_u201D_ = arg0;
      ((com.spire.presentation.packages.sprnra)(this)).spr_u2020_ = arg1;
      int recoveredValue0 = (arg1 + 31);
      int recoveredValue1 = (recoveredValue0 >>> 5);
      ((com.spire.presentation.packages.sprjta)(this)).spr_u203C_ = recoveredValue1;
      int recoveredValue2 = ((com.spire.presentation.packages.sprnra)(this)).spr_u201D_;
      int recoveredValue3 = ((com.spire.presentation.packages.sprjta)(this)).spr_u203C_;
      int[][] recoveredValue4 = new int[recoveredValue2][recoveredValue3];
      ((com.spire.presentation.packages.sprjta)(this)).spr_u2031_ = recoveredValue4;
      int recoveredValue5 = 0;
      int recoveredValue6 = (int)(recoveredValue5);
      int recoveredValue7 = (int)(0);
      looprecoveredValue8: while (true) {
         int recoveredValue9 = ((com.spire.presentation.packages.sprnra)(this)).spr_u201D_;
         if (recoveredValue7 >= recoveredValue9) {
            return;
         } else {
            int recoveredValue10 = 0;
            int recoveredValue11 = (int)(recoveredValue10);
            int recoveredValue12 = (int)(0);
            looprecoveredValue13: while (true) {
               int recoveredValue14 = ((com.spire.presentation.packages.sprjta)(this)).spr_u203C_;
               if (recoveredValue12 >= recoveredValue14) {
                  int recoveredValue15 = recoveredValue6 + (1);
                  int recoveredValue16 = (int)(recoveredValue15);
                  int recoveredValue17 = (int)(recoveredValue15);
                  recoveredValue6 = recoveredValue16;
                  recoveredValue7 = recoveredValue17;
                  continue looprecoveredValue8;
               } else {
                  int[][] recoveredValue18 = ((com.spire.presentation.packages.sprjta)(this)).spr_u2031_;
                  int[] recoveredValue19 = recoveredValue18[recoveredValue6];
                  int recoveredValue20 = recoveredValue11 + (1);
                  recoveredValue19[recoveredValue11] = 0;
                  int recoveredValue21 = (int)(recoveredValue20);
                  int recoveredValue22 = (int)(recoveredValue20);
                  recoveredValue11 = recoveredValue21;
                  recoveredValue12 = recoveredValue22;
                  continue looprecoveredValue13;
               }
            }
         }
      }
   }

   private void spr_u25A2__u2020_(int arg0) {
      ((com.spire.presentation.packages.sprnra)(this)).spr_u201D_ = arg0;
      ((com.spire.presentation.packages.sprnra)(this)).spr_u2020_ = arg0;
      int recoveredValue0 = (arg0 + 31);
      int recoveredValue1 = (recoveredValue0 >>> 5);
      ((com.spire.presentation.packages.sprjta)(this)).spr_u203C_ = recoveredValue1;
      int recoveredValue2 = ((com.spire.presentation.packages.sprnra)(this)).spr_u201D_;
      int recoveredValue3 = ((com.spire.presentation.packages.sprjta)(this)).spr_u203C_;
      int[][] recoveredValue4 = new int[recoveredValue2][recoveredValue3];
      ((com.spire.presentation.packages.sprjta)(this)).spr_u2031_ = recoveredValue4;
      int recoveredValue5 = 0;
      int recoveredValue6 = (int)(recoveredValue5);
      int recoveredValue7 = (int)(0);
      looprecoveredValue8: while (true) {
         int recoveredValue9 = ((com.spire.presentation.packages.sprnra)(this)).spr_u201D_;
         if (recoveredValue7 >= recoveredValue9) {
            int recoveredValue10 = 0;
            int recoveredValue11 = (int)(recoveredValue10);
            int recoveredValue12 = (int)(0);
            looprecoveredValue13: while (true) {
               int recoveredValue14 = ((com.spire.presentation.packages.sprnra)(this)).spr_u201D_;
               if (recoveredValue12 >= recoveredValue14) {
                  return;
               } else {
                  int recoveredValue15 = (recoveredValue11 & 31);
                  int recoveredValue16 = recoveredValue15;
                  int[][] recoveredValue17 = ((com.spire.presentation.packages.sprjta)(this)).spr_u2031_;
                  int[] recoveredValue18 = recoveredValue17[recoveredValue11];
                  int recoveredValue19 = (recoveredValue11 >>> 5);
                  int recoveredValue20 = (1 << recoveredValue16);
                  int recoveredValue21 = recoveredValue11 + (1);
                  recoveredValue18[recoveredValue19] = recoveredValue20;
                  int recoveredValue22 = (int)(recoveredValue21);
                  int recoveredValue23 = (int)(recoveredValue21);
                  recoveredValue11 = recoveredValue22;
                  recoveredValue12 = recoveredValue23;
                  continue looprecoveredValue13;
               }
            }
         } else {
            int recoveredValue24 = 0;
            int recoveredValue25 = (int)(recoveredValue24);
            int recoveredValue26 = (int)(0);
            looprecoveredValue27: while (true) {
               int recoveredValue28 = ((com.spire.presentation.packages.sprjta)(this)).spr_u203C_;
               if (recoveredValue26 >= recoveredValue28) {
                  int recoveredValue29 = recoveredValue6 + (1);
                  int recoveredValue30 = (int)(recoveredValue29);
                  int recoveredValue31 = (int)(recoveredValue29);
                  recoveredValue6 = recoveredValue30;
                  recoveredValue7 = recoveredValue31;
                  continue looprecoveredValue8;
               } else {
                  int[][] recoveredValue32 = ((com.spire.presentation.packages.sprjta)(this)).spr_u2031_;
                  int[] recoveredValue33 = recoveredValue32[recoveredValue6];
                  int recoveredValue34 = recoveredValue25 + (1);
                  recoveredValue33[recoveredValue25] = 0;
                  int recoveredValue35 = (int)(recoveredValue34);
                  int recoveredValue36 = (int)(recoveredValue34);
                  recoveredValue25 = recoveredValue35;
                  recoveredValue26 = recoveredValue36;
                  continue looprecoveredValue27;
               }
            }
         }
      }
   }


   public sprjta(int arg0, int[][] arg1) {
      super();
      int[] recoveredValue0 = arg1[0];
      int recoveredValue1 = recoveredValue0.length;
      int recoveredValue2 = (arg0 + 31);
      int recoveredValue3 = (recoveredValue2 >> 5);
      if (!(recoveredValue1 == recoveredValue3)) {
         java.lang.ArithmeticException recoveredValue7 = new java.lang.ArithmeticException((java.lang.String)((com.spire.presentation.packages.sprudy.spr_u2156__u201C_((java.lang.String)(("\u0011\u000f,A9\u0013*\u0000!A<\u000e=\u0012x\u000f7\u0015x\f9\u0015;\tx\u00061\u0017=\u000fx\u000f-\f:\u0004*A7\u0007x\u00027\r-\f6\u0012v"))))));
         throw recoveredValue7;
      }
      ((com.spire.presentation.packages.sprnra)(this)).spr_u2020_ = arg0;
      int recoveredValue8 = arg1.length;
      ((com.spire.presentation.packages.sprnra)(this)).spr_u201D_ = recoveredValue8;
      int[] recoveredValue9 = arg1[0];
      int recoveredValue10 = recoveredValue9.length;
      this.spr_u203C_ = recoveredValue10;
      int recoveredValue11 = (arg0 & 31);
      int recoveredValue12 = recoveredValue11;
      if (recoveredValue11 != 0) {
         int recoveredValue13 = (1 << recoveredValue12);
         int recoveredValue14 = (recoveredValue13 - 1);
         int recoveredValue15 = recoveredValue14;
         int recoveredValue16 = 0;
         int recoveredValue17 = (int)(recoveredValue16);
         int recoveredValue18 = (int)(0);
         looprecoveredValue19: while (true) {
            int recoveredValue20 = ((com.spire.presentation.packages.sprnra)(this)).spr_u201D_;
            if (recoveredValue18 >= recoveredValue20) {
               this.spr_u2031_ = arg1;
               return;
            } else {
               int[] recoveredValue21 = arg1[recoveredValue17];
               int recoveredValue22 = ((com.spire.presentation.packages.sprjta)(this)).spr_u203C_;
               int recoveredValue23 = (recoveredValue22 - 1);
               int recoveredValue24 = recoveredValue21[recoveredValue23];
               int recoveredValue25 = (recoveredValue24 & recoveredValue15);
               int recoveredValue26 = recoveredValue17 + (1);
               recoveredValue21[recoveredValue23] = recoveredValue25;
               int recoveredValue27 = (int)(recoveredValue26);
               int recoveredValue28 = (int)(recoveredValue26);
               recoveredValue17 = recoveredValue27;
               recoveredValue18 = recoveredValue28;
               continue looprecoveredValue19;
            }
         }
      } else {
         int recoveredValue29 = -1;
         int recoveredValue30 = 0;
         int recoveredValue31 = (int)(recoveredValue30);
         int recoveredValue32 = (int)(0);
         looprecoveredValue33: while (true) {
            int recoveredValue34 = ((com.spire.presentation.packages.sprnra)(this)).spr_u201D_;
            if (recoveredValue32 >= recoveredValue34) {
               this.spr_u2031_ = arg1;
               return;
            } else {
               int[] recoveredValue35 = arg1[recoveredValue31];
               int recoveredValue36 = ((com.spire.presentation.packages.sprjta)(this)).spr_u203C_;
               int recoveredValue37 = (recoveredValue36 - 1);
               int recoveredValue38 = recoveredValue35[recoveredValue37];
               int recoveredValue39 = (recoveredValue38 & recoveredValue29);
               int recoveredValue40 = recoveredValue31 + (1);
               recoveredValue35[recoveredValue37] = recoveredValue39;
               int recoveredValue41 = (int)(recoveredValue40);
               int recoveredValue42 = (int)(recoveredValue40);
               recoveredValue31 = recoveredValue41;
               recoveredValue32 = recoveredValue42;
               continue looprecoveredValue33;
            }
         }
      }
   }

   private sprjta(int arg0, int arg1) {
      super();
      if (arg1 <= 0) {
         java.lang.ArithmeticException recoveredValue3 = new java.lang.ArithmeticException((java.lang.String)((com.spire.presentation.packages.sprudy.spr_u2156__u201C_((java.lang.String)(("\u00121\u001b=A7\u0007x\f9\u0015*\b A1\u0012x\u000f7\u000fu\u00117\u00121\u00151\u0017="))))));
         throw recoveredValue3;
      } else {
         if (!(arg0 > 0)) {
            java.lang.ArithmeticException recoveredValue7 = new java.lang.ArithmeticException((java.lang.String)((com.spire.presentation.packages.sprudy.spr_u2156__u201C_((java.lang.String)(("\u00121\u001b=A7\u0007x\f9\u0015*\b A1\u0012x\u000f7\u000fu\u00117\u00121\u00151\u0017="))))));
            throw recoveredValue7;
         }
         this.spr_u2554__u2046_((int)(arg0), (int)(arg1));
         return;
      }
   }

   public sprjta(int arg0, char arg1) {
      java.security.SecureRandom recoveredValue1 = new java.security.SecureRandom();
      this((int)(arg0), (char)(arg1), (java.security.SecureRandom)(recoveredValue1));
      return;
   }

   public sprjta(int arg0, char arg1, java.security.SecureRandom arg2) {
      super();
      if (!(arg0 > 0)) {
         java.lang.ArithmeticException recoveredValue3 = new java.lang.ArithmeticException((java.lang.String)((com.spire.presentation.packages.sprqap.spr_u2156__u201C_((java.lang.String)(("]YtU._h\u0010cQzBgH.Y}\u0010`_`\u001d~_}YzYxU "))))));
         throw recoveredValue3;
      }
      switch (arg1) {
         case 73: {
         com.spire.presentation.packages.sprjta recoveredValue4 = (com.spire.presentation.packages.sprjta)(this);
         looprecoveredValue5: while (true) {
            if (!(0 != 0)) {
               recoveredValue4.spr_u25A2__u2020_((int)(arg0));
               return;
            }
            com.spire.presentation.packages.sprjta recoveredValue6 = (com.spire.presentation.packages.sprjta)(recoveredValue4);
            recoveredValue4 = recoveredValue6;
            continue looprecoveredValue5;
         }
         }
         case 76: {
         this.spr_uFEFF__u2014__u2042_((int)(arg0), (java.security.SecureRandom)(arg2));
         return;
         }
         case 82: {
         this.spr_u2550__u2046_((int)(arg0), (java.security.SecureRandom)(arg2));
         return;
         }
         case 85: {
         this.spr_u322E__u20DE__u2020_((int)(arg0), (java.security.SecureRandom)(arg2));
         return;
         }
         case 90: {
         this.spr_u2554__u2046_((int)(arg0), (int)(arg0));
         return;
         }
         default: {
         java.lang.ArithmeticException recoveredValue10 = new java.lang.ArithmeticException((java.lang.String)((com.spire.presentation.packages.sprudy.spr_u2156__u201C_((java.lang.String)(("46\n6\u000e/\u000fx\f9\u0015*\b A,\u0018(\u0004v"))))));
         throw recoveredValue10;
         }
      }
   }

   public sprjta(com.spire.presentation.packages.sprjta arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprjta)(arg0)).spr_u21AE__u2046_();
      ((com.spire.presentation.packages.sprnra)(this)).spr_u2020_ = recoveredValue0;
      int recoveredValue1 = ((com.spire.presentation.packages.sprjta)(arg0)).spr_u2546__u2046_();
      ((com.spire.presentation.packages.sprnra)(this)).spr_u201D_ = recoveredValue1;
      int recoveredValue2 = ((com.spire.presentation.packages.sprjta)(arg0)).spr_u203C_;
      this.spr_u203C_ = recoveredValue2;
      int[][] recoveredValue3 = ((com.spire.presentation.packages.sprjta)(arg0)).spr_u2031_;
      int recoveredValue4 = recoveredValue3.length;
      int[][] recoveredValue5 = new int[recoveredValue4][];
      this.spr_u2031_ = recoveredValue5;
      int recoveredValue6 = 0;
      int recoveredValue7 = (int)(recoveredValue6);
      int recoveredValue8 = (int)(0);
      looprecoveredValue9: while (true) {
         int[][] recoveredValue10 = ((com.spire.presentation.packages.sprjta)(this)).spr_u2031_;
         int recoveredValue11 = recoveredValue10.length;
         if (recoveredValue8 >= recoveredValue11) {
            return;
         } else {
            int[][] recoveredValue12 = ((com.spire.presentation.packages.sprjta)(this)).spr_u2031_;
            int[][] recoveredValue13 = ((com.spire.presentation.packages.sprjta)(arg0)).spr_u2031_;
            int[] recoveredValue14 = recoveredValue13[recoveredValue7];
            int[] recoveredValue15 = com.spire.presentation.packages.sprhva.spr_u2247__u2021_((int[])(recoveredValue14));
            int recoveredValue16 = recoveredValue7 + (1);
            ((java.lang.Object[])(recoveredValue12))[recoveredValue7] = recoveredValue15;
            int recoveredValue17 = (int)(recoveredValue16);
            int recoveredValue18 = (int)(recoveredValue16);
            recoveredValue7 = recoveredValue17;
            recoveredValue8 = recoveredValue18;
            continue looprecoveredValue9;
         }
      }
   }

   public sprjta(byte[] arg0) {
      super();
      int recoveredValue0 = arg0.length;
      if (!(recoveredValue0 >= 9)) {
         java.lang.ArithmeticException recoveredValue4 = new java.lang.ArithmeticException((java.lang.String)((com.spire.presentation.packages.sprqap.spr_u2156__u201C_((java.lang.String)(("iYxU`\u0010oB|Qw\u0010gC.^aD.Q`\u0010k^m_jUj\u0010cQzBgH._xU|\u0010Iv&\u0002'"))))));
         throw recoveredValue4;
      }
      int recoveredValue5 = com.spire.presentation.packages.sprpoa.spr_u251D__u2020_((byte[])(arg0), (int)(0));
      ((com.spire.presentation.packages.sprnra)(this)).spr_u201D_ = recoveredValue5;
      int recoveredValue6 = com.spire.presentation.packages.sprpoa.spr_u251D__u2020_((byte[])(arg0), (int)(4));
      ((com.spire.presentation.packages.sprnra)(this)).spr_u2020_ = recoveredValue6;
      int recoveredValue7 = ((com.spire.presentation.packages.sprnra)(this)).spr_u2020_;
      int recoveredValue8 = (recoveredValue7 + 7);
      int recoveredValue9 = (recoveredValue8 >>> 3);
      int recoveredValue10 = ((com.spire.presentation.packages.sprnra)(this)).spr_u201D_;
      int recoveredValue11 = (recoveredValue9 * recoveredValue10);
      int recoveredValue12 = recoveredValue11;
      int recoveredValue13 = ((com.spire.presentation.packages.sprnra)(this)).spr_u201D_;
      if (recoveredValue13 <= 0) {
         java.lang.ArithmeticException recoveredValue17 = new java.lang.ArithmeticException((java.lang.String)((com.spire.presentation.packages.sprudy.spr_u2156__u201C_((java.lang.String)(("?\b.\u00046A9\u0013*\u0000!A1\u0012x\u000f7\u0015x\u00006A=\u000f;\u000e<\u0004<A5\u0000,\u00131\u0019x\u000e.\u0004*A\u001f'pSq"))))));
         throw recoveredValue17;
      } else {
         int recoveredValue18 = arg0.length;
         int recoveredValue19 = (recoveredValue18 - 8);
         if (!(recoveredValue12 == recoveredValue19)) {
            java.lang.ArithmeticException recoveredValue23 = new java.lang.ArithmeticException((java.lang.String)((com.spire.presentation.packages.sprudy.spr_u2156__u201C_((java.lang.String)(("?\b.\u00046A9\u0013*\u0000!A1\u0012x\u000f7\u0015x\u00006A=\u000f;\u000e<\u0004<A5\u0000,\u00131\u0019x\u000e.\u0004*A\u001f'pSq"))))));
            throw recoveredValue23;
         }
         int recoveredValue24 = ((com.spire.presentation.packages.sprnra)(this)).spr_u2020_;
         int recoveredValue25 = (recoveredValue24 + 31);
         int recoveredValue26 = (recoveredValue25 >>> 5);
         this.spr_u203C_ = recoveredValue26;
         int recoveredValue27 = ((com.spire.presentation.packages.sprnra)(this)).spr_u201D_;
         int recoveredValue28 = ((com.spire.presentation.packages.sprjta)(this)).spr_u203C_;
         int[][] recoveredValue29 = new int[recoveredValue27][recoveredValue28];
         this.spr_u2031_ = recoveredValue29;
         int recoveredValue30 = ((com.spire.presentation.packages.sprnra)(this)).spr_u2020_;
         int recoveredValue31 = (recoveredValue30 >> 5);
         int recoveredValue32 = recoveredValue31;
         int recoveredValue33 = ((com.spire.presentation.packages.sprnra)(this)).spr_u2020_;
         int recoveredValue34 = (recoveredValue33 & 31);
         int recoveredValue35 = recoveredValue34;
         int recoveredValue36 = 8;
         int recoveredValue37 = 0;
         int recoveredValue38 = (int)(recoveredValue36);
         int recoveredValue39 = (int)(recoveredValue37);
         int recoveredValue40 = (int)(0);
         looprecoveredValue41: while (true) {
            int recoveredValue42 = ((com.spire.presentation.packages.sprnra)(this)).spr_u201D_;
            if (recoveredValue40 >= recoveredValue42) {
               return;
            } else {
               int recoveredValue43 = 0;
               int recoveredValue44 = (int)(recoveredValue38);
               int recoveredValue45 = (int)(recoveredValue43);
               int recoveredValue46 = (int)(0);
               looprecoveredValue47: while (true) {
                  if (recoveredValue46 >= recoveredValue32) {
                     int recoveredValue48 = 0;
                     int recoveredValue49 = (int)(recoveredValue44);
                     int recoveredValue50 = (int)(recoveredValue48);
                     int recoveredValue51 = (int)(0);
                     looprecoveredValue52: while (true) {
                        if (recoveredValue51 >= recoveredValue35) {
                           int recoveredValue53 = recoveredValue39 + (1);
                           int recoveredValue54 = (int)(recoveredValue49);
                           int recoveredValue55 = (int)(recoveredValue53);
                           int recoveredValue56 = (int)(recoveredValue53);
                           recoveredValue38 = recoveredValue54;
                           recoveredValue39 = recoveredValue55;
                           recoveredValue40 = recoveredValue56;
                           continue looprecoveredValue41;
                        } else {
                           int[][] recoveredValue57 = ((com.spire.presentation.packages.sprjta)(this)).spr_u2031_;
                           int[] recoveredValue58 = recoveredValue57[recoveredValue39];
                           int recoveredValue59 = recoveredValue58[recoveredValue32];
                           byte recoveredValue60 = arg0[recoveredValue49];
                           int recoveredValue61 = (recoveredValue60 & 255);
                           int recoveredValue62 = recoveredValue49 + (1);
                           int recoveredValue63 = (recoveredValue61 << recoveredValue50);
                           int recoveredValue64 = (recoveredValue59 ^ recoveredValue63);
                           int recoveredValue65 = recoveredValue50 + (8);
                           recoveredValue58[recoveredValue32] = recoveredValue64;
                           int recoveredValue66 = (int)(recoveredValue62);
                           int recoveredValue67 = (int)(recoveredValue65);
                           int recoveredValue68 = (int)(recoveredValue65);
                           recoveredValue49 = recoveredValue66;
                           recoveredValue50 = recoveredValue67;
                           recoveredValue51 = recoveredValue68;
                           continue looprecoveredValue52;
                        }
                     }
                  } else {
                     int[][] recoveredValue69 = ((com.spire.presentation.packages.sprjta)(this)).spr_u2031_;
                     int[] recoveredValue70 = recoveredValue69[recoveredValue39];
                     int recoveredValue71 = com.spire.presentation.packages.sprpoa.spr_u251D__u2020_((byte[])(arg0), (int)(recoveredValue44));
                     int recoveredValue72 = recoveredValue45 + (1);
                     recoveredValue70[recoveredValue45] = recoveredValue71;
                     int recoveredValue73 = recoveredValue44 + (4);
                     int recoveredValue74 = (int)(recoveredValue73);
                     int recoveredValue75 = (int)(recoveredValue72);
                     int recoveredValue76 = (int)(recoveredValue72);
                     recoveredValue44 = recoveredValue74;
                     recoveredValue45 = recoveredValue75;
                     recoveredValue46 = recoveredValue76;
                     continue looprecoveredValue47;
                  }
               }
            }
         }
      }
   }
}
