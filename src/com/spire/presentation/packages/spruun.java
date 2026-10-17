package com.spire.presentation.packages;

@sprtea
public class spruun extends sprqqe implements sprlm {
   private sprxsn spr_u201D_;
   private spraun spr_u2031_;

   public sprxsn spr_u2122__u250E_/* $VF was: spr™┎ */() {
      return this.spr_u201D_;
   }

   public spraun spr_u2529__u2031_/* $VF was: spr┩‱ */() {
      return this.spr_u2031_;
   }

   public spruun(sprxsn sprxsn) {
      this.spr_u2031_ = null;
      this.spr_u201D_ = sprxsn;
   }

   public spruun(spraun spraun) {
      this.spr_u2031_ = spraun;
      this.spr_u201D_ = null;
   }

   public static spruun spr_u25D0__u2511_/* $VF was: spr◐┑ */(sprktm sprktm, Object object) {
      if (object instanceof spruun) {
         return (spruun)object;
      }

      if (object != null) {
         if (object instanceof sprqqe) {
            int i;
            if ((i = sprktm.spr_u2540_/* $VF was: spr╀ */().intValue()) == 1) {
               return new spruun(spraun.spr_u2531__u201C_/* $VF was: spr┱“ */(object));
            } else if (i == 2) {
               return new spruun(sprxsn.spr_u2531__u201C_/* $VF was: spr┱“ */(object));
            } else {
               throw new IllegalArgumentException(
                  new StringBuilder()
                     .insert(0, sproxz.spr_u2156__u201C_/* $VF was: spr⅖“ */("`X~XzA{\u0016aOeS5_{\u0016rSa\u007f{EaW{Up\u001e<\f5"))
                     .append(object.getClass().getCanonicalName())
                     .toString()
               );
            }
         } else {
            if (object instanceof byte[]) {
            }

            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, sprhur.spr_u2156__u201C_/* $VF was: spr⅖“ */("y>g>c'bpc2f5o$,9bpk5x\u0019b#x1b3ix%j,"))
                  .append(object.getClass().getCanonicalName())
                  .toString()
            );
         }
      } else {
         return null;
      }
   }

   public sprqqe spr_u2500_/* $VF was: spr─ */() {
      return this.spr_u2031_ != null ? this.spr_u2031_ : this.spr_u201D_;
   }

   public int spr_u2592__u2511_/* $VF was: spr▒┑ */() {
      return 0;
   }

   public boolean spr_u215D__u250E_/* $VF was: spr⅝┎ */(sprqqe sprqqe) {
      return false;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return null;
   }
}
