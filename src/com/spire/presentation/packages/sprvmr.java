package com.spire.presentation.packages;


import com.spire.presentation.packages.sprcir;
import com.spire.presentation.packages.sprfor;
import com.spire.presentation.packages.sprhlr;
import com.spire.presentation.packages.sprior;
import com.spire.presentation.packages.sprjrs;
import com.spire.presentation.packages.sprljr;
import com.spire.presentation.packages.sprsor;
import com.spire.presentation.packages.sprusca;
import com.spire.presentation.packages.sprwir;
import java.util.Iterator;

public class sprvmr extends sprljr {
   private sprfor spr_u2020_;
   private sprsor spr_u2026_;
   private sprfor spr_u203C_;
   private static final sprusca spr_u201D_;
   private sprsor spr_u2031_;

   public sprsor spr_u232B__u253C_/* $VF was: spr⌫┼ */() {
      return this.spr_u2031_;
   }

   public sprfor spr_u2529__u253C_/* $VF was: spr┩┼ */() {
      return this.spr_u203C_;
   }

   public sprsor spr_u2018__u253D_/* $VF was: spr‘┽ */() {
      return this.spr_u2026_;
   }

   static {
      String[] astring = new String[4];
      boolean flag = true;
      astring[0] = "t";
      astring[1] = "b";
      astring[2] = "r";
      astring[3] = "l";
      spr_u201D_ = new sprusca(astring);
   }

   public sprvmr(sprcir sprcir) {
      this.spr_u2026_ = sprsor.spr_u2031_;
      this.spr_u203C_ = sprfor.spr_u203C_;
      this.spr_u2031_ = sprsor.spr_u2018_;
      this.spr_u2020_ = sprfor.spr_u2026_;
      this.spr_u2326__u253C_/* $VF was: spr⌦┼ */(sprior.spr_u203C_);
      this.spr_u2592__u253C_/* $VF was: spr▒┼ */(sprwir.spr_u2018_);
      Iterator iterator = sprcir.spr_u25D1_/* $VF was: spr◑ */().iterator();

      while (iterator.hasNext()) {
         sprhlr a;
         if ((a = (sprhlr)iterator.next()).spr_u2583_/* $VF was: spr▃ */().spr_u2540_/* $VF was: spr╀ */() == sprjrs.spr_u2042_.spr_u2540_/* $VF was: spr╀ */()) {
            this.spr_u2026_ = this.spr_u2513__u253C_/* $VF was: spr┓┼ */(a.spr_u2540_/* $VF was: spr╀ */());
         } else if (a.spr_u2583_/* $VF was: spr▃ */().spr_u2540_/* $VF was: spr╀ */() == sprjrs.spr_u2022_.spr_u2540_/* $VF was: spr╀ */()) {
            this.spr_u203C_ = this.spr_u3020__u253C_/* $VF was: spr〠┼ */(a.spr_u2540_/* $VF was: spr╀ */());
         } else if (a.spr_u2583_/* $VF was: spr▃ */().spr_u2540_/* $VF was: spr╀ */() == sprjrs.spr_u2511_.spr_u2540_/* $VF was: spr╀ */()) {
            this.spr_u2031_ = this.spr_u2513__u253C_/* $VF was: spr┓┼ */(a.spr_u2540_/* $VF was: spr╀ */());
         } else if (a.spr_u2583_/* $VF was: spr▃ */().spr_u2540_/* $VF was: spr╀ */() == sprjrs.spr_u2013_.spr_u2540_/* $VF was: spr╀ */()) {
            this.spr_u2020_ = this.spr_u3020__u253C_/* $VF was: spr〠┼ */(a.spr_u2540_/* $VF was: spr╀ */());
         } else if (a.spr_u2583_/* $VF was: spr▃ */().spr_u2540_/* $VF was: spr╀ */() == sprjrs.spr_u203B_.spr_u2540_/* $VF was: spr╀ */()) {
            this.spr_u2592__u253C_/* $VF was: spr▒┼ */(this.spr_u2509__u253C_/* $VF was: spr┉┼ */(a.spr_u2540_/* $VF was: spr╀ */()));
         } else if (a.spr_u2583_/* $VF was: spr▃ */().spr_u2540_/* $VF was: spr╀ */() == sprjrs.spr_u232B_.spr_u2540_/* $VF was: spr╀ */()) {
            this.spr_u2326__u253C_/* $VF was: spr⌦┼ */(this.spr_uFE3B__u253C_/* $VF was: spr︻┼ */(a.spr_u2540_/* $VF was: spr╀ */()));
         }
      }
   }

   public sprfor spr_u2583__u253C_/* $VF was: spr▃┼ */() {
      return this.spr_u2020_;
   }

   private /* synthetic */ sprfor spr_u3020__u253C_(String value) {
        switch (spr_u201D_.spr_u2327__u2157_(value)) {
            case 0: {
                return sprfor.spr_u2020_;
            }
            case 1: {
                return sprfor.spr_u2031_;
            }
            case 2: {
                return sprfor.spr_u201D_;
            }
            case 3: {
                return sprfor.spr_u203C_;
            }
        }
        return sprfor.spr_u2026_;
    }
}
