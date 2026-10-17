package com.spire.presentation.packages;

public class spreue extends sprkra implements sprkj {
   private sprbne spr_u203C_;
   private sprxue spr_u201D_;
   private sprnje spr_u2031_;

   public sprnje spr_u2513__u2022_/* $VF was: spr┓• */() {
      return this.spr_u2031_;
   }

   

   

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      if (this.spr_u201D_ != null) {
         return this.spr_u201D_.spr_u201C_/* $VF was: spr“ */();
      } else {
         return this.spr_u2031_ != null ? this.spr_u2031_.spr_u201C_/* $VF was: spr“ */() : new sprhse(false, 0, this.spr_u203C_);
      }
   }

   

   @Override
   public String toString() {
      if (this.spr_u201D_ != null) {
         return new StringBuilder()
            .insert(0, sprvub.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015\n%\nq\u0010["))
            .append(this.spr_u201D_)
            .append(sprnli.spr_u2156__u201C_/* $VF was: spr⅖“ */("k\u0003"))
            .toString();
      } else {
         return this.spr_u2031_ != null
            ? new StringBuilder()
               .insert(0, sprvub.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015\n%\nq\u0010["))
               .append(this.spr_u2031_)
               .append(sprnli.spr_u2156__u201C_/* $VF was: spr⅖“ */("k\u0003"))
               .toString()
            : new StringBuilder()
               .insert(0, sprvub.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015\n%\nq\u0010["))
               .append(this.spr_u203C_)
               .append(sprnli.spr_u2156__u201C_/* $VF was: spr⅖“ */("k\u0003"))
               .toString();
      }
   }

   public static spreue spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(spryte.spr_u2514__u2022_/* $VF was: spr└• */());
   }

   

   public sprxue spr_u2546__u2022_/* $VF was: spr╆• */() {
      return this.spr_u201D_;
   }

   

   public sprmpe[] spr_u2529__u2031_/* $VF was: spr┩‱ */() {
      if (this.spr_u203C_ == null) {
         return null;
      }

      sprmpe[] asprmpe1 = new sprmpe[this.spr_u203C_.spr_u2339_/* $VF was: spr⌹ */()];
      boolean flag = true;
      sprmpe[] asprmpe = asprmpe1;

      int i;
      for (int j = i = 0; j != asprmpe.length; j = i) {
         int k = i;
         sprmpe sprmpe = com.spire.presentation.packages.sprmpe.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u203C_.spr_u2026__u222B_/* $VF was: spr…∫ */(i));
         i++;
         asprmpe[k] = sprmpe;
      }

      return asprmpe;
   }

   public static com.spire.presentation.packages.spreue spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.spreue);
      if (!((recoveredValue0 ? 1 : 0) == 0)) {
         com.spire.presentation.packages.spreue recoveredValue1 = (com.spire.presentation.packages.spreue)((java.lang.Object)(arg0));
         return (com.spire.presentation.packages.spreue)(recoveredValue1);
      }
      boolean recoveredValue2 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprxue);
      if (!((recoveredValue2 ? 1 : 0) == 0)) {
         com.spire.presentation.packages.spreue recoveredValue5 = new com.spire.presentation.packages.spreue((com.spire.presentation.packages.sprxue)(((com.spire.presentation.packages.sprxue)((java.lang.Object)(arg0)))));
         return (com.spire.presentation.packages.spreue)(recoveredValue5);
      }
      boolean recoveredValue6 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprbne);
      if (!((recoveredValue6 ? 1 : 0) == 0)) {
         com.spire.presentation.packages.spreue recoveredValue9 = new com.spire.presentation.packages.spreue((com.spire.presentation.packages.sprnje)((com.spire.presentation.packages.sprnje.spr_u2531__u201C_((java.lang.Object)(arg0)))));
         return (com.spire.presentation.packages.spreue)(recoveredValue9);
      }
      boolean recoveredValue10 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.spryte);
      if (!((recoveredValue10 ? 1 : 0) == 0)) {
         com.spire.presentation.packages.spreue recoveredValue14 = new com.spire.presentation.packages.spreue((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(((com.spire.presentation.packages.spryte)((java.lang.Object)(arg0)))), (boolean)(((0 & 1) != 0))))));
         return (com.spire.presentation.packages.spreue)(recoveredValue14);
      }
      java.lang.IllegalArgumentException recoveredValue25 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprvub.spr_u2156__u201C_((java.lang.String)(("\u0004\u0005:\u0005>\u001c?K>\t;\u000e2\u001fq\u0018$\t<\u0002%\u001f4\u000fq\u001f>K6\u000e%\"?\u0018%\n?\b4Qq"))))))))).append((java.lang.String)((((java.lang.Class)((((java.lang.Object)(arg0)).getClass()))).getName())))))).toString())));
      throw recoveredValue25;
   }


   public spreue(com.spire.presentation.packages.sprmpe[] arg0) {
      super();
      com.spire.presentation.packages.sprpse recoveredValue1 = new com.spire.presentation.packages.sprpse((com.spire.presentation.packages.spra[])(arg0));
      this.spr_u203C_ = recoveredValue1;
      return;
   }

   public spreue(com.spire.presentation.packages.sprmpe arg0) {
      super();
      com.spire.presentation.packages.sprpse recoveredValue1 = new com.spire.presentation.packages.sprpse((com.spire.presentation.packages.spra)(arg0));
      this.spr_u203C_ = recoveredValue1;
      return;
   }

   public spreue(byte[] arg0) {
      super();
      com.spire.presentation.packages.sprlqe recoveredValue1 = new com.spire.presentation.packages.sprlqe((byte[])(arg0));
      this.spr_u201D_ = recoveredValue1;
      return;
   }

   public spreue(com.spire.presentation.packages.sprxue arg0) {
      super();
      this.spr_u201D_ = arg0;
      return;
   }

   public spreue(com.spire.presentation.packages.sprnje arg0) {
      super();
      this.spr_u2031_ = arg0;
      return;
   }

   private spreue(com.spire.presentation.packages.sprbne arg0) {
      super();
      this.spr_u203C_ = arg0;
      return;
   }
}
