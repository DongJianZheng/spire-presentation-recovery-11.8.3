package com.spire.presentation.packages;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

public class sprgcr implements sprdha {
   private ArrayList<sprjbr> spr_u2031_ ;

   @Override
   public sprjbr spr_u3028__u00AE_/* $VF was: spr〨® */(sprtsq[] asprtsq, sprdda sprdda) {
      sprnxq sprnxq = sprnxq.class.isInstance(sprdda) ? (sprnxq)sprdda : null;
      if (null == sprnxq) {
         return null;
      }

      ArrayList arraylist = null;
      if (null != asprtsq) {
         Collections.addAll(arraylist = new ArrayList(), asprtsq);
      }

      Iterator iterator = this.spr_u2031_.iterator();

      label43:
      while (true) {
         for (Iterator iterator1 = iterator; iterator1.hasNext(); iterator1 = iterator) {
            sprjbr sprjbr = (sprjbr)iterator.next();
            if (null == arraylist || arraylist.contains(sprjbr.spr_u203C__u00AE_/* $VF was: spr‼® */())) {
               if (sprnxq.spr_u215A__u00A9_/* $VF was: spr⅚© */().equals(sprjbr.spr_u215C__u251C_/* $VF was: spr⅜├ */())
                  || sprnxq.spr_u215A__u00A9_/* $VF was: spr⅚© */().equals(sprjbr.spr_u215A__u00A9_/* $VF was: spr⅚© */())) {
                  return sprjbr;
               }
               continue label43;
            }
         }

         return null;
      }
   }

   public void spr_u232B__u2538_/* $VF was: spr⌫┸ */(String s) {
      sprxfa a;
      if ((a = sprybr.spr_u232C__u2527_/* $VF was: spr⌬┧ */().spr_u251A__u2538_/* $VF was: spr┚┸ */().spr_u2593__u00AE_/* $VF was: spr▓® */(s)) != null) {
         sprjbr[] asprjbr = a.spr_u25CF__u00AE_/* $VF was: spr●® */();
         Collections.addAll(this.spr_u2031_, asprjbr);
      }
   }

   @Override
   public sprjbr spr_u2593__u00A9_/* $VF was: spr▓© */(sprdda sprdda) {
      return this.spr_u3028__u00AE_/* $VF was: spr〨® */(null, sprdda);
   }

   


   public sprgcr() {
      super();
      java.util.ArrayList recoveredValue1 = new java.util.ArrayList();
      this.spr_u2031_ = (java.util.ArrayList<com.spire.presentation.packages.sprjbr>)(recoveredValue1);
      this.spr_u2593__u2538_();
      return;
   }

   private void spr_u2593__u2538_() {
      java.lang.String[] recoveredValue0 = new java.lang.String[0];
      java.lang.String[] recoveredValue1 = recoveredValue0;
      java.lang.String[] recoveredValue2 = (java.lang.String[])(recoveredValue1);
      java.lang.String[] recoveredValue25;
      tryExitrecoveredValue3: {
try {
         java.lang.String[] recoveredValue4 = com.spire.presentation.packages.sprafp.spr_u00AE__u2527_();
         java.lang.String[] recoveredValue5 = recoveredValue4;
         recoveredValue2 = (java.lang.String[])(recoveredValue5);
         recoveredValue25 = (java.lang.String[])(recoveredValue5);
         break tryExitrecoveredValue3;
      } catch (java.lang.Exception recoveredValue7) {
         java.lang.String[] recoveredValue8 = recoveredValue2;
         ((java.lang.Exception)(recoveredValue7)).printStackTrace();
         java.lang.String[] recoveredValue9 = recoveredValue8;
         int recoveredValue10 = recoveredValue9.length;
         int recoveredValue11 = recoveredValue10;
         int recoveredValue12 = 0;
         int recoveredValue13 = (int)(recoveredValue12);
         int recoveredValue14 = (int)(0);
         looprecoveredValue15: while (true) {
            if (recoveredValue14 >= recoveredValue11) {
               return;
            } else {
               java.lang.String recoveredValue16 = recoveredValue9[recoveredValue13];
               java.lang.String recoveredValue17 = recoveredValue16;
               boolean recoveredValue18 = ((java.lang.String)(recoveredValue16)).isEmpty();
               if ((recoveredValue18 ? 1 : 0) != 0) {
                  int recoveredValue19 = recoveredValue13 + (1);
                  int recoveredValue20 = (int)(recoveredValue19);
                  int recoveredValue21 = (int)(recoveredValue19);
                  recoveredValue13 = recoveredValue20;
                  recoveredValue14 = recoveredValue21;
                  continue looprecoveredValue15;
               } else {
                  ((com.spire.presentation.packages.sprgcr)(this)).spr_u232B__u2538_((java.lang.String)(recoveredValue17));
                  int recoveredValue22 = recoveredValue13 + (1);
                  int recoveredValue23 = (int)(recoveredValue22);
                  int recoveredValue24 = (int)(recoveredValue22);
                  recoveredValue13 = recoveredValue23;
                  recoveredValue14 = recoveredValue24;
                  continue looprecoveredValue15;
               }
            }
         }
      }
      }
      java.lang.String[] recoveredValue26 = recoveredValue25;
      int recoveredValue27 = recoveredValue26.length;
      int recoveredValue28 = recoveredValue27;
      int recoveredValue29 = 0;
      int recoveredValue30 = (int)(recoveredValue29);
      int recoveredValue31 = (int)(0);
      looprecoveredValue32: while (true) {
         if (recoveredValue31 >= recoveredValue28) {
            return;
         } else {
            java.lang.String recoveredValue33 = recoveredValue26[recoveredValue30];
            java.lang.String recoveredValue34 = recoveredValue33;
            boolean recoveredValue35 = ((java.lang.String)(recoveredValue33)).isEmpty();
            if ((recoveredValue35 ? 1 : 0) != 0) {
               int recoveredValue36 = recoveredValue30 + (1);
               int recoveredValue37 = (int)(recoveredValue36);
               int recoveredValue38 = (int)(recoveredValue36);
               recoveredValue30 = recoveredValue37;
               recoveredValue31 = recoveredValue38;
               continue looprecoveredValue32;
            } else {
               ((com.spire.presentation.packages.sprgcr)(this)).spr_u232B__u2538_((java.lang.String)(recoveredValue34));
               int recoveredValue39 = recoveredValue30 + (1);
               int recoveredValue40 = (int)(recoveredValue39);
               int recoveredValue41 = (int)(recoveredValue39);
               recoveredValue30 = recoveredValue40;
               recoveredValue31 = recoveredValue41;
               continue looprecoveredValue32;
            }
         }
      }
   }
}
