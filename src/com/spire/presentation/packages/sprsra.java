package com.spire.presentation.packages;


import com.spire.presentation.packages.spra;
import com.spire.presentation.packages.sprbee;
import com.spire.presentation.packages.sprbnb;
import com.spire.presentation.packages.sprbne;
import com.spire.presentation.packages.sprcge;
import com.spire.presentation.packages.sprcnx;
import com.spire.presentation.packages.sprdce;
import com.spire.presentation.packages.spresa;
import com.spire.presentation.packages.sprfjb;
import com.spire.presentation.packages.sprfke;
import com.spire.presentation.packages.sprfyha;
import com.spire.presentation.packages.sprgle;
import com.spire.presentation.packages.sprije;
import com.spire.presentation.packages.sprjra;
import com.spire.presentation.packages.sprlre;
import com.spire.presentation.packages.sprmra;
import com.spire.presentation.packages.sprooe;
import com.spire.presentation.packages.sprpse;
import com.spire.presentation.packages.sprtzd;
import com.spire.presentation.packages.spruib;
import com.spire.presentation.packages.spruzd;
import java.io.InputStream;
import java.security.cert.CertificateParsingException;
import java.io.ByteArrayInputStream;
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
import java.security.cert.X509Certificate;
import java.util.Date;
import java.util.Iterator;
import javax.security.auth.x500.X500Principal;

/** @deprecated */
public class sprsra {
   private String spr_u2026_;
   private sprtzd spr_u203C_;
   private sprfke spr_u201D_ = new sprfke();
   private sprije spr_u2031_;

   public X509Certificate spr_u254B__u201C_/* $VF was: spr╋“ */(PrivateKey privatekey) throws CertificateEncodingException, IllegalStateException, NoSuchAlgorithmException, SignatureException, InvalidKeyException {
      return this.spr_u2594__u201C_/* $VF was: spr▔“ */(privatekey, (SecureRandom)null);
   }

