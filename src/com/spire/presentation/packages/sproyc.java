package com.spire.presentation.packages;

import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.Signature;
import java.util.Hashtable;

public class sproyc {
   private sprtuc spr_u201D_ = new sprqxc();
   private static final Hashtable spr_u2031_ = new Hashtable();

   public static int spr_u2042__u2022_/* $VF was: spr⁂• */(int i, int j) {
      return i > j ? i : j;
   }

   public sproyc spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u201D_ = new sprysc(s);
      return this;
   }

   static {
      spr_u2031_.put(sprfjs.spr_u2156__u201C_/* $VF was: spr⅖“ */("U\u0014Gmq5r4T\u000fG"), sprmg.spr_u2018_);
      spr_u2031_.put(sprjuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\fM\u001e7j3(l+m\rV\u001e"), sprmg.spr_u00B6_);
      spr_u2031_.put(sprfjs.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000fN\u001d7+o(n\u000eU\u001dg2b\u0011A\u001a7"), sprmg.spr_u203C_);
      spr_u2031_.put(sprjuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("V\u0017Dm0ir6q7W\fD>k;H\u0018Cn"), sprmg.spr_u2031_);
      spr_u2031_.put(sprfjs.spr_u2156__u201C_/* $VF was: spr⅖“ */("U\u0014Gi7nq5r4T\u000fG"), sprmg.spr_u2023_);
      spr_u2031_.put(sprjuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("V\u0017Dj4mr6q7W\fD>k;H\u0018Cn"), sprmg.spr_u201C_);
      spr_u2031_.put(sprfjs.spr_u2156__u201C_/* $VF was: spr⅖“ */("U\u0014Gmq5r4C\u001fB\u000fG"), sprmg.spr_uFE3C_);
      spr_u2031_.put(sprjuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\fM\u001e7m1(l+m\u001aF\u001bV\u001e"), sprmg.spr_u2013_);
      spr_u2031_.put("SHA256withECDSA", sprmg.spr_u2026_);
      spr_u2031_.put("SHA384withECDSA", sprmg.spr_u00AE_);
      spr_u2031_.put(sprfjs.spr_u2156__u201C_/* $VF was: spr⅖“ */("U\u0014Gi7nq5r4C\u001fB\u000fG"), sprmg.spr_u00AC_);
   }

   public sproyc spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u201D_ = new sprhbd(provider);
      return this;
   }

   public sprrc spr_u2526__u2022_/* $VF was: spr┦• */(String s, PrivateKey privatekey) throws sprfya {
      return this.spr_u2542__u2022_/* $VF was: spr╂• */((sprtzd)spr_u2031_.get(s), privatekey);
   }

   public sprrc spr_u2542__u2022_/* $VF was: spr╂• */(sprtzd sprtzd, PrivateKey privatekey) throws sprfya {
      Signature signature;
      try {
         (signature = this.spr_u201D_.spr_u232D__u2022_/* $VF was: spr⌭• */(sprtzd)).initSign(privatekey);
      } catch (NoSuchAlgorithmException nosuchalgorithmexception) {
         throw new sprfya(
            new StringBuilder()
               .insert(0, sprjuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("p1d=i:%+j\u007fc6k;%>i8j-l+m2?\u007f"))
               .append(nosuchalgorithmexception.getMessage())
               .toString(),
            nosuchalgorithmexception
         );
      } catch (NoSuchProviderException nosuchproviderexception) {
         throw new sprfya(
            new StringBuilder()
               .insert(0, sprfjs.spr_u2156__u201C_/* $VF was: spr⅖“ */("s2g>j9&(i|`5h8&,t3p5b9tf&"))
               .append(nosuchproviderexception.getMessage())
               .toString(),
            nosuchproviderexception
         );
      } catch (InvalidKeyException invalidkeyexception) {
         throw new sprfya(
            new StringBuilder().insert(0, sprjuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("6k)d3l;%4`&?\u007f")).append(invalidkeyexception.getMessage()).toString(),
            invalidkeyexception
         );
      }

      sprjvc sprjvc = new sprjvc(this, signature);
      return new sprsyc(this, sprtzd, sprjvc);
   }

   public static byte[] spr_u2446__u2022_(byte[] arg0) {
      byte[] recoveredValue0 = com.spire.presentation.packages.sproyc.spr_u2551__u2031_((byte[])(arg0));
      return recoveredValue0;
   }

   private static byte[] spr_u2551__u2031_(byte[] arg0) {
      com.spire.presentation.packages.sprbne recoveredValue0 = com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0));
      com.spire.presentation.packages.spra recoveredValue1 = ((com.spire.presentation.packages.sprbne)(recoveredValue0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprooe recoveredValue2 = com.spire.presentation.packages.sprooe.spr_u2531__u201C_((java.lang.Object)(recoveredValue1));
      java.math.BigInteger recoveredValue3 = ((com.spire.presentation.packages.sprooe)(recoveredValue2)).spr_u2540_();
      java.math.BigInteger recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.spra recoveredValue5 = ((com.spire.presentation.packages.sprbne)(recoveredValue0)).spr_u2026__u222B_((int)(1));
      com.spire.presentation.packages.sprooe recoveredValue6 = com.spire.presentation.packages.sprooe.spr_u2531__u201C_((java.lang.Object)(recoveredValue5));
      java.math.BigInteger recoveredValue7 = ((com.spire.presentation.packages.sprooe)(recoveredValue6)).spr_u2540_();
      java.math.BigInteger recoveredValue8 = recoveredValue7;
      byte[] recoveredValue9 = ((java.math.BigInteger)(recoveredValue4)).toByteArray();
      byte[] recoveredValue10 = recoveredValue9;
      byte[] recoveredValue11 = ((java.math.BigInteger)(recoveredValue8)).toByteArray();
      byte[] recoveredValue12 = recoveredValue11;
      int recoveredValue13 = com.spire.presentation.packages.sproyc.spr_u2527__u2031_((byte[])(recoveredValue10));
      int recoveredValue14 = recoveredValue13;
      int recoveredValue15 = com.spire.presentation.packages.sproyc.spr_u2527__u2031_((byte[])(recoveredValue11));
      int recoveredValue16 = recoveredValue15;
      int recoveredValue17 = com.spire.presentation.packages.sproyc.spr_u2042__u2022_((int)(recoveredValue14), (int)(recoveredValue16));
      int recoveredValue18 = recoveredValue17;
      int recoveredValue19 = (recoveredValue17 * 2);
      byte[] recoveredValue20 = new byte[recoveredValue19];
      byte[] recoveredValue21 = recoveredValue20;
      java.util.Arrays.fill((byte[])(recoveredValue21), (byte)((byte)0));
      int recoveredValue22 = (recoveredValue18 - recoveredValue14);
      com.spire.presentation.packages.sproyc.spr_u2120__u2031_((byte[])(recoveredValue10), (byte[])(recoveredValue21), (int)(recoveredValue22));
      int recoveredValue23 = (2 * recoveredValue18);
      int recoveredValue24 = (recoveredValue23 - recoveredValue16);
      com.spire.presentation.packages.sproyc.spr_u2120__u2031_((byte[])(recoveredValue12), (byte[])(recoveredValue21), (int)(recoveredValue24));
      return (byte[])(recoveredValue21);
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
