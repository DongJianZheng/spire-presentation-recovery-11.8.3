package com.spire.presentation.packages;

@sprtea
public class sprpcp {
   public static final int spr_u2026_ = 8;
   public static final int spr_u203C_ = 2;
   public static final int spr_u201D_ = 4;
   public static final int spr_u2031_ = 1;

   public static boolean spr_u2326__u2528_/* $VF was: spr⌦┨ */(int i) {
      return (i & 8) != 0;
   }

   public static boolean spr_u25A8__u2528_/* $VF was: spr▨┨ */(int i) {
      return (i & 2) != 0;
   }

   public static boolean spr_u25A9__u2520_/* $VF was: spr▩┠ */(int i) {
      return (i & 4) != 0;
   }

   public static boolean spr_u00AE__u2528_/* $VF was: spr®┨ */(int i) {
      return (i & 1) != 0;
   }

   public static boolean spr_u2592__u2520_/* $VF was: spr▒┠ */(int i) {
      return (i & 3) != 0 && spr_u00A7__u2528_/* $VF was: spr§┨ */(i);
   }

   public static boolean spr_u00A7__u2528_/* $VF was: spr§┨ */(int i) {
      return (i & 4) == 0;
   }
}
