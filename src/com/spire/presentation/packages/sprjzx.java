package com.spire.presentation.packages;

@sprtea
public class sprjzx extends sprppx {
   private long spr_u2020_;
   private long spr_u2026_;
   private long spr_u203C_;
   private int spr_u201D_;
   @sprtea
   public static final int spr_u2031_ = 61761;

   public long spr_u2555__u2556_/* $VF was: spr╕╖ */() {
      return this.spr_u2026_;
   }

   public long spr_u2026__u2556_/* $VF was: spr…╖ */() {
      return this.spr_u203C_;
   }

   public long spr_u2534__u2556_/* $VF was: spr┴╖ */() {
      return this.spr_u2020_;
   }

   @Override
   public void spr_u2590__u2584_/* $VF was: spr▐▄ */(sprujo sprujo) throws Exception {
      this.spr_u2520__u2556_/* $VF was: spr┠╖ */(sprujo.spr_u00AC__u2518_/* $VF was: spr¬┘ */());
      this.spr_u2557__u2557_/* $VF was: spr╗╗ */(sprujo.spr_u00AC__u2518_/* $VF was: spr¬┘ */());
      this.spr_u2156__u2556_/* $VF was: spr⅖╖ */(sprujo.spr_u00AC__u2518_/* $VF was: spr¬┘ */());
      sprujo.spr_u00AC__u2518_/* $VF was: spr¬┘ */();
      this.spr_u201D_ = sprujo.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
   }

   @Override
   public void spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja sprfgja) throws Exception {
      sprfgja.spr_u2121__u251A_/* $VF was: spr℡┚ */(this.spr_u2026__u2556_/* $VF was: spr…╖ */());
      sprfgja.spr_u2121__u251A_/* $VF was: spr℡┚ */(this.spr_u2534__u2556_/* $VF was: spr┴╖ */());
      sprfgja.spr_u2121__u251A_/* $VF was: spr℡┚ */(this.spr_u2555__u2556_/* $VF was: spr╕╖ */());
      sprfgja.spr_u2121__u251A_/* $VF was: spr℡┚ */(0L);
      sprfgja.spr_u2536__u2517_/* $VF was: spr┶┗ */(this.spr_u201D_);
   }

   public void spr_u25A0__u2556_/* $VF was: spr■╖ */(boolean i) {
      if (i) {
         this.spr_u201D_ |= 1;
      } else {
         this.spr_u201D_ &= -2;
      }
   }

   public sprjzx() {
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2585__u06E9_/* $VF was: spr▅۩ */(61761);
   }

   public boolean spr_u2021__u2556_/* $VF was: spr‡╖ */() {
      return (this.spr_u201D_ & 2) == 2;
   }

   public boolean spr_u25A4__u2557_/* $VF was: spr▤╗ */() {
      return (this.spr_u201D_ & 1) == 1;
   }

   public void spr_u2156__u2556_/* $VF was: spr⅖╖ */(long i) {
      this.spr_u2026_ = i;
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 20;
   }

   public boolean spr_u2120__u2556_/* $VF was: spr℠╖ */() {
      return (this.spr_u201D_ & 4) == 4;
   }

   public void spr_u2557__u2557_/* $VF was: spr╗╗ */(long i) {
      this.spr_u2020_ = i;
   }

   public void spr_u2592__u2556_/* $VF was: spr▒╖ */(boolean i) {
      if (i) {
         this.spr_u201D_ |= 4;
      } else {
         this.spr_u201D_ &= -5;
      }
   }

   public void spr_u322C__u20DD__u2557_/* $VF was: spr㈬⃝╗ */(boolean i) {
      if (i) {
         this.spr_u201D_ |= 2;
      } else {
         this.spr_u201D_ &= -3;
      }
   }

   public void spr_u2520__u2556_/* $VF was: spr┠╖ */(long i) {
      this.spr_u203C_ = i;
   }
}
