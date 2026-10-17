package com.spire.presentation.packages;


import com.spire.presentation.packages.sprazo;
import com.spire.presentation.packages.sprcgm;
import com.spire.presentation.packages.sprcwg;
import com.spire.presentation.packages.sprcyg;
import com.spire.presentation.packages.sprghm;
import com.spire.presentation.packages.sprhrm;
import com.spire.presentation.packages.sprifm;
import com.spire.presentation.packages.sprjzg;
import com.spire.presentation.packages.sprkhi;
import com.spire.presentation.packages.sprkrg;
import com.spire.presentation.packages.sprlem;
import com.spire.presentation.packages.sprmwg;
import com.spire.presentation.packages.sprmxg;
import com.spire.presentation.packages.sproah;
import com.spire.presentation.packages.sprobi;
import com.spire.presentation.packages.sprolha;
import com.spire.presentation.packages.sproze;
import com.spire.presentation.packages.sprrk;
import com.spire.presentation.packages.sprrr;
import com.spire.presentation.packages.sprrul;
import com.spire.presentation.packages.sprtqg;
import com.spire.presentation.packages.sprvbh;
import com.spire.presentation.packages.sprvdm;
import com.spire.presentation.packages.sprvhm;
import com.spire.presentation.packages.sprxgf;
import com.spire.presentation.packages.sprxil;
import com.spire.presentation.packages.spryqg;
import java.math.BigInteger;
import java.security.Key;
import javax.crypto.spec.SecretKeySpec;
import java.io.IOException;
import java.security.AlgorithmParameters;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.Provider;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyAgreement;
import javax.crypto.SecretKey;

public class sprurg extends spryqg {
   private sprjzg spr_u2026_;
   private sprcyg spr_u203C_ = new sprcyg(new sprrul());
   private static final byte spr_u201D_ = 64;
   private SecureRandom spr_u2031_;

   public sprurg spr_u2159__u2042_/* $VF was: spr⅙⁂ */(SecureRandom securerandom) {
      this.spr_u2031_ = securerandom;
      return this;
   }

