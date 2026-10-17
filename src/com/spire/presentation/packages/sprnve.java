package com.spire.presentation.packages;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidParameterException;
import java.security.cert.PKIXBuilderParameters;
import java.security.cert.PKIXParameters;
import java.security.cert.X509CertSelector;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/** @deprecated */
public class sprnve extends sprpre {
   private Set spr_u203C_;
   private int spr_u201D_ = 5;

   @Override
   public void spr_u232D__u201D_/* $VF was: spr⌭” */(PKIXParameters pkixparameters) {
      super.spr_u232D__u201D_/* $VF was: spr⌭” */(pkixparameters);
      if (pkixparameters instanceof sprnve) {
         sprnve sprnve = (sprnve)pkixparameters;
         this.spr_u201D_ = sprnve.spr_u201D_;
         this.spr_u203C_ = new HashSet(sprnve.spr_u203C_);
      }

      if (pkixparameters instanceof PKIXBuilderParameters) {
         PKIXBuilderParameters pkixbuilderparameters = (PKIXBuilderParameters)pkixparameters;
         this.spr_u201D_ = pkixbuilderparameters.getMaxPathLength();
      }
   }

   public void spr_u2154__u201D_/* $VF was: spr⅔” */(Set set) {
      if (set == null) {
         set = Collections.EMPTY_SET;
      } else {
         this.spr_u203C_ = new HashSet(set);
      }
   }

   public static sprpre spr_u21C7__u201D_/* $VF was: spr⇇” */(PKIXParameters pkixparameters) {
      sprnve sprnve;
      try {
         sprnve = new sprnve(pkixparameters.getTrustAnchors(), sprhve.spr_u2522__u201C_/* $VF was: spr┢“ */((X509CertSelector)pkixparameters.getTargetCertConstraints()));
      } catch (Exception exception) {
         throw new RuntimeException(exception.getMessage());
      }

      sprnve.spr_u232D__u201D_/* $VF was: spr⌭” */(pkixparameters);
      return sprnve;
   }

   public int spr_u2582__u201D_/* $VF was: spr▂” */() {
      return this.spr_u201D_;
   }

   public Set spr_u21A1__u201D_/* $VF was: spr↡” */() {
      return Collections.unmodifiableSet(this.spr_u203C_);
   }

   public sprnve(Set set, sprhd sprhd) throws InvalidAlgorithmParameterException {
      super(set);
      this.spr_u203C_ = Collections.EMPTY_SET;
      this.spr_u222F__u222C_/* $VF was: spr∯∬ */(sprhd);
   }

   @Override
   public Object clone() {
      sprnve sprnve = null;

      try {
         sprnve = new sprnve(this.getTrustAnchors(), this.spr_u2515__u201D_/* $VF was: spr┕” */());
      } catch (Exception exception) {
         throw new RuntimeException(exception.getMessage());
      }

      sprnve.spr_u232D__u201D_/* $VF was: spr⌭” */(this);
      return sprnve;
   }

   public void spr_u2593__u201D_/* $VF was: spr▓” */(int i) {
      if (i < -1) {
         throw new InvalidParameterException(
            sprzpj.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "n\u0000_HW\tB\u0001W\u001dWHJ\tN\u0000\u001a\u0004_\u0006]\u001cRHJ\tH\tW\rN\rHHY\tTHT\u0007NHX\r\u001a\u0004_\u001bIHN\u0000[\u0006\u001aE\u000bF"
            )
         );
      }

      this.spr_u201D_ = i;
   }
}
