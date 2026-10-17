package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.security.cert.CRLException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509CRL;

public class sprztl {
   private sprvol spr_u2031_ = new sprwtl();

   public sprztl() {
      this.spr_u2031_ = new sprwtl();
   }

   public sprztl spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u2031_ = new sprnnl(s);
      return this;
   }

   public X509CRL spr_u2523__u2476_/* $VF was: spr┣⑶ */(sprpxl sprpxl) throws CRLException {
      try {
         CertificateFactory certificatefactory = this.spr_u2031_.spr_u257C__u21AE_/* $VF was: spr╼↮ */(sprafja.spr_u2156__u201C_/* $VF was: spr⅖“ */("$NIPE"));
         return (X509CRL)certificatefactory.generateCRL(new ByteArrayInputStream(sprpxl.spr_u2018_/* $VF was: spr‘ */()));
      } catch (IOException ioexception) {
         throw new sprltl(
            new StringBuilder().insert(0, sprxpe.spr_u2156__u201C_/* $VF was: spr⅖“ */("nfh{{jbqe>{\u007fymbpl>h{yjbxb}jjn$+")).append(ioexception.getMessage()).toString(),
            ioexception
         );
      } catch (NoSuchProviderException nosuchproviderexception) {
         throw new sprltl(
            new StringBuilder()
               .insert(
                  0,
                  sprafja.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\u0003\u001d\u000e\u0012\u000f\b@\u001a\t\u0012\u0004\\\u0012\u0019\u0011\t\t\u000e\u0005\u0018@\f\u0012\u0013\u0016\u0015\u0004\u0019\u0012F"
                  )
               )
               .append(nosuchproviderexception.getMessage())
               .toString(),
            nosuchproviderexception
         );
      } catch (CertificateException certificateexception) {
         throw new sprltl(
            new StringBuilder()
               .insert(0, sprxpe.spr_u2156__u201C_/* $VF was: spr⅖“ */("h\u007fepdj+}y{jjn>m\u007fhjdlr$+"))
               .append(certificateexception.getMessage())
               .toString(),
            certificateexception
         );
      }
   }

   public sprztl spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u2031_ = new sprwql(provider);
      return this;
   }
}
