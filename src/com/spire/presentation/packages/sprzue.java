package com.spire.presentation.packages;


import com.spire.presentation.packages.sprald;
import com.spire.presentation.packages.sprcen;
import com.spire.presentation.packages.sprchk;
import com.spire.presentation.packages.sprco;
import com.spire.presentation.packages.sprddm;
import com.spire.presentation.packages.sprdki;
import com.spire.presentation.packages.sprdye;
import com.spire.presentation.packages.sprdzh;
import com.spire.presentation.packages.sprffm;
import com.spire.presentation.packages.sprhgm;
import com.spire.presentation.packages.sprhyh;
import com.spire.presentation.packages.spriue;
import com.spire.presentation.packages.sprjfn;
import com.spire.presentation.packages.sprjii;
import com.spire.presentation.packages.sprktm;
import com.spire.presentation.packages.sprlem;
import com.spire.presentation.packages.sprmbm;
import com.spire.presentation.packages.sprmgm;
import com.spire.presentation.packages.sprpfm;
import com.spire.presentation.packages.sprrcm;
import com.spire.presentation.packages.sprrr;
import com.spire.presentation.packages.sprrvm;
import com.spire.presentation.packages.sprrzm;
import com.spire.presentation.packages.sprszm;
import com.spire.presentation.packages.sprtfm;
import com.spire.presentation.packages.sprure;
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
public class sprzue {
   private sprlem spr_u2018_;
   private sprpfm spr_u2020_;
   private final sprrr spr_u2026_ = new sprdki();
   private sprmgm spr_u203C_ = new sprmgm();
   private sprddm spr_u201D_;
   private String spr_u2031_;

   public void spr_u257E__u222C_/* $VF was: spr╾∬ */(String s, boolean i, sprco sprco) {
      this.spr_u21C6__u222C_/* $VF was: spr⇆∬ */(new sprlem(s), (boolean)i, sprco);
   }

   public void spr_u2153__u2019_/* $VF was: spr⅓’ */(BigInteger biginteger, Date date, int i) {
      this.spr_u203C_.spr_u2553__u2500_/* $VF was: spr╓─ */(new sprktm(biginteger), new sprrcm(date), i);
   }

   public void spr_u258F__u2019_/* $VF was: spr▏’ */(Date date) {
      this.spr_u203C_.spr_u201D__u2476_/* $VF was: spr”⑶ */(new sprrcm(date));
   }

   /** @deprecated */
   public X509CRL spr_u2155__u2019_/* $VF was: spr⅕’ */(PrivateKey privatekey, SecureRandom securerandom) throws SecurityException, SignatureException, InvalidKeyException {
      try {
         return this.spr_u2326__u201C_/* $VF was: spr⌦“ */(privatekey, "BC", securerandom);
      } catch (NoSuchProviderException nosuchproviderexception) {
         throw new SecurityException(sprald.spr_u2156__u201C_/* $VF was: spr⅖“ */("m\u0004\u000f7](Y.K\"]gA([gF)\\3N+C\"Kf"));
      }
   }

   public X509CRL spr_u2594__u201C_/* $VF was: spr▔“ */(PrivateKey privatekey, SecureRandom securerandom) throws CRLException, IllegalStateException, NoSuchAlgorithmException, SignatureException, InvalidKeyException {
      sprtfm sprtfm = this.spr_u25A0__u201C_/* $VF was: spr■“ */();

      byte[] abyte;
      try {
         abyte = spriue.spr_u2553__u222C_/* $VF was: spr╓∬ */(this.spr_u2018_, this.spr_u2031_, privatekey, securerandom, sprtfm);
      } catch (IOException ioexception) {
         throw new sprure(sprchk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005}\br\thF{\u0003r\u0003n\u0007h\u0003<%N*<\u0003r\u0005s\u0002u\b{"), ioexception);
      }

      return this.spr_u2529__u222C_/* $VF was: spr┩∬ */(sprtfm, abyte);
   }

   public sprzue() {
      this.spr_u2020_ = new sprpfm();
   }

   public void spr_u2513__u222D_/* $VF was: spr┓∭ */(BigInteger biginteger, Date date, sprmbm sprmbm) {
      this.spr_u203C_.spr_u254B__u2501_/* $VF was: spr╋━ */(new sprktm(biginteger), new sprrcm(date), sprhgm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprmbm));
   }

   public void spr_u258A__u2019_/* $VF was: spr▊’ */(String s, boolean i, byte[] abyte) {
      this.spr_u215E__u222C_/* $VF was: spr⅞∬ */(new sprlem(s), (boolean)i, abyte);
   }

   /** @deprecated */
   public X509CRL spr_u2593__u2019_/* $VF was: spr▓’ */(PrivateKey privatekey, String s) throws NoSuchProviderException, SecurityException, SignatureException, InvalidKeyException {
      return this.spr_u2326__u201C_/* $VF was: spr⌦“ */(privatekey, s, null);
   }

   public void spr_u2536__u222C_/* $VF was: spr┶∬ */(sprjii sprjii) {
      this.spr_u203C_.spr_u250E__u2500_/* $VF was: spr┎─ */(sprjii);
   }

   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u203C_ = new sprmgm();
      this.spr_u2020_.spr_u2504_/* $VF was: spr┄ */();
   }

