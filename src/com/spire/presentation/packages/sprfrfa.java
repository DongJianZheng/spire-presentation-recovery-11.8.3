package com.spire.presentation.packages;

import java.awt.Color;

public class sprfrfa extends sprbnfa {
   private int spr_u2026_;
   private int[] spr_u203C_;
   private int spr_u201D_;

   @Override
   public void spr_u2540__u2019__uFEFF__u2014_/* $VF was: spr╀’﻿— */(int i) {
      this.spr_u203C_ = sprsmfa.spr_u2516__u201D__uFEFF__u2014_/* $VF was: spr┖”﻿— */(i);
   }

   public void spr_u2508__u201C__uFEFF__u2014_(int[] arg0) {
      ((com.spire.presentation.packages.sprfrfa)(this)).spr_u203C_ = arg0;
      int recoveredValue0 = arg0.length;
      int recoveredValue1 = ((com.spire.presentation.packages.sprbnfa)(this)).spr_u203C_;
      int recoveredValue2 = (recoveredValue0 / recoveredValue1);
      int recoveredValue3 = (recoveredValue2 - 1);
      ((com.spire.presentation.packages.sprfrfa)(this)).spr_u201D_ = recoveredValue3;
      int[] recoveredValue4 = ((com.spire.presentation.packages.sprfrfa)(this)).spr_u203C_;
      int recoveredValue5 = recoveredValue4.length;
      ((com.spire.presentation.packages.sprfrfa)(this)).spr_u2026_ = recoveredValue5;
      return;
   }

   @Override
   public void spr_u258C__u2019__uFEFF__u2014_/* $VF was: spr▌’﻿— */(int[] aint, int i, int j, int k) {
      if (this.spr_u2026_ == this.spr_u203C_.length) {
         this.spr_u2026_ = 0;
      }

      int l;
      for (int j1 = l = 0; j1 < j; j1 = l) {
         int i1 = aint[i];
         int[] aint1 = this.spr_u203C_;
         i++;
         int k1 = this.spr_u2026_++;
         l++;
         aint1[k1] = i1;
      }

      this.spr_u201D_ = k;
   }

   public sprfrfa(int i, int j, double[][] adouble) {
      super(i, j, adouble);
   }

