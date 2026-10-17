package com.spire.presentation.packages;

import java.io.IOException;
import java.security.PrivateKey;

public class sprkcf implements PrivateKey, sprdo {
   private transient spridn spr_u2026_;
   private static final long spr_u203C_ = 8568701712864512338L;
   private transient spremf spr_u201D_;
   private transient sprlem spr_u2031_;

   @Override
   public byte[] getEncoded() {
      try {
         return sprwtf.spr_u2522__u222F_/* $VF was: spr┢∯ */(this.spr_u201D_, this.spr_u2026_).spr_u2018_/* $VF was: spr‘ */();
      } catch (IOException ioexception) {
         return null;
      }
   }

   @Override
   public sprdo spr_u2449__uFEFF__u2014_/* $VF was: spr⑉﻿— */(int i) {
      return new sprkcf(this.spr_u2031_, this.spr_u201D_.spr_u2449__uFEFF__u2014_/* $VF was: spr⑉﻿— */(i));
   }

   public sprbj spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */() {
      return this.spr_u201D_;
   }

   public sprlem spr_u00A7__u222F_/* $VF was: spr§∯ */() {
      return this.spr_u2031_;
   }

   @Override
   public String getFormat() {
      return sprbfc.spr_u2156__u201C_/* $VF was: spr⅖“ */("MX^@>+");
   }

   @Override
   public long spr_u2514__uFEFF__u2014_/* $VF was: spr└﻿— */() {
      return this.spr_u201D_.spr_u2514__uFEFF__u2014_/* $VF was: spr└﻿— */();
   }

   @Override
   public int spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() {
      return this.spr_u201D_.spr_u25D1_/* $VF was: spr◑ */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
   }

   @Override
   public long spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */() {
      if (this.spr_u2514__uFEFF__u2014_/* $VF was: spr└﻿— */() == 0L) {
         throw new IllegalStateException(sprzbp.spr_u2156__u201C_/* $VF was: spr⅖“ */("oH}\raUlLq^pH`"));
      } else {
         return this.spr_u201D_.spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */();
      }
   }

   public sprkcf(sprlem sprlem, spremf spremf) {
      this.spr_u2031_ = sprlem;
      this.spr_u201D_ = spremf;
   }

   @Override
   public String spr_u2579__uFEFF__u2014_/* $VF was: spr╹﻿— */() {
      return sprref.spr_u00AC__u2242_/* $VF was: spr¬≂ */(this.spr_u2031_);
   }

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      } else if (object instanceof sprkcf) {
         sprkcf sprkcf = (sprkcf)object;
         return this.spr_u2031_.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprkcf.spr_u2031_)
            && sproze.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u201D_.spr_u21C7_/* $VF was: spr⇇ */(), sprkcf.spr_u201D_.spr_u21C7_/* $VF was: spr⇇ */());
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return this.spr_u2031_.hashCode() + 37 * sproze.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.spr_u201D_.spr_u21C7_/* $VF was: spr⇇ */());
   }

   public sprkcf(sprcom sprcom) throws IOException {
      this.spr_u2031__u2242_/* $VF was: spr‱≂ */(sprcom);
   }

   @Override
   public String getAlgorithm() {
      return sprbfc.spr_u2156__u201C_/* $VF was: spr⅖“ */("E^N@");
   }

   private void spr_u2031__u2242_(sprcom input) throws IOException {
         this.spr_u2026_ = input.spr_u2042_();
         this.spr_u2031_ = sprrog.spr_u2531__u201C_(input.spr_u25D1__u21C7_().spr_u25D1_()).spr_u2579__uFEFF__u2014_().spr_u250F_();
         this.spr_u201D_ = (spremf)sprhcg.spr_u2588__u222F_(input);
      }

}
