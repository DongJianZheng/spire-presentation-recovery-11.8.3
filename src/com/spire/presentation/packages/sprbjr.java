package com.spire.presentation.packages;

import com.spire.presentation.ISlide;
import com.spire.presentation.Presentation;
import java.io.ByteArrayInputStream;
import java.io.InputStream;

public class sprbjr implements sprkga {
   @Override
   public byte[] spr_u2591__u00A9_/* $VF was: spr░© */(byte[] abyte, Presentation presentation, ISlide islide) {
      InputStream inputstream = new ByteArrayInputStream(abyte);
      sprjas sprjas = new sprshr(presentation, spreen.spr_u2591__u2501_/* $VF was: spr░━ */(inputstream), presentation.spr_u2532__u2155_/* $VF was: spr┲⅕ */(), new sprgkz())
         .spr_u00A7_/* $VF was: spr§ */();

      try {
         sprjas.spr_u2551__u2542_/* $VF was: spr║╂ */(presentation, islide);
         return abyte;
      } catch (Exception exception) {
         exception.printStackTrace();
         return abyte;
      }
   }
}
