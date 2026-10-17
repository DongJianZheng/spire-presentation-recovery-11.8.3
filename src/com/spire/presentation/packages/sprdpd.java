package com.spire.presentation.packages;

import java.io.IOException;
import java.security.Provider;
import java.security.PublicKey;
import javax.security.auth.x500.X500Principal;

public class sprdpd extends sproyd {
   private sprsud spr_u2031_ = new sprsud(new sprkvd());

   public PublicKey spr_u2157_/* $VF was: spr⅗ */() throws sprzod {
      sprdce sprdce;
      return (sprdce = this.spr_u203C__u21AE_/* $VF was: spr‼↮ */().spr_u2157_/* $VF was: spr⅗ */()) != null ? this.spr_u2031_.spr_u25D0__u21AE_/* $VF was: spr◐↮ */(sprdce) : null;
   }

   public sprdpd(sproyd sproyd) {
      this(sproyd.spr_u2509__u201D_/* $VF was: spr┉” */());
   }

   public X500Principal spr_u2500__u21AE_/* $VF was: spr─↮ */() {
      spruhe spruhe;
      if ((spruhe = this.spr_u203C__u21AE_/* $VF was: spr‼↮ */().spr_u2019__u203B_/* $VF was: spr’※ */()) != null) {
         try {
            return new X500Principal(spruhe.spr_u2339__u201C_/* $VF was: spr⌹“ */("DER"));
         } catch (IOException ioexception) {
            throw new IllegalStateException(
               new StringBuilder()
                  .insert(
                     0,
                     sprcez.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "\u007f\u001bk\u0017f\u0010*\u0001eUi\u001ad\u0006~\u0007\u007f\u0016~UN0XUo\u001bi\u001an\u001cd\u0012*\u001alUd\u0014g\u00100U"
                     )
                  )
                  .append(ioexception.getMessage())
                  .toString()
            );
         }
      } else {
         return null;
      }
   }

   public sprdpd(sprqoe sprqoe) {
      super(sprqoe);
   }

   public sprdpd spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u2031_ = new sprsud(new spritd(provider));
      return this;
   }

   public sprdpd spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u2031_ = new sprsud(new sprrwd(s));
      return this;
   }

   public sprdpd(byte[] abyte) {
      this(sprqoe.spr_u2531__u201C_/* $VF was: spr┱“ */(abyte));
   }
}
