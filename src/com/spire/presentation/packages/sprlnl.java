package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;
import java.util.Iterator;

public class sprlnl implements sprsv {
   private final sprlem spr_u201D_;
   private final sprco spr_u2031_;

   public sprlnl(sprlem sprlem, sprco sprco) {
      this.spr_u201D_ = sprlem;
      this.spr_u2031_ = sprco;
   }

   @Override
   public sprlem spr_u322C__u20DD__uFEFF__u2014_/* $VF was: spr㈬⃝﻿— */() {
      return this.spr_u201D_;
   }

   @Override
   public void spr_u21AE__uFEFF__u2014_/* $VF was: spr↮﻿— */(OutputStream outputstream) throws IOException, sprlyl {
      if (this.spr_u2031_ instanceof sprszm) {
         Iterator iterator;
         Iterator iterator1 = iterator = sprszm.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2031_).iterator();

         while (iterator1.hasNext()) {
            sprco sprco = (sprco)iterator.next();
            iterator1 = iterator;
            outputstream.write(sprco.spr_u201C_/* $VF was: spr“ */().spr_u2339__u201C_/* $VF was: spr⌹“ */("DER"));
         }
      } else {
         byte[] abyte = this.spr_u2031_.spr_u201C_/* $VF was: spr“ */().spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
         int i = 1;

         for (byte[] abyte1 = abyte; (abyte1[i] & 255) > 127; i++) {
            abyte1 = abyte;
         }

         outputstream.write(abyte, ++i, abyte.length - i);
      }
   }

   @Override
   public Object spr_uFE34__uFEFF__u2014_/* $VF was: spr︴﻿— */() {
      return this.spr_u2031_;
   }
}
