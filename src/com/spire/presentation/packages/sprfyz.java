package com.spire.presentation.packages;


import com.spire.presentation.packages.spronaa;
import com.spire.presentation.packages.sprpkaa;
import com.spire.presentation.packages.sprpzz;
import com.spire.presentation.packages.sprqwl;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprrhaa;
import com.spire.presentation.packages.sprtea;
@sprtea
public class sprfyz {

   private static int spr_u2122__u25D1_(int style, int script) {
      return style | script << 8;
   }
   private static sprrhaa spr_u2018_ = new sprrhaa();
   private static sprrhaa spr_u2020_ = new sprrhaa();
   private static sprrhaa spr_u2026_ = new sprrhaa();
   private static Object spr_u203C_ = new Object();
   private static char[] spr_u201D_;
   private static char[] spr_u2031_;

   @sprtea
   public static java.lang.String spr_u252E__u25D1_(char arg0, int arg1, int arg2) {
      switch (arg0) {
         case 42: {
         int recoveredValue0 = (int)(8727);
         looprecoveredValue1: while (true) {
            if (0 != 0) {
               int recoveredValue2 = (int)(recoveredValue0);
               recoveredValue0 = recoveredValue2;
               continue looprecoveredValue1;
            } else {
               int recoveredValue3 = recoveredValue0;
               boolean recoveredValue4 = com.spire.presentation.packages.spronaa.spr_u2339__u2521_((int)(recoveredValue0));
               if (!((recoveredValue4 ? 1 : 0) == 0)) {
                  java.lang.String recoveredValue5 = com.spire.presentation.packages.sprraia.spr_u203C__u222B__uFEFF__u2014_((char)(arg0), (int)(1));
                  return (java.lang.String)(recoveredValue5);
               }
               java.lang.String recoveredValue6 = com.spire.presentation.packages.sprpzz.spr_u253A__u252A_((int)(recoveredValue3));
               return (java.lang.String)(recoveredValue6);
            }
         }
         }
         case 45: {
         int recoveredValue7 = 8210;
         boolean recoveredValue8 = com.spire.presentation.packages.spronaa.spr_u2339__u2521_((int)(8210));
         if (!((recoveredValue8 ? 1 : 0) == 0)) {
            java.lang.String recoveredValue9 = com.spire.presentation.packages.sprraia.spr_u203C__u222B__uFEFF__u2014_((char)(arg0), (int)(1));
            return (java.lang.String)(recoveredValue9);
         }
         java.lang.String recoveredValue10 = com.spire.presentation.packages.sprpzz.spr_u253A__u252A_((int)(recoveredValue7));
         return (java.lang.String)(recoveredValue10);
         }
         case 8289: {
         int recoveredValue11 = 32;
         boolean recoveredValue12 = com.spire.presentation.packages.spronaa.spr_u2339__u2521_((int)(32));
         if (!((recoveredValue12 ? 1 : 0) == 0)) {
            java.lang.String recoveredValue13 = com.spire.presentation.packages.sprraia.spr_u203C__u222B__uFEFF__u2014_((char)(arg0), (int)(1));
            return (java.lang.String)(recoveredValue13);
         }
         java.lang.String recoveredValue14 = com.spire.presentation.packages.sprpzz.spr_u253A__u252A_((int)(recoveredValue11));
         return (java.lang.String)(recoveredValue14);
         }
         default: {
         com.spire.presentation.packages.spronaa recoveredValue15 = com.spire.presentation.packages.sprfyz.spr_u322C__u20DD__u25D1_((int)(arg1), (int)(arg2));
         int recoveredValue16 = ((com.spire.presentation.packages.spronaa)(recoveredValue15)).spr_u2534_((int)(arg0));
         int recoveredValue17 = recoveredValue16;
         boolean recoveredValue18 = com.spire.presentation.packages.spronaa.spr_u2339__u2521_((int)(recoveredValue16));
         if (!((recoveredValue18 ? 1 : 0) == 0)) {
            java.lang.String recoveredValue19 = com.spire.presentation.packages.sprraia.spr_u203C__u222B__uFEFF__u2014_((char)(arg0), (int)(1));
            return (java.lang.String)(recoveredValue19);
         }
         java.lang.String recoveredValue20 = com.spire.presentation.packages.sprpzz.spr_u253A__u252A_((int)(recoveredValue17));
         return (java.lang.String)(recoveredValue20);
         }
      }
   }

   @sprtea
   public static boolean spr_u25A9__u25A1_/* $VF was: spr▩□ */(char i) {
      if (spr_u3180__u25D1_/* $VF was: sprㆀ◑ */(spr_u201D_, (char)i)) {
         return true;
      } else {
         return i >= spr_u2031_[0] && i <= spr_u2031_[spr_u2031_.length - 1] ? spr_u3180__u25D1_/* $VF was: sprㆀ◑ */(spr_u2031_, (char)i) : false;
      }
   }

   public static int spr_u2020__u252B_/* $VF was: spr†┫ */(char[] achar, int i, int j, char k) {
      int l = i;
      int i1 = i + j - 1;

      while (l <= i1) {
         int j1 = l + i1 >> 1;
         char a;
         if ((a = achar[j1]) == k) {
            return j1;
         }

         if (a < k) {
            l = j1 + 1;
         } else {
            i1 = j1 - 1;
         }
      }

      return ~l;
   }

