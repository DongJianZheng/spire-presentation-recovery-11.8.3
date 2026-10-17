package com.spire.presentation.packages;

@sprtea
public class sprmvx extends sprppx implements sprbga {
   private int spr_u2018_;
   private long spr_u2020_;
   private long spr_u2026_;
   private long spr_u203C_;
   @sprtea
   public static final int spr_u201D_ = 11003;
   private int spr_u2031_;

   public void spr_u00A7__u2585_/* $VF was: spr§▅ */(long i) {
      this.spr_u2026_ = i;
   }

   public int spr_u2593__u2584_/* $VF was: spr▓▄ */() {
      return this.spr_u2031_;
   }

   public void spr_u250E__u2556_/* $VF was: spr┎╖ */(long i) {
      this.spr_u203C_ = i;
   }

   public long spr_u25A7__u2557_/* $VF was: spr▧╗ */() {
      return this.spr_u203C_;
   }

   public void spr_u2579__u2584_/* $VF was: spr╹▄ */(int i) {
      this.spr_u2018_ = i;
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 20;
   }

   public void spr_u2447__u2584_/* $VF was: spr⑇▄ */(int i) {
      this.spr_u2020_ = i;
   }

   public long spr_u2518__u2584_/* $VF was: spr┘▄ */() {
      return this.spr_u2026_;
   }

   public int spr_u2526__u2556_/* $VF was: spr┦╖ */() {
      return (int)(this.spr_u2020_ & 4294967295L);
   }

   @Override
   public void spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja sprfgja) throws Exception {
      sprfgja.spr_u2121__u251A_/* $VF was: spr℡┚ */(this.spr_u2518__u2584_/* $VF was: spr┘▄ */());
      sprfgja.spr_u2121__u251A_/* $VF was: spr℡┚ */(this.spr_u2020_);
      sprfgja.spr_u2121__u251A_/* $VF was: spr℡┚ */(this.spr_u25A7__u2557_/* $VF was: spr▧╗ */());
      sprfgja.spr_u2536__u2517_/* $VF was: spr┶┗ */(this.spr_u2449__u2584_/* $VF was: spr⑉▄ */());
      sprfgja.spr_u2536__u2517_/* $VF was: spr┶┗ */(this.spr_u2593__u2584_/* $VF was: spr▓▄ */());
   }

   public int spr_u2449__u2584_/* $VF was: spr⑉▄ */() {
      return this.spr_u2018_;
   }

   @sprtea
   public sprmvx() {
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2585__u06E9_/* $VF was: spr▅۩ */(11003);
   }

   public void spr_u2594__u2584_/* $VF was: spr▔▄ */(int i) {
      this.spr_u2031_ = i;
   }

   @Override
   public void spr_u2590__u2584_/* $VF was: spr▐▄ */(sprujo sprujo) throws Exception {
      this.spr_u00A7__u2585_/* $VF was: spr§▅ */(sprujo.spr_u00AC__u2518_/* $VF was: spr¬┘ */());
      this.spr_u2020_ = sprujo.spr_u00AC__u2518_/* $VF was: spr¬┘ */();
      this.spr_u250E__u2556_/* $VF was: spr┎╖ */(sprujo.spr_u00AC__u2518_/* $VF was: spr¬┘ */());
      this.spr_u2579__u2584_/* $VF was: spr╹▄ */(sprujo.spr_u232C__u2503_/* $VF was: spr⌬┃ */());
      this.spr_u2594__u2584_/* $VF was: spr▔▄ */(sprujo.spr_u232C__u2503_/* $VF was: spr⌬┃ */());
   }
}
