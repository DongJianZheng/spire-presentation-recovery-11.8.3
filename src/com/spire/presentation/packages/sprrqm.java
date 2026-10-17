package com.spire.presentation.packages;

import java.io.IOException;

public class sprrqm extends sprqqe implements sprlm {
   private final sprlem spr_u201D_;
   private final sprurm spr_u2031_;

   public sprurm spr_u2555__u2501_/* $VF was: spr╕━ */() {
      return this.spr_u2031_;
   }

   public static sprrqm spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprrqm) {
         return (sprrqm)object;
      }

      if (object != null) {
         if (object instanceof sprco) {
            sprxgf sprxgf;
            if ((sprxgf = ((sprco)object).spr_u201C_/* $VF was: spr“ */()) instanceof sprlem) {
               return new sprrqm(sprlem.spr_u2531__u201C_/* $VF was: spr┱“ */(sprxgf));
            }

            if (sprxgf instanceof sprszm) {
               return new sprrqm(sprurm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprxgf));
            }
         }

         if (object instanceof byte[]) {
            try {
               return spr_u2531__u201C_/* $VF was: spr┱“ */(sprxgf.spr_u25D1__u2019_/* $VF was: spr◑’ */((byte[])object));
            } catch (IOException ioexception) {
               throw new IllegalArgumentException(
                  sprnica.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\bL\u0016L\u0012U\u0013\u0002\u0018L\u001eM\u0019K\u0013E]K\u0013\u0002\u001aG\tk\u0013Q\tC\u0013A\u0018\nT"
                  )
               );
            }
         } else {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(
                     0,
                     sprzuo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b>\u0005>\u0001'\u0000p\u00012\u00045\r$N9\u0000p\t5\u001a\u0019\u0000#\u001a1\u00003\u000bxGjN")
                  )
                  .append(object.getClass().getName())
                  .toString()
            );
         }
      } else {
         return null;
      }
   }

   public boolean spr_u2504__u2501_/* $VF was: spr┄━ */() {
      return this.spr_u201D_ != null;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u201D_ != null ? this.spr_u201D_ : this.spr_u2031_.spr_u201C_/* $VF was: spr“ */();
   }

   public sprrqm(sprurm sprurm) {
      this.spr_u201D_ = null;
      this.spr_u2031_ = sprurm;
   }

   public sprlem spr_u232B__u2013_/* $VF was: spr⌫– */() {
      return this.spr_u201D_;
   }

   public sprrqm(sprlem sprlem) {
      this.spr_u201D_ = sprlem;
      this.spr_u2031_ = null;
   }
}
