package com.spire.presentation.packages;

import java.io.IOException;
import java.security.PrivateKey;

public class sprjbf implements PrivateKey, spryg {
   private transient spridn spr_u2026_;
   private transient sprpof spr_u203C_;
   private static final long spr_u201D_ = 7682140473044521395L;
   private transient sprlem spr_u2031_;

   public sprjbf(sprcom sprcom) throws IOException {
      this.spr_u2031__u2242_/* $VF was: spr‱≂ */(sprcom);
   }

   @Override
   public long spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */() {
      if (this.spr_u2514__uFEFF__u2014_/* $VF was: spr└﻿— */() == 0L) {
         throw new IllegalStateException(sprgyz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001bz\t?\u0015g\u0018~\u0005l\u0004z\u0014"));
      } else {
         return this.spr_u203C_.spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */();
      }
   }

   public sprjbf(sprlem sprlem, sprpof sprpof) {
      this.spr_u2031_ = sprlem;
      this.spr_u203C_ = sprpof;
   }

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      } else if (object instanceof sprjbf) {
         sprjbf sprjbf = (sprjbf)object;
         return this.spr_u2031_.spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprjbf.spr_u2031_)
            && sproze.spr_u2520__u201D_/* $VF was: spr┠” */(this.spr_u203C_.spr_u21C7_/* $VF was: spr⇇ */(), sprjbf.spr_u203C_.spr_u21C7_/* $VF was: spr⇇ */());
      } else {
         return false;
      }
   }

   @Override
   public byte[] getEncoded() {
      try {
         return sprwtf.spr_u2522__u222F_/* $VF was: spr┢∯ */(this.spr_u203C_, this.spr_u2026_).spr_u2018_/* $VF was: spr‘ */();
      } catch (IOException ioexception) {
         return null;
      }
   }

   @Override
   public String spr_u2579__uFEFF__u2014_/* $VF was: spr╹﻿— */() {
      return sprref.spr_u00AC__u2242_/* $VF was: spr¬≂ */(this.spr_u2031_);
   }

   @Override
   public String getFormat() {
      return sprkwe.spr_u2156__u201C_/* $VF was: spr⅖“ */("L\u000b_\u0013?x");
   }

   public sprlem spr_u00A7__u222F_/* $VF was: spr§∯ */() {
      return this.spr_u2031_;
   }

   @Override
   public int spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() {
      return this.spr_u203C_.spr_u25D1_/* $VF was: spr◑ */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
   }

   @Override
   public int hashCode() {
      return this.spr_u2031_.hashCode() + 37 * sproze.spr_u06E9__u2021_/* $VF was: spr۩‡ */(this.spr_u203C_.spr_u21C7_/* $VF was: spr⇇ */());
   }

   @Override
   public int spr_u322E__u20DE__uFEFF__u2014_/* $VF was: spr㈮⃞﻿— */() {
      return this.spr_u203C_.spr_u25D1_/* $VF was: spr◑ */().spr_u322E__u20DE__uFEFF__u2014_/* $VF was: spr㈮⃞﻿— */();
   }

   @Override
   public long spr_u2514__uFEFF__u2014_/* $VF was: spr└﻿— */() {
      return this.spr_u203C_.spr_u2514__uFEFF__u2014_/* $VF was: spr└﻿— */();
   }

   public sprbj spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */() {
      return this.spr_u203C_;
   }

   @Override
   public String getAlgorithm() {
      return sprgyz.spr_u2156__u201C_/* $VF was: spr⅖“ */("G=L#R$");
   }

   @Override
   public spryg spr_u2449__uFEFF__u2014_/* $VF was: spr⑉﻿— */(int i) {
      return new sprjbf(this.spr_u2031_, this.spr_u203C_.spr_u2449__uFEFF__u2014_/* $VF was: spr⑉﻿— */(i));
   }

   private void spr_u2031__u2242_(sprcom input) throws IOException {
         this.spr_u2026_ = input.spr_u2042_();
         this.spr_u2031_ = spryog.spr_u2531__u201C_(input.spr_u25D1__u21C7_().spr_u25D1_()).spr_u2579__uFEFF__u2014_().spr_u250F_();
         this.spr_u203C_ = (sprpof)sprhcg.spr_u2588__u222F_(input);
      }

}
