package com.spire.presentation.packages;


import com.spire.presentation.packages.spra;
import com.spire.presentation.packages.sprbne;
import com.spire.presentation.packages.sprccha;
import com.spire.presentation.packages.sprfee;
import com.spire.presentation.packages.sprfjb;
import com.spire.presentation.packages.sprgle;
import com.spire.presentation.packages.sprgtb;
import com.spire.presentation.packages.sprije;
import com.spire.presentation.packages.sprjra;
import com.spire.presentation.packages.sprjze;
import com.spire.presentation.packages.sprlre;
import com.spire.presentation.packages.sprmra;
import com.spire.presentation.packages.sproje;
import com.spire.presentation.packages.sprooe;
import com.spire.presentation.packages.sprpse;
import com.spire.presentation.packages.sprrpe;
import com.spire.presentation.packages.sprszd;
import com.spire.presentation.packages.sprtzd;
import com.spire.presentation.packages.sprude;
import com.spire.presentation.packages.spruib;
import com.spire.presentation.packages.spruzd;
import com.spire.presentation.packages.sprvce;
import com.spire.presentation.packages.sprxbe;
import com.spire.presentation.packages.sprxsa;
import java.io.IOException;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.SecureRandom;
import java.security.SignatureException;
import java.security.cert.CRLException;
import java.security.cert.X509CRL;
import java.security.cert.X509CRLEntry;
import java.util.Date;
import java.util.Iterator;
import java.util.Set;
import javax.security.auth.x500.X500Principal;

/** @deprecated */
public class sprjoa {
   private sprtzd spr_u2020_;
   private sprije spr_u2026_;
   private sprvce spr_u203C_;
   private sprfee spr_u201D_ = new sprfee();
   private String spr_u2031_;

   public void spr_u25A7__u201C_/* $VF was: spr▧“ */(BigInteger biginteger, Date date, int i, Date date1) {
      this.spr_u201D_.spr_u2507__u21AE_/* $VF was: spr┇↮ */(new sprooe(biginteger), new spruzd(date), i, new sprrpe(date1));
   }

