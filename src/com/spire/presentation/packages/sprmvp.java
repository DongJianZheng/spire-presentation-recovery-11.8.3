package com.spire.presentation.packages;

@sprtea
public class sprmvp extends sprqup {
   private static int[] spr_u2031_;

   @Override
   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return sprwvd.spr_u2156__u201C_/* $VF was: spr⅖“ */("2F\bH\u0015q+g2");
   }

   static {
      int[] aint = new int[57];
      boolean flag = true;
      aint[0] = 33088;
      aint[1] = 33089;
      aint[2] = 33090;
      aint[3] = 33093;
      aint[4] = 33115;
      aint[5] = 33129;
      aint[6] = 33130;
      aint[7] = 33141;
      aint[8] = 33142;
      aint[9] = 33440;
      aint[10] = 33442;
      aint[11] = 33444;
      aint[12] = 33449;
      aint[13] = 33450;
      aint[14] = 33451;
      aint[15] = 33453;
      aint[16] = 33455;
      aint[17] = 33457;
      aint[18] = 33459;
      aint[19] = 33461;
      aint[20] = 33463;
      aint[21] = 33469;
      aint[22] = 33470;
      aint[23] = 33473;
      aint[24] = 33476;
      aint[25] = 33477;
      aint[26] = 33478;
      aint[27] = 33480;
      aint[28] = 33481;
      aint[29] = 33484;
      aint[30] = 33485;
      aint[31] = 33500;
      aint[32] = 33504;
      aint[33] = 33511;
      aint[34] = 33512;
      aint[35] = 33513;
      aint[36] = 33514;
      aint[37] = 33520;
      aint[38] = 33521;
      aint[39] = 33601;
      aint[40] = 33603;
      aint[41] = 33614;
      aint[42] = 33615;
      aint[43] = 33624;
      aint[44] = 33630;
      aint[45] = 33634;
      aint[46] = 33639;
      aint[47] = 33653;
      aint[48] = 33654;
      aint[49] = 33673;
      aint[50] = 33674;
      aint[51] = 33675;
      aint[52] = 33677;
      aint[53] = 33683;
      aint[54] = 36502;
      aint[55] = 37882;
      aint[56] = 38314;
      spr_u2031_ = aint;
   }

   @sprtea
   @Override
   public boolean spr_u2447__u2523_/* $VF was: spr⑇┣ */(sprxxp sprxxp, spronp spronp) {
      sprxxp.spr_u203C_ = sprxxp.spr_u2020_;
      sprxxp.spr_u2031_ = false;
      int i;
      if ((i = sprxxp.spr_u201D_ = sprxxp.spr_u222F__u252A_/* $VF was: spr∯┪ */(spronp)) < 0) {
         return false;
      }

      if (i > 127 && (i <= 160 || i > 223)) {
         int j;
         if ((j = sprxxp.spr_u222F__u252A_/* $VF was: spr∯┪ */(spronp)) < 0) {
            return false;
         }

         sprxxp.spr_u201D_ = i << 8 | j;
         if ((j < 64 || j > 127) && (j < 128 || j > 255)) {
            sprxxp.spr_u2031_ = true;
         }

         return true;
      } else {
         return true;
      }
   }

   @Override
   public sprxrp spr_u21A1__u252A_/* $VF was: spr↡┪ */(spronp spronp) {
      int i;
      return (i = this.spr_u215B__u252A_/* $VF was: spr⅛┪ */(spronp, spr_u2031_)) == 0 ? null : new sprxrp(spronp, this, i);
   }

   @Override
   public String spr_u2589__u2509_/* $VF was: spr▉┉ */() {
      return sprnkr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007m");
   }
}
