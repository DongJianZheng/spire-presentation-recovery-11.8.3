package com.spire.presentation.packages;

import java.awt.Color;

public class sprmpea extends sprloea {
   private double[] spr_u201D_;
   private final sprkoa spr_u2031_;

   @Override
   public void spr_u00B6__u00B6__uFEFF__u2014_/* $VF was: spr¶¶﻿— */(int[] aint, int[] aint1, byte[] abyte, int i, int j, int k) {
      int l;
      for (int i1 = l = 0; i1 < k; i1 = l) {
         int[] aint3 = new int[1];
         int j1 = 1;
         aint3[0] = i;
         int[] aint2 = aint3;
         byte[] abyte1 = this.spr_u2031_.spr_u2013__u2019_/* $VF was: spr–’ */(abyte, aint2);
         i = aint2[0];
         abyte1[0] = (byte)(0.5 + 100.0 * (abyte1[0] & 0xFF) / 255.0);
         byte[] abyte3 = new byte[sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte1).spr_u2031__u2013_/* $VF was: spr‱– */()];
         boolean flag = true;
         byte[] abyte2 = abyte3;
         sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(
            sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte1),
            0,
            sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte2),
            0,
            sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte1).spr_u2031__u2013_/* $VF was: spr‱– */()
         );
         Color color = this.spr_u2539__u00A7__uFEFF__u2014_/* $VF was: spr┹§﻿— */(abyte2[0], abyte2[1], abyte2[2]);
         int object = aint1[0]++;
         j1 = sprlufa.spr_u2593__u2019__uFEFF__u2014_/* $VF was: spr▓’﻿— */(color);
         l++;
         aint[object] = j1;
      }
   }

   @Override
   public void spr_u2556__u00B6__uFEFF__u2014_/* $VF was: spr╖¶﻿— */() {
      this.spr_u2031_.spr_u222D_/* $VF was: spr∭ */();
   }

   @Override
   public void spr_u25A0__u00A7__uFEFF__u2014_/* $VF was: spr■§﻿— */(byte[] abyte, int i, int j, int k) {
      this.spr_u2031_.spr_u2522__u2018_/* $VF was: spr┢‘ */(abyte, i, j, k);
   }

   public sprmpea(int i, int j, int k, sprcrfa sprcrfa, sprkoa sprkoa) {
      super(i, j, k, sprcrfa.spr_u215C__u2530_/* $VF was: spr⅜┰ */());
      this.spr_u2031_ = sprkoa;
   }

   private java.awt.Color spr_u2539__u00A7__uFEFF__u2014_(double arg0, double arg1, double arg2) {
      this.spr_u2516__u00A7__uFEFF__u2014_((double)(arg0), (double)(arg1), (double)(arg2));
      double[] recoveredValue1 = this.spr_u201D_;
      double recoveredValue2 = recoveredValue1[0];
      double[] recoveredValue3 = this.spr_u201D_;
      double recoveredValue4 = recoveredValue3[1];
      double[] recoveredValue5 = this.spr_u201D_;
      double recoveredValue6 = recoveredValue5[2];
      java.awt.Color recoveredValue7 = this.spr_u2536__u00A7__uFEFF__u2014_((double)(recoveredValue2), (double)(recoveredValue4), (double)(recoveredValue6));
      return (java.awt.Color)(recoveredValue7);
   }

   private void spr_u2516__u00A7__uFEFF__u2014_(double arg0, double arg1, double arg2) {
      double recoveredValue0 = (arg0 + 16.0D);
      double recoveredValue1 = (recoveredValue0 / 116.0D);
      double recoveredValue2 = recoveredValue1;
      double recoveredValue3 = (arg1 / 500.0D);
      double recoveredValue4 = (recoveredValue3 + recoveredValue2);
      double recoveredValue5 = recoveredValue4;
      double recoveredValue6 = (arg2 / 200.0D);
      double recoveredValue7 = (recoveredValue2 - recoveredValue6);
      double recoveredValue8 = recoveredValue7;
      double recoveredValue9 = com.spire.presentation.packages.sprrgga.spr_u258C__u2042__uFEFF__u2014_((double)(recoveredValue2), (double)(3.0D));
      int recoveredValue10 = (recoveredValue9 > 0.008856D ? 1 : recoveredValue9 == 0.008856D ? 0 : -1);
      if (recoveredValue10 <= 0) {
         double recoveredValue11 = (recoveredValue2 - 0.13793103448275862D);
         double recoveredValue12 = (recoveredValue11 / 7.787D);
         double recoveredValue13 = recoveredValue12;
         double recoveredValue14 = com.spire.presentation.packages.sprrgga.spr_u258C__u2042__uFEFF__u2014_((double)(recoveredValue5), (double)(3.0D));
         int recoveredValue15 = (recoveredValue14 > 0.008856D ? 1 : recoveredValue14 == 0.008856D ? 0 : -1);
         if (recoveredValue15 <= 0) {
            double recoveredValue16 = (recoveredValue5 - 0.13793103448275862D);
            double recoveredValue17 = (recoveredValue16 / 7.787D);
            double recoveredValue18 = recoveredValue17;
            double recoveredValue19 = com.spire.presentation.packages.sprrgga.spr_u258C__u2042__uFEFF__u2014_((double)(recoveredValue8), (double)(3.0D));
            int recoveredValue20 = (recoveredValue19 > 0.008856D ? 1 : recoveredValue19 == 0.008856D ? 0 : -1);
            if (recoveredValue20 <= 0) {
               double recoveredValue21 = (recoveredValue8 - 0.13793103448275862D);
               double recoveredValue22 = (recoveredValue21 / 7.787D);
               double recoveredValue23 = recoveredValue22;
               double recoveredValue24 = 95.047D;
               double recoveredValue25 = 100.0D;
               double recoveredValue26 = 108.883D;
               double recoveredValue27 = (recoveredValue24 * recoveredValue18);
               double recoveredValue28 = recoveredValue27;
               double recoveredValue29 = (recoveredValue25 * recoveredValue13);
               double recoveredValue30 = recoveredValue29;
               double recoveredValue31 = (recoveredValue26 * recoveredValue23);
               double recoveredValue32 = recoveredValue31;
               double[] recoveredValue33 = new double[3];
               recoveredValue33[0] = recoveredValue28;
               recoveredValue33[1] = recoveredValue30;
               recoveredValue33[2] = recoveredValue32;
               this.spr_u201D_ = recoveredValue33;
               return;
            } else {
               double recoveredValue34 = com.spire.presentation.packages.sprrgga.spr_u258C__u2042__uFEFF__u2014_((double)(recoveredValue8), (double)(3.0D));
               double recoveredValue35 = recoveredValue34;
               double recoveredValue36 = 95.047D;
               double recoveredValue37 = 100.0D;
               double recoveredValue38 = 108.883D;
               double recoveredValue39 = (recoveredValue36 * recoveredValue18);
               double recoveredValue40 = recoveredValue39;
               double recoveredValue41 = (recoveredValue37 * recoveredValue13);
               double recoveredValue42 = recoveredValue41;
               double recoveredValue43 = (recoveredValue38 * recoveredValue35);
               double recoveredValue44 = recoveredValue43;
               double[] recoveredValue45 = new double[3];
               recoveredValue45[0] = recoveredValue40;
               recoveredValue45[1] = recoveredValue42;
               recoveredValue45[2] = recoveredValue44;
               this.spr_u201D_ = recoveredValue45;
               return;
            }
         } else {
            double recoveredValue46 = com.spire.presentation.packages.sprrgga.spr_u258C__u2042__uFEFF__u2014_((double)(recoveredValue5), (double)(3.0D));
            double recoveredValue47 = recoveredValue46;
            double recoveredValue48 = com.spire.presentation.packages.sprrgga.spr_u258C__u2042__uFEFF__u2014_((double)(recoveredValue8), (double)(3.0D));
            int recoveredValue49 = (recoveredValue48 > 0.008856D ? 1 : recoveredValue48 == 0.008856D ? 0 : -1);
            if (recoveredValue49 <= 0) {
               double recoveredValue50 = (recoveredValue8 - 0.13793103448275862D);
               double recoveredValue51 = (recoveredValue50 / 7.787D);
               double recoveredValue52 = recoveredValue51;
               double recoveredValue53 = 95.047D;
               double recoveredValue54 = 100.0D;
               double recoveredValue55 = 108.883D;
               double recoveredValue56 = (recoveredValue53 * recoveredValue47);
               double recoveredValue57 = recoveredValue56;
               double recoveredValue58 = (recoveredValue54 * recoveredValue13);
               double recoveredValue59 = recoveredValue58;
               double recoveredValue60 = (recoveredValue55 * recoveredValue52);
               double recoveredValue61 = recoveredValue60;
               double[] recoveredValue62 = new double[3];
               recoveredValue62[0] = recoveredValue57;
               recoveredValue62[1] = recoveredValue59;
               recoveredValue62[2] = recoveredValue61;
               this.spr_u201D_ = recoveredValue62;
               return;
            } else {
               double recoveredValue63 = com.spire.presentation.packages.sprrgga.spr_u258C__u2042__uFEFF__u2014_((double)(recoveredValue8), (double)(3.0D));
               double recoveredValue64 = recoveredValue63;
               double recoveredValue65 = 95.047D;
               double recoveredValue66 = 100.0D;
               double recoveredValue67 = 108.883D;
               double recoveredValue68 = (recoveredValue65 * recoveredValue47);
               double recoveredValue69 = recoveredValue68;
               double recoveredValue70 = (recoveredValue66 * recoveredValue13);
               double recoveredValue71 = recoveredValue70;
               double recoveredValue72 = (recoveredValue67 * recoveredValue64);
               double recoveredValue73 = recoveredValue72;
               double[] recoveredValue74 = new double[3];
               recoveredValue74[0] = recoveredValue69;
               recoveredValue74[1] = recoveredValue71;
               recoveredValue74[2] = recoveredValue73;
               this.spr_u201D_ = recoveredValue74;
               return;
            }
         }
      } else {
         double recoveredValue75 = com.spire.presentation.packages.sprrgga.spr_u258C__u2042__uFEFF__u2014_((double)(recoveredValue2), (double)(3.0D));
         double recoveredValue76 = recoveredValue75;
         double recoveredValue77 = com.spire.presentation.packages.sprrgga.spr_u258C__u2042__uFEFF__u2014_((double)(recoveredValue5), (double)(3.0D));
         int recoveredValue78 = (recoveredValue77 > 0.008856D ? 1 : recoveredValue77 == 0.008856D ? 0 : -1);
         if (recoveredValue78 <= 0) {
            double recoveredValue79 = (recoveredValue5 - 0.13793103448275862D);
            double recoveredValue80 = (recoveredValue79 / 7.787D);
            double recoveredValue81 = recoveredValue80;
            double recoveredValue82 = com.spire.presentation.packages.sprrgga.spr_u258C__u2042__uFEFF__u2014_((double)(recoveredValue8), (double)(3.0D));
            int recoveredValue83 = (recoveredValue82 > 0.008856D ? 1 : recoveredValue82 == 0.008856D ? 0 : -1);
            if (recoveredValue83 <= 0) {
               double recoveredValue84 = (recoveredValue8 - 0.13793103448275862D);
               double recoveredValue85 = (recoveredValue84 / 7.787D);
               double recoveredValue86 = recoveredValue85;
               double recoveredValue87 = 95.047D;
               double recoveredValue88 = 100.0D;
               double recoveredValue89 = 108.883D;
               double recoveredValue90 = (recoveredValue87 * recoveredValue81);
               double recoveredValue91 = recoveredValue90;
               double recoveredValue92 = (recoveredValue88 * recoveredValue76);
               double recoveredValue93 = recoveredValue92;
               double recoveredValue94 = (recoveredValue89 * recoveredValue86);
               double recoveredValue95 = recoveredValue94;
               double[] recoveredValue96 = new double[3];
               recoveredValue96[0] = recoveredValue91;
               recoveredValue96[1] = recoveredValue93;
               recoveredValue96[2] = recoveredValue95;
               this.spr_u201D_ = recoveredValue96;
               return;
            } else {
               double recoveredValue97 = com.spire.presentation.packages.sprrgga.spr_u258C__u2042__uFEFF__u2014_((double)(recoveredValue8), (double)(3.0D));
               double recoveredValue98 = recoveredValue97;
               double recoveredValue99 = 95.047D;
               double recoveredValue100 = 100.0D;
               double recoveredValue101 = 108.883D;
               double recoveredValue102 = (recoveredValue99 * recoveredValue81);
               double recoveredValue103 = recoveredValue102;
               double recoveredValue104 = (recoveredValue100 * recoveredValue76);
               double recoveredValue105 = recoveredValue104;
               double recoveredValue106 = (recoveredValue101 * recoveredValue98);
               double recoveredValue107 = recoveredValue106;
               double[] recoveredValue108 = new double[3];
               recoveredValue108[0] = recoveredValue103;
               recoveredValue108[1] = recoveredValue105;
               recoveredValue108[2] = recoveredValue107;
               this.spr_u201D_ = recoveredValue108;
               return;
            }
         } else {
            double recoveredValue109 = com.spire.presentation.packages.sprrgga.spr_u258C__u2042__uFEFF__u2014_((double)(recoveredValue5), (double)(3.0D));
            double recoveredValue110 = recoveredValue109;
            double recoveredValue111 = com.spire.presentation.packages.sprrgga.spr_u258C__u2042__uFEFF__u2014_((double)(recoveredValue8), (double)(3.0D));
            int recoveredValue112 = (recoveredValue111 > 0.008856D ? 1 : recoveredValue111 == 0.008856D ? 0 : -1);
            if (recoveredValue112 <= 0) {
               double recoveredValue113 = (recoveredValue8 - 0.13793103448275862D);
               double recoveredValue114 = (recoveredValue113 / 7.787D);
               double recoveredValue115 = recoveredValue114;
               double recoveredValue116 = 95.047D;
               double recoveredValue117 = 100.0D;
               double recoveredValue118 = 108.883D;
               double recoveredValue119 = (recoveredValue116 * recoveredValue110);
               double recoveredValue120 = recoveredValue119;
               double recoveredValue121 = (recoveredValue117 * recoveredValue76);
               double recoveredValue122 = recoveredValue121;
               double recoveredValue123 = (recoveredValue118 * recoveredValue115);
               double recoveredValue124 = recoveredValue123;
               double[] recoveredValue125 = new double[3];
               recoveredValue125[0] = recoveredValue120;
               recoveredValue125[1] = recoveredValue122;
               recoveredValue125[2] = recoveredValue124;
               this.spr_u201D_ = recoveredValue125;
               return;
            } else {
               double recoveredValue126 = com.spire.presentation.packages.sprrgga.spr_u258C__u2042__uFEFF__u2014_((double)(recoveredValue8), (double)(3.0D));
               double recoveredValue127 = recoveredValue126;
               double recoveredValue128 = 95.047D;
               double recoveredValue129 = 100.0D;
               double recoveredValue130 = 108.883D;
               double recoveredValue131 = (recoveredValue128 * recoveredValue110);
               double recoveredValue132 = recoveredValue131;
               double recoveredValue133 = (recoveredValue129 * recoveredValue76);
               double recoveredValue134 = recoveredValue133;
               double recoveredValue135 = (recoveredValue130 * recoveredValue127);
               double recoveredValue136 = recoveredValue135;
               double[] recoveredValue137 = new double[3];
               recoveredValue137[0] = recoveredValue132;
               recoveredValue137[1] = recoveredValue134;
               recoveredValue137[2] = recoveredValue136;
               this.spr_u201D_ = recoveredValue137;
               return;
            }
         }
      }
   }

   private java.awt.Color spr_u2536__u00A7__uFEFF__u2014_(double arg0, double arg1, double arg2) {
      double recoveredValue0 = (arg0 / 100.0D);
      double recoveredValue1 = recoveredValue0;
      double recoveredValue2 = (arg1 / 100.0D);
      double recoveredValue3 = recoveredValue2;
      double recoveredValue4 = (arg2 / 100.0D);
      double recoveredValue5 = recoveredValue4;
      double recoveredValue6 = (3.2406D * recoveredValue1);
      double recoveredValue7 = (-1.5372D * recoveredValue3);
      double recoveredValue8 = (recoveredValue6 + recoveredValue7);
      double recoveredValue9 = (-0.4986D * recoveredValue5);
      double recoveredValue10 = (recoveredValue8 + recoveredValue9);
      double recoveredValue11 = recoveredValue10;
      double recoveredValue12 = (-0.9689D * recoveredValue1);
      double recoveredValue13 = (1.8758D * recoveredValue3);
      double recoveredValue14 = (recoveredValue12 + recoveredValue13);
      double recoveredValue15 = (0.0415D * recoveredValue5);
      double recoveredValue16 = (recoveredValue14 + recoveredValue15);
      double recoveredValue17 = recoveredValue16;
      double recoveredValue18 = (0.0557D * recoveredValue1);
      double recoveredValue19 = (-0.204D * recoveredValue3);
      double recoveredValue20 = (recoveredValue18 + recoveredValue19);
      double recoveredValue21 = (1.057D * recoveredValue5);
      double recoveredValue22 = (recoveredValue20 + recoveredValue21);
      double recoveredValue23 = recoveredValue22;
      int recoveredValue24 = (recoveredValue11 > 0.0031308D ? 1 : recoveredValue11 == 0.0031308D ? 0 : -1);
      double recoveredValue34;
      joinrecoveredValue25: {
if (recoveredValue24 <= 0) {
         double recoveredValue26 = (12.92D * recoveredValue11);
         double recoveredValue27 = recoveredValue26;
         recoveredValue34 = (double)(recoveredValue27);
         break joinrecoveredValue25;
      } else {
         double recoveredValue29 = com.spire.presentation.packages.sprrgga.spr_u258C__u2042__uFEFF__u2014_((double)(recoveredValue11), (double)(0.4166666666666667D));
         double recoveredValue30 = (1.055D * recoveredValue29);
         double recoveredValue31 = (recoveredValue30 - 0.055D);
         double recoveredValue32 = recoveredValue31;
         recoveredValue34 = (double)(recoveredValue32);
         break joinrecoveredValue25;
      }
      }
      int recoveredValue35 = (recoveredValue17 > 0.0031308D ? 1 : recoveredValue17 == 0.0031308D ? 0 : -1);
      double recoveredValue45;
      joinrecoveredValue36: {
if (recoveredValue35 <= 0) {
         double recoveredValue37 = (12.92D * recoveredValue17);
         double recoveredValue38 = recoveredValue37;
         recoveredValue45 = (double)(recoveredValue38);
         break joinrecoveredValue36;
      } else {
         double recoveredValue40 = com.spire.presentation.packages.sprrgga.spr_u258C__u2042__uFEFF__u2014_((double)(recoveredValue17), (double)(0.4166666666666667D));
         double recoveredValue41 = (1.055D * recoveredValue40);
         double recoveredValue42 = (recoveredValue41 - 0.055D);
         double recoveredValue43 = recoveredValue42;
         recoveredValue45 = (double)(recoveredValue43);
         break joinrecoveredValue36;
      }
      }
      int recoveredValue46 = (recoveredValue23 > 0.0031308D ? 1 : recoveredValue23 == 0.0031308D ? 0 : -1);
      double recoveredValue56;
      joinrecoveredValue47: {
if (recoveredValue46 <= 0) {
         double recoveredValue48 = (12.92D * recoveredValue23);
         double recoveredValue49 = recoveredValue48;
         recoveredValue56 = (double)(recoveredValue49);
         break joinrecoveredValue47;
      } else {
         double recoveredValue51 = com.spire.presentation.packages.sprrgga.spr_u258C__u2042__uFEFF__u2014_((double)(recoveredValue23), (double)(0.4166666666666667D));
         double recoveredValue52 = (1.055D * recoveredValue51);
         double recoveredValue53 = (recoveredValue52 - 0.055D);
         double recoveredValue54 = recoveredValue53;
         recoveredValue56 = (double)(recoveredValue54);
         break joinrecoveredValue47;
      }
      }
      double recoveredValue57 = (recoveredValue34 * 255.0D);
      double recoveredValue58 = recoveredValue57;
      double recoveredValue59 = (recoveredValue45 * 255.0D);
      double recoveredValue60 = recoveredValue59;
      double recoveredValue61 = (recoveredValue56 * 255.0D);
      double recoveredValue62 = recoveredValue61;
      int recoveredValue63 = (recoveredValue58 > 255.0D ? 1 : recoveredValue58 == 255.0D ? 0 : -1);
      double recoveredValue68;
      joinrecoveredValue64: {
if (recoveredValue63 < 0) {
         recoveredValue68 = (double)(recoveredValue58);
         break joinrecoveredValue64;
      } else {
         double recoveredValue66 = 255.0D;
         recoveredValue68 = (double)(recoveredValue66);
         break joinrecoveredValue64;
      }
      }
      int recoveredValue69 = (recoveredValue60 > 255.0D ? 1 : recoveredValue60 == 255.0D ? 0 : -1);
      double recoveredValue74;
      joinrecoveredValue70: {
if (recoveredValue69 < 0) {
         recoveredValue74 = (double)(recoveredValue60);
         break joinrecoveredValue70;
      } else {
         double recoveredValue72 = 255.0D;
         recoveredValue74 = (double)(recoveredValue72);
         break joinrecoveredValue70;
      }
      }
      int recoveredValue75 = (recoveredValue62 > 255.0D ? 1 : recoveredValue62 == 255.0D ? 0 : -1);
      double recoveredValue80;
      joinrecoveredValue76: {
if (recoveredValue75 < 0) {
         recoveredValue80 = (double)(recoveredValue62);
         break joinrecoveredValue76;
      } else {
         double recoveredValue78 = 255.0D;
         recoveredValue80 = (double)(recoveredValue78);
         break joinrecoveredValue76;
      }
      }
      int recoveredValue81 = (recoveredValue68 < 0.0D ? -1 : recoveredValue68 == 0.0D ? 0 : 1);
      double recoveredValue86;
      joinrecoveredValue82: {
if (recoveredValue81 >= 0) {
         recoveredValue86 = (double)(recoveredValue68);
         break joinrecoveredValue82;
      } else {
         double recoveredValue84 = 0.0D;
         recoveredValue86 = (double)(recoveredValue84);
         break joinrecoveredValue82;
      }
      }
      int recoveredValue87 = (recoveredValue74 < 0.0D ? -1 : recoveredValue74 == 0.0D ? 0 : 1);
      double recoveredValue92;
      joinrecoveredValue88: {
if (recoveredValue87 >= 0) {
         recoveredValue92 = (double)(recoveredValue74);
         break joinrecoveredValue88;
      } else {
         double recoveredValue90 = 0.0D;
         recoveredValue92 = (double)(recoveredValue90);
         break joinrecoveredValue88;
      }
      }
      int recoveredValue93 = (recoveredValue80 < 0.0D ? -1 : recoveredValue80 == 0.0D ? 0 : 1);
      double recoveredValue98;
      joinrecoveredValue94: {
if (recoveredValue93 >= 0) {
         recoveredValue98 = (double)(recoveredValue80);
         break joinrecoveredValue94;
      } else {
         double recoveredValue96 = 0.0D;
         recoveredValue98 = (double)(recoveredValue96);
         break joinrecoveredValue94;
      }
      }
      int recoveredValue99 = (int)(recoveredValue86);
      byte recoveredValue100 = (byte)(recoveredValue99);
      int recoveredValue101 = (recoveredValue100 & 255);
      int recoveredValue102 = (int)(recoveredValue92);
      byte recoveredValue103 = (byte)(recoveredValue102);
      int recoveredValue104 = (recoveredValue103 & 255);
      int recoveredValue105 = (int)(recoveredValue98);
      byte recoveredValue106 = (byte)(recoveredValue105);
      int recoveredValue107 = (recoveredValue106 & 255);
      java.awt.Color recoveredValue108 = com.spire.presentation.packages.sprlufa.spr_u2581__u2528_((int)(recoveredValue101), (int)(recoveredValue104), (int)(recoveredValue107));
      return (java.awt.Color)(recoveredValue108);
   }
}
