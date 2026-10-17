package com.spire.presentation.packages;

@sprtea
public class sprrmo {
   private int spr_u2018_;
   private sprsuja spr_u2020_;
   private sprsuja spr_u2026_;
   private sprphja spr_u203C_;
   private sprqgp spr_u201D_;
   private sprphja spr_u2031_;

   public sprphja spr_u2518__u2518_/* $VF was: spr┘┘ */() {
      return this.spr_u2031_;
   }

   public int spr_u2518__u2515_/* $VF was: spr┘┕ */() {
      return this.spr_u2018_;
   }

   public sprsuja spr_u2022__u2515_/* $VF was: spr•┕ */() {
      return this.spr_u2026_;
   }

   public void spr_u2526__u2515_/* $VF was: spr┦┕ */(sprphja sprphja) {
      this.spr_u2031_ = sprphja;
   }

   public void spr_u2521__u2518_/* $VF was: spr┡┘ */(sprphja sprphja) {
      this.spr_u203C_ = sprphja;
   }

   public void spr_u21A1__u2515_/* $VF was: spr↡┕ */(int i) {
      this.spr_u2018_ = i;
   }

   public sprsuja spr_u3027__u2518_/* $VF was: spr〧┘ */() {
      return this.spr_u2020_;
   }

      public sprrmo(int arg0, com.spire.presentation.packages.sprsuja arg1, com.spire.presentation.packages.sprphja arg2, com.spire.presentation.packages.sprsuja arg3, com.spire.presentation.packages.sprphja arg4, com.spire.presentation.packages.sprqgp arg5) {
      super();
      ((com.spire.presentation.packages.sprrmo)(this)).spr_u21A1__u2515_((int)(arg0));
      ((com.spire.presentation.packages.sprrmo)(this)).spr_u2159__u2518_((com.spire.presentation.packages.sprsuja)(arg1));
      ((com.spire.presentation.packages.sprrmo)(this)).spr_u2526__u2515_((com.spire.presentation.packages.sprphja)(arg2));
      ((com.spire.presentation.packages.sprrmo)(this)).spr_u250D__u2518_((com.spire.presentation.packages.sprsuja)(arg3));
      ((com.spire.presentation.packages.sprrmo)(this)).spr_u2521__u2518_((com.spire.presentation.packages.sprphja)(arg4));
      this.spr_u201D_ = arg5;
      return;
   }


   public sprqgp spr_u250E__u2518_/* $VF was: spr┎┘ */() {
      return this.spr_u201D_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 4 ^ 5;
      int l1 = (3 ^ 5) << 4;
      int i2 = 1 << 3 ^ 2;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public void spr_u250D__u2518_/* $VF was: spr┍┘ */(sprsuja sprsuja) {
      this.spr_u2020_ = sprsuja;
   }

   public void spr_u2159__u2518_/* $VF was: spr⅙┘ */(sprsuja sprsuja) {
      this.spr_u2026_ = sprsuja;
   }

   public sprphja spr_u2158__u2518_/* $VF was: spr⅘┘ */() {
      return this.spr_u203C_;
   }
}