   @Override
   public java.awt.Color spr_u2120__u2019__uFEFF__u2014_(int arg0, int arg1) {
      int recoveredValue0 = (arg0 - 3);
      int recoveredValue1 = com.spire.presentation.packages.sprrgga.spr_u2042__u2022_((int)(0), (int)(recoveredValue0));
      int recoveredValue2 = recoveredValue1;
      int recoveredValue3 = ((com.spire.presentation.packages.sprbnfa)(this)).spr_u203C_;
      int recoveredValue4 = (recoveredValue3 - 1);
      int recoveredValue5 = (arg0 + 3);
      int recoveredValue6 = com.spire.presentation.packages.sprrgga.spr_u2023__u2042__uFEFF__u2014_((int)(recoveredValue4), (int)(recoveredValue5));
      int recoveredValue7 = recoveredValue6;
      int recoveredValue8 = (arg1 - 3);
      int recoveredValue9 = com.spire.presentation.packages.sprrgga.spr_u2042__u2022_((int)(0), (int)(recoveredValue8));
      int recoveredValue10 = recoveredValue9;
      int recoveredValue11 = ((com.spire.presentation.packages.sprbnfa)(this)).spr_u2031_;
      int recoveredValue12 = (recoveredValue11 - 1);
      int recoveredValue13 = (arg1 + 3);
      int recoveredValue14 = com.spire.presentation.packages.sprrgga.spr_u2023__u2042__uFEFF__u2014_((int)(recoveredValue12), (int)(recoveredValue13));
      int recoveredValue15 = recoveredValue14;
      int recoveredValue16 = ((com.spire.presentation.packages.sprfrfa)(this)).spr_u2026_;
      int recoveredValue17 = ((com.spire.presentation.packages.sprfrfa)(this)).spr_u201D_;
      int recoveredValue18 = (recoveredValue17 - recoveredValue15);
      int recoveredValue19 = ((com.spire.presentation.packages.sprbnfa)(this)).spr_u203C_;
      int recoveredValue20 = (recoveredValue18 * recoveredValue19);
      int recoveredValue21 = (recoveredValue16 - recoveredValue20);
      int recoveredValue22 = recoveredValue21;
      double recoveredValue23 = 0.0D;
      double recoveredValue24 = 0.0D;
      double recoveredValue25 = 0.0D;
      double recoveredValue26 = 0.0D;
      double recoveredValue27 = 0.0D;
      int recoveredValue28 = recoveredValue15;
      int recoveredValue29 = (int)(recoveredValue22);
      double recoveredValue30 = (double)(recoveredValue23);
      double recoveredValue31 = (double)(recoveredValue24);
      double recoveredValue32 = (double)(recoveredValue25);
      double recoveredValue33 = (double)(recoveredValue26);
      double recoveredValue34 = (double)(recoveredValue27);
      int recoveredValue35 = (int)(recoveredValue28);
      int recoveredValue36 = (int)(recoveredValue15);
      looprecoveredValue37: while (true) {
         if (recoveredValue36 < recoveredValue10) {
            double recoveredValue38 = (recoveredValue31 / recoveredValue34);
            double recoveredValue39 = (recoveredValue38 + 0.5D);
            int recoveredValue40 = (int)(recoveredValue39);
            int recoveredValue41 = recoveredValue40;
            double recoveredValue42 = (recoveredValue32 / recoveredValue34);
            double recoveredValue43 = (recoveredValue42 + 0.5D);
            int recoveredValue44 = (int)(recoveredValue43);
            int recoveredValue45 = recoveredValue44;
            double recoveredValue46 = (recoveredValue33 / recoveredValue34);
            double recoveredValue47 = (recoveredValue46 + 0.5D);
            int recoveredValue48 = (int)(recoveredValue47);
            int recoveredValue49 = recoveredValue48;
            double recoveredValue50 = (recoveredValue30 / recoveredValue34);
            double recoveredValue51 = (recoveredValue50 + 0.5D);
            int recoveredValue52 = (int)(recoveredValue51);
            int recoveredValue53 = recoveredValue52;
            int recoveredValue58;
            joinrecoveredValue54: {
      if (recoveredValue41 >= 0) {
               recoveredValue58 = (int)(recoveredValue41);
               break joinrecoveredValue54;
            } else {
               int recoveredValue56 = 0;
               recoveredValue58 = (int)(recoveredValue56);
               break joinrecoveredValue54;
            }
            }
            int recoveredValue63;
            joinrecoveredValue59: {
      if (recoveredValue45 >= 0) {
               recoveredValue63 = (int)(recoveredValue45);
               break joinrecoveredValue59;
            } else {
               int recoveredValue61 = 0;
               recoveredValue63 = (int)(recoveredValue61);
               break joinrecoveredValue59;
            }
            }
            int recoveredValue68;
            joinrecoveredValue64: {
      if (recoveredValue49 >= 0) {
               recoveredValue68 = (int)(recoveredValue49);
               break joinrecoveredValue64;
            } else {
               int recoveredValue66 = 0;
               recoveredValue68 = (int)(recoveredValue66);
               break joinrecoveredValue64;
            }
            }
            int recoveredValue73;
            joinrecoveredValue69: {
      if (recoveredValue53 >= 0) {
               recoveredValue73 = (int)(recoveredValue53);
               break joinrecoveredValue69;
            } else {
               int recoveredValue71 = 0;
               recoveredValue73 = (int)(recoveredValue71);
               break joinrecoveredValue69;
            }
            }
            int recoveredValue78;
            joinrecoveredValue74: {
      if (recoveredValue58 <= 255) {
               recoveredValue78 = (int)(recoveredValue58);
               break joinrecoveredValue74;
            } else {
               int recoveredValue76 = 255;
               recoveredValue78 = (int)(recoveredValue76);
               break joinrecoveredValue74;
            }
            }
            int recoveredValue83;
            joinrecoveredValue79: {
      if (recoveredValue63 <= 255) {
               recoveredValue83 = (int)(recoveredValue63);
               break joinrecoveredValue79;
            } else {
               int recoveredValue81 = 255;
               recoveredValue83 = (int)(recoveredValue81);
               break joinrecoveredValue79;
            }
            }
            int recoveredValue88;
            joinrecoveredValue84: {
      if (recoveredValue68 <= 255) {
               recoveredValue88 = (int)(recoveredValue68);
               break joinrecoveredValue84;
            } else {
               int recoveredValue86 = 255;
               recoveredValue88 = (int)(recoveredValue86);
               break joinrecoveredValue84;
            }
            }
            int recoveredValue93;
            joinrecoveredValue89: {
      if (recoveredValue73 <= 255) {
               recoveredValue93 = (int)(recoveredValue73);
               break joinrecoveredValue89;
            } else {
               int recoveredValue91 = 255;
               recoveredValue93 = (int)(recoveredValue91);
               break joinrecoveredValue89;
            }
            }
            java.awt.Color recoveredValue94 = com.spire.presentation.packages.sprlufa.spr_u2579__u2527_((int)(recoveredValue93), (int)(recoveredValue78), (int)(recoveredValue83), (int)(recoveredValue88));
            return (java.awt.Color)(recoveredValue94);
         } else {
            int recoveredValue95 = ((com.spire.presentation.packages.sprbnfa)(this)).spr_u203C_;
            int recoveredValue96 = (recoveredValue29 - recoveredValue95);
            int recoveredValue97 = recoveredValue96;
            int recoveredValue106;
            joinrecoveredValue98: {
      if (recoveredValue96 >= 0) {
               recoveredValue106 = (int)(recoveredValue97);
               break joinrecoveredValue98;
            } else {
               int[] recoveredValue100 = ((com.spire.presentation.packages.sprfrfa)(this)).spr_u203C_;
               int recoveredValue101 = recoveredValue100.length;
               int recoveredValue102 = ((com.spire.presentation.packages.sprbnfa)(this)).spr_u203C_;
               int recoveredValue103 = (recoveredValue101 - recoveredValue102);
               int recoveredValue104 = recoveredValue103;
               recoveredValue106 = (int)(recoveredValue104);
               break joinrecoveredValue98;
            }
            }
            int recoveredValue107 = recoveredValue2;
            double recoveredValue108 = (double)(recoveredValue30);
            double recoveredValue109 = (double)(recoveredValue31);
            double recoveredValue110 = (double)(recoveredValue32);
            double recoveredValue111 = (double)(recoveredValue33);
            double recoveredValue112 = (double)(recoveredValue34);
            int recoveredValue113 = (int)(recoveredValue107);
            int recoveredValue114 = (int)(recoveredValue2);
            looprecoveredValue115: while (true) {
               if (recoveredValue114 > recoveredValue7) {
                  int recoveredValue116 = recoveredValue35 + (-1);
                  int recoveredValue117 = (int)(recoveredValue106);
                  double recoveredValue118 = (double)(recoveredValue108);
                  double recoveredValue119 = (double)(recoveredValue109);
                  double recoveredValue120 = (double)(recoveredValue110);
                  double recoveredValue121 = (double)(recoveredValue111);
                  double recoveredValue122 = (double)(recoveredValue112);
                  int recoveredValue123 = (int)(recoveredValue116);
                  int recoveredValue124 = (int)(recoveredValue116);
                  recoveredValue29 = recoveredValue117;
                  recoveredValue30 = recoveredValue118;
                  recoveredValue31 = recoveredValue119;
                  recoveredValue32 = recoveredValue120;
                  recoveredValue33 = recoveredValue121;
                  recoveredValue34 = recoveredValue122;
                  recoveredValue35 = recoveredValue123;
                  recoveredValue36 = recoveredValue124;
                  continue looprecoveredValue37;
               } else {
                  double[][] recoveredValue125 = ((com.spire.presentation.packages.sprbnfa)(this)).spr_u201D_;
                  int recoveredValue126 = (recoveredValue113 - arg0);
                  int recoveredValue127 = (recoveredValue126 + 3);
                  double[] recoveredValue128 = recoveredValue125[recoveredValue127];
                  int recoveredValue129 = (recoveredValue35 - arg1);
                  int recoveredValue130 = (recoveredValue129 + 3);
                  double recoveredValue131 = recoveredValue128[recoveredValue130];
                  double recoveredValue132 = recoveredValue131;
                  int[] recoveredValue133 = ((com.spire.presentation.packages.sprfrfa)(this)).spr_u203C_;
                  int recoveredValue134 = (recoveredValue113 + recoveredValue106);
                  int recoveredValue135 = recoveredValue133[recoveredValue134];
                  int recoveredValue136 = recoveredValue135;
                  int recoveredValue137 = (recoveredValue135 >> 24);
                  byte recoveredValue138 = (byte)(recoveredValue137);
                  byte recoveredValue139 = recoveredValue138;
                  int recoveredValue140 = (recoveredValue136 >> 16);
                  int recoveredValue141 = (recoveredValue140 & 255);
                  byte recoveredValue142 = (byte)(recoveredValue141);
                  byte recoveredValue143 = recoveredValue142;
                  int recoveredValue144 = (recoveredValue136 >> 8);
                  int recoveredValue145 = (recoveredValue144 & 255);
                  byte recoveredValue146 = (byte)(recoveredValue145);
                  byte recoveredValue147 = recoveredValue146;
                  int recoveredValue148 = (recoveredValue136 & 255);
                  byte recoveredValue149 = (byte)(recoveredValue148);
                  byte recoveredValue150 = recoveredValue149;
                  int recoveredValue151 = (recoveredValue139 & 255);
                  double recoveredValue152 = (double)(recoveredValue151);
                  double recoveredValue153 = (recoveredValue132 * recoveredValue152);
                  double recoveredValue154 = (recoveredValue108 + recoveredValue153);
                  double recoveredValue155 = recoveredValue154;
                  int recoveredValue156 = (recoveredValue143 & 255);
                  double recoveredValue157 = (double)(recoveredValue156);
                  double recoveredValue158 = (recoveredValue132 * recoveredValue157);
                  double recoveredValue159 = (recoveredValue109 + recoveredValue158);
                  double recoveredValue160 = recoveredValue159;
                  int recoveredValue161 = (recoveredValue147 & 255);
                  double recoveredValue162 = (double)(recoveredValue161);
                  double recoveredValue163 = (recoveredValue132 * recoveredValue162);
                  double recoveredValue164 = (recoveredValue110 + recoveredValue163);
                  double recoveredValue165 = recoveredValue164;
                  int recoveredValue166 = (recoveredValue150 & 255);
                  double recoveredValue167 = (double)(recoveredValue166);
                  double recoveredValue168 = (recoveredValue132 * recoveredValue167);
                  double recoveredValue169 = (recoveredValue111 + recoveredValue168);
                  double recoveredValue170 = recoveredValue169;
                  int recoveredValue171 = recoveredValue113 + (1);
                  double recoveredValue172 = (recoveredValue112 + recoveredValue132);
                  double recoveredValue173 = recoveredValue172;
                  double recoveredValue174 = (double)(recoveredValue155);
                  double recoveredValue175 = (double)(recoveredValue160);
                  double recoveredValue176 = (double)(recoveredValue165);
                  double recoveredValue177 = (double)(recoveredValue170);
                  double recoveredValue178 = (double)(recoveredValue173);
                  int recoveredValue179 = (int)(recoveredValue171);
                  int recoveredValue180 = (int)(recoveredValue171);
                  recoveredValue108 = recoveredValue174;
                  recoveredValue109 = recoveredValue175;
                  recoveredValue110 = recoveredValue176;
                  recoveredValue111 = recoveredValue177;
                  recoveredValue112 = recoveredValue178;
                  recoveredValue113 = recoveredValue179;
                  recoveredValue114 = recoveredValue180;
                  continue looprecoveredValue115;
               }
            }
         }
      }
   }
}
