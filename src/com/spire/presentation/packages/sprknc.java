package com.spire.presentation.packages;

import java.security.Key;
import java.security.KeyFactorySpi;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;

public abstract class sprknc extends KeyFactorySpi implements sprj {
   @Override
   public KeySpec engineGetKeySpec(Key key, Class oclass) throws InvalidKeySpecException {
      if (oclass.isAssignableFrom(PKCS8EncodedKeySpec.class) && key.getFormat().equals(sprosda.spr_u2156__u201C_/* $VF was: spr⅖“ */("[wHo(\u0004"))) {
         return new PKCS8EncodedKeySpec(key.getEncoded());
      } else if (oclass.isAssignableFrom(X509EncodedKeySpec.class) && key.getFormat().equals(sprshha.spr_u2156__u201C_/* $VF was: spr⅖“ */("tk\u0019u\u0015"))) {
         return new X509EncodedKeySpec(key.getEncoded());
      } else {
         throw new InvalidKeySpecException(
            new StringBuilder()
               .insert(0, sprosda.spr_u2156__u201C_/* $VF was: spr⅖“ */("eS\u007f\u001cbQ{PnQnR\u007fYo\u001crY\u007f\u001c"))
               .append(key)
               .append(" ")
               .append(oclass)
               .toString()
         );
      }
   }

   @Override
   public PrivateKey engineGeneratePrivate(KeySpec keyspec) throws InvalidKeySpecException {
      if (keyspec instanceof PKCS8EncodedKeySpec) {
         try {
            return this.spr_u2328_/* $VF was: spr⌨ */(sprmke.spr_u2531__u201C_/* $VF was: spr┱“ */(((PKCS8EncodedKeySpec)keyspec).getEncoded()));
         } catch (Exception exception) {
            throw new InvalidKeySpecException(sprshha.spr_u2156__u201C_/* $VF was: spr⅖“ */("I+O*H HeG Ue_5I&\f+C1\f7I&C\"B,_ H"));
         }
      } else {
         throw new InvalidKeySpecException(sprosda.spr_u2156__u201C_/* $VF was: spr⅖“ */("WnE+O{Yh\u001ceS\u007f\u001cyYhSlRbOnX"));
      }
   }

   @Override
   public PublicKey engineGeneratePublic(KeySpec keyspec) throws InvalidKeySpecException {
      if (keyspec instanceof X509EncodedKeySpec) {
         try {
            return this.spr_u233B_/* $VF was: spr⌻ */(sprdce.spr_u2531__u201C_/* $VF was: spr┱“ */(((X509EncodedKeySpec)keyspec).getEncoded()));
         } catch (Exception exception) {
            throw new InvalidKeySpecException(sprshha.spr_u2156__u201C_/* $VF was: spr⅖“ */("I+O*H HeG Ue_5I&\f+C1\f7I&C\"B,_ H"));
         }
      } else {
         throw new InvalidKeySpecException(sprosda.spr_u2156__u201C_/* $VF was: spr⅖“ */("WnE+O{Yh\u001ceS\u007f\u001cyYhSlRbOnX"));
      }
   }
}
