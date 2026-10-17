package com.spire.presentation.packages;

import java.io.IOException;

public class sprssf implements sprmd {
   private static final long spr_u203C_ = 1L;
   private transient sprwzf spr_u201D_;
   private transient spridn spr_u2031_;

   @Override
   public boolean equals(Object object) {
      if (!(object instanceof sprssf)) {
         return false;
      }

      sprssf sprssf = (sprssf)object;
      return sproze.spr_u252B__u222C_/* $VF was: spr┫∬ */(this.spr_u201D_.spr_u2589__u224B_/* $VF was: spr▉≋ */(), sprssf.spr_u201D_.spr_u2589__u224B_/* $VF was: spr▉≋ */());
   }

   @Override
   public short[] spr_u250C__u2013_/* $VF was: spr┌– */() {
      return this.spr_u201D_.spr_u2589__u224B_/* $VF was: spr▉≋ */();
   }

   @Override
   public int hashCode() {
      return sproze.spr_u2157__u201D_/* $VF was: spr⅗” */(this.spr_u201D_.spr_u2589__u224B_/* $VF was: spr▉≋ */());
   }

   public sprbj spr_u322D__u20DF__u222E_/* $VF was: spr㈭⃟∮ */() {
      return this.spr_u201D_;
   }

   public sprssf(sprwzf sprwzf) {
      this.spr_u201D_ = sprwzf;
   }

   @Override
   public byte[] getEncoded() {
      try {
         return sprwtf.spr_u2522__u222F_/* $VF was: spr┢∯ */(this.spr_u201D_, this.spr_u2031_).spr_u2018_/* $VF was: spr‘ */();
      } catch (IOException ioexception) {
         return null;
      }
   }

   @Override
   public String getFormat() {
      return sprvzs.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005#\u0016;vP");
   }

   public sprssf(sprcom sprcom) throws IOException {
      this.spr_u2031__u2242_/* $VF was: spr‱≂ */(sprcom);
   }

   @Override
   public final String getAlgorithm() {
      return sprmbea.spr_u2156__u201C_/* $VF was: spr⅖“ */("mc");
   }

   private void spr_u2031__u2242_(sprcom input) throws IOException {
         this.spr_u2031_ = input.spr_u2042_();
         this.spr_u201D_ = (sprwzf)sprhcg.spr_u2588__u222F_(input);
      }

}
