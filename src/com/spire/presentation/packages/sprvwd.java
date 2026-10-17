package com.spire.presentation.packages;

import java.security.Provider;
import java.security.PublicKey;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;

public class sprvwd extends sprvtd {
   public sprvwd(X509Certificate x509certificate, sprije sprije) throws CertificateEncodingException {
      super(new sprvre(new spreyd(x509certificate).spr_u2509__u201D_/* $VF was: spr┉” */()), new sprdhb(sprije, x509certificate.getPublicKey()));
   }

   public sprvwd(byte[] abyte, sprije sprije, PublicKey publickey) {
      super(abyte, new sprdhb(sprije, publickey));
   }

   public sprvwd spr_u2588__u2042_/* $VF was: spr█⁂ */(sprtzd sprtzd, String s) {
      ((sprdhb)this.spr_u2031_).spr_u2588__u2042_/* $VF was: spr█⁂ */(sprtzd, s);
      return this;
   }

   public sprvwd spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      ((sprdhb)this.spr_u2031_).spr_u253B__u2042_/* $VF was: spr┻⁂ */(s);
      return this;
   }

   public sprvwd spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      ((sprdhb)this.spr_u2031_).spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(provider);
      return this;
   }

   public sprvwd(byte[] abyte, PublicKey publickey) {
      super(abyte, new sprdhb(publickey));
   }

   public sprvwd(X509Certificate x509certificate) throws CertificateEncodingException {
      super(new sprvre(new spreyd(x509certificate).spr_u2509__u201D_/* $VF was: spr┉” */()), new sprdhb(x509certificate));
   }
}
