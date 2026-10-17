package com.spire.presentation.packages;

public class sprnbm extends sprqqe implements sprlm {
   private spruu spr_u2018_;
   private int spr_u2020_;
   private boolean spr_u2026_;
   private static spruu spr_u203C_ = sprebm.spr_u06E9_;
   private sprcen spr_u201D_;
   private sprxjm[] spr_u2031_;

   /** @deprecated */
   

   public sprlem[] spr_u258D__u21C7_/* $VF was: spr▍⇇ */() {
      int i = this.spr_u2031_.length;
      int j = 0;

      int k;
      for (int k1 = k = 0; k1 < i; k1 = k) {
         sprxjm sprxjmx = this.spr_u2031_[k];
         k++;
         j += sprxjmx.spr_u2339_/* $VF was: spr⌹ */();
      }

      sprlem[] asprlem1 = new sprlem[j];
      boolean flag = true;
      sprlem[] asprlem = asprlem1;
      int i1 = 0;

      int l;
      for (int j1 = l = 0; j1 < i; j1 = l) {
         sprxjm sprxjm = this.spr_u2031_[l];
         l++;
         i1 += sprxjm.spr_u252B__u2501_/* $VF was: spr┫━ */(asprlem, i1);
      }

      return asprlem;
   }

   public static spruu spr_u2122__u21C7_/* $VF was: spr™⇇ */() {
      return spr_u203C_;
   }

