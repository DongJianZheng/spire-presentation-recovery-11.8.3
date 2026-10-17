package com.spire.presentation.packages;


import com.spire.presentation.packages.spra;
import com.spire.presentation.packages.sprbee;
import com.spire.presentation.packages.sprbnb;
import com.spire.presentation.packages.sprcge;
import com.spire.presentation.packages.sprdce;
import com.spire.presentation.packages.spresa;
import com.spire.presentation.packages.sprfjb;
import com.spire.presentation.packages.sprgle;
import com.spire.presentation.packages.sprije;
import com.spire.presentation.packages.sprjra;
import com.spire.presentation.packages.sprlre;
import com.spire.presentation.packages.sprmaca;
import com.spire.presentation.packages.sprmra;
import com.spire.presentation.packages.sprooe;
import com.spire.presentation.packages.sprphe;
import com.spire.presentation.packages.sprpse;
import com.spire.presentation.packages.sprtua;
import com.spire.presentation.packages.sprtzd;
import com.spire.presentation.packages.spruib;
import com.spire.presentation.packages.spruzd;
import com.spire.presentation.packages.sprvce;
import com.spire.presentation.packages.sprvva;
import com.spire.presentation.packages.sprxik;
import java.io.IOException;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.SignatureException;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.Date;
import java.util.Iterator;
import javax.security.auth.x500.X500Principal;

/** @deprecated */
public class sprzqa {
   private sprtzd spr_u2020_;
   private sprvce spr_u2026_;
   private String spr_u203C_;
   private sprije spr_u201D_;
   private sprphe spr_u2031_ = new sprphe();

   public void spr_u2476__u201C_/* $VF was: spr⑶“ */(String s, boolean i, spra spra) {
      this.spr_u258B__u201C_/* $VF was: spr▋“ */(new sprtzd(s), (boolean)i, spra);
   }