   public void spr_u21C6__u222C_/* $VF was: spr⇆∬ */(sprlem sprlem, boolean i, sprco sprco) {
      this.spr_u2020_.spr_u21C6__u222C_/* $VF was: spr⇆∬ */(new sprlem(sprlem.spr_u2539__u2018_/* $VF was: spr┹‘ */()), (boolean)i, sprco);
   }

   public X509CRL spr_u254B__u201C_/* $VF was: spr╋“ */(PrivateKey privatekey) throws CRLException, IllegalStateException, NoSuchAlgorithmException, SignatureException, InvalidKeyException {
      return this.spr_u2594__u201C_/* $VF was: spr▔“ */(privatekey, (SecureRandom)null);
   }

   public void spr_u258E__u2019_/* $VF was: spr▎’ */(X509CRL x509crl) throws CRLException {
      Set set;
      if ((set = x509crl.getRevokedCertificates()) != null) {
         for (Object __recoveredObject127 : set) { X509CRLEntry x509crlentry = (X509CRLEntry)__recoveredObject127;
            sprrzm sprrzm = new sprrzm(x509crlentry.getEncoded());

            try {
               this.spr_u203C_.spr_u252E__u2500_/* $VF was: spr┮─ */(sprszm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprrzm.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */()));
            } catch (IOException ioexception) {
               throw new CRLException(
                  new StringBuilder()
                     .insert(0, sprald.spr_u2156__u201C_/* $VF was: spr⅖“ */("J?L\"_3F(Ag_5@$J4\\.A \u000f\"A$@#F)Hg@!\u000f\u0004}\u000b\u0015g"))
                     .append(ioexception.toString())
                     .toString()
               );
            }
         }
      }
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
            new StringBuilder().insert(0, sprchk.spr_u2156__u201C_/* $VF was: spr⅖“ */("y\u001e\u007f\u0003l\u0012u\tr\\<")).append(generalsecurityexception).toString()
         );
      }
   }

   public void spr_u2542__u201C_/* $VF was: spr╂“ */(Date date) {
      this.spr_u203C_.spr_u250D__u2501_/* $VF was: spr┍━ */(new sprrcm(date));
   }

   public X509CRL spr_u25A9__u2019_/* $VF was: spr▩’ */(PrivateKey privatekey, String s) throws CRLException, IllegalStateException, NoSuchProviderException, NoSuchAlgorithmException, SignatureException, InvalidKeyException {
      return this.spr_u2589__u2019_/* $VF was: spr▉’ */(privatekey, s, null);
   }

   public void spr_u2554__u201C_/* $VF was: spr╔“ */(String s) {
      this.spr_u2031_ = s;

      try {
         this.spr_u2018_ = spriue.spr_u2591__u201C_/* $VF was: spr░“ */(s);
      } catch (Exception exception) {
         throw new IllegalArgumentException(sprald.spr_u2156__u201C_/* $VF was: spr⅖“ */("z)D)@0Ag\\.H)N3Z5Jg[>_\"\u000f5J6Z\"\\3J#"));
      }

      this.spr_u201D_ = spriue.spr_u2508__u222C_/* $VF was: spr┈∬ */(this.spr_u2018_, s);
      this.spr_u203C_.spr_u257E__u2500_/* $VF was: spr╾─ */(this.spr_u201D_);
   }

   /** @deprecated */
   public X509CRL spr_u215B__u2019_/* $VF was: spr⅛’ */(PrivateKey privatekey) throws SecurityException, SignatureException, InvalidKeyException {
      try {
         return this.spr_u2326__u201C_/* $VF was: spr⌦“ */(privatekey, "BC", null);
      } catch (NoSuchProviderException nosuchproviderexception) {
         throw new SecurityException(sprchk.spr_u2156__u201C_/* $VF was: spr⅖“ */("$_Fl\u0014s\u0010u\u0002y\u0014<\bs\u0012<\u000fr\u0015h\u0007p\ny\u0002="));
      }
   }

   public void spr_u25A7__u201C_/* $VF was: spr▧“ */(BigInteger biginteger, Date date, int i, Date date1) {
      this.spr_u203C_.spr_u322C__u20DD__u2500_/* $VF was: spr㈬⃝─ */(new sprktm(biginteger), new sprrcm(date), i, new sprjfn(date1));
   }

   public void spr_u224C__u201C_/* $VF was: spr≌“ */(X500Principal x500principal) {
      try {
         this.spr_u203C_.spr_u250E__u2500_/* $VF was: spr┎─ */(new sprdzh(x500principal.getEncoded()));
      } catch (IOException ioexception) {
         throw new IllegalArgumentException(
            new StringBuilder().insert(0, sprald.spr_u2156__u201C_/* $VF was: spr⅖“ */("$N)\b3\u000f7](L\"\\4\u000f7].A$F7N+\u0015g")).append(ioexception).toString()
         );
      }
   }

   public void spr_u215E__u222C_/* $VF was: spr⅞∬ */(sprlem sprlem, boolean i, byte[] abyte) {
      this.spr_u2020_.spr_u215E__u222C_/* $VF was: spr⅞∬ */(new sprlem(sprlem.spr_u2539__u2018_/* $VF was: spr┹‘ */()), (boolean)i, abyte);
   }

   public Iterator spr_u215F__u201C_/* $VF was: spr⅟“ */() {
      return spriue.spr_u253E__u201C_/* $VF was: spr┾“ */();
   }

   public X509CRL spr_u2589__u2019_/* $VF was: spr▉’ */(PrivateKey privatekey, String s, SecureRandom securerandom) throws CRLException, IllegalStateException, NoSuchProviderException, NoSuchAlgorithmException, SignatureException, InvalidKeyException {
      sprtfm sprtfm = this.spr_u25A0__u201C_/* $VF was: spr■“ */();

      byte[] abyte;
      try {
         abyte = spriue.spr_u250D__u222C_/* $VF was: spr┍∬ */(this.spr_u2018_, this.spr_u2031_, s, privatekey, securerandom, sprtfm);
      } catch (IOException ioexception) {
         throw new sprure(sprchk.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005}\br\thF{\u0003r\u0003n\u0007h\u0003<%N*<\u0003r\u0005s\u0002u\b{"), ioexception);
      }

      return this.spr_u2529__u222C_/* $VF was: spr┩∬ */(sprtfm, abyte);
   }

   private /* synthetic */ sprtfm spr_u25A0__u201C_() {
        if (!this.spr_u2020_.spr_u250A__u2013_()) {
            sprzue sprzue2 = this;
            sprzue2.spr_u203C_.spr_u2541__u2501_(sprzue2.spr_u2020_.spr_u2023_());
        }
        return this.spr_u203C_.spr_u2102__u21A0_();
    }

   private /* synthetic */ X509CRL spr_u2529__u222C_(sprtfm arg0, byte[] arg1) throws CRLException {
        sprrvm sprrvm2;
        sprrvm sprrvm3 = sprrvm2 = new sprrvm();
        sprrvm3.spr_u2153__u2502_((sprco)arg0);
        sprrvm3.spr_u2153__u2502_((sprco)this.spr_u201D_);
        sprrvm sprrvm4 = sprrvm2;
        sprrvm3.spr_u2153__u2502_((sprco)new sprdye(arg1));
        return new sprhyh(sprffm.spr_u2531__u201C_((Object)new sprcen(sprrvm2)));
    }
}
