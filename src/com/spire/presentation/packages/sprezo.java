package com.spire.presentation.packages;

@sprtea
public class sprezo {
   private static final int spr_u203B_ = 8;
   private static final int spr_u00A7_ = 1;
   private static final int spr_u2046_ = 128;
   public int spr_u2122_;
   public short spr_u2021_;
   public short spr_u2022_;
   private static final int spr_u00AE_ = 2;
   private static final int spr_u00A9_ = 64;
   private static final int spr_u2019_ = 32;
   public int spr_u00B6_;
   public short spr_u201C_;
   public int spr_u2018_;
   private static final int spr_u2020_ = 4;
   public short spr_u2026_;
   private static final int spr_u203C_ = 16;
   private int spr_u201D_;
   public int spr_u2031_;

   public void spr_u2591__u2525_/* $VF was: spr░┥ */(sprujo sprujo, int i) {
      if (spr_u2524__u251E_/* $VF was: spr┤┞ */(this.spr_u201D_ = i, 1)) {
         this.spr_u2021_ = sprujo.spr_u2592__u2503_/* $VF was: spr▒┃ */();
      }

      if (spr_u2524__u251E_/* $VF was: spr┤┞ */(i, 2)) {
         this.spr_u201C_ = sprujo.spr_u2592__u2503_/* $VF was: spr▒┃ */();
      }

      if (spr_u2524__u251E_/* $VF was: spr┤┞ */(i, 4)) {
         this.spr_u2022_ = sprujo.spr_u2592__u2503_/* $VF was: spr▒┃ */();
      }

      if (spr_u2524__u251E_/* $VF was: spr┤┞ */(i, 8)) {
         this.spr_u2026_ = sprujo.spr_u2592__u2503_/* $VF was: spr▒┃ */();
      }

      if (spr_u2524__u251E_/* $VF was: spr┤┞ */(i, 16)) {
         this.spr_u2122_ = sprujo.spr_u201C__u2514_/* $VF was: spr“└ */();
      }

      if (spr_u2524__u251E_/* $VF was: spr┤┞ */(i, 32)) {
         this.spr_u2018_ = sprujo.spr_u201C__u2514_/* $VF was: spr“└ */();
      }

      if (spr_u2524__u251E_/* $VF was: spr┤┞ */(i, 64)) {
         this.spr_u2031_ = sprujo.spr_u201C__u2514_/* $VF was: spr“└ */();
      }

      if (spr_u2524__u251E_/* $VF was: spr┤┞ */(i, 128)) {
         this.spr_u00B6_ = sprujo.spr_u201C__u2514_/* $VF was: spr“└ */();
      }
   }

   public static boolean spr_u2524__u251E_/* $VF was: spr┤┞ */(int i, int j) {
      return (i & 65535 & j) == j;
   }

   public static sprezo spr_uFE3B__u2525_/* $VF was: spr︻┥ */(sprujo sprujo, int i) {
      if ((i & 65535) == 0) {
         return null;
      }

      sprezo sprezo = new sprezo();
      sprezo.spr_u2591__u2525_/* $VF was: spr░┥ */(sprujo, i);
      return sprezo;
   }
}
