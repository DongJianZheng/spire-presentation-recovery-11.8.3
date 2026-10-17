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

public class sprdof extends sprpqf {
   private static final Set<sprlem> spr_u2031_ = new HashSet<>();

   @Override
   public final KeySpec engineGetKeySpec(Key key, Class oclass) throws InvalidKeySpecException {
      if (key instanceof sprsnf) {
         if (PKCS8EncodedKeySpec.class.isAssignableFrom(oclass)) {
            return new PKCS8EncodedKeySpec(key.getEncoded());
         }
      } else {
         if (!(key instanceof spraif)) {
            throw new InvalidKeySpecException(
               new StringBuilder().insert(0, sprnfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("Lfj}ixvzmm}(rm`(mqim#(")).append(key.getClass()).append(".").toString()
            );
         }

         if (X509EncodedKeySpec.class.isAssignableFrom(oclass)) {
            return new X509EncodedKeySpec(key.getEncoded());
         }
      }

      throw new InvalidKeySpecException(
         new StringBuilder()
            .insert(0, sprbnja.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018Z&Z\"C#\u0014&Q4\u0014>D(W$R$W,@$[#\u000em"))
            .append(oclass)
            .append(".")
            .toString()
      );
   }

   @Override
   public final Key engineTranslateKey(Key key) throws InvalidKeyException {
      if (!(key instanceof sprsnf) && !(key instanceof spraif)) {
         throw new InvalidKeyException(sprnfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("Lfj}ixvzmm}(rm`(mqim"));
      } else {
         return key;
      }
   }

   public sprdof() {
      super(spr_u2031_);
   }

   @Override
   public PrivateKey spr_u2327__uFEFF__u2014_/* $VF was: spr⌧﻿— */(sprcom sprcom) throws IOException {
      return new sprsnf(sprcom);
   }

   public sprdof(sprlem sprlem) {
      super(sprlem);
   }

   static {
      spr_u2031_.add(sprjv.spr_u250C__uFEFF__u2014_);
      spr_u2031_.add(sprjv.spr_u2020__uFEFF__u2014_);
      spr_u2031_.add(sprjv.spr_u222B_);
      spr_u2031_.add(sprjv.spr_u224C_);
      spr_u2031_.add(sprjv.spr_uFE3C_);
      spr_u2031_.add(sprjv.spr_uFE3B_);
   }

   @Override
   public PublicKey spr_u203C__uFEFF__u2014_/* $VF was: spr‼﻿— */(sprvhm sprvhm) throws IOException {
      return new spraif(sprvhm);
   }
}
