package com.spire.presentation.packages;

import java.security.Provider;
import java.security.PublicKey;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;

public class spryll extends sprwcl {
   public spryll(X509Certificate x509certificate, sprymg sprymg) throws CertificateEncodingException {
      super(new sprdsm(new sprowl(x509certificate).spr_u2509__u201D_/* $VF was: spr┉” */()), sprymg);
   }

   public spryll(byte[] abyte, sprymg sprymg) {
      super(abyte, sprymg);
   }

   public spryll(X509Certificate x509certificate, sprddm sprddm) throws CertificateEncodingException {
      super(new sprdsm(new sprowl(x509certificate).spr_u2509__u201D_/* $VF was: spr┉” */()), new sprwmg(sprddm, x509certificate.getPublicKey()));
   }

   public spryll spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      ((sprwmg)this.spr_u2031_).spr_u253B__u2042_/* $VF was: spr┻⁂ */(s);
      return this;
   }

   public spryll(X509Certificate x509certificate) throws CertificateEncodingException {
      super(new sprdsm(new sprowl(x509certificate).spr_u2509__u201D_/* $VF was: spr┉” */()), new sprwmg(x509certificate));
   }

   public spryll(byte[] abyte, PublicKey publickey) {
      super(abyte, new sprwmg(publickey));
   }

   public spryll(byte[] abyte, sprddm sprddm, PublicKey publickey) {
      super(abyte, new sprwmg(sprddm, publickey));
   }

   public spryll spr_u06E9__u2326_/* $VF was: spr۩⌦ */(sprlem sprlem, String s) {
      ((sprwmg)this.spr_u2031_).spr_u06E9__u2326_/* $VF was: spr۩⌦ */(sprlem, s);
      return this;
   }

   public spryll spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      ((sprwmg)this.spr_u2031_).spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(provider);
      return this;
   }
}
