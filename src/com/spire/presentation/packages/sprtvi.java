package com.spire.presentation.packages;

import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import javax.crypto.SecretKey;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;

public class sprtvi extends sprodi {
   @Override
   public SecretKey engineGenerateSecret(KeySpec keyspec) throws InvalidKeySpecException {
      if (keyspec instanceof PBEKeySpec) {
         PBEKeySpec pbekeyspec;
         if ((pbekeyspec = (PBEKeySpec)keyspec).getSalt() == null) {
            throw new InvalidKeySpecException(sprefg.spr_u2156__u201C_/* $VF was: spr⅖“ */("nDp^jCd\rqHrXj_fI#^bAw"));
         }

         if (pbekeyspec.getIterationCount() <= 0) {
            throw new InvalidKeySpecException(
               new StringBuilder()
                  .insert(
                     0,
                     sprhjea.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "1\u00012\u00075\u00077\u000ba\u00075\u000b3\u000f5\u0007.\u0000a\r.\u001b/\u001aa\u001c$\u001f4\u00073\u000b%Ta"
                     )
                  )
                  .append(pbekeyspec.getIterationCount())
                  .toString()
            );
         }

         if (pbekeyspec.getKeyLength() <= 0) {
            throw new InvalidKeySpecException(
               new StringBuilder()
                  .insert(0, sprefg.spr_u2156__u201C_/* $VF was: spr⅖“ */("]l^jYj[f\rhHz\roHmJwE#_f\\vDqHg\u0017#"))
                  .append(pbekeyspec.getKeyLength())
                  .toString()
            );
         }

         if (pbekeyspec.getPassword().length == 0) {
            throw new IllegalArgumentException(sprhjea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001e \u001d2\u0019.\u001c%N$\u00031\u001a8"));
         }

         sprrqk sprrqk;
         (sprrqk = new sprrqk()).spr_u2517__u2447_/* $VF was: spr┗⑇ */(sprkoe.spr_u25A8__u201D_/* $VF was: spr▨” */(pbekeyspec.getPassword()), pbekeyspec.getSalt());
         return new SecretKeySpec(
            ((sprtpk)sprrqk.spr_u2122__u2031_/* $VF was: spr™‱ */(pbekeyspec.getKeyLength())).spr_u2447_/* $VF was: spr⑇ */(), sprefg.spr_u2156__u201C_/* $VF was: spr⅖“ */("bsHm~PaSoHiE")
         );
      } else {
         throw new InvalidKeySpecException(sprhjea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\b\u00007\u000f-\u0007%N\n\u000b8=1\u000b\""));
      }
   }

   public sprtvi() {
      super(sprefg.spr_u2156__u201C_/* $VF was: spr⅖“ */("SoHiE\u0000L]fCP~O"), null);
   }
}
