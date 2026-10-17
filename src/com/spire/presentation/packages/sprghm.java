package com.spire.presentation.packages;

import java.io.IOException;
import java.math.BigInteger;

public class sprghm extends sprklk {
   public BigInteger spr_u2031_ = null;

   @Override
   public void spr_u2504__u2013_/* $VF was: spr┄– */(sprjah sprjah) throws IOException {
      int i = this.spr_u2031_.bitLength();
      sprjah.write(i >> 8);
      sprjah.write(i);
      byte[] abyte;
      if ((abyte = this.spr_u2031_.toByteArray())[0] == 0) {
         sprjah.write(abyte, 1, abyte.length - 1);
      } else {
         sprjah.write(abyte, 0, abyte.length);
      }
   }

   public sprghm(BigInteger biginteger) {
      if (biginteger != null && biginteger.signum() >= 0) {
         this.spr_u2031_ = biginteger;
      } else {
         throw new IllegalArgumentException(
            sprwiea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\r/\u0017;\u001en\u0016;\b:[ \u0014:[,\u001en\u0015;\u0017\"Wn\u0014<[ \u001e)\u001a:\u00128\u001e")
         );
      }
   }

   public sprghm(sprmam sprmam) throws IOException {
      byte[] abyte1 = new byte[((sprmam.read() << 8 | sprmam.read()) + 7) / 8];
      boolean flag = true;
      byte[] abyte = abyte1;
      sprmam.spr_u21A0__u00A9_/* $VF was: spr↠© */(abyte1);
      this.spr_u2031_ = new BigInteger(1, abyte);
   }

   public BigInteger spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2031_;
   }
}
