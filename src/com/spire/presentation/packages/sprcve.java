package com.spire.presentation.packages;


import com.spire.presentation.packages.spranj;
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
import com.spire.presentation.packages.sprnuc;
import com.spire.presentation.packages.sprodm;
import com.spire.presentation.packages.sprrbaa;
import com.spire.presentation.packages.sprrcm;
import com.spire.presentation.packages.sprrr;
import com.spire.presentation.packages.sprrvm;
import com.spire.presentation.packages.sprvhm;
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
import java.security.cert.X509Certificate;
import java.util.Date;
import java.util.Iterator;
import javax.security.auth.x500.X500Principal;

/** @deprecated */
public class sprcve {
   private sprodm spr_u2018_;
   private sprlem spr_u2020_;
   private final sprrr spr_u2026_ = new sprdki();
   private final spranj spr_u203C_ = new spranj();
   private sprddm spr_u201D_;
   private String spr_u2031_;

   /** @deprecated */
   public X509Certificate spr_u215C__u2019_/* $VF was: spr⅜’ */(PrivateKey privatekey, SecureRandom securerandom) throws SecurityException, SignatureException, InvalidKeyException {
      try {
         return this.spr_u246B__u201C_/* $VF was: spr⑫“ */(privatekey, "BC", securerandom);
      } catch (NoSuchProviderException nosuchproviderexception) {
         throw new SecurityException(sprrbaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017wuD'[#]1Q'\u0014;[!\u0014<Z&@4X9Q1\u0015"));
      }
   }

   /** @deprecated */
   public X509Certificate spr_u222D__u201C_/* $VF was: spr∭“ */(PrivateKey privatekey, String s) throws NoSuchProviderException, SecurityException, SignatureException, InvalidKeyException {
      return this.spr_u246B__u201C_/* $VF was: spr⑫“ */(privatekey, s, null);
   }

   public X509Certificate spr_u2594__u201C_/* $VF was: spr▔“ */(PrivateKey privatekey, SecureRandom securerandom) throws CertificateEncodingException, IllegalStateException, NoSuchAlgorithmException, SignatureException, InvalidKeyException {
      sprdzl sprdzl = this.spr_u2018_.spr_u257F__u21AE_/* $VF was: spr╿↮ */();

      byte[] abyte;
      try {
         abyte = spriue.spr_u2553__u222C_/* $VF was: spr╓∬ */(this.spr_u2020_, this.spr_u2031_, privatekey, securerandom, sprdzl);
      } catch (IOException ioexception) {
         throw new sprcpe(sprnuc.spr_u2156__u201C_/* $VF was: spr⅖“ */("QnWsDb]yZ6QxWyP\u007fZq\u0014BvE\u0014uQd@"), ioexception);
      }

      return this.spr_u2339__u222D_/* $VF was: spr⌹∭ */(sprdzl, abyte);
   }

   public void spr_u2554__u201C_/* $VF was: spr╔“ */(String s) {
      this.spr_u2031_ = s;

      try {
         this.spr_u2020_ = spriue.spr_u2591__u201C_/* $VF was: spr░“ */(s);
      } catch (Exception exception) {
         throw new IllegalArgumentException(sprrbaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000Z>Z:C;\u0014&]2Z4@ F0\u0014!M%QuF0E Q&@0P"));
      }

      this.spr_u201D_ = spriue.spr_u2508__u222C_/* $VF was: spr┈∬ */(this.spr_u2020_, s);
      this.spr_u2018_.spr_u257E__u2500_/* $VF was: spr╾─ */(this.spr_u201D_);
   }

   public void spr_u2585__u2019_/* $VF was: spr▅’ */(X500Principal x500principal) {
      try {
         this.spr_u2018_.spr_u253E__u2501_/* $VF was: spr┾━ */(new sprdzh(x500principal.getEncoded()));
      } catch (IOException ioexception) {
         throw new IllegalArgumentException(
            new StringBuilder().insert(0, sprnuc.spr_u2156__u201C_/* $VF was: spr⅖“ */("WwZ1@6Dd[uQeG6Dd]xW\u007fDwX,\u0014")).append(ioexception).toString()
         );
      }
   }

   public void spr_u322F__u20E0__u222C_/* $VF was: spr㈯⃠∬ */(sprjii sprjii) {
      this.spr_u2018_.spr_u253E__u2501_/* $VF was: spr┾━ */(sprjii);
   }

   public X509Certificate spr_u25A9__u2019_/* $VF was: spr▩’ */(PrivateKey privatekey, String s) throws CertificateEncodingException, IllegalStateException, NoSuchProviderException, NoSuchAlgorithmException, SignatureException, InvalidKeyException {
      return this.spr_u2589__u2019_/* $VF was: spr▉’ */(privatekey, s, null);
   }

   public sprcve() {
      this.spr_u2018_ = new sprodm();
   }

   public void spr_u224C__u201C_/* $VF was: spr≌“ */(X500Principal x500principal) {
      try {
         this.spr_u2018_.spr_u250E__u2500_/* $VF was: spr┎─ */(new sprdzh(x500principal.getEncoded()));
      } catch (IOException ioexception) {
         throw new IllegalArgumentException(
            new StringBuilder().insert(0, sprrbaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("W4Zr@uD'[6Q&GuD'];W<D4Xo\u0014")).append(ioexception).toString()
         );
      }
   }

   public void spr_u00AE__u201D_/* $VF was: spr®” */(Date date) {
      this.spr_u2018_.spr_u222E__u2501_/* $VF was: spr∮━ */(new sprrcm(date));
   }

   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2018_ = new sprodm();
   }

   /** @deprecated */
   public X509Certificate spr_u25A6__u201C_/* $VF was: spr▦“ */(PrivateKey privatekey) throws SecurityException, SignatureException, InvalidKeyException {
      try {
         return this.spr_u246B__u201C_/* $VF was: spr⑫“ */(privatekey, "BC", null);
      } catch (NoSuchProviderException nosuchproviderexception) {
         throw new SecurityException(sprnuc.spr_u2156__u201C_/* $VF was: spr⅖“ */("Tw6Dd[`]rQd\u0014x[b\u0014\u007fZe@wXzQr\u0015"));
      }
   }

   public void spr_u201C__u201C_/* $VF was: spr““ */(PublicKey publickey) {
      try {
         this.spr_u2018_.spr_u2513__u2501_/* $VF was: spr┓━ */(sprvhm.spr_u2531__u201C_/* $VF was: spr┱“ */(publickey.getEncoded()));
      } catch (Exception exception) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprrbaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(" Z4V9Qu@:\u0014%F:W0G&\u0014>Q,\u0014x\u0014"))
               .append(exception.toString())
               .toString()
         );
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
         throw new SecurityException(
            new StringBuilder().insert(0, sprnuc.spr_u2156__u201C_/* $VF was: spr⅖“ */("QnWsDb]yZ,\u0014")).append(generalsecurityexception).toString()
         );
      }
   }

   public void spr_u2536__u222C_/* $VF was: spr┶∬ */(sprjii sprjii) {
      this.spr_u2018_.spr_u250E__u2500_/* $VF was: spr┎─ */(sprjii);
   }

   public void spr_u25A6__u2019_/* $VF was: spr▦’ */(Date date) {
      this.spr_u2018_.spr_u253A__u2500_/* $VF was: spr┺─ */(new sprrcm(date));
   }

   public X509Certificate spr_u254B__u201C_/* $VF was: spr╋“ */(PrivateKey privatekey) throws CertificateEncodingException, IllegalStateException, NoSuchAlgorithmException, SignatureException, InvalidKeyException {
      return this.spr_u2594__u201C_/* $VF was: spr▔“ */(privatekey, (SecureRandom)null);
   }

   public Iterator spr_u215F__u201C_/* $VF was: spr⅟“ */() {
      return spriue.spr_u253E__u201C_/* $VF was: spr┾“ */();
   }

   public void spr_u2154__u2019_/* $VF was: spr⅔’ */(BigInteger biginteger) {
      if (biginteger.compareTo(BigInteger.ZERO) <= 0) {
         throw new IllegalArgumentException(sprrbaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("&Q']4XuZ Y7Q'\u00148A&@uV0\u00144\u0014%[&]!]#Qu];@0S0F"));
      }

      this.spr_u2018_.spr_u2546__u2501_/* $VF was: spr╆━ */(new sprktm(biginteger));
   }

   public X509Certificate spr_u2589__u2019_/* $VF was: spr▉’ */(PrivateKey privatekey, String s, SecureRandom securerandom) throws CertificateEncodingException, IllegalStateException, NoSuchProviderException, NoSuchAlgorithmException, SignatureException, InvalidKeyException {
      sprdzl sprdzl = this.spr_u2018_.spr_u257F__u21AE_/* $VF was: spr╿↮ */();

      byte[] abyte;
      try {
         abyte = spriue.spr_u250D__u222C_/* $VF was: spr┍∬ */(this.spr_u2020_, this.spr_u2031_, s, privatekey, securerandom, sprdzl);
      } catch (IOException ioexception) {
         throw new sprcpe(sprrbaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("Q-W0D!]:ZuQ;W:P<Z2\u0014\u0001v\u0006\u00146Q'@"), ioexception);
      }

      return this.spr_u2339__u222D_/* $VF was: spr⌹∭ */(sprdzl, abyte);
   }

   private /* synthetic */ X509Certificate spr_u2339__u222D_(sprdzl arg0, byte[] arg1) throws CertificateEncodingException {
        sprrvm sprrvm2;
        sprrvm sprrvm3 = sprrvm2 = new sprrvm();
        sprrvm3.spr_u2153__u2502_((sprco)arg0);
        sprrvm3.spr_u2153__u2502_((sprco)this.spr_u201D_);
        sprrvm sprrvm4 = sprrvm2;
        sprrvm3.spr_u2153__u2502_((sprco)new sprdye(arg1));
        try {
            return (X509Certificate)this.spr_u203C_.engineGenerateCertificate((InputStream)new ByteArrayInputStream(new sprcen(sprrvm2).spr_u2339__u201C_("DER")));
        }
        catch (Exception exception) {
            throw new sprcpe(sprnuc.spr_u2156__u201C_((String)"sLuQf@\u007f[x\u0014fFyPcW\u007fZq\u0014uQd@\u007fR\u007fWw@s\u0014yV|Qu@"), (Throwable)exception);
        }
    }
}
