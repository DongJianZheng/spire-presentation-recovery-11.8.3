package com.spire.presentation.packages;


import com.spire.presentation.packages.sprhhn;
import com.spire.presentation.packages.sprpln;
import com.spire.presentation.packages.sprtea;
import com.spire.presentation.packages.sprthn;
import com.spire.presentation.packages.sprtt;
import com.spire.presentation.packages.sprwbp;
import com.spire.presentation.packages.sprxln;
@sprtea
public abstract class spruon implements sprtt {
   public void spr_u215F__u2509_/* $VF was: spr⅟┉ */(sprhhn sprhhn) {
   }

   public void spr_u2020__u2509_/* $VF was: spr†┉ */(sprxln sprxln) {
      if (sprxln.spr_u253F__u2509_/* $VF was: spr┿┉ */() != null) {
         this.spr_u2042__u2509_/* $VF was: spr⁂┉ */(sprxln.spr_u253F__u2509_/* $VF was: spr┿┉ */().spr_u2120__u2013_/* $VF was: spr℠– */());
      }

      if (sprxln.spr_u2120__u2013_/* $VF was: spr℠– */() != null) {
         this.spr_u2042__u2509_/* $VF was: spr⁂┉ */(sprxln.spr_u2120__u2013_/* $VF was: spr℠– */());
      }
   }

   @Override
   public byte[] spr_u2512__u00A9_/* $VF was: spr┒© */(byte[] abyte) {
      try {
         sprhhn sprhhn = new sprhhn(abyte);

         try {
            this.spr_u215F__u2509_/* $VF was: spr⅟┉ */(sprhhn);
            sprhhn.spr_u2109__u2509_/* $VF was: spr℉┉ */();
            return sprhhn.spr_u2013__u2508_/* $VF was: spr–┈ */();
         } finally {
            if (sprhhn != null) {
               sprhhn.spr_u215D__u2122_/* $VF was: spr⅝™ */();
            }
         }
      } catch (Exception exception) {
         return sprsto.spr_u2509__u251B_/* $VF was: spr┉┛ */();
      }
   }

   public void spr_uFE34__u250A_/* $VF was: spr︴┊ */(sprthn sprthn) {
      sprthn.spr_u2532__u2509_/* $VF was: spr┲┉ */(this.spr_u2502__u00AC_/* $VF was: spr│¬ */(sprthn.spr_u224C__u00B6_/* $VF was: spr≌¶ */()));
      sprthn.spr_u2550__u250A_/* $VF was: spr═┊ */(this.spr_u2502__u00AC_/* $VF was: spr│¬ */(sprthn.spr_u2507__u00AC_/* $VF was: spr┇¬ */()));
   }

   @Override
   public abstract sprwbp spr_u2502__u00AC_/* $VF was: spr│¬ */(sprwbp sprwbp);

   private /* synthetic */ void spr_u2042__u2509_(sprpln arg0) {
        if (arg0 == null) {
            return;
        }
        arg0.spr_u2328__u250A_((sprtt)this);
    }
}
