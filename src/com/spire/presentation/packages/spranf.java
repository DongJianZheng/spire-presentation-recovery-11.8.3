package com.spire.presentation.packages;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.KeySpec;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.HashSet;
import java.util.Set;

public class spranf extends sprpqf {
   private static final Set<sprlem> spr_u2031_ = new HashSet<>();

   @Override
   public PublicKey spr_u203C__uFEFF__u2014_/* $VF was: spr‼﻿— */(sprvhm sprvhm) throws IOException {
      return new sprcnf(sprvhm);
   }

   public spranf(sprlem sprlem) {
      super(sprlem);
   }

   static {
      spr_u2031_.add(sprjv.spr_u2525_);
      spr_u2031_.add(sprjv.spr_u252B__uFEFF__u2014_);
      spr_u2031_.add(sprjv.spr_u2023__uFEFF__u2014_);
      spr_u2031_.add(sprjv.spr_u21AE_);
      spr_u2031_.add(sprjv.spr_u2502_);
      spr_u2031_.add(sprjv.spr_u2578_);
   }

   @Override
   public PrivateKey spr_u2327__uFEFF__u2014_/* $VF was: spr⌧﻿— */(sprcom sprcom) throws IOException {
      return new sprosf(sprcom);
   }

   @Override
   public final KeySpec engineGetKeySpec(Key key, Class oclass) throws InvalidKeySpecException {
      if (key instanceof sprosf) {
         if (PKCS8EncodedKeySpec.class.isAssignableFrom(oclass)) {
            return new PKCS8EncodedKeySpec(key.getEncoded());
         }
      } else {
         if (!(key instanceof sprcnf)) {
            throw new InvalidKeySpecException(
               new StringBuilder()
                  .insert(0, sprdyg.spr_u2156__u201C_/* $VF was: spr⅖“ */("e\u001cC\u0007@\u0002_\u0000D\u0017TR[\u0017IRD\u000b@\u0017\nR"))
                  .append(key.getClass())
                  .append(".")
                  .toString()
            );
         }

         if (X509EncodedKeySpec.class.isAssignableFrom(oclass)) {
            return new X509EncodedKeySpec(key.getEncoded());
         }
      }

      throw new InvalidKeySpecException(
         new StringBuilder()
            .insert(0, spropca.spr_u2156__u201C_/* $VF was: spr⅖“ */("$5\u001a5\u001e,\u001f{\u001a>\b{\u0002+\u00148\u0018=\u00188\u0010/\u00184\u001faQ"))
            .append(oclass)
            .append(".")
            .toString()
      );
   }

   @Override
   public final Key engineTranslateKey(Key key) throws InvalidKeyException {
      if (!(key instanceof sprosf) && !(key instanceof sprcnf)) {
         throw new InvalidKeyException(sprdyg.spr_u2156__u201C_/* $VF was: spr⅖“ */("e\u001cC\u0007@\u0002_\u0000D\u0017TR[\u0017IRD\u000b@\u0017"));
      } else {
         return key;
      }
   }

   public spranf() {
      super(spr_u2031_);
   }
}
