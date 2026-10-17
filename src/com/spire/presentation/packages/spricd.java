package com.spire.presentation.packages;


import com.spire.presentation.packages.spravc;
import com.spire.presentation.packages.sprbyc;
import com.spire.presentation.packages.sprchm;
import com.spire.presentation.packages.sprdc;
import com.spire.presentation.packages.sprgke;
import com.spire.presentation.packages.spriad;
import com.spire.presentation.packages.sprkkb;
import com.spire.presentation.packages.sprlpb;
import com.spire.presentation.packages.sprmg;
import com.spire.presentation.packages.sprmwc;
import com.spire.presentation.packages.sprnkp;
import com.spire.presentation.packages.sprpib;
import com.spire.presentation.packages.sprrlb;
import com.spire.presentation.packages.sprtjb;
import com.spire.presentation.packages.sprtzd;
import com.spire.presentation.packages.sprvae;
import com.spire.presentation.packages.sprvhe;
import java.math.BigInteger;
import java.security.KeyFactory;
import java.security.spec.ECField;
import java.security.spec.EllipticCurve;
import java.security.spec.KeySpec;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.security.PublicKey;
import java.security.interfaces.ECPublicKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.ECFieldFp;
import java.security.spec.ECParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.RSAPublicKeySpec;

public class spricd {
   private sprdc spr_u2031_ = new sprmwc();

