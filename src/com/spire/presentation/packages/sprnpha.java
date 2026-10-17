package com.spire.presentation.packages;

public class sprnpha extends sprkcha {
   private int spr_u201D_;
   private boolean spr_u2031_;

   public sprnpha(sprnaha sprnaha) {
      super(sprnaha);
   }

   @Override
   public boolean spr_u251C__u21A1__uFEFF__u2014_/* $VF was: spr├↡﻿— */() {
      if (this.spr_u2031_) {
         return false;
      }

      if (this.spr_u203C_.spr_u322E__u20DE__u06E9__uFEFF__u2014_/* $VF was: spr㈮⃞۩﻿— */()) {
         this.spr_u201D_++;
         return true;
      }

      for (sprnpha sprnpha = this; sprnpha.spr_u201D_ != 0; this.spr_u201D_--) {
         if (this.spr_u203C_.spr_u252F__uFE3B__uFEFF__u2014_/* $VF was: spr┯︻﻿— */()) {
            return true;
         }

         if (!this.spr_u203C_.spr_u322B__u20E1__u06E9__uFEFF__u2014_/* $VF was: spr㈫⃡۩﻿— */()) {
            throw new sprmxga(
               new StringBuilder()
                  .insert(
                     0,
                     sprncs.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                        "\u0014\f%\u000b2\u0017#Y9\u00163\u001cw\u0010$Y%\u001c:\u0016!\u001c3Y \u0011>\u00152Y>\rw\n?\u0016\"\u00153Y9\u0016#Y5\u001c{Y8\u000bw\r?\u001c%\u001cw\u0018%\u001cw\n8\u00142Y5\f0\nw\u00109Y#\u00112Y\u000f)6\r?76\u000f>\u001e6\r8\u000bw\u0010:\t;\u001c:\u001c9\r6\r>\u00169Y4\u00156\n$Cw"
                     )
                  )
                  .append(sprriia.spr_u233E__u2022_/* $VF was: spr⌾• */(this.spr_u203C_))
                  .toString()
            );
         }

         sprnpha = this;
      }

      this.spr_u2031_ = true;
      return false;
   }

   @Override
   public sprxxga spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      return new sprnpha(this);
   }
}
