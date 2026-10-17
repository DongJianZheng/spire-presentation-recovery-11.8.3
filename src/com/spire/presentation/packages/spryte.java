package com.spire.presentation.packages;

import java.io.IOException;

public abstract class spryte extends sprvva implements sprhg {
   public spra spr_u2026_;
   public int spr_u203C_;
   public boolean spr_u201D_ = false;
   public boolean spr_u2031_ = true;

   @Override
   public sprvva spr_u06E9__u201D_/* $VF was: spr۩” */() {
      return new sprkre(this.spr_u2031_, this.spr_u203C_, this.spr_u2026_);
   }

   @Override
   public int spr_u2502__uFEFF__u2014_/* $VF was: spr│﻿— */() {
      return this.spr_u203C_;
   }

   public sprvva spr_u2514__u2022_/* $VF was: spr└• */() {
      return this.spr_u2026_ != null ? this.spr_u2026_.spr_u201C_/* $VF was: spr“ */() : null;
   }

   @Override
   public int hashCode() {
      int i = this.spr_u203C_;
      if (this.spr_u2026_ != null) {
         i ^= this.spr_u2026_.hashCode();
      }

      return i;
   }

   public boolean spr_u250A__u2013_/* $VF was: spr┊– */() {
      return this.spr_u201D_;
   }

   @Override
   public sprvva spr_u253C__u201D_/* $VF was: spr┼” */() {
      return new sprhse(this.spr_u2031_, this.spr_u203C_, this.spr_u2026_);
   }

   @Override
   public sprvva spr_u2510__uFEFF__u2014_/* $VF was: spr┐﻿— */() {
      return this.spr_u201C_/* $VF was: spr“ */();
   }

   public static spryte spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      if (i) {
         return (spryte)spryte.spr_u2514__u2022_/* $VF was: spr└• */();
      } else {
         throw new IllegalArgumentException(
            sprbim.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\r\u001c\u0014\u001d\r\u0012\r\u0005\b\bD\u0005\u0005\u0016\u0003\u0014\u0000Q\u0010\u0010\u0003\u0016\u0001\u0015D\u001e\u0006\u001b\u0001\u0012\u0010"
            )
         );
      }
   }

   @Override
   public String toString() {
      return new StringBuilder().insert(0, "[").append(this.spr_u203C_).append("]").append(this.spr_u2026_).toString();
   }

   public spryte(boolean i, int j, spra spra) {
      this.spr_u2026_ = null;
      spryte spryte;
      if (spra instanceof sprkj) {
         spryte = this;
         this.spr_u2031_ = true;
      } else {
         spryte = this;
         this.spr_u2031_ = (boolean)i;
      }

      spryte.spr_u203C_ = j;
      if (this.spr_u2031_) {
         this.spr_u2026_ = spra;
      } else {
         if (spra.spr_u201C_/* $VF was: spr“ */() instanceof sprere) {
            Object object = null;
         }

         this.spr_u2026_ = spra;
      }
   }

   public boolean spr_u2546__u222B_/* $VF was: spr╆∫ */() {
      return this.spr_u2031_;
   }

   @Override
   public boolean spr_u2502__u2021_/* $VF was: spr│‡ */(sprvva sprvva) {
      if (!(sprvva instanceof spryte)) {
         return false;
      }

      spryte spryte = (spryte)sprvva;
      if (this.spr_u203C_ == spryte.spr_u203C_ && this.spr_u201D_ == spryte.spr_u201D_ && this.spr_u2031_ == spryte.spr_u2031_) {
         if (this.spr_u2026_ == null) {
            if (spryte.spr_u2026_ != null) {
               return false;
            }
         } else if (!this.spr_u2026_.spr_u201C_/* $VF was: spr“ */().equals(spryte.spr_u2026_.spr_u201C_/* $VF was: spr“ */())) {
            return false;
         }

         return true;
      } else {
         return false;
      }
   }

   public static spryte spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object == null || object instanceof spryte) {
         return (spryte)object;
      }

      if (object instanceof byte[]) {
         try {
            return spr_u2531__u201C_/* $VF was: spr┱“ */(spr_u25D1__u2019_/* $VF was: spr◑’ */((byte[])object));
         } catch (IOException ioexception) {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(
                     0,
                     sprdsk.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "\u0003\"\f/\u0000'E7\nc\u0006,\u000b0\u00111\u0010 \u0011c\u0011\"\u0002$\u0000'E,\u0007)\u0000 \u0011c\u00031\n.E!\u001c7\u0000\u00188yE"
                     )
                  )
                  .append(ioexception.getMessage())
                  .toString()
            );
         }
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(
                  0,
                  sprbim.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\u0011\u001f\u000f\u001f\u000b\u0006\nQ\u000b\u0013\u000e\u0014\u0007\u0005D\u0018\nQ\u0003\u0014\u00108\n\u0002\u0010\u0010\n\u0012\u0001KD"
                  )
               )
               .append(object.getClass().getName())
               .toString()
         );
      }
   }

   @Override
   public spra spr_u224C__uFEFF__u2014_/* $VF was: spr≌﻿— */(int i, boolean j) {
      switch (i) {
         case 4:

            return sprxue.spr_u2516__u201C_/* $VF was: spr┖“ */(this, (boolean)j).spr_u2515__u222B_/* $VF was: spr┕∫ */();
         case 16:
            return sprbne.spr_u2516__u201C_/* $VF was: spr┖“ */(this, (boolean)j).spr_u2515__u222B_/* $VF was: spr┕∫ */();
         case 17:
            return sprere.spr_u2516__u201C_/* $VF was: spr┖“ */(this, (boolean)j).spr_u2515__u222B_/* $VF was: spr┕∫ */();
         default:
            if (j) {
               return this.spr_u2514__u2022_/* $VF was: spr└• */();
            } else {
               throw new RuntimeException(
                  new StringBuilder()
                     .insert(
                        0,
                        sprdsk.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                           "*\b3\t*\u0006*\u0011c\u0011\"\u0002$\f-\u0002c\u000b,\u0011c\f.\u0015/\u0000.\u0000-\u0011&\u0001c\u0003,\u0017c\u0011\"\u0002yE"
                        )
                     )
                     .append(i)
                     .toString()
               );
            }
      }
   }

   @Override
   public abstract void spr_u2588__u201D_/* $VF was: spr█” */(sprope sprope) throws IOException;
}
