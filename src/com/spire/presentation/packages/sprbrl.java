package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;

public class sprbrl {
   private final sprsol spr_u2031_;

   public sprbrl(sprsol sprsol) {
      this.spr_u2031_ = sprsol;
   }

   public boolean spr_u2503__u2476_/* $VF was: spr┃⑶ */(sprqtm sprqtm, char[] achar, sprvhm sprvhm) throws sprcsl {
      this.spr_u2031_.spr_u2515__u2476_/* $VF was: spr┕⑶ */(sprtlm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprqtm.spr_u3028__u21C6_/* $VF was: spr〨⇆ */().spr_u25D1_/* $VF was: spr◑ */()));
      sprsf sprsf;
      OutputStream outputstream = (sprsf = this.spr_u2031_.spr_u2513_/* $VF was: spr┓ */(achar)).spr_u233C_/* $VF was: spr⌼ */();

      try {
         outputstream.write(sprvhm.spr_u2339__u201C_/* $VF was: spr⌹“ */("DER"));
         outputstream.close();
      } catch (IOException ioexception) {
         throw new sprcsl(
            new StringBuilder()
               .insert(0, sprgon.spr_u2156__u201C_/* $VF was: spr⅖“ */("6\u00050\u0018#\t:\u0012=]6\u00130\u00127\u0014=\u001as\u00102\u001es\u0014=\r&\ti]"))
               .append(ioexception.getMessage())
               .toString(),
            ioexception
         );
      }

      return sproze.spr_u233C__u2021_/* $VF was: spr⌼‡ */(sprsf.spr_u2444_/* $VF was: spr⑄ */(), sprqtm.spr_u2540_/* $VF was: spr╀ */().spr_u00A7__u00AC_/* $VF was: spr§¬ */());
   }
}
