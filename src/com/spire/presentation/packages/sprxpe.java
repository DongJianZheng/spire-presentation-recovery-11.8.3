package com.spire.presentation.packages;


import com.spire.presentation.packages.spranj;
import com.spire.presentation.packages.sprape;
import com.spire.presentation.packages.sprcen;
import com.spire.presentation.packages.sprco;
import com.spire.presentation.packages.sprcpe;
import com.spire.presentation.packages.sprddm;
import com.spire.presentation.packages.sprdki;
import com.spire.presentation.packages.sprdye;
import com.spire.presentation.packages.sprdzh;
import com.spire.presentation.packages.sprdzl;
import com.spire.presentation.packages.spriue;
import com.spire.presentation.packages.sprjii;
import com.spire.presentation.packages.sprktm;
import com.spire.presentation.packages.sprlem;
import com.spire.presentation.packages.sprokp;
import com.spire.presentation.packages.sprpfm;
import com.spire.presentation.packages.sprpgm;
import com.spire.presentation.packages.sprqas;
import com.spire.presentation.packages.sprrcm;
import com.spire.presentation.packages.sprrr;
import com.spire.presentation.packages.sprrvm;
import com.spire.presentation.packages.sprrzm;
import com.spire.presentation.packages.sprvhm;
import com.spire.presentation.packages.sprxgf;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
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
public class sprxpe {
   private final spranj spr_u201C_;
   private String spr_u2018_;
   private final sprrr spr_u2020_ = new sprdki();
   private sprddm spr_u2026_;
   private sprpfm spr_u203C_;
   private sprpgm spr_u201D_;
   private sprlem spr_u2031_;

   public void spr_u2595__u201C_/* $VF was: spr▕“ */(boolean[] aboolean) {
      this.spr_u201D_.spr_u258C__u2501_/* $VF was: spr▌━ */(this.spr_u2580__u2019_/* $VF was: spr▀’ */(aboolean));
   }

