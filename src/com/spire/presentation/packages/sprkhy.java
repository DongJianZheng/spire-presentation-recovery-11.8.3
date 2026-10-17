package com.spire.presentation.packages;

@sprtea
public class sprkhy extends sprppx {
   @sprtea
   public static final int spr_u2018_ = 61760;
   private int spr_u2020_;
   private long spr_u2026_;
   private long spr_u203C_;
   private long spr_u201D_;
   private long spr_u2031_;

   @Override
   public void spr_u2590__u2584_/* $VF was: spr▐▄ */(sprujo sprujo) throws Exception {
      this.spr_u258A__u2556_/* $VF was: spr▊╖ */(sprujo.spr_u00AC__u2518_/* $VF was: spr¬┘ */());
      this.spr_u2590__u2557_/* $VF was: spr▐╗ */(sprujo.spr_u00AC__u2518_/* $VF was: spr¬┘ */());
      this.spr_u2109__u2556_/* $VF was: spr℉╖ */(sprujo.spr_u00AC__u2518_/* $VF was: spr¬┘ */());
      this.spr_u2589__u2556_/* $VF was: spr▉╖ */(sprujo.spr_u00AC__u2518_/* $VF was: spr¬┘ */());
      this.spr_u2020_ = sprujo.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
   }

   public boolean spr_u2505__u2556_/* $VF was: spr┅╖ */() {
      return (this.spr_u2020_ & 2) == 2;
   }

   public void spr_u2589__u2556_/* $VF was: spr▉╖ */(long i) {
      this.spr_u2026_ = i;
   }

   public void spr_u21A1__u2556_/* $VF was: spr↡╖ */(boolean i) {
      if (i) {
         this.spr_u2020_ |= 1;
      } else {
         this.spr_u2020_ &= -2;
      }
   }

   public long spr_u2102__u2557_/* $VF was: sprℂ╗ */() {
      return this.spr_u201D_;
   }

   public void spr_u25CF__u2556_/* $VF was: spr●╖ */(boolean i) {
      if (i) {
         this.spr_u2020_ |= 8;
      } else {
         this.spr_u2020_ &= -9;
      }
   }

   public boolean spr_u2580__u2557_/* $VF was: spr▀╗ */() {
      return (this.spr_u2020_ & 8) == 8;
   }

   public void spr_u2476__u2556_/* $VF was: spr⑶╖ */(boolean i) {
      if (i) {
         this.spr_u2020_ |= 4;
      } else {
         this.spr_u2020_ &= -5;
      }
   }

   @sprtea
   public sprkhy() {
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2585__u06E9_/* $VF was: spr▅۩ */(61760);
   }

   public void spr_u258A__u2556_/* $VF was: spr▊╖ */(long i) {
      this.spr_u201D_ = i;
   }

   public boolean spr_u2588__u2557_/* $VF was: spr█╗ */() {
      return (this.spr_u2020_ & 4) == 4;
   }

   public long spr_u253B__u2542_/* $VF was: spr┻╂ */() {
      return this.spr_u2031_;
   }

   public void spr_u215E__u2556_/* $VF was: spr⅞╖ */(boolean i) {
      if (i) {
         this.spr_u2020_ |= 2;
      } else {
         this.spr_u2020_ &= -3;
      }
   }

   public void spr_u2590__u2557_/* $VF was: spr▐╗ */(long i) {
      this.spr_u2031_ = i;
   }

   public long spr_u222B__u2556_/* $VF was: spr∫╖ */() {
      return this.spr_u2026_;
   }

   public void spr_u2109__u2556_/* $VF was: spr℉╖ */(long i) {
      this.spr_u203C_ = i;
   }

   public long spr_u2586__u2557_/* $VF was: spr▆╗ */() {
      return this.spr_u203C_;
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 20;
   }

   public boolean spr_u215C__u2556_/* $VF was: spr⅜╖ */() {
      return (this.spr_u2020_ & 1) == 1;
   }

   @Override
   public void spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja sprfgja) throws Exception {
      sprfgja.spr_u2121__u251A_/* $VF was: spr℡┚ */(this.spr_u2102__u2557_/* $VF was: sprℂ╗ */());
      sprfgja.spr_u2121__u251A_/* $VF was: spr℡┚ */(this.spr_u253B__u2542_/* $VF was: spr┻╂ */());
      sprfgja.spr_u2121__u251A_/* $VF was: spr℡┚ */(this.spr_u2586__u2557_/* $VF was: spr▆╗ */());
      sprfgja.spr_u2121__u251A_/* $VF was: spr℡┚ */(this.spr_u222B__u2556_/* $VF was: spr∫╖ */());
      sprfgja.spr_u2536__u2517_/* $VF was: spr┶┗ */(this.spr_u2020_);
   }
}
