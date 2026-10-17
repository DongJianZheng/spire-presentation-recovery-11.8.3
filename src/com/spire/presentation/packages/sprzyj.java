package com.spire.presentation.packages;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;

public class sprzyj extends sprclj {
   @Override
   public Key engineTranslateKey(Key key) throws InvalidKeyException {
      try {
         if (key instanceof PrivateKey) {
            return this.spr_u2327__uFEFF__u2014_/* $VF was: spr⌧﻿— */(sprcom.spr_u2531__u201C_/* $VF was: spr┱“ */(key.getEncoded()));
         }

         if (key instanceof PublicKey) {
            return this.spr_u203C__uFEFF__u2014_/* $VF was: spr‼﻿— */(sprvhm.spr_u2531__u201C_/* $VF was: spr┱“ */(key.getEncoded()));
         }
      } catch (IOException ioexception) {
         throw new InvalidKeyException(
            new StringBuilder()
               .insert(0, sprcez.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001eo\f*\u0016e\u0000f\u0011*\u001be\u0001*\u0017oUz\u0014x\u0006o\u00110U"))
               .append(ioexception.getMessage())
               .toString()
         );
      }

      throw new InvalidKeyException(sprwor.spr_u2156__u201C_/* $VF was: spr⅖“ */("P3BvU9OvI3X9\\8R,^2"));
   }

   @Override
   public PrivateKey spr_u2327__uFEFF__u2014_/* $VF was: spr⌧﻿— */(sprcom sprcom) throws IOException {
      return sprlck.spr_u2584__u2022_/* $VF was: spr▄• */().spr_u2327__uFEFF__u2014_/* $VF was: spr⌧﻿— */(sprcom);
   }

   @Override
   public PublicKey spr_u203C__uFEFF__u2014_/* $VF was: spr‼﻿— */(sprvhm sprvhm) throws IOException {
      return sprlck.spr_u2584__u2022_/* $VF was: spr▄• */().spr_u203C__uFEFF__u2014_/* $VF was: spr‼﻿— */(sprvhm);
   }
}
