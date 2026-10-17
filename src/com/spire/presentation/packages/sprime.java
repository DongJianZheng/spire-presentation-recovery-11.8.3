package com.spire.presentation.packages;

import java.io.IOException;

public class sprime extends sprkra implements sprkj {
   private sprdue spr_u201D_;
   private sprtqe spr_u2031_;

   public sprtqe spr_u2545__u21C6_/* $VF was: spr╅⇆ */() {
      return this.spr_u2031_;
   }

   public sprdue spr_u215A__u21C7_/* $VF was: spr⅚⇇ */() {
      return this.spr_u201D_;
   }

   public sprime(sprdue sprdue) {
      this.spr_u201D_ = sprdue;
   }

   public static sprime spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2516__u201C_/* $VF was: spr┖“ */(spryte, (boolean)i));
   }

   public sprime(sprtqe sprtqe) {
      this.spr_u2031_ = sprtqe;
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u2031_ != null ? this.spr_u2031_.spr_u201C_/* $VF was: spr“ */() : new sprhse(0, this.spr_u201D_);
   }

   public static sprime spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object == null || object instanceof sprime) {
         return (sprime)object;
      }

      if (object instanceof byte[]) {
         try {
            return spr_u2531__u201C_/* $VF was: spr┱“ */(sprvva.spr_u25D1__u2019_/* $VF was: spr◑’ */((byte[])object));
         } catch (IOException ioexception) {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(
                     0,
                     sprsky.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "\n`\u0005m\teLu\u0003!\u000fn\u0002r\u0018s\u0019b\u0018!\u001fd\u001dt\to\u000fdLg\u001en\u0001!\u000ex\u0018d7\\V!"
                     )
                  )
                  .append(ioexception.getMessage())
                  .toString()
            );
         }
      } else if (object instanceof sprbne) {
         sprtqe sprtqe = com.spire.presentation.packages.sprtqe.spr_u2531__u201C_/* $VF was: spr┱“ */(object);
         return new sprime(sprtqe);
      } else if (object instanceof spryte) {
         sprdue sprdue = com.spire.presentation.packages.sprdue.spr_u2516__u201C_/* $VF was: spr┖“ */(spryte.spr_u2531__u201C_/* $VF was: spr┱“ */(object), false);
         return new sprime(sprdue);
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprxll.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0017?!<0>s$t3;>\"5&$t6&?9p;2>57$t$;p\u0010\u0006\u0017\u0003\u00065' ;>'5np"))
               .append(object.getClass().getName())
               .toString()
         );
      }
   }

   @Override
   public String toString() {
      if (this.spr_u2031_ != null) {
         return new StringBuilder()
            .insert(0, sprsky.spr_u2156__u201C_/* $VF was: spr⅖“ */("E:B?S\tr\u001cn\u0002r\t!\u0017\u000b\bw/d\u001eu%o\nnV!"))
            .append(this.spr_u2031_.toString())
            .append(sprxll.spr_u2156__u201C_/* $VF was: spr⅖“ */(")Z"))
            .toString();
      } else {
         return this.spr_u201D_ != null
            ? new StringBuilder()
               .insert(0, sprsky.spr_u2156__u201C_/* $VF was: spr⅖“ */("(W/R>d\u001fq\u0003o\u001fdLzfe\u001aD\u001es\u0003s\"n\u0018dV!"))
               .append(this.spr_u201D_.toString())
               .append(sprxll.spr_u2156__u201C_/* $VF was: spr⅖“ */(")Z"))
               .toString()
            : null;
      }
   }
}
