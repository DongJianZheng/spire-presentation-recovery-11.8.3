package com.spire.presentation.packages;

@sprtea
public class sprdep {
   public short spr_u2018_;
   public int spr_u2020_;
   public int spr_u2026_;
   public int spr_u203C_;
   public short spr_u201D_;
   public int spr_u2031_;

   public static sprdep spr_u2554__u2525_/* $VF was: spr╔┥ */(sprujo sprujo, long i) {
      sprdep sprdepx;
      sprdep sprdepx__local14_14 = sprdepx = new sprdep();
      sprujo.spr_u251A__u250B_/* $VF was: spr┚┋ */().spr_u2509__u2502_/* $VF was: spr┉│ */(i, 0);
      switch (sprdepx__local14_14.spr_u2020_ = sprujo.spr_u201C__u2514_/* $VF was: spr“└ */()) {
         case 1:

            sprdepx__local14_14.spr_u2018_ = sprujo.spr_u2592__u2503_/* $VF was: spr▒┃ */();
            sprdepx__local14_14.spr_u201D_ = sprujo.spr_u2592__u2503_/* $VF was: spr▒┃ */();
            return sprdepx__local14_14;
         case 2:
            sprdepx__local14_14.spr_u2018_ = sprujo.spr_u2592__u2503_/* $VF was: spr▒┃ */();
            sprdepx__local14_14.spr_u201D_ = sprujo.spr_u2592__u2503_/* $VF was: spr▒┃ */();
            sprdepx__local14_14.spr_u2031_ = sprujo.spr_u201C__u2514_/* $VF was: spr“└ */();
            return sprdepx__local14_14;
         case 3:
            sprdepx__local14_14.spr_u2018_ = sprujo.spr_u2592__u2503_/* $VF was: spr▒┃ */();
            sprdepx__local14_14.spr_u201D_ = sprujo.spr_u2592__u2503_/* $VF was: spr▒┃ */();
            sprdepx__local14_14.spr_u203C_ = sprujo.spr_u201C__u2514_/* $VF was: spr“└ */();
            sprdepx__local14_14.spr_u2026_ = sprujo.spr_u201C__u2514_/* $VF was: spr“└ */();
            return sprdepx__local14_14;
         default:
            throw new UnsupportedOperationException();
      }
   }
}
