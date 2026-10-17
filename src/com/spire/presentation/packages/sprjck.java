package com.spire.presentation.packages;

import java.io.IOException;
import java.security.SignatureException;

public class sprjck extends sprruj {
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

   @Override
   public byte[] engineSign() throws SignatureException {
      byte[] abyte;
      this.spr_u25A4__u2031_/* $VF was: spr▤‱ */(abyte = sproug.spr_u2531__u201C_/* $VF was: spr┱“ */(super.engineSign()).spr_u222D__u21C6_/* $VF was: spr∭⇆ */());

      try {
         return new sprfvg(abyte).spr_u2018_/* $VF was: spr‘ */();
      } catch (Exception exception) {
         throw new SignatureException(exception.toString());
      }
   }

   @Override
   public boolean engineVerify(byte[] abyte) throws SignatureException {
      byte[] abyte1 = null;

      try {
         abyte1 = ((sproug)sproug.spr_u25D1__u2019_/* $VF was: spr◑’ */(abyte)).spr_u222D__u21C6_/* $VF was: spr∭⇆ */();
      } catch (IOException ioexception) {
         throw new SignatureException(sprhln.spr_u2156__u201C_/* $VF was: spr⅖“ */("b{ufu)cldfc`in'znnihs|ul'k~}bz)"));
      }

      this.spr_u25A4__u2031_/* $VF was: spr▤‱ */(abyte1);

      try {
         return super.engineVerify(new sprfvg(abyte1).spr_u2018_/* $VF was: spr‘ */());
      } catch (SignatureException signatureexception) {
         throw signatureexception;
      } catch (Exception exception) {
         throw new SignatureException(exception.toString());
      }
   }
}
