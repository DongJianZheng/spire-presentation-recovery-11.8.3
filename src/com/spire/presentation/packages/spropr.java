package com.spire.presentation.packages;

import java.util.Iterator;

public class spropr extends sprljr {
   private String spr_u201C_;
   private String spr_u2018_;
   private sprtjr spr_u2020_;
   private sprsor spr_u2026_;
   private sprzhr spr_u203C_;
   private sprsor spr_u201D_ = sprsor.spr_u2020_;
   private String spr_u2031_;

   public sprzhr spr_u2534__u253C_/* $VF was: spr┴┼ */() {
      return this.spr_u203C_;
   }

   public String spr_u2510__u253C_/* $VF was: spr┐┼ */() {
      return this.spr_u2031_;
   }

   public spropr(sprcir sprcir) {
      this.spr_u2026_ = sprsor.spr_u2020_;
      this.spr_u2020_ = sprtjr.spr_u203C_;
      this.spr_u203C_ = sprzhr.spr_u2031_;
      Iterator iterator = sprcir.spr_u25D1_/* $VF was: spr◑ */().iterator();

      while (iterator.hasNext()) {
         sprhlr a;
         if ((a = (sprhlr)iterator.next()).spr_u2583_/* $VF was: spr▃ */() == sprhir.spr_u2020_) {
            this.spr_u201D_ = this.spr_u2513__u253C_/* $VF was: spr┓┼ */(a.spr_u2540_/* $VF was: spr╀ */());
         } else if (a.spr_u2583_/* $VF was: spr▃ */() == sprhir.spr_u2328_) {
            this.spr_u2026_ = this.spr_u2513__u253C_/* $VF was: spr┓┼ */(a.spr_u2540_/* $VF was: spr╀ */());
         } else if (a.spr_u2583_/* $VF was: spr▃ */() == sprhir.spr_u222C_) {
            this.spr_u2020_ = sprozz.spr_u2156__u201C_/* $VF was: spr⅖“ */("2\u0005'").equals(a.spr_u2540_/* $VF was: spr╀ */()) ? sprtjr.spr_u2026_ : sprtjr.spr_u203C_;
         } else if (a.spr_u2583_/* $VF was: spr▃ */() == sprhir.spr_u21A1_) {
            this.spr_u203C_ = "step".equals(a.spr_u2540_/* $VF was: spr╀ */()) ? sprzhr.spr_u2031_ : sprzhr.spr_u201D_;
         } else if (a.spr_u2583_/* $VF was: spr▃ */() == sprhir.spr_u2243_) {
            this.spr_u2018_ = a.spr_u2540_/* $VF was: spr╀ */();
         } else if (a.spr_u2583_/* $VF was: spr▃ */() == sprhir.spr_u232D_) {
            this.spr_u2031_ = a.spr_u2540_/* $VF was: spr╀ */();
         } else if (a.spr_u2583_/* $VF was: spr▃ */() == sprhir.spr_u2326_) {
            this.spr_u201C_ = a.spr_u2540_/* $VF was: spr╀ */();
         }
      }
   }

   public sprtjr spr_u2579__u253C_/* $VF was: spr╹┼ */() {
      return this.spr_u2020_;
   }

   public String spr_u201C__u253C_/* $VF was: spr“┼ */() {
      return this.spr_u201C_;
   }

   public sprsor spr_u2512__u253C_/* $VF was: spr┒┼ */() {
      return this.spr_u2026_;
   }

   public String spr_u2519__u253C_/* $VF was: spr┙┼ */() {
      return this.spr_u2018_;
   }

   public sprsor spr_u3181__u2506_/* $VF was: sprㆁ┆ */() {
      return this.spr_u201D_;
   }
}
