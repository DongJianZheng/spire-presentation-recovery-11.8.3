package com.spire.presentation.packages;

public class spruhe extends sprkra implements sprkj {
   private boolean spr_u2020_;
   private int spr_u2026_;
   private sprok spr_u203C_;
   private static sprok spr_u201D_ = sprmhe.spr_u2339_;
   private sprnke[] spr_u2031_;

   

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      }

      if (!(object instanceof spruhe) && !(object instanceof sprbne)) {
         return false;
      }

      sprvva sprvva = ((spra)object).spr_u201C_/* $VF was: spr“ */();
      if (this.spr_u201C_/* $VF was: spr“ */().equals(sprvva)) {
         return true;
      }

      try {
         return this.spr_u203C_.spr_u322E__u20DE_/* $VF was: spr㈮⃞ */(this, new spruhe(sprbne.spr_u2531__u201C_/* $VF was: spr┱“ */(((spra)object).spr_u201C_/* $VF was: spr“ */())));
      } catch (Exception exception) {
         return false;
      }
   }

   public sprnke[] spr_u252C__u21C6_/* $VF was: spr┬⇆ */(sprtzd sprtzd) {
      sprnke[] asprnke2 = new sprnke[this.spr_u2031_.length];
      boolean flag = true;
      sprnke[] asprnke = asprnke2;
      int i = 0;

      int j;
      for (int l = j = 0; l != this.spr_u2031_.length; l = ++j) {
         sprnke sprnke;
         if ((sprnke = this.spr_u2031_[j]).spr_u2504__u21C6_/* $VF was: spr┄⇆ */()) {
            sprqge[] asprqge = sprnke.spr_u2540__u21C6_/* $VF was: spr╀⇆ */();

            int k;
            for (int i1 = k = 0; i1 != asprqge.length; i1 = ++k) {
               if (asprqge[k].spr_u2583_/* $VF was: spr▃ */().equals(sprtzd)) {
                  asprnke[i++] = sprnke;
                  break;
               }
            }
         } else if (sprnke.spr_u2530__u21C7_/* $VF was: spr┰⇇ */().spr_u2583_/* $VF was: spr▃ */().equals(sprtzd)) {
            asprnke[i++] = sprnke;
         }
      }

      asprnke2 = new sprnke[i];
      flag = true;
      sprnke[] asprnke1 = asprnke2;
      System.arraycopy(asprnke, 0, asprnke1, 0, asprnke1.length);
      return asprnke1;
   }

   

   public sprtzd[] spr_u258D__u21C7_/* $VF was: spr▍⇇ */() {
      int i = 0;

      int j;
      for (int l1 = j = 0; l1 != this.spr_u2031_.length; l1 = j) {
         sprnke sprnkex = this.spr_u2031_[j];
         j++;
         i += sprnkex.spr_u2339_/* $VF was: spr⌹ */();
      }

      sprtzd[] asprtzd1 = new sprtzd[i];
      boolean flag = true;
      sprtzd[] asprtzd = asprtzd1;
      i = 0;

      int l;
      for (int i1 = l = 0; i1 != this.spr_u2031_.length; i1 = ++l) {
         sprnke sprnke;
         if ((sprnke = this.spr_u2031_[l]).spr_u2504__u21C6_/* $VF was: spr┄⇆ */()) {
            sprqge[] asprqge = sprnke.spr_u2540__u21C6_/* $VF was: spr╀⇆ */();

            int k;
            for (int j1 = k = 0; j1 != asprqge.length; j1 = k) {
               int k1 = i++;
               sprtzd sprtzd = asprqge[k].spr_u2583_/* $VF was: spr▃ */();
               k++;
               asprtzd[k1] = sprtzd;
            }
         } else if (sprnke.spr_u2339_/* $VF was: spr⌹ */() != 0) {
            int i2 = i;
            sprtzd sprtzdx = sprnke.spr_u2530__u21C7_/* $VF was: spr┰⇇ */().spr_u2583_/* $VF was: spr▃ */();
            i++;
            asprtzd[i2] = sprtzdx;
         }
      }

      return asprtzd;
   }

   

   public static spruhe spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2516__u201C_/* $VF was: spr┖“ */(spryte, true));
   }

   public static com.spire.presentation.packages.spruhe spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.spruhe);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.spruhe)(null);
         } else {
            com.spire.presentation.packages.spruhe recoveredValue3 = new com.spire.presentation.packages.spruhe((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.spruhe)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.spruhe recoveredValue4 = (com.spire.presentation.packages.spruhe)(arg0);
         return (com.spire.presentation.packages.spruhe)(recoveredValue4);
      }
   }

   public static com.spire.presentation.packages.spruhe spr_u257E__u21C7_(com.spire.presentation.packages.sprok arg0, java.lang.Object arg1) {
      boolean recoveredValue0 = (arg1 instanceof com.spire.presentation.packages.spruhe);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg1 == null) {
            return (com.spire.presentation.packages.spruhe)(null);
         } else {
            com.spire.presentation.packages.spruhe recoveredValue3 = new com.spire.presentation.packages.spruhe((com.spire.presentation.packages.sprok)(arg0), (com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg1)))));
            return (com.spire.presentation.packages.spruhe)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.spruhe recoveredValue4 = (com.spire.presentation.packages.spruhe)(arg1);
         com.spire.presentation.packages.sprvva recoveredValue5 = ((com.spire.presentation.packages.spruhe)(recoveredValue4)).spr_u201C_();
         com.spire.presentation.packages.spruhe recoveredValue6 = com.spire.presentation.packages.spruhe.spr_u257E__u21C7_((com.spire.presentation.packages.sprok)(arg0), (java.lang.Object)(recoveredValue5));
         return (com.spire.presentation.packages.spruhe)(recoveredValue6);
      }
   }

   public static void spr_u253B__u21C6_/* $VF was: spr┻⇆ */(sprok sprok) {
      if (sprok == null) {
         throw new NullPointerException(sprtsn.spr_u2156__u201C_/* $VF was: spr⅖“ */("T{YtXn\u0017iRn\u0017iCc[\u007f\u0017nX:Yo[v"));
      }

      spr_u201D_ = sprok;
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      return new sprpse(this.spr_u2031_);
   }

   

   @Override
   public String toString() {
      return this.spr_u203C_.spr_u2583__uFEFF__u2014_/* $VF was: spr▃﻿— */(this);
   }

   public static sprok spr_u2122__u21C7_/* $VF was: spr™⇇ */() {
      return spr_u201D_;
   }

   public sprnke[] spr_u2525__u21C6_/* $VF was: spr┥⇆ */() {
      sprnke[] asprnke1 = new sprnke[this.spr_u2031_.length];
      boolean flag = true;
      sprnke[] asprnke = asprnke1;
      System.arraycopy(this.spr_u2031_, 0, asprnke, 0, asprnke.length);
      return asprnke;
   }

   @Override
   public int hashCode() {
      if (this.spr_u2020_) {
         return this.spr_u2026_;
      }

      this.spr_u2020_ = true;
      this.spr_u2026_ = this.spr_u203C_.spr_u232E__uFEFF__u2014_/* $VF was: spr⌮﻿— */(this);
      return this.spr_u2026_;
   }

   


   public spruhe(java.lang.String arg0) {
      com.spire.presentation.packages.sprok recoveredValue0 = com.spire.presentation.packages.spruhe.spr_u201D_;
      this((com.spire.presentation.packages.sprok)(recoveredValue0), (java.lang.String)(arg0));
      return;
   }

   public spruhe(com.spire.presentation.packages.sprok arg0, com.spire.presentation.packages.sprnke[] arg1) {
      super();
      this.spr_u2031_ = arg1;
      this.spr_u203C_ = arg0;
      return;
   }

   public spruhe(com.spire.presentation.packages.sprnke[] arg0) {
      com.spire.presentation.packages.sprok recoveredValue0 = com.spire.presentation.packages.spruhe.spr_u201D_;
      this((com.spire.presentation.packages.sprok)(recoveredValue0), (com.spire.presentation.packages.sprnke[])(arg0));
      return;
   }

   private spruhe(com.spire.presentation.packages.sprok arg0, com.spire.presentation.packages.sprbne arg1) {
      super();
      this.spr_u203C_ = arg0;
      int recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg1)).spr_u2339_();
      com.spire.presentation.packages.sprnke[] recoveredValue1 = new com.spire.presentation.packages.sprnke[recoveredValue0];
      this.spr_u2031_ = recoveredValue1;
      int recoveredValue2 = 0;
      java.util.Enumeration recoveredValue3 = ((com.spire.presentation.packages.sprbne)(arg1)).spr_u2532__u222B_();
      java.util.Enumeration recoveredValue4 = recoveredValue3;
      int recoveredValue5 = (int)(recoveredValue2);
      java.util.Enumeration recoveredValue6 = (java.util.Enumeration)(recoveredValue3);
      looprecoveredValue7: while (true) {
         boolean recoveredValue8 = ((java.util.Enumeration)(recoveredValue6)).hasMoreElements();
         if ((recoveredValue8 ? 1 : 0) == 0) {
            return;
         } else {
            com.spire.presentation.packages.sprnke[] recoveredValue9 = ((com.spire.presentation.packages.spruhe)(this)).spr_u2031_;
            java.lang.Object recoveredValue10 = ((java.util.Enumeration)(recoveredValue4)).nextElement();
            int recoveredValue11 = recoveredValue5 + (1);
            com.spire.presentation.packages.sprnke recoveredValue12 = com.spire.presentation.packages.sprnke.spr_u2531__u201C_((java.lang.Object)(recoveredValue10));
            ((java.lang.Object[])(recoveredValue9))[recoveredValue5] = recoveredValue12;
            int recoveredValue13 = (int)(recoveredValue11);
            java.util.Enumeration recoveredValue14 = (java.util.Enumeration)(recoveredValue4);
            recoveredValue5 = recoveredValue13;
            recoveredValue6 = recoveredValue14;
            continue looprecoveredValue7;
         }
      }
   }

   private spruhe(com.spire.presentation.packages.sprbne arg0) {
      com.spire.presentation.packages.sprok recoveredValue0 = com.spire.presentation.packages.spruhe.spr_u201D_;
      this((com.spire.presentation.packages.sprok)(recoveredValue0), (com.spire.presentation.packages.sprbne)(arg0));
      return;
   }

   public spruhe(com.spire.presentation.packages.sprok arg0, com.spire.presentation.packages.spruhe arg1) {
      super();
      com.spire.presentation.packages.sprnke[] recoveredValue0 = ((com.spire.presentation.packages.spruhe)(arg1)).spr_u2031_;
      this.spr_u2031_ = recoveredValue0;
      this.spr_u203C_ = arg0;
      return;
   }

   public spruhe(com.spire.presentation.packages.sprok arg0, java.lang.String arg1) {
      com.spire.presentation.packages.sprnke[] recoveredValue0 = ((com.spire.presentation.packages.sprok)(arg0)).spr_u00B6__uFEFF__u2014_((java.lang.String)(arg1));
      this((com.spire.presentation.packages.sprnke[])(recoveredValue0));
      this.spr_u203C_ = arg0;
      return;
   }
}
