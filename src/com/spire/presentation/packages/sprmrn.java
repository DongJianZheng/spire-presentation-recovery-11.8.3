package com.spire.presentation.packages;

@sprtea
public class sprmrn extends sprkmn implements sprgs, Cloneable {
   private sprrxn spr_u2020_;
   private sprqgp spr_u2026_;
   private sprxln spr_u203C_;
   private boolean spr_u201D_;
   private sprenn spr_u2031_;

   public void spr_u201C__u250B_/* $VF was: spr“┋ */(boolean i) {
      this.spr_u201D_ = (boolean)i;
   }

   public sprmrn spr_u322C__u20DD__u250A_/* $VF was: spr㈬⃝┊ */() {
      return (sprmrn)this.spr_u201C__u2503_/* $VF was: spr“┃ */();
   }

   public boolean spr_u250A__u250A_/* $VF was: spr┊┊ */() {
      return this.spr_u201D_;
   }

   @Override
   public Object spr_u201C__u2503_/* $VF was: spr“┃ */() {
      try {
         return this.clone();
      } catch (CloneNotSupportedException clonenotsupportedexception) {
         throw new IllegalStateException(clonenotsupportedexception);
      }
   }

   public void spr_u2595__u2508_/* $VF was: spr▕┈ */(sprqgp sprqgp) {
      this.spr_u2026_ = sprqgp;
   }

   public sprenn spr_u2593__u250A_/* $VF was: spr▓┊ */() {
      return this.spr_u2031_;
   }

   @Override
   public sprkmn spr_u3027__u2509_/* $VF was: spr〧┉ */(boolean i) {
      sprmrn sprmrn = (sprmrn)super.spr_u3027__u2509_/* $VF was: spr〧┉ */((boolean)i);
      return this.spr_u203C__u250B_/* $VF was: spr‼┋ */(sprmrn);
   }

   @Override
   public sprqgp spr_u322B__u20E1__u00AC_/* $VF was: spr㈫⃡¬ */() {
      return this.spr_u2026_;
   }

   public sprrxn spr_u257A__u00A9_/* $VF was: spr╺© */() {
      return this.spr_u2020_;
   }

   public sprmrn() {
      this.spr_u2020_ = sprrxn.spr_u2020_;
   }

   @Override
   public sprvjn spr_u2547__u2509_/* $VF was: spr╇┉ */() {
      sprmrn sprmrn = (sprmrn)this.spr_u3027__u2509_/* $VF was: spr〧┉ */(true);
      return this.spr_u203C__u250B_/* $VF was: spr‼┋ */(sprmrn);
   }

   @Override
   public sprxln spr_u2500__u00A9_/* $VF was: spr─© */() {
      return this.spr_u203C_;
   }

   @Override
   public void spr_u2591__u2509_/* $VF was: spr░┉ */(sprsmn sprsmn) {
      sprsmn.spr_u258F__u2507_/* $VF was: spr▏┇ */(this);
      super.spr_u2591__u2509_/* $VF was: spr░┉ */(sprsmn);
      sprsmn.spr_u25A5__u2507_/* $VF was: spr▥┇ */(this);
   }

   public void spr_u258B__u2508_/* $VF was: spr▋┈ */(sprxln sprxln) {
      this.spr_u203C_ = sprxln;
   }

   public void spr_u2521__u250A_/* $VF was: spr┡┊ */(sprenn sprenn) {
      this.spr_u2031_ = sprenn;
   }

   public void spr_u258A__u250A_/* $VF was: spr▊┊ */(sprrxn sprrxn) {
      this.spr_u2020_ = sprrxn;
   }
   private sprmrn spr_u203C__u250B_(sprmrn target) {
      if (this.spr_u322B__u20E1__u00AC_() != null) {
         target.spr_u2595__u2508_(this.spr_u322B__u20E1__u00AC_().spr_u322E__u20DE__u2013_());
      }
      if (this.spr_u2500__u00A9_() != null) {
         target.spr_u258B__u2508_((sprxln)this.spr_u2500__u00A9_().spr_u2547__u2509_());
      }
      return target;
   }

}
