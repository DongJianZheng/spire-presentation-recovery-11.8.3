package com.spire.presentation.packages;

import java.security.GeneralSecurityException;
import java.security.MessageDigest;

public class sprlyg implements sprth {
   public final sprmrg spr_u2031_;

   @Override
   public sprsm spr_u2534_/* $VF was: spr┴ */(int i) throws sprtqg {
      sproyg sproyg;
      MessageDigest messagedigest;
      try {
         messagedigest = sprmrg.spr_u215C__u2326_/* $VF was: spr⅜⌦ */(this.spr_u2031_).spr_u254B__u2326_/* $VF was: spr╋⌦ */(i);
         sproyg = new sproyg(messagedigest);
      } catch (GeneralSecurityException generalsecurityexception) {
         throw new sprtqg(
            new StringBuilder().insert(0, sprxpo.spr_u2156__u201C_/* $VF was: spr⅖“ */("./(2;#\"8%w$9k$.#>'qw")).append(generalsecurityexception).toString(),
            generalsecurityexception
         );
      }

      return new sprbxg(this, i, sproyg, messagedigest);
   }

   public sprlyg(sprmrg sprmrg) {
      this.spr_u2031_ = sprmrg;
   }
}
