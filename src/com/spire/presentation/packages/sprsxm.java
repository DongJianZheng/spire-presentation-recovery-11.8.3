package com.spire.presentation.packages;

import java.io.IOException;

public class sprsxm extends sprqqe implements sprlm {
   private final sprsvm spr_u201D_;
   private final sprybn spr_u2031_;

   public sprybn spr_u2524__u2500_/* $VF was: spr┤─ */() {
      return this.spr_u2031_;
   }

   public sprsxm(sprybn sprybn) {
      this.spr_u2031_ = sprybn;
      this.spr_u201D_ = null;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u2031_ != null ? this.spr_u2031_.spr_u201C_/* $VF was: spr“ */() : this.spr_u201D_.spr_u201C_/* $VF was: spr“ */();
   }

   public static sprsxm spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprsxm) {
         return (sprsxm)object;
      }

      if (object != null) {
         if (object instanceof sprco) {
            sprxgf sprxgf;
            if ((sprxgf = ((sprco)object).spr_u201C_/* $VF was: spr“ */()) instanceof sprktm) {
               return new sprsxm(sprybn.spr_u2531__u201C_/* $VF was: spr┱“ */(sprxgf));
            }

            if (sprxgf instanceof sprszm) {
               return new sprsxm(sprsvm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprxgf));
            }
         }

         if (object instanceof byte[]) {
            try {
               return spr_u2531__u201C_/* $VF was: spr┱“ */(sprxgf.spr_u25D1__u2019_/* $VF was: spr◑’ */((byte[])object));
            } catch (IOException ioexception) {
               throw new IllegalArgumentException(sprjkg.spr_u2156__u201C_/* $VF was: spr⅖“ */("xifibpc'hinhinc`-nc'jbyNctyfcdh/$"));
            }
         } else {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, sprqwl.spr_u2156__u201C_/* $VF was: spr⅖“ */("f\u000ex\u000e|\u0017}@|\u0002y\u0005p\u00143\t}@t\u0005g)}\u0013g\u0001}\u0003vH:Z3"))
                  .append(object.getClass().getName())
                  .toString()
            );
         }
      } else {
         return null;
      }
   }

   public sprsxm(sprsvm sprsvm) {
      this.spr_u2031_ = null;
      this.spr_u201D_ = sprsvm;
   }

   public boolean spr_u2502__u2502_/* $VF was: spr││ */() {
      return this.spr_u2031_ != null;
   }

   public sprsvm spr_u2516__u2502_/* $VF was: spr┖│ */() {
      return this.spr_u201D_;
   }
}