   static {
      char[] achar13 = new char[13];
      boolean flag = true;
      achar13[0] = '*';
      achar13[1] = '+';
      achar13[2] = '-';
      achar13[3] = '<';
      achar13[4] = '=';
      achar13[5] = '>';
      achar13[6] = 177;
      achar13[7] = 215;
      achar13[8] = 247;
      achar13[9] = 8210;
      achar13[10] = 8224;
      achar13[11] = 8225;
      achar13[12] = 9651;
      spr_u201D_ = achar13;
      achar13 = new char[130];
      flag = true;
      achar13[0] = 8712;
      achar13[1] = 8713;
      achar13[2] = 8715;
      achar13[3] = 8723;
      achar13[4] = 8724;
      achar13[5] = 8725;
      achar13[6] = 8726;
      achar13[7] = 8727;
      achar13[8] = 8728;
      achar13[9] = 8729;
      achar13[10] = 8733;
      achar13[11] = 8741;
      achar13[12] = 8743;
      achar13[13] = 8744;
      achar13[14] = 8745;
      achar13[15] = 8746;
      achar13[16] = 8756;
      achar13[17] = 8757;
      achar13[18] = 8758;
      achar13[19] = 8760;
      achar13[20] = 8764;
      achar13[21] = 8765;
      achar13[22] = 8768;
      achar13[23] = 8771;
      achar13[24] = 8772;
      achar13[25] = 8775;
      achar13[26] = 8776;
      achar13[27] = 8777;
      achar13[28] = 8778;
      achar13[29] = 8781;
      achar13[30] = 8782;
      achar13[31] = 8783;
      achar13[32] = 8784;
      achar13[33] = 8785;
      achar13[34] = 8786;
      achar13[35] = 8787;
      achar13[36] = 8790;
      achar13[37] = 8791;
      achar13[38] = 8796;
      achar13[39] = 8797;
      achar13[40] = 8800;
      achar13[41] = 8801;
      achar13[42] = 8802;
      achar13[43] = 8804;
      achar13[44] = 8805;
      achar13[45] = 8806;
      achar13[46] = 8807;
      achar13[47] = 8810;
      achar13[48] = 8811;
      achar13[49] = 8812;
      achar13[50] = 8814;
      achar13[51] = 8815;
      achar13[52] = 8816;
      achar13[53] = 8817;
      achar13[54] = 8818;
      achar13[55] = 8819;
      achar13[56] = 8822;
      achar13[57] = 8823;
      achar13[58] = 8826;
      achar13[59] = 8827;
      achar13[60] = 8828;
      achar13[61] = 8828;
      achar13[62] = 8829;
      achar13[63] = 8829;
      achar13[64] = 8830;
      achar13[65] = 8831;
      achar13[66] = 8834;
      achar13[67] = 8835;
      achar13[68] = 8838;
      achar13[69] = 8838;
      achar13[70] = 8839;
      achar13[71] = 8839;
      achar13[72] = 8846;
      achar13[73] = 8847;
      achar13[74] = 8848;
      achar13[75] = 8849;
      achar13[76] = 8850;
      achar13[77] = 8851;
      achar13[78] = 8852;
      achar13[79] = 8853;
      achar13[80] = 8854;
      achar13[81] = 8855;
      achar13[82] = 8856;
      achar13[83] = 8857;
      achar13[84] = 8858;
      achar13[85] = 8859;
      achar13[86] = 8861;
      achar13[87] = 8862;
      achar13[88] = 8863;
      achar13[89] = 8864;
      achar13[90] = 8865;
      achar13[91] = 8866;
      achar13[92] = 8867;
      achar13[93] = 8869;
      achar13[94] = 8872;
      achar13[95] = 8873;
      achar13[96] = 8874;
      achar13[97] = 8882;
      achar13[98] = 8883;
      achar13[99] = 8884;
      achar13[100] = 8885;
      achar13[101] = 8890;
      achar13[102] = 8900;
      achar13[103] = 8901;
      achar13[104] = 8902;
      achar13[105] = 8903;
      achar13[106] = 8904;
      achar13[107] = 8904;
      achar13[108] = 8905;
      achar13[109] = 8906;
      achar13[110] = 8907;
      achar13[111] = 8908;
      achar13[112] = 8909;
      achar13[113] = 8910;
      achar13[114] = 8911;
      achar13[115] = 8912;
      achar13[116] = 8913;
      achar13[117] = 8914;
      achar13[118] = 8915;
      achar13[119] = 8916;
      achar13[120] = 8918;
      achar13[121] = 8919;
      achar13[122] = 8920;
      achar13[123] = 8921;
      achar13[124] = 8922;
      achar13[125] = 8923;
      achar13[126] = 8924;
      achar13[127] = 8925;
      achar13[128] = 8926;
      achar13[129] = 8927;
      spr_u2031_ = achar13;
      sprrhaa sprrhaaxxxx = spr_u2026_;
      int i = spr_u2122__u25D1_/* $VF was: spr™◑ */(0, 0);
      int[] aint = new int[5];
      boolean flag1 = true;
      aint[0] = 0;
      aint[1] = 0;
      aint[2] = 0;
      aint[3] = 0;
      aint[4] = 0;
      sprrhaaxxxx.spr_u222F__u2506_/* $VF was: spr∯┆ */(i, aint);
      sprrhaa sprrhaax = spr_u2026_;
      i = spr_u2122__u25D1_/* $VF was: spr™◑ */(0, 3);
      int[] aint1 = new int[5];
      flag1 = true;
      aint1[0] = 120049;
      aint1[1] = 120055;
      aint1[2] = 0;
      aint1[3] = 0;
      aint1[4] = 120744;
      sprrhaax.spr_u222F__u2506_/* $VF was: spr∯┆ */(i, aint1);
      sprrhaa sprrhaaxx = spr_u2026_;
      i = spr_u2122__u25D1_/* $VF was: spr™◑ */(0, 2);
      int[] aint2 = new int[5];
      flag1 = true;
      aint2[0] = 119997;
      aint2[1] = 120003;
      aint2[2] = 0;
      aint2[3] = 0;
      aint2[4] = 0;
      sprrhaaxx.spr_u222F__u2506_/* $VF was: spr∯┆ */(i, aint2);
      sprrhaa sprrhaaxxx = spr_u2026_;
      i = spr_u2122__u25D1_/* $VF was: spr™◑ */(0, 5);
      int[] aint3 = new int[5];
      flag1 = true;
      aint3[0] = 120361;
      aint3[1] = 120367;
      aint3[2] = 0;
      aint3[3] = 0;
      aint3[4] = 120774;
      sprrhaaxxx.spr_u222F__u2506_/* $VF was: spr∯┆ */(i, aint3);
      sprrhaa slotReuseFourthEntry = spr_u2026_;
      i = spr_u2122__u25D1_/* $VF was: spr™◑ */(0, 4);
      int[] aint4 = new int[5];
      flag1 = true;
      aint4[0] = 120153;
      aint4[1] = 120159;
      aint4[2] = 0;
      aint4[3] = 0;
      aint4[4] = 120754;
      slotReuseFourthEntry.spr_u222F__u2506_/* $VF was: spr∯┆ */(i, aint4);
      sprrhaa sprrhaaxxxxx = spr_u2026_;
      i = spr_u2122__u25D1_/* $VF was: spr™◑ */(0, 1);
      int[] aint5 = new int[5];
      flag1 = true;
      aint5[0] = 119893;
      aint5[1] = 119899;
      aint5[2] = 0;
      aint5[3] = 0;
      aint5[4] = 0;
      sprrhaaxxxxx.spr_u222F__u2506_/* $VF was: spr∯┆ */(i, aint5);
      sprrhaa sprrhaaxxxxxx = spr_u2026_;
      i = spr_u2122__u25D1_/* $VF was: spr™◑ */(2, 0);
      int[] aint6 = new int[5];
      flag1 = true;
      aint6[0] = 119789;
      aint6[1] = 119795;
      aint6[2] = 119627;
      aint6[3] = 119633;
      aint6[4] = 0;
      sprrhaaxxxxxx.spr_u222F__u2506_/* $VF was: spr∯┆ */(i, aint6);
      sprrhaa sprrhaaxxxxxxx = spr_u2026_;
      i = spr_u2122__u25D1_/* $VF was: spr™◑ */(2, 3);
      int[] aint7 = new int[5];
      flag1 = true;
      aint7[0] = 120049;
      aint7[1] = 120055;
      aint7[2] = 0;
      aint7[3] = 0;
      aint7[4] = 120744;
      sprrhaaxxxxxxx.spr_u222F__u2506_/* $VF was: spr∯┆ */(i, aint7);
      sprrhaa sprrhaaxxxxxxxx = spr_u2026_;
      i = spr_u2122__u25D1_/* $VF was: spr™◑ */(2, 2);
      int[] aint8 = new int[5];
      flag1 = true;
      aint8[0] = 119997;
      aint8[1] = 120003;
      aint8[2] = 0;
      aint8[3] = 0;
      aint8[4] = 0;
      sprrhaaxxxxxxxx.spr_u222F__u2506_/* $VF was: spr∯┆ */(i, aint8);
      sprrhaa sprrhaaxxxxxxxxx = spr_u2026_;
      i = spr_u2122__u25D1_/* $VF was: spr™◑ */(2, 5);
      int[] aint9 = new int[5];
      flag1 = true;
      aint9[0] = 120361;
      aint9[1] = 120367;
      aint9[2] = 0;
      aint9[3] = 0;
      aint9[4] = 120774;
      sprrhaaxxxxxxxxx.spr_u222F__u2506_/* $VF was: spr∯┆ */(i, aint9);
      sprrhaa sprrhaaxxxxxxxxxx = spr_u2026_;
      i = spr_u2122__u25D1_/* $VF was: spr™◑ */(2, 4);
      int[] aint10 = new int[5];
      flag1 = true;
      aint10[0] = 120257;
      aint10[1] = 120263;
      aint10[2] = 0;
      aint10[3] = 0;
      aint10[4] = 120754;
      sprrhaaxxxxxxxxxx.spr_u222F__u2506_/* $VF was: spr∯┆ */(i, aint10);
      sprrhaa sprrhaaxxxxxxxxxxx = spr_u2026_;
      i = spr_u2122__u25D1_/* $VF was: spr™◑ */(2, 1);
      int[] aint11 = new int[5];
      flag1 = true;
      aint11[0] = 119893;
      aint11[1] = 119899;
      aint11[2] = 0;
      aint11[3] = 0;
      aint11[4] = 0;
      sprrhaaxxxxxxxxxxx.spr_u222F__u2506_/* $VF was: spr∯┆ */(i, aint11);
      sprrhaa sprrhaaxxxxxxxxxxxx = spr_u2026_;
      i = spr_u2122__u25D1_/* $VF was: spr™◑ */(1, 0);
      int[] aint12 = new int[5];
      flag1 = true;
      aint12[0] = 119737;
      aint12[1] = 119743;
      aint12[2] = 119569;
      aint12[3] = 119575;
      aint12[4] = 120734;
      sprrhaaxxxxxxxxxxxx.spr_u222F__u2506_/* $VF was: spr∯┆ */(i, aint12);
      sprrhaa sprrhaaxxxxxxxxxxxxx = spr_u2026_;
      i = spr_u2122__u25D1_/* $VF was: spr™◑ */(1, 3);
      int[] aint13 = new int[5];
      flag1 = true;
      aint13[0] = 120049;
      aint13[1] = 120055;
      aint13[2] = 0;
      aint13[3] = 0;
      aint13[4] = 120744;
      sprrhaaxxxxxxxxxxxxx.spr_u222F__u2506_/* $VF was: spr∯┆ */(i, aint13);
      sprrhaa sprrhaaxxxxxxxxxxxxxx = spr_u2026_;
      i = spr_u2122__u25D1_/* $VF was: spr™◑ */(1, 2);
      int[] aint14 = new int[5];
      flag1 = true;
      aint14[0] = 120101;
      aint14[1] = 120107;
      aint14[2] = 0;
      aint14[3] = 0;
      aint14[4] = 0;
      sprrhaaxxxxxxxxxxxxxx.spr_u222F__u2506_/* $VF was: spr∯┆ */(i, aint14);
      sprrhaa sprrhaaxxxxxxxxxxxxxxx = spr_u2026_;
      i = spr_u2122__u25D1_/* $VF was: spr™◑ */(1, 5);
      int[] aint15 = new int[5];
      flag1 = true;
      aint15[0] = 120361;
      aint15[1] = 120367;
      aint15[2] = 0;
      aint15[3] = 0;
      aint15[4] = 120774;
      sprrhaaxxxxxxxxxxxxxxx.spr_u222F__u2506_/* $VF was: spr∯┆ */(i, aint15);
      sprrhaa sprrhaaxxxxxxxxxxxxxxxx = spr_u2026_;
      i = spr_u2122__u25D1_/* $VF was: spr™◑ */(1, 4);
      int[] aint16 = new int[5];
      flag1 = true;
      aint16[0] = 120205;
      aint16[1] = 120211;
      aint16[2] = 119743;
      aint16[3] = 119749;
      aint16[4] = 120764;
      sprrhaaxxxxxxxxxxxxxxxx.spr_u222F__u2506_/* $VF was: spr∯┆ */(i, aint16);
      sprrhaa sprrhaaxxxxxxxxxxxxxxxxx = spr_u2026_;
      i = spr_u2122__u25D1_/* $VF was: spr™◑ */(1, 1);
      int[] aint17 = new int[5];
      flag1 = true;
      aint17[0] = 119945;
      aint17[1] = 119951;
      aint17[2] = 0;
      aint17[3] = 0;
      aint17[4] = 0;
      sprrhaaxxxxxxxxxxxxxxxxx.spr_u222F__u2506_/* $VF was: spr∯┆ */(i, aint17);
      sprrhaa sprrhaaxxxxxxxxxxxxxxxxxx = spr_u2026_;
      i = spr_u2122__u25D1_/* $VF was: spr™◑ */(3, 0);
      int[] aint18 = new int[5];
      flag1 = true;
      aint18[0] = 119841;
      aint18[1] = 119847;
      aint18[2] = 119685;
      aint18[3] = 119691;
      aint18[4] = 120734;
      sprrhaaxxxxxxxxxxxxxxxxxx.spr_u222F__u2506_/* $VF was: spr∯┆ */(i, aint18);
      sprrhaa sprrhaaxxxxxxxxxxxxxxxxxxx = spr_u2026_;
      i = spr_u2122__u25D1_/* $VF was: spr™◑ */(3, 3);
      int[] aint19 = new int[5];
      flag1 = true;
      aint19[0] = 120049;
      aint19[1] = 120055;
      aint19[2] = 0;
      aint19[3] = 0;
      aint19[4] = 120744;
      sprrhaaxxxxxxxxxxxxxxxxxxx.spr_u222F__u2506_/* $VF was: spr∯┆ */(i, aint19);
      sprrhaa sprrhaaxxxxxxxxxxxxxxxxxxxx = spr_u2026_;
      i = spr_u2122__u25D1_/* $VF was: spr™◑ */(3, 2);
      int[] aint20 = new int[5];
      flag1 = true;
      aint20[0] = 120101;
      aint20[1] = 120107;
      aint20[2] = 0;
      aint20[3] = 0;
      aint20[4] = 0;
      sprrhaaxxxxxxxxxxxxxxxxxxxx.spr_u222F__u2506_/* $VF was: spr∯┆ */(i, aint20);
      sprrhaa sprrhaaxxxxxxxxxxxxxxxxxxxxx = spr_u2026_;
      i = spr_u2122__u25D1_/* $VF was: spr™◑ */(3, 5);
      int[] aint21 = new int[5];
      flag1 = true;
      aint21[0] = 120361;
      aint21[1] = 120367;
      aint21[2] = 0;
      aint21[3] = 0;
      aint21[4] = 120774;
      sprrhaaxxxxxxxxxxxxxxxxxxxxx.spr_u222F__u2506_/* $VF was: spr∯┆ */(i, aint21);
      sprrhaa sprrhaaxxxxxxxxxxxxxxxxxxxxxx = spr_u2026_;
      i = spr_u2122__u25D1_/* $VF was: spr™◑ */(3, 4);
      int[] aint22 = new int[5];
      flag1 = true;
      aint22[0] = 120309;
      aint22[1] = 120315;
      aint22[2] = 119801;
      aint22[3] = 119807;
      aint22[4] = 120764;
      sprrhaaxxxxxxxxxxxxxxxxxxxxxx.spr_u222F__u2506_/* $VF was: spr∯┆ */(i, aint22);
      sprrhaa sprrhaaxxxxxxxxxxxxxxxxxxxxxxx = spr_u2026_;
      i = spr_u2122__u25D1_/* $VF was: spr™◑ */(3, 1);
      int[] aint23 = new int[5];
      flag1 = true;
      aint23[0] = 119945;
      aint23[1] = 119951;
      aint23[2] = 0;
      aint23[3] = 0;
      aint23[4] = 0;
      sprrhaaxxxxxxxxxxxxxxxxxxxxxxx.spr_u222F__u2506_/* $VF was: spr∯┆ */(i, aint23);
      sprrhaa sprrhaaxxxxxxxxxxxxxxxxxxxxxxxx = spr_u2020_;
      i = spr_u2122__u25D1_/* $VF was: spr™◑ */(0, 3);
      char[] achar = new char[7];
      flag1 = true;
      achar[0] = 'C';
      achar[1] = 'H';
      achar[2] = 'N';
      achar[3] = 'P';
      achar[4] = 'Q';
      achar[5] = 'R';
      achar[6] = 'Z';
      int[] aint24 = new int[7];
      boolean flag2 = true;
      aint24[0] = 8450;
      aint24[1] = 8461;
      aint24[2] = 8469;
      aint24[3] = 8473;
      aint24[4] = 8474;
      aint24[5] = 8477;
      aint24[6] = 8484;
      sprrhaaxxxxxxxxxxxxxxxxxxxxxxxx.spr_u222F__u2506_/* $VF was: spr∯┆ */(i, spr_u00AE__u25D0_/* $VF was: spr®◐ */(achar, aint24));
      sprrhaa sprrhaaxxxxxxxxxxxxxxxxxxxxxxxxx = spr_u2020_;
      i = spr_u2122__u25D1_/* $VF was: spr™◑ */(0, 2);
      char[] achar1 = new char[5];
      flag1 = true;
      achar1[0] = 'C';
      achar1[1] = 'H';
      achar1[2] = 'I';
      achar1[3] = 'R';
      achar1[4] = 'Z';
      aint24 = new int[5];
      flag2 = true;
      aint24[0] = 8493;
      aint24[1] = 8460;
      aint24[2] = 8465;
      aint24[3] = 8476;
      aint24[4] = 8488;
      sprrhaaxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u222F__u2506_/* $VF was: spr∯┆ */(i, spr_u00AE__u25D0_/* $VF was: spr®◐ */(achar1, aint24));
      sprrhaa sprrhaaxxxxxxxxxxxxxxxxxxxxxxxxxx = spr_u2020_;
      i = spr_u2122__u25D1_/* $VF was: spr™◑ */(0, 1);
      char[] achar2 = new char[11];
      flag1 = true;
      achar2[0] = 'e';
      achar2[1] = 'g';
      achar2[2] = 'o';
      achar2[3] = 'B';
      achar2[4] = 'E';
      achar2[5] = 'F';
      achar2[6] = 'H';
      achar2[7] = 'I';
      achar2[8] = 'L';
      achar2[9] = 'M';
      achar2[10] = 'R';
      aint24 = new int[11];
      flag2 = true;
      aint24[0] = 8495;
      aint24[1] = 8458;
      aint24[2] = 8500;
      aint24[3] = 8492;
      aint24[4] = 8496;
      aint24[5] = 8497;
      aint24[6] = 8459;
      aint24[7] = 8464;
      aint24[8] = 8466;
      aint24[9] = 8499;
      aint24[10] = 8475;
      sprrhaaxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u222F__u2506_/* $VF was: spr∯┆ */(i, spr_u00AE__u25D0_/* $VF was: spr®◐ */(achar2, aint24));
      sprrhaa sprrhaaxxxxxxxxxxxxxxxxxxxxxxxxxxx = spr_u2020_;
      i = spr_u2122__u25D1_/* $VF was: spr™◑ */(2, 0);
      char[] achar3 = new char[7];
      flag1 = true;
      achar3[0] = 'h';
      achar3[1] = 977;
      achar3[2] = 981;
      achar3[3] = 982;
      achar3[4] = 1008;
      achar3[5] = 1009;
      achar3[6] = 1013;
      aint24 = new int[7];
      flag2 = true;
      aint24[0] = 8462;
      aint24[1] = 120599;
      aint24[2] = 120601;
      aint24[3] = 120603;
      aint24[4] = 120600;
      aint24[5] = 120602;
      aint24[6] = 120598;
      sprrhaaxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u222F__u2506_/* $VF was: spr∯┆ */(i, spr_u00AE__u25D0_/* $VF was: spr®◐ */(achar3, aint24));
      sprrhaa sprrhaaxxxxxxxxxxxxxxxxxxxxxxxxxxxx = spr_u2020_;
      i = spr_u2122__u25D1_/* $VF was: spr™◑ */(2, 3);
      char[] achar4 = new char[7];
      flag1 = true;
      achar4[0] = 'C';
      achar4[1] = 'H';
      achar4[2] = 'N';
      achar4[3] = 'P';
      achar4[4] = 'Q';
      achar4[5] = 'R';
      achar4[6] = 'Z';
      aint24 = new int[7];
      flag2 = true;
      aint24[0] = 8450;
      aint24[1] = 8461;
      aint24[2] = 8469;
      aint24[3] = 8473;
      aint24[4] = 8474;
      aint24[5] = 8477;
      aint24[6] = 8484;
      sprrhaaxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u222F__u2506_/* $VF was: spr∯┆ */(i, spr_u00AE__u25D0_/* $VF was: spr®◐ */(achar4, aint24));
      sprrhaa sprrhaaxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = spr_u2020_;
      i = spr_u2122__u25D1_/* $VF was: spr™◑ */(2, 2);
      char[] achar5 = new char[5];
      flag1 = true;
      achar5[0] = 'C';
      achar5[1] = 'H';
      achar5[2] = 'I';
      achar5[3] = 'R';
      achar5[4] = 'Z';
      aint24 = new int[5];
      flag2 = true;
      aint24[0] = 8493;
      aint24[1] = 8460;
      aint24[2] = 8465;
      aint24[3] = 8476;
      aint24[4] = 8488;
      sprrhaaxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u222F__u2506_/* $VF was: spr∯┆ */(i, spr_u00AE__u25D0_/* $VF was: spr®◐ */(achar5, aint24));
      sprrhaa sprrhaaxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = spr_u2020_;
      i = spr_u2122__u25D1_/* $VF was: spr™◑ */(2, 1);
      char[] achar6 = new char[11];
      flag1 = true;
      achar6[0] = 'e';
      achar6[1] = 'g';
      achar6[2] = 'o';
      achar6[3] = 'B';
      achar6[4] = 'E';
      achar6[5] = 'F';
      achar6[6] = 'H';
      achar6[7] = 'I';
      achar6[8] = 'L';
      achar6[9] = 'M';
      achar6[10] = 'R';
      aint24 = new int[11];
      flag2 = true;
      aint24[0] = 8495;
      aint24[1] = 8458;
      aint24[2] = 8500;
      aint24[3] = 8492;
      aint24[4] = 8496;
      aint24[5] = 8497;
      aint24[6] = 8459;
      aint24[7] = 8464;
      aint24[8] = 8466;
      aint24[9] = 8499;
      aint24[10] = 8475;
      sprrhaaxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u222F__u2506_/* $VF was: spr∯┆ */(i, spr_u00AE__u25D0_/* $VF was: spr®◐ */(achar6, aint24));
      sprrhaa sprrhaaxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = spr_u2020_;
      i = spr_u2122__u25D1_/* $VF was: spr™◑ */(1, 0);
      char[] achar7 = new char[6];
      flag1 = true;
      achar7[0] = 977;
      achar7[1] = 981;
      achar7[2] = 982;
      achar7[3] = 1008;
      achar7[4] = 1009;
      achar7[5] = 1013;
      aint24 = new int[6];
      flag2 = true;
      aint24[0] = 120541;
      aint24[1] = 120543;
      aint24[2] = 120545;
      aint24[3] = 120542;
      aint24[4] = 120544;
      aint24[5] = 120540;
      sprrhaaxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u222F__u2506_/* $VF was: spr∯┆ */(i, spr_u00AE__u25D0_/* $VF was: spr®◐ */(achar7, aint24));
      sprrhaa sprrhaaxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = spr_u2020_;
      i = spr_u2122__u25D1_/* $VF was: spr™◑ */(1, 3);
      char[] achar8 = new char[7];
      flag1 = true;
      achar8[0] = 'C';
      achar8[1] = 'H';
      achar8[2] = 'N';
      achar8[3] = 'P';
      achar8[4] = 'Q';
      achar8[5] = 'R';
      achar8[6] = 'Z';
      aint24 = new int[7];
      flag2 = true;
      aint24[0] = 8450;
      aint24[1] = 8461;
      aint24[2] = 8469;
      aint24[3] = 8473;
      aint24[4] = 8474;
      aint24[5] = 8477;
      aint24[6] = 8484;
      sprrhaaxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u222F__u2506_/* $VF was: spr∯┆ */(i, spr_u00AE__u25D0_/* $VF was: spr®◐ */(achar8, aint24));
      sprrhaa sprrhaaxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = spr_u2020_;
      i = spr_u2122__u25D1_/* $VF was: spr™◑ */(1, 4);
      char[] achar9 = new char[6];
      flag1 = true;
      achar9[0] = 977;
      achar9[1] = 981;
      achar9[2] = 982;
      achar9[3] = 1008;
      achar9[4] = 1009;
      achar9[5] = 1013;
      aint24 = new int[6];
      flag2 = true;
      aint24[0] = 120715;
      aint24[1] = 120717;
      aint24[2] = 120719;
      aint24[3] = 120716;
      aint24[4] = 120718;
      aint24[5] = 120714;
      sprrhaaxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u222F__u2506_/* $VF was: spr∯┆ */(i, spr_u00AE__u25D0_/* $VF was: spr®◐ */(achar9, aint24));
      sprrhaa sprrhaaxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = spr_u2020_;
      i = spr_u2122__u25D1_/* $VF was: spr™◑ */(3, 3);
      char[] achar10 = new char[7];
      flag1 = true;
      achar10[0] = 'C';
      achar10[1] = 'H';
      achar10[2] = 'N';
      achar10[3] = 'P';
      achar10[4] = 'Q';
      achar10[5] = 'R';
      achar10[6] = 'Z';
      aint24 = new int[7];
      flag2 = true;
      aint24[0] = 8450;
      aint24[1] = 8461;
      aint24[2] = 8469;
      aint24[3] = 8473;
      aint24[4] = 8474;
      aint24[5] = 8477;
      aint24[6] = 8484;
      sprrhaaxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u222F__u2506_/* $VF was: spr∯┆ */(i, spr_u00AE__u25D0_/* $VF was: spr®◐ */(achar10, aint24));
      sprrhaa sprrhaaxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = spr_u2020_;
      i = spr_u2122__u25D1_/* $VF was: spr™◑ */(3, 0);
      char[] achar11 = new char[6];
      flag1 = true;
      achar11[0] = 977;
      achar11[1] = 981;
      achar11[2] = 982;
      achar11[3] = 1008;
      achar11[4] = 1009;
      achar11[5] = 1013;
      aint24 = new int[6];
      flag2 = true;
      aint24[0] = 120657;
      aint24[1] = 120659;
      aint24[2] = 120661;
      aint24[3] = 120658;
      aint24[4] = 120660;
      aint24[5] = 120656;
      sprrhaaxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u222F__u2506_/* $VF was: spr∯┆ */(i, spr_u00AE__u25D0_/* $VF was: spr®◐ */(achar11, aint24));
      sprrhaa sprrhaaxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = spr_u2020_;
      i = spr_u2122__u25D1_/* $VF was: spr™◑ */(3, 4);
      char[] achar12 = new char[6];
      flag1 = true;
      achar12[0] = 977;
      achar12[1] = 981;
      achar12[2] = 982;
      achar12[3] = 1008;
      achar12[4] = 1009;
      achar12[5] = 1013;
      aint24 = new int[6];
      flag2 = true;
      aint24[0] = 120773;
      aint24[1] = 120775;
      aint24[2] = 120777;
      aint24[3] = 120774;
      aint24[4] = 120776;
      aint24[5] = 120772;
      sprrhaaxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx.spr_u222F__u2506_/* $VF was: spr∯┆ */(i, spr_u00AE__u25D0_/* $VF was: spr®◐ */(achar12, aint24));
   }

