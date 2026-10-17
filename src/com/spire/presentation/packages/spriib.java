package com.spire.presentation.packages;

import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.spec.X509EncodedKeySpec;

public class spriib extends sprkra {
   private sprije spr_u2026_;
   private sprmra spr_u203C_;
   private spreae spr_u201D_;
   private sprbne spr_u2031_;

   public spreae spr_u251D__u203B_/* $VF was: spr┝※ */() {
      return this.spr_u201D_;
   }

   public boolean spr_u201C__u203B_/* $VF was: spr“※ */(String s) throws NoSuchAlgorithmException, SignatureException, NoSuchProviderException, InvalidKeyException {
      Signature signature = null;
      spriib spriib;
      if (s == null) {
         spriib = this;
         signature = Signature.getInstance(this.spr_u2026_.spr_u250F_/* $VF was: spr┏ */().spr_u2539__u2018_/* $VF was: spr┹‘ */());
      } else {
         spriib = this;
         signature = Signature.getInstance(this.spr_u2026_.spr_u250F_/* $VF was: spr┏ */().spr_u2539__u2018_/* $VF was: spr┹‘ */(), s);
      }

      PublicKey publickey = spriib.spr_u258C__u2042_/* $VF was: spr▌⁂ */(s);
      signature.initVerify(publickey);

      try {
         sprmra sprmra = new sprmra(this.spr_u201D_);
         signature.update(sprmra.spr_u00A7__u00AC_/* $VF was: spr§¬ */());
         return signature.verify(this.spr_u203C_.spr_u00A7__u00AC_/* $VF was: spr§¬ */());
      } catch (Exception exception) {
         throw new InvalidKeyException(sprshn.spr_u2156__u201C_/* $VF was: spr⅖“ */("/\u000f8\u00128]/\u0013)\u0012.\u0014$\u001aj\r?\u001f&\u0014)]!\u00183"));
      }
   }

   public PublicKey spr_u258C__u2042_/* $VF was: spr▌⁂ */(String s) throws NoSuchAlgorithmException, NoSuchProviderException, InvalidKeyException {
      sprdce sprdce = this.spr_u201D_.spr_u2503__u203B_/* $VF was: spr┃※ */();

      try {
         sprmra sprmra = new sprmra(sprdce);
         X509EncodedKeySpec x509encodedkeyspec = new X509EncodedKeySpec(sprmra.spr_u00A7__u00AC_/* $VF was: spr§¬ */());
         return KeyFactory.getInstance(sprdce.spr_u250F_/* $VF was: spr┏ */().spr_u250F_/* $VF was: spr┏ */().spr_u2539__u2018_/* $VF was: spr┹‘ */(), s)
            .generatePublic(x509encodedkeyspec);
      } catch (Exception exception) {
         throw new InvalidKeyException(sprshn.spr_u2156__u201C_/* $VF was: spr⅖“ */("/\u000f8\u00128]/\u0013)\u0012.\u0014$\u001aj\r?\u001f&\u0014)]!\u00183"));
      }
   }

   public spriib(byte[] abyte) {
      this.spr_u2031_ = spr_u2018__u203B_/* $VF was: spr‘※ */(abyte);
      this.spr_u201D_ = spreae.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2031_.spr_u2026__u222B_/* $VF was: spr…∫ */(0));
      this.spr_u2026_ = sprije.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2031_.spr_u2026__u222B_/* $VF was: spr…∫ */(1));
      this.spr_u203C_ = (sprmra)this.spr_u2031_.spr_u2026__u222B_/* $VF was: spr…∫ */(2);
   }

   public boolean spr_u2508__u2042_/* $VF was: spr┈⁂ */() throws NoSuchAlgorithmException, SignatureException, NoSuchProviderException, InvalidKeyException {
      return this.spr_u201C__u203B_/* $VF was: spr“※ */(null);
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u2031_;
   }

   private static com.spire.presentation.packages.sprbne spr_u2018__u203B_(byte[] arg0) {
      try {
         java.io.ByteArrayInputStream recoveredValue1 = new java.io.ByteArrayInputStream((byte[])(arg0));
         java.io.ByteArrayInputStream recoveredValue2 = recoveredValue1;
         com.spire.presentation.packages.sprgle recoveredValue4 = new com.spire.presentation.packages.sprgle((java.io.InputStream)(recoveredValue2));
         com.spire.presentation.packages.sprvva recoveredValue5 = ((com.spire.presentation.packages.sprgle)(recoveredValue4)).spr_u2500__uFEFF__u2014_();
         com.spire.presentation.packages.sprbne recoveredValue6 = (com.spire.presentation.packages.sprbne)((java.lang.Object)(recoveredValue5));
         return (com.spire.presentation.packages.sprbne)(recoveredValue6);
      } catch (java.lang.Exception recoveredValue7) {
         java.lang.IllegalArgumentException recoveredValue11 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprlcd.spr_u2156__u201C_((java.lang.String)(("1\u001d7\u0010*\\6\u00120\u00137\u00197\\!\u0019\"\t6\u000f'"))))));
         throw recoveredValue11;
      }
   }
}
