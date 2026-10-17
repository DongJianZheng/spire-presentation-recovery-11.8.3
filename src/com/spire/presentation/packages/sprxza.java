package com.spire.presentation.packages;

import java.io.IOException;

public class sprxza implements sprnb {
   @Override
   public sprmgb spr_u2529_/* $VF was: spr┩ */(byte[] abyte) throws IOException {
      try {
         sprbne sprbne;
         if ((sprbne = com.spire.presentation.packages.sprbne.spr_u2531__u201C_/* $VF was: spr┱“ */(abyte)).spr_u2339_/* $VF was: spr⌹ */() != 9) {
            throw new sprkza(
               sprtdm.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\u0003W\u0002P\u0001D\u0003S\n\u0016\u001dS\u001fC\u000bX\rSN_\u0000\u0016<e/\u0016\u001eD\u0007@\u000fB\u000b\u0016\u0005S\u0017"
               )
            );
         }

         sprlbe sprlbe = com.spire.presentation.packages.sprlbe.spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne);
         sprfae sprfae = new sprfae(sprlbe.spr_u2542__uFE3B_/* $VF was: spr╂︻ */(), sprlbe.spr_u2157__uFE34_/* $VF was: spr⅗︴ */());
         sprije sprije = new sprije(sprm.spr_u2523_, sprume.spr_u201D_);
         return new sprmgb(new sprdce(sprije, sprfae), new sprmke(sprije, sprlbe));
      } catch (IOException ioexception) {
         throw ioexception;
      } catch (Exception exception) {
         throw new sprkza(
            new StringBuilder()
               .insert(0, sprjdda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003b\u001cr\u001fu\u001e0\u0010b\u0016q\u0007y\u001dwSB QS`\u0001y\u0005q\u0007uS{\u0016iI0"))
               .append(exception.toString())
               .toString(),
            exception
         );
      }
   }

   public final com.spire.presentation.packages.sprgab spr_u2031_;
   public sprxza(com.spire.presentation.packages.sprgab arg0, com.spire.presentation.packages.sprbdb arg1) {
      this((com.spire.presentation.packages.sprgab)(arg0));
   }

   private sprxza(com.spire.presentation.packages.sprgab arg0) {
      this.spr_u2031_ = arg0;
      super();
   }
}
