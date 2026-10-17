package com.spire.presentation.packages;


import com.spire.presentation.packages.sprhd;
import com.spire.presentation.packages.sprktm;
import com.spire.presentation.packages.sprmck;
import com.spire.presentation.packages.sproug;
import com.spire.presentation.packages.sproze;
import com.spire.presentation.packages.sprrdm;
import com.spire.presentation.packages.sprswj;
import com.spire.presentation.packages.sprwck;
import java.math.BigInteger;
import java.security.cert.CRL;
import java.security.cert.CRLSelector;
import java.security.cert.CertStore;
import java.security.cert.CertStoreException;
import java.security.cert.X509CRL;
import java.security.cert.X509CRLSelector;
import java.security.cert.X509Certificate;
import java.util.Collection;

public class sprlxj<T extends CRL> implements sprhd<T> {
   private final boolean spr_u2018_;
   private final CRLSelector spr_u2020_;
   private final BigInteger spr_u2026_;
   private final boolean spr_u203C_;
   private final byte[] spr_u201D_;
   private final boolean spr_u2031_;


   private sprlxj(sprwck selector) {
      this(selector, null);
   }

   public sprlxj(sprwck selector, sprmck access) {
      this.spr_u2018_ = sprwck.spr_u201C__u2444_(selector);
      this.spr_u2020_ = sprwck.spr_u232C__u2444_(selector);
      this.spr_u2026_ = sprwck.spr_u2519__u2440_(selector);
      this.spr_u203C_ = sprwck.spr_u2122__u2440_(selector);
      this.spr_u201D_ = sprwck.spr_u25A4__u2440_(selector);
      this.spr_u2031_ = sprwck.spr_u2555__u2440_(selector);
   }

   public X509Certificate spr_u215B__u2440_/* $VF was: spr⅛⑀ */() {
      return this.spr_u2020_ instanceof X509CRLSelector ? ((X509CRLSelector)this.spr_u2020_).getCertificateChecking() : null;
   }

   public boolean spr_u06E9__u201C_/* $VF was: spr۩“ */() {
      return this.spr_u203C_;
   }

   public boolean spr_u2583__u201C_/* $VF was: spr▃“ */() {
      return this.spr_u2018_;
   }

   public boolean spr_u322B__u20E1__u2327_/* $VF was: spr㈫⃡⌧ */(CRL crl) {
      if (!(crl instanceof X509CRL)) {
         return this.spr_u2020_.match(crl);
      }

      X509CRL x509crl = (X509CRL)crl;
      sprktm sprktm = null;

      try {
         byte[] abyte;
         if ((abyte = x509crl.getExtensionValue(sprrdm.spr_u2031_.spr_u2539__u2018_/* $VF was: spr┹‘ */())) != null) {
            sprktm = sprktm.spr_u2531__u201C_/* $VF was: spr┱“ */(sproug.spr_u2531__u201C_/* $VF was: spr┱“ */(abyte).spr_u222D__u21C6_/* $VF was: spr∭⇆ */());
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

      if (sprktm != null && this.spr_u2026_ != null && sprktm.spr_u322C__u20DD__u21C6_/* $VF was: spr㈬⃝⇆ */().compareTo(this.spr_u2026_) == 1) {
         return false;
      }

      if (this.spr_u203C_) {
         byte[] abyte1 = x509crl.getExtensionValue(sprrdm.spr_uFE3B_.spr_u2539__u2018_/* $VF was: spr┹‘ */());
         if (this.spr_u201D_ == null) {
            if (abyte1 != null) {
               return false;
            }
         } else if (!sproze.spr_u2520__u201D_/* $VF was: spr┠” */(abyte1, this.spr_u201D_)) {
            return false;
         }
      }

      return this.spr_u2020_.match(crl);
   }

   @Override
   public Object clone() {
      return this;
   }

   public static Collection<? extends CRL> spr_u00A7__u2440_/* $VF was: spr§⑀ */(sprlxj sprlxj, CertStore certstore) throws CertStoreException {
      return certstore.getCRLs(new sprswj(sprlxj));
   }

   public byte[] spr_u201D__u201D_/* $VF was: spr”” */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u201D_);
   }

   public BigInteger spr_u3004__u201C_/* $VF was: spr〄“ */() {
      return this.spr_u2026_;
   }

   public boolean spr_u25A8__u201C_/* $VF was: spr▨“ */() {
      return this.spr_u2031_;
   }

   public static /* synthetic */ CRLSelector spr_u06E9__u2440_(sprlxj arg0) {
        return arg0.spr_u2020_;
    }

   public boolean spr_u2021_(java.lang.Object arg0) {
      java.security.cert.CRL recoveredValue0 = (java.security.cert.CRL)((java.lang.Object)(arg0));
      boolean recoveredValue1 = ((com.spire.presentation.packages.sprlxj)(this)).spr_u322B__u20E1__u2327_((java.security.cert.CRL)(recoveredValue0));
      return recoveredValue1;
   }

}
