package com.spire.presentation.packages;

public class sprjwz extends sprkrz {
   private static sprksz spr_u201C_ = sprksz.spr_u322C__u20DD__u25A0_/* $VF was: spr㈬⃝■ */(new sprrpaa());
   private int spr_u2018_ = 85;
   private sprkaa spr_u2020_;
   private static sprosz spr_u2026_ = sprosz.spr_u2515__u25A1_/* $VF was: spr┕□ */(null, false);
   private static sprosz spr_u203C_ = sprosz.spr_u2535__u25A1_/* $VF was: spr┵□ */(null, false, true);
   private sprksz spr_u201D_;
   private sprosz spr_u2031_ = null;

   public void spr_u201C__u25A1_/* $VF was: spr“□ */(sprksz sprksz) {
      this.spr_u201D_ = sprksz;
   }

   public sprkaa spr_u2023__u25A1_/* $VF was: spr‣□ */() {
      return this.spr_u2020_;
   }

   public byte spr_u2022__u2508_/* $VF was: spr•┈ */() {
      return (byte)this.spr_u2018_;
   }

   public sprksz spr_u2550__u25A1_/* $VF was: spr═□ */() {
      return this.spr_u201D_ != null ? this.spr_u201D_ : spr_u201C_;
   }

   public sprosz spr_u250E__u25A1_/* $VF was: spr┎□ */(boolean i) {
      if (i) {
         return this.spr_u2031_ != null ? this.spr_u2031_ : spr_u203C_;
      } else {
         return this.spr_u2031_ != null ? this.spr_u2031_ : spr_u2026_;
      }
   }

   public sprosz spr_u2588__u25A1_/* $VF was: spr█□ */() {
      return this.spr_u2031_;
   }

   public sprjwz(sprkaa sprkaa) {
      this.spr_u201D_ = null;
      if (sprkaa == null) {
         sprkaa = sprbtz.spr_u2031_;
      }

      this.spr_u2020_ = sprkaa;
   }

   public void spr_u2502__u25A1_/* $VF was: spr│□ */(byte i) {
      if ((i & 0xFF) >= 0 && (i & 0xFF) <= 100) {
         this.spr_u2018_ = i & 0xFF;
      } else {
         throw new IllegalArgumentException(
            sprlrl.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "7Q\u0018F,T\u001cM\u0014U\u0004\u0001\u000b@\u0011T\u0018\u0001\u0010T\u000eU]C\u0018\u0001\u001fD\tV\u0018D\u0013\u0001M\u0001\u001cO\u0019\u0001L\u0011M\u000fp+-@\u000f@\u0010D\tD\u000f\u0001\u0013@\u0010DG\u0001\u000b@\u0011T\u0018"
            )
         );
      }
   }

   public void spr_u2586__u25A1_/* $VF was: spr▆□ */(sprosz sprosz) {
      this.spr_u2031_ = sprosz;
   }

   public sprjwz() {
      this(null);
   }

   public sprksz spr_u2243__u25A1_/* $VF was: spr≃□ */() {
      return this.spr_u201D_;
   }
}
