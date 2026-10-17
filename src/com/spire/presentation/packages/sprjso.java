package com.spire.presentation.packages;


import com.spire.presentation.packages.sprbnja;
import com.spire.presentation.packages.sprero;
import com.spire.presentation.packages.sprgmja;
import com.spire.presentation.packages.sprlqo;
import com.spire.presentation.packages.sprnro;
import com.spire.presentation.packages.sprpeja;
import com.spire.presentation.packages.sprrgja;
import com.spire.presentation.packages.sprtea;
import com.spire.presentation.packages.sprtlia;
import com.spire.presentation.packages.sprvkja;
@sprtea
public class sprjso {
   private static final int spr_u201D_ = 500;
   private boolean spr_u2031_;

   public sprvkja spr_u2247__u251C_/* $VF was: spr≇├ */(sprvkja sprvkja) {
      this.spr_u2031_ = true;
      sprnro sprnro = spr_u25A9__u251B_/* $VF was: spr▩┛ */(sprvkja);
      sprvkja sprvkjax;
      (sprvkjax = new sprvkja(sprvkja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprvkja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), 196865))
         .spr_u215F__u2517_/* $VF was: spr⅟┗ */(sprvkja.spr_u2026__u2513_/* $VF was: spr…┓ */(), sprvkja.spr_u2544__u250F_/* $VF was: spr╄┏ */());
      sprbnja sprbnja = sprvkjax.spr_u2515__u233C__uFEFF__u2014_/* $VF was: spr┕⌼﻿— */(
         new sprpeja(0, 0, sprvkjax.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprvkjax.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()), 2, 196865
      );
      byte[] abyte = this.spr_u21C6__u251C_/* $VF was: spr⇆├ */(sprnro, sprbnja.spr_u25D1__u251B_/* $VF was: spr◑┛ */());
      sprtlia.spr_u2508__u222F__uFEFF__u2014_/* $VF was: spr┈∯﻿— */(abyte, 0, sprbnja.spr_u233A__u251C_/* $VF was: spr⌺├ */(), abyte.length);
      sprvkjax.spr_u2326__u2120_/* $VF was: spr⌦℠ */(sprbnja);
      return sprvkjax;
   }

   public byte[] spr_u2514__u251B_/* $VF was: spr└┛ */(sprvkja sprvkja) {
      sprnro sprnro;
      int i = (sprnro = spr_u25A9__u251B_/* $VF was: spr▩┛ */(sprvkja)).spr_u222B__u00AC_/* $VF was: spr∫¬ */() / 8 + (sprnro.spr_u222B__u00AC_/* $VF was: spr∫¬ */() % 8 > 0 ? 1 : 0);
      return this.spr_u21C6__u251C_/* $VF was: spr⇆├ */(sprnro, i);
   }

   @sprtea
   public static sprnro spr_u25A9__u251B_/* $VF was: spr▩┛ */(sprvkja sprvkja) {
      sprvkja sprvkjax = null;

      try {
         if (sprvkja.spr_u2582__u2517_/* $VF was: spr▂┗ */() != 2498570) {
            sprvkja sprvkjaxx = sprvkjax = new sprvkja(sprvkja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprvkja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), 2498570);
            sprvkjaxx.spr_u215F__u2517_/* $VF was: spr⅟┗ */(sprvkja.spr_u2026__u2513_/* $VF was: spr…┓ */(), sprvkja.spr_u2544__u250F_/* $VF was: spr╄┏ */());
            sprfrja sprfrja = sprero.spr_u2592__u251A_/* $VF was: spr▒┚ */(sprvkjaxx);

            try {
               sprfrja.spr_u2504__u2339__uFEFF__u2014_/* $VF was: spr┄⌹﻿— */(sprvkja, 0, 0);
            } finally {
               if (sprfrja != null) {
                  sprfrja.dispose();
               }
            }
         } else {
            sprvkjax = sprvkja;
         }

         sprbnja sprbnja = sprvkjax.spr_u2515__u233C__uFEFF__u2014_/* $VF was: spr┕⌼﻿— */(
            new sprpeja(0, 0, sprvkjax.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprvkjax.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()), 1, 2498570
         );
         sprnro sprnro = new sprnro(sprbnja);
         sprvkjax.spr_u2326__u2120_/* $VF was: spr⌦℠ */(sprbnja);
         return sprnro;
      } finally {
         if (sprvkjax != sprvkja && sprvkjax != null) {
            sprvkjax.dispose();
         }
      }
   }

   private /* synthetic */ byte[] spr_u21C6__u251C_(sprnro arg0, int arg1) {
        int n;
        byte[] byArray = new byte[arg1 * arg0.spr_u2525__uFEFF__u2014_()];
        sprlqo sprlqo2 = new sprlqo(byArray);
        int n2 = n = 0;
        while (n2 < arg0.spr_u2525__uFEFF__u2014_()) {
            int n3 = n * arg0.spr_u25D1__u251B_();
            sprlqo2.spr_u2447__u224C_(n * arg1);
            this.spr_u25A6__u251B_(arg0, sprlqo2, n3);
            n2 = ++n;
        }
        sprlqo2.spr_u222D__u00AE_();
        return byArray;
    }

   private void spr_u25A6__u251B_(com.spire.presentation.packages.sprnro arg0, com.spire.presentation.packages.sprlqo arg1, int arg2) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(arg2);
      int recoveredValue2 = (int)(recoveredValue0);
      int recoveredValue3 = (int)(0);
      looprecoveredValue4: while (true) {
         int recoveredValue5 = ((com.spire.presentation.packages.sprnro)(arg0)).spr_u222B__u00AC_();
         if (recoveredValue3 >= recoveredValue5) {
            return;
         } else {
            byte[] recoveredValue6 = ((com.spire.presentation.packages.sprnro)(arg0)).spr_u00A7__u00AC_();
            byte recoveredValue7 = recoveredValue6[recoveredValue1];
            int recoveredValue8 = (recoveredValue7 & 255);
            byte[] recoveredValue9 = ((com.spire.presentation.packages.sprnro)(arg0)).spr_u00A7__u00AC_();
            int recoveredValue10 = (recoveredValue1 + 1);
            byte recoveredValue11 = recoveredValue9[recoveredValue10];
            int recoveredValue12 = (recoveredValue11 & 255);
            int recoveredValue13 = (recoveredValue8 + recoveredValue12);
            byte[] recoveredValue14 = ((com.spire.presentation.packages.sprnro)(arg0)).spr_u00A7__u00AC_();
            int recoveredValue15 = (recoveredValue1 + 2);
            byte recoveredValue16 = recoveredValue14[recoveredValue15];
            int recoveredValue17 = (recoveredValue16 & 255);
            int recoveredValue18 = (recoveredValue13 + recoveredValue17);
            int recoveredValue19 = recoveredValue18;
            boolean recoveredValue20 = ((com.spire.presentation.packages.sprjso)(this)).spr_u2031_;
            if ((recoveredValue20 ? 1 : 0) == 0) {
               if (recoveredValue19 >= 500) {
                  int recoveredValue21 = 0;
                  if (recoveredValue21 == 0) {
                     ((com.spire.presentation.packages.sprlqo)(arg1)).spr_u222C__u2516_();
                     int recoveredValue22 = recoveredValue2 + (1);
                     int recoveredValue23 = recoveredValue1 + (4);
                     int recoveredValue24 = (int)(recoveredValue23);
                     int recoveredValue25 = (int)(recoveredValue22);
                     int recoveredValue26 = (int)(recoveredValue22);
                     recoveredValue1 = recoveredValue24;
                     recoveredValue2 = recoveredValue25;
                     recoveredValue3 = recoveredValue26;
                     continue looprecoveredValue4;
                  } else {
                     ((com.spire.presentation.packages.sprlqo)(arg1)).spr_u252D__u2516_();
                     ((com.spire.presentation.packages.sprlqo)(arg1)).spr_u222C__u2516_();
                     int recoveredValue27 = recoveredValue2 + (1);
                     int recoveredValue28 = recoveredValue1 + (4);
                     int recoveredValue29 = (int)(recoveredValue28);
                     int recoveredValue30 = (int)(recoveredValue27);
                     int recoveredValue31 = (int)(recoveredValue27);
                     recoveredValue1 = recoveredValue29;
                     recoveredValue2 = recoveredValue30;
                     recoveredValue3 = recoveredValue31;
                     continue looprecoveredValue4;
                  }
               } else {
                  int recoveredValue32 = 1;
                  if (recoveredValue32 == 0) {
                     ((com.spire.presentation.packages.sprlqo)(arg1)).spr_u222C__u2516_();
                     int recoveredValue33 = recoveredValue2 + (1);
                     int recoveredValue34 = recoveredValue1 + (4);
                     int recoveredValue35 = (int)(recoveredValue34);
                     int recoveredValue36 = (int)(recoveredValue33);
                     int recoveredValue37 = (int)(recoveredValue33);
                     recoveredValue1 = recoveredValue35;
                     recoveredValue2 = recoveredValue36;
                     recoveredValue3 = recoveredValue37;
                     continue looprecoveredValue4;
                  } else {
                     ((com.spire.presentation.packages.sprlqo)(arg1)).spr_u252D__u2516_();
                     ((com.spire.presentation.packages.sprlqo)(arg1)).spr_u222C__u2516_();
                     int recoveredValue38 = recoveredValue2 + (1);
                     int recoveredValue39 = recoveredValue1 + (4);
                     int recoveredValue40 = (int)(recoveredValue39);
                     int recoveredValue41 = (int)(recoveredValue38);
                     int recoveredValue42 = (int)(recoveredValue38);
                     recoveredValue1 = recoveredValue40;
                     recoveredValue2 = recoveredValue41;
                     recoveredValue3 = recoveredValue42;
                     continue looprecoveredValue4;
                  }
               }
            } else {
               if (recoveredValue19 <= 500) {
                  int recoveredValue43 = 0;
                  if (recoveredValue43 == 0) {
                     ((com.spire.presentation.packages.sprlqo)(arg1)).spr_u222C__u2516_();
                     int recoveredValue44 = recoveredValue2 + (1);
                     int recoveredValue45 = recoveredValue1 + (4);
                     int recoveredValue46 = (int)(recoveredValue45);
                     int recoveredValue47 = (int)(recoveredValue44);
                     int recoveredValue48 = (int)(recoveredValue44);
                     recoveredValue1 = recoveredValue46;
                     recoveredValue2 = recoveredValue47;
                     recoveredValue3 = recoveredValue48;
                     continue looprecoveredValue4;
                  } else {
                     ((com.spire.presentation.packages.sprlqo)(arg1)).spr_u252D__u2516_();
                     ((com.spire.presentation.packages.sprlqo)(arg1)).spr_u222C__u2516_();
                     int recoveredValue49 = recoveredValue2 + (1);
                     int recoveredValue50 = recoveredValue1 + (4);
                     int recoveredValue51 = (int)(recoveredValue50);
                     int recoveredValue52 = (int)(recoveredValue49);
                     int recoveredValue53 = (int)(recoveredValue49);
                     recoveredValue1 = recoveredValue51;
                     recoveredValue2 = recoveredValue52;
                     recoveredValue3 = recoveredValue53;
                     continue looprecoveredValue4;
                  }
               } else {
                  int recoveredValue54 = 1;
                  if (recoveredValue54 == 0) {
                     ((com.spire.presentation.packages.sprlqo)(arg1)).spr_u222C__u2516_();
                     int recoveredValue55 = recoveredValue2 + (1);
                     int recoveredValue56 = recoveredValue1 + (4);
                     int recoveredValue57 = (int)(recoveredValue56);
                     int recoveredValue58 = (int)(recoveredValue55);
                     int recoveredValue59 = (int)(recoveredValue55);
                     recoveredValue1 = recoveredValue57;
                     recoveredValue2 = recoveredValue58;
                     recoveredValue3 = recoveredValue59;
                     continue looprecoveredValue4;
                  } else {
                     ((com.spire.presentation.packages.sprlqo)(arg1)).spr_u252D__u2516_();
                     ((com.spire.presentation.packages.sprlqo)(arg1)).spr_u222C__u2516_();
                     int recoveredValue60 = recoveredValue2 + (1);
                     int recoveredValue61 = recoveredValue1 + (4);
                     int recoveredValue62 = (int)(recoveredValue61);
                     int recoveredValue63 = (int)(recoveredValue60);
                     int recoveredValue64 = (int)(recoveredValue60);
                     recoveredValue1 = recoveredValue62;
                     recoveredValue2 = recoveredValue63;
                     recoveredValue3 = recoveredValue64;
                     continue looprecoveredValue4;
                  }
               }
            }
         }
      }
   }
}