   public void spr_u2542__u201C_/* $VF was: spr╂“ */(Date date) {
      this.spr_u201D_.spr_u233C__u21AE_/* $VF was: spr⌼↮ */(new spruzd(date));
   }

   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u201D_ = new sprfee();
      this.spr_u203C_.spr_u2504_/* $VF was: spr┄ */();
   }

   /** @deprecated */
   public X509CRL spr_u215B__u2019_/* $VF was: spr⅛’ */(PrivateKey privatekey) throws SecurityException, SignatureException, InvalidKeyException {
      try {
         return this.spr_u2326__u201C_/* $VF was: spr⌦“ */(privatekey, "BC", null);
      } catch (NoSuchProviderException nosuchproviderexception) {
         throw new SecurityException(sprjze.spr_u2156__u201C_/* $VF was: spr⅖“ */("a:\u0003\tQ\u0016U\u0010G\u001cQYM\u0016WYJ\u0017P\rB\u0015O\u001cGX"));
      }
   }

   public void spr_u224C__u201C_/* $VF was: spr≌“ */(X500Principal x500principal) {
      try {
         this.spr_u201D_.spr_u2579__u21AE_/* $VF was: spr╹↮ */(new sprfjb(x500principal.getEncoded()));
      } catch (IOException ioexception) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprccha.spr_u2156__u201C_/* $VF was: spr⅖“ */("0\u0005=C'D#\u0016<\u00076\u0017 D#\u0016:\n0\r#\u0005?^s"))
               .append(ioexception)
               .toString()
         );
      }
   }

   public void spr_u2154__u201C_/* $VF was: spr⅔“ */(sprtzd sprtzd, boolean i, byte[] abyte) {
      this.spr_u203C_.spr_u2154__u201C_/* $VF was: spr⅔“ */(new sprtzd(sprtzd.spr_u2539__u2018_/* $VF was: spr┹‘ */()), (boolean)i, abyte);
   }

   public void spr_u258B__u201C_/* $VF was: spr▋“ */(sprtzd sprtzd, boolean i, spra spra) {
      this.spr_u203C_.spr_u258B__u201C_/* $VF was: spr▋“ */(new sprtzd(sprtzd.spr_u2539__u2018_/* $VF was: spr┹‘ */()), (boolean)i, spra);
   }

   public X509CRL spr_u254B__u201C_/* $VF was: spr╋“ */(PrivateKey privatekey) throws CRLException, IllegalStateException, NoSuchAlgorithmException, SignatureException, InvalidKeyException {
      return this.spr_u2594__u201C_/* $VF was: spr▔“ */(privatekey, (SecureRandom)null);
   }

   /** @deprecated */
   public X509CRL spr_u2593__u2019_/* $VF was: spr▓’ */(PrivateKey privatekey, String s) throws NoSuchProviderException, SecurityException, SignatureException, InvalidKeyException {
      return this.spr_u2326__u201C_/* $VF was: spr⌦“ */(privatekey, s, null);
   }

   public X509CRL spr_u2589__u2019_/* $VF was: spr▉’ */(PrivateKey privatekey, String s, SecureRandom securerandom) throws CRLException, IllegalStateException, NoSuchProviderException, NoSuchAlgorithmException, SignatureException, InvalidKeyException {
      sprxbe sprxbe = this.spr_u25A0__u201C_/* $VF was: spr■“ */();

      byte[] abyte;
      try {
         abyte = sprjra.spr_u2583__u2019_/* $VF was: spr▃’ */(this.spr_u2020_, this.spr_u2031_, s, privatekey, securerandom, sprxbe);
      } catch (IOException ioexception) {
         throw new sprxsa(sprjze.spr_u2156__u201C_/* $VF was: spr⅖“ */("@\u0018M\u0017L\r\u0003\u001eF\u0017F\u000bB\rFY`+oYF\u0017@\u0016G\u0010M\u001e"), ioexception);
      }

      return this.spr_u250C__u201C_/* $VF was: spr┌“ */(sprxbe, abyte);
   }

   public Iterator spr_u215F__u201C_/* $VF was: spr⅟“ */() {
      return sprjra.spr_u253E__u201C_/* $VF was: spr┾“ */();
   }

   public void spr_u258A__u2019_/* $VF was: spr▊’ */(String s, boolean i, byte[] abyte) {
      this.spr_u2154__u201C_/* $VF was: spr⅔“ */(new sprtzd(s), (boolean)i, abyte);
   }

   public void spr_u258E__u2019_/* $VF was: spr▎’ */(X509CRL x509crl) throws CRLException {
      Set set;
      if ((set = x509crl.getRevokedCertificates()) != null) {
         for (Object __recoveredObject129 : set) { X509CRLEntry x509crlentry = (X509CRLEntry)__recoveredObject129;
            sprgle sprgle = new sprgle(x509crlentry.getEncoded());

            try {
               this.spr_u201D_.spr_u25CD__u21AE_/* $VF was: spr◍↮ */(sprbne.spr_u2531__u201C_/* $VF was: spr┱“ */(sprgle.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */()));
            } catch (IOException ioexception) {
               throw new CRLException(
                  new StringBuilder()
                     .insert(
                        0,
                        sprccha.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                           "\u0001+\u00076\u0014'\r<\ns\u0014!\u000b0\u0001 \u0017:\n4D6\n0\u000b7\r=\u0003s\u000b5D\u00106\u001f^s"
                        )
                     )
                     .append(ioexception.toString())
                     .toString()
               );
            }
         }
      }
   }

   public X509CRL spr_u25A9__u2019_/* $VF was: spr▩’ */(PrivateKey privatekey, String s) throws CRLException, IllegalStateException, NoSuchProviderException, NoSuchAlgorithmException, SignatureException, InvalidKeyException {
      return this.spr_u2589__u2019_/* $VF was: spr▉’ */(privatekey, s, null);
   }

   public void spr_u258F__u2019_/* $VF was: spr▏’ */(Date date) {
      this.spr_u201D_.spr_u322B__u20E1__u21A0_/* $VF was: spr㈫⃡↠ */(new spruzd(date));
   }

   public void spr_u2554__u201C_/* $VF was: spr╔“ */(String s) {
      this.spr_u2031_ = s;

      try {
         this.spr_u2020_ = sprjra.spr_u2591__u201C_/* $VF was: spr░“ */(s);
      } catch (Exception exception) {
         throw new IllegalArgumentException(
            sprjze.spr_u2156__u201C_/* $VF was: spr⅖“ */("v\u0017H\u0017L\u000eMYP\u0010D\u0017B\rV\u000bFYW\u0000S\u001c\u0003\u000bF\bV\u001cP\rF\u001d")
         );
      }

      this.spr_u2026_ = sprjra.spr_u2447__u201C_/* $VF was: spr⑇“ */(this.spr_u2020_, s);
      this.spr_u201D_.spr_u25A1__u21AE_/* $VF was: spr□↮ */(this.spr_u2026_);
   }

   public void spr_u2153__u2019_/* $VF was: spr⅓’ */(BigInteger biginteger, Date date, int i) {
      this.spr_u201D_.spr_u2031__u21C7_/* $VF was: spr‱⇇ */(new sprooe(biginteger), new spruzd(date), i);
   }

   /** @deprecated */
   public X509CRL spr_u2155__u2019_/* $VF was: spr⅕’ */(PrivateKey privatekey, SecureRandom securerandom) throws SecurityException, SignatureException, InvalidKeyException {
      try {
         return this.spr_u2326__u201C_/* $VF was: spr⌦“ */(privatekey, "BC", securerandom);
      } catch (NoSuchProviderException nosuchproviderexception) {
         throw new SecurityException(sprccha.spr_u2156__u201C_/* $VF was: spr⅖“ */("&\u0010D#\u0016<\u0012:\u00006\u0016s\n<\u0010s\r=\u0017'\u0005?\b6\u0000r"));
      }
   }

   public void spr_u251A__u201C_/* $VF was: spr┚“ */(BigInteger biginteger, Date date, sprude sprude) {
      this.spr_u201D_.spr_u00A9__u21C7_/* $VF was: spr©⇇ */(new sprooe(biginteger), new spruzd(date), sprszd.spr_u2531__u201C_/* $VF was: spr┱“ */(sprude));
   }

   public void spr_u257D__u2019_/* $VF was: spr╽’ */(spruib spruib) {
      this.spr_u201D_.spr_u2579__u21AE_/* $VF was: spr╹↮ */(spruib);
   }

   public sprjoa() {
      this.spr_u203C_ = new sprvce();
   }

   public void spr_u2476__u201C_/* $VF was: spr⑶“ */(String s, boolean i, spra spra) {
      this.spr_u258B__u201C_/* $VF was: spr▋“ */(new sprtzd(s), (boolean)i, spra);
   }

   /** @deprecated */
   public X509CRL spr_u2326__u201C_/* $VF was: spr⌦“ */(PrivateKey privatekey, String s, SecureRandom securerandom) throws NoSuchProviderException, SecurityException, SignatureException, InvalidKeyException {
      try {
         return this.spr_u2589__u2019_/* $VF was: spr▉’ */(privatekey, s, securerandom);
      } catch (NoSuchProviderException nosuchproviderexception) {
         throw nosuchproviderexception;
      } catch (SignatureException signatureexception) {
         throw signatureexception;
      } catch (InvalidKeyException invalidkeyexception) {
         throw invalidkeyexception;
      } catch (GeneralSecurityException generalsecurityexception) {
         throw new SecurityException(
            new StringBuilder()
               .insert(0, sprjze.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c[\u001aF\tW\u0010L\u0017\u0019Y"))
               .append(generalsecurityexception)
               .toString()
         );
      }
   }

   public X509CRL spr_u2594__u201C_/* $VF was: spr▔“ */(PrivateKey privatekey, SecureRandom securerandom) throws CRLException, IllegalStateException, NoSuchAlgorithmException, SignatureException, InvalidKeyException {
      sprxbe sprxbe = this.spr_u25A0__u201C_/* $VF was: spr■“ */();

      byte[] abyte;
      try {
         abyte = sprjra.spr_u2579__u201C_/* $VF was: spr╹“ */(this.spr_u2020_, this.spr_u2031_, privatekey, securerandom, sprxbe);
      } catch (IOException ioexception) {
         throw new sprxsa(sprccha.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00072\n=\u000b'D4\u0001=\u0001!\u0005'\u0001s'\u0001(s\u0001=\u0007<\u0000:\n4"), ioexception);
      }

      return this.spr_u250C__u201C_/* $VF was: spr┌“ */(sprxbe, abyte);
   }

   private /* synthetic */ sprxbe spr_u25A0__u201C_() {
        if (!this.spr_u203C_.spr_u250A__u2013_()) {
            sprjoa sprjoa2 = this;
            sprjoa2.spr_u201D_.spr_u25A4__u21A0_(sprjoa2.spr_u203C_.spr_u2023_());
        }
        return this.spr_u201D_.spr_u2102__u21A0_();
    }

   private /* synthetic */ X509CRL spr_u250C__u201C_(sprxbe arg0, byte[] arg1) throws CRLException {
        sprlre sprlre2;
        sprlre sprlre3 = sprlre2 = new sprlre();
        sprlre3.spr_u2557__u222B_((spra)arg0);
        sprlre3.spr_u2557__u222B_((spra)this.spr_u2026_);
        sprlre sprlre4 = sprlre2;
        sprlre3.spr_u2557__u222B_((spra)new sprmra(arg1));
        return new sprgtb(new sproje((sprbne)new sprpse(sprlre2)));
    }
}
