package com.spire.presentation.packages;

public class sprbmy extends sprxpy {
   public void spr_u2582__u258B_/* $VF was: spr▂▋ */(boolean i) {
      this.spr_u215F__u2557_/* $VF was: spr⅟╗ */(i ? this.spr_u2540_/* $VF was: spr╀ */() & 4294967295L | 1L : this.spr_u2540_/* $VF was: spr╀ */() & 4294967295L & -2L);
   }

   public boolean spr_u2535__u258B_/* $VF was: spr┵▋ */() {
      return (this.spr_u2540_/* $VF was: spr╀ */() & 4294967295L & 131072L) == 131072L;
   }

   public void spr_u25A9__u258B_/* $VF was: spr▩▋ */(boolean i) {
      this.spr_u215F__u2557_/* $VF was: spr⅟╗ */(i ? this.spr_u2540_/* $VF was: spr╀ */() & 4294967295L | 131072L : this.spr_u2540_/* $VF was: spr╀ */() & 4294967295L & -131073L);
   }

   public sprbmy(long i) {
      super(575, false, i);
   }

   public boolean spr_u2515__u258C_/* $VF was: spr┕▌ */() {
      return (this.spr_u2540_/* $VF was: spr╀ */() & 4294967295L & 2L) == 2L;
   }

   public void spr_u2531__u258B_/* $VF was: spr┱▋ */(boolean i) {
      this.spr_u25A9__u258B_/* $VF was: spr▩▋ */(true);
      this.spr_u252D__u258C_/* $VF was: spr┭▌ */((boolean)i);
   }

   public sprbmy() {
      super(575, false, 0L);
   }

   public void spr_u251B__u258B_/* $VF was: spr┛▋ */(boolean i) {
      this.spr_u00A9__u258C_/* $VF was: spr©▌ */(true);
      this.spr_u2582__u258B_/* $VF was: spr▂▋ */((boolean)i);
   }

   public boolean spr_u222C__u258C_/* $VF was: spr∬▌ */() {
      return (this.spr_u2540_/* $VF was: spr╀ */() & 4294967295L & 1L) == 1L;
   }

   public void spr_u252D__u258C_/* $VF was: spr┭▌ */(boolean i) {
      this.spr_u215F__u2557_/* $VF was: spr⅟╗ */(i ? this.spr_u2540_/* $VF was: spr╀ */() & 4294967295L | 2L : this.spr_u2540_/* $VF was: spr╀ */() & 4294967295L & -3L);
   }

   public void spr_u00A9__u258C_/* $VF was: spr©▌ */(boolean i) {
      this.spr_u215F__u2557_/* $VF was: spr⅟╗ */(i ? this.spr_u2540_/* $VF was: spr╀ */() & 4294967295L | 65536L : this.spr_u2540_/* $VF was: spr╀ */() & 4294967295L & -65537L);
   }

   public boolean spr_u2243__u258C_/* $VF was: spr≃▌ */() {
      return (this.spr_u2540_/* $VF was: spr╀ */() & 4294967295L & 65536L) == 65536L;
   }

   public boolean spr_u253F__u258B_/* $VF was: spr┿▋ */() {
      return this.spr_u2535__u258B_/* $VF was: spr┵▋ */() && this.spr_u2515__u258C_/* $VF was: spr┕▌ */();
   }

   public boolean spr_u250B__u258B_/* $VF was: spr┋▋ */() {
      return this.spr_u2243__u258C_/* $VF was: spr≃▌ */() && this.spr_u222C__u258C_/* $VF was: spr∬▌ */();
   }

   @Override
   public boolean spr_u257B__u258A_/* $VF was: spr╻▊ */(sprxpy sprxpy) {
      if (this.getClass() != sprxpy.getClass()) {
         return false;
      }

      sprbmy sprbmy = (sprbmy)sprxpy;
      return this.spr_u253F__u258B_/* $VF was: spr┿▋ */() == sprbmy.spr_u253F__u258B_/* $VF was: spr┿▋ */() && this.spr_u250B__u258B_/* $VF was: spr┋▋ */() == sprbmy.spr_u250B__u258B_/* $VF was: spr┋▋ */();
   }
}
