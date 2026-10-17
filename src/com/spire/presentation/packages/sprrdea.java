package com.spire.presentation.packages;


import com.spire.presentation.packages.sprdhea;
import com.spire.presentation.packages.sprefs;
import com.spire.presentation.packages.sprhka;
import java.awt.color.ICC_Profile;

public final class sprrdea implements sprhka {
   private static final int spr_u2031_ = 396690872;

   @Override
   public boolean spr_u257A__u2018_/* $VF was: spr╺‘ */() {
      return false;
   }

   @Override
   public void spr_u3180__u2018_/* $VF was: sprㆀ‘ */(ICC_Profile icc_profile) {
      sprdhea.spr_u2042__u2121_/* $VF was: spr⁂℡ */(icc_profile, sprefs.spr_u2156__u201C_/* $VF was: spr⅖“ */("~(a<g6k"));
      byte[] abyte = icc_profile.getData(1751474532);
      if (spr_u250D__u2120_/* $VF was: spr┍℠ */(abyte, 64) != 0) {
         spr_u2503__u2021_/* $VF was: spr┃‡ */(0, abyte, 64);
         icc_profile.setData(1751474532, abyte);
      }

      if (spr_u251C__u2120_/* $VF was: spr├℠ */(icc_profile, 2004119668)) {
         spr_u251C__u2120_/* $VF was: spr├℠ */(icc_profile, 1918392666);
         spr_u251C__u2120_/* $VF was: spr├℠ */(icc_profile, 1733843290);
         spr_u251C__u2120_/* $VF was: spr├℠ */(icc_profile, 1649957210);
      }
   }

   private static boolean spr_u251C__u2120_(ICC_Profile arg0, int arg1) {
      byte[] var2;
      if ((var2 = arg0.getData(arg1)) != null && spr_u250D__u2120_(var2, 0) == 396690872) {
         spr_u2503__u2021_(1482250784, var2, 0);
         arg0.setData(arg1, var2);
         return true;
      } else {
         return false;
      }
   }


   private static void spr_u2503__u2021_(int arg0, byte[] arg1, int arg2) {
      int recoveredValue0 = (arg0 >> 24);
      byte recoveredValue1 = (byte)(recoveredValue0);
      arg1[arg2] = recoveredValue1;
      int recoveredValue3 = (arg2 + 1);
      int recoveredValue4 = (arg0 >> 16);
      byte recoveredValue5 = (byte)(recoveredValue4);
      arg1[recoveredValue3] = recoveredValue5;
      int recoveredValue7 = (arg2 + 2);
      int recoveredValue8 = (arg0 >> 8);
      byte recoveredValue9 = (byte)(recoveredValue8);
      arg1[recoveredValue7] = recoveredValue9;
      int recoveredValue11 = (arg2 + 3);
      byte recoveredValue12 = (byte)(arg0);
      arg1[recoveredValue11] = recoveredValue12;
      return;
   }

   private static int spr_u250D__u2120_(byte[] arg0, int arg1) {
      byte recoveredValue0 = arg0[arg1];
      int recoveredValue1 = (recoveredValue0 & 255);
      int recoveredValue2 = (recoveredValue1 << 24);
      int recoveredValue3 = (arg1 + 1);
      byte recoveredValue4 = arg0[recoveredValue3];
      int recoveredValue5 = (recoveredValue4 & 255);
      int recoveredValue6 = (recoveredValue5 << 16);
      int recoveredValue7 = (recoveredValue2 | recoveredValue6);
      int recoveredValue8 = (arg1 + 2);
      byte recoveredValue9 = arg0[recoveredValue8];
      int recoveredValue10 = (recoveredValue9 & 255);
      int recoveredValue11 = (recoveredValue10 << 8);
      int recoveredValue12 = (recoveredValue7 | recoveredValue11);
      int recoveredValue13 = (arg1 + 3);
      byte recoveredValue14 = arg0[recoveredValue13];
      int recoveredValue15 = (recoveredValue14 & 255);
      int recoveredValue16 = (recoveredValue12 | recoveredValue15);
      return (int)(recoveredValue16);
   }
}
