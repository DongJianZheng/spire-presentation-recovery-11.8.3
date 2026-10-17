package com.spire.presentation.packages;


import com.spire.presentation.packages.spra;
import com.spire.presentation.packages.spraqb;
import com.spire.presentation.packages.sprbne;
import com.spire.presentation.packages.sprbqd;
import com.spire.presentation.packages.sprdce;
import com.spire.presentation.packages.sprdsb;
import com.spire.presentation.packages.spreya;
import com.spire.presentation.packages.sprgep;
import com.spire.presentation.packages.sprgne;
import com.spire.presentation.packages.sprhre;
import com.spire.presentation.packages.sprije;
import com.spire.presentation.packages.spripd;
import com.spire.presentation.packages.spriud;
import com.spire.presentation.packages.sprlqd;
import com.spire.presentation.packages.sprlqe;
import com.spire.presentation.packages.sprlre;
import com.spire.presentation.packages.sprnre;
import com.spire.presentation.packages.sprpdi;
import com.spire.presentation.packages.sprpse;
import com.spire.presentation.packages.sprqf;
import com.spire.presentation.packages.sprqrd;
import com.spire.presentation.packages.sprswd;
import com.spire.presentation.packages.sprtzd;
import com.spire.presentation.packages.sprwrd;
import com.spire.presentation.packages.sprxme;
import com.spire.presentation.packages.sprxue;
import com.spire.presentation.packages.sprypd;
import com.spire.presentation.packages.sprzxd;
import java.security.InvalidAlgorithmParameterException;
import java.security.Key;
import java.security.KeyPairGenerator;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.KeyAgreement;
import javax.crypto.SecretKey;

public class sprmrd extends spriud {
   private KeyPair spr_u201C_;
   private PrivateKey spr_u2018_;
   private List spr_u2020_ ;
   private List spr_u2026_ ;
   private PublicKey spr_u203C_;
   private SecureRandom spr_u201D_;
   private sprzxd spr_u2031_ ;

   public sprmrd spr_u2530__u21A0_/* $VF was: spr┰↠ */(X509Certificate x509certificate) throws CertificateEncodingException {
      this.spr_u2020_.add(new sprhre(sprwrd.spr_u232E__u21A0_/* $VF was: spr⌮↠ */(x509certificate)));
      this.spr_u2026_.add(x509certificate.getPublicKey());
      return this;
   }

      public sprmrd(com.spire.presentation.packages.sprtzd arg0, java.security.PrivateKey arg1, java.security.PublicKey arg2, com.spire.presentation.packages.sprtzd arg3) {
      byte[] recoveredValue0 = ((java.security.PublicKey)(arg2)).getEncoded();
      com.spire.presentation.packages.sprdce recoveredValue1 = com.spire.presentation.packages.sprdce.spr_u2531__u201C_((java.lang.Object)(recoveredValue0));
      super((com.spire.presentation.packages.sprtzd)(arg0), (com.spire.presentation.packages.sprdce)(recoveredValue1), (com.spire.presentation.packages.sprtzd)(arg3));
      java.util.ArrayList recoveredValue3 = new java.util.ArrayList();
      this.spr_u2020_ = recoveredValue3;
      java.util.ArrayList recoveredValue5 = new java.util.ArrayList();
      this.spr_u2026_ = recoveredValue5;
      com.spire.presentation.packages.sprzxd recoveredValue9 = new com.spire.presentation.packages.sprzxd((com.spire.presentation.packages.sprqf)((new com.spire.presentation.packages.sprypd())));
      this.spr_u2031_ = recoveredValue9;
      this.spr_u203C_ = arg2;
      this.spr_u2018_ = arg1;
      return;
   }


   public sprmrd spr_u203C__u21A0_/* $VF was: spr‼↠ */(byte[] abyte, PublicKey publickey) throws CertificateEncodingException {
      this.spr_u2020_.add(new sprhre(new sprgne(abyte)));
      this.spr_u2026_.add(publickey);
      return this;
   }

