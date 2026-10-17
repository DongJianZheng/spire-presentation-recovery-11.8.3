package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.security.cert.CRLException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509CRL;

public class sprjqd {
   private sprmtd spr_u2031_ = new sprqvd();

   public X509CRL spr_u00A7__u21AE_/* $VF was: spr§↮ */(spreud spreud) throws CRLException {
      try {
         CertificateFactory certificatefactory = this.spr_u2031_.spr_u257C__u21AE_/* $VF was: spr╼↮ */(sprrdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("Se>{2"));
         return (X509CRL)certificatefactory.generateCRL(new ByteArrayInputStream(spreud.spr_u2018_/* $VF was: spr‘ */()));
      } catch (IOException ioexception) {
         throw new sprgyd(
            this,
            new StringBuilder()
               .insert(0, sprmvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("dWbJq[h@o\u000fqNs\\hAf\u000fbJs[hIhL`[d\u0015!"))
               .append(ioexception.getMessage())
               .toString(),
            ioexception
         );
      } catch (NoSuchProviderException nosuchproviderexception) {
         throw new sprgyd(
            this,
            new StringBuilder()
               .insert(0, sprrdaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("(j%e$\u007fkm\"e/+9n:~\"y.ok{9d=b/n91"))
               .append(nosuchproviderexception.getMessage())
               .toString(),
            nosuchproviderexception
         );
      } catch (CertificateException certificateexception) {
         throw new sprgyd(
            this,
            new StringBuilder()
               .insert(0, sprmvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("bNoAn[!LsJ`[d\u000fgNb[n]x\u0015!"))
               .append(certificateexception.getMessage())
               .toString(),
            certificateexception
         );
      }
   }

   public sprjqd spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u2031_ = new sprhzd(provider);
      return this;
   }

   public sprjqd() {
      this.spr_u2031_ = new sprqvd();
   }

   public sprjqd spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u2031_ = new sprrtd(s);
      return this;
   }
}
