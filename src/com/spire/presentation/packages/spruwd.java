package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;

public class spruwd {
   private sprsxd spr_u2031_;

   public sprmoe spr_u2122__u21C7_/* $VF was: spr™⇇ */(char[] achar, sprdce sprdce) throws sprzod {
      sprha sprha;
      OutputStream outputstream = (sprha = this.spr_u2031_.spr_u2513_/* $VF was: spr┓ */(achar)).spr_u233C_/* $VF was: spr⌼ */();

      try {
         outputstream.write(sprdce.spr_u2339__u201C_/* $VF was: spr⌹“ */("DER"));
         outputstream.close();
      } catch (IOException ioexception) {
         throw new sprzod(
            new StringBuilder()
               .insert(0, sprmiaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("snusfb\u007fyx6sxuyr\u007fxq6{wu6\u007fxfcb,6"))
               .append(ioexception.getMessage())
               .toString(),
            ioexception
         );
      }

      return new sprmoe(sprha.spr_u250C_/* $VF was: spr┌ */(), new sprmra(sprha.spr_u2444_/* $VF was: spr⑄ */()));
   }

   public spruwd(sprsxd sprsxd) {
      this.spr_u2031_ = sprsxd;
   }
}
