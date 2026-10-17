package com.spire.presentation.packages;

public class spruqm extends sprqqe {
   public sprszm spr_u2031_;

   

   public static spruqm spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm sprnvm, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm, (boolean)i));
   }

   /** @deprecated */
   public spraen spr_u2446__u222B_/* $VF was: spr⑆∫ */(int i) {
      sprkgn sprkgn = this.spr_u2554__u2500_/* $VF was: spr╔─ */(i);
      return null != sprkgn && !(sprkgn instanceof spraen) ? new spraen(sprkgn.spr_u2327_/* $VF was: spr⌧ */()) : (spraen)sprkgn;
   }

   public static com.spire.presentation.packages.spruqm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.spruqm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.spruqm)(null);
         } else {
            com.spire.presentation.packages.spruqm recoveredValue3 = new com.spire.presentation.packages.spruqm((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.spruqm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.spruqm recoveredValue4 = (com.spire.presentation.packages.spruqm)(arg0);
         return (com.spire.presentation.packages.spruqm)(recoveredValue4);
      }
   }

   

   

   

   public int spr_u2339_/* $VF was: spr⌹ */() {
      return this.spr_u2031_.spr_u2339_/* $VF was: spr⌹ */();
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u2031_;
   }

   public sprkgn spr_u2554__u2500_/* $VF was: spr╔─ */(int i) {
      return (sprkgn)this.spr_u2031_.spr_u2026__u222B_/* $VF was: spr…∫ */(i);
   }


   public spruqm(java.lang.String[] arg0) {
      super();
      com.spire.presentation.packages.sprrvm recoveredValue2 = new com.spire.presentation.packages.sprrvm((int)((arg0.length)));
      com.spire.presentation.packages.sprrvm recoveredValue3 = recoveredValue2;
      int recoveredValue4 = 0;
      int recoveredValue5 = (int)(recoveredValue4);
      int recoveredValue6 = (int)(0);
      looprecoveredValue7: while (true) {
         int recoveredValue8 = arg0.length;
         if (recoveredValue6 >= recoveredValue8) {
            com.spire.presentation.packages.sprcen recoveredValue10 = new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprrvm)(recoveredValue3));
            this.spr_u2031_ = recoveredValue10;
            return;
         } else {
            int recoveredValue12;
            java.lang.String recoveredValue13;
            com.spire.presentation.packages.spraen recoveredValue14 = new com.spire.presentation.packages.spraen((switch (0) { default -> {
               recoveredValue12 = recoveredValue5 + (1);
               recoveredValue13 = arg0[recoveredValue5];
               yield (java.lang.String)(recoveredValue13);
            } }));
            ((com.spire.presentation.packages.sprrvm)(recoveredValue3)).spr_u2153__u2502_((com.spire.presentation.packages.sprco)(recoveredValue14));
            int recoveredValue15 = (int)(recoveredValue12);
            int recoveredValue16 = (int)(recoveredValue12);
            recoveredValue5 = recoveredValue15;
            recoveredValue6 = recoveredValue16;
            continue looprecoveredValue7;
         }
      }
   }

   public spruqm(com.spire.presentation.packages.sprkgn[] arg0) {
      super();
      com.spire.presentation.packages.sprcen recoveredValue1 = new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprco[])(arg0));
      this.spr_u2031_ = recoveredValue1;
      return;
   }

   public spruqm(com.spire.presentation.packages.sprkgn arg0) {
      super();
      com.spire.presentation.packages.sprcen recoveredValue1 = new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprco)(arg0));
      this.spr_u2031_ = recoveredValue1;
      return;
   }

   public spruqm(java.lang.String arg0) {
      com.spire.presentation.packages.spraen recoveredValue1 = new com.spire.presentation.packages.spraen((java.lang.String)(arg0));
      this((com.spire.presentation.packages.sprkgn)(recoveredValue1));
      return;
   }

   private spruqm(com.spire.presentation.packages.sprszm arg0) {
      super();
      java.util.Enumeration recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2532__u222B_();
      java.util.Enumeration recoveredValue1 = recoveredValue0;
      looprecoveredValue2: while (true) {
         boolean recoveredValue3 = ((java.util.Enumeration)(recoveredValue1)).hasMoreElements();
         if ((recoveredValue3 ? 1 : 0) == 0) {
            this.spr_u2031_ = arg0;
            return;
         } else {
            java.lang.Object recoveredValue4 = ((java.util.Enumeration)(recoveredValue1)).nextElement();
            boolean recoveredValue5 = ((java.lang.Object)(recoveredValue4) instanceof com.spire.presentation.packages.sprkgn);
            if ((recoveredValue5 ? 1 : 0) != 0) {
               continue looprecoveredValue2;
            } else {
               java.lang.IllegalArgumentException recoveredValue9 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprkgba.spr_u2156__u201C_((java.lang.String)(("w\u0018b\t{\u001cbLb\u00036\u0005x\u001fs\u001ebLx\u0003xLC8PT6?B>_\"QL\u007f\u0002b\u00036<]%P\u001es\tB\tn\u0018"))))));
               throw recoveredValue9;
            }
         }
      }
   }
}
