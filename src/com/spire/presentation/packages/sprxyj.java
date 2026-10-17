package com.spire.presentation.packages;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.PrivateKey;
import java.security.PublicKey;

public class sprxyj extends sprclj {
   @Override
   public PrivateKey spr_u2327__uFEFF__u2014_/* $VF was: spr⌧﻿— */(sprcom sprcom) throws IOException {
      return sprszj.spr_u2584__u2022_/* $VF was: spr▄• */().spr_u2327__uFEFF__u2014_/* $VF was: spr⌧﻿— */(sprcom);
   }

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
               .insert(0, sprzye.spr_u2156__u201C_/* $VF was: spr⅖“ */("#V1\u0013+\\=_,\u0013&\\<\u0013*VhC)A;V,\th"))
               .append(ioexception.getMessage())
               .toString()
         );
      }

      throw new InvalidKeyException(sprghb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018f\n#\u001dl\u0007#\u0001f\u0010l\u0014m\u001ay\u0016g"));
   }

   @Override
   public PublicKey spr_u203C__uFEFF__u2014_/* $VF was: spr‼﻿— */(sprvhm sprvhm) throws IOException {
      return sprszj.spr_u2584__u2022_/* $VF was: spr▄• */().spr_u203C__uFEFF__u2014_/* $VF was: spr‼﻿— */(sprvhm);
   }
}
