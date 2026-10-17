package com.spire.presentation.packages;

import java.io.IOException;
import java.math.BigInteger;
import java.security.cert.CRL;
import java.security.cert.X509CRL;
import java.security.cert.X509CRLSelector;

public class sprgva extends X509CRLSelector implements sprb {
   private BigInteger spr_u2018_;
   private sprz spr_u2020_;
   private boolean spr_u2026_;
   private boolean spr_u203C_ = false;
   private byte[] spr_u201D_;
   private boolean spr_u2031_ = false;

   @Override
   public boolean match(CRL crl) {
      return this.spr_u2021_/* $VF was: spr‡ */(crl);
   }

   public void spr_u201D__u201C_/* $VF was: spr”“ */(byte[] abyte) {
      this.spr_u201D_ = sprzra.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
   }

   public boolean spr_u2583__u201C_/* $VF was: spr▃“ */() {
      return this.spr_u203C_;
   }

   public void spr_u2519__u201C_/* $VF was: spr┙“ */(sprz sprz) {
      this.spr_u2020_ = sprz;
   }

   public boolean spr_u25A8__u201C_/* $VF was: spr▨“ */() {
      return this.spr_u2031_;
   }

   @Override
   public boolean spr_u2021_/* $VF was: spr‡ */(Object object) {
      if (!(object instanceof X509CRL)) {
         return false;
      }

      X509CRL x509crl = (X509CRL)object;
      sprooe sprooe = null;

      try {
         byte[] abyte;
         if ((abyte = x509crl.getExtensionValue(sprude.spr_u2021_.spr_u2539__u2018_/* $VF was: spr┹‘ */())) != null) {
            sprooe = sprooe.spr_u2531__u201C_/* $VF was: spr┱“ */(sprtua.spr_u2243__u201C_/* $VF was: spr≃“ */(abyte));
         }
      } catch (Exception exception) {
         return false;
      }

      if (this.spr_u2583__u201C_/* $VF was: spr▃“ */() && sprooe == null) {
         return false;
      }

      if (this.spr_u25A8__u201C_/* $VF was: spr▨“ */() && sprooe != null) {
         return false;
      }

      if (sprooe != null && this.spr_u2018_ != null && sprooe.spr_u322C__u20DD__u21C6_/* $VF was: spr㈬⃝⇆ */().compareTo(this.spr_u2018_) == 1) {
         return false;
      }

      if (this.spr_u2026_) {
         byte[] abyte1 = x509crl.getExtensionValue(sprude.spr_u2031_.spr_u2539__u2018_/* $VF was: spr┹‘ */());
         if (this.spr_u201D_ == null) {
            if (abyte1 != null) {
               return false;
            }
         } else if (!sprzra.spr_u2520__u201D_/* $VF was: spr┠” */(abyte1, this.spr_u201D_)) {
            return false;
         }
      }

      return super.match((X509CRL)object);
   }

   public sprz spr_u25A7__u2019_/* $VF was: spr▧’ */() {
      return this.spr_u2020_;
   }

   public void spr_u250A__u201C_/* $VF was: spr┊“ */(BigInteger biginteger) {
      this.spr_u2018_ = biginteger;
   }

   public BigInteger spr_u3004__u201C_/* $VF was: spr〄“ */() {
      return this.spr_u2018_;
   }

   public void spr_u25A2__u201C_/* $VF was: spr▢“ */(boolean i) {
      this.spr_u2026_ = (boolean)i;
   }

   public void spr_u2524__u201C_/* $VF was: spr┤“ */(boolean i) {
      this.spr_u2031_ = (boolean)i;
   }

   public static sprgva spr_u2553__u201C_/* $VF was: spr╓“ */(X509CRLSelector x509crlselector) {
      if (x509crlselector == null) {
         throw new IllegalArgumentException(
            sprosc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000K\rD\f^CI\u0011O\u0002^\u0006\n\u0005X\fGCD\u0016F\u000f\n\u0010O\u000fO\u0000^\fX")
         );
      }

      sprgva sprgva = new sprgva();
      sprgva.setCertificateChecking(x509crlselector.getCertificateChecking());
      sprgva.setDateAndTime(x509crlselector.getDateAndTime());

      try {
         sprgva.setIssuerNames(x509crlselector.getIssuerNames());
      } catch (IOException ioexception) {
         throw new IllegalArgumentException(ioexception.getMessage());
      }

      sprgva.setIssuers(x509crlselector.getIssuers());
      sprgva.setMaxCRLNumber(x509crlselector.getMaxCRL());
      sprgva.setMinCRLNumber(x509crlselector.getMinCRL());
      return sprgva;
   }

   public void spr_u2013__u201C_/* $VF was: spr–“ */(boolean i) {
      this.spr_u203C_ = (boolean)i;
   }

   public boolean spr_u06E9__u201C_/* $VF was: spr۩“ */() {
      return this.spr_u2026_;
   }

   public sprgva() {
      this.spr_u2018_ = null;
      this.spr_u201D_ = null;
      this.spr_u2026_ = false;
   }

   public byte[] spr_u201D__u201D_/* $VF was: spr”” */() {
      return sprzra.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u201D_);
   }

   @Override
   public Object clone() {
      sprgva sprgva = spr_u2553__u201C_/* $VF was: spr╓“ */(this);
      sprgva.spr_u203C_ = this.spr_u203C_;
      sprgva.spr_u2031_ = this.spr_u2031_;
      sprgva.spr_u2018_ = this.spr_u2018_;
      sprgva.spr_u2020_ = this.spr_u2020_;
      sprgva.spr_u2026_ = this.spr_u2026_;
      sprgva.spr_u201D_ = sprzra.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u201D_);
      return sprgva;
   }
}
