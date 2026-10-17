package com.spire.presentation.packages;


import com.spire.presentation.packages.sprar;
import com.spire.presentation.packages.sprcwg;
import com.spire.presentation.packages.sprcyg;
import com.spire.presentation.packages.sprddm;
import com.spire.presentation.packages.sprdfj;
import com.spire.presentation.packages.sprhrm;
import com.spire.presentation.packages.sprifm;
import com.spire.presentation.packages.spriwg;
import com.spire.presentation.packages.sprjzg;
import com.spire.presentation.packages.sprkhi;
import com.spire.presentation.packages.sprlem;
import com.spire.presentation.packages.sprmah;
import com.spire.presentation.packages.sprmwg;
import com.spire.presentation.packages.sprnhm;
import com.spire.presentation.packages.sproah;
import com.spire.presentation.packages.sprobi;
import com.spire.presentation.packages.sproze;
import com.spire.presentation.packages.sprqsg;
import com.spire.presentation.packages.sprrk;
import com.spire.presentation.packages.sprrr;
import com.spire.presentation.packages.sprrul;
import com.spire.presentation.packages.sprti;
import com.spire.presentation.packages.sprtqg;
import com.spire.presentation.packages.sprtu;
import com.spire.presentation.packages.sprvah;
import com.spire.presentation.packages.sprvbh;
import com.spire.presentation.packages.sprvdm;
import com.spire.presentation.packages.sprvhm;
import com.spire.presentation.packages.sprvjn;
import com.spire.presentation.packages.sprxgf;
import com.spire.presentation.packages.sprxil;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.interfaces.RSAKey;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Date;
import javax.crypto.Cipher;
import javax.crypto.KeyAgreement;
import javax.crypto.SecretKey;
import javax.crypto.interfaces.DHKey;
import java.security.PrivateKey;
import java.security.Provider;

public class sprktg {
   private sprjzg spr_u2018_;
   private sprmwg spr_u2020_;
   private sprcyg spr_u2026_;
   private sprcyg spr_u203C_ = new sprcyg(new sprrul());
   private sprvah spr_u201D_;
   private static final int spr_u2031_ = 32;

   public sprti spr_u25A7__u2042_/* $VF was: spr▧⁂ */(PrivateKey privatekey) {
      return new spriwg(this, privatekey);
   }

   public sprktg spr_u253E__u21A1_/* $VF was: spr┾↡ */(String s) {
      this.spr_u2026_ = new sprcyg(new sprxil(s));
      this.spr_u201D_ = new sprvah(this.spr_u2026_);
      return this;
   }

