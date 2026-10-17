package com.spire.presentation.packages;

public class spraem extends sprqqe {
   private final sprigm[] spr_u2031_;

   public static spraem spr_u258C__u2500_/* $VF was: spr▌─ */(sprhgm sprhgm, sprlem sprlem) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprhgm.spr_u2440__u2501_/* $VF was: spr⑀━ */(sprhgm, sprlem));
   }

   

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return new sprcen(this.spr_u2031_);
   }

   @Override
   public String toString() {
      StringBuffer stringbuffer = new StringBuffer();
      String s = sprkoe.spr_u2508__u222D_/* $VF was: spr┈∭ */();
      stringbuffer.append(sprzofa.spr_u2156__u201C_/* $VF was: spr⅖“ */("V\u0017\u007f\u0017c\u0013}<p\u001ft\u0001+"));
      stringbuffer.append(s);
      int i = 0;

      for (int j = i; j != this.spr_u2031_.length; j = i) {
         stringbuffer.append("    ");
         stringbuffer.append(this.spr_u2031_[i]);
         i++;
         stringbuffer.append(s);
      }

      return stringbuffer.toString();
   }

   

   public static com.spire.presentation.packages.spraem spr_u250B__u222D_(com.spire.presentation.packages.sprnvm arg0, boolean arg1) {
      com.spire.presentation.packages.spraem recoveredValue2 = new com.spire.presentation.packages.spraem((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(arg0), (boolean)(arg1)))));
      return (com.spire.presentation.packages.spraem)(recoveredValue2);
   }

   public static com.spire.presentation.packages.spraem spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.spraem);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.spraem)(null);
         } else {
            com.spire.presentation.packages.spraem recoveredValue3 = new com.spire.presentation.packages.spraem((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.spraem)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.spraem recoveredValue4 = (com.spire.presentation.packages.spraem)(arg0);
         return (com.spire.presentation.packages.spraem)(recoveredValue4);
      }
   }

   public sprigm[] spr_u2542__u2019_/* $VF was: spr╂’ */() {
      return spr_u2523__u2500_/* $VF was: spr┣─ */(this.spr_u2031_);
   }

   private static sprigm[] spr_u2523__u2500_(sprigm[] arg0) {
      sprigm[] var10000 = new sprigm[arg0.length];
      boolean var10002 = true;
      sprigm[] var1 = var10000;
      System.arraycopy(arg0, 0, var1, 0, arg0.length);
      return var1;
   }


   private spraem(com.spire.presentation.packages.sprszm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      com.spire.presentation.packages.sprigm[] recoveredValue1 = new com.spire.presentation.packages.sprigm[recoveredValue0];
      this.spr_u2031_ = recoveredValue1;
      int recoveredValue2 = 0;
      int recoveredValue3 = (int)(recoveredValue2);
      int recoveredValue4 = (int)(0);
      looprecoveredValue5: while (true) {
         int recoveredValue6 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
         if (recoveredValue4 == recoveredValue6) {
            return;
         } else {
            com.spire.presentation.packages.sprigm[] recoveredValue7 = ((com.spire.presentation.packages.spraem)(this)).spr_u2031_;
            com.spire.presentation.packages.sprco recoveredValue8 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(recoveredValue3));
            com.spire.presentation.packages.sprigm recoveredValue9 = com.spire.presentation.packages.sprigm.spr_u2531__u201C_((java.lang.Object)(recoveredValue8));
            int recoveredValue10 = recoveredValue3 + (1);
            ((java.lang.Object[])(recoveredValue7))[recoveredValue3] = recoveredValue9;
            int recoveredValue11 = (int)(recoveredValue10);
            int recoveredValue12 = (int)(recoveredValue10);
            recoveredValue3 = recoveredValue11;
            recoveredValue4 = recoveredValue12;
            continue looprecoveredValue5;
         }
      }
   }

   public spraem(com.spire.presentation.packages.sprigm arg0) {
      super();
      com.spire.presentation.packages.sprigm[] recoveredValue0 = new com.spire.presentation.packages.sprigm[1];
      ((java.lang.Object[])(recoveredValue0))[0] = arg0;
      this.spr_u2031_ = recoveredValue0;
      return;
   }

   public spraem(com.spire.presentation.packages.sprigm[] arg0) {
      super();
      com.spire.presentation.packages.sprigm[] recoveredValue0 = com.spire.presentation.packages.spraem.spr_u2523__u2500_((com.spire.presentation.packages.sprigm[])(arg0));
      this.spr_u2031_ = recoveredValue0;
      return;
   }
}
