package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.Inflater;

public class sprftg implements sprpf {
   public sprjdm spr_u2031_;

   public sprftg(InputStream inputstream) throws IOException {
      this(sprnqg.spr_u251F__u232B_/* $VF was: spr┟⌫ */(inputstream, 8));
   }

   public int spr_u250F_/* $VF was: spr┏ */() {
      return this.spr_u2031_.spr_u250F_/* $VF was: spr┏ */();
   }

   public sprftg(byte[] abyte) throws IOException {
      this(sprnqg.spr_u251F__u232B_/* $VF was: spr┟⌫ */(new ByteArrayInputStream(abyte), 8));
   }

   public InputStream spr_u2514__u232C_/* $VF was: spr└⌬ */() throws sprtqg {
      if (this.spr_u250F_/* $VF was: spr┏ */() == 0) {
         return this.spr_u2530__uFEFF__u2014_/* $VF was: spr┰﻿— */();
      }

      if (this.spr_u250F_/* $VF was: spr┏ */() == 1) {
         return new sprhsg(this, this.spr_u2530__uFEFF__u2014_/* $VF was: spr┰﻿— */(), new Inflater(true));
      }

      if (this.spr_u250F_/* $VF was: spr┏ */() == 2) {
         return new sprntg(this, this.spr_u2530__uFEFF__u2014_/* $VF was: spr┰﻿— */());
      }

      if (this.spr_u250F_/* $VF was: spr┏ */() == 3) {
         try {
            return new spryan(this.spr_u2530__uFEFF__u2014_/* $VF was: spr┰﻿— */());
         } catch (IOException ioexception) {
            throw new sprtqg(
               new StringBuilder().insert(0, sprurr.spr_u2156__u201C_/* $VF was: spr⅖“ */("r t/K}TmWjV/LfOg\u001b|O}^nV5\u001b")).append(ioexception).toString(),
               ioexception
            );
         }
      } else {
         throw new sprtqg(
            new StringBuilder()
               .insert(0, sprbly.spr_u2156__u201C_/* $VF was: spr⅖“ */("75:s t&17;3:='1t7;9$&1''=;:t583;&= <9nt"))
               .append(this.spr_u250F_/* $VF was: spr┏ */())
               .toString()
         );
      }
   }

   public InputStream spr_u2530__uFEFF__u2014_/* $VF was: spr┰﻿— */() {
      return this.spr_u2031_.spr_u2530__uFEFF__u2014_/* $VF was: spr┰﻿— */();
   }

   public sprftg(sprmam sprmam) throws IOException {
      sprtzl sprtzl;
      if (!((sprtzl = sprmam.spr_u2446__u2476_/* $VF was: spr⑆⑶ */()) instanceof sprjdm)) {
         throw new IOException(
            new StringBuilder().insert(0, sprurr.spr_u2156__u201C_/* $VF was: spr⅖“ */("Na^wKjX{^k\u001b\u007fZlPjO/Ra\u001b|O}^nV5\u001b")).append(sprtzl).toString()
         );
      }

      this.spr_u2031_ = (sprjdm)sprtzl;
   }
}