   public Iterator spr_u215F__u201C_/* $VF was: spr⅟“ */() {
      return sprjra.spr_u253E__u201C_/* $VF was: spr┾“ */();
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
         throw new SecurityException(new StringBuilder().insert(0, sprcnx.spr_u2156__u201C_/* $VF was: spr⅖“ */(" 4&)58,#+ve")).append(generalsecurityexception).toString());
      }
   }

   /** @deprecated */
   public X509Certificate spr_u25A6__u201C_/* $VF was: spr▦“ */(PrivateKey privatekey) throws SecurityException, SignatureException, InvalidKeyException {
      try {
         return this.spr_u246B__u201C_/* $VF was: spr⑫“ */(privatekey, "BC", null);
      } catch (NoSuchProviderException nosuchproviderexception) {
         throw new SecurityException(sprfyha.spr_u2156__u201C_/* $VF was: spr⅖“ */(")KKx\u0019g\u001da\u000fm\u0019(\u0005g\u001f(\u0002f\u0018|\nd\u0007m\u000f)"));
      }
   }

   public void spr_u2585__u2019_/* $VF was: spr▅’ */(X500Principal x500principal) {
      try {
         this.spr_u201D_.spr_u2556__u21AE_/* $VF was: spr╖↮ */(new sprfjb(x500principal.getEncoded()));
      } catch (IOException ioexception) {
         throw new IllegalArgumentException(
            new StringBuilder().insert(0, sprcnx.spr_u2156__u201C_/* $VF was: spr⅖“ */("&-+k1l5>*/ ?6l5>,\"&%5-)ve")).append(ioexception).toString()
         );
      }
   }

   public void spr_u224C__u201C_/* $VF was: spr≌“ */(X500Principal x500principal) {
      try {
         this.spr_u201D_.spr_u2579__u21AE_/* $VF was: spr╹↮ */(new sprfjb(x500principal.getEncoded()));
      } catch (IOException ioexception) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprfyha.spr_u2156__u201C_/* $VF was: spr⅖“ */("k\nfL|Kx\u0019g\bm\u0018{Kx\u0019a\u0005k\u0002x\ndQ("))
               .append(ioexception)
               .toString()
         );
      }
   }

   public void spr_u257D__u2019_/* $VF was: spr╽’ */(spruib spruib) {
      this.spr_u201D_.spr_u2579__u21AE_/* $VF was: spr╹↮ */(spruib);
   }

   public void spr_u201C__u201C_/* $VF was: spr““ */(PublicKey publickey) {
      try {
         this.spr_u201D_.spr_u224C__u21C7_/* $VF was: spr≌⇇ */(new sprdce((sprbne)new sprgle(new ByteArrayInputStream(publickey.getEncoded())).spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */()));
      } catch (Exception exception) {
         throw new IllegalArgumentException(
            new StringBuilder().insert(0, sprcnx.spr_u2156__u201C_/* $VF was: spr⅖“ */("9+-'  l1#e<7#&)6?e' 5eae")).append(exception.toString()).toString()
         );
      }
   }

   /** @deprecated */
   public X509Certificate spr_u215C__u2019_/* $VF was: spr⅜’ */(PrivateKey privatekey, SecureRandom securerandom) throws SecurityException, SignatureException, InvalidKeyException {
      try {
         return this.spr_u246B__u201C_/* $VF was: spr⑫“ */(privatekey, "BC", securerandom);
      } catch (NoSuchProviderException nosuchproviderexception) {
         throw new SecurityException(sprfyha.spr_u2156__u201C_/* $VF was: spr⅖“ */(")KKx\u0019g\u001da\u000fm\u0019(\u0005g\u001f(\u0002f\u0018|\nd\u0007m\u000f)"));
      }
   }

   public X509Certificate spr_u2589__u2019_/* $VF was: spr▉’ */(PrivateKey privatekey, String s, SecureRandom securerandom) throws CertificateEncodingException, IllegalStateException, NoSuchProviderException, NoSuchAlgorithmException, SignatureException, InvalidKeyException {
      sprbee sprbee = this.spr_u201D_.spr_u257F__u21AE_/* $VF was: spr╿↮ */();

      byte[] abyte;
      try {
         abyte = sprjra.spr_u2583__u2019_/* $VF was: spr▃’ */(this.spr_u203C_, this.spr_u2026_, s, privatekey, securerandom, sprbee);
      } catch (IOException ioexception) {
         throw new spresa(sprcnx.spr_u2156__u201C_/* $VF was: spr⅖“ */(" 4&)58,#+l \"&#!%++e\u0018\u0007\u001fe/ >1"), ioexception);
      }

      return this.spr_u257B__u2019_/* $VF was: spr╻’ */(sprbee, abyte);
   }

   public void spr_u2154__u2019_/* $VF was: spr⅔’ */(BigInteger biginteger) {
      if (biginteger.compareTo(BigInteger.ZERO) <= 0) {
         throw new IllegalArgumentException(
            sprfyha.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0018m\u0019a\ndKf\u001ee\tm\u0019(\u0006}\u0018|Kj\u000e(\n(\u001bg\u0018a\u001fa\u001dmKa\u0005|\u000eo\u000ez"
            )
         );
      }

      this.spr_u201D_.spr_u2158__u21AE_/* $VF was: spr⅘↮ */(new sprooe(biginteger));
   }

   public void spr_u2121__u2019_/* $VF was: spr℡’ */(spruib spruib) {
      this.spr_u201D_.spr_u2556__u21AE_/* $VF was: spr╖↮ */(spruib);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (2 ^ 5) << 3;
      int k1 = (3 ^ 5) << 4 ^ 2 << 2 ^ 3;
      int l1 = (3 ^ 5) << 4 ^ 1;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u201D_ = new sprfke();
   }

   /** @deprecated */
   public X509Certificate spr_u222D__u201C_/* $VF was: spr∭“ */(PrivateKey privatekey, String s) throws NoSuchProviderException, SecurityException, SignatureException, InvalidKeyException {
      return this.spr_u246B__u201C_/* $VF was: spr⑫“ */(privatekey, s, null);
   }

   public void spr_u2554__u201C_/* $VF was: spr╔“ */(String s) {
      this.spr_u2026_ = s;

      try {
         this.spr_u203C_ = sprjra.spr_u2591__u201C_/* $VF was: spr░“ */(s);
      } catch (Exception exception) {
         throw new IllegalArgumentException(sprcnx.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019+'+#2\"e?,++-197)e8<< l7)49 ?1)!"));
      }

      this.spr_u2031_ = sprjra.spr_u2447__u201C_/* $VF was: spr⑇“ */(this.spr_u203C_, s);
      this.spr_u201D_.spr_u25A1__u21AE_/* $VF was: spr□↮ */(this.spr_u2031_);
   }

   public void spr_u00AE__u201D_/* $VF was: spr®” */(Date date) {
      this.spr_u201D_.spr_u2520__u21AE_/* $VF was: spr┠↮ */(new spruzd(date));
   }

   public X509Certificate spr_u2594__u201C_/* $VF was: spr▔“ */(PrivateKey privatekey, SecureRandom securerandom) throws CertificateEncodingException, IllegalStateException, NoSuchAlgorithmException, SignatureException, InvalidKeyException {
      sprbee sprbee = this.spr_u201D_.spr_u257F__u21AE_/* $VF was: spr╿↮ */();

      byte[] abyte;
      try {
         abyte = sprjra.spr_u2579__u201C_/* $VF was: spr╹“ */(this.spr_u203C_, this.spr_u2026_, privatekey, securerandom, sprbee);
      } catch (IOException ioexception) {
         throw new spresa(sprfyha.spr_u2156__u201C_/* $VF was: spr⅖“ */("m\u0013k\u000ex\u001fa\u0004fKm\u0005k\u0004l\u0002f\f(?J8(\bm\u0019|"), ioexception);
      }

      return this.spr_u257B__u2019_/* $VF was: spr╻’ */(sprbee, abyte);
   }

   public X509Certificate spr_u25A9__u2019_/* $VF was: spr▩’ */(PrivateKey privatekey, String s) throws CertificateEncodingException, IllegalStateException, NoSuchProviderException, NoSuchAlgorithmException, SignatureException, InvalidKeyException {
      return this.spr_u2589__u2019_/* $VF was: spr▉’ */(privatekey, s, null);
   }

   public void spr_u25A6__u2019_/* $VF was: spr▦’ */(Date date) {
      this.spr_u201D_.spr_u2018__u21C7_/* $VF was: spr‘⇇ */(new spruzd(date));
   }

   private /* synthetic */ X509Certificate spr_u257B__u2019_(sprbee arg0, byte[] arg1) throws CertificateEncodingException {
        sprlre sprlre2;
        sprlre sprlre3 = sprlre2 = new sprlre();
        sprlre3.spr_u2557__u222B_((spra)arg0);
        sprlre3.spr_u2557__u222B_((spra)this.spr_u2031_);
        sprlre sprlre4 = sprlre2;
        sprlre3.spr_u2557__u222B_((spra)new sprmra(arg1));
        try {
            return new sprbnb(sprcge.spr_u2531__u201C_((Object)((Object)new sprpse(sprlre2))));
        }
        catch (CertificateParsingException certificateParsingException) {
            throw new spresa(sprcnx.spr_u2156__u201C_((String)")=/ <1%*\"e<7#!9&%++e/ >1%#%&-1)e#'& /1"), (Throwable)certificateParsingException);
        }
    }
}