   private static com.spire.presentation.packages.spronaa spr_u00AE__u25D0_(char[] arg0, int[] arg1) {
      int recoveredValue0 = arg0.length;
      int recoveredValue1 = arg1.length;
      if (!(recoveredValue0 == recoveredValue1)) {
         java.lang.IllegalArgumentException recoveredValue5 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprqwl.spr_u2156__u201C_((java.lang.String)(("!a\u0012r\u00193\u0013z\u001av@}\u000fg@`\u0001~\u0005="))))));
         throw recoveredValue5;
      }
      com.spire.presentation.packages.spronaa recoveredValue7 = new com.spire.presentation.packages.spronaa();
      com.spire.presentation.packages.spronaa recoveredValue8 = recoveredValue7;
      int recoveredValue9 = 0;
      int recoveredValue10 = (int)(recoveredValue9);
      int recoveredValue11 = (int)(0);
      looprecoveredValue12: while (true) {
         int recoveredValue13 = arg0.length;
         if (recoveredValue11 >= recoveredValue13) {
            return (com.spire.presentation.packages.spronaa)(recoveredValue8);
         } else {
            char recoveredValue14 = arg0[recoveredValue10];
            int recoveredValue15 = recoveredValue10 + (1);
            int recoveredValue16 = arg1[recoveredValue10];
            ((com.spire.presentation.packages.spronaa)(recoveredValue8)).spr_u21C7__u2522_((int)(recoveredValue14), (int)(recoveredValue16));
            int recoveredValue17 = (int)(recoveredValue15);
            int recoveredValue18 = (int)(recoveredValue15);
            recoveredValue10 = recoveredValue17;
            recoveredValue11 = recoveredValue18;
            continue looprecoveredValue12;
         }
      }
   }


   private static boolean spr_u3180__u25D1_(char[] arg0, char arg1) {
      int recoveredValue0 = arg0.length;
      int recoveredValue1 = com.spire.presentation.packages.sprfyz.spr_u2020__u252B_((char[])(arg0), (int)(0), (int)(recoveredValue0), (char)(arg1));
      if (recoveredValue1 < 0) {
         return ((0 & 1) != 0);
      } else {
         return ((1 & 1) != 0);
      }
   }


   public sprfyz() {
      super();
      return;
   }

   private static com.spire.presentation.packages.spronaa spr_u322C__u20DD__u25D1_(int arg0, int arg1) {
      int recoveredValue0 = com.spire.presentation.packages.sprfyz.spr_u2122__u25D1_((int)(arg0), (int)(arg1));
      int recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprrhaa recoveredValue2 = com.spire.presentation.packages.sprfyz.spr_u2018_;
      java.lang.Object recoveredValue3 = ((com.spire.presentation.packages.sprrhaa)(recoveredValue2)).spr_u2534_((int)(recoveredValue1));
      if (recoveredValue3 != null) {
         com.spire.presentation.packages.sprrhaa recoveredValue4 = com.spire.presentation.packages.sprfyz.spr_u2018_;
         java.lang.Object recoveredValue5 = ((com.spire.presentation.packages.sprrhaa)(recoveredValue4)).spr_u2534_((int)(recoveredValue1));
         com.spire.presentation.packages.spronaa recoveredValue6 = (com.spire.presentation.packages.spronaa)((java.lang.Object)(recoveredValue5));
         return (com.spire.presentation.packages.spronaa)(recoveredValue6);
      } else {
         java.lang.Object recoveredValue7 = com.spire.presentation.packages.sprfyz.spr_u203C_;
         java.lang.Object recoveredValue8 = recoveredValue7;
         monitorExitrecoveredValue9: {
   synchronized ((java.lang.Object)(recoveredValue7)) {
         com.spire.presentation.packages.sprrhaa recoveredValue10 = com.spire.presentation.packages.sprfyz.spr_u2018_;
         java.lang.Object recoveredValue11 = ((com.spire.presentation.packages.sprrhaa)(recoveredValue10)).spr_u2534_((int)(recoveredValue1));
         if (recoveredValue11 != null) {
            
            break monitorExitrecoveredValue9;
         } else {
            com.spire.presentation.packages.sprrhaa recoveredValue13 = com.spire.presentation.packages.sprfyz.spr_u2026_;
            java.lang.Object recoveredValue14 = ((com.spire.presentation.packages.sprrhaa)(recoveredValue13)).spr_u2534_((int)(recoveredValue1));
            int[] recoveredValue15 = (int[])((java.lang.Object)(recoveredValue14));
            int[] recoveredValue16 = (int[])((java.lang.Object)(recoveredValue15));
            int[] recoveredValue17 = recoveredValue16;
            com.spire.presentation.packages.spronaa recoveredValue19 = new com.spire.presentation.packages.spronaa();
            com.spire.presentation.packages.spronaa recoveredValue20 = recoveredValue19;
            int recoveredValue21 = 97;
            int recoveredValue22 = (int)(recoveredValue21);
            int recoveredValue23 = (int)(97);
            looprecoveredValue24: while (true) {
               if (recoveredValue23 > 122) {
                  int recoveredValue25 = 65;
                  int recoveredValue26 = (int)(recoveredValue25);
                  int recoveredValue27 = (int)(65);
                  looprecoveredValue28: while (true) {
                     if (recoveredValue27 > 90) {
                        int recoveredValue29 = 945;
                        int recoveredValue30 = (int)(recoveredValue29);
                        int recoveredValue31 = (int)(945);
                        looprecoveredValue32: while (true) {
                           if (recoveredValue31 > 969) {
                              int recoveredValue33 = 913;
                              int recoveredValue34 = (int)(recoveredValue33);
                              int recoveredValue35 = (int)(913);
                              looprecoveredValue36: while (true) {
                                 if (recoveredValue35 > 937) {
                                    int recoveredValue37 = 48;
                                    int recoveredValue38 = (int)(recoveredValue37);
                                    int recoveredValue39 = (int)(48);
                                    looprecoveredValue40: while (true) {
                                       if (recoveredValue39 > 57) {
                                          com.spire.presentation.packages.sprrhaa recoveredValue41 = com.spire.presentation.packages.sprfyz.spr_u2020_;
                                          java.lang.Object recoveredValue42 = ((com.spire.presentation.packages.sprrhaa)(recoveredValue41)).spr_u2534_((int)(recoveredValue1));
                                          com.spire.presentation.packages.spronaa recoveredValue43 = (com.spire.presentation.packages.spronaa)((java.lang.Object)(recoveredValue42));
                                          com.spire.presentation.packages.spronaa recoveredValue44 = recoveredValue43;
                                          if (recoveredValue43 == null) {
                                             com.spire.presentation.packages.sprrhaa recoveredValue45 = com.spire.presentation.packages.sprfyz.spr_u2018_;
                                             ((com.spire.presentation.packages.sprrhaa)(recoveredValue45)).spr_u222F__u2506_((int)(recoveredValue1), (java.lang.Object)(recoveredValue20));
                                             
                                             break monitorExitrecoveredValue9;
                                          } else {
                                             com.spire.presentation.packages.sprpkaa recoveredValue47 = ((com.spire.presentation.packages.spronaa)(recoveredValue44)).spr_u222D__u00AC_();
                                             com.spire.presentation.packages.sprpkaa recoveredValue48 = recoveredValue47;
                                             com.spire.presentation.packages.sprpkaa recoveredValue49 = (com.spire.presentation.packages.sprpkaa)(recoveredValue47);
                                             looprecoveredValue50: while (true) {
                                                boolean recoveredValue51 = ((com.spire.presentation.packages.sprpkaa)(recoveredValue49)).spr_u258A__u00AC_();
                                                if ((recoveredValue51 ? 1 : 0) == 0) {
                                                   com.spire.presentation.packages.sprrhaa recoveredValue52 = com.spire.presentation.packages.sprfyz.spr_u2018_;
                                                   ((com.spire.presentation.packages.sprrhaa)(recoveredValue52)).spr_u222F__u2506_((int)(recoveredValue1), (java.lang.Object)(recoveredValue20));
                                                   
                                                   break monitorExitrecoveredValue9;
                                                } else {
                                                   int recoveredValue54 = ((com.spire.presentation.packages.sprpkaa)(recoveredValue48)).spr_u2594__u2521_();
                                                   int recoveredValue55 = ((com.spire.presentation.packages.sprpkaa)(recoveredValue48)).spr_u2327__u2521_();
                                                   ((com.spire.presentation.packages.spronaa)(recoveredValue20)).spr_u21C7__u2522_((int)(recoveredValue54), (int)(recoveredValue55));
                                                   com.spire.presentation.packages.sprpkaa recoveredValue56 = (com.spire.presentation.packages.sprpkaa)(recoveredValue48);
                                                   recoveredValue49 = recoveredValue56;
                                                   continue looprecoveredValue50;
                                                }
                                             }
                                          }
                                       } else {
                                          int recoveredValue57 = recoveredValue17[4];
                                          int recoveredValue58 = (recoveredValue38 + recoveredValue57);
                                          ((com.spire.presentation.packages.spronaa)(recoveredValue20)).spr_u21C7__u2522_((int)(recoveredValue38), (int)(recoveredValue58));
                                          int recoveredValue59 = (recoveredValue38 + 1);
                                          char recoveredValue60 = (char)(recoveredValue59);
                                          char recoveredValue61 = recoveredValue60;
                                          int recoveredValue62 = (int)(recoveredValue61);
                                          int recoveredValue63 = (int)(recoveredValue60);
                                          recoveredValue38 = recoveredValue62;
                                          recoveredValue39 = recoveredValue63;
                                          continue looprecoveredValue40;
                                       }
                                    }
                                 } else {
                                    int recoveredValue64 = recoveredValue17[3];
                                    int recoveredValue65 = (recoveredValue34 + recoveredValue64);
                                    ((com.spire.presentation.packages.spronaa)(recoveredValue20)).spr_u21C7__u2522_((int)(recoveredValue34), (int)(recoveredValue65));
                                    int recoveredValue66 = (recoveredValue34 + 1);
                                    char recoveredValue67 = (char)(recoveredValue66);
                                    char recoveredValue68 = recoveredValue67;
                                    int recoveredValue69 = (int)(recoveredValue68);
                                    int recoveredValue70 = (int)(recoveredValue67);
                                    recoveredValue34 = recoveredValue69;
                                    recoveredValue35 = recoveredValue70;
                                    continue looprecoveredValue36;
                                 }
                              }
                           } else {
                              int recoveredValue71 = recoveredValue17[2];
                              int recoveredValue72 = (recoveredValue30 + recoveredValue71);
                              ((com.spire.presentation.packages.spronaa)(recoveredValue20)).spr_u21C7__u2522_((int)(recoveredValue30), (int)(recoveredValue72));
                              int recoveredValue73 = (recoveredValue30 + 1);
                              char recoveredValue74 = (char)(recoveredValue73);
                              char recoveredValue75 = recoveredValue74;
                              int recoveredValue76 = (int)(recoveredValue75);
                              int recoveredValue77 = (int)(recoveredValue74);
                              recoveredValue30 = recoveredValue76;
                              recoveredValue31 = recoveredValue77;
                              continue looprecoveredValue32;
                           }
                        }
                     } else {
                        int recoveredValue78 = recoveredValue17[1];
                        int recoveredValue79 = (recoveredValue26 + recoveredValue78);
                        ((com.spire.presentation.packages.spronaa)(recoveredValue20)).spr_u21C7__u2522_((int)(recoveredValue26), (int)(recoveredValue79));
                        int recoveredValue80 = (recoveredValue26 + 1);
                        char recoveredValue81 = (char)(recoveredValue80);
                        char recoveredValue82 = recoveredValue81;
                        int recoveredValue83 = (int)(recoveredValue82);
                        int recoveredValue84 = (int)(recoveredValue81);
                        recoveredValue26 = recoveredValue83;
                        recoveredValue27 = recoveredValue84;
                        continue looprecoveredValue28;
                     }
                  }
               } else {
                  int recoveredValue85 = recoveredValue17[0];
                  int recoveredValue86 = (recoveredValue22 + recoveredValue85);
                  ((com.spire.presentation.packages.spronaa)(recoveredValue20)).spr_u21C7__u2522_((int)(recoveredValue22), (int)(recoveredValue86));
                  int recoveredValue87 = (recoveredValue22 + 1);
                  char recoveredValue88 = (char)(recoveredValue87);
                  char recoveredValue89 = recoveredValue88;
                  int recoveredValue90 = (int)(recoveredValue89);
                  int recoveredValue91 = (int)(recoveredValue88);
                  recoveredValue22 = recoveredValue90;
                  recoveredValue23 = recoveredValue91;
                  continue looprecoveredValue24;
               }
            }
         }
   
         }
         }
         com.spire.presentation.packages.sprrhaa recoveredValue92 = com.spire.presentation.packages.sprfyz.spr_u2018_;
         java.lang.Object recoveredValue93 = ((com.spire.presentation.packages.sprrhaa)(recoveredValue92)).spr_u2534_((int)(recoveredValue1));
         com.spire.presentation.packages.spronaa recoveredValue94 = (com.spire.presentation.packages.spronaa)((java.lang.Object)(recoveredValue93));
         return (com.spire.presentation.packages.spronaa)(recoveredValue94);
      }
   }
}
