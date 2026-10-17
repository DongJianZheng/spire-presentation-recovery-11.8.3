package com.spire.presentation.packages;

public class sprwxe extends sprkze {
   private spricf[] spr_u201C_;
   private int spr_u2018_;
   private sprnhf spr_u2020_;
   private spricf spr_u2026_;
   private int spr_u203C_;
   private sprwff spr_u201D_;
   private spraye spr_u2031_;

   public sprnhf spr_u2580__u2020_/* $VF was: spr▀† */() {
      return this.spr_u2020_;
   }

   public spricf spr_u2242__u2042_/* $VF was: spr≂⁂ */() {
      return this.spr_u2026_;
   }

   public int spr_u2449__u2046_/* $VF was: spr⑉⁆ */() {
      return this.spr_u2026_.spr_u2528_/* $VF was: spr┨ */();
   }

   public sprwxe(int i, int j, sprnhf sprnhf, spricf spricf, sprwff sprwff, String s) {
      this(i, j, sprnhf, spricf, sprtef.spr_u258F__u222E_/* $VF was: spr▏∮ */(sprnhf, spricf), sprwff, s);
   }

   public sprwff spr_u2523__u2046_/* $VF was: spr┣⁆ */() {
      return this.spr_u201D_;
   }

   public sprwxe(int i, int j, sprnhf sprnhf, spricf spricf, spraye spraye, sprwff sprwff, String s) {
      super(true, s);
      this.spr_u203C_ = i;
      this.spr_u2018_ = j;
      this.spr_u2020_ = sprnhf;
      this.spr_u2026_ = spricf;
      this.spr_u2031_ = spraye;
      this.spr_u201D_ = sprwff;
      this.spr_u201C_ = new sprmze(sprnhf, spricf).spr_u251E__u2020_/* $VF was: spr┞† */();
   }

   public spricf[] spr_u2542__u2046_/* $VF was: spr╂⁆ */() {
      return this.spr_u201C_;
   }

   public int spr_u2444__u00AC_/* $VF was: spr⑄¬ */() {
      return this.spr_u203C_;
   }

   public int spr_u2522__u2046_/* $VF was: spr┢⁆ */() {
      return this.spr_u2018_;
   }

   public spraye spr_u2507__u2046_/* $VF was: spr┇⁆ */() {
      return this.spr_u2031_;
   }
}
