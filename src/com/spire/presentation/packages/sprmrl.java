package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;

public class sprmrl {
   private final sprjj spr_u2031_;

   public sprmrl(sprjj sprjj) {
      this.spr_u2031_ = sprjj;
   }

   public sprnvl spr_u2500__u2476_/* $VF was: spr─⑶ */(String s) throws sprixl {
      byte[] abyte = sprkoe.spr_u2026__u2021_/* $VF was: spr…‡ */(s.substring(0, s.indexOf(64)));

      try {
         OutputStream outputstream = this.spr_u2031_.spr_u233C_/* $VF was: spr⌼ */();
         outputstream.write(abyte);
         outputstream.close();
      } catch (IOException ioexception) {
         throw new sprixl(
            new StringBuilder()
               .insert(0, sprxll.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005:16<1p ?t35<7%81 5t4=71# p'$&9:7np"))
               .append(ioexception.getMessage())
               .toString(),
            ioexception
         );
      }

      byte[] abyte1 = this.spr_u2031_.spr_u2525_/* $VF was: spr┥ */();
      String s1 = new StringBuilder()
         .insert(0, sprkoe.spr_u25D1__u2019_/* $VF was: spr◑’ */(sprfqe.spr_u251C__u201D_/* $VF was: spr├” */(abyte1)))
         .append(sprumn.spr_u2156__u201C_/* $VF was: spr⅖“ */("-Xpjjjfdfuw)"))
         .append(s.substring(s.indexOf(64) + 1))
         .toString();
      return new sprnvl(s1);
   }
}
