package com.spire.presentation.packages;

import java.security.GeneralSecurityException;
import java.security.MessageDigest;

public class sprqdb implements spraa {
   public final sprvhb spr_u2031_;

   @Override
   public sprpa spr_u2446_/* $VF was: spr⑆ */(sprije sprije) throws sprfya {
      spruza spruza;
      try {
         MessageDigest messagedigest = sprvhb.spr_u2540__u203B_/* $VF was: spr╀※ */(this.spr_u2031_).spr_u2595__u2042_/* $VF was: spr▕⁂ */(sprije);
         spruza = new spruza(this.spr_u2031_, messagedigest);
      } catch (GeneralSecurityException generalsecurityexception) {
         throw new sprfya(
            new StringBuilder().insert(0, sprocaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("R\u007fTbGs^hY'Xi\u0017tRsBw\r'")).append(generalsecurityexception).toString(),
            generalsecurityexception
         );
      }

      return new sprxcb(this, sprije, spruza);
   }

   public sprqdb(sprvhb sprvhb) {
      this.spr_u2031_ = sprvhb;
   }
}
