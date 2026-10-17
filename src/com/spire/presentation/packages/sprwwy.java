package com.spire.presentation.packages;

public class sprwwy implements sprtca {
   private sprtca spr_u203C_;
   private sprpcz spr_u201D_;
   private static final sprusca spr_u2031_;

   @Override
   public Object next() {
      return this.spr_u203C_.next();
   }

   public sprwwy(sprpcz sprpcz) {
      this.spr_u201D_ = sprpcz;
      this.spr_u203C_ = sprpcz.spr_u2018_.spr_u2551__u00AC_/* $VF was: spr║¬ */().iterator();
   }

   static {
      String[] astring = new String[4];
      boolean flag = true;
      astring[0] = "TargetMode";
      astring[1] = "Target";
      astring[2] = "Type";
      astring[3] = "Id";
      spr_u2031_ = new sprusca(astring);
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u203C_.remove();
   }

   @Override
   public boolean hasNext() {
      while (this.spr_u203C_.hasNext()) {
         spredz a;
         if ((a = (spredz)this.spr_u203C_.next()).spr_u203B__u2590_/* $VF was: spr※▐ */() || !this.spr_u201D_.spr_u258A__u2590_/* $VF was: spr▊▐ */().containsKey(a.spr_u2583_/* $VF was: spr▃ */())) {
            return true;
         }
      }

      return false;
   }

   @Override
   public void remove() {
   }
}
