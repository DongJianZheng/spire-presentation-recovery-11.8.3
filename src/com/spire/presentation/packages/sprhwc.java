package com.spire.presentation.packages;

import java.io.OutputStream;

public class sprhwc {
   private final sprpa spr_u2031_;

   public sprhwc(sprpa sprpa) {
      this.spr_u2031_ = sprpa;
   }

   public sprgad spr_u2542__u2013_/* $VF was: spr╂– */(byte[] abyte) throws spruxc {
      try {
         OutputStream outputstream = this.spr_u2031_.spr_u233C_/* $VF was: spr⌼ */();
         outputstream.write(abyte);
         outputstream.close();
         return new sprgad(new sprnje(this.spr_u2031_.spr_u250C_/* $VF was: spr┌ */(), this.spr_u2031_.spr_u2525_/* $VF was: spr┥ */()));
      } catch (Exception exception) {
         throw new spruxc(
            new StringBuilder()
               .insert(0, sprvfk.spr_u2156__u201C_/* $VF was: spr⅖“ */("SpG|J{\u0006jI>DkOrB>k{UmGyCWKnTwHj\u001c>"))
               .append(exception.getMessage())
               .toString(),
            exception
         );
      }
   }
}
