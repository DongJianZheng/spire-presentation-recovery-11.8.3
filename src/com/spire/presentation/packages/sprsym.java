package com.spire.presentation.packages;

import java.io.IOException;

public class sprsym extends sprqqe implements sprlm {
   public static final int spr_u2026_ = 1;
   public static final int spr_u203C_ = 0;
   private final sprqqe spr_u201D_;
   private final int spr_u2031_;

   public int spr_u2583_/* $VF was: spr▃ */() {
      return this.spr_u2031_;
   }

   

   public sprqqe spr_u253F__u2502_/* $VF was: spr┿│ */() {
      return this.spr_u201D_;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u201D_ instanceof sprbcn ? new sprycn(0, this.spr_u201D_) : this.spr_u201D_.spr_u201C_/* $VF was: spr“ */();
   }

   public static sprsym spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprsym) {
         return (sprsym)object;
      }

      if (object instanceof byte[]) {
         try {
            return new sprsym(sprxgf.spr_u25D1__u2019_/* $VF was: spr◑’ */((byte[])object));
         } catch (IOException ioexception) {
            throw new IllegalArgumentException(
               sprxfca.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  ">L\n@\u0007GKV\u0004\u0002\u001bC\u0019Q\u000e\u0002\u0002L\u001fG\fP\u0002V\u0012\u0002\bJ\u000eA\u0000\u0002\u000fG\u001fC\u0002N\u0018\f"
               )
            );
         }
      } else {
         return object != null ? new sprsym((sprco)object) : null;
      }
   }

   


   public sprsym(com.spire.presentation.packages.sprbcn arg0) {
      com.spire.presentation.packages.sprycn recoveredValue1 = new com.spire.presentation.packages.sprycn((int)(0), (com.spire.presentation.packages.sprco)(arg0));
      this((com.spire.presentation.packages.sprco)(recoveredValue1));
      return;
   }

   public sprsym(com.spire.presentation.packages.spruzm arg0) {
      this((com.spire.presentation.packages.sprco)(arg0));
      return;
   }

   private sprsym(com.spire.presentation.packages.sprco arg0) {
      super();
      boolean recoveredValue0 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprszm);
      if ((recoveredValue0 ? 1 : 0) != 0) {
         this.spr_u2031_ = 0;
         com.spire.presentation.packages.spruzm recoveredValue1 = com.spire.presentation.packages.spruzm.spr_u2531__u201C_((java.lang.Object)(arg0));
         this.spr_u201D_ = recoveredValue1;
         return;
      } else {
         boolean recoveredValue2 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.spruzm);
         if (!((recoveredValue2 ? 1 : 0) == 0)) {
            this.spr_u2031_ = 0;
            com.spire.presentation.packages.spruzm recoveredValue3 = com.spire.presentation.packages.spruzm.spr_u2531__u201C_((java.lang.Object)(arg0));
            this.spr_u201D_ = recoveredValue3;
            return;
         }
         boolean recoveredValue4 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprnvm);
         if (!((recoveredValue4 ? 1 : 0) == 0)) {
            this.spr_u2031_ = 1;
            com.spire.presentation.packages.sprnvm recoveredValue5 = (com.spire.presentation.packages.sprnvm)((java.lang.Object)(arg0));
            com.spire.presentation.packages.sprqqe recoveredValue6 = ((com.spire.presentation.packages.sprnvm)(recoveredValue5)).spr_u2525__u2502_();
            com.spire.presentation.packages.sprbcn recoveredValue7 = com.spire.presentation.packages.sprbcn.spr_u2531__u201C_((java.lang.Object)(recoveredValue6));
            this.spr_u201D_ = recoveredValue7;
            return;
         }
         java.lang.IllegalArgumentException recoveredValue11 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprakp.spr_u2156__u201C_((java.lang.String)(("1T\u000fT\u000bM\n\u001a\u0007R\u0001Y\u000f\u001a\u000bX\u000e_\u0007NDS\n\u001a\rT\u0010_\u0003H\rN\u001d\u001a\u0007R\u0001Y\u000f\u0014"))))));
         throw recoveredValue11;
      }
   }
}
