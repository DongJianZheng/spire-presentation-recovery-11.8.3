package com.spire.presentation.packages;

import java.security.GeneralSecurityException;
import java.security.Signature;
import java.security.cert.X509Certificate;

public class sprnig implements sprhk {
   public final java.security.cert.X509Certificate spr_u203C_;
   public final sprhpg spr_u201D_;
   public final sprtpl spr_u2031_;

   public sprnig(sprhpg sprhpg, sprtpl sprtpl, X509Certificate x509certificate) {
      this.spr_u201D_ = sprhpg;
      this.spr_u2031_ = sprtpl;
      this.spr_u203C_ = x509certificate;
   }

   @Override
   public sprtpl spr_u2514_/* $VF was: spr└ */() {
      return this.spr_u2031_;
   }

   @Override
   public boolean spr_u251E_/* $VF was: spr┞ */() {
      return true;
   }

   @Override
   public sprge spr_u2013__u00AC_/* $VF was: spr–¬ */(sprddm sprddm) throws sprhjg {
      if (sprddm.spr_u250F_/* $VF was: spr┏ */().spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprow.spr_u2013_)) {
         return sprhpg.spr_u2534__u2327_/* $VF was: spr┴⌧ */(this.spr_u201D_, sprddm, this.spr_u203C_.getPublicKey());
      }

      Signature signature;
      try {
         (signature = sprhpg.spr_u2515__u2327_/* $VF was: spr┕⌧ */(this.spr_u201D_).spr_u2502__u2327_/* $VF was: spr│⌧ */(sprddm)).initVerify(this.spr_u203C_.getPublicKey());
      } catch (GeneralSecurityException generalsecurityexception) {
         throw new sprhjg(
            new StringBuilder()
               .insert(0, sprwjaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006\u007f\u0000b\u0013s\nh\r'\fiCt\u0006s\u0016wY'"))
               .append(generalsecurityexception)
               .toString(),
            generalsecurityexception
         );
      }

      Signature signature1;
      return (signature1 = sprhpg.spr_u2030__u2326_/* $VF was: spr‰⌦ */(this.spr_u201D_, sprddm, this.spr_u203C_.getPublicKey())) != null
         ? new sprfig(sprddm, signature, signature1)
         : new sprijg(sprddm, signature);
   }
}
