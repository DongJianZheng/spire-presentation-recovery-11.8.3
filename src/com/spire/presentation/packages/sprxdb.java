package com.spire.presentation.packages;

import java.io.IOException;
import java.io.Writer;

/** @deprecated */
public class sprxdb extends sprkbb {
   public void spr_u2339__u203B_/* $VF was: spr⌹※ */(Object object) throws IOException {
      this.spr_u2534__u2042_/* $VF was: spr┴⁂ */(object, null);
   }

   @Override
   public void spr_u2022__u203B_/* $VF was: spr•※ */(sprq sprq) throws IOException {
      super.spr_u2022__u203B_/* $VF was: spr•※ */(sprq);
   }

   public void spr_u2534__u2042_/* $VF was: spr┴⁂ */(Object object, sprna sprna) throws IOException {
      try {
         super.spr_u2022__u203B_/* $VF was: spr•※ */(new sprhza(object, sprna));
      } catch (sprqla sprqla) {
         if (sprqla.getCause() instanceof IOException) {
            throw (IOException)sprqla.getCause();
         } else {
            throw sprqla;
         }
      }
   }

   public sprxdb(Writer writer) {
      super(writer);
   }
}
