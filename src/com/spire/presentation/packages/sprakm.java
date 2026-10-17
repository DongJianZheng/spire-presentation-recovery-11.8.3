package com.spire.presentation.packages;

import java.io.IOException;

public class sprakm extends sprqqe implements sprlm {
   private sprukm spr_u201D_;
   private sprclm spr_u2031_;

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u2031_ != null ? this.spr_u2031_.spr_u201C_/* $VF was: spr“ */() : new sprycn(false, 0, this.spr_u201D_);
   }

   public static sprakm spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object == null || object instanceof sprakm) {
         return (sprakm)object;
      }

      if (object instanceof byte[]) {
         try {
            return spr_u2531__u201C_/* $VF was: spr┱“ */(sprxgf.spr_u25D1__u2019_/* $VF was: spr◑’ */((byte[])object));
         } catch (IOException ioexception) {
            throw new IllegalArgumentException(
               new StringBuilder()
                  .insert(0, sprpnia.spr_u2156__u201C_/* $VF was: spr⅖“ */("/k f,ni~&**e'y=x<i=*:o8\u007f,d*oil;e$*+s=o\u0012Ws*"))
                  .append(ioexception.getMessage())
                  .toString()
            );
         }
      } else if (object instanceof sprszm) {
         sprclm sprclm = com.spire.presentation.packages.sprclm.spr_u2531__u201C_/* $VF was: spr┱“ */(object);
         return new sprakm(sprclm);
      } else if (object instanceof sprnvm) {
         sprukm sprukm = com.spire.presentation.packages.sprukm.spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm.spr_u2531__u201C_/* $VF was: spr┱“ */(object), false);
         return new sprakm(sprukm);
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(
                  0,
                  sprlui.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "/0\u00193\b1K+L<\u00031\u001a:\u001e+L9\u001e0\u0001\u007f\u0003=\u0006:\u000f+L+\u0003\u007f(\t/\f>:\u001f/\u00031\u001f:V\u007f"
                  )
               )
               .append(object.getClass().getName())
               .toString()
         );
      }
   }

   public sprakm(sprclm sprclm) {
      this.spr_u2031_ = sprclm;
   }

   public static sprakm spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm sprnvm, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm, (boolean)i));
   }

   public sprukm spr_u215A__u21C7_/* $VF was: spr⅚⇇ */() {
      return this.spr_u201D_;
   }

   @Override
   public String toString() {
      return this.spr_u2031_ != null
         ? new StringBuilder()
            .insert(0, sprpnia.spr_u2156__u201C_/* $VF was: spr⅖“ */("N\u001fI\u001aX,y9e'y,*2\u0000-|\no;~\u0000d/es*"))
            .append(this.spr_u2031_.toString())
            .append(sprlui.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011U"))
            .toString()
         : new StringBuilder()
            .insert(0, sprpnia.spr_u2156__u201C_/* $VF was: spr⅖“ */("\r\\\nY\u001bo:z&d:oiqCn?O;x&x\u0007e=os*"))
            .append(this.spr_u201D_.toString())
            .append(sprlui.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011U"))
            .toString();
   }

   public sprclm spr_u2545__u21C6_/* $VF was: spr╅⇆ */() {
      return this.spr_u2031_;
   }

   public sprakm(sprukm sprukm) {
      this.spr_u201D_ = sprukm;
   }
}
