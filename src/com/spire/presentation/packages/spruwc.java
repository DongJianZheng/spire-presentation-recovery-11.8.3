package com.spire.presentation.packages;

import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.security.PublicKey;
import java.security.Signature;

public class spruwc {
   private sprtuc spr_u2031_ = new sprqxc();

   public spryc spr_u2502__u2022_/* $VF was: spr│• */(sprtzd sprtzd, PublicKey publickey) throws sprfya {
      Signature signature;
      try {
         (signature = this.spr_u2031_.spr_u232D__u2022_/* $VF was: spr⌭• */(sprtzd)).initVerify(publickey);
      } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
         throw new sprfya(
            new StringBuilder()
               .insert(0, sprmis.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d2\t>\u00049H(\u0007|\u000e5\u00068H=\u0004;\u0007.\u0001(\u00001R|"))
               .append(nosuchalgorithmexception.getMessage())
               .toString(),
            nosuchalgorithmexception
         );
      } catch (NoSuchProviderException nosuchproviderexception) {
         throw new sprfya(
            new StringBuilder()
               .insert(0, sprnzha.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001k\u0015g\u0018`Tq\u001b%\u0012l\u001aaTu\u0006j\u0002l\u0010`\u0006?T"))
               .append(nosuchproviderexception.getMessage())
               .toString(),
            nosuchproviderexception
         );
      } catch (InvalidKeyException invalidkeyexception) {
         throw new sprfya(
            new StringBuilder().insert(0, sprmis.spr_u2156__u201C_/* $VF was: spr⅖“ */("5\u0006*\t0\u00018H7\r%R|")).append(invalidkeyexception.getMessage()).toString(),
            invalidkeyexception
         );
      }

      sprxsc sprxsc = new sprxsc(this, signature);
      return new sprbtc(this, sprtzd, sprxsc);
   }

   public spruwc spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u2031_ = new sprhbd(provider);
      return this;
   }

   public spruwc spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u2031_ = new sprysc(s);
      return this;
   }

   public static byte[] spr_u2446__u2022_(byte[] arg0) throws java.io.IOException {
      byte[] recoveredValue0 = com.spire.presentation.packages.spruwc.spr_u2519__u2022_((byte[])(arg0));
      return recoveredValue0;
   }

   private static byte[] spr_u2519__u2022_(byte[] arg0) throws java.io.IOException {
      int recoveredValue0 = arg0.length;
      int recoveredValue1 = (recoveredValue0 / 2);
      int recoveredValue2 = recoveredValue1;
      byte[] recoveredValue3 = new byte[recoveredValue1];
      byte[] recoveredValue4 = recoveredValue3;
      byte[] recoveredValue5 = new byte[recoveredValue2];
      byte[] recoveredValue6 = recoveredValue5;
      java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(0), (java.lang.Object)(recoveredValue4), (int)(0), (int)(recoveredValue2));
      java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(recoveredValue2), (java.lang.Object)(recoveredValue6), (int)(0), (int)(recoveredValue2));
      com.spire.presentation.packages.sprlre recoveredValue8 = new com.spire.presentation.packages.sprlre();
      com.spire.presentation.packages.sprlre recoveredValue9 = recoveredValue8;
      com.spire.presentation.packages.sprooe recoveredValue13 = new com.spire.presentation.packages.sprooe((java.math.BigInteger)((new java.math.BigInteger((int)(1), (byte[])(recoveredValue4)))));
      ((com.spire.presentation.packages.sprlre)(recoveredValue9)).spr_u2557__u222B_((com.spire.presentation.packages.spra)(recoveredValue13));
      com.spire.presentation.packages.sprooe recoveredValue17 = new com.spire.presentation.packages.sprooe((java.math.BigInteger)((new java.math.BigInteger((int)(1), (byte[])(recoveredValue6)))));
      ((com.spire.presentation.packages.sprlre)(recoveredValue9)).spr_u2557__u222B_((com.spire.presentation.packages.spra)(recoveredValue17));
      com.spire.presentation.packages.sprpse recoveredValue19 = new com.spire.presentation.packages.sprpse((com.spire.presentation.packages.sprlre)(recoveredValue9));
      byte[] recoveredValue20 = ((com.spire.presentation.packages.sprpse)(recoveredValue19)).spr_u2018_();
      return (byte[])(recoveredValue20);
   }
}
