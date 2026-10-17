package com.spire.presentation.packages;

public final class sprshs implements sprkq {
   private static final sprusca spr_u2026_;
   private sprges spr_u203C_;
   private sprais spr_u201D_;
   private sprals spr_u2031_;

   public sprais spr_u2031__u2013_/* $VF was: spr‱– */() {
      return this.spr_u201D_;
   }

   public sprges spr_u222B__u00AC_/* $VF was: spr∫¬ */() {
      return this.spr_u203C_;
   }

   public void spr_u2502__u2557_/* $VF was: spr│╗ */(sprals sprals) {
      this.spr_u2031_ = sprals;
   }

   public sprshs spr_u233E__u2544_/* $VF was: spr⌾╄ */() {
      return new sprshs(this.spr_u2031_, this.spr_u201D_, this.spr_u203C_);
   }

   public sprshs(sprals sprals, sprais sprais, sprges sprges) {
      this.spr_u2031_ = sprals;
      this.spr_u201D_ = sprais;
      this.spr_u203C_ = sprges;
   }

   public static sprges spr_u2508__u2547_/* $VF was: spr┈╇ */(String s) {
      switch (spr_u2026_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(s)) {
         case 0:

            return sprges.spr_u201C_;
         case 1:
            return sprges.spr_u2026_;
         case 2:
            return sprges.spr_u203C_;
         default:
            throw new IllegalArgumentException(sprbki.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016b4b+f2f4#(b+f|#0b*v#"));
      }
   }

   @Override
   public Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      return this.spr_u233E__u2544_/* $VF was: spr⌾╄ */();
   }

   public sprshs() {
      this(sprals.spr_u00B6_, sprais.spr_u203C_, sprges.spr_u2018_);
   }

   public static sprais spr_u257B__u2547_/* $VF was: spr╻╇ */(String s) {
      switch (spr_u2026_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(s)) {
         case 0:

            return sprais.spr_u2018_;
         case 1:
            return sprais.spr_u201D_;
         case 2:
            return sprais.spr_u201C_;
         default:
            throw new IllegalArgumentException(sprjvg.spr_u2156__u201C_/* $VF was: spr⅖“ */(" Y\u0002Y\u001d]\u0004]\u0002\u0018\u001eY\u001d]J\u0018\u0006Y\u001cM\u0015"));
      }
   }

   public void spr_u257E__u2547_/* $VF was: spr╾╇ */(sprais sprais) {
      this.spr_u201D_ = sprais;
   }

   public void spr_u2023__u2557_/* $VF was: spr‣╗ */(sprges sprges) {
      this.spr_u203C_ = sprges;
   }

   static {
      String[] astring = new String[9];
      boolean flag = true;
      astring[0] = "lg";
      astring[1] = "med";
      astring[2] = "sm";
      astring[3] = "arrow";
      astring[4] = "diamond";
      astring[5] = "none";
      astring[6] = "oval";
      astring[7] = "stealth";
      astring[8] = "triangle";
      spr_u2026_ = new sprusca(astring);
   }

   public static sprals spr_u253F__u2557_/* $VF was: spr┿╗ */(String s) {
      switch (spr_u2026_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(s)) {
         case 3:

            return sprals.spr_u201D_;
         case 4:
            return sprals.spr_u00A9_;
         case 5:
            return sprals.spr_u2018_;
         case 6:
            return sprals.spr_u2020_;
         case 7:
            return sprals.spr_u2031_;
         case 8:
            return sprals.spr_u201C_;
         default:
            throw new IllegalArgumentException(sprbki.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016b4b+f2f4#(b+f|#0b*v#"));
      }
   }

   public sprals spr_u25A5__u2530_/* $VF was: spr▥┰ */() {
      return this.spr_u2031_;
   }
}
