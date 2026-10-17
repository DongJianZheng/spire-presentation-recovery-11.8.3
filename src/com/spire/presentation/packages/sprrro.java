package com.spire.presentation.packages;

@sprtea
public class sprrro {
   private int spr_u203C_;
   private long[] spr_u201D_;
   private sprmzo spr_u2031_;

   public long[] spr_u251D__u2524_/* $VF was: spr┝┤ */() {
      return this.spr_u201D_;
   }

   public int spr_u2520__u2524_/* $VF was: spr┠┤ */() {
      return this.spr_u203C_;
   }

   public void spr_u251B__u251C_/* $VF was: spr┛├ */(int i) {
      long j = this.spr_u251D__u2524_/* $VF was: spr┝┤ */()[i];
      this.spr_u2031_.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25CF__u2501_/* $VF was: spr●━ */(j);
   }

   public sprrro(sprmzo sprmzo) {
      this.spr_u2031_ = sprmzo;
   }

   public boolean spr_u215B__u251C_/* $VF was: spr⅛├ */() {
      this.spr_u2031_.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u25CF__u2501_/* $VF was: spr●━ */(0L);
      String s = new String(this.spr_u2031_.spr_u2522__u2517_/* $VF was: spr┢┗ */(4));
      if (!"ttcf".equals(s)) {
         return false;
      }

      int i;
      if ((i = this.spr_u2031_.spr_u232C__u2503_/* $VF was: spr⌬┃ */()) != 65536 && i != 131072) {
         return false;
      }

      this.spr_u203C_ = this.spr_u2031_.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
      if (this.spr_u203C_ <= 0) {
         return false;
      }

      long[] along1 = new long[this.spr_u2520__u2524_/* $VF was: spr┠┤ */()];
      boolean flag = true;
      this.spr_u2583__u251C_/* $VF was: spr▃├ */(along1);

      int j;
      for (int l = j = 0; l < this.spr_u2520__u2524_/* $VF was: spr┠┤ */(); l = j) {
         long[] along = this.spr_u251D__u2524_/* $VF was: spr┝┤ */();
         int k = j;
         long i1 = this.spr_u2031_.spr_u00AC__u2518_/* $VF was: spr¬┘ */();
         j++;
         along[k] = i1;
      }

      if (131072 == i) {
         this.spr_u2031_.spr_u00AC__u2518_/* $VF was: spr¬┘ */();
         this.spr_u2031_.spr_u00AC__u2518_/* $VF was: spr¬┘ */();
         this.spr_u2031_.spr_u00AC__u2518_/* $VF was: spr¬┘ */();
      }

      return true;
   }

   public void spr_u2583__u251C_/* $VF was: spr▃├ */(long[] along) {
      this.spr_u201D_ = along;
   }
}
