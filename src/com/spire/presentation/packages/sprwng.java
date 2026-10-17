package com.spire.presentation.packages;

import java.io.IOException;
import java.math.BigInteger;
import java.security.cert.CRL;
import java.security.cert.X509CRL;
import java.security.cert.X509CRLSelector;

public class sprwng extends X509CRLSelector implements sprhd {
   private boolean spr_u2020_;
   private boolean spr_u2026_ = false;
   private byte[] spr_u203C_;
   private BigInteger spr_u201D_;
   private boolean spr_u2031_;

   public void spr_u25A2__u201C_/* $VF was: spr▢“ */(boolean i) {
      this.spr_u2031_ = (boolean)i;
   }

   public boolean spr_u06E9__u201C_/* $VF was: spr۩“ */() {
      return this.spr_u2031_;
   }

   public static sprwng spr_u2553__u201C_/* $VF was: spr╓“ */(X509CRLSelector x509crlselector) {
      if (x509crlselector == null) {
         throw new IllegalArgumentException(
            sprpwz.spr_u2156__u201C_/* $VF was: spr⅖“ */(">\u00023\r2\u0017}\u0000/\u0006<\u00178C;\u00112\u000e}\r(\u000f1C.\u00061\u0006>\u00172\u0011")
         );
      }

      sprwng sprwng = new sprwng();
      sprwng.setCertificateChecking(x509crlselector.getCertificateChecking());
      sprwng.setDateAndTime(x509crlselector.getDateAndTime());

      try {
         sprwng.setIssuerNames(x509crlselector.getIssuerNames());
      } catch (IOException ioexception) {
         throw new IllegalArgumentException(ioexception.getMessage());
      }

      sprwng.setIssuers(x509crlselector.getIssuers());
      sprwng.setMaxCRLNumber(x509crlselector.getMaxCRL());
      sprwng.setMinCRLNumber(x509crlselector.getMinCRL());
      return sprwng;
   }

   public sprwng() {
      this.spr_u2020_ = false;
      this.spr_u201D_ = null;
      this.spr_u203C_ = null;
      this.spr_u2031_ = false;
   }

   public void spr_u2524__u201C_/* $VF was: spr┤“ */(boolean i) {
      this.spr_u2020_ = (boolean)i;
   }

   @Override
   public Object clone() {
      sprwng sprwng = spr_u2553__u201C_/* $VF was: spr╓“ */(this);
      sprwng.spr_u2026_ = this.spr_u2026_;
      sprwng.spr_u2020_ = this.spr_u2020_;
      sprwng.spr_u201D_ = this.spr_u201D_;
      sprwng.spr_u2031_ = this.spr_u2031_;
      sprwng.spr_u203C_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u203C_);
      return sprwng;
   }

   public void spr_u2013__u201C_/* $VF was: spr–“ */(boolean i) {
      this.spr_u2026_ = (boolean)i;
   }

   public BigInteger spr_u3004__u201C_/* $VF was: spr〄“ */() {
      return this.spr_u201D_;
   }

   public boolean spr_u25A8__u201C_/* $VF was: spr▨“ */() {
      return this.spr_u2020_;
   }

   public byte[] spr_u201D__u201D_/* $VF was: spr”” */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u203C_);
   }

   public boolean spr_u2583__u201C_/* $VF was: spr▃“ */() {
      return this.spr_u2026_;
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
            sprktm = sprktm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprrvl.spr_u222D__u2476_/* $VF was: spr∭⑶ */(abyte));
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

      if (sprktm != null && this.spr_u201D_ != null && sprktm.spr_u322C__u20DD__u21C6_/* $VF was: spr㈬⃝⇆ */().compareTo(this.spr_u201D_) == 1) {
         return false;
      }

      if (this.spr_u2031_) {
         byte[] abyte1 = x509crl.getExtensionValue(sprrdm.spr_uFE3B_.spr_u2539__u2018_/* $VF was: spr┹‘ */());
         if (this.spr_u203C_ == null) {
            if (abyte1 != null) {
               return false;
            }
         } else if (!sproze.spr_u2520__u201D_/* $VF was: spr┠” */(abyte1, this.spr_u203C_)) {
            return false;
         }
      }

      return super.match((X509CRL)object);
   }

   public void spr_u250A__u201C_/* $VF was: spr┊“ */(BigInteger biginteger) {
      this.spr_u201D_ = biginteger;
   }

   @Override
   public boolean match(CRL crl) {
      return this.spr_u2021_/* $VF was: spr‡ */(crl);
   }

   public void spr_u201D__u201C_/* $VF was: spr”“ */(byte[] abyte) {
      this.spr_u203C_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
   }
}
