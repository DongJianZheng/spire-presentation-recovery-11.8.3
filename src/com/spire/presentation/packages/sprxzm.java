package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;

public class sprxzm implements sprme {
   private sprmfn spr_u2031_;

   @Override
   public sprxgf spr_u2510__uFEFF__u2014_/* $VF was: spr┐﻿— */() throws IOException {
      return new sprfvg(this.spr_u2031_.spr_u21C7_/* $VF was: spr⇇ */());
   }

   public sprxzm(sprmfn sprmfn) {
      this.spr_u2031_ = sprmfn;
   }

   @Override
   public InputStream spr_u2578__uFEFF__u2014_/* $VF was: spr╸﻿— */() {
      return this.spr_u2031_;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      try {
         return this.spr_u2510__uFEFF__u2014_/* $VF was: spr┐﻿— */();
      } catch (IOException ioexception) {
         throw new sprhbn(
            new StringBuilder()
               .insert(
                  0,
                  sprgtb.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "J5F\u0002`\u001fs\u000ej\u0015mZ`\u0015m\ff\bw\u0013m\u001d#\tw\bf\u001bnZw\u0015#\u0018z\u000efZb\bq\u001bz@#"
                  )
               )
               .append(ioexception.getMessage())
               .toString(),
            ioexception
         );
      }
   }
}
