package com.spire.presentation.packages;

public class spriug extends sprqqe implements sprlm {
   public static final int spr_u2018_ = 2;
   public static final int spr_u2020_ = 1;
   public final sprco spr_u2026_;
   public final int spr_u203C_;
   public static final int spr_u201D_ = 0;
   public static final int spr_u2031_ = 3;

   public static spriug spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof spriug) {
         return (spriug)object;
      } else {
         return object != null ? new spriug(sprnvm.spr_u233E__u224B_/* $VF was: spr⌾≋ */(object, 128)) : null;
      }
   }

   public static spriug spr_u2587__u232B_/* $VF was: spr▇⌫ */(sprrzg sprrzg) {
      return new spriug(2, sprrzg);
   }

   public int spr_u2530__u232C_/* $VF was: spr┰⌬ */() {
      return this.spr_u203C_;
   }

   public static spriug spr_u21A1__u232C_/* $VF was: spr↡⌬ */(sprrzg sprrzg) {
      return new spriug(1, sprrzg);
   }

   public sprco spr_u2587__u232C_/* $VF was: spr▇⌬ */() {
      return this.spr_u2026_;
   }

   public static spriug spr_u253E__u232C_/* $VF was: spr┾⌬ */(sprywg sprywg) {
      return new spriug(3, sprywg);
   }

   public static spriug spr_u2594__u232C_/* $VF was: spr▔⌬ */(sprbzg sprbzg) {
      return new spriug(0, sprbzg);
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return new sprycn(this.spr_u203C_, this.spr_u2026_);
   }

   private spriug(int kind, sprco value) {
      super();
      switch (kind) {
         case 0:
            this.spr_u2026_ = sprbzg.spr_u2531__u201C_(value);
            break;
         case 1:
         case 2:
            this.spr_u2026_ = sprrzg.spr_u2531__u201C_(value);
            break;
         case 3:
            this.spr_u2026_ = sprywg.spr_u2531__u201C_(value);
            break;
         default:
            throw new IllegalArgumentException(sprocaa.spr_u2156__u201C_("nYqVk^c\u0017d_h^dR'Af[rR'") + kind);
      }
      this.spr_u203C_ = kind;
   }

   private spriug(sprnvm value) {
      this(value.spr_u2502__uFEFF__u2014_(), (sprco)value.spr_u2525__u2502_());
   }
}
