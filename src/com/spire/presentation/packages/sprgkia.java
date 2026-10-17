package com.spire.presentation.packages;

public class sprgkia implements sprkq {
   private String spr_u2026_;
   private sprcmha spr_u203C_;
   private int spr_u201D_;
   private String spr_u2031_;

   public int spr_u25A1__u2242__uFEFF__u2014_/* $VF was: spr□≂﻿— */() {
      return this.spr_u201D_;
   }

   public String spr_u2579__u2242__uFEFF__u2014_/* $VF was: spr╹≂﻿— */() {
      if (this.spr_u2031_ == null) {
         String s;
         sprgkia sprgkia;
         switch (this.spr_u201D_) {
            case 0:

               s = spronb.spr_u2156__u201C_/* $VF was: spr⅖“ */("n\f@\u0017L\u0016L\u0003WEt\fMV\u00116\u0003");
               sprgkia = this;
               break;
            case 1:
               if (this.spr_u203C_.spr_uFE3C__u21AE__uFEFF__u2014_/* $VF was: spr︼↮﻿— */() <= 4
                  && (this.spr_u203C_.spr_uFE3C__u21AE__uFEFF__u2014_/* $VF was: spr︼↮﻿— */() != 4 || this.spr_u203C_.spr_u2509__u21AE__uFEFF__u2014_/* $VF was: spr┉↮﻿— */() <= 0)) {
                  s = spronb.spr_u2156__u201C_/* $VF was: spr⅖“ */("n\f@\u0017L\u0016L\u0003WEt\fM\u0001L\u0012PE\u001aP\u0003");
                  sprgkia = this;
                  break;
               }

               s = sprwor.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001bR5I9H9]\"\u001b\u0001R8_9L%\u001bo\u0003v");
               sprgkia = this;
               break;
            case 2:
               s = sprwor.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001bR5I9H9]\"\u001b\u0001R8_9L%\u001b\u0018ov");
               sprgkia = this;
               break;
            case 3:
               s = sprwor.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001bR5I9H9]\"\u001b\u0001R8_9L%\u001b\u0015~v");
               sprgkia = this;
               break;
            case 4:
            case 128:
               s = spronb.spr_u2156__u201C_/* $VF was: spr⅖“ */("v\u000bJ\u001d\u0003");
               sprgkia = this;
               break;
            case 5:
               s = sprwor.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000ey9Cv");
               sprgkia = this;
               break;
            case 6:
               s = spronb.spr_u2156__u201C_/* $VF was: spr⅖“ */("n\u0004@El6\u0003=\u0003");
               sprgkia = this;
               break;
            case 7:
               s = sprwor.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001bZ5\u001b\u0019hv");
               sprgkia = this;
               break;
            case 8:
               s = spronb.spr_u2156__u201C_/* $VF was: spr⅖“ */("l6\fW\u0003");
               sprgkia = this;
               break;
            default:
               s = sprwor.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007#U=U9L8\u0005v");
               sprgkia = this;
         }

         if (sprraia.spr_u2551__u2540_/* $VF was: spr║╀ */(sprgkia.spr_u2026_)) {
            this.spr_u2031_ = s + this.spr_u203C_.toString();
            return this.spr_u2031_;
         }

         this.spr_u2031_ = new StringBuilder().insert(0, s).append(this.spr_u203C_.spr_u2243_/* $VF was: spr≃ */(2)).append(" ").append(this.spr_u2026_).toString();
      }

      return this.spr_u2031_;
   }

   public sprgkia(int i, sprcmha sprcmha, String s) {
      if (i < 0 || i > 8) {
         throw new sprquha(spronb.spr_u2156__u201C_/* $VF was: spr⅖“ */("j\tO\u0000D\u0004OES\tB\u0011E\nQ\b\u0003,G"));
      }

      if (sprcmha == null) {
         throw new sprkyja("version");
      }

      this.spr_u201D_ = i;
      this.spr_u203C_ = (sprcmha)sprcmha.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
      this.spr_u2026_ = s;
   }

   public sprgkia(int i, sprcmha sprcmha) {
      this(i, sprcmha, null);
   }

   @Override
   public Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      return new sprgkia(this.spr_u201D_, this.spr_u203C_);
   }

   @Override
   public String toString() {
      return this.spr_u2579__u2242__uFEFF__u2014_/* $VF was: spr╹≂﻿— */();
   }

   public sprcmha spr_u2031__u2243__uFEFF__u2014_/* $VF was: spr‱≃﻿— */() {
      return this.spr_u203C_;
   }

   public String spr_u222C__u2242__uFEFF__u2014_/* $VF was: spr∬≂﻿— */() {
      return this.spr_u2026_ == null ? sprraia.spr_u201D_ : this.spr_u2026_;
   }
}
