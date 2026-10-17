package com.spire.presentation.packages;

public class spryta {
   private int spr_u201D_;
   private long[] spr_u2031_;

   @Override
   public java.lang.Object clone() {
      com.spire.presentation.packages.spryta recoveredValue4 = new com.spire.presentation.packages.spryta((long[])(((long[])((((long[])((this.spr_u2031_))).clone())))));
      int recoveredValue5 = this.spr_u201D_;
      recoveredValue4.spr_u201D_ = recoveredValue5;
      return (java.lang.Object)(recoveredValue4);
   }

   public void spr_u25A8__u2021_/* $VF was: spr▨‡ */(int i) {
      long j = ((long)i << 24) + i;

      int k;
      for (int l = k = 0; l < this.spr_u2031_.length; l = k) {
         int i1 = k;
         long j1 = this.spr_u2031_[k] << 1 & j;
         k++;
         this.spr_u2031_[i1] = j1;
      }
   }

   public void spr_u2506__u2020_/* $VF was: spr┆† */(spryta spryta, int i) {
      long j = ((long)i << 24) + i;

      int k;
      for (int l = k = 0; l < spryta.spr_u2031_.length; l = k) {
         int i1 = k;
         long j1 = 140737496743936L + this.spr_u2031_[k] - spryta.spr_u2031_[k] & j;
         k++;
         this.spr_u2031_[i1] = j1;
      }
   }

   

   @Override
   public boolean equals(Object object) {
      return object instanceof spryta ? sprzra.spr_u250D__u201D_/* $VF was: spr┍” */(this.spr_u2031_, ((spryta)object).spr_u2031_) : false;
   }

