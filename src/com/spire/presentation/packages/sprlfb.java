package com.spire.presentation.packages;

import java.security.GeneralSecurityException;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.SecureRandom;
import java.security.Signature;

public class sprlfb {
   private SecureRandom spr_u2026_;
   private String spr_u203C_;
   private sprlxa spr_u201D_ = new sprlxa(new sprkvd());
   private sprije spr_u2031_;

   public sprlfb spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u201D_ = new sprlxa(new spritd(provider));
      return this;
   }

   public sprlfb spr_u2159__u2042_/* $VF was: spr⅙⁂ */(SecureRandom securerandom) {
      this.spr_u2026_ = securerandom;
      return this;
   }

   public sprlfb spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u201D_ = new sprlxa(new sprrwd(s));
      return this;
   }

   public sprlfb(String s) {
      this.spr_u203C_ = s;
      this.spr_u2031_ = new sprwxa().spr_u2524_/* $VF was: spr┤ */(s);
   }

   public sprqa spr_u25A7__u2042_/* $VF was: spr▧⁂ */(PrivateKey privatekey) throws sprfya {
      try {
         Signature signature = this.spr_u201D_.spr_u2557__u203B_/* $VF was: spr╗※ */(this.spr_u2031_);
         if (this.spr_u2026_ != null) {
            signature.initSign(privatekey, this.spr_u2026_);
         } else {
            signature.initSign(privatekey);
         }

         return new sprweb(this, signature);
      } catch (GeneralSecurityException generalsecurityexception) {
         throw new sprfya(
            new StringBuilder()
               .insert(0, sprqnl.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z)W&V<\u0019+K-X<\\hJ!^&\\:\u0003h"))
               .append(generalsecurityexception.getMessage())
               .toString(),
            generalsecurityexception
         );
      }
   }

   public static com.spire.presentation.packages.sprije spr_u253A__u2042_(com.spire.presentation.packages.sprlfb arg0) {
      com.spire.presentation.packages.sprije recoveredValue0 = arg0.spr_u2031_;
      return recoveredValue0;
   }
}
