package com.spire.presentation.packages;

import java.io.IOException;

public class sprfhl implements sprzw {
   @Override
   public byte[] spr_u2500__u2013_/* $VF was: spr─– */(sprddm sprddm, int i, byte[] abyte) {
      sprdlm sprdlm = new sprdlm(sprddm, abyte, sprpxe.spr_u2046__u2021_/* $VF was: spr⁆‡ */(i));

      try {
         return sprdlm.spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
      } catch (IOException ioexception) {
         throw new IllegalStateException(
            new StringBuilder()
               .insert(0, sprxno.spr_u2156__u201C_/* $VF was: spr⅖“ */("4@\u0000L\rKAZ\u000e\u000e\u0002\\\u0004O\u0015KAe%hAC\u0000Z\u0004\\\bO\r\u0014A"))
               .append(ioexception)
               .toString()
         );
      }
   }
}
