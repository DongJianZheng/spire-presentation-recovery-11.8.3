package com.spire.presentation.packages;

@sprtea
public class sprrpo extends sprkqo {
   private boolean spr_u203C_;
   private static final int spr_u201D_ = 131070;
   private sprtvp spr_u2031_ = sprtvp.spr_u2022__u2521_/* $VF was: spr•┡ */();

   public void spr_u2507__u2524_/* $VF was: spr┇┤ */(boolean i) {
      this.spr_u203C_ = (boolean)i;
   }

   public void spr_u2539__u251C_/* $VF was: spr┹├ */() {
      int i = 0;

      int j;
      for (int k = j = 0; k < this.spr_u215F__u251C_/* $VF was: spr⅟├ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */(); k = j) {
         if (this.spr_u215F__u251C_/* $VF was: spr⅟├ */().spr_u2534_/* $VF was: spr┴ */(j) % 2 != 0) {
            this.spr_u2507__u2524_/* $VF was: spr┇┤ */(false);
            return;
         }

         i = sprrgga.spr_u2042__u2022_/* $VF was: spr⁂• */(i, this.spr_u215F__u251C_/* $VF was: spr⅟├ */().spr_u2534_/* $VF was: spr┴ */(j++));
      }

      this.spr_u2507__u2524_/* $VF was: spr┇┤ */(i <= 131070);
   }

   @sprtea
   @Override
   public void spr_u2590__u251C_/* $VF was: spr▐├ */(sprruo sprruo) {
      int i;
      for (int j = i = 0; j < this.spr_u215F__u251C_/* $VF was: spr⅟├ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */(); j = ++i) {
         if (this.spr_u2505__u251C_/* $VF was: spr┅├ */()) {
            sprruo.spr_u2501__u2517_/* $VF was: spr━┗ */(this.spr_u215F__u251C_/* $VF was: spr⅟├ */().spr_u2534_/* $VF was: spr┴ */(i) / 2);
         } else {
            sprruo.spr_u2536__u2517_/* $VF was: spr┶┗ */(this.spr_u215F__u251C_/* $VF was: spr⅟├ */().spr_u2534_/* $VF was: spr┴ */(i));
         }
      }
   }

   public sprtvp spr_u215F__u251C_/* $VF was: spr⅟├ */() {
      return this.spr_u2031_;
   }

   public sprrpo() {
   }

   public static sprrpo spr_u2031__u2524_/* $VF was: spr‱┤ */(sprmzo sprmzo, long i, boolean j) {
      sprrpo sprrpo = new sprrpo((boolean)j);
      if (j) {
         int k = (int)((i & 4294967295L) / 2L);

         int l;
         for (int l1 = l = 0; l1 < k; l1 = l) {
            sprtvp sprtvpx = sprrpo.spr_u215F__u251C_/* $VF was: spr⅟├ */();
            int i2 = sprmzo.spr_u201C__u2514_/* $VF was: spr“└ */() & 65535;
            l++;
            sprtvpx.spr_u2554__u00B6_/* $VF was: spr╔¶ */(i2 * 2);
         }
      } else {
         int i1 = (int)((i & 4294967295L) / 4L);

         int j1;
         for (int k1 = j1 = 0; k1 < i1; k1 = j1) {
            sprtvp sprtvp = sprrpo.spr_u215F__u251C_/* $VF was: spr⅟├ */();
            j1++;
            sprtvp.spr_u2554__u00B6_/* $VF was: spr╔¶ */(sprmzo.spr_u232C__u2503_/* $VF was: spr⌬┃ */());
         }
      }

      return sprrpo;
   }

   public sprrpo(boolean i) {
      this.spr_u203C_ = (boolean)i;
   }

   public boolean spr_u2505__u251C_/* $VF was: spr┅├ */() {
      return this.spr_u203C_;
   }
}