   public com.spire.presentation.packages.spryta spr_u252C__u2020_(com.spire.presentation.packages.spryta arg0) {
      long[] recoveredValue0 = ((com.spire.presentation.packages.spryta)(this)).spr_u2031_;
      int recoveredValue1 = recoveredValue0.length;
      int recoveredValue2 = recoveredValue1;
      long[] recoveredValue3 = ((com.spire.presentation.packages.spryta)(arg0)).spr_u2031_;
      int recoveredValue4 = recoveredValue3.length;
      if (recoveredValue4 != recoveredValue2) {
         java.lang.IllegalArgumentException recoveredValue8 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprycga.spr_u2156__u201C_((java.lang.String)((";I\u0018^\u0010NUS\u0013\u001c\u0016S\u0010Z\u0013U\u0016U\u0010R\u0001OUQ\u0000O\u0001\u001c\u0017YUH\u001dYUO\u0014Q\u0010"))))));
         throw recoveredValue8;
      } else {
         int recoveredValue9 = ((com.spire.presentation.packages.spryta)(this)).spr_u201D_;
         int recoveredValue10 = ((com.spire.presentation.packages.spryta)(arg0)).spr_u201D_;
         if (!(recoveredValue9 == recoveredValue10)) {
            java.lang.IllegalArgumentException recoveredValue14 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprycga.spr_u2156__u201C_((java.lang.String)((";I\u0018^\u0010NUS\u0013\u001c\u0016S\u0010Z\u0013U\u0016U\u0010R\u0001OUQ\u0000O\u0001\u001c\u0017YUH\u001dYUO\u0014Q\u0010"))))));
            throw recoveredValue14;
         }
         com.spire.presentation.packages.spryta recoveredValue15 = this.spr_u2023__u2020_((com.spire.presentation.packages.spryta)(arg0));
         com.spire.presentation.packages.spryta recoveredValue16 = recoveredValue15;
         long[] recoveredValue17 = ((com.spire.presentation.packages.spryta)(recoveredValue15)).spr_u2031_;
         int recoveredValue18 = recoveredValue17.length;
         if (recoveredValue18 <= recoveredValue2) {
            com.spire.presentation.packages.spryta recoveredValue21 = new com.spire.presentation.packages.spryta((long[])((((com.spire.presentation.packages.spryta)(recoveredValue16)).spr_u2031_)));
            com.spire.presentation.packages.spryta recoveredValue22 = recoveredValue21;
            int recoveredValue23 = ((com.spire.presentation.packages.spryta)(this)).spr_u201D_;
            ((com.spire.presentation.packages.spryta)(recoveredValue21)).spr_u201D_ = recoveredValue23;
            return (com.spire.presentation.packages.spryta)(recoveredValue21);
         } else {
            int recoveredValue24 = ((com.spire.presentation.packages.spryta)(this)).spr_u201D_;
            int recoveredValue25 = (recoveredValue24 % 2);
            if (recoveredValue25 != 0) {
               int recoveredValue26 = recoveredValue2;
               int recoveredValue27 = (int)(recoveredValue26);
               int recoveredValue28 = (int)(recoveredValue2);
               looprecoveredValue29: while (true) {
                  long[] recoveredValue30 = ((com.spire.presentation.packages.spryta)(recoveredValue16)).spr_u2031_;
                  int recoveredValue31 = recoveredValue30.length;
                  if (recoveredValue28 >= recoveredValue31) {
                     long[] recoveredValue32 = ((com.spire.presentation.packages.spryta)(recoveredValue16)).spr_u2031_;
                     long[] recoveredValue33 = com.spire.presentation.packages.sprzra.spr_u244A__u2021_((long[])(recoveredValue32), (int)(recoveredValue2));
                     ((com.spire.presentation.packages.spryta)(recoveredValue16)).spr_u2031_ = recoveredValue33;
                     long[] recoveredValue34 = ((com.spire.presentation.packages.spryta)(recoveredValue16)).spr_u2031_;
                     long[] recoveredValue35 = ((com.spire.presentation.packages.spryta)(recoveredValue16)).spr_u2031_;
                     int recoveredValue36 = recoveredValue35.length;
                     int recoveredValue37 = (recoveredValue36 - 1);
                     long recoveredValue38 = recoveredValue34[recoveredValue37];
                     long recoveredValue39 = (recoveredValue38 & 2047L);
                     recoveredValue34[recoveredValue37] = recoveredValue39;
                     com.spire.presentation.packages.spryta recoveredValue42 = new com.spire.presentation.packages.spryta((long[])((((com.spire.presentation.packages.spryta)(recoveredValue16)).spr_u2031_)));
                     com.spire.presentation.packages.spryta recoveredValue43 = recoveredValue42;
                     int recoveredValue44 = ((com.spire.presentation.packages.spryta)(this)).spr_u201D_;
                     ((com.spire.presentation.packages.spryta)(recoveredValue42)).spr_u201D_ = recoveredValue44;
                     return (com.spire.presentation.packages.spryta)(recoveredValue42);
                  } else {
                     long[] recoveredValue45 = ((com.spire.presentation.packages.spryta)(recoveredValue16)).spr_u2031_;
                     int recoveredValue46 = (recoveredValue27 - recoveredValue2);
                     long[] recoveredValue47 = ((com.spire.presentation.packages.spryta)(recoveredValue16)).spr_u2031_;
                     int recoveredValue48 = (recoveredValue27 - recoveredValue2);
                     long recoveredValue49 = recoveredValue47[recoveredValue48];
                     long[] recoveredValue50 = ((com.spire.presentation.packages.spryta)(recoveredValue16)).spr_u2031_;
                     int recoveredValue51 = (recoveredValue27 - 1);
                     long recoveredValue52 = recoveredValue50[recoveredValue51];
                     long recoveredValue53 = (recoveredValue52 >> 24);
                     long recoveredValue54 = (recoveredValue49 + recoveredValue53);
                     recoveredValue45[recoveredValue46] = recoveredValue54;
                     long[] recoveredValue55 = ((com.spire.presentation.packages.spryta)(recoveredValue16)).spr_u2031_;
                     int recoveredValue56 = (recoveredValue27 - recoveredValue2);
                     long[] recoveredValue57 = ((com.spire.presentation.packages.spryta)(recoveredValue16)).spr_u2031_;
                     int recoveredValue58 = (recoveredValue27 - recoveredValue2);
                     long recoveredValue59 = recoveredValue57[recoveredValue58];
                     long[] recoveredValue60 = ((com.spire.presentation.packages.spryta)(recoveredValue16)).spr_u2031_;
                     long recoveredValue61 = recoveredValue60[recoveredValue27];
                     long recoveredValue62 = (recoveredValue61 & 2047L);
                     long recoveredValue63 = (recoveredValue62 << 24);
                     long recoveredValue64 = (recoveredValue59 + recoveredValue63);
                     recoveredValue55[recoveredValue56] = recoveredValue64;
                     long[] recoveredValue65 = ((com.spire.presentation.packages.spryta)(recoveredValue16)).spr_u2031_;
                     int recoveredValue66 = (recoveredValue27 - recoveredValue2);
                     long recoveredValue67 = recoveredValue65[recoveredValue66];
                     long recoveredValue68 = (recoveredValue67 & 34342963199L);
                     int recoveredValue69 = recoveredValue27 + (1);
                     recoveredValue65[recoveredValue66] = recoveredValue68;
                     int recoveredValue70 = (int)(recoveredValue69);
                     int recoveredValue71 = (int)(recoveredValue69);
                     recoveredValue27 = recoveredValue70;
                     recoveredValue28 = recoveredValue71;
                     continue looprecoveredValue29;
                  }
               }
            } else {
               int recoveredValue72 = recoveredValue2;
               int recoveredValue73 = (int)(recoveredValue72);
               int recoveredValue74 = (int)(recoveredValue2);
               looprecoveredValue75: while (true) {
                  long[] recoveredValue76 = ((com.spire.presentation.packages.spryta)(recoveredValue16)).spr_u2031_;
                  int recoveredValue77 = recoveredValue76.length;
                  if (recoveredValue74 >= recoveredValue77) {
                     long[] recoveredValue78 = ((com.spire.presentation.packages.spryta)(recoveredValue16)).spr_u2031_;
                     long[] recoveredValue79 = com.spire.presentation.packages.sprzra.spr_u244A__u2021_((long[])(recoveredValue78), (int)(recoveredValue2));
                     ((com.spire.presentation.packages.spryta)(recoveredValue16)).spr_u2031_ = recoveredValue79;
                     com.spire.presentation.packages.spryta recoveredValue82 = new com.spire.presentation.packages.spryta((long[])((((com.spire.presentation.packages.spryta)(recoveredValue16)).spr_u2031_)));
                     com.spire.presentation.packages.spryta recoveredValue83 = recoveredValue82;
                     int recoveredValue84 = ((com.spire.presentation.packages.spryta)(this)).spr_u201D_;
                     ((com.spire.presentation.packages.spryta)(recoveredValue82)).spr_u201D_ = recoveredValue84;
                     return (com.spire.presentation.packages.spryta)(recoveredValue82);
                  } else {
                     long[] recoveredValue85 = ((com.spire.presentation.packages.spryta)(recoveredValue16)).spr_u2031_;
                     int recoveredValue86 = (recoveredValue73 - recoveredValue2);
                     long[] recoveredValue87 = ((com.spire.presentation.packages.spryta)(recoveredValue16)).spr_u2031_;
                     int recoveredValue88 = (recoveredValue73 - recoveredValue2);
                     long recoveredValue89 = recoveredValue87[recoveredValue88];
                     long[] recoveredValue90 = ((com.spire.presentation.packages.spryta)(recoveredValue16)).spr_u2031_;
                     long recoveredValue91 = recoveredValue90[recoveredValue73];
                     long recoveredValue92 = (recoveredValue89 + recoveredValue91);
                     long recoveredValue93 = (recoveredValue92 & 34342963199L);
                     int recoveredValue94 = recoveredValue73 + (1);
                     recoveredValue85[recoveredValue86] = recoveredValue93;
                     int recoveredValue95 = (int)(recoveredValue94);
                     int recoveredValue96 = (int)(recoveredValue94);
                     recoveredValue73 = recoveredValue95;
                     recoveredValue74 = recoveredValue96;
                     continue looprecoveredValue75;
                  }
               }
            }
         }
      }
   }

   public sprama spr_u2247_/* $VF was: spr≇ */() {
      int[] aint1 = new int[this.spr_u201D_];
      boolean flag = true;
      int[] aint = aint1;
      int i = 0;

      int j;
      for (int k = j = 0; k < this.spr_u2031_.length; k = ++j) {
         aint[i++] = (int)(this.spr_u2031_[j] & 2047L);
         if (i < this.spr_u201D_) {
            aint[i++] = (int)(this.spr_u2031_[j] >> 24 & 2047L);
         }
      }

      return new sprama(aint);
   }

   private com.spire.presentation.packages.spryta spr_u2023__u2020_(com.spire.presentation.packages.spryta arg0) {
      long[] recoveredValue0 = ((com.spire.presentation.packages.spryta)(this)).spr_u2031_;
      long[] recoveredValue1 = recoveredValue0;
      long[] recoveredValue2 = ((com.spire.presentation.packages.spryta)(arg0)).spr_u2031_;
      long[] recoveredValue3 = recoveredValue2;
      long[] recoveredValue4 = ((com.spire.presentation.packages.spryta)(arg0)).spr_u2031_;
      int recoveredValue5 = recoveredValue4.length;
      int recoveredValue6 = recoveredValue5;
      if (recoveredValue5 > 32) {
         int recoveredValue7 = (recoveredValue6 / 2);
         int recoveredValue8 = recoveredValue7;
         com.spire.presentation.packages.spryta recoveredValue11 = new com.spire.presentation.packages.spryta((long[])((com.spire.presentation.packages.sprzra.spr_u244A__u2021_((long[])(recoveredValue1), (int)(recoveredValue8)))));
         com.spire.presentation.packages.spryta recoveredValue12 = recoveredValue11;
         com.spire.presentation.packages.spryta recoveredValue15 = new com.spire.presentation.packages.spryta((long[])((com.spire.presentation.packages.sprzra.spr_u2103__u201D_((long[])(recoveredValue1), (int)(recoveredValue8), (int)(recoveredValue6)))));
         com.spire.presentation.packages.spryta recoveredValue16 = recoveredValue15;
         com.spire.presentation.packages.spryta recoveredValue19 = new com.spire.presentation.packages.spryta((long[])((com.spire.presentation.packages.sprzra.spr_u244A__u2021_((long[])(recoveredValue3), (int)(recoveredValue8)))));
         com.spire.presentation.packages.spryta recoveredValue20 = recoveredValue19;
         com.spire.presentation.packages.spryta recoveredValue23 = new com.spire.presentation.packages.spryta((long[])((com.spire.presentation.packages.sprzra.spr_u2103__u201D_((long[])(recoveredValue3), (int)(recoveredValue8), (int)(recoveredValue6)))));
         com.spire.presentation.packages.spryta recoveredValue24 = recoveredValue23;
         java.lang.Object recoveredValue25 = ((com.spire.presentation.packages.spryta)(recoveredValue12)).clone();
         com.spire.presentation.packages.spryta recoveredValue26 = (com.spire.presentation.packages.spryta)(recoveredValue25);
         com.spire.presentation.packages.spryta recoveredValue27 = recoveredValue26;
         recoveredValue27.spr_u2019__u2020_((com.spire.presentation.packages.spryta)(recoveredValue16));
         java.lang.Object recoveredValue28 = ((com.spire.presentation.packages.spryta)(recoveredValue20)).clone();
         com.spire.presentation.packages.spryta recoveredValue29 = (com.spire.presentation.packages.spryta)(recoveredValue28);
         com.spire.presentation.packages.spryta recoveredValue30 = recoveredValue29;
         recoveredValue30.spr_u2019__u2020_((com.spire.presentation.packages.spryta)(recoveredValue24));
         com.spire.presentation.packages.spryta recoveredValue31 = recoveredValue12.spr_u2023__u2020_((com.spire.presentation.packages.spryta)(recoveredValue20));
         com.spire.presentation.packages.spryta recoveredValue32 = recoveredValue31;
         com.spire.presentation.packages.spryta recoveredValue33 = recoveredValue16.spr_u2023__u2020_((com.spire.presentation.packages.spryta)(recoveredValue24));
         com.spire.presentation.packages.spryta recoveredValue34 = recoveredValue33;
         com.spire.presentation.packages.spryta recoveredValue35 = recoveredValue27.spr_u2023__u2020_((com.spire.presentation.packages.spryta)(recoveredValue30));
         com.spire.presentation.packages.spryta recoveredValue36 = recoveredValue35;
         recoveredValue36.spr_u2524__u2020_((com.spire.presentation.packages.spryta)(recoveredValue32));
         recoveredValue36.spr_u2524__u2020_((com.spire.presentation.packages.spryta)(recoveredValue34));
         com.spire.presentation.packages.spryta recoveredValue39 = new com.spire.presentation.packages.spryta((int)(((2 * recoveredValue6))));
         com.spire.presentation.packages.spryta recoveredValue40 = recoveredValue39;
         int recoveredValue41 = 0;
         int recoveredValue42 = (int)(recoveredValue41);
         int recoveredValue43 = (int)(0);
         looprecoveredValue44: while (true) {
            long[] recoveredValue45 = ((com.spire.presentation.packages.spryta)(recoveredValue32)).spr_u2031_;
            int recoveredValue46 = recoveredValue45.length;
            if (recoveredValue43 >= recoveredValue46) {
               int recoveredValue47 = 0;
               int recoveredValue48 = (int)(recoveredValue47);
               int recoveredValue49 = (int)(0);
               looprecoveredValue50: while (true) {
                  long[] recoveredValue51 = ((com.spire.presentation.packages.spryta)(recoveredValue36)).spr_u2031_;
                  int recoveredValue52 = recoveredValue51.length;
                  if (recoveredValue49 >= recoveredValue52) {
                     int recoveredValue53 = 0;
                     int recoveredValue54 = (int)(recoveredValue53);
                     int recoveredValue55 = (int)(0);
                     looprecoveredValue56: while (true) {
                        long[] recoveredValue57 = ((com.spire.presentation.packages.spryta)(recoveredValue34)).spr_u2031_;
                        int recoveredValue58 = recoveredValue57.length;
                        if (recoveredValue55 >= recoveredValue58) {
                           return (com.spire.presentation.packages.spryta)(recoveredValue40);
                        } else {
                           long[] recoveredValue59 = ((com.spire.presentation.packages.spryta)(recoveredValue40)).spr_u2031_;
                           int recoveredValue60 = (2 * recoveredValue8);
                           int recoveredValue61 = (recoveredValue60 + recoveredValue54);
                           long[] recoveredValue62 = ((com.spire.presentation.packages.spryta)(recoveredValue40)).spr_u2031_;
                           int recoveredValue63 = (2 * recoveredValue8);
                           int recoveredValue64 = (recoveredValue63 + recoveredValue54);
                           long recoveredValue65 = recoveredValue62[recoveredValue64];
                           long[] recoveredValue66 = ((com.spire.presentation.packages.spryta)(recoveredValue34)).spr_u2031_;
                           long recoveredValue67 = recoveredValue66[recoveredValue54];
                           long recoveredValue68 = (recoveredValue65 + recoveredValue67);
                           long recoveredValue69 = (recoveredValue68 & 34342963199L);
                           int recoveredValue70 = recoveredValue54 + (1);
                           recoveredValue59[recoveredValue61] = recoveredValue69;
                           int recoveredValue71 = (int)(recoveredValue70);
                           int recoveredValue72 = (int)(recoveredValue70);
                           recoveredValue54 = recoveredValue71;
                           recoveredValue55 = recoveredValue72;
                           continue looprecoveredValue56;
                        }
                     }
                  } else {
                     long[] recoveredValue73 = ((com.spire.presentation.packages.spryta)(recoveredValue40)).spr_u2031_;
                     int recoveredValue74 = (recoveredValue8 + recoveredValue48);
                     long[] recoveredValue75 = ((com.spire.presentation.packages.spryta)(recoveredValue40)).spr_u2031_;
                     int recoveredValue76 = (recoveredValue8 + recoveredValue48);
                     long recoveredValue77 = recoveredValue75[recoveredValue76];
                     long[] recoveredValue78 = ((com.spire.presentation.packages.spryta)(recoveredValue36)).spr_u2031_;
                     long recoveredValue79 = recoveredValue78[recoveredValue48];
                     long recoveredValue80 = (recoveredValue77 + recoveredValue79);
                     long recoveredValue81 = (recoveredValue80 & 34342963199L);
                     int recoveredValue82 = recoveredValue48 + (1);
                     recoveredValue73[recoveredValue74] = recoveredValue81;
                     int recoveredValue83 = (int)(recoveredValue82);
                     int recoveredValue84 = (int)(recoveredValue82);
                     recoveredValue48 = recoveredValue83;
                     recoveredValue49 = recoveredValue84;
                     continue looprecoveredValue50;
                  }
               }
            } else {
               long[] recoveredValue85 = ((com.spire.presentation.packages.spryta)(recoveredValue40)).spr_u2031_;
               long[] recoveredValue86 = ((com.spire.presentation.packages.spryta)(recoveredValue32)).spr_u2031_;
               long recoveredValue87 = recoveredValue86[recoveredValue42];
               long recoveredValue88 = (recoveredValue87 & 34342963199L);
               int recoveredValue89 = recoveredValue42 + (1);
               recoveredValue85[recoveredValue42] = recoveredValue88;
               int recoveredValue90 = (int)(recoveredValue89);
               int recoveredValue91 = (int)(recoveredValue89);
               recoveredValue42 = recoveredValue90;
               recoveredValue43 = recoveredValue91;
               continue looprecoveredValue44;
            }
         }
      } else {
         int recoveredValue92 = (2 * recoveredValue6);
         int recoveredValue93 = recoveredValue92;
         com.spire.presentation.packages.spryta recoveredValue96 = new com.spire.presentation.packages.spryta((long[])((new long[recoveredValue93])));
         com.spire.presentation.packages.spryta recoveredValue97 = recoveredValue96;
         int recoveredValue98 = 0;
         int recoveredValue99 = (int)(recoveredValue98);
         int recoveredValue100 = (int)(0);
         looprecoveredValue101: while (true) {
            if (recoveredValue100 >= recoveredValue93) {
               return (com.spire.presentation.packages.spryta)(recoveredValue97);
            } else {
               int recoveredValue102 = (recoveredValue99 - recoveredValue6);
               int recoveredValue103 = (recoveredValue102 + 1);
               int recoveredValue104 = java.lang.Math.max((int)(0), (int)(recoveredValue103));
               int recoveredValue105 = recoveredValue104;
               int recoveredValue106 = (int)(recoveredValue105);
               int recoveredValue107 = (int)(recoveredValue104);
               looprecoveredValue108: while (true) {
                  int recoveredValue109 = (recoveredValue6 - 1);
                  int recoveredValue110 = java.lang.Math.min((int)(recoveredValue99), (int)(recoveredValue109));
                  if (recoveredValue107 > recoveredValue110) {
                     int recoveredValue111 = recoveredValue99 + (1);
                     int recoveredValue112 = (int)(recoveredValue111);
                     int recoveredValue113 = (int)(recoveredValue111);
                     recoveredValue99 = recoveredValue112;
                     recoveredValue100 = recoveredValue113;
                     continue looprecoveredValue101;
                  } else {
                     int recoveredValue114 = (recoveredValue99 - recoveredValue106);
                     long recoveredValue115 = recoveredValue1[recoveredValue114];
                     long recoveredValue116 = recoveredValue3[recoveredValue106];
                     long recoveredValue117 = (recoveredValue115 * recoveredValue116);
                     long recoveredValue118 = recoveredValue117;
                     long recoveredValue119 = (recoveredValue118 & 2047L);
                     long recoveredValue120 = (34342961152L + recoveredValue119);
                     long recoveredValue121 = (recoveredValue118 & recoveredValue120);
                     long recoveredValue122 = recoveredValue121;
                     long recoveredValue123 = (recoveredValue118 >>> 48);
                     long recoveredValue124 = (recoveredValue123 & 2047L);
                     long recoveredValue125 = recoveredValue124;
                     long[] recoveredValue126 = ((com.spire.presentation.packages.spryta)(recoveredValue97)).spr_u2031_;
                     long[] recoveredValue127 = ((com.spire.presentation.packages.spryta)(recoveredValue97)).spr_u2031_;
                     long recoveredValue128 = recoveredValue127[recoveredValue99];
                     long recoveredValue129 = (recoveredValue128 + recoveredValue122);
                     long recoveredValue130 = (recoveredValue129 & 34342963199L);
                     recoveredValue126[recoveredValue99] = recoveredValue130;
                     long[] recoveredValue131 = ((com.spire.presentation.packages.spryta)(recoveredValue97)).spr_u2031_;
                     int recoveredValue132 = (recoveredValue99 + 1);
                     long[] recoveredValue133 = ((com.spire.presentation.packages.spryta)(recoveredValue97)).spr_u2031_;
                     int recoveredValue134 = (recoveredValue99 + 1);
                     long recoveredValue135 = recoveredValue133[recoveredValue134];
                     long recoveredValue136 = (recoveredValue135 + recoveredValue125);
                     long recoveredValue137 = (recoveredValue136 & 34342963199L);
                     int recoveredValue138 = recoveredValue106 + (1);
                     recoveredValue131[recoveredValue132] = recoveredValue137;
                     int recoveredValue139 = (int)(recoveredValue138);
                     int recoveredValue140 = (int)(recoveredValue138);
                     recoveredValue106 = recoveredValue139;
                     recoveredValue107 = recoveredValue140;
                     continue looprecoveredValue108;
                  }
               }
            }
         }
      }
   }

   private void spr_u2524__u2020_(com.spire.presentation.packages.spryta arg0) {
      long[] recoveredValue0 = ((com.spire.presentation.packages.spryta)(arg0)).spr_u2031_;
      int recoveredValue1 = recoveredValue0.length;
      long[] recoveredValue2 = ((com.spire.presentation.packages.spryta)(this)).spr_u2031_;
      int recoveredValue3 = recoveredValue2.length;
      if (recoveredValue1 <= recoveredValue3) {
         int recoveredValue4 = 0;
         int recoveredValue5 = (int)(recoveredValue4);
         int recoveredValue6 = (int)(0);
         looprecoveredValue7: while (true) {
            long[] recoveredValue8 = ((com.spire.presentation.packages.spryta)(arg0)).spr_u2031_;
            int recoveredValue9 = recoveredValue8.length;
            if (recoveredValue6 >= recoveredValue9) {
               return;
            } else {
               long[] recoveredValue10 = ((com.spire.presentation.packages.spryta)(this)).spr_u2031_;
               long[] recoveredValue11 = ((com.spire.presentation.packages.spryta)(this)).spr_u2031_;
               long recoveredValue12 = recoveredValue11[recoveredValue5];
               long recoveredValue13 = (140737496743936L + recoveredValue12);
               long[] recoveredValue14 = ((com.spire.presentation.packages.spryta)(arg0)).spr_u2031_;
               long recoveredValue15 = recoveredValue14[recoveredValue5];
               long recoveredValue16 = (recoveredValue13 - recoveredValue15);
               long recoveredValue17 = (recoveredValue16 & 34342963199L);
               int recoveredValue18 = recoveredValue5 + (1);
               recoveredValue10[recoveredValue5] = recoveredValue17;
               int recoveredValue19 = (int)(recoveredValue18);
               int recoveredValue20 = (int)(recoveredValue18);
               recoveredValue5 = recoveredValue19;
               recoveredValue6 = recoveredValue20;
               continue looprecoveredValue7;
            }
         }
      } else {
         long[] recoveredValue21 = ((com.spire.presentation.packages.spryta)(this)).spr_u2031_;
         long[] recoveredValue22 = ((com.spire.presentation.packages.spryta)(arg0)).spr_u2031_;
         int recoveredValue23 = recoveredValue22.length;
         long[] recoveredValue24 = com.spire.presentation.packages.sprzra.spr_u244A__u2021_((long[])(recoveredValue21), (int)(recoveredValue23));
         ((com.spire.presentation.packages.spryta)(this)).spr_u2031_ = recoveredValue24;
         int recoveredValue25 = 0;
         int recoveredValue26 = (int)(recoveredValue25);
         int recoveredValue27 = (int)(0);
         looprecoveredValue28: while (true) {
            long[] recoveredValue29 = ((com.spire.presentation.packages.spryta)(arg0)).spr_u2031_;
            int recoveredValue30 = recoveredValue29.length;
            if (recoveredValue27 >= recoveredValue30) {
               return;
            } else {
               long[] recoveredValue31 = ((com.spire.presentation.packages.spryta)(this)).spr_u2031_;
               long[] recoveredValue32 = ((com.spire.presentation.packages.spryta)(this)).spr_u2031_;
               long recoveredValue33 = recoveredValue32[recoveredValue26];
               long recoveredValue34 = (140737496743936L + recoveredValue33);
               long[] recoveredValue35 = ((com.spire.presentation.packages.spryta)(arg0)).spr_u2031_;
               long recoveredValue36 = recoveredValue35[recoveredValue26];
               long recoveredValue37 = (recoveredValue34 - recoveredValue36);
               long recoveredValue38 = (recoveredValue37 & 34342963199L);
               int recoveredValue39 = recoveredValue26 + (1);
               recoveredValue31[recoveredValue26] = recoveredValue38;
               int recoveredValue40 = (int)(recoveredValue39);
               int recoveredValue41 = (int)(recoveredValue39);
               recoveredValue26 = recoveredValue40;
               recoveredValue27 = recoveredValue41;
               continue looprecoveredValue28;
            }
         }
      }
   }

   private void spr_u2019__u2020_(com.spire.presentation.packages.spryta arg0) {
      long[] recoveredValue0 = ((com.spire.presentation.packages.spryta)(arg0)).spr_u2031_;
      int recoveredValue1 = recoveredValue0.length;
      long[] recoveredValue2 = ((com.spire.presentation.packages.spryta)(this)).spr_u2031_;
      int recoveredValue3 = recoveredValue2.length;
      if (recoveredValue1 <= recoveredValue3) {
         int recoveredValue4 = 0;
         int recoveredValue5 = (int)(recoveredValue4);
         int recoveredValue6 = (int)(0);
         looprecoveredValue7: while (true) {
            long[] recoveredValue8 = ((com.spire.presentation.packages.spryta)(arg0)).spr_u2031_;
            int recoveredValue9 = recoveredValue8.length;
            if (recoveredValue6 >= recoveredValue9) {
               return;
            } else {
               long[] recoveredValue10 = ((com.spire.presentation.packages.spryta)(this)).spr_u2031_;
               long[] recoveredValue11 = ((com.spire.presentation.packages.spryta)(this)).spr_u2031_;
               long recoveredValue12 = recoveredValue11[recoveredValue5];
               long[] recoveredValue13 = ((com.spire.presentation.packages.spryta)(arg0)).spr_u2031_;
               long recoveredValue14 = recoveredValue13[recoveredValue5];
               long recoveredValue15 = (recoveredValue12 + recoveredValue14);
               long recoveredValue16 = (recoveredValue15 & 34342963199L);
               int recoveredValue17 = recoveredValue5 + (1);
               recoveredValue10[recoveredValue5] = recoveredValue16;
               int recoveredValue18 = (int)(recoveredValue17);
               int recoveredValue19 = (int)(recoveredValue17);
               recoveredValue5 = recoveredValue18;
               recoveredValue6 = recoveredValue19;
               continue looprecoveredValue7;
            }
         }
      } else {
         long[] recoveredValue20 = ((com.spire.presentation.packages.spryta)(this)).spr_u2031_;
         long[] recoveredValue21 = ((com.spire.presentation.packages.spryta)(arg0)).spr_u2031_;
         int recoveredValue22 = recoveredValue21.length;
         long[] recoveredValue23 = com.spire.presentation.packages.sprzra.spr_u244A__u2021_((long[])(recoveredValue20), (int)(recoveredValue22));
         ((com.spire.presentation.packages.spryta)(this)).spr_u2031_ = recoveredValue23;
         int recoveredValue24 = 0;
         int recoveredValue25 = (int)(recoveredValue24);
         int recoveredValue26 = (int)(0);
         looprecoveredValue27: while (true) {
            long[] recoveredValue28 = ((com.spire.presentation.packages.spryta)(arg0)).spr_u2031_;
            int recoveredValue29 = recoveredValue28.length;
            if (recoveredValue26 >= recoveredValue29) {
               return;
            } else {
               long[] recoveredValue30 = ((com.spire.presentation.packages.spryta)(this)).spr_u2031_;
               long[] recoveredValue31 = ((com.spire.presentation.packages.spryta)(this)).spr_u2031_;
               long recoveredValue32 = recoveredValue31[recoveredValue25];
               long[] recoveredValue33 = ((com.spire.presentation.packages.spryta)(arg0)).spr_u2031_;
               long recoveredValue34 = recoveredValue33[recoveredValue25];
               long recoveredValue35 = (recoveredValue32 + recoveredValue34);
               long recoveredValue36 = (recoveredValue35 & 34342963199L);
               int recoveredValue37 = recoveredValue25 + (1);
               recoveredValue30[recoveredValue25] = recoveredValue36;
               int recoveredValue38 = (int)(recoveredValue37);
               int recoveredValue39 = (int)(recoveredValue37);
               recoveredValue25 = recoveredValue38;
               recoveredValue26 = recoveredValue39;
               continue looprecoveredValue27;
            }
         }
      }
   }


   private spryta(long[] arg0) {
      super();
      this.spr_u2031_ = arg0;
      return;
   }

   public spryta(com.spire.presentation.packages.sprama arg0) {
      super();
      int[] recoveredValue0 = ((com.spire.presentation.packages.sprama)(arg0)).spr_u2026_;
      int recoveredValue1 = recoveredValue0.length;
      this.spr_u201D_ = recoveredValue1;
      int recoveredValue2 = ((com.spire.presentation.packages.spryta)(this)).spr_u201D_;
      int recoveredValue3 = (recoveredValue2 + 1);
      int recoveredValue4 = (recoveredValue3 / 2);
      long[] recoveredValue5 = new long[recoveredValue4];
      this.spr_u2031_ = recoveredValue5;
      int recoveredValue6 = 0;
      int recoveredValue7 = 0;
      int recoveredValue8 = (int)(recoveredValue6);
      int recoveredValue9 = (int)(recoveredValue7);
      int recoveredValue10 = (int)(0);
      looprecoveredValue11: while (true) {
         int recoveredValue12 = ((com.spire.presentation.packages.spryta)(this)).spr_u201D_;
         if (recoveredValue10 >= recoveredValue12) {
            return;
         } else {
            int[] recoveredValue13 = ((com.spire.presentation.packages.sprama)(arg0)).spr_u2026_;
            int recoveredValue14 = recoveredValue13[recoveredValue9];
            int recoveredValue15 = recoveredValue14;
            int recoveredValue16 = recoveredValue9 + (1);
            int recoveredValue17 = (int)(recoveredValue15);
            int recoveredValue18 = (int)(recoveredValue14);
            looprecoveredValue19: while (true) {
               if (recoveredValue18 >= 0) {
                  int recoveredValue20 = ((com.spire.presentation.packages.spryta)(this)).spr_u201D_;
                  if (recoveredValue16 >= recoveredValue20) {
                     long recoveredValue21 = 0L;
                     long recoveredValue22 = (long)(recoveredValue21);
                     long recoveredValue23 = (long)(recoveredValue21);
                     looprecoveredValue24: while (true) {
                        int recoveredValue25 = (recoveredValue23 > 0L ? 1 : recoveredValue23 == 0L ? 0 : -1);
                        if (recoveredValue25 >= 0) {
                           long[] recoveredValue26 = ((com.spire.presentation.packages.spryta)(this)).spr_u2031_;
                           long recoveredValue27 = (long)(recoveredValue17);
                           long recoveredValue28 = (recoveredValue22 << 24);
                           long recoveredValue29 = (recoveredValue27 + recoveredValue28);
                           int recoveredValue30 = recoveredValue8 + (1);
                           recoveredValue26[recoveredValue8] = recoveredValue29;
                           int recoveredValue31 = (int)(recoveredValue30);
                           int recoveredValue32 = (int)(recoveredValue16);
                           int recoveredValue33 = (int)(recoveredValue16);
                           recoveredValue8 = recoveredValue31;
                           recoveredValue9 = recoveredValue32;
                           recoveredValue10 = recoveredValue33;
                           continue looprecoveredValue11;
                        } else {
                           long recoveredValue34 = (recoveredValue22 + 2048L);
                           long recoveredValue35 = recoveredValue34;
                           long recoveredValue36 = (long)(recoveredValue35);
                           long recoveredValue37 = (long)(recoveredValue34);
                           recoveredValue22 = recoveredValue36;
                           recoveredValue23 = recoveredValue37;
                           continue looprecoveredValue24;
                        }
                     }
                  } else {
                     int[] recoveredValue38 = ((com.spire.presentation.packages.sprama)(arg0)).spr_u2026_;
                     int recoveredValue39 = recoveredValue38[recoveredValue16];
                     long recoveredValue40 = (long)(recoveredValue39);
                     int recoveredValue41 = recoveredValue16 + (1);
                     long recoveredValue42 = recoveredValue40;
                     long recoveredValue43 = (long)(recoveredValue42);
                     long recoveredValue44 = (long)(recoveredValue42);
                     looprecoveredValue45: while (true) {
                        int recoveredValue46 = (recoveredValue44 > 0L ? 1 : recoveredValue44 == 0L ? 0 : -1);
                        if (recoveredValue46 >= 0) {
                           long[] recoveredValue47 = ((com.spire.presentation.packages.spryta)(this)).spr_u2031_;
                           long recoveredValue48 = (long)(recoveredValue17);
                           long recoveredValue49 = (recoveredValue43 << 24);
                           long recoveredValue50 = (recoveredValue48 + recoveredValue49);
                           int recoveredValue51 = recoveredValue8 + (1);
                           recoveredValue47[recoveredValue8] = recoveredValue50;
                           int recoveredValue52 = (int)(recoveredValue51);
                           int recoveredValue53 = (int)(recoveredValue41);
                           int recoveredValue54 = (int)(recoveredValue41);
                           recoveredValue8 = recoveredValue52;
                           recoveredValue9 = recoveredValue53;
                           recoveredValue10 = recoveredValue54;
                           continue looprecoveredValue11;
                        } else {
                           long recoveredValue55 = (recoveredValue43 + 2048L);
                           long recoveredValue56 = recoveredValue55;
                           long recoveredValue57 = (long)(recoveredValue56);
                           long recoveredValue58 = (long)(recoveredValue55);
                           recoveredValue43 = recoveredValue57;
                           recoveredValue44 = recoveredValue58;
                           continue looprecoveredValue45;
                        }
                     }
                  }
               } else {
                  int recoveredValue59 = recoveredValue17 + (2048);
                  int recoveredValue60 = (int)(recoveredValue59);
                  int recoveredValue61 = (int)(recoveredValue59);
                  recoveredValue17 = recoveredValue60;
                  recoveredValue18 = recoveredValue61;
                  continue looprecoveredValue19;
               }
            }
         }
      }
   }

   private spryta(int arg0) {
      super();
      long[] recoveredValue0 = new long[arg0];
      this.spr_u2031_ = recoveredValue0;
      return;
   }
}
