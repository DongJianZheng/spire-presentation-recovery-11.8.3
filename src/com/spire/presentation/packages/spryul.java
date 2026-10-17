package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;

public class spryul {
   private sprvol spr_u2031_ = new sprwtl();

   public spryul spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u2031_ = new sprnnl(s);
      return this;
   }

   public X509Certificate spr_u2503__u2500_/* $VF was: spr┃─ */(sprtpl sprtpl) throws CertificateException {
      try {
         CertificateFactory certificatefactory = this.spr_u2031_.spr_u257C__u21AE_/* $VF was: spr╼↮ */(sprghb.spr_u2156__u201C_/* $VF was: spr⅖“ */("[]6C:"));
         return (X509Certificate)certificatefactory.generateCertificate(new ByteArrayInputStream(sprtpl.spr_u2018_/* $VF was: spr‘ */()));
      } catch (IOException ioexception) {
         throw new sprprl(
            new StringBuilder()
               .insert(
                  0,
                  sprtiz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\u0012\u000b\u0014\u0016\u0007\u0007\u001e\u001c\u0019S\u0007\u0012\u0005\u0000\u001e\u001d\u0010S\u0014\u0016\u0005\u0007\u001e\u0015\u001e\u0010\u0016\u0007\u0012IW"
                  )
               )
               .append(ioexception.getMessage())
               .toString(),
            ioexception
         );
      } catch (NoSuchProviderException nosuchproviderexception) {
         throw new sprtnl(
            new StringBuilder()
               .insert(0, sprghb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010b\u001dm\u001cwSe\u001am\u0017#\u0001f\u0002v\u001aq\u0016gSs\u0001l\u0005j\u0017f\u00019"))
               .append(nosuchproviderexception.getMessage())
               .toString(),
            nosuchproviderexception
         );
      }
   }

   public spryul() {
      this.spr_u2031_ = new sprwtl();
   }

   public spryul spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u2031_ = new sprwql(provider);
      return this;
   }
}