   public spricd spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u2031_ = new spravc(provider);
      return this;
   }

   public java.security.PublicKey spr_u2521__u2031_(com.spire.presentation.packages.sprvae arg0) throws com.spire.presentation.packages.spriad, java.security.spec.InvalidKeySpecException {
      com.spire.presentation.packages.sprtzd recoveredValue0 = ((com.spire.presentation.packages.sprvae)(arg0)).spr_u2511__u21C6_();
      com.spire.presentation.packages.sprtzd recoveredValue1 = com.spire.presentation.packages.sprmg.spr_u2022_;
      boolean recoveredValue2 = ((com.spire.presentation.packages.sprtzd)(recoveredValue0)).spr_uFE3B__u21C7_((com.spire.presentation.packages.sprtzd)(recoveredValue1));
      if (!((recoveredValue2 ? 1 : 0) == 0)) {
         com.spire.presentation.packages.sprvhe recoveredValue3 = (com.spire.presentation.packages.sprvhe)((java.lang.Object)(arg0));
         java.security.PublicKey recoveredValue4 = this.spr_u2545__u2022_((com.spire.presentation.packages.sprvhe)(recoveredValue3));
         return (java.security.PublicKey)(recoveredValue4);
      }
      com.spire.presentation.packages.sprgke recoveredValue5 = (com.spire.presentation.packages.sprgke)((java.lang.Object)(arg0));
      com.spire.presentation.packages.sprgke recoveredValue6 = recoveredValue5;
      java.security.spec.RSAPublicKeySpec recoveredValue10 = new java.security.spec.RSAPublicKeySpec((java.math.BigInteger)((((com.spire.presentation.packages.sprgke)(recoveredValue6)).spr_u2542__uFE3B_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprgke)(recoveredValue6)).spr_u2157__uFE34_())));
      java.security.spec.RSAPublicKeySpec recoveredValue11 = recoveredValue10;
      try {
         com.spire.presentation.packages.sprdc recoveredValue12 = ((com.spire.presentation.packages.spricd)(this)).spr_u2031_;
         java.lang.String recoveredValue13 = "RSA";
         java.security.KeyFactory recoveredValue14 = ((com.spire.presentation.packages.sprdc)(recoveredValue12)).spr_u2158_((java.lang.String)(recoveredValue13));
         java.security.KeyFactory recoveredValue15 = recoveredValue14;
         java.security.PublicKey recoveredValue16 = ((java.security.KeyFactory)(recoveredValue14)).generatePublic((java.security.spec.KeySpec)(recoveredValue11));
         return (java.security.PublicKey)(recoveredValue16);
      } catch (java.security.NoSuchProviderException recoveredValue17) {
         com.spire.presentation.packages.spriad recoveredValue27 = new com.spire.presentation.packages.spriad((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprchm.spr_u2156__u201C_((java.lang.String)(("w\u0010z\u001f{\u00054\u0017}\u001fpQd\u0003{\u0007}\u0015q\u0003.Q"))))))))).append((java.lang.String)((((java.security.NoSuchProviderException)(recoveredValue17)).getMessage())))))).toString())), (java.lang.Throwable)(recoveredValue17));
         throw recoveredValue27;
      } catch (java.security.NoSuchAlgorithmException recoveredValue28) {
         com.spire.presentation.packages.spriad recoveredValue38 = new com.spire.presentation.packages.spriad((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprnkp.spr_u2156__u201C_((java.lang.String)(("\u0007\r\n\u0002\u000b\u0018D\n\r\u0002\u0000L\u0005\u0000\u0003\u0003\u0016\u0005\u0010\u0004\tL!/ ?%VD"))))))))).append((java.lang.String)((((java.security.NoSuchAlgorithmException)(recoveredValue28)).getMessage())))))).toString())), (java.lang.Throwable)(recoveredValue28));
         throw recoveredValue38;
      }
   }

   public spricd spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u2031_ = new sprbyc(s);
      return this;
   }

   public sprvae spr_u215D__u2031_/* $VF was: spr⅝‱ */(sprtzd sprtzd, PublicKey publickey) {
      if (publickey instanceof RSAPublicKey) {
         RSAPublicKey rsapublickey = (RSAPublicKey)publickey;
         return new sprgke(sprtzd, rsapublickey.getModulus(), rsapublickey.getPublicExponent());
      } else {
         ECPublicKey ecpublickey;
         ECParameterSpec ecparameterspec = (ecpublickey = (ECPublicKey)publickey).getParams();
         return new sprvhe(
            sprtzd,
            ((ECFieldFp)ecparameterspec.getCurve().getField()).getP(),
            ecparameterspec.getCurve().getA(),
            ecparameterspec.getCurve().getB(),
            spr_u2520__u2022_/* $VF was: spr┠• */(spr_u25A1__u2031_/* $VF was: spr□‱ */(ecparameterspec.getCurve()), ecparameterspec.getGenerator(), false).spr_u2018_/* $VF was: spr‘ */(),
            ecparameterspec.getOrder(),
            spr_u2520__u2022_/* $VF was: spr┠• */(spr_u25A1__u2031_/* $VF was: spr□‱ */(ecparameterspec.getCurve()), ecpublickey.getW(), false).spr_u2018_/* $VF was: spr‘ */(),
            ecparameterspec.getCofactor()
         );
      }
   }

   private static /* synthetic */ sprpib spr_u25A1__u2031_(EllipticCurve arg0) {
        EllipticCurve ellipticCurve = arg0;
        ECField eCField = ellipticCurve.getField();
        BigInteger bigInteger = ellipticCurve.getA();
        BigInteger bigInteger2 = ellipticCurve.getB();
        if (eCField instanceof ECFieldFp) {
            return new sprtjb(((ECFieldFp)eCField).getP(), bigInteger, bigInteger2);
        }
        throw new IllegalStateException(sprchm.spr_u2156__u201C_((String)"z\u001e`Q}\u001cd\u001dq\u001cq\u001f`\u0014pQm\u0014`P5P"));
    }

   private static com.spire.presentation.packages.sprrlb spr_u2520__u2022_(com.spire.presentation.packages.sprpib arg0, java.security.spec.ECPoint arg1, boolean arg2) {
      java.math.BigInteger recoveredValue0 = ((java.security.spec.ECPoint)(arg1)).getAffineX();
      java.math.BigInteger recoveredValue1 = ((java.security.spec.ECPoint)(arg1)).getAffineY();
      com.spire.presentation.packages.sprrlb recoveredValue2 = ((com.spire.presentation.packages.sprpib)(arg0)).spr_u2545__u203C_((java.math.BigInteger)(recoveredValue0), (java.math.BigInteger)(recoveredValue1), (boolean)(arg2));
      return recoveredValue2;
   }

   private java.security.PublicKey spr_u2545__u2022_(com.spire.presentation.packages.sprvhe arg0) throws com.spire.presentation.packages.spriad, java.security.spec.InvalidKeySpecException {
      com.spire.presentation.packages.sprlpb recoveredValue0 = this.spr_u258F__u2031_((com.spire.presentation.packages.sprvhe)(arg0));
      com.spire.presentation.packages.sprlpb recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprpib recoveredValue2 = ((com.spire.presentation.packages.sprlpb)(recoveredValue0)).spr_u00AC__u203C_();
      byte[] recoveredValue3 = ((com.spire.presentation.packages.sprvhe)(arg0)).spr_u2022__u21C6_();
      com.spire.presentation.packages.sprrlb recoveredValue4 = ((com.spire.presentation.packages.sprpib)(recoveredValue2)).spr_u322B__u20E1__u203C_((byte[])(recoveredValue3));
      com.spire.presentation.packages.sprrlb recoveredValue5 = recoveredValue4;
      com.spire.presentation.packages.sprkkb recoveredValue7 = new com.spire.presentation.packages.sprkkb((com.spire.presentation.packages.sprrlb)(recoveredValue5), (com.spire.presentation.packages.sprlpb)(recoveredValue1));
      com.spire.presentation.packages.sprkkb recoveredValue8 = recoveredValue7;
      java.security.KeyFactory recoveredValue38;
      tryExitrecoveredValue9: {
try {
         com.spire.presentation.packages.sprdc recoveredValue10 = ((com.spire.presentation.packages.spricd)(this)).spr_u2031_;
         java.lang.String recoveredValue11 = "!/ ?%";
         java.lang.String recoveredValue12 = com.spire.presentation.packages.sprnkp.spr_u2156__u201C_((java.lang.String)(recoveredValue11));
         java.security.KeyFactory recoveredValue13 = ((com.spire.presentation.packages.sprdc)(recoveredValue10)).spr_u2158_((java.lang.String)(recoveredValue12));
         java.security.KeyFactory recoveredValue14 = recoveredValue13;
         recoveredValue38 = (java.security.KeyFactory)(recoveredValue14);
         break tryExitrecoveredValue9;
      } catch (java.security.NoSuchProviderException recoveredValue16) {
         com.spire.presentation.packages.spriad recoveredValue26 = new com.spire.presentation.packages.spriad((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprchm.spr_u2156__u201C_((java.lang.String)(("w\u0010z\u001f{\u00054\u0017}\u001fpQd\u0003{\u0007}\u0015q\u0003.Q"))))))))).append((java.lang.String)((((java.security.NoSuchProviderException)(recoveredValue16)).getMessage())))))).toString())), (java.lang.Throwable)(recoveredValue16));
         throw recoveredValue26;
      } catch (java.security.NoSuchAlgorithmException recoveredValue27) {
         com.spire.presentation.packages.spriad recoveredValue37 = new com.spire.presentation.packages.spriad((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprnkp.spr_u2156__u201C_((java.lang.String)(("\u0007\r\n\u0002\u000b\u0018D\n\r\u0002\u0000L\u0005\u0000\u0003\u0003\u0016\u0005\u0010\u0004\tL!/ ?%VD"))))))))).append((java.lang.String)((((java.security.NoSuchAlgorithmException)(recoveredValue27)).getMessage())))))).toString())), (java.lang.Throwable)(recoveredValue27));
         throw recoveredValue37;
      }
      }
      java.security.PublicKey recoveredValue39 = ((java.security.KeyFactory)(recoveredValue38)).generatePublic((java.security.spec.KeySpec)(recoveredValue8));
      return (java.security.PublicKey)(recoveredValue39);
   }

   private com.spire.presentation.packages.sprlpb spr_u258F__u2031_(com.spire.presentation.packages.sprvhe arg0) {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprvhe)(arg0)).spr_u2120__u21C7_();
      if (!((recoveredValue0 ? 1 : 0) != 0)) {
         java.lang.IllegalArgumentException recoveredValue4 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprchm.spr_u2156__u201C_((java.lang.String)(("D\u0004v\u001d}\u00124\u001aq\b4\u0015{\u0014gQz\u001e`Qw\u001ez\u0005u\u0018z\u000244WQD\u0010f\u0010y\u0002"))))));
         throw recoveredValue4;
      }
      java.math.BigInteger recoveredValue5 = ((com.spire.presentation.packages.sprvhe)(arg0)).spr_u25A4__u21C7_();
      java.math.BigInteger recoveredValue6 = recoveredValue5;
      com.spire.presentation.packages.sprtjb recoveredValue10 = new com.spire.presentation.packages.sprtjb((java.math.BigInteger)(recoveredValue6), (java.math.BigInteger)((((com.spire.presentation.packages.sprvhe)(arg0)).spr_u322B__u20E1__u21C7_())), (java.math.BigInteger)((((com.spire.presentation.packages.sprvhe)(arg0)).spr_u2539__u21C6_())));
      com.spire.presentation.packages.sprtjb recoveredValue11 = recoveredValue10;
      byte[] recoveredValue12 = ((com.spire.presentation.packages.sprvhe)(arg0)).spr_u2555__u21C7_();
      com.spire.presentation.packages.sprrlb recoveredValue13 = ((com.spire.presentation.packages.sprtjb)(recoveredValue10)).spr_u322B__u20E1__u203C_((byte[])(recoveredValue12));
      com.spire.presentation.packages.sprrlb recoveredValue14 = recoveredValue13;
      java.math.BigInteger recoveredValue15 = ((com.spire.presentation.packages.sprvhe)(arg0)).spr_u2510__u21C6_();
      java.math.BigInteger recoveredValue16 = recoveredValue15;
      java.math.BigInteger recoveredValue17 = ((com.spire.presentation.packages.sprvhe)(arg0)).spr_u250C__u21C7_();
      java.math.BigInteger recoveredValue18 = recoveredValue17;
      com.spire.presentation.packages.sprlpb recoveredValue20 = new com.spire.presentation.packages.sprlpb((com.spire.presentation.packages.sprpib)(recoveredValue11), (com.spire.presentation.packages.sprrlb)(recoveredValue14), (java.math.BigInteger)(recoveredValue16), (java.math.BigInteger)(recoveredValue18));
      return (com.spire.presentation.packages.sprlpb)(recoveredValue20);
   }
}
