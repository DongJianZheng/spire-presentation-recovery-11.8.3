package com.spire.presentation.packages;

public class spruke extends sprkra {
   private sprooe spr_u2031_;

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u2031_;
   }

   public static spruke spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object == null || object instanceof spruke) {
         return (spruke)object;
      } else if (object instanceof sprooe) {
         return new spruke((sprooe)object);
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprreaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("/\u0001\u0010\u000e\n\u0006\u0002O\"'6\u001a\u0004\u0003\u000f\f-\n\u001fUF"))
               .append(object.getClass().getName())
               .toString()
         );
      }
   }

   public static spruke spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprooe.spr_u2516__u201C_/* $VF was: spr┖“ */(spryte, (boolean)i));
   }

   public sprooe spr_u3181_() {
      return this.spr_u2031_;
   }

   public spruke(sprooe sprooe) {
      if (sprooe == null) {
         throw new IllegalArgumentException(sprhna.spr_u2156__u201C_/* $VF was: spr⅖“ */("4\u00014Xp\u0019}\u0016|\f3\u001avX}\r\u007f\u0014"));
      }

      this.spr_u2031_ = sprooe;
   }
}
