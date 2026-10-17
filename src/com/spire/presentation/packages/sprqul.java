package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;

public class sprqul {
   private sprsol spr_u2031_;

   public sprqtm spr_u233A__u2476_/* $VF was: spr⌺⑶ */(char[] achar, sprvhm sprvhm) throws sprcsl {
      sprsf sprsf;
      OutputStream outputstream = (sprsf = this.spr_u2031_.spr_u2513_/* $VF was: spr┓ */(achar)).spr_u233C_/* $VF was: spr⌼ */();

      try {
         outputstream.write(sprvhm.spr_u2339__u201C_/* $VF was: spr⌹“ */("DER"));
         outputstream.close();
      } catch (IOException ioexception) {
         throw new sprcsl(
            new StringBuilder()
               .insert(0, sprfke.spr_u2156__u201C_/* $VF was: spr⅖“ */("_3Y.J?S$Tk_%Y$^\"T,\u001a&[(\u001a\"T;O?\u0000k"))
               .append(ioexception.getMessage())
               .toString(),
            ioexception
         );
      }

      return new sprqtm(sprsf.spr_u250C_/* $VF was: spr┌ */(), new sprdye(sprsf.spr_u2444_/* $VF was: spr⑄ */()));
   }

   public sprqul(sprsol sprsol) {
      this.spr_u2031_ = sprsol;
   }
}