   public sprmrd spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u2031_ = new sprzxd(new sprqrd(provider));
      return this;
   }

   public sprmrd spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u2031_ = new sprzxd(new sprbqd(s));
      return this;
   }

   public sprmrd spr_u2159__u2042_/* $VF was: spr⅙⁂ */(SecureRandom securerandom) {
      this.spr_u201D_ = securerandom;
      return this;
   }

      public com.spire.presentation.packages.sprbne spr_u3028__u21A1_(com.spire.presentation.packages.sprije arg0, com.spire.presentation.packages.sprije arg1, com.spire.presentation.packages.spreya arg2) throws com.spire.presentation.packages.sprlqd {
      com.spire.presentation.packages.sprtzd recoveredValue0 = ((com.spire.presentation.packages.sprije)(arg0)).spr_u250F_();
      this.spr_u00AE__u21A0_((com.spire.presentation.packages.sprtzd)(recoveredValue0));
      java.security.PrivateKey recoveredValue1 = ((com.spire.presentation.packages.sprmrd)(this)).spr_u2018_;
      java.security.PrivateKey recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprtzd recoveredValue3 = ((com.spire.presentation.packages.sprije)(arg0)).spr_u250F_();
      com.spire.presentation.packages.sprtzd recoveredValue4 = recoveredValue3;
      java.lang.String recoveredValue5 = ((com.spire.presentation.packages.sprtzd)(recoveredValue3)).spr_u2539__u2018_();
      java.lang.String recoveredValue6 = com.spire.presentation.packages.sprswd.spr_u00B6_;
      boolean recoveredValue7 = ((java.lang.String)(recoveredValue5)).equals((java.lang.Object)(recoveredValue6));
      java.security.PrivateKey recoveredValue18;
      joinrecoveredValue8: {
if ((recoveredValue7 ? 1 : 0) == 0) {
         recoveredValue18 = (java.security.PrivateKey)(recoveredValue2);
         break joinrecoveredValue8;
      } else {
         com.spire.presentation.packages.sprdsb recoveredValue15 = new com.spire.presentation.packages.sprdsb((java.security.PrivateKey)(recoveredValue2), (java.security.PrivateKey)((((java.security.KeyPair)((((com.spire.presentation.packages.sprmrd)(this)).spr_u201C_))).getPrivate())), (java.security.PublicKey)((((java.security.KeyPair)((((com.spire.presentation.packages.sprmrd)(this)).spr_u201C_))).getPublic())));
         com.spire.presentation.packages.sprdsb recoveredValue16 = recoveredValue15;
         recoveredValue18 = (java.security.PrivateKey)(recoveredValue16);
         break joinrecoveredValue8;
      }
      }
      com.spire.presentation.packages.sprlre recoveredValue20 = new com.spire.presentation.packages.sprlre();
      com.spire.presentation.packages.sprlre recoveredValue21 = recoveredValue20;
      int recoveredValue22 = 0;
      int recoveredValue23 = (int)(recoveredValue22);
      int recoveredValue24 = (int)(0);
      looprecoveredValue25: while (true) {
         java.util.List recoveredValue26 = ((com.spire.presentation.packages.sprmrd)(this)).spr_u2020_;
         int recoveredValue27 = ((java.util.List)(recoveredValue26)).size();
         if (recoveredValue24 == recoveredValue27) {
            com.spire.presentation.packages.sprpse recoveredValue29 = new com.spire.presentation.packages.sprpse((com.spire.presentation.packages.sprlre)(recoveredValue21));
            return (com.spire.presentation.packages.sprbne)(recoveredValue29);
         } else {
            java.util.List recoveredValue30 = ((com.spire.presentation.packages.sprmrd)(this)).spr_u2026_;
            java.lang.Object recoveredValue31 = ((java.util.List)(recoveredValue30)).get((int)(recoveredValue23));
            java.security.PublicKey recoveredValue32 = (java.security.PublicKey)((java.lang.Object)(recoveredValue31));
            java.security.PublicKey recoveredValue33 = recoveredValue32;
            java.util.List recoveredValue34 = ((com.spire.presentation.packages.sprmrd)(this)).spr_u2020_;
            java.lang.Object recoveredValue35 = ((java.util.List)(recoveredValue34)).get((int)(recoveredValue23));
            com.spire.presentation.packages.sprhre recoveredValue36 = (com.spire.presentation.packages.sprhre)((java.lang.Object)(recoveredValue35));
            com.spire.presentation.packages.sprhre recoveredValue37 = recoveredValue36;
            java.lang.String recoveredValue38 = ((com.spire.presentation.packages.sprtzd)(recoveredValue4)).spr_u2539__u2018_();
            java.lang.String recoveredValue39 = com.spire.presentation.packages.sprswd.spr_u00B6_;
            boolean recoveredValue40 = ((java.lang.String)(recoveredValue38)).equals((java.lang.Object)(recoveredValue39));
            java.security.PublicKey recoveredValue47;
            joinrecoveredValue41: {
      if ((recoveredValue40 ? 1 : 0) == 0) {
               recoveredValue47 = (java.security.PublicKey)(recoveredValue33);
               break joinrecoveredValue41;
            } else {
               com.spire.presentation.packages.spraqb recoveredValue44 = new com.spire.presentation.packages.spraqb((java.security.PublicKey)(recoveredValue33), (java.security.PublicKey)(recoveredValue33));
               com.spire.presentation.packages.spraqb recoveredValue45 = recoveredValue44;
               recoveredValue47 = (java.security.PublicKey)(recoveredValue45);
               break joinrecoveredValue41;
            }
            }
            javax.crypto.KeyAgreement recoveredValue84;
            javax.crypto.SecretKey recoveredValue85;
            javax.crypto.Cipher recoveredValue86;
            byte[] recoveredValue87;
            com.spire.presentation.packages.sprlqe recoveredValue88;
            tryExitrecoveredValue48: {
      try {
               com.spire.presentation.packages.sprzxd recoveredValue49 = ((com.spire.presentation.packages.sprmrd)(this)).spr_u2031_;
               javax.crypto.KeyAgreement recoveredValue50 = ((com.spire.presentation.packages.sprzxd)(recoveredValue49)).spr_u222F__u21A0_((com.spire.presentation.packages.sprtzd)(recoveredValue4));
               javax.crypto.KeyAgreement recoveredValue51 = recoveredValue50;
               java.security.SecureRandom recoveredValue52 = ((com.spire.presentation.packages.sprmrd)(this)).spr_u201D_;
               ((javax.crypto.KeyAgreement)(recoveredValue51)).init((java.security.Key)(recoveredValue18), (java.security.SecureRandom)(recoveredValue52));
               java.security.Key recoveredValue53 = ((javax.crypto.KeyAgreement)(recoveredValue51)).doPhase((java.security.Key)(recoveredValue47), (boolean)(((1 & 1) != 0)));
               com.spire.presentation.packages.sprtzd recoveredValue54 = ((com.spire.presentation.packages.sprije)(arg1)).spr_u250F_();
               java.lang.String recoveredValue55 = ((com.spire.presentation.packages.sprtzd)(recoveredValue54)).spr_u2539__u2018_();
               javax.crypto.SecretKey recoveredValue56 = ((javax.crypto.KeyAgreement)(recoveredValue51)).generateSecret((java.lang.String)(recoveredValue55));
               javax.crypto.SecretKey recoveredValue57 = recoveredValue56;
               com.spire.presentation.packages.sprzxd recoveredValue58 = ((com.spire.presentation.packages.sprmrd)(this)).spr_u2031_;
               com.spire.presentation.packages.sprtzd recoveredValue59 = ((com.spire.presentation.packages.sprije)(arg1)).spr_u250F_();
               javax.crypto.Cipher recoveredValue60 = ((com.spire.presentation.packages.sprzxd)(recoveredValue58)).spr_u25CF__u21A1_((com.spire.presentation.packages.sprtzd)(recoveredValue59));
               javax.crypto.Cipher recoveredValue61 = recoveredValue60;
               java.security.SecureRandom recoveredValue62 = ((com.spire.presentation.packages.sprmrd)(this)).spr_u201D_;
               ((javax.crypto.Cipher)(recoveredValue61)).init((int)(3), (java.security.Key)(recoveredValue57), (java.security.SecureRandom)(recoveredValue62));
               com.spire.presentation.packages.sprzxd recoveredValue63 = ((com.spire.presentation.packages.sprmrd)(this)).spr_u2031_;
               java.security.Key recoveredValue64 = ((com.spire.presentation.packages.sprzxd)(recoveredValue63)).spr_u2503__u2042_((com.spire.presentation.packages.spreya)(arg2));
               byte[] recoveredValue65 = ((javax.crypto.Cipher)(recoveredValue61)).wrap((java.security.Key)(recoveredValue64));
               byte[] recoveredValue66 = recoveredValue65;
               com.spire.presentation.packages.sprlqe recoveredValue68 = new com.spire.presentation.packages.sprlqe((byte[])(recoveredValue66));
               com.spire.presentation.packages.sprlqe recoveredValue69 = recoveredValue68;
               com.spire.presentation.packages.sprnre recoveredValue71 = new com.spire.presentation.packages.sprnre((com.spire.presentation.packages.sprhre)(recoveredValue37), (com.spire.presentation.packages.sprxue)(recoveredValue69));
               ((com.spire.presentation.packages.sprlre)(recoveredValue21)).spr_u2557__u222B_((com.spire.presentation.packages.spra)(recoveredValue71));
               recoveredValue84 = (javax.crypto.KeyAgreement)(recoveredValue51);
      recoveredValue85 = (javax.crypto.SecretKey)(recoveredValue57);
      recoveredValue86 = (javax.crypto.Cipher)(recoveredValue61);
      recoveredValue87 = (byte[])(recoveredValue66);
      recoveredValue88 = (com.spire.presentation.packages.sprlqe)(recoveredValue69);
               break tryExitrecoveredValue48;
            } catch (java.security.GeneralSecurityException recoveredValue73) {
               com.spire.presentation.packages.sprlqd recoveredValue83 = new com.spire.presentation.packages.sprlqd((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprpdi.spr_u2156__u201C_((java.lang.String)(("h\u001be\u0014d\u000e+\nn\bm\u0015y\u0017+\u001bl\bn\u001ff\u001fe\u000e+\t\u007f\u001f{@+"))))))))).append((java.lang.String)((((java.security.GeneralSecurityException)(recoveredValue73)).getMessage())))))).toString())), (java.lang.Exception)(recoveredValue73));
               throw recoveredValue83;
            }
            }
            int recoveredValue89 = recoveredValue23 + (1);
            int recoveredValue90 = (int)(recoveredValue89);
            int recoveredValue91 = (int)(recoveredValue89);
            recoveredValue23 = recoveredValue90;
            recoveredValue24 = recoveredValue91;
            continue looprecoveredValue25;
         }
      }
   }


   @Override
   public spra spr_u258A__u21A0_/* $VF was: spr▊↠ */(sprije sprije) throws sprlqd {
      this.spr_u00AE__u21A0_/* $VF was: spr®↠ */(sprije.spr_u250F_/* $VF was: spr┏ */());
      return this.spr_u201C_ != null ? new sprxme(this.spr_u252F__u21A0_/* $VF was: spr┯↠ */(sprdce.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u201C_.getPublic().getEncoded())), null) : null;
   }

   private /* synthetic */ void spr_u00AE__u21A0_(sprtzd arg0) throws sprlqd {
        if (this.spr_u201D_ == null) {
            sprmrd sprmrd2 = this;
            sprmrd2.spr_u201D_ = new SecureRandom();
        }
        if (arg0.equals((Object)spripd.spr_u00A7_) && this.spr_u201C_ == null) {
            try {
                ECParameterSpec eCParameterSpec = ((ECPublicKey)this.spr_u203C_).getParams();
                KeyPairGenerator keyPairGenerator = this.spr_u2031_.spr_u215A__u21A1_(arg0);
                keyPairGenerator.initialize(eCParameterSpec, this.spr_u201D_);
                this.spr_u201C_ = keyPairGenerator.generateKeyPair();
                return;
            }
            catch (InvalidAlgorithmParameterException invalidAlgorithmParameterException) {
                throw new sprlqd(new StringBuilder().insert(0, sprgep.spr_u2156__u201C_((String)"{\rv\u0002w\u00188\b}\u0018}\u001eu\u0005v\t8!I:8\th\u0004}\u0001}\u001ey\u00008\u0007}\u00158\u001cy\u0005jLh\rj\ru\tl\tj\u001f8\nj\u0003uLh\u0019z\u0000q\u000f8\u0007}\u0015\"L")).append(invalidAlgorithmParameterException).toString());
            }
        }
    }
}
