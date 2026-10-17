package com.spire.presentation.packages;

@sprtea
public class sprdop extends sprqup {
   private static int[] spr_u2031_;

   @Override
   public sprxrp spr_u21A1__u252A_/* $VF was: spr↡┪ */(spronp spronp) {
      int i;
      return (i = this.spr_u215B__u252A_/* $VF was: spr⅛┪ */(spronp, spr_u2031_)) == 0 ? null : new sprxrp(spronp, this, i);
   }

   @Override
   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return sprtip.spr_u2156__u201C_/* $VF was: spr⅖“ */("[z~&");
   }

   @Override
   public String spr_u2589__u2509_/* $VF was: spr▉┉ */() {
      return sprmwy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001dO");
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

      if (i > 127 && i != 255) {
         int j;
         if ((j = sprxxp.spr_u222F__u252A_/* $VF was: spr∯┪ */(spronp)) < 0) {
            return false;
         }

         sprxxp.spr_u201D_ = sprxxp.spr_u201D_ << 8 | j;
         if (j < 64 || j == 127 || j == 255) {
            sprxxp.spr_u2031_ = true;
         }

         return true;
      } else {
         return true;
      }
   }

   static {
      int[] aint = new int[96];
      boolean flag = true;
      aint[0] = 41280;
      aint[1] = 41281;
      aint[2] = 41282;
      aint[3] = 41283;
      aint[4] = 41287;
      aint[5] = 41289;
      aint[6] = 41333;
      aint[7] = 41334;
      aint[8] = 42048;
      aint[9] = 42054;
      aint[10] = 42055;
      aint[11] = 42056;
      aint[12] = 42065;
      aint[13] = 42068;
      aint[14] = 42071;
      aint[15] = 42084;
      aint[16] = 42090;
      aint[17] = 42092;
      aint[18] = 42103;
      aint[19] = 42147;
      aint[20] = 42148;
      aint[21] = 42151;
      aint[22] = 42177;
      aint[23] = 42190;
      aint[24] = 42193;
      aint[25] = 42207;
      aint[26] = 42216;
      aint[27] = 42237;
      aint[28] = 42304;
      aint[29] = 42312;
      aint[30] = 42328;
      aint[31] = 42345;
      aint[32] = 42445;
      aint[33] = 42471;
      aint[34] = 42583;
      aint[35] = 42593;
      aint[36] = 42594;
      aint[37] = 42600;
      aint[38] = 42608;
      aint[39] = 42664;
      aint[40] = 42675;
      aint[41] = 42681;
      aint[42] = 42707;
      aint[43] = 42715;
      aint[44] = 42726;
      aint[45] = 42738;
      aint[46] = 42816;
      aint[47] = 42833;
      aint[48] = 42841;
      aint[49] = 42970;
      aint[50] = 43171;
      aint[51] = 43173;
      aint[52] = 43181;
      aint[53] = 43217;
      aint[54] = 43219;
      aint[55] = 43236;
      aint[56] = 43260;
      aint[57] = 43456;
      aint[58] = 43474;
      aint[59] = 43507;
      aint[60] = 43627;
      aint[61] = 43706;
      aint[62] = 43710;
      aint[63] = 43724;
      aint[64] = 43772;
      aint[65] = 44103;
      aint[66] = 44111;
      aint[67] = 44208;
      aint[68] = 44242;
      aint[69] = 44377;
      aint[70] = 44745;
      aint[71] = 45024;
      aint[72] = 45290;
      aint[73] = 45423;
      aint[74] = 45747;
      aint[75] = 45764;
      aint[76] = 45935;
      aint[77] = 46156;
      aint[78] = 46158;
      aint[79] = 46412;
      aint[80] = 46501;
      aint[81] = 46525;
      aint[82] = 46544;
      aint[83] = 46552;
      aint[84] = 46705;
      aint[85] = 47085;
      aint[86] = 47207;
      aint[87] = 47428;
      aint[88] = 47832;
      aint[89] = 47940;
      aint[90] = 48033;
      aint[91] = 48593;
      aint[92] = 49860;
      aint[93] = 50105;
      aint[94] = 50240;
      aint[95] = 50271;
      spr_u2031_ = aint;
   }
}
