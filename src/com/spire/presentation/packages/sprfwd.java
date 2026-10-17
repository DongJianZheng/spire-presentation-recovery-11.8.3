package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;

public class sprfwd {
   private final sprsxd spr_u2031_;

   public boolean spr_u25A7__u21AE_/* $VF was: spr▧↮ */(sprmoe sprmoe, char[] achar, sprdce sprdce) throws sprzod {
      this.spr_u2031_.spr_u251C__u21AE_/* $VF was: spr├↮ */(sprgse.spr_u2531__u201C_/* $VF was: spr┱“ */(sprmoe.spr_u3028__u21C6_/* $VF was: spr〨⇆ */().spr_u25D1_/* $VF was: spr◑ */()));
      sprha sprha;
      OutputStream outputstream = (sprha = this.spr_u2031_.spr_u2513_/* $VF was: spr┓ */(achar)).spr_u233C_/* $VF was: spr⌼ */();

      try {
         outputstream.write(sprdce.spr_u2339__u201C_/* $VF was: spr⌹“ */("DER"));
         outputstream.close();
      } catch (IOException ioexception) {
         throw new sprzod(
            new StringBuilder()
               .insert(
                  0,
                  sprwcs.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "K\u000bM\u0016^\u0007G\u001c@SK\u001dM\u001cJ\u001a@\u0014\u000e\u001eO\u0010\u000e\u001a@\u0003[\u0007\u0014S"
                  )
               )
               .append(ioexception.getMessage())
               .toString(),
            ioexception
         );
      }

      return sprzra.spr_u2520__u201D_/* $VF was: spr┠” */(sprha.spr_u2444_/* $VF was: spr⑄ */(), sprmoe.spr_u2540_/* $VF was: spr╀ */().spr_u00A7__u00AC_/* $VF was: spr§¬ */());
   }

   public sprfwd(sprsxd sprsxd) {
      this.spr_u2031_ = sprsxd;
   }
}
