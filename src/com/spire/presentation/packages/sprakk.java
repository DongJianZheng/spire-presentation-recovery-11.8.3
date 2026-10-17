package com.spire.presentation.packages;


import java.util.Arrays;import java.math.BigInteger;

import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.Signature;
import java.util.Hashtable;

public class sprakk {
   private sprehk spr_u201D_ = new sprlkk();
   private static final Hashtable spr_u2031_ = new Hashtable();

   public sprakk spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u201D_ = new sprihk(s);
      return this;
   }

   public sprqz spr_u2518__u2444_/* $VF was: spr┘⑄ */(sprlem sprlem, PrivateKey privatekey) throws sprhjg {
      Signature signature;
      try {
         (signature = this.spr_u201D_.spr_u2122__u2444_/* $VF was: spr™⑄ */(sprlem)).initSign(privatekey);
      } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
         throw new sprhjg(
            new StringBuilder()
               .insert(0, sprdgk.spr_u2156__u201C_/* $VF was: spr⅖“ */("eZqV|Q0@\u007f\u0014v]~P0U|S\u007fFy@xY*\u0014"))
               .append(nosuchalgorithmexception.getMessage())
               .toString(),
            nosuchalgorithmexception
         );
      } catch (NoSuchProviderException nosuchproviderexception) {
         throw new sprhjg(
            new StringBuilder()
               .insert(0, sprbpo.spr_u2156__u201C_/* $VF was: spr⅖“ */("2^&R+UgD(\u0010!Y)Tg@5_1Y#U5\ng"))
               .append(nosuchproviderexception.getMessage())
               .toString(),
            nosuchproviderexception
         );
      } catch (InvalidKeyException invalidkeyexception) {
         throw new sprhjg(
            new StringBuilder().insert(0, sprdgk.spr_u2156__u201C_/* $VF was: spr⅖“ */("]~BqXyP0_uM*\u0014")).append(invalidkeyexception.getMessage()).toString(),
            invalidkeyexception
         );
      }

      sprgkk sprgkk = new sprgkk(signature);
      return new sprglk(this, sprlem, sprgkk);
   }

   public sprqz spr_u2526__u2022_/* $VF was: spr┦• */(String s, PrivateKey privatekey) throws sprhjg {
      return this.spr_u2518__u2444_/* $VF was: spr┘⑄ */((sprlem)spr_u2031_.get(s), privatekey);
   }

   static {
      spr_u2031_.put(sprbpo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014x\u0006\u00010Y3X\u0015c\u0006"), sprws.spr_u2023_);
      spr_u2031_.put(sprdgk.spr_u2156__u201C_/* $VF was: spr⅖“ */("gXu\"\u0001&Cy@xfCu"), sprws.spr_u00AE_);
      spr_u2031_.put(sprbpo.spr_u2156__u201C_/* $VF was: spr⅖“ */("c\u000fqvG.D/b\u0014q&^#}\u0000vv"), sprws.spr_u201C_);
      spr_u2031_.put(sprdgk.spr_u2156__u201C_/* $VF was: spr⅖“ */("C|Q\u0006%\u0002g]d\\BgQU~P]sV\u0005"), sprws.spr_u2021_);
      spr_u2031_.put(sprbpo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014x\u0006\u0005v\u00020Y3X\u0015c\u0006"), sprws.spr_u2022_);
      spr_u2031_.put(sprdgk.spr_u2156__u201C_/* $VF was: spr⅖“ */("C|Q\u0001!\u0006g]d\\BgQU~P]sV\u0005"), sprws.spr_uFEFF__u2014_);
      spr_u2031_.put(sprbpo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014x\u0006\u00010Y3X\u0002s\u0003c\u0006"), sprws.spr_u2019_);
      spr_u2031_.put(sprdgk.spr_u2156__u201C_/* $VF was: spr⅖“ */("gXu\"\u0006$Cy@xqSpCu"), sprws.spr_u2031_);
      spr_u2031_.put("SHA256withECDSA", sprws.spr_u203B_);
      spr_u2031_.put("SHA384withECDSA", sprws.spr_u203C_);
      spr_u2031_.put(sprbpo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014x\u0006\u0005v\u00020Y3X\u0002s\u0003c\u0006"), sprws.spr_u2020_);
   }

   public sprakk spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u201D_ = new sprxkk(provider);
      return this;
   }

   public static int spr_u2042__u2022_/* $VF was: spr⁂• */(int i, int j) {
      return i > j ? i : j;
   }


    public static  byte[] spr_u2446__u2022_(byte[] arg0) {
        return sprakk.spr_u2551__u2031_(arg0);
    }


    private static  byte[] spr_u2551__u2031_(byte[] arg0) {
        sprszm sprszm2 = sprszm.spr_u2531__u201C_(arg0);
        BigInteger bigInteger = sprktm.spr_u2531__u201C_(sprszm2.spr_u2026__u222B_(0)).spr_u2540_();
        BigInteger bigInteger2 = sprktm.spr_u2531__u201C_(sprszm2.spr_u2026__u222B_(1)).spr_u2540_();
        byte[] byArray = bigInteger.toByteArray();
        byte[] byArray2 = bigInteger2.toByteArray();
        int n = sprakk.spr_u2527__u2031_(byArray);
        int n2 = sprakk.spr_u2527__u2031_(byArray2);
        int n3 = sprakk.spr_u2042__u2022_(n, n2);
        byte[] byArray3 = new byte[n3 * 2];
        Arrays.fill(byArray3, (byte)0);
        sprakk.spr_u2120__u2031_(byArray, byArray3, n3 - n);
        sprakk.spr_u2120__u2031_(byArray2, byArray3, 2 * n3 - n2);
        return byArray3;
    }

   private static void spr_u2120__u2031_(byte[] arg0, byte[] arg1, int arg2) {
      int recoveredValue0 = arg0.length;
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = 0;
      byte recoveredValue3 = arg0[0];
      if (recoveredValue3 != 0) {
         java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(recoveredValue2), (java.lang.Object)(arg1), (int)(arg2), (int)(recoveredValue1));
         return;
      } else {
         int recoveredValue4 = 1;
         int recoveredValue5 = recoveredValue1 + (-1);
         java.lang.System.arraycopy((java.lang.Object)(arg0), (int)(recoveredValue4), (java.lang.Object)(arg1), (int)(arg2), (int)(recoveredValue5));
         return;
      }
   }

   private static int spr_u2527__u2031_(byte[] arg0) {
      int recoveredValue0 = arg0.length;
      int recoveredValue1 = recoveredValue0;
      byte recoveredValue2 = arg0[0];
      if (recoveredValue2 != 0) {
         return (int)(recoveredValue1);
      } else {
         int recoveredValue3 = recoveredValue1 + (-1);
         return (int)(recoveredValue3);
      }
   }
}
