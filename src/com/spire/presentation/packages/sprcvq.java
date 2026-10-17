package com.spire.presentation.packages;

public class sprcvq extends sprrhq {
   private int spr_u2031_;

   public int spr_u2579__u2538_/* $VF was: spr╹┸ */() {
      return super.spr_u2031_.spr_u2534_/* $VF was: spr┴ */(this.spr_u201D_) & 0xFF;
   }

   public sprcvq(sprqdr sprqdr, int i) {
      super(sprqdr);
      this.spr_u2031_ = i;
   }

   public sprtpq spr_u257F__u252F_/* $VF was: spr╿┯ */() {
      byte a;
      if ((a = super.spr_u2031_.spr_u2534_/* $VF was: spr┴ */(this.spr_u201D_)) != 28 && ((a & 255) < 32 || (a & 255) >= 255)) {
         if ((a & 255) != 255) {
            return sprtpq.spr_u2031_;
         } else {
            return this.spr_u2031_ == 2 ? sprtpq.spr_u2020_ : sprtpq.spr_u2026_;
         }
      } else {
         return sprtpq.spr_u2026_;
      }
   }

   public int spr_u25A9__u2500_/* $VF was: spr▩─ */() {
      byte a;
      if ((a = super.spr_u2031_.spr_u2534_/* $VF was: spr┴ */(this.spr_u201D_)) == 28) {
         if (this.spr_u201D_ + 2 < super.spr_u2031_.spr_u2031__u2013_/* $VF was: spr‱– */()) {
            int i = super.spr_u2031_.spr_u2534_/* $VF was: spr┴ */(++this.spr_u201D_) & 255;
            int j = super.spr_u2031_.spr_u2534_/* $VF was: spr┴ */(++this.spr_u201D_) & 255;
            return (short)(i << 8 | j);
         }
      } else {
         if ((a & 255) <= 246) {
            return (a & 0xFF) - 139;
         }

         if ((a & 255) <= 250) {
            if (this.spr_u201D_ + 1 < super.spr_u2031_.spr_u2031__u2013_/* $VF was: spr‱– */()) {
               int i1 = super.spr_u2031_.spr_u2534_/* $VF was: spr┴ */(++this.spr_u201D_) & 255;
               return ((a & 0xFF) - 247) * 256 + i1 + 108;
            }
         } else if ((a & 255) <= 254) {
            if (this.spr_u201D_ + 1 < super.spr_u2031_.spr_u2031__u2013_/* $VF was: spr‱– */()) {
               int j1 = super.spr_u2031_.spr_u2534_/* $VF was: spr┴ */(++this.spr_u201D_) & 255;
               return -(((a & 0xFF) - 251) * 256) - j1 - 108;
            }
         } else if ((a & 255) == 255 && this.spr_u201D_ + 4 < super.spr_u2031_.spr_u2031__u2013_/* $VF was: spr‱– */()) {
            int k1 = super.spr_u2031_.spr_u2534_/* $VF was: spr┴ */(++this.spr_u201D_) & 255;
            int l1 = super.spr_u2031_.spr_u2534_/* $VF was: spr┴ */(++this.spr_u201D_) & 255;
            int k = super.spr_u2031_.spr_u2534_/* $VF was: spr┴ */(++this.spr_u201D_) & 255;
            int l = super.spr_u2031_.spr_u2534_/* $VF was: spr┴ */(++this.spr_u201D_) & 255;
            return k1 << 24 | l1 << 16 | k << 8 | l;
         }
      }

      return 0;
   }