   public sprurg spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u203C_ = new sprcyg(new sprxil(s));
      this.spr_u2026_.spr_u253B__u2042_/* $VF was: spr┻⁂ */(s);
      return this;
   }

   @Override
   public byte[] spr_u2121__u2326_/* $VF was: spr℡⌦ */(sprvbh sprvbh, byte[] abyte) throws sprtqg {
      try {
         PublicKey publickey = this.spr_u2026_.spr_u2527__u2326_/* $VF was: spr┧⌦ */(sprvbh);
         if (sprvbh.spr_u250F_/* $VF was: spr┏ */() == 18) {
            sprifm sprifm;
            sprvdm sprvdm = (sprvdm)(sprifm = sprvbh.spr_u2504__u2326_/* $VF was: spr┄⌦ */()).spr_u2447_/* $VF was: spr⑇ */();
            sprobi sprobi = new sprobi(sprcwg.spr_u233B__u232B_/* $VF was: spr⌻⌫ */(sprifm, new sprmwg()));
            String s = sprcwg.spr_u257D__u2326_/* $VF was: spr╽⌦ */(sprvdm.spr_u2019__u2476_/* $VF was: spr’⑶ */()).spr_u2539__u2018_/* $VF was: spr┹‘ */();
            if (sprvdm.spr_u3027__u2476_/* $VF was: spr〧⑶ */().spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprhrm.spr_u203C_)) {
               KeyPairGenerator keypairgenerator1 = this.spr_u203C_.spr_u2501__uFEFF__u2014_/* $VF was: spr━﻿— */("X25519");
               keypairgenerator1.initialize(255, this.spr_u2031_);
               KeyPair keypair = keypairgenerator1.generateKeyPair();
               KeyAgreement keyagreement1 = this.spr_u203C_.spr_uFEFF__u2014__uFEFF__u2014_/* $VF was: spr﻿—﻿— */(sprcwg.spr_u2555__u2326_/* $VF was: spr╕⌦ */(sprifm));
               keyagreement1.init(keypair.getPrivate(), sprobi);
               keyagreement1.doPhase(publickey, true);
               SecretKey secretkey1 = keyagreement1.generateSecret(s);
               byte[] abyte1 = sproze.spr_u233E__u201D_/* $VF was: spr⌾” */(
                  sprvhm.spr_u2531__u201C_/* $VF was: spr┱“ */(keypair.getPublic().getEncoded()).spr_u2153__u21A0_/* $VF was: spr⅓↠ */().spr_u00A7__u00AC_/* $VF was: spr§¬ */(), (byte)64
               );
               return this.spr_u2534__u232B_/* $VF was: spr┴⌫ */(sprvdm, abyte, secretkey1, abyte1);
            }

            AlgorithmParameters algorithmparameters;
            (algorithmparameters = this.spr_u203C_.spr_u258F__uFEFF__u2014_/* $VF was: spr▏﻿— */("EC")).init(new sprcgm(sprvdm.spr_u3027__u2476_/* $VF was: spr〧⑶ */()).spr_u2018_/* $VF was: spr‘ */());
            KeyPairGenerator keypairgenerator = this.spr_u203C_.spr_u2501__uFEFF__u2014_/* $VF was: spr━﻿— */("EC");
            keypairgenerator.initialize(algorithmparameters.getParameterSpec(AlgorithmParameterSpec.class), this.spr_u2031_);
            KeyPair keypair1 = keypairgenerator.generateKeyPair();
            KeyAgreement keyagreement = this.spr_u203C_.spr_uFEFF__u2014__uFEFF__u2014_/* $VF was: spr﻿—﻿— */(sprcwg.spr_u251B__u2326_/* $VF was: spr┛⌦ */(sprifm));
            keyagreement.init(keypair1.getPrivate(), sprobi);
            keyagreement.doPhase(publickey, true);
            SecretKey secretkey = keyagreement.generateSecret(s);
            byte[] abyte2 = sprvhm.spr_u2531__u201C_/* $VF was: spr┱“ */(keypair1.getPublic().getEncoded()).spr_u2153__u21A0_/* $VF was: spr⅓↠ */().spr_u00A7__u00AC_/* $VF was: spr§¬ */();
            if (null == abyte2 || abyte2.length < 1 || abyte2[0] != 4) {
               abyte2 = sprkrg.spr_u2328__u2326_/* $VF was: spr⌨⌦ */(sprvdm.spr_u3027__u2476_/* $VF was: spr〧⑶ */())
                  .spr_u00AC__u203C_/* $VF was: spr¬‼ */()
                  .spr_u322B__u20E1__u203C_/* $VF was: spr㈫⃡‼ */(abyte2)
                  .spr_u2593__u203B_/* $VF was: spr▓※ */(false);
            }

            return this.spr_u2534__u232B_/* $VF was: spr┴⌫ */(sprvdm, abyte, secretkey, abyte2);
         } else {
            Cipher cipher = this.spr_u203C_.spr_u2515__u2326_/* $VF was: spr┕⌦ */(sprvbh.spr_u250F_/* $VF was: spr┏ */());
            cipher.init(1, publickey, this.spr_u2031_);
            return cipher.doFinal(abyte);
         }
      } catch (IllegalBlockSizeException illegalblocksizeexception) {
         throw new sprtqg(
            new StringBuilder()
               .insert(0, sprazo.spr_u2156__u201C_/* $VF was: spr⅖“ */("}LxEsAx\u0000vL{C\u007f\u0000gInE.\u0000"))
               .append(illegalblocksizeexception.getMessage())
               .toString(),
            illegalblocksizeexception
         );
      } catch (BadPaddingException badpaddingexception) {
         throw new sprtqg(
            new StringBuilder().insert(0, sprolha.spr_u2156__u201C_/* $VF was: spr⅖“ */("a}g<s}gxjrd&#")).append(badpaddingexception.getMessage()).toString(),
            badpaddingexception
         );
      } catch (InvalidKeyException invalidkeyexception) {
         throw new sprtqg(
            new StringBuilder().insert(0, sprazo.spr_u2156__u201C_/* $VF was: spr⅖“ */("KqY4IzVuL}D.\u0000")).append(invalidkeyexception.getMessage()).toString(),
            invalidkeyexception
         );
      } catch (IOException ioexception) {
         throw new sprtqg(
            new StringBuilder().insert(0, sprolha.spr_u2156__u201C_/* $VF was: spr⅖“ */("im}apf<ws#ym\u007flxf<NLJ&#")).append(ioexception.getMessage()).toString(),
            ioexception
         );
      } catch (GeneralSecurityException generalsecurityexception) {
         throw new sprtqg(
            new StringBuilder()
               .insert(0, sprazo.spr_u2156__u201C_/* $VF was: spr⅖“ */("UzAvLq\u0000`O4SqT4Ud\u0000qP|EyEfAx\u0000\u007fEmS.\u0000"))
               .append(generalsecurityexception.getMessage())
               .toString(),
            generalsecurityexception
         );
      }
   }

   public sprurg(sprvbh sprvbh) {
      super(sprvbh);
      this.spr_u2026_ = new sprjzg();
   }

   public sprurg spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u203C_ = new sprcyg(new sprkhi(provider));
      this.spr_u2026_.spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(provider);
      return this;
   }

   private byte[] spr_u2534__u232B_(com.spire.presentation.packages.sprvdm arg0, byte[] arg1, java.security.Key arg2, byte[] arg3) throws java.security.GeneralSecurityException, java.io.IOException, com.spire.presentation.packages.sprtqg {
      boolean recoveredValue0 = ((com.spire.presentation.packages.spryqg)(this)).spr_u203C_;
      byte[] recoveredValue1 = com.spire.presentation.packages.sproah.spr_u2019__u232B_((byte[])(arg1), (boolean)(recoveredValue0));
      byte[] recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprcyg recoveredValue3 = ((com.spire.presentation.packages.sprurg)(this)).spr_u203C_;
      byte recoveredValue4 = ((com.spire.presentation.packages.sprvdm)(arg0)).spr_u2019__u2476_();
      javax.crypto.Cipher recoveredValue5 = ((com.spire.presentation.packages.sprcyg)(recoveredValue3)).spr_u2591__u2326_((int)(recoveredValue4));
      javax.crypto.Cipher recoveredValue6 = recoveredValue5;
      java.security.SecureRandom recoveredValue7 = ((com.spire.presentation.packages.sprurg)(this)).spr_u2031_;
      ((javax.crypto.Cipher)(recoveredValue5)).init((int)(3), (java.security.Key)(arg2), (java.security.SecureRandom)(recoveredValue7));
      javax.crypto.spec.SecretKeySpec recoveredValue11 = new javax.crypto.spec.SecretKeySpec((byte[])(recoveredValue2), (java.lang.String)((com.spire.presentation.packages.sprmxg.spr_u250A__u232B_((int)((arg1[0]))))));
      byte[] recoveredValue12 = ((javax.crypto.Cipher)(recoveredValue6)).wrap((java.security.Key)(recoveredValue11));
      byte[] recoveredValue13 = recoveredValue12;
      com.spire.presentation.packages.sprghm recoveredValue17 = new com.spire.presentation.packages.sprghm((java.math.BigInteger)((new java.math.BigInteger((int)(1), (byte[])(arg3)))));
      byte[] recoveredValue18 = ((com.spire.presentation.packages.sprghm)(recoveredValue17)).spr_u2018_();
      byte[] recoveredValue19 = recoveredValue18;
      int recoveredValue20 = recoveredValue18.length;
      int recoveredValue21 = (recoveredValue20 + 1);
      int recoveredValue22 = recoveredValue13.length;
      int recoveredValue23 = (recoveredValue21 + recoveredValue22);
      byte[] recoveredValue24 = new byte[recoveredValue23];
      byte[] recoveredValue25 = recoveredValue24;
      int recoveredValue26 = recoveredValue19.length;
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue19), (int)(0), (java.lang.Object)(recoveredValue25), (int)(0), (int)(recoveredValue26));
      int recoveredValue27 = recoveredValue19.length;
      int recoveredValue28 = recoveredValue13.length;
      byte recoveredValue29 = (byte)(recoveredValue28);
      recoveredValue25[recoveredValue27] = recoveredValue29;
      int recoveredValue30 = recoveredValue19.length;
      int recoveredValue31 = (recoveredValue30 + 1);
      int recoveredValue32 = recoveredValue13.length;
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue13), (int)(0), (java.lang.Object)(recoveredValue25), (int)(recoveredValue31), (int)(recoveredValue32));
      return (byte[])(recoveredValue25);
   }
}
