package com.spire.presentation.packages;

import java.security.GeneralSecurityException;
import java.security.Signature;
import java.security.cert.X509Certificate;

public class sprohb implements sprja {
   public final sprncb spr_u2026_;
   public final sprcyd spr_u201D_;
   public final java.security.cert.X509Certificate spr_u2031_;

   private sprqxa spr_u203C_;

   @Override
   public sprcyd spr_u2514_/* $VF was: spr└ */() {
      return this.spr_u201D_;
   }

   public sprohb(sprncb sprncb, sprcyd sprcyd, X509Certificate x509certificate) {
      this.spr_u2026_ = sprncb;
      this.spr_u201D_ = sprcyd;
      this.spr_u2031_ = x509certificate;
   }

   @Override
   public boolean spr_u251E_/* $VF was: spr┞ */() {
      return true;
   }

   @Override
   public sprga spr_u2446_/* $VF was: spr⑆ */(sprije sprije) throws sprfya {
      try {
         Signature signature;
         (signature = sprncb.spr_u2528__u203B_/* $VF was: spr┨※ */(this.spr_u2026_).spr_u2557__u203B_/* $VF was: spr╗※ */(sprije)).initVerify(this.spr_u2031_.getPublicKey());
         this.spr_u203C_ = new sprqxa(this.spr_u2026_, signature);
      } catch (GeneralSecurityException generalsecurityexception) {
         throw new sprfya(
            new StringBuilder().insert(0, sprnql.spr_u2156__u201C_/* $VF was: spr⅖“ */("#z%g6v/m(\")lfq#v3r|\"")).append(generalsecurityexception).toString(),
            generalsecurityexception
         );
      }

      Signature signature1;
      return (signature1 = sprncb.spr_u258B__u2042_/* $VF was: spr▋⁂ */(this.spr_u2026_, sprije, this.spr_u2031_.getPublicKey())) != null
         ? new spraab(this.spr_u2026_, sprije, this.spr_u203C_, signature1)
         : new sprxya(this.spr_u2026_, sprije, this.spr_u203C_);
   }
}