   public String spr_u2547__u252F_/* $VF was: spr╇┯ */() {
      byte a;
      if (((a = super.spr_u2031_.spr_u2534_/* $VF was: spr┴ */(this.spr_u201D_)) & 255) > 31) {
         throw new sprpuq("Unkown object type in program.");
      }

      switch (a) {
         case 1:

            return sprbdd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f7\u0010!\t");
         case 2:
         case 9:
         case 13:
         case 15:
         case 16:
         case 17:
         case 28:
         default:
            return sprbdd.spr_u2156__u201C_/* $VF was: spr⅖“ */("*k%");
         case 3:
            return sprnas.spr_u2156__u201C_/* $VF was: spr⅖“ */("EVG@^");
         case 4:
            return sprbdd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012)\u000b2\u00010\u000b");
         case 5:
            return sprnas.spr_u2156__u201C_/* $VF was: spr⅖“ */("AIZKVQ\\");
         case 6:
            return sprbdd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f(\r*\u00010\u000b");
         case 7:
            return sprnas.spr_u2156__u201C_/* $VF was: spr⅖“ */("EIZKVQ\\");
         case 8:
            return sprbdd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00166\u00071\u00162\u00010\u000b");
         case 10:
            return sprnas.spr_u2156__u201C_/* $VF was: spr⅖“ */("FRI_VFGA");
         case 11:
            return sprbdd.spr_u2156__u201C_/* $VF was: spr⅖“ */("6\u00010\u00116\n");
         case 12:
            if (this.spr_u201D_ + 1 >= super.spr_u2031_.spr_u2031__u2013_/* $VF was: spr‱– */()) {
               return sprnas.spr_u2156__u201C_/* $VF was: spr⅖“ */("}\nr");
            } else {
               this.spr_u201D_++;
               switch (super.spr_u2031_.spr_u2534_/* $VF was: spr┴ */(this.spr_u201D_) & 0xFF) {
                  case 3:

                     return "and";
                  case 4:
                     return sprnas.spr_u2156__u201C_/* $VF was: spr⅖“ */("JA");
                  case 5:
                     return sprbdd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n+\u0010");
                  case 6:
                  case 7:
                  case 8:
                  case 13:
                  case 16:
                  case 17:
                  case 19:
                  case 25:
                  case 31:
                  case 32:
                  case 33:
                  default:
                     return sprbdd.spr_u2156__u201C_/* $VF was: spr⅖“ */("*k%");
                  case 9:
                     return sprnas.spr_u2156__u201C_/* $VF was: spr⅖“ */("RG@");
                  case 10:
                     return "add";
                  case 11:
                     return sprbdd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00171\u0006");
                  case 12:
                     return sprnas.spr_u2156__u201C_/* $VF was: spr⅖“ */("WLE");
                  case 14:
                     return sprbdd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n!\u0003");
                  case 15:
                     return sprnas.spr_u2156__u201C_/* $VF was: spr⅖“ */("@B");
                  case 18:
                     return "drop";
                  case 20:
                     return sprbdd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00141\u0010");
                  case 21:
                     return sprnas.spr_u2156__u201C_/* $VF was: spr⅖“ */("T@G");
                  case 22:
                     return sprbdd.spr_u2156__u201C_/* $VF was: spr⅖“ */("-\u0002!\b7\u0001");
                  case 23:
                     return "random";
                  case 24:
                     return sprnas.spr_u2156__u201C_/* $VF was: spr⅖“ */("^P_");
                  case 26:
                     return sprbdd.spr_u2156__u201C_/* $VF was: spr⅖“ */("7\u00156\u0010");
                  case 27:
                     return sprnas.spr_u2156__u201C_/* $VF was: spr⅖“ */("WPC");
                  case 28:
                     return sprbdd.spr_u2156__u201C_/* $VF was: spr⅖“ */("!\u001c'\f");
                  case 29:
                     return "index";
                  case 30:
                     return sprnas.spr_u2156__u201C_/* $VF was: spr⅖“ */("W\\I_");
                  case 34:
                     return sprbdd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f\"\b!\u001c");
                  case 35:
                     return sprnas.spr_u2156__u201C_/* $VF was: spr⅖“ */("C_@K");
                  case 36:
                     return sprbdd.spr_u2156__u201C_/* $VF was: spr⅖“ */(",\u0002(\u0001<U");
                  case 37:
                     return sprnas.spr_u2156__u201C_/* $VF was: spr⅖“ */("UIV]\u0002");
               }
            }
         case 14:
            return sprnas.spr_u2156__u201C_/* $VF was: spr⅖“ */("VKWF[DA");
         case 18:
            return sprbdd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f7\u0010!\t,\t");
         case 19:
            return sprnas.spr_u2156__u201C_/* $VF was: spr⅖“ */("MZKGHRVX");
         case 20:
            return sprbdd.spr_u2156__u201C_/* $VF was: spr⅖“ */("'\n0\u0016)\u00057\u000f");
         case 21:
            return sprnas.spr_u2156__u201C_/* $VF was: spr⅖“ */("AH\\SVQ\\");
         case 22:
            return sprbdd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f)\u000b2\u00010\u000b");
         case 23:
            return sprnas.spr_u2156__u201C_/* $VF was: spr⅖“ */("EVG@^M^");
         case 24:
            return sprbdd.spr_u2156__u201C_/* $VF was: spr⅖“ */("6\u00071\u00162\u0001(\r*\u0001");
         case 25:
            return sprnas.spr_u2156__u201C_/* $VF was: spr⅖“ */("W_L]@PPASV");
         case 26:
            return sprbdd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00122\u00071\u00162\u00010\u000b");
         case 27:
            return sprnas.spr_u2156__u201C_/* $VF was: spr⅖“ */("[MPPASVQ\\");
         case 29:
            return sprbdd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007%\b(\u00037\u0011&\u0016");
         case 30:
            return sprnas.spr_u2156__u201C_/* $VF was: spr⅖“ */("EMPPASVQ\\");
         case 31:
            return sprbdd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\f2\u00071\u00162\u00010\u000b");
      }
   }

   public double spr_u2592__u2530_/* $VF was: spr▒┰ */() {
      if ((super.spr_u2031_.spr_u2534_/* $VF was: spr┴ */(this.spr_u201D_) & 255) == 255 && this.spr_u201D_ + 4 < super.spr_u2031_.spr_u2031__u2013_/* $VF was: spr‱– */()) {
         int i = super.spr_u2031_.spr_u2534_/* $VF was: spr┴ */(++this.spr_u201D_) & 255;
         int j = super.spr_u2031_.spr_u2534_/* $VF was: spr┴ */(++this.spr_u201D_) & 255;
         int k = super.spr_u2031_.spr_u2534_/* $VF was: spr┴ */(++this.spr_u201D_) & 255;
         int l = super.spr_u2031_.spr_u2534_/* $VF was: spr┴ */(++this.spr_u201D_) & 255;
         int i1 = (short)(i << 8 | j);
         int j1 = k << 8 | l;
         return i1 + j1 / 65536.0;
      } else {
         return 0.0;
      }
   }
}
