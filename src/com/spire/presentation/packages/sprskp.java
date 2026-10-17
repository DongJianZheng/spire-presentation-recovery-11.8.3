package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public class sprskp extends spriro {
   private static Object spr_u2020_ = new Object();
   public sprvrx spr_u2026_ ;
   private boolean spr_u203C_;
   private sprvrx spr_u201D_;
   public static final String spr_u2031_ = "GPOS";

   public static spribp[] spr_u2022__u2525_/* $VF was: spr•┥ */(sprujo sprujo, int i) {
      spribp[] aspribp1 = new spribp[i];
      boolean flag = true;
      spribp[] aspribp = aspribp1;

      int j;
      for (int k = j = 0; k < i; k = j) {
         int l = j;
         spribp spribp = com.spire.presentation.packages.spribp.spr_u250D__u2525_/* $VF was: spr┍┥ */(sprujo);
         j++;
         aspribp[l] = spribp;
      }

      return aspribp;
   }

   @Override
   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return "GPOS";
   }

   public void spr_u21C7__u251E_/* $VF was: spr⇇┞ */(boolean i) {
      this.spr_u203C_ = (boolean)i;
   }

   @Override
   public void spr_u2529__u2525_/* $VF was: spr┩┥ */(sprujo sprujo, long i) {
      String s = sprald.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000\u007f\b|gI\"N3Z5JgY&].N3F(A4");
      Object[] aobject = new Object[0];
      boolean flag = true;
      sprrzo.spr_u322C__u20DD__u251D_/* $VF was: spr㈬⃝┝ */(s, aobject);
   }

   public boolean spr_u21C6__u251E_/* $VF was: spr⇆┞ */() {
      return this.spr_u203C_;
   }

   @Override
   public void spr_u2534__u2525_/* $VF was: spr┴┥ */(sprujo sprujo, long i, int j, int k, int[] aint, int l) {
      sprojp sprojp = new sprojp(k, l);
      sprbso[] asprbso1 = new sprbso[aint.length];
      boolean flag = true;
      sprbso[] asprbso = asprbso1;
      int j1 = 0;
      sprojp.spr_u2505__u2525_/* $VF was: spr┅┥ */(asprbso);

      for (int i1 = 0; j1 < aint.length; j1 = ++i1) {
         sprbso sprbso = sprojp.spr_u2525__u2525_/* $VF was: spr┥┥ */(j & 65535, sprujo, i + (aint[i1] & 65535));
         sprbso.spr_u2031_ = this;
         asprbso[i1] = sprbso;
         if ((j & 65535) == 9) {
            this.spr_u21C7__u251E_/* $VF was: spr⇇┞ */(true);
         }
      }

      this.spr_u06E9__u251E_/* $VF was: spr۩┞ */().spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprojp);
   }

   public sprdz spr_u06E9__u251E_/* $VF was: spr۩┞ */() {
      return this.spr_u2026_;
   }

   public int spr_u25CD__u251C_(int arg0, int arg1) {
      this.spr_uFE3C__u251E_();
      int recoveredValue0 = 0;
      com.spire.presentation.packages.sprvrx recoveredValue1 = ((com.spire.presentation.packages.sprskp)(this)).spr_u201D_;
      java.util.Iterator recoveredValue2 = ((java.lang.Iterable)(recoveredValue1)).iterator();
      java.util.Iterator recoveredValue3 = recoveredValue2;
      int recoveredValue4 = (int)(recoveredValue0);
      looprecoveredValue5: while (true) {
         boolean recoveredValue6 = ((java.util.Iterator)(recoveredValue3)).hasNext();
         if ((recoveredValue6 ? 1 : 0) == 0) {
            return (int)(recoveredValue4);
         } else {
            java.lang.Object recoveredValue7 = ((java.util.Iterator)(recoveredValue3)).next();
            com.spire.presentation.packages.sprbso recoveredValue8 = (com.spire.presentation.packages.sprbso)((java.lang.Object)(recoveredValue7));
            int recoveredValue9 = ((com.spire.presentation.packages.sprbso)(recoveredValue8)).spr_u25CD__u251C_((int)(arg0), (int)(arg1));
            int recoveredValue10 = recoveredValue9;
            if (recoveredValue9 == 0) {
               int recoveredValue11 = (int)(recoveredValue10);
               recoveredValue4 = recoveredValue11;
               continue looprecoveredValue5;
            } else {
               return (int)(recoveredValue10);
            }
         }
      }
   }

   public static sprwap[] spr_u2157__u2525_/* $VF was: spr⅗┥ */(long i, int[] aint, sprujo sprujo) {
      int j;
      sprwap[] asprwap1 = new sprwap[j = aint.length];
      boolean flag = true;
      sprwap[] asprwap = asprwap1;

      int k;
      for (int l = k = 0; l < j; l = k) {
         int i1 = k;
         sprwap sprwap = com.spire.presentation.packages.sprwap.spr_u2554__u2525_/* $VF was: spr╔┥ */(sprujo, i + (aint[k] & 65535));
         k++;
         asprwap[i1] = sprwap;
      }

      return asprwap;
   }


   public sprskp() {
      super();
      com.spire.presentation.packages.sprvrx recoveredValue1 = new com.spire.presentation.packages.sprvrx();
      this.spr_u2026_ = recoveredValue1;
      return;
   }

   private void spr_uFE3C__u251E_() {
      com.spire.presentation.packages.sprvrx recoveredValue0 = ((com.spire.presentation.packages.sprskp)(this)).spr_u201D_;
      if (!(recoveredValue0 == null)) {
         return;
      }
      java.lang.Object recoveredValue1 = com.spire.presentation.packages.sprskp.spr_u2020_;
      java.lang.Object recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprvrx recoveredValue36;
      java.util.Iterator recoveredValue37;
      monitorExitrecoveredValue3: {
synchronized ((java.lang.Object)(recoveredValue1)) {
      com.spire.presentation.packages.sprvrx recoveredValue5 = new com.spire.presentation.packages.sprvrx();
      com.spire.presentation.packages.sprvrx recoveredValue6 = recoveredValue5;
      com.spire.presentation.packages.sprdz recoveredValue7 = ((com.spire.presentation.packages.sprskp)(this)).spr_u06E9__u251E_();
      java.util.Iterator recoveredValue8 = ((java.lang.Iterable)(recoveredValue7)).iterator();
      java.util.Iterator recoveredValue9 = recoveredValue8;
      looprecoveredValue10: while (true) {
         boolean recoveredValue11 = ((java.util.Iterator)(recoveredValue9)).hasNext();
         if ((recoveredValue11 ? 1 : 0) == 0) {
            ((com.spire.presentation.packages.sprskp)(this)).spr_u201D_ = recoveredValue6;
            recoveredValue36 = (com.spire.presentation.packages.sprvrx)(recoveredValue6);
recoveredValue37 = (java.util.Iterator)(recoveredValue9);
            break monitorExitrecoveredValue3;
         } else {
            java.lang.Object recoveredValue13 = ((java.util.Iterator)(recoveredValue9)).next();
            com.spire.presentation.packages.sprojp recoveredValue14 = (com.spire.presentation.packages.sprojp)((java.lang.Object)(recoveredValue13));
            com.spire.presentation.packages.sprbso[] recoveredValue15 = ((com.spire.presentation.packages.sprojp)(recoveredValue14)).spr_u203B__u251E_();
            com.spire.presentation.packages.sprbso[] recoveredValue16 = recoveredValue15;
            int recoveredValue17 = recoveredValue15.length;
            int recoveredValue18 = recoveredValue17;
            int recoveredValue19 = 0;
            int recoveredValue20 = (int)(recoveredValue19);
            int recoveredValue21 = (int)(0);
            looprecoveredValue22: while (true) {
               if (recoveredValue21 >= recoveredValue18) {
                  continue looprecoveredValue10;
               } else {
                  com.spire.presentation.packages.sprbso recoveredValue23 = recoveredValue16[recoveredValue20];
                  com.spire.presentation.packages.sprbso recoveredValue24 = recoveredValue23;
                  boolean recoveredValue25 = ((java.lang.Object)(recoveredValue23) instanceof com.spire.presentation.packages.sprjip);
                  joinrecoveredValue26: {
            if ((recoveredValue25 ? 1 : 0) != 0) {
                     boolean recoveredValue27 = ((com.spire.presentation.packages.sprvrx)(recoveredValue6)).add((java.lang.Object)(recoveredValue24));
                     
                     break joinrecoveredValue26;
                  } else {
                     boolean recoveredValue29 = ((java.lang.Object)(recoveredValue24) instanceof com.spire.presentation.packages.sprllp);
                     if ((recoveredValue29 ? 1 : 0) == 0) {
                        
                        break joinrecoveredValue26;
                     } else {
                        boolean recoveredValue31 = ((com.spire.presentation.packages.sprvrx)(recoveredValue6)).add((java.lang.Object)(recoveredValue24));
                        
                        break joinrecoveredValue26;
                     }
                  }
                  }
                  int recoveredValue33 = recoveredValue20 + (1);
                  int recoveredValue34 = (int)(recoveredValue33);
                  int recoveredValue35 = (int)(recoveredValue33);
                  recoveredValue20 = recoveredValue34;
                  recoveredValue21 = recoveredValue35;
                  continue looprecoveredValue22;
               }
            }
         }
      }

      }
      }
      return;
   }
}