   public sprxjm[] spr_u2583__u2500_/* $VF was: spr▃─ */(sprlem sprlem) {
      sprxjm[] asprxjm2 = new sprxjm[this.spr_u2031_.length];
      boolean flag = true;
      sprxjm[] asprxjm = asprxjm2;
      int i = 0;

      int j;
      for (int k = j = 0; k != this.spr_u2031_.length; k = ++j) {
         sprxjm sprxjm;
         if ((sprxjm = this.spr_u2031_[j]).spr_u253D__u2500_/* $VF was: spr┽─ */(sprlem)) {
            asprxjm[i++] = sprxjm;
         }
      }

      if (i < asprxjm.length) {
         asprxjm2 = new sprxjm[i];
         flag = true;
         sprxjm[] asprxjm1 = asprxjm2;
         System.arraycopy(asprxjm, 0, asprxjm1, 0, asprxjm1.length);
         asprxjm = asprxjm1;
      }

      return asprxjm;
   }

   

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      }

      if (!(object instanceof sprnbm) && !(object instanceof sprszm)) {
         return false;
      }

      sprxgf sprxgf = ((sprco)object).spr_u201C_/* $VF was: spr“ */();
      if (this.spr_u201C_/* $VF was: spr“ */().spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprxgf)) {
         return true;
      }

      try {
         return this.spr_u2018_.spr_u25D1__u2013_/* $VF was: spr◑– */(this, new sprnbm(sprszm.spr_u2531__u201C_/* $VF was: spr┱“ */(((sprco)object).spr_u201C_/* $VF was: spr“ */())));
      } catch (Exception exception) {
         return false;
      }
   }

   public static sprnbm spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm sprnvm, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm, true));
   }

   

   

   @Override
   public String toString() {
      return this.spr_u2018_.spr_u2518__u2013_/* $VF was: spr┘– */(this);
   }

   public sprxjm[] spr_u2525__u21C6_/* $VF was: spr┥⇆ */() {
      return (sprxjm[])this.spr_u2031_.clone();
   }

   public static com.spire.presentation.packages.sprnbm spr_u2531__u2500_(com.spire.presentation.packages.spruu arg0, java.lang.Object arg1) {
      boolean recoveredValue0 = (arg1 instanceof com.spire.presentation.packages.sprnbm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg1 == null) {
            return (com.spire.presentation.packages.sprnbm)(null);
         } else {
            com.spire.presentation.packages.sprnbm recoveredValue3 = new com.spire.presentation.packages.sprnbm((com.spire.presentation.packages.spruu)(arg0), (com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg1)))));
            return (com.spire.presentation.packages.sprnbm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprnbm recoveredValue6 = new com.spire.presentation.packages.sprnbm((com.spire.presentation.packages.spruu)(arg0), (com.spire.presentation.packages.sprnbm)(((com.spire.presentation.packages.sprnbm)(arg1))));
         return (com.spire.presentation.packages.sprnbm)(recoveredValue6);
      }
   }

   public static com.spire.presentation.packages.sprnbm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprnbm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprnbm)(null);
         } else {
            com.spire.presentation.packages.sprnbm recoveredValue3 = new com.spire.presentation.packages.sprnbm((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprnbm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprnbm recoveredValue4 = (com.spire.presentation.packages.sprnbm)(arg0);
         return (com.spire.presentation.packages.sprnbm)(recoveredValue4);
      }
   }

   @Override
   public int hashCode() {
      if (this.spr_u2026_) {
         return this.spr_u2020_;
      }

      this.spr_u2026_ = true;
      this.spr_u2020_ = this.spr_u2018_.spr_u2505__u2013_/* $VF was: spr┅– */(this);
      return this.spr_u2020_;
   }

   public static void spr_u2578__u2500_/* $VF was: spr╸─ */(spruu spruu) {
      if (spruu == null) {
         throw new NullPointerException(spreds.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013K\u001eD\u001f^PY\u0015^PY\u0004S\u001cOP^\u001f\n\u001e_\u001cF"));
      }

      spr_u203C_ = spruu;
   }

   

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u201D_;
   }


   public sprnbm(com.spire.presentation.packages.spruu arg0, com.spire.presentation.packages.sprnbm arg1) {
      super();
      this.spr_u2018_ = arg0;
      com.spire.presentation.packages.sprxjm[] recoveredValue0 = ((com.spire.presentation.packages.sprnbm)(arg1)).spr_u2031_;
      this.spr_u2031_ = recoveredValue0;
      com.spire.presentation.packages.sprcen recoveredValue1 = ((com.spire.presentation.packages.sprnbm)(arg1)).spr_u201D_;
      this.spr_u201D_ = recoveredValue1;
      return;
   }

   public sprnbm(com.spire.presentation.packages.spruu arg0, com.spire.presentation.packages.sprxjm[] arg1) {
      super();
      this.spr_u2018_ = arg0;
      java.lang.Object recoveredValue0 = ((com.spire.presentation.packages.sprxjm[])(arg1)).clone();
      com.spire.presentation.packages.sprxjm[] recoveredValue1 = (com.spire.presentation.packages.sprxjm[])((java.lang.Object)(recoveredValue0));
      com.spire.presentation.packages.sprxjm[] recoveredValue2 = (com.spire.presentation.packages.sprxjm[])((java.lang.Object)(recoveredValue1));
      this.spr_u2031_ = recoveredValue2;
      com.spire.presentation.packages.sprcen recoveredValue5 = new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprco[])((((com.spire.presentation.packages.sprnbm)(this)).spr_u2031_)));
      this.spr_u201D_ = recoveredValue5;
      return;
   }

   public sprnbm(com.spire.presentation.packages.spruu arg0, java.lang.String arg1) {
      com.spire.presentation.packages.sprxjm[] recoveredValue0 = ((com.spire.presentation.packages.spruu)(arg0)).spr_u00B6__uFEFF__u2014_((java.lang.String)(arg1));
      this((com.spire.presentation.packages.sprxjm[])(recoveredValue0));
      this.spr_u2018_ = arg0;
      return;
   }

   public sprnbm(com.spire.presentation.packages.sprxjm[] arg0) {
      com.spire.presentation.packages.spruu recoveredValue0 = com.spire.presentation.packages.sprnbm.spr_u203C_;
      this((com.spire.presentation.packages.spruu)(recoveredValue0), (com.spire.presentation.packages.sprxjm[])(arg0));
      return;
   }

   public sprnbm(java.lang.String arg0) {
      com.spire.presentation.packages.spruu recoveredValue0 = com.spire.presentation.packages.sprnbm.spr_u203C_;
      this((com.spire.presentation.packages.spruu)(recoveredValue0), (java.lang.String)(arg0));
      return;
   }

   private sprnbm(com.spire.presentation.packages.spruu arg0, com.spire.presentation.packages.sprszm arg1) {
      super();
      this.spr_u2018_ = arg0;
      int recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg1)).spr_u2339_();
      com.spire.presentation.packages.sprxjm[] recoveredValue1 = new com.spire.presentation.packages.sprxjm[recoveredValue0];
      this.spr_u2031_ = recoveredValue1;
      int recoveredValue2 = 1;
      int recoveredValue3 = 0;
      java.util.Enumeration recoveredValue4 = ((com.spire.presentation.packages.sprszm)(arg1)).spr_u2532__u222B_();
      java.util.Enumeration recoveredValue5 = recoveredValue4;
      int recoveredValue6 = (int)(recoveredValue2);
      int recoveredValue7 = (int)(recoveredValue3);
      java.util.Enumeration recoveredValue8 = (java.util.Enumeration)(recoveredValue4);
      looprecoveredValue9: while (true) {
         boolean recoveredValue10 = ((java.util.Enumeration)(recoveredValue8)).hasMoreElements();
         if ((recoveredValue10 ? 1 : 0) == 0) {
            if (recoveredValue6 == 0) {
               com.spire.presentation.packages.sprcen recoveredValue13 = new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprco[])((((com.spire.presentation.packages.sprnbm)(this)).spr_u2031_)));
               this.spr_u201D_ = recoveredValue13;
               return;
            } else {
               com.spire.presentation.packages.sprcen recoveredValue14 = com.spire.presentation.packages.sprcen.spr_u2122__u2502_((com.spire.presentation.packages.sprszm)(arg1));
               this.spr_u201D_ = recoveredValue14;
               return;
            }
         } else {
            java.lang.Object recoveredValue15 = ((java.util.Enumeration)(recoveredValue5)).nextElement();
            java.lang.Object recoveredValue16 = recoveredValue15;
            com.spire.presentation.packages.sprxjm recoveredValue17 = com.spire.presentation.packages.sprxjm.spr_u2531__u201C_((java.lang.Object)(recoveredValue15));
            com.spire.presentation.packages.sprxjm recoveredValue18 = recoveredValue17;
            if (((java.lang.Object)(recoveredValue18)) != ((java.lang.Object)(recoveredValue16))) {
               int recoveredValue19 = (recoveredValue6 & 0);
               int recoveredValue20 = recoveredValue19;
               com.spire.presentation.packages.sprxjm[] recoveredValue21 = ((com.spire.presentation.packages.sprnbm)(this)).spr_u2031_;
               int recoveredValue22 = recoveredValue7 + (1);
               ((java.lang.Object[])(recoveredValue21))[recoveredValue7] = recoveredValue18;
               int recoveredValue23 = (int)(recoveredValue20);
               int recoveredValue24 = (int)(recoveredValue22);
               java.util.Enumeration recoveredValue25 = (java.util.Enumeration)(recoveredValue5);
               recoveredValue6 = recoveredValue23;
               recoveredValue7 = recoveredValue24;
               recoveredValue8 = recoveredValue25;
               continue looprecoveredValue9;
            } else {
               int recoveredValue26 = (recoveredValue6 & 1);
               int recoveredValue27 = recoveredValue26;
               com.spire.presentation.packages.sprxjm[] recoveredValue28 = ((com.spire.presentation.packages.sprnbm)(this)).spr_u2031_;
               int recoveredValue29 = recoveredValue7 + (1);
               ((java.lang.Object[])(recoveredValue28))[recoveredValue7] = recoveredValue18;
               int recoveredValue30 = (int)(recoveredValue27);
               int recoveredValue31 = (int)(recoveredValue29);
               java.util.Enumeration recoveredValue32 = (java.util.Enumeration)(recoveredValue5);
               recoveredValue6 = recoveredValue30;
               recoveredValue7 = recoveredValue31;
               recoveredValue8 = recoveredValue32;
               continue looprecoveredValue9;
            }
         }
      }
   }

   private sprnbm(com.spire.presentation.packages.sprszm arg0) {
      com.spire.presentation.packages.spruu recoveredValue0 = com.spire.presentation.packages.sprnbm.spr_u203C_;
      this((com.spire.presentation.packages.spruu)(recoveredValue0), (com.spire.presentation.packages.sprszm)(arg0));
      return;
   }
}
