package com.spire.presentation.packages;

import java.io.IOException;
import java.security.SignatureException;

public class sprxpc extends sprofc {
   @Override
   public boolean engineVerify(byte[] abyte) throws SignatureException {
      byte[] abyte1 = null;

      try {
         abyte1 = ((sprxue)sprxue.spr_u25D1__u2019_/* $VF was: spr◑’ */(abyte)).spr_u222D__u21C6_/* $VF was: spr∭⇆ */();
      } catch (IOException ioexception) {
         throw new SignatureException(sprtkh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\fI\u001bT\u001b\u001b\r^\nT\rR\u0007\\IH\u0000\\\u0007Z\u001dN\u001b^IY\u0010O\fHG"));
      }

      this.spr_u25A4__u2031_/* $VF was: spr▤‱ */(abyte1);

      try {
         return super.engineVerify(new sprlqe(abyte1).spr_u2018_/* $VF was: spr‘ */());
      } catch (SignatureException signatureexception) {
         throw signatureexception;
      } catch (Exception exception) {
         throw new SignatureException(exception.toString());
      }
   }

   @Override
   public byte[] engineSign() throws SignatureException {
      byte[] abyte;
      this.spr_u25A4__u2031_/* $VF was: spr▤‱ */(abyte = sprxue.spr_u2531__u201C_/* $VF was: spr┱“ */(super.engineSign()).spr_u222D__u21C6_/* $VF was: spr∭⇆ */());

      try {
         return new sprlqe(abyte).spr_u2018_/* $VF was: spr‘ */();
      } catch (Exception exception) {
         throw new SignatureException(exception.toString());
      }
   }

   public void spr_u25A4__u2031_/* $VF was: spr▤‱ */(byte[] abyte) {
      int i;
      for (int j = i = 0; j < abyte.length / 2; j = i) {
         byte b0 = abyte[i];
         abyte[i] = abyte[abyte.length - 1 - i];
         int k = abyte.length - 1 - i;
         i++;
         abyte[k] = b0;
      }
   }
}
