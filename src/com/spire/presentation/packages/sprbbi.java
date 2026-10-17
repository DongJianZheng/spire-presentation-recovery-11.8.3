package com.spire.presentation.packages;

import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import javax.crypto.SecretKey;

public class sprbbi extends sprodi {
   private int spr_u2023_;

   @Override
   public SecretKey engineGenerateSecret(KeySpec keyspec) throws InvalidKeySpecException {
      if (keyspec instanceof sprxfi) {
         sprxfi sprxfi;
         if ((sprxfi = (sprxfi)keyspec).spr_u2501__u2031_/* $VF was: spr━‱ */() == null) {
            throw new IllegalArgumentException(sprpjc.spr_u2156__u201C_/* $VF was: spr⅖“ */("v\u0019I\f\u0005+\u0005\u0015P\u000bQXG\u001d\u0005\bW\u0017S\u0011A\u001dAV"));
         }

         if (sprxfi.spr_u2591__u233C_/* $VF was: spr░⌼ */() <= 1) {
            throw new IllegalArgumentException(sprsso.spr_u2156__u201C_/* $VF was: spr⅖“ */("}/M4\u001e0_2_-[4[2\u001e\u000e\u001e-K3J`\\%\u001e~\u001eq\u0010"));
         }

         if (sprxfi.spr_u2513__u21C7_/* $VF was: spr┓⇇ */() <= 0) {
            throw new InvalidKeySpecException(
               new StringBuilder()
                  .insert(
                     0, sprpjc.spr_u2156__u201C_/* $VF was: spr⅖“ */("U\u0017V\u0011Q\u0011S\u001d\u0005\u0013@\u0001\u0005\u0014@\u0016B\fMXW\u001dT\rL\n@\u001c\u001fX")
                  )
                  .append(sprxfi.spr_u2513__u21C7_/* $VF was: spr┓⇇ */())
                  .toString()
            );
         }

         if (sprxfi.spr_u2522_/* $VF was: spr┢ */().length == 0) {
            throw new IllegalArgumentException(sprsso.spr_u2156__u201C_/* $VF was: spr⅖“ */("0_3M7Q2Z`[-N4G"));
         }

         sprtpk sprtpk = new sprtpk(
            sprlxk.spr_u2102__uFE3B_/* $VF was: sprℂ︻ */(
               sprhhl.spr_u203C_.spr_u2524__u2013_/* $VF was: spr┤– */(sprxfi.spr_u2522_/* $VF was: spr┢ */()),
               sprxfi.spr_u2501__u2031_/* $VF was: spr━‱ */(),
               sprxfi.spr_u2591__u233C_/* $VF was: spr░⌼ */(),
               sprxfi.spr_u257C_/* $VF was: spr╼ */(),
               sprxfi.spr_u252C__u233E_/* $VF was: spr┬⌾ */(),
               sprxfi.spr_u2513__u21C7_/* $VF was: spr┓⇇ */() / 8
            )
         );
         return new sprgbi(this.spr_u2031_, sprtpk);
      } else {
         throw new InvalidKeySpecException(sprpjc.spr_u2156__u201C_/* $VF was: spr⅖“ */("1K\u000eD\u0014L\u001c\u00053@\u0001v\b@\u001b"));
      }
   }

   public sprbbi(String s, int i) {
      super(s, sprow.spr_u2243_);
      this.spr_u2023_ = i;
   }
}
