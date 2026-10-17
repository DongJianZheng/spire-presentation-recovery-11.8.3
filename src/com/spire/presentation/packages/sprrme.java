package com.spire.presentation.packages;

import java.io.IOException;
import java.math.BigInteger;
import java.security.cert.CRL;
import java.security.cert.X509CRL;
import java.security.cert.X509CRLSelector;

public class sprrme extends X509CRLSelector implements sprhd {
   private boolean spr_u2018_;
   private BigInteger spr_u2020_;
   private boolean spr_u2026_ = false;
   private boolean spr_u203C_ = false;
   private byte[] spr_u201D_;
   private sprbd spr_u2031_;

   public BigInteger spr_u3004__u201C_/* $VF was: spr〄“ */() {
      return this.spr_u2020_;
   }

   public sprrme() {
      this.spr_u2020_ = null;
      this.spr_u201D_ = null;
      this.spr_u2018_ = false;
   }

   public void spr_u250A__u201C_/* $VF was: spr┊“ */(BigInteger biginteger) {
      this.spr_u2020_ = biginteger;
   }

   public void spr_u2588__u222C_/* $VF was: spr█∬ */(sprbd sprbd) {
      this.spr_u2031_ = sprbd;
   }

   @Override
   public Object clone() {
      sprrme sprrme = spr_u2553__u201C_/* $VF was: spr╓“ */(this);
      sprrme.spr_u2026_ = this.spr_u2026_;
      sprrme.spr_u203C_ = this.spr_u203C_;
      sprrme.spr_u2020_ = this.spr_u2020_;
      sprrme.spr_u2031_ = this.spr_u2031_;
      sprrme.spr_u2018_ = this.spr_u2018_;
      sprrme.spr_u201D_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u201D_);
      return sprrme;
   }

   public sprbd spr_u25A7__u2019_/* $VF was: spr▧’ */() {
      return this.spr_u2031_;
   }

   @Override
   public boolean spr_u2021_/* $VF was: spr‡ */(Object object) {
      if (!(object instanceof X509CRL)) {
         return false;
      }

      X509CRL x509crl = (X509CRL)object;
      sprktm sprktm = null;

      try {
         byte[] abyte;
         if ((abyte = x509crl.getExtensionValue(sprrdm.spr_u2031_.spr_u2539__u2018_/* $VF was: spr┹‘ */())) != null) {
            sprktm = sprktm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprape.spr_u2243__u201C_/* $VF was: spr≃“ */(abyte));
         }
      } catch (Exception exception) {
         return false;
      }

      if (this.spr_u2583__u201C_/* $VF was: spr▃“ */() && sprktm == null) {
         return false;
      }

      if (this.spr_u25A8__u201C_/* $VF was: spr▨“ */() && sprktm != null) {
         return false;
      }

      if (sprktm != null && this.spr_u2020_ != null && sprktm.spr_u322C__u20DD__u21C6_/* $VF was: spr㈬⃝⇆ */().compareTo(this.spr_u2020_) == 1) {
         return false;
      }

      if (this.spr_u2018_) {
         byte[] abyte1 = x509crl.getExtensionValue(sprrdm.spr_uFE3B_.spr_u2539__u2018_/* $VF was: spr┹‘ */());
         if (this.spr_u201D_ == null) {
            if (abyte1 != null) {
               return false;
            }
         } else if (!sproze.spr_u2520__u201D_/* $VF was: spr┠” */(abyte1, this.spr_u201D_)) {
            return false;
         }
      }

      return super.match((X509CRL)object);
   }

   public void spr_u2524__u201C_/* $VF was: spr┤“ */(boolean i) {
      this.spr_u203C_ = (boolean)i;
   }

   public boolean spr_u06E9__u201C_/* $VF was: spr۩“ */() {
      return this.spr_u2018_;
   }

   public void spr_u25A2__u201C_/* $VF was: spr▢“ */(boolean i) {
      this.spr_u2018_ = (boolean)i;
   }

   public boolean spr_u25A8__u201C_/* $VF was: spr▨“ */() {
      return this.spr_u203C_;
   }

   public static sprrme spr_u2553__u201C_/* $VF was: spr╓“ */(X509CRLSelector x509crlselector) {
      if (x509crlselector == null) {
         throw new IllegalArgumentException(sprajp.spr_u2156__u201C_/* $VF was: spr⅖“ */("%c(l)vfa4g'v#\" p)ofl3n*\"5g*g%v)p"));
      }

      sprrme sprrme = new sprrme();
      sprrme.setCertificateChecking(x509crlselector.getCertificateChecking());
      sprrme.setDateAndTime(x509crlselector.getDateAndTime());

      try {
         sprrme.setIssuerNames(x509crlselector.getIssuerNames());
      } catch (IOException ioexception) {
         throw new IllegalArgumentException(ioexception.getMessage());
      }

      sprrme.setIssuers(x509crlselector.getIssuers());
      sprrme.setMaxCRLNumber(x509crlselector.getMaxCRL());
      sprrme.setMinCRLNumber(x509crlselector.getMinCRL());
      return sprrme;
   }

   public boolean spr_u2583__u201C_/* $VF was: spr▃“ */() {
      return this.spr_u2026_;
   }

   @Override
   public boolean match(CRL crl) {
      return this.spr_u2021_/* $VF was: spr‡ */(crl);
   }

   public byte[] spr_u201D__u201D_/* $VF was: spr”” */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u201D_);
   }

   public void spr_u201D__u201C_/* $VF was: spr”“ */(byte[] abyte) {
      this.spr_u201D_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
   }

   public void spr_u2013__u201C_/* $VF was: spr–“ */(boolean i) {
      this.spr_u2026_ = (boolean)i;
   }
}
