package com.spire.presentation.packages;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidParameterException;
import java.security.cert.PKIXBuilderParameters;
import java.security.cert.PKIXParameters;
import java.security.cert.X509CertSelector;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class sprfua extends sprlsa {
   private Set spr_u201D_;
   private int spr_u2031_ = 5;

   public void spr_u2154__u201D_/* $VF was: spr⅔” */(Set set) {
      if (set == null) {
         set = Collections.EMPTY_SET;
      } else {
         this.spr_u201D_ = new HashSet(set);
      }
   }

   public static sprlsa spr_u21C7__u201D_/* $VF was: spr⇇” */(PKIXParameters pkixparameters) {
      sprfua sprfua;
      try {
         sprfua = new sprfua(pkixparameters.getTrustAnchors(), sprgma.spr_u2522__u201C_/* $VF was: spr┢“ */((X509CertSelector)pkixparameters.getTargetCertConstraints()));
      } catch (Exception exception) {
         throw new RuntimeException(exception.getMessage());
      }

      sprfua.spr_u232D__u201D_/* $VF was: spr⌭” */(pkixparameters);
      return sprfua;
   }

   public sprfua(Set set, sprb sprb) throws InvalidAlgorithmParameterException {
      super(set);
      this.spr_u201D_ = Collections.EMPTY_SET;
      this.spr_u2586__u201D_/* $VF was: spr▆” */(sprb);
   }

   @Override
   public void spr_u232D__u201D_/* $VF was: spr⌭” */(PKIXParameters pkixparameters) {
      super.spr_u232D__u201D_/* $VF was: spr⌭” */(pkixparameters);
      if (pkixparameters instanceof sprfua) {
         sprfua sprfua = (sprfua)pkixparameters;
         this.spr_u2031_ = sprfua.spr_u2031_;
         this.spr_u201D_ = new HashSet(sprfua.spr_u201D_);
      }

      if (pkixparameters instanceof PKIXBuilderParameters) {
         PKIXBuilderParameters pkixbuilderparameters = (PKIXBuilderParameters)pkixparameters;
         this.spr_u2031_ = pkixbuilderparameters.getMaxPathLength();
      }
   }

   public Set spr_u21A1__u201D_/* $VF was: spr↡” */() {
      return Collections.unmodifiableSet(this.spr_u201D_);
   }

   public void spr_u2593__u201D_/* $VF was: spr▓” */(int i) {
      if (i < -1) {
         throw new InvalidParameterException(
            sprdhea.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "(X\u0019\u0010\u0011Q\u0004Y\u0011E\u0011\u0010\fQ\bX\\\\\u0019^\u001bD\u0014\u0010\fQ\u000eQ\u0011U\bU\u000e\u0010\u001fQ\u0012\u0010\u0012_\b\u0010\u001eU\\\\\u0019C\u000f\u0010\bX\u001d^\\\u001dM\u001e"
            )
         );
      }

      this.spr_u2031_ = i;
   }

   @Override
   public Object clone() {
      sprfua sprfua = null;

      try {
         sprfua = new sprfua(this.getTrustAnchors(), this.spr_u2515__u201D_/* $VF was: spr┕” */());
      } catch (Exception exception) {
         throw new RuntimeException(exception.getMessage());
      }

      sprfua.spr_u232D__u201D_/* $VF was: spr⌭” */(this);
      return sprfua;
   }

   public int spr_u2582__u201D_/* $VF was: spr▂” */() {
      return this.spr_u2031_;
   }
}
