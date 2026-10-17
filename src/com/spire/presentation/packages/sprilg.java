package com.spire.presentation.packages;

import java.io.IOException;
import java.io.Writer;

/** @deprecated */
public class sprilg extends sprlfg {
   public void spr_u2339__u203B_/* $VF was: spr⌹※ */(Object object) throws IOException {
      this.spr_u2511__u232B_/* $VF was: spr┑⌫ */(object, null);
   }

   public sprilg(Writer writer) {
      super(writer);
   }

   public void spr_u2511__u232B_/* $VF was: spr┑⌫ */(Object object, sprgh sprgh) throws IOException {
      try {
         super.spr_u250B__u2326_/* $VF was: spr┋⌦ */(new sprgqg(object, sprgh));
      } catch (sprboe sprboe) {
         if (sprboe.getCause() instanceof IOException) {
            throw (IOException)sprboe.getCause();
         } else {
            throw sprboe;
         }
      }
   }

   @Override
   public void spr_u250B__u2326_/* $VF was: spr┋⌦ */(sprng sprng) throws IOException {
      super.spr_u250B__u2326_/* $VF was: spr┋⌦ */(sprng);
   }
}
