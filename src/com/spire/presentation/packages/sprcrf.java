package com.spire.presentation.packages;

import java.io.IOException;
import java.security.PrivateKey;

public class sprcrf implements PrivateKey, sprsg {
   private transient spridn spr_u203C_;
   private static final long spr_u201D_ = 8568701712864512338L;
   private transient sprodg spr_u2031_;

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      }

      if (object instanceof sprcrf) {
         sprcrf sprcrf = (sprcrf)object;

         try {
            return sproze.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u2031_.spr_u2018_/* $VF was: spr‘ */(), sprcrf.spr_u2031_.spr_u2018_/* $VF was: spr‘ */());
         } catch (IOException ioexception) {
            throw new IllegalStateException(sprtco.spr_u2156__u201C_/* $VF was: spr⅖“ */("z\u0015n\u0019c\u001e/\u000f`[\u007f\u001e}\u001d`\tb[j\nz\u001ac\b"));
         }
      } else {
         return false;
      }
   }

   public sprbj spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */() {
      return this.spr_u2031_;
   }

   @Override
   public int spr_u2153__u2013_/* $VF was: spr⅓– */() {
      return this.spr_u2031_ instanceof spriyf ? 1 : ((sprceg)this.spr_u2031_).spr_u2535__uFE3C_/* $VF was: spr┵︼ */();
   }

   @Override
   public sprsg spr_u2449__uFEFF__u2014_/* $VF was: spr⑉﻿— */(int i) {
      return this.spr_u2031_ instanceof spriyf
         ? new sprcrf(((spriyf)this.spr_u2031_).spr_u2449__uFEFF__u2014_/* $VF was: spr⑉﻿— */(i))
         : new sprcrf(((sprceg)this.spr_u2031_).spr_u2449__uFEFF__u2014_/* $VF was: spr⑉﻿— */(i));
   }

   @Override
   public long spr_u2514__uFEFF__u2014_/* $VF was: spr└﻿— */() {
      return this.spr_u2031_ instanceof spriyf ? ((spriyf)this.spr_u2031_).spr_u2514__uFEFF__u2014_/* $VF was: spr└﻿— */() : ((sprceg)this.spr_u2031_).spr_u2514__uFEFF__u2014_/* $VF was: spr└﻿— */();
   }

   @Override
   public long spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */() {
      if (this.spr_u2514__uFEFF__u2014_/* $VF was: spr└﻿— */() == 0L) {
         throw new IllegalStateException(sprqrda.spr_u2156__u201C_/* $VF was: spr⅖“ */("5v'3;k6r+`*v:"));
      } else {
         return this.spr_u2031_ instanceof spriyf ? ((spriyf)this.spr_u2031_).spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */() : ((sprceg)this.spr_u2031_).spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */();
      }
   }

   @Override
   public String getAlgorithm() {
      return sprtco.spr_u2156__u201C_/* $VF was: spr⅖“ */("7B(");
   }

   @Override
   public byte[] getEncoded() {
      try {
         return sprwtf.spr_u2522__u222F_/* $VF was: spr┢∯ */(this.spr_u2031_, this.spr_u203C_).spr_u2018_/* $VF was: spr‘ */();
      } catch (IOException ioexception) {
         return null;
      }
   }

   @Override
   public int hashCode() {
      try {
         return sproze.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.spr_u2031_.spr_u2018_/* $VF was: spr‘ */());
      } catch (IOException ioexception) {
         throw new IllegalStateException(sprqrda.spr_u2156__u201C_/* $VF was: spr⅖“ */("f0r<\u007f;3*|~p?\u007f=f2r*v~{?`6P1w;"));
      }
   }

   public sprcrf(sprcom sprcom) throws IOException {
      this.spr_u2031__u2242_/* $VF was: spr‱≂ */(sprcom);
   }

   public sprcrf(sprodg sprodg) {
      this.spr_u2031_ = sprodg;
   }

   @Override
   public String getFormat() {
      return sprtco.spr_u2156__u201C_/* $VF was: spr⅖“ */("_0L(,C");
   }

   private void spr_u2031__u2242_(sprcom input) throws IOException {
         this.spr_u203C_ = input.spr_u2042_();
         this.spr_u2031_ = (sprodg)sprhcg.spr_u2588__u222F_(input);
      }

}
