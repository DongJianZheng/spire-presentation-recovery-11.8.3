package com.spire.presentation.packages;

import java.io.IOException;

public class sprkhe extends sprkra implements sprkj {
   private sprcge spr_u2018_;
   private byte[] spr_u2020_;
   public static final int spr_u2026_ = 1;
   public static final int spr_u203C_ = 0;
   public static final int spr_u201D_ = -1;
   private byte[] spr_u2031_;

   public static com.spire.presentation.packages.sprkhe spr_u2531__u201C_(java.lang.Object arg0) {
      if (arg0 == null) {
         com.spire.presentation.packages.sprkhe recoveredValue0 = (com.spire.presentation.packages.sprkhe)((java.lang.Object)(arg0));
         return (com.spire.presentation.packages.sprkhe)(recoveredValue0);
      } else {
         boolean recoveredValue1 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprkhe);
         if (!((recoveredValue1 ? 1 : 0) == 0)) {
            com.spire.presentation.packages.sprkhe recoveredValue2 = (com.spire.presentation.packages.sprkhe)((java.lang.Object)(arg0));
            return (com.spire.presentation.packages.sprkhe)(recoveredValue2);
         }
         boolean recoveredValue3 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprbne);
         if (!((recoveredValue3 ? 1 : 0) == 0)) {
            com.spire.presentation.packages.sprkhe recoveredValue6 = new com.spire.presentation.packages.sprkhe((com.spire.presentation.packages.sprcge)((com.spire.presentation.packages.sprcge.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprkhe)(recoveredValue6);
         }
         boolean recoveredValue7 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.spryte);
         if (!((recoveredValue7 ? 1 : 0) == 0)) {
            com.spire.presentation.packages.sprkhe recoveredValue10 = new com.spire.presentation.packages.sprkhe((com.spire.presentation.packages.spryte)(((com.spire.presentation.packages.spryte)((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprkhe)(recoveredValue10);
         }
         java.lang.IllegalArgumentException recoveredValue21 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprwzq.spr_u2156__u201C_((java.lang.String)(("7\t2\u00009\u00042E1\u00074\u0000=\u0011~\f0E9\u0000*,0\u0016*\u00040\u0006;_~"))))))))).append((java.lang.String)((((java.lang.Class)((((java.lang.Object)(arg0)).getClass()))).getName())))))).toString())));
         throw recoveredValue21;
      }
   }

   public int spr_u2583_/* $VF was: spr▃ */() {
      if (this.spr_u2018_ != null) {
         return -1;
      } else {
         return this.spr_u2020_ != null ? 0 : 1;
      }
   }

   

   public byte[] spr_u215B__u21C7_/* $VF was: spr⅛⇇ */() {
      if (this.spr_u2018_ != null) {
         try {
            return this.spr_u2018_.spr_u2018_/* $VF was: spr‘ */();
         } catch (IOException ioexception) {
            throw new IllegalStateException(
               new StringBuilder()
                  .insert(0, sprwzq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006?\u000by\u0011~\u0001;\u00061\u0001;E=\u0000,\u00117\u00037\u0006?\u0011;_~"))
                  .append(ioexception)
                  .toString()
            );
         }
      } else {
         return this.spr_u2020_ != null ? this.spr_u2020_ : this.spr_u2031_;
      }
   }

   

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      if (this.spr_u2020_ != null) {
         boolean flag = false;
         return new sprhse(0, new sprlqe(this.spr_u2020_));
      } else {
         return this.spr_u2031_ != null ? new sprhse(1, new sprlqe(this.spr_u2031_)) : this.spr_u2018_.spr_u201C_/* $VF was: spr“ */();
      }
   }

   public static sprkhe spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      if (!i) {
         throw new IllegalArgumentException(
            sprwxo.spr_u2156__u201C_/* $VF was: spr⅖“ */("d\u0011h\u0010d\u001c'\u0010s\u001cjYj\ft\r'\u001bbYb\u0001w\u0015n\u001an\rk\u0000'\rf\u001e`\u001cc")
         );
      } else {
         return spr_u2531__u201C_/* $VF was: spr┱“ */(spryte.spr_u2514__u2022_/* $VF was: spr└• */());
      }
   }


   public sprkhe(com.spire.presentation.packages.sprcge arg0) {
      super();
      this.spr_u2018_ = arg0;
      return;
   }

   private sprkhe(com.spire.presentation.packages.spryte arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.spryte)(arg0)).spr_u2502__uFEFF__u2014_();
      if (!(recoveredValue0 != 0)) {
         com.spire.presentation.packages.sprxue recoveredValue1 = com.spire.presentation.packages.sprxue.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(arg0), (boolean)(((1 & 1) != 0)));
         byte[] recoveredValue2 = ((com.spire.presentation.packages.sprxue)(recoveredValue1)).spr_u222D__u21C6_();
         this.spr_u2020_ = recoveredValue2;
         return;
      }
      int recoveredValue3 = ((com.spire.presentation.packages.spryte)(arg0)).spr_u2502__uFEFF__u2014_();
      if (!(recoveredValue3 != 1)) {
         com.spire.presentation.packages.sprxue recoveredValue4 = com.spire.presentation.packages.sprxue.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(arg0), (boolean)(((1 & 1) != 0)));
         byte[] recoveredValue5 = ((com.spire.presentation.packages.sprxue)(recoveredValue4)).spr_u222D__u21C6_();
         this.spr_u2031_ = recoveredValue5;
         return;
      }
      java.lang.IllegalArgumentException recoveredValue15 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprwxo.spr_u2156__u201C_((java.lang.String)(("\fi\u0012i\u0016p\u0017'\rf\u001e'\u0017r\u0014e\u001cuC'"))))))))).append((int)((((com.spire.presentation.packages.spryte)(arg0)).spr_u2502__uFEFF__u2014_())))))).toString())));
      throw recoveredValue15;
   }

   public sprkhe(int arg0, byte[] arg1) {
      com.spire.presentation.packages.sprhse recoveredValue3 = new com.spire.presentation.packages.sprhse((int)(arg0), (com.spire.presentation.packages.spra)((new com.spire.presentation.packages.sprlqe((byte[])(arg1)))));
      this((com.spire.presentation.packages.spryte)(recoveredValue3));
      return;
   }
}
