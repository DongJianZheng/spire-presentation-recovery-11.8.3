package com.spire.presentation.packages;

import java.io.OutputStream;

public class sprpgb {
   private sprca spr_u2031_;

   public sprpgb(sprca sprca) {
      this.spr_u2031_ = sprca;
   }

   public sprage spr_u2516__u2042_/* $VF was: spr┖⁂ */(char[] achar, byte[] abyte) throws sprfxa {
      sprha sprha;
      try {
         OutputStream outputstream = (sprha = this.spr_u2031_.spr_u2513_/* $VF was: spr┓ */(achar)).spr_u233C_/* $VF was: spr⌼ */();
         outputstream.write(abyte);
         outputstream.close();
      } catch (Exception exception) {
         throw new sprfxa(
            new StringBuilder()
               .insert(0, sprseca.spr_u2156__u201C_/* $VF was: spr⅖“ */("a\u0018u\u0014x\u00134\u0002{Vd\u0004{\u0015q\u0005gVp\u0017`\u0017.V"))
               .append(exception.getMessage())
               .toString(),
            exception
         );
      }

      sprije sprije = sprha.spr_u250C_/* $VF was: spr┌ */();
      sprnje sprnje = new sprnje(this.spr_u2031_.spr_u251F_/* $VF was: spr┟ */(), sprha.spr_u2444_/* $VF was: spr⑄ */());
      sprfbe sprfbe = com.spire.presentation.packages.sprfbe.spr_u2531__u201C_/* $VF was: spr┱“ */(sprije.spr_u25D1_/* $VF was: spr◑ */());
      return new sprage(sprnje, sprfbe.spr_u252A_/* $VF was: spr┪ */(), sprfbe.spr_u2243__u21C6_/* $VF was: spr≃⇆ */().intValue());
   }
}
