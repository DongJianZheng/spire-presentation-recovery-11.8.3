package com.spire.presentation.packages;

public class sprlcg implements sproh {
   private final sprczf spr_u201D_;
   private final sprvuf spr_u2031_;

   public sprlcg(sprczf sprczf) {
      this.spr_u2031_ = sprczf.spr_u25D1_/* $VF was: spr◑ */();
      this.spr_u201D_ = sprczf;
   }

   @Override
   public byte[] spr_u00AC__u00AC_/* $VF was: spr¬¬ */(byte[] abyte) {
      sprtff sprtff = this.spr_u2031_.spr_u201D_;
      byte[] abyte1 = this.spr_u201D_.spr_u2031_;
      byte[] abyte6 = new byte[sprtff.spr_u2109__u222D_/* $VF was: spr℉∭ */() + sprtff.spr_u2587__u222E_/* $VF was: spr▇∮ */()];
      byte b0 = 1;
      byte[] abyte3 = abyte6;
      sprkag sprkag = new sprhwf(sprtff).spr_u2521_/* $VF was: spr┡ */(abyte, this.spr_u201D_.spr_u2031_);
      byte[] abyte2 = sprkag.spr_u2031_;
      int j = sprkag.spr_u201D_;
      sprzfl sprzflx;
      sprzfl sprzflx__local23_14 = sprzflx = new sprzfl(256);
      byte[] abyte7 = new byte[sprzflx__local23_14.spr_u2522__uFEFF__u2014_/* $VF was: spr┢﻿— */()];
      boolean flag = true;
      byte[] abyte4 = abyte7;
      sprzflx__local23_14.spr_u2449_/* $VF was: spr⑉ */(abyte2, 0, abyte2.length);
      sprzflx__local23_14.spr_u257E_/* $VF was: spr╾ */(abyte4, 0);
      int i = 0;

      for (int k = i; k < sprtff.spr_u2109__u222D_/* $VF was: spr℉∭ */(); k = i) {
         int i1 = i;
         b0 = abyte1[i + sprtff.spr_u251B__u222D_/* $VF was: spr┛∭ */()];
         i++;
         abyte3[i1] = b0;
      }

      for (int l = i = 0; l < sprtff.spr_u2587__u222E_/* $VF was: spr▇∮ */(); l = i) {
         int j1 = sprtff.spr_u2109__u222D_/* $VF was: spr℉∭ */() + i;
         b0 = abyte[i];
         i++;
         abyte3[j1] = b0;
      }

      sprzflx__local23_14.spr_u2504_/* $VF was: spr┄ */();
      sprzflx__local23_14.spr_u2449_/* $VF was: spr⑉ */(abyte3, 0, abyte3.length);
      sprzflx__local23_14.spr_u257E_/* $VF was: spr╾ */(abyte2, 0);
      this.spr_u25A2__u2243_/* $VF was: spr▢≃ */(abyte4, abyte2, (byte)j);
      byte[] abyte5 = sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte4, 0, sprtff.spr_u215A__u222D_/* $VF was: spr⅚∭ */());
      sproze.spr_u2579__uFE3C_/* $VF was: spr╹︼ */(abyte4);
      return abyte5;
   }

   @Override
   public int spr_u3028__uFEFF__u2014_/* $VF was: spr〨﻿— */() {
      return this.spr_u2031_.spr_u201D_.spr_u2587__u222E_/* $VF was: spr▇∮ */();
   }

   private void spr_u25A2__u2243_(byte[] arg0, byte[] arg1, byte arg2) {
      int recoveredValue0 = (arg2 ^ -1);
      int recoveredValue1 = (recoveredValue0 + 1);
      byte recoveredValue2 = (byte)(recoveredValue1);
      byte recoveredValue3 = recoveredValue2;
      int recoveredValue4 = 0;
      int recoveredValue5 = (int)(recoveredValue4);
      int recoveredValue6 = (int)(0);
      looprecoveredValue7: while (true) {
         int recoveredValue8 = arg0.length;
         if (recoveredValue6 >= recoveredValue8) {
            return;
         } else {
            byte recoveredValue9 = arg0[recoveredValue5];
            byte recoveredValue10 = arg1[recoveredValue5];
            byte recoveredValue11 = arg0[recoveredValue5];
            int recoveredValue12 = (recoveredValue10 ^ recoveredValue11);
            int recoveredValue13 = (recoveredValue3 & recoveredValue12);
            int recoveredValue14 = (recoveredValue9 ^ recoveredValue13);
            byte recoveredValue15 = (byte)(recoveredValue14);
            int recoveredValue16 = recoveredValue5 + (1);
            arg0[recoveredValue5] = recoveredValue15;
            int recoveredValue17 = (int)(recoveredValue16);
            int recoveredValue18 = (int)(recoveredValue16);
            recoveredValue5 = recoveredValue17;
            recoveredValue6 = recoveredValue18;
            continue looprecoveredValue7;
         }
      }
   }
}