   public sprktg spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u203C_ = new sprcyg(new sprkhi(provider));
      this.spr_u2018_.spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(provider);
      this.spr_u2026_ = this.spr_u203C_;
      this.spr_u201D_ = new sprvah(this.spr_u2026_);
      return this;
   }

   public sprktg() {
      this.spr_u2026_ = new sprcyg(new sprrul());
      this.spr_u201D_ = new sprvah(this.spr_u2026_);
      this.spr_u2018_ = new sprjzg();
      this.spr_u2020_ = new sprmwg();
   }

   public sprktg spr_u252A__u21A0_/* $VF was: spr┪↠ */(Provider provider) {
      this.spr_u2026_ = new sprcyg(new sprkhi(provider));
      this.spr_u201D_ = new sprvah(this.spr_u2026_);
      return this;
   }

   public sprktg spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u203C_ = new sprcyg(new sprxil(s));
      this.spr_u2018_.spr_u253B__u2042_/* $VF was: spr┻⁂ */(s);
      this.spr_u2026_ = this.spr_u203C_;
      this.spr_u201D_ = new sprvah(this.spr_u2026_);
      return this;
   }

   public sprti spr_u253C__u2326_/* $VF was: spr┼⌦ */(sprmah sprmah) {
      return new sprqsg(this, sprmah);
   }

   public static sprvah spr_u250C__u2326_(sprktg arg0) {
      return arg0.spr_u201D_;
   }

   public static /* synthetic */ int spr_u2523__u2326_(sprktg arg0, PrivateKey arg1) {
        return arg0.spr_u2102__u2326_(arg1);
    }

   public static /* synthetic */ sprcyg spr_u2522__u2326_(sprktg arg0) {
        return arg0.spr_u2026_;
    }

   public static byte[] spr_u2521__u2326_(com.spire.presentation.packages.sprktg arg0, int arg1, java.security.PrivateKey arg2, int arg3, byte[][] arg4) throws com.spire.presentation.packages.sprtqg {
      byte[] recoveredValue0 = arg0.spr_u25A6__u2326_((int)(arg1), (java.security.PrivateKey)(arg2), (int)(arg3), (byte[][])(arg4));
      return (byte[])(recoveredValue0);
   }

   public static /* synthetic */ sprjzg spr_u251F__u2326_(sprktg arg0) {
        return arg0.spr_u2018_;
    }

   public static byte[] spr_u2536__u2326_(com.spire.presentation.packages.sprktg arg0, com.spire.presentation.packages.sprjzg arg1, com.spire.presentation.packages.sprmah arg2, byte[][] arg3) throws com.spire.presentation.packages.sprtqg {
      byte[] recoveredValue0 = arg0.spr_u21C6__u232B_((com.spire.presentation.packages.sprjzg)(arg1), (com.spire.presentation.packages.sprmah)(arg2), (byte[][])(arg3));
      return recoveredValue0;
   }

   private int spr_u2102__u2326_(java.security.PrivateKey arg0) {
      boolean recoveredValue0 = (arg0 instanceof javax.crypto.interfaces.DHKey);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         boolean recoveredValue1 = (arg0 instanceof java.security.interfaces.RSAKey);
         if ((recoveredValue1 ? 1 : 0) == 0) {
            return (int)(-1);
         } else {
            java.security.interfaces.RSAKey recoveredValue2 = (java.security.interfaces.RSAKey)(arg0);
            java.security.interfaces.RSAKey recoveredValue3 = recoveredValue2;
            java.math.BigInteger recoveredValue4 = ((java.security.interfaces.RSAKey)(recoveredValue2)).getModulus();
            int recoveredValue5 = ((java.math.BigInteger)(recoveredValue4)).bitLength();
            int recoveredValue6 = (recoveredValue5 + 7);
            int recoveredValue7 = (recoveredValue6 / 8);
            return (int)(recoveredValue7);
         }
      } else {
         javax.crypto.interfaces.DHKey recoveredValue8 = (javax.crypto.interfaces.DHKey)(arg0);
         javax.crypto.interfaces.DHKey recoveredValue9 = recoveredValue8;
         javax.crypto.spec.DHParameterSpec recoveredValue10 = ((javax.crypto.interfaces.DHKey)(recoveredValue8)).getParams();
         java.math.BigInteger recoveredValue11 = ((javax.crypto.spec.DHParameterSpec)(recoveredValue10)).getP();
         int recoveredValue12 = ((java.math.BigInteger)(recoveredValue11)).bitLength();
         int recoveredValue13 = (recoveredValue12 + 7);
         int recoveredValue14 = (recoveredValue13 / 8);
         return (int)(recoveredValue14);
      }
   }

   private byte[] spr_u21C6__u232B_(com.spire.presentation.packages.sprjzg arg0, com.spire.presentation.packages.sprmah arg1, byte[][] arg2) throws com.spire.presentation.packages.sprtqg {
      com.spire.presentation.packages.sprifm recoveredValue0 = ((com.spire.presentation.packages.sprmah)(arg1)).spr_u2504__u2326_();
      com.spire.presentation.packages.sprifm recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprar recoveredValue2 = ((com.spire.presentation.packages.sprifm)(recoveredValue0)).spr_u2447_();
      com.spire.presentation.packages.sprvdm recoveredValue3 = (com.spire.presentation.packages.sprvdm)((java.lang.Object)(recoveredValue2));
      com.spire.presentation.packages.sprvdm recoveredValue4 = recoveredValue3;
      byte[] recoveredValue5 = arg2[0];
      byte[] recoveredValue6 = recoveredValue5;
      byte recoveredValue7 = recoveredValue5[0];
      int recoveredValue8 = (recoveredValue7 & 255);
      int recoveredValue9 = (recoveredValue8 << 8);
      byte recoveredValue10 = recoveredValue6[1];
      int recoveredValue11 = (recoveredValue10 & 255);
      int recoveredValue12 = (recoveredValue9 + recoveredValue11);
      int recoveredValue13 = (recoveredValue12 + 7);
      int recoveredValue14 = (recoveredValue13 / 8);
      int recoveredValue15 = recoveredValue14;
      int recoveredValue16 = (2 + recoveredValue15);
      int recoveredValue17 = (recoveredValue16 + 1);
      int recoveredValue18 = recoveredValue6.length;
      if (!(recoveredValue17 <= recoveredValue18)) {
         com.spire.presentation.packages.sprtqg recoveredValue22 = new com.spire.presentation.packages.sprtqg((java.lang.String)((com.spire.presentation.packages.sprvjn.spr_u2156__u201C_((java.lang.String)(("0P6Q1[1\u001e9[;Y!VuQ JuQ3\u001e'_;Y0"))))));
         throw recoveredValue22;
      }
      byte[] recoveredValue23 = new byte[recoveredValue15];
      byte[] recoveredValue24 = recoveredValue23;
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue6), (int)(2), (java.lang.Object)(recoveredValue24), (int)(0), (int)(recoveredValue15));
      int recoveredValue25 = (recoveredValue15 + 2);
      byte recoveredValue26 = recoveredValue6[recoveredValue25];
      int recoveredValue27 = (recoveredValue26 & 255);
      int recoveredValue28 = recoveredValue27;
      int recoveredValue29 = (2 + recoveredValue15);
      int recoveredValue30 = (recoveredValue29 + 1);
      int recoveredValue31 = (recoveredValue30 + recoveredValue28);
      int recoveredValue32 = recoveredValue6.length;
      if (!(recoveredValue31 <= recoveredValue32)) {
         com.spire.presentation.packages.sprtqg recoveredValue36 = new com.spire.presentation.packages.sprtqg((java.lang.String)((com.spire.presentation.packages.sprdfj.spr_u2156__u201C_((java.lang.String)(("6t0u7\u007f7:?\u007f=}'rsu&nsu5:!{=}6"))))));
         throw recoveredValue36;
      }
      byte[] recoveredValue37 = new byte[recoveredValue28];
      byte[] recoveredValue38 = recoveredValue37;
      int recoveredValue39 = (2 + recoveredValue15);
      int recoveredValue40 = (recoveredValue39 + 1);
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue6), (int)(recoveredValue40), (java.lang.Object)(recoveredValue38), (int)(0), (int)(recoveredValue28));
      try {
         com.spire.presentation.packages.sprlem recoveredValue41 = ((com.spire.presentation.packages.sprvdm)(recoveredValue4)).spr_u3027__u2476_();
         com.spire.presentation.packages.sprlem recoveredValue42 = com.spire.presentation.packages.sprhrm.spr_u203C_;
         boolean recoveredValue43 = ((com.spire.presentation.packages.sprlem)(recoveredValue41)).spr_u2327__u222E_((com.spire.presentation.packages.sprxgf)(recoveredValue42));
         if ((recoveredValue43 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprlem recoveredValue44 = ((com.spire.presentation.packages.sprvdm)(recoveredValue4)).spr_u3027__u2476_();
            com.spire.presentation.packages.sprzkl recoveredValue45 = com.spire.presentation.packages.sprnhm.spr_u2539__u244A_((com.spire.presentation.packages.sprlem)(recoveredValue44));
            com.spire.presentation.packages.sprzkl recoveredValue46 = recoveredValue45;
            com.spire.presentation.packages.sprgxh recoveredValue47 = ((com.spire.presentation.packages.sprzkl)(recoveredValue45)).spr_u00AC__u203C_();
            com.spire.presentation.packages.spreuh recoveredValue48 = ((com.spire.presentation.packages.sprgxh)(recoveredValue47)).spr_u322B__u20E1__u203C_((byte[])(recoveredValue24));
            com.spire.presentation.packages.spreuh recoveredValue49 = recoveredValue48;
            com.spire.presentation.packages.sprcyg recoveredValue50 = ((com.spire.presentation.packages.sprktg)(this)).spr_u203C_;
            java.lang.String recoveredValue51 = com.spire.presentation.packages.sprcwg.spr_u251B__u2326_((com.spire.presentation.packages.sprifm)(recoveredValue1));
            javax.crypto.KeyAgreement recoveredValue52 = ((com.spire.presentation.packages.sprcyg)(recoveredValue50)).spr_uFEFF__u2014__uFEFF__u2014_((java.lang.String)(recoveredValue51));
            javax.crypto.KeyAgreement recoveredValue53 = recoveredValue52;
            com.spire.presentation.packages.sprvbh recoveredValue65 = new com.spire.presentation.packages.sprvbh((com.spire.presentation.packages.sprifm)((new com.spire.presentation.packages.sprifm((int)(18), (java.util.Date)((new java.util.Date())), (com.spire.presentation.packages.sprar)((new com.spire.presentation.packages.sprvdm((com.spire.presentation.packages.sprlem)((((com.spire.presentation.packages.sprvdm)(recoveredValue4)).spr_u3027__u2476_())), (com.spire.presentation.packages.spreuh)(recoveredValue49), (int)((((com.spire.presentation.packages.sprvdm)(recoveredValue4)).spr_u2541__u2013_())), (int)((((com.spire.presentation.packages.sprvdm)(recoveredValue4)).spr_u2019__u2476_())))))))), (com.spire.presentation.packages.sprrk)((((com.spire.presentation.packages.sprktg)(this)).spr_u2020_)));
            java.security.PublicKey recoveredValue66 = ((com.spire.presentation.packages.sprjzg)(arg0)).spr_u2527__u2326_((com.spire.presentation.packages.sprvbh)(recoveredValue65));
            java.security.PublicKey recoveredValue67 = recoveredValue66;
            com.spire.presentation.packages.sprmwg recoveredValue68 = ((com.spire.presentation.packages.sprktg)(this)).spr_u2020_;
            byte[] recoveredValue69 = com.spire.presentation.packages.sprcwg.spr_u233B__u232B_((com.spire.presentation.packages.sprifm)(recoveredValue1), (com.spire.presentation.packages.sprrk)(recoveredValue68));
            byte[] recoveredValue70 = recoveredValue69;
            java.security.PrivateKey recoveredValue71 = ((com.spire.presentation.packages.sprjzg)(arg0)).spr_u258F__u2326_((com.spire.presentation.packages.sprmah)(arg1));
            java.security.PrivateKey recoveredValue72 = recoveredValue71;
            com.spire.presentation.packages.sprobi recoveredValue74 = new com.spire.presentation.packages.sprobi((byte[])(recoveredValue70));
            ((javax.crypto.KeyAgreement)(recoveredValue53)).init((java.security.Key)(recoveredValue72), (java.security.spec.AlgorithmParameterSpec)(recoveredValue74));
            java.security.Key recoveredValue75 = ((javax.crypto.KeyAgreement)(recoveredValue53)).doPhase((java.security.Key)(recoveredValue67), (boolean)(((1 & 1) != 0)));
            byte recoveredValue76 = ((com.spire.presentation.packages.sprvdm)(recoveredValue4)).spr_u2019__u2476_();
            com.spire.presentation.packages.sprlem recoveredValue77 = com.spire.presentation.packages.sprcwg.spr_u257D__u2326_((int)(recoveredValue76));
            java.lang.String recoveredValue78 = ((com.spire.presentation.packages.sprlem)(recoveredValue77)).spr_u2539__u2018_();
            javax.crypto.SecretKey recoveredValue79 = ((javax.crypto.KeyAgreement)(recoveredValue53)).generateSecret((java.lang.String)(recoveredValue78));
            javax.crypto.SecretKey recoveredValue80 = recoveredValue79;
            com.spire.presentation.packages.sprcyg recoveredValue81 = ((com.spire.presentation.packages.sprktg)(this)).spr_u203C_;
            byte recoveredValue82 = ((com.spire.presentation.packages.sprvdm)(recoveredValue4)).spr_u2019__u2476_();
            javax.crypto.Cipher recoveredValue83 = ((com.spire.presentation.packages.sprcyg)(recoveredValue81)).spr_u2591__u2326_((int)(recoveredValue82));
            javax.crypto.Cipher recoveredValue84 = recoveredValue83;
            ((javax.crypto.Cipher)(recoveredValue83)).init((int)(4), (java.security.Key)(recoveredValue80));
            java.lang.String recoveredValue85 = "\u0006[&M<Q;";
            java.lang.String recoveredValue86 = com.spire.presentation.packages.sprvjn.spr_u2156__u201C_((java.lang.String)(recoveredValue85));
            java.security.Key recoveredValue87 = ((javax.crypto.Cipher)(recoveredValue84)).unwrap((byte[])(recoveredValue38), (java.lang.String)(recoveredValue86), (int)(3));
            byte[] recoveredValue88 = ((java.security.Key)(recoveredValue87)).getEncoded();
            byte[] recoveredValue89 = com.spire.presentation.packages.sproah.spr_u2530__u2326_((byte[])(recoveredValue88));
            return (byte[])(recoveredValue89);
         } else {
            com.spire.presentation.packages.sprcyg recoveredValue90 = ((com.spire.presentation.packages.sprktg)(this)).spr_u203C_;
            java.lang.String recoveredValue91 = com.spire.presentation.packages.sprcwg.spr_u2555__u2326_((com.spire.presentation.packages.sprifm)(recoveredValue1));
            javax.crypto.KeyAgreement recoveredValue92 = ((com.spire.presentation.packages.sprcyg)(recoveredValue90)).spr_uFEFF__u2014__uFEFF__u2014_((java.lang.String)(recoveredValue91));
            javax.crypto.KeyAgreement recoveredValue93 = recoveredValue92;
            com.spire.presentation.packages.sprcyg recoveredValue94 = ((com.spire.presentation.packages.sprktg)(this)).spr_u203C_;
            java.lang.String recoveredValue95 = "\rz\u001d";
            java.lang.String recoveredValue96 = com.spire.presentation.packages.sprvjn.spr_u2156__u201C_((java.lang.String)(recoveredValue95));
            java.security.KeyFactory recoveredValue97 = ((com.spire.presentation.packages.sprcyg)(recoveredValue94)).spr_u2158_((java.lang.String)(recoveredValue96));
            java.security.KeyFactory recoveredValue98 = recoveredValue97;
            int recoveredValue99 = recoveredValue24.length;
            if (recoveredValue99 != 33) {
               java.lang.IllegalArgumentException recoveredValue103 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprdfj.spr_u2156__u201C_((java.lang.String)(("\u001at%{?s7:\u0010o!l6(f/b#sj&x?s0:8\u007f*"))))));
               throw recoveredValue103;
            } else {
               byte recoveredValue104 = recoveredValue24[0];
               if (!(64 == recoveredValue104)) {
                  java.lang.IllegalArgumentException recoveredValue108 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprdfj.spr_u2156__u201C_((java.lang.String)(("\u001at%{?s7:\u0010o!l6(f/b#sj&x?s0:8\u007f*"))))));
                  throw recoveredValue108;
               }
               java.security.spec.X509EncodedKeySpec recoveredValue118 = new java.security.spec.X509EncodedKeySpec((byte[])((((com.spire.presentation.packages.sprvhm)((new com.spire.presentation.packages.sprvhm((com.spire.presentation.packages.sprddm)((new com.spire.presentation.packages.sprddm((com.spire.presentation.packages.sprlem)((com.spire.presentation.packages.sprtu.spr_u201D_))))), (byte[])((com.spire.presentation.packages.sproze.spr_u25A7__u201D_((byte[])(recoveredValue24), (int)(1), (int)((recoveredValue24.length))))))))).spr_u2018_())));
               java.security.PublicKey recoveredValue119 = ((java.security.KeyFactory)(recoveredValue98)).generatePublic((java.security.spec.KeySpec)(recoveredValue118));
               java.security.PublicKey recoveredValue120 = recoveredValue119;
               com.spire.presentation.packages.sprmwg recoveredValue121 = ((com.spire.presentation.packages.sprktg)(this)).spr_u2020_;
               byte[] recoveredValue122 = com.spire.presentation.packages.sprcwg.spr_u233B__u232B_((com.spire.presentation.packages.sprifm)(recoveredValue1), (com.spire.presentation.packages.sprrk)(recoveredValue121));
               byte[] recoveredValue123 = recoveredValue122;
               java.security.PrivateKey recoveredValue124 = ((com.spire.presentation.packages.sprjzg)(arg0)).spr_u258F__u2326_((com.spire.presentation.packages.sprmah)(arg1));
               java.security.PrivateKey recoveredValue125 = recoveredValue124;
               com.spire.presentation.packages.sprobi recoveredValue127 = new com.spire.presentation.packages.sprobi((byte[])(recoveredValue123));
               ((javax.crypto.KeyAgreement)(recoveredValue93)).init((java.security.Key)(recoveredValue125), (java.security.spec.AlgorithmParameterSpec)(recoveredValue127));
               java.security.Key recoveredValue128 = ((javax.crypto.KeyAgreement)(recoveredValue93)).doPhase((java.security.Key)(recoveredValue120), (boolean)(((1 & 1) != 0)));
               byte recoveredValue129 = ((com.spire.presentation.packages.sprvdm)(recoveredValue4)).spr_u2019__u2476_();
               com.spire.presentation.packages.sprlem recoveredValue130 = com.spire.presentation.packages.sprcwg.spr_u257D__u2326_((int)(recoveredValue129));
               java.lang.String recoveredValue131 = ((com.spire.presentation.packages.sprlem)(recoveredValue130)).spr_u2539__u2018_();
               javax.crypto.SecretKey recoveredValue132 = ((javax.crypto.KeyAgreement)(recoveredValue93)).generateSecret((java.lang.String)(recoveredValue131));
               javax.crypto.SecretKey recoveredValue133 = recoveredValue132;
               com.spire.presentation.packages.sprcyg recoveredValue134 = ((com.spire.presentation.packages.sprktg)(this)).spr_u203C_;
               byte recoveredValue135 = ((com.spire.presentation.packages.sprvdm)(recoveredValue4)).spr_u2019__u2476_();
               javax.crypto.Cipher recoveredValue136 = ((com.spire.presentation.packages.sprcyg)(recoveredValue134)).spr_u2591__u2326_((int)(recoveredValue135));
               javax.crypto.Cipher recoveredValue137 = recoveredValue136;
               ((javax.crypto.Cipher)(recoveredValue136)).init((int)(4), (java.security.Key)(recoveredValue133));
               java.lang.String recoveredValue138 = "\u0006[&M<Q;";
               java.lang.String recoveredValue139 = com.spire.presentation.packages.sprvjn.spr_u2156__u201C_((java.lang.String)(recoveredValue138));
               java.security.Key recoveredValue140 = ((javax.crypto.Cipher)(recoveredValue137)).unwrap((byte[])(recoveredValue38), (java.lang.String)(recoveredValue139), (int)(3));
               byte[] recoveredValue141 = ((java.security.Key)(recoveredValue140)).getEncoded();
               byte[] recoveredValue142 = com.spire.presentation.packages.sproah.spr_u2530__u2326_((byte[])(recoveredValue141));
               return (byte[])(recoveredValue142);
            }
         }
      } catch (java.security.InvalidKeyException recoveredValue143) {
         com.spire.presentation.packages.sprtqg recoveredValue147 = new com.spire.presentation.packages.sprtqg((java.lang.String)((com.spire.presentation.packages.sprdfj.spr_u2156__u201C_((java.lang.String)(("6h!u!: \u007f'n:t4:2i*w>\u007f'h:ysy:j;\u007f!"))))), (java.lang.Exception)(recoveredValue143));
         throw recoveredValue147;
      } catch (java.security.NoSuchAlgorithmException recoveredValue148) {
         com.spire.presentation.packages.sprtqg recoveredValue152 = new com.spire.presentation.packages.sprtqg((java.lang.String)((com.spire.presentation.packages.sprvjn.spr_u2156__u201C_((java.lang.String)(("0L'Q'\u001e&[!J<P2\u001e4M,S8[!L<]u]<N=['"))))), (java.lang.Exception)(recoveredValue148));
         throw recoveredValue152;
      } catch (java.security.InvalidAlgorithmParameterException recoveredValue153) {
         com.spire.presentation.packages.sprtqg recoveredValue157 = new com.spire.presentation.packages.sprtqg((java.lang.String)((com.spire.presentation.packages.sprdfj.spr_u2156__u201C_((java.lang.String)(("6h!u!: \u007f'n:t4:2i*w>\u007f'h:ysy:j;\u007f!"))))), (java.lang.Exception)(recoveredValue153));
         throw recoveredValue157;
      } catch (java.security.GeneralSecurityException recoveredValue158) {
         com.spire.presentation.packages.sprtqg recoveredValue162 = new com.spire.presentation.packages.sprtqg((java.lang.String)((com.spire.presentation.packages.sprvjn.spr_u2156__u201C_((java.lang.String)(("0L'Q'\u001e&[!J<P2\u001e4M,S8[!L<]u]<N=['"))))), (java.lang.Exception)(recoveredValue158));
         throw recoveredValue162;
      } catch (java.io.IOException recoveredValue163) {
         com.spire.presentation.packages.sprtqg recoveredValue167 = new com.spire.presentation.packages.sprtqg((java.lang.String)((com.spire.presentation.packages.sprdfj.spr_u2156__u201C_((java.lang.String)(("6h!u!: \u007f'n:t4:2i*w>\u007f'h:ysy:j;\u007f!"))))), (java.lang.Exception)(recoveredValue163));
         throw recoveredValue167;
      }
   }

   private byte[] spr_u25A6__u2326_(int arg0, java.security.PrivateKey arg1, int arg2, byte[][] arg3) throws com.spire.presentation.packages.sprtqg {
      com.spire.presentation.packages.sprcyg recoveredValue0 = ((com.spire.presentation.packages.sprktg)(this)).spr_u203C_;
      javax.crypto.Cipher recoveredValue1 = ((com.spire.presentation.packages.sprcyg)(recoveredValue0)).spr_u2515__u2326_((int)(arg0));
      javax.crypto.Cipher recoveredValue2 = recoveredValue1;
      tryExitrecoveredValue3: {
try {
         ((javax.crypto.Cipher)(recoveredValue2)).init((int)(2), (java.security.Key)(arg1));
         
         break tryExitrecoveredValue3;
      } catch (java.security.InvalidKeyException recoveredValue5) {
         com.spire.presentation.packages.sprtqg recoveredValue9 = new com.spire.presentation.packages.sprtqg((java.lang.String)((com.spire.presentation.packages.sprvjn.spr_u2156__u201C_((java.lang.String)(("0L'Q'\u001e&[!J<P2\u001e4M,S8[!L<]u]<N=['"))))), (java.lang.Exception)(recoveredValue5));
         throw recoveredValue9;
      }
      }
      if (arg0 == 2) {
         byte[] recoveredValue10 = arg3[0];
         this.spr_u252C__u2326_((javax.crypto.Cipher)(recoveredValue2), (int)(arg2), (byte[])(recoveredValue10));
         try {
            byte[] recoveredValue11 = ((javax.crypto.Cipher)(recoveredValue2)).doFinal();
            return (byte[])(recoveredValue11);
         } catch (java.lang.Exception recoveredValue12) {
            com.spire.presentation.packages.sprtqg recoveredValue16 = new com.spire.presentation.packages.sprtqg((java.lang.String)((com.spire.presentation.packages.sprdfj.spr_u2156__u201C_((java.lang.String)(("6b0\u007f#n:u=:7\u007f0h*j's=}si6i s<ts~2n2"))))), (java.lang.Exception)(recoveredValue12));
            throw recoveredValue16;
         }
      } else {
         if (arg0 != 1) {
            byte[] recoveredValue17 = arg3[0];
            this.spr_u252C__u2326_((javax.crypto.Cipher)(recoveredValue2), (int)(arg2), (byte[])(recoveredValue17));
            byte[] recoveredValue18 = arg3[1];
            this.spr_u252C__u2326_((javax.crypto.Cipher)(recoveredValue2), (int)(arg2), (byte[])(recoveredValue18));
            try {
               byte[] recoveredValue19 = ((javax.crypto.Cipher)(recoveredValue2)).doFinal();
               return (byte[])(recoveredValue19);
            } catch (java.lang.Exception recoveredValue20) {
               com.spire.presentation.packages.sprtqg recoveredValue24 = new com.spire.presentation.packages.sprtqg((java.lang.String)((com.spire.presentation.packages.sprdfj.spr_u2156__u201C_((java.lang.String)(("6b0\u007f#n:u=:7\u007f0h*j's=}si6i s<ts~2n2"))))), (java.lang.Exception)(recoveredValue20));
               throw recoveredValue24;
            }
         } else {
            byte[] recoveredValue25 = arg3[0];
            this.spr_u252C__u2326_((javax.crypto.Cipher)(recoveredValue2), (int)(arg2), (byte[])(recoveredValue25));
            try {
               byte[] recoveredValue26 = ((javax.crypto.Cipher)(recoveredValue2)).doFinal();
               return (byte[])(recoveredValue26);
            } catch (java.lang.Exception recoveredValue27) {
               com.spire.presentation.packages.sprtqg recoveredValue31 = new com.spire.presentation.packages.sprtqg((java.lang.String)((com.spire.presentation.packages.sprdfj.spr_u2156__u201C_((java.lang.String)(("6b0\u007f#n:u=:7\u007f0h*j's=}si6i s<ts~2n2"))))), (java.lang.Exception)(recoveredValue27));
               throw recoveredValue31;
            }
         }
      }
   }

   private void spr_u252C__u2326_(javax.crypto.Cipher arg0, int arg1, byte[] arg2) {
      if (!(arg1 <= 0)) {
         int recoveredValue0 = arg2.length;
         int recoveredValue1 = (recoveredValue0 - 2);
         if (!(recoveredValue1 <= arg1)) {
            int recoveredValue2 = arg2.length;
            int recoveredValue3 = (recoveredValue2 - 3);
            byte[] recoveredValue4 = ((javax.crypto.Cipher)(arg0)).update((byte[])(arg2), (int)(3), (int)(recoveredValue3));
            return;
         }
         int recoveredValue5 = arg2.length;
         int recoveredValue6 = (recoveredValue5 - 2);
         if (arg1 <= recoveredValue6) {
            int recoveredValue7 = arg2.length;
            int recoveredValue8 = (recoveredValue7 - 2);
            byte[] recoveredValue9 = ((javax.crypto.Cipher)(arg0)).update((byte[])(arg2), (int)(2), (int)(recoveredValue8));
            return;
         } else {
            int recoveredValue10 = arg2.length;
            int recoveredValue11 = (recoveredValue10 - 2);
            int recoveredValue12 = (arg1 - recoveredValue11);
            byte[] recoveredValue13 = new byte[recoveredValue12];
            byte[] recoveredValue14 = ((javax.crypto.Cipher)(arg0)).update((byte[])(recoveredValue13));
            int recoveredValue15 = arg2.length;
            int recoveredValue16 = (recoveredValue15 - 2);
            byte[] recoveredValue17 = ((javax.crypto.Cipher)(arg0)).update((byte[])(arg2), (int)(2), (int)(recoveredValue16));
            return;
         }
      }
      int recoveredValue18 = arg2.length;
      int recoveredValue19 = (recoveredValue18 - 2);
      byte[] recoveredValue20 = ((javax.crypto.Cipher)(arg0)).update((byte[])(arg2), (int)(2), (int)(recoveredValue19));
      return;
   }
}
