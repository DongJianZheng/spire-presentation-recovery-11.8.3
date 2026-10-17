package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;

public class sprfue implements sprwf {
   private sprkwe spr_u2031_;

   @Override
   public InputStream spr_u2578__uFEFF__u2014_/* $VF was: spr╸﻿— */() {
      return new sprzse(this.spr_u2031_);
   }

   @Override
   public sprvva spr_u2510__uFEFF__u2014_/* $VF was: spr┐﻿— */() throws IOException {
      return new sprnle(sprbsa.spr_u203C__u201D_/* $VF was: spr‼” */(this.spr_u2578__uFEFF__u2014_/* $VF was: spr╸﻿— */()));
   }

   public sprfue(sprkwe sprkwe) {
      this.spr_u2031_ = sprkwe;
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      try {
         return this.spr_u2510__uFEFF__u2014_/* $VF was: spr┐﻿— */();
      } catch (IOException ioexception) {
         throw new spraqe(
            new StringBuilder()
               .insert(
                  0,
                  sprseca.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "?[3l\u0015q\u0006`\u001f{\u00184\u0015{\u0018b\u0013f\u0002}\u0018sVg\u0002f\u0013u\u001b4\u0002{Vv\u000f`\u00134\u0017f\u0004u\u000f.V"
                  )
               )
               .append(ioexception.getMessage())
               .toString(),
            ioexception
         );
      }
   }
}
