package com.spire.presentation.packages;

import java.io.IOException;

public class sprpbh {
   private static final byte[] spr_u203C_ = sprfqe.spr_u250A__u201D_/* $VF was: spr┊” */(sprshl.spr_u2156__u201C_/* $VF was: spr⅖“ */("zGx3x0x3yOx2x0yCyE|F{ExCx3xBxCyD|F|F|F|F"));
   private final int spr_u201D_;
   private final sprsm spr_u2031_;

   public byte[] spr_u2447__u2326_/* $VF was: spr⑇⌦ */(byte[] abyte, byte[] abyte1) throws sprtqg {
      try {
         return spr_u251C__u2326_/* $VF was: spr├⌦ */(this.spr_u2031_, abyte, spr_u2511__u2326_/* $VF was: spr┑⌦ */(this.spr_u201D_), abyte1);
      } catch (IOException ioexception) {
         throw new sprtqg(
            new StringBuilder()
               .insert(0, spropo.spr_u2156__u201C_/* $VF was: spr⅖“ */("R<t!g0~+ydg!e\"x6z-y#7\u000fS\u0002-d"))
               .append(ioexception.getMessage())
               .toString(),
            ioexception
         );
      }
   }

   public byte[] spr_u2159__u2326_/* $VF was: spr⅙⌦ */(spreuh spreuh, byte[] abyte) throws sprtqg {
      return this.spr_u2447__u2326_/* $VF was: spr⑇⌦ */(spreuh.spr_u25A8__u203B_/* $VF was: spr▨※ */().spr_u2018_/* $VF was: spr‘ */(), abyte);
   }

   public sprpbh(sprsm sprsm, int i) {
      this.spr_u2031_ = sprsm;
      this.spr_u201D_ = i;
   }

   private static int spr_u2511__u2326_(int arg0) throws com.spire.presentation.packages.sprtqg {
      switch (arg0) {
         case 7: {
         int recoveredValue0 = (int)(16);
         looprecoveredValue1: while (true) {
            if (0 != 0) {
               int recoveredValue2 = (int)(recoveredValue0);
               recoveredValue0 = recoveredValue2;
               continue looprecoveredValue1;
            } else {
               return (int)(recoveredValue0);
            }
         }
         }
         case 8: {
         return (int)(24);
         }
         case 9: {
         return (int)(32);
         }
         default: {
         com.spire.presentation.packages.sprtqg recoveredValue11 = new com.spire.presentation.packages.sprtqg((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprshl.spr_u2156__u201C_((java.lang.String)((";\u0018%\u0018!\u0001 V=\u000f#\u001b+\u0002<\u001f-V/\u001a)\u0019<\u001f:\u001e#V\u00072tV"))))))))).append((int)(arg0))))).toString())));
         throw recoveredValue11;
         }
      }
   }

   private static byte[] spr_u251C__u2326_(com.spire.presentation.packages.sprsm arg0, byte[] arg1, int arg2, byte[] arg3) throws java.io.IOException {
      java.io.OutputStream recoveredValue0 = ((com.spire.presentation.packages.sprsm)(arg0)).spr_u233C_();
      java.io.OutputStream recoveredValue1 = recoveredValue0;
      ((java.io.OutputStream)(recoveredValue1)).write((int)(0));
      ((java.io.OutputStream)(recoveredValue1)).write((int)(0));
      ((java.io.OutputStream)(recoveredValue1)).write((int)(0));
      ((java.io.OutputStream)(recoveredValue1)).write((int)(1));
      ((java.io.OutputStream)(recoveredValue1)).write((byte[])(arg1));
      ((java.io.OutputStream)(recoveredValue1)).write((byte[])(arg3));
      byte[] recoveredValue2 = ((com.spire.presentation.packages.sprsm)(arg0)).spr_u2525_();
      byte[] recoveredValue3 = recoveredValue2;
      byte[] recoveredValue4 = new byte[arg2];
      byte[] recoveredValue5 = recoveredValue4;
      int recoveredValue6 = recoveredValue5.length;
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue3), (int)(0), (java.lang.Object)(recoveredValue5), (int)(0), (int)(recoveredValue6));
      return (byte[])(recoveredValue5);
   }
}
