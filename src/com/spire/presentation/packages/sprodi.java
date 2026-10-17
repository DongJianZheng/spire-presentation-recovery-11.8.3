package com.spire.presentation.packages;

import java.lang.reflect.Constructor;
import java.security.InvalidKeyException;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactorySpi;
import javax.crypto.spec.SecretKeySpec;

public class sprodi extends SecretKeyFactorySpi implements sprjy {
   public sprlem spr_u201D_;
   public String spr_u2031_;

   public sprodi(String s, sprlem sprlem) {
      this.spr_u2031_ = s;
      this.spr_u201D_ = sprlem;
   }

   @Override
   public SecretKey engineGenerateSecret(KeySpec keyspec) throws InvalidKeySpecException {
      if (keyspec instanceof SecretKeySpec) {
         return new SecretKeySpec(((SecretKeySpec)keyspec).getEncoded(), this.spr_u2031_);
      } else {
         throw new InvalidKeySpecException(sprxnc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\bM7B-J%\u0003\nF8p1F\""));
      }
   }

   @Override
   public SecretKey engineTranslateKey(SecretKey secretkey) throws InvalidKeyException {
      if (secretkey == null) {
         throw new InvalidKeyException(sprver.spr_u2156__u201C_/* $VF was: spr⅖“ */(";A)\u0004 E\"E=A$A\"\u00049WpJ%H<"));
      } else if (!secretkey.getAlgorithm().equalsIgnoreCase(this.spr_u2031_)) {
         throw new InvalidKeyException(
            new StringBuilder().insert(0, sprxnc.spr_u2156__u201C_/* $VF was: spr⅖“ */("h$ZaM.WaL'\u00035Z1Fa")).append(this.spr_u2031_).append(".").toString()
         );
      } else {
         return new SecretKeySpec(secretkey.getEncoded(), this.spr_u2031_);
      }
   }

   @Override
   public java.security.spec.KeySpec engineGetKeySpec(javax.crypto.SecretKey arg0, java.lang.Class arg1) throws java.security.spec.InvalidKeySpecException {
      if (!(arg1 != null)) {
         java.security.spec.InvalidKeySpecException recoveredValue3 = new java.security.spec.InvalidKeySpecException((java.lang.String)((com.spire.presentation.packages.sprver.spr_u2156__u201C_((java.lang.String)((";A)w A3\u0004 E\"E=A$A\"\u00049WpJ%H<"))))));
         throw recoveredValue3;
      }
      if (!(arg0 != null)) {
         java.security.spec.InvalidKeySpecException recoveredValue7 = new java.security.spec.InvalidKeySpecException((java.lang.String)((com.spire.presentation.packages.sprxnc.spr_u2156__u201C_((java.lang.String)(("*F8\u00031B3B,F5F3\u0003(PaM4O-"))))));
         throw recoveredValue7;
      }
      java.lang.Class recoveredValue8 = javax.crypto.spec.SecretKeySpec.class;
      boolean recoveredValue9 = ((java.lang.Class)(recoveredValue8)).isAssignableFrom((java.lang.Class)(arg1));
      if (!((recoveredValue9 ? 1 : 0) == 0)) {
         javax.crypto.spec.SecretKeySpec recoveredValue13 = new javax.crypto.spec.SecretKeySpec((byte[])((((javax.crypto.SecretKey)(arg0)).getEncoded())), (java.lang.String)((((com.spire.presentation.packages.sprodi)(this)).spr_u2031_)));
         return (java.security.spec.KeySpec)(recoveredValue13);
      }
      try {
         java.lang.Class[] recoveredValue14 = new java.lang.Class[1];
         java.lang.Class recoveredValue15 = byte[].class;
         ((java.lang.Object[])(recoveredValue14))[0] = recoveredValue15;
         java.lang.Class[] recoveredValue16 = recoveredValue14;
         java.lang.reflect.Constructor recoveredValue17 = ((java.lang.Class)(arg1)).getConstructor((java.lang.Class[])(recoveredValue16));
         java.lang.reflect.Constructor recoveredValue18 = recoveredValue17;
         java.lang.Object[] recoveredValue19 = new java.lang.Object[1];
         java.lang.Object[] recoveredValue20 = recoveredValue19;
         byte[] recoveredValue21 = ((javax.crypto.SecretKey)(arg0)).getEncoded();
         ((java.lang.Object[])(recoveredValue20))[0] = recoveredValue21;
         java.lang.Object recoveredValue22 = ((java.lang.reflect.Constructor)(recoveredValue18)).newInstance((java.lang.Object[])(recoveredValue20));
         java.security.spec.KeySpec recoveredValue23 = (java.security.spec.KeySpec)((java.lang.Object)(recoveredValue22));
         return (java.security.spec.KeySpec)(recoveredValue23);
      } catch (java.lang.Exception recoveredValue24) {
         java.security.spec.InvalidKeySpecException recoveredValue27 = new java.security.spec.InvalidKeySpecException((java.lang.String)((((java.lang.Exception)(recoveredValue24)).toString())));
         throw recoveredValue27;
      }
   }
}
