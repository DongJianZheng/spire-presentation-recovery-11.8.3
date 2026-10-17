package com.spire.presentation.packages;

@sprtea
public class sprruz extends sprftz {
   private int spr_u203C_;
   private int spr_u201D_ = 0;
   @sprtea
   public static final int spr_u2031_ = 0;

   @sprtea
   public void spr_u2555__u25D0_/* $VF was: spr╕◐ */(int i) {
      int j = i < -2 ? -2 : (i > 2 ? 2 : i);
      if (j != 0) {
         this.spr_u201D_ = j;
      }
   }

   @sprtea
   @Override
   public int spr_u3181__u25D0_/* $VF was: sprㆁ◐ */() {
      return this.spr_u203C_;
   }

   @sprtea
   @Override
   public boolean spr_u2042__u25CF_/* $VF was: spr⁂● */(sprdzz sprdzz) {
      return spr_u252C__u25D0_/* $VF was: spr┬◐ */(sprdzz);
   }

   @sprtea
   public sprruz(int i) {
      switch (i) {
         case 7:
         case 8:
         case 11:
         case 12:
         case 14:
         case 16:
         case 24:
         case 25:

            this.spr_u203C_ = i;
            return;
         case 9:
         case 10:
         case 13:
         case 15:
         case 17:
         case 18:
         case 19:
         case 20:
         case 21:
         case 22:
         case 23:
         default:
            throw new IllegalStateException(sprqnaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0010>.?2>e=$$-p*2/5&$e$<  ~"));
      }
   }

   @sprtea
   @Override
   public boolean spr_u252D__u25D0_/* $VF was: spr┭◐ */() {
      return false;
   }

   @sprtea
   public int spr_u215B__u25D0_/* $VF was: spr⅛◐ */() {
      return this.spr_u201D_;
   }

   @sprtea
   @Override
   public boolean spr_u233B__u25D0_/* $VF was: spr⌻◐ */() {
      return false;
   }
}
