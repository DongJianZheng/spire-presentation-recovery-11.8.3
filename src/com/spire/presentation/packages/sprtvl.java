package com.spire.presentation.packages;

import java.io.IOException;
import java.security.Provider;
import java.security.PublicKey;
import javax.security.auth.x500.X500Principal;

public class sprtvl extends sprbul {
   private sprpvl spr_u2031_ = new sprpvl(new sprrul());

   public sprtvl spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u2031_ = new sprpvl(new sprxil(s));
      return this;
   }

   public sprtvl(sprbul sprbul) {
      this(sprbul.spr_u2509__u201D_/* $VF was: spr┉” */());
   }

   public sprtvl spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u2031_ = new sprpvl(new sprkhi(provider));
      return this;
   }

   public sprtvl(sprbvm sprbvm) {
      super(sprbvm);
   }

   public PublicKey spr_u2157_/* $VF was: spr⅗ */() throws sprcsl {
      sprvhm sprvhm;
      return (sprvhm = this.spr_u203C__u21AE_/* $VF was: spr‼↮ */().spr_u2157_/* $VF was: spr⅗ */()) != null ? this.spr_u2031_.spr_u215E__u2476_/* $VF was: spr⅞⑶ */(sprvhm) : null;
   }

   public sprtvl(byte[] abyte) {
      this(sprbvm.spr_u2531__u201C_/* $VF was: spr┱“ */(abyte));
   }

   public X500Principal spr_u2500__u21AE_/* $VF was: spr─↮ */() {
      sprnbm sprnbm;
      if ((sprnbm = this.spr_u203C__u21AE_/* $VF was: spr‼↮ */().spr_u2019__u203B_/* $VF was: spr’※ */()) != null) {
         try {
            return new X500Principal(sprnbm.spr_u2339__u201C_/* $VF was: spr⌹“ */("DER"));
         } catch (IOException ioexception) {
            throw new IllegalStateException(
               new StringBuilder()
                  .insert(0, sprtck.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"z6v;qw`844{9g#f\"w#4\u0013Q\u000542z4{3}9sw{149u:qm4"))
                  .append(ioexception.getMessage())
                  .toString()
            );
         }
      } else {
         return null;
      }
   }
}