   /** @deprecated */
   public X509Certificate spr_u246B__u201C_/* $VF was: spr⑫“ */(PrivateKey privatekey, String s, SecureRandom securerandom) throws NoSuchProviderException, SecurityException, SignatureException, InvalidKeyException {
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
            new StringBuilder().insert(0, sprmaca.spr_u2156__u201C_/* $VF was: spr⅖“ */("CDEYVHOSH\u0006\u0006")).append(generalsecurityexception).toString()
         );
      }
   }

   public void spr_u2154__u2019_/* $VF was: spr⅔’ */(BigInteger biginteger) {
      if (biginteger.compareTo(BigInteger.ZERO) <= 0) {
         throw new IllegalArgumentException(
            sprxik.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "O\u0018N\u0014]\u0011\u001c\u0013I\u0010^\u0018N]Q\bO\t\u001c\u001fY]]]L\u0012O\u0014H\u0014J\u0018\u001c\u0014R\tY\u001aY\u000f"
            )
         );
      }

      this.spr_u2031_.spr_u2158__u21AE_/* $VF was: spr⅘↮ */(new sprooe(biginteger));
   }

   public void spr_u00AE__u201D_/* $VF was: spr®” */(Date date) {
      this.spr_u2031_.spr_u2520__u21AE_/* $VF was: spr┠↮ */(new spruzd(date));
   }

   /** @deprecated */
   public X509Certificate spr_u25A6__u201C_/* $VF was: spr▦“ */(PrivateKey privatekey) throws SecurityException, SignatureException, InvalidKeyException {
      try {
         return this.spr_u246B__u201C_/* $VF was: spr⑫“ */(privatekey, "BC", null);
      } catch (NoSuchProviderException nosuchproviderexception) {
         throw new SecurityException(sprmaca.spr_u2156__u201C_/* $VF was: spr⅖“ */("~e\u001cVNIJOXCN\u0006RIH\u0006UHOR]JPCX\u0007"));
      }
   }

   /** @deprecated */
   public X509Certificate spr_u215C__u2019_/* $VF was: spr⅜’ */(PrivateKey privatekey, SecureRandom securerandom) throws SecurityException, SignatureException, InvalidKeyException {
      try {
         return this.spr_u246B__u201C_/* $VF was: spr⑫“ */(privatekey, "BC", securerandom);
      } catch (NoSuchProviderException nosuchproviderexception) {
         throw new SecurityException(sprxik.spr_u2156__u201C_/* $VF was: spr⅖“ */("~>\u001c\rN\u0012J\u0014X\u0018N]R\u0012H]U\u0013O\t]\u0011P\u0018X\\"));
      }
   }

   public void spr_u2585__u2019_/* $VF was: spr▅’ */(X500Principal x500principal) {
      try {
         this.spr_u2031_.spr_u2556__u21AE_/* $VF was: spr╖↮ */(new sprfjb(x500principal.getEncoded()));
      } catch (IOException ioexception) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprmaca.spr_u2156__u201C_/* $VF was: spr⅖“ */("E]H\u001bR\u001cVNI_COU\u001cVNOREUV]J\u0006\u0006"))
               .append(ioexception)
               .toString()
         );
      }
   }

   public void spr_u2154__u201C_/* $VF was: spr⅔“ */(sprtzd sprtzd, boolean i, byte[] abyte) {
      this.spr_u2026_.spr_u2154__u201C_/* $VF was: spr⅔“ */(new sprtzd(sprtzd.spr_u2539__u2018_/* $VF was: spr┹‘ */()), (boolean)i, abyte);
   }

   public X509Certificate spr_u25A9__u2019_/* $VF was: spr▩’ */(PrivateKey privatekey, String s) throws CertificateEncodingException, IllegalStateException, NoSuchProviderException, NoSuchAlgorithmException, SignatureException, InvalidKeyException {
      return this.spr_u2589__u2019_/* $VF was: spr▉’ */(privatekey, s, null);
   }

   public void spr_u201C__u201C_/* $VF was: spr““ */(PublicKey publickey) throws IllegalArgumentException {
      try {
         this.spr_u2031_.spr_u224C__u21C7_/* $VF was: spr≌⇇ */(sprdce.spr_u2531__u201C_/* $VF was: spr┱“ */(new sprgle(publickey.getEncoded()).spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */()));
      } catch (Exception exception) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprxik.spr_u2156__u201C_/* $VF was: spr⅖“ */("I\u0013]\u001fP\u0018\u001c\tS]L\u000fS\u001eY\u000eO]W\u0018E]\u0011]"))
               .append(exception.toString())
               .toString()
         );
      }
   }

   public Iterator spr_u215F__u201C_/* $VF was: spr⅟“ */() {
      return sprjra.spr_u253E__u201C_/* $VF was: spr┾“ */();
   }

   public void spr_u258A__u2019_/* $VF was: spr▊’ */(String s, boolean i, byte[] abyte) {
      this.spr_u2154__u201C_/* $VF was: spr⅔“ */(new sprtzd(s), (boolean)i, abyte);
   }

   public void spr_u2581__u2019_/* $VF was: spr▁’ */(sprtzd sprtzd, boolean i, X509Certificate x509certificate) throws CertificateParsingException {
      this.spr_u00B6__u201D_/* $VF was: spr¶” */(sprtzd.spr_u2539__u2018_/* $VF was: spr┹‘ */(), (boolean)i, x509certificate);
   }

   public void spr_u258B__u201C_/* $VF was: spr▋“ */(sprtzd sprtzd, boolean i, spra spra) {
      this.spr_u2026_.spr_u258B__u201C_/* $VF was: spr▋“ */(new sprtzd(sprtzd.spr_u2539__u2018_/* $VF was: spr┹‘ */()), (boolean)i, spra);
   }

   public void spr_u00B6__u201D_/* $VF was: spr¶” */(String s, boolean i, X509Certificate x509certificate) throws CertificateParsingException {
      byte[] abyte;
      if ((abyte = x509certificate.getExtensionValue(s)) == null) {
         throw new CertificateParsingException(
            new StringBuilder()
               .insert(0, sprmaca.spr_u2156__u201C_/* $VF was: spr⅖“ */("Y^HCRUUIR\u0006"))
               .append(s)
               .append(sprxik.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001c\u0013S\t\u001c\rN\u0018O\u0018R\t"))
               .toString()
         );
      }

      try {
         sprvva sprvva = sprtua.spr_u2243__u201C_/* $VF was: spr≃“ */(abyte);
         this.spr_u2476__u201C_/* $VF was: spr⑶“ */(s, (boolean)i, sprvva);
      } catch (IOException ioexception) {
         throw new CertificateParsingException(ioexception.toString());
      }
   }

   public X509Certificate spr_u254B__u201C_/* $VF was: spr╋“ */(PrivateKey privatekey) throws CertificateEncodingException, IllegalStateException, NoSuchAlgorithmException, SignatureException, InvalidKeyException {
      return this.spr_u2594__u201C_/* $VF was: spr▔“ */(privatekey, (SecureRandom)null);
   }

   public void spr_u2595__u201C_/* $VF was: spr▕“ */(boolean[] aboolean) {
      this.spr_u2031_.spr_u21C6__u21C7_/* $VF was: spr⇆⇇ */(this.spr_u2580__u2019_/* $VF was: spr▀’ */(aboolean));
   }

   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2031_ = new sprphe();
      this.spr_u2026_.spr_u2504_/* $VF was: spr┄ */();
   }

   /** @deprecated */
   public X509Certificate spr_u222D__u201C_/* $VF was: spr∭“ */(PrivateKey privatekey, String s) throws NoSuchProviderException, SecurityException, SignatureException, InvalidKeyException {
      return this.spr_u246B__u201C_/* $VF was: spr⑫“ */(privatekey, s, null);
   }

   public void spr_u224C__u201C_/* $VF was: spr≌“ */(X500Principal x500principal) {
      try {
         this.spr_u2031_.spr_u2579__u21AE_/* $VF was: spr╹↮ */(new sprfjb(x500principal.getEncoded()));
      } catch (IOException ioexception) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprmaca.spr_u2156__u201C_/* $VF was: spr⅖“ */("E]H\u001bR\u001cVNI_COU\u001cVNOREUV]J\u0006\u0006"))
               .append(ioexception)
               .toString()
         );
      }
   }

   public void spr_u25A6__u2019_/* $VF was: spr▦’ */(Date date) {
      this.spr_u2031_.spr_u2018__u21C7_/* $VF was: spr‘⇇ */(new spruzd(date));
   }

   public X509Certificate spr_u2589__u2019_/* $VF was: spr▉’ */(PrivateKey privatekey, String s, SecureRandom securerandom) throws CertificateEncodingException, IllegalStateException, NoSuchProviderException, NoSuchAlgorithmException, SignatureException, InvalidKeyException {
      sprbee sprbee = this.spr_u2513__u201C_/* $VF was: spr┓“ */();

      byte[] abyte;
      try {
         abyte = sprjra.spr_u2583__u2019_/* $VF was: spr▃’ */(this.spr_u2020_, this.spr_u203C_, s, privatekey, securerandom, sprbee);
      } catch (IOException ioexception) {
         throw new spresa(sprxik.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018D\u001eY\rH\u0014S\u0013\u001c\u0018R\u001eS\u0019U\u0013[]h?o]_\u0018N\t"), ioexception);
      }

      sprzqa sprzqa = this;

      try {
         return sprzqa.spr_u257B__u2019_/* $VF was: spr╻’ */(sprbee, abyte);
      } catch (CertificateParsingException certificateparsingexception) {
         throw new spresa(sprmaca.spr_u2156__u201C_/* $VF was: spr⅖“ */("Y^_CLRUIR\u0006LTSBIEUH[\u0006_CNRU@UE]RY\u0006SDVC_R"), certificateparsingexception);
      }
   }

   public void spr_u2554__u201C_/* $VF was: spr╔“ */(String s) {
      this.spr_u203C_ = s;

      try {
         this.spr_u2020_ = sprjra.spr_u2591__u201C_/* $VF was: spr░“ */(s);
      } catch (Exception exception) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(
                  0, sprxik.spr_u2156__u201C_/* $VF was: spr⅖“ */("i\u0013W\u0013S\nR]O\u0014[\u0013]\tI\u000fY]H\u0004L\u0018\u001c\u000fY\fI\u0018O\tY\u0019\u0006]")
               )
               .append(s)
               .toString()
         );
      }

      this.spr_u201D_ = sprjra.spr_u2447__u201C_/* $VF was: spr⑇“ */(this.spr_u2020_, s);
      this.spr_u2031_.spr_u25A1__u21AE_/* $VF was: spr□↮ */(this.spr_u201D_);
   }

   public void spr_u257D__u2019_/* $VF was: spr╽’ */(spruib spruib) {
      this.spr_u2031_.spr_u2579__u21AE_/* $VF was: spr╹↮ */(spruib);
   }

   public sprzqa() {
      this.spr_u2026_ = new sprvce();
   }

   public void spr_u2512__u201C_/* $VF was: spr┒“ */(boolean[] aboolean) {
      this.spr_u2031_.spr_u2513__u21AE_/* $VF was: spr┓↮ */(this.spr_u2580__u2019_/* $VF was: spr▀’ */(aboolean));
   }

   public X509Certificate spr_u2594__u201C_/* $VF was: spr▔“ */(PrivateKey privatekey, SecureRandom securerandom) throws CertificateEncodingException, IllegalStateException, NoSuchAlgorithmException, SignatureException, InvalidKeyException {
      sprbee sprbee = this.spr_u2513__u201C_/* $VF was: spr┓“ */();

      byte[] abyte;
      try {
         abyte = sprjra.spr_u2579__u201C_/* $VF was: spr╹“ */(this.spr_u2020_, this.spr_u203C_, privatekey, securerandom, sprbee);
      } catch (IOException ioexception) {
         throw new spresa(sprmaca.spr_u2156__u201C_/* $VF was: spr⅖“ */("CDEYVHOSH\u001cCRESBUH[\u0006hdo\u0006_CNR"), ioexception);
      }

      sprzqa sprzqa = this;

      try {
         return sprzqa.spr_u257B__u2019_/* $VF was: spr╻’ */(sprbee, abyte);
      } catch (CertificateParsingException certificateparsingexception) {
         throw new spresa(
            sprxik.spr_u2156__u201C_/* $VF was: spr⅖“ */("Y\u0005_\u0018L\tU\u0012R]L\u000fS\u0019I\u001eU\u0013[]_\u0018N\tU\u001bU\u001e]\tY]S\u001fV\u0018_\t"),
            certificateparsingexception
         );
      }
   }

   public void spr_u2121__u2019_/* $VF was: spr℡’ */(spruib spruib) {
      this.spr_u2031_.spr_u2556__u21AE_/* $VF was: spr╖↮ */(spruib);
   }

   private /* synthetic */ sprmra spr_u2580__u2019_(boolean[] arg0) {
        int n;
        byte[] byArray = new byte[(arg0.length + 7) / 8];
        int n2 = n = 0;
        while (n2 != arg0.length) {
            int n3 = n / 8;
            byArray[n3] = (byte)(byArray[n3] | (arg0[n] ? 1 << 7 - n % 8 : 0));
            n2 = ++n;
        }
        n = arg0.length % 8;
        if (n == 0) {
            return new sprmra(byArray);
        }
        return new sprmra(byArray, 8 - n);
    }

   private /* synthetic */ sprbee spr_u2513__u201C_() {
        if (!this.spr_u2026_.spr_u250A__u2013_()) {
            sprzqa sprzqa2 = this;
            sprzqa2.spr_u2031_.spr_u25A4__u21A0_(sprzqa2.spr_u2026_.spr_u2023_());
        }
        return this.spr_u2031_.spr_u257F__u21AE_();
    }

   private /* synthetic */ X509Certificate spr_u257B__u2019_(sprbee arg0, byte[] arg1) throws CertificateParsingException {
        sprlre sprlre2;
        sprlre sprlre3 = sprlre2 = new sprlre();
        sprlre3.spr_u2557__u222B_((spra)arg0);
        sprlre3.spr_u2557__u222B_((spra)this.spr_u201D_);
        sprlre sprlre4 = sprlre2;
        sprlre3.spr_u2557__u222B_((spra)new sprmra(arg1));
        return new sprbnb(sprcge.spr_u2531__u201C_((Object)new sprpse(sprlre2)));
    }
}