   public sprxpe() {
      this.spr_u201C_ = new spranj();
      this.spr_u201D_ = new sprpgm();
      this.spr_u203C_ = new sprpfm();
   }

   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u201D_ = new sprpgm();
      this.spr_u203C_.spr_u2504_/* $VF was: spr┄ */();
   }

   public void spr_u2554__u201C_/* $VF was: spr╔“ */(String s) {
      this.spr_u2018_ = s;

      try {
         this.spr_u2031_ = spriue.spr_u2591__u201C_/* $VF was: spr░“ */(s);
      } catch (Exception exception) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(
                  0, sprqas.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017\u0012)\u0012-\u000b,\\1\u0015%\u0012#\b7\u000e'\\6\u00052\u0019b\u000e'\r7\u00191\b'\u0018x\\")
               )
               .append(s)
               .toString()
         );
      }

      this.spr_u2026_ = spriue.spr_u2508__u222C_/* $VF was: spr┈∬ */(this.spr_u2031_, s);
      this.spr_u201D_.spr_u257E__u2500_/* $VF was: spr╾─ */(this.spr_u2026_);
   }

   public void spr_u00B6__u201D_/* $VF was: spr¶” */(String s, boolean i, X509Certificate x509certificate) throws CertificateParsingException {
      byte[] abyte;
      if ((abyte = x509certificate.getExtensionValue(s)) == null) {
         throw new CertificateParsingException(
            new StringBuilder()
               .insert(0, sprokp.spr_u2156__u201C_/* $VF was: spr⅖“ */("q%`8z.}2z}"))
               .append(s)
               .append(sprqas.spr_u2156__u201C_/* $VF was: spr⅖“ */("b\u0012-\bb\f0\u00191\u0019,\b"))
               .toString()
         );
      }

      try {
         sprxgf sprxgf = sprape.spr_u2243__u201C_/* $VF was: spr≃“ */(abyte);
         this.spr_u257E__u222C_/* $VF was: spr╾∬ */(s, (boolean)i, sprxgf);
      } catch (IOException ioexception) {
         throw new CertificateParsingException(ioexception.toString());
      }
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
         throw new SecurityException(new StringBuilder().insert(0, sprokp.spr_u2156__u201C_/* $VF was: spr⅖“ */("8l>q-`4{3.}")).append(generalsecurityexception).toString());
      }
   }

   public void spr_u21C6__u222C_/* $VF was: spr⇆∬ */(sprlem sprlem, boolean i, sprco sprco) {
      this.spr_u203C_.spr_u21C6__u222C_/* $VF was: spr⇆∬ */(new sprlem(sprlem.spr_u2539__u2018_/* $VF was: spr┹‘ */()), (boolean)i, sprco);
   }

   public void spr_u25A6__u2019_/* $VF was: spr▦’ */(Date date) {
      this.spr_u201D_.spr_u253A__u2500_/* $VF was: spr┺─ */(new sprrcm(date));
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 1 << 3 ^ 3;
      int l1 = (3 ^ 5) << 4 ^ 5;
      int i2 = 3 << 3 ^ 3 ^ 5;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public X509Certificate spr_u254B__u201C_/* $VF was: spr╋“ */(PrivateKey privatekey) throws CertificateEncodingException, IllegalStateException, NoSuchAlgorithmException, SignatureException, InvalidKeyException {
      return this.spr_u2594__u201C_/* $VF was: spr▔“ */(privatekey, (SecureRandom)null);
   }

   /** @deprecated */
   public X509Certificate spr_u25A6__u201C_/* $VF was: spr▦“ */(PrivateKey privatekey) throws SecurityException, SignatureException, InvalidKeyException {
      try {
         return this.spr_u246B__u201C_/* $VF was: spr⑫“ */(privatekey, "BC", null);
      } catch (NoSuchProviderException nosuchproviderexception) {
         throw new SecurityException(sprqas.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000?b\f0\u00134\u0015&\u00190\\,\u00136\\+\u00121\b#\u0010.\u0019&]"));
      }
   }

   /** @deprecated */
   public X509Certificate spr_u222D__u201C_/* $VF was: spr∭“ */(PrivateKey privatekey, String s) throws NoSuchProviderException, SecurityException, SignatureException, InvalidKeyException {
      return this.spr_u246B__u201C_/* $VF was: spr⑫“ */(privatekey, s, null);
   }

   public void spr_uFE3C__u222C_/* $VF was: spr︼∬ */(sprlem sprlem, boolean i, X509Certificate x509certificate) throws CertificateParsingException {
      this.spr_u00B6__u201D_/* $VF was: spr¶” */(sprlem.spr_u2539__u2018_/* $VF was: spr┹‘ */(), (boolean)i, x509certificate);
   }

   public void spr_u2154__u2019_/* $VF was: spr⅔’ */(BigInteger biginteger) {
      if (biginteger.compareTo(BigInteger.ZERO) <= 0) {
         throw new IllegalArgumentException(sprokp.spr_u2156__u201C_/* $VF was: spr⅖“ */("g8f4u143a0v8f}y(g)4?q}u}d2g4`4b844z)q:q/"));
      }

      this.spr_u201D_.spr_u2546__u2501_/* $VF was: spr╆━ */(new sprktm(biginteger));
   }

   public void spr_u2512__u201C_/* $VF was: spr┒“ */(boolean[] aboolean) {
      this.spr_u201D_.spr_u233B__u2501_/* $VF was: spr⌻━ */(this.spr_u2580__u2019_/* $VF was: spr▀’ */(aboolean));
   }

   public void spr_u00AE__u201D_/* $VF was: spr®” */(Date date) {
      this.spr_u201D_.spr_u222E__u2501_/* $VF was: spr∮━ */(new sprrcm(date));
   }

   public X509Certificate spr_u25A9__u2019_/* $VF was: spr▩’ */(PrivateKey privatekey, String s) throws CertificateEncodingException, IllegalStateException, NoSuchProviderException, NoSuchAlgorithmException, SignatureException, InvalidKeyException {
      return this.spr_u2589__u2019_/* $VF was: spr▉’ */(privatekey, s, null);
   }

   public void spr_u201C__u201C_/* $VF was: spr““ */(PublicKey publickey) throws IllegalArgumentException {
      try {
         this.spr_u201D_.spr_u2513__u2501_/* $VF was: spr┓━ */(sprvhm.spr_u2531__u201C_/* $VF was: spr┱“ */(new sprrzm(publickey.getEncoded()).spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */()));
      } catch (Exception exception) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprqas.spr_u2156__u201C_/* $VF was: spr⅖“ */("7\u0012#\u001e.\u0019b\b-\\2\u000e-\u001f'\u000f1\\)\u0019;\\o\\"))
               .append(exception.toString())
               .toString()
         );
      }
   }

   /** @deprecated */
   public X509Certificate spr_u215C__u2019_/* $VF was: spr⅜’ */(PrivateKey privatekey, SecureRandom securerandom) throws SecurityException, SignatureException, InvalidKeyException {
      try {
         return this.spr_u246B__u201C_/* $VF was: spr⑫“ */(privatekey, "BC", securerandom);
      } catch (NoSuchProviderException nosuchproviderexception) {
         throw new SecurityException(sprokp.spr_u2156__u201C_/* $VF was: spr⅖“ */("V\u001e4-f2b4p8f}z2`}}3g)u1x8p|"));
      }
   }

   public void spr_u257E__u222C_/* $VF was: spr╾∬ */(String s, boolean i, sprco sprco) {
      this.spr_u21C6__u222C_/* $VF was: spr⇆∬ */(new sprlem(s), (boolean)i, sprco);
   }

   public void spr_u224C__u201C_/* $VF was: spr≌“ */(X500Principal x500principal) {
      try {
         this.spr_u201D_.spr_u250E__u2500_/* $VF was: spr┎─ */(new sprdzh(x500principal.getEncoded()));
      } catch (IOException ioexception) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprqas.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f#\u0012e\bb\f0\u0013!\u00191\u000fb\f0\u0015,\u001f+\f#\u0010x\\"))
               .append(ioexception)
               .toString()
         );
      }
   }

   public X509Certificate spr_u2589__u2019_/* $VF was: spr▉’ */(PrivateKey privatekey, String s, SecureRandom securerandom) throws CertificateEncodingException, IllegalStateException, NoSuchProviderException, NoSuchAlgorithmException, SignatureException, InvalidKeyException {
      sprdzl sprdzl = this.spr_u2513__u201C_/* $VF was: spr┓“ */();

      byte[] abyte;
      try {
         abyte = spriue.spr_u250D__u222C_/* $VF was: spr┍∬ */(this.spr_u2031_, this.spr_u2018_, s, privatekey, securerandom, sprdzl);
      } catch (IOException ioexception) {
         throw new sprcpe(sprokp.spr_u2156__u201C_/* $VF was: spr⅖“ */("8l>q-`4{348z>{9}3s}@\u001fG}w8f)"), ioexception);
      }

      sprxpe sprxpe = this;

      try {
         return sprxpe.spr_u2339__u222D_/* $VF was: spr⌹∭ */(sprdzl, abyte);
      } catch (Exception exception) {
         throw new sprcpe(
            sprqas.spr_u2156__u201C_/* $VF was: spr⅖“ */("'\u0004!\u00192\b+\u0013,\\2\u000e-\u00187\u001f+\u0012%\\!\u00190\b+\u001a+\u001f#\b'\\-\u001e(\u0019!\b"),
            exception
         );
      }
   }

   public void spr_u2585__u2019_/* $VF was: spr▅’ */(X500Principal x500principal) {
      try {
         this.spr_u201D_.spr_u253E__u2501_/* $VF was: spr┾━ */(new sprdzh(x500principal.getEncoded()));
      } catch (IOException ioexception) {
         throw new IllegalArgumentException(
            new StringBuilder().insert(0, sprokp.spr_u2156__u201C_/* $VF was: spr⅖“ */(">u33)4-f2w8g.4-f4z>}-u1.}")).append(ioexception).toString()
         );
      }
   }

   public void spr_u2536__u222C_/* $VF was: spr┶∬ */(sprjii sprjii) {
      this.spr_u201D_.spr_u250E__u2500_/* $VF was: spr┎─ */(sprjii);
   }

   public void spr_u322F__u20E0__u222C_/* $VF was: spr㈯⃠∬ */(sprjii sprjii) {
      this.spr_u201D_.spr_u253E__u2501_/* $VF was: spr┾━ */(sprjii);
   }

   public Iterator spr_u215F__u201C_/* $VF was: spr⅟“ */() {
      return spriue.spr_u253E__u201C_/* $VF was: spr┾“ */();
   }

   public void spr_u258A__u2019_/* $VF was: spr▊’ */(String s, boolean i, byte[] abyte) {
      this.spr_u215E__u222C_/* $VF was: spr⅞∬ */(new sprlem(s), (boolean)i, abyte);
   }

   public X509Certificate spr_u2594__u201C_/* $VF was: spr▔“ */(PrivateKey privatekey, SecureRandom securerandom) throws CertificateEncodingException, IllegalStateException, NoSuchAlgorithmException, SignatureException, InvalidKeyException {
      sprdzl sprdzl = this.spr_u2513__u201C_/* $VF was: spr┓“ */();

      byte[] abyte;
      try {
         abyte = spriue.spr_u2553__u222C_/* $VF was: spr╓∬ */(this.spr_u2031_, this.spr_u2018_, privatekey, securerandom, sprdzl);
      } catch (IOException ioexception) {
         throw new sprcpe(
            sprqas.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019:\u001f'\f6\u0015-\u0012b\u0019,\u001f-\u0018+\u0012%\\\u0016>\u0011\\!\u00190\b"), ioexception
         );
      }

      sprxpe sprxpe = this;

      try {
         return sprxpe.spr_u2339__u222D_/* $VF was: spr⌹∭ */(sprdzl, abyte);
      } catch (Exception exception) {
         throw new sprcpe(sprokp.spr_u2156__u201C_/* $VF was: spr⅖“ */("q%w8d)}2z}d/{9a>}3s}w8f)};}>u)q}{?~8w)"), exception);
      }
   }

   public void spr_u215E__u222C_/* $VF was: spr⅞∬ */(sprlem sprlem, boolean i, byte[] abyte) {
      this.spr_u203C_.spr_u215E__u222C_/* $VF was: spr⅞∬ */(new sprlem(sprlem.spr_u2539__u2018_/* $VF was: spr┹‘ */()), (boolean)i, abyte);
   }

   private /* synthetic */ sprdye spr_u2580__u2019_(boolean[] arg0) {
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
            return new sprdye(byArray);
        }
        return new sprdye(byArray, 8 - n);
    }

   private /* synthetic */ sprdzl spr_u2513__u201C_() {
        if (!this.spr_u203C_.spr_u250A__u2013_()) {
            sprxpe sprxpe2 = this;
            sprxpe2.spr_u201D_.spr_u2541__u2501_(sprxpe2.spr_u203C_.spr_u2023_());
        }
        return this.spr_u201D_.spr_u257F__u21AE_();
    }

   private /* synthetic */ X509Certificate spr_u2339__u222D_(sprdzl arg0, byte[] arg1) throws Exception {
        sprrvm sprrvm2 = new sprrvm();
        sprxpe sprxpe2 = this;
        sprrvm2.spr_u2153__u2502_((sprco)arg0);
        sprrvm2.spr_u2153__u2502_((sprco)sprxpe2.spr_u2026_);
        sprrvm sprrvm3 = sprrvm2;
        sprrvm2.spr_u2153__u2502_((sprco)new sprdye(arg1));
        return (X509Certificate)sprxpe2.spr_u201C_.engineGenerateCertificate((InputStream)new ByteArrayInputStream(new sprcen(sprrvm2).spr_u2339__u201C_("DER")));
    }
}
