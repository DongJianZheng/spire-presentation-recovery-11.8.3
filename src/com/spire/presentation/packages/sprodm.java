package com.spire.presentation.packages;

public class sprodm {
   public sprddm spr_u00B6_;
   public sprnbm spr_u201C_;
   public sprktm spr_u2018_;
   public sprvhm spr_u2020_;
   public sprrcm spr_u2026_;
   public sprycn spr_u203C_ = new sprycn(true, 0, new sprktm(0L));
   public sprrcm spr_u201D_;
   public sprnbm spr_u2031_;

   public void spr_u2516__u2500_/* $VF was: spr┖─ */(sprgen sprgen) {
      this.spr_u201D_ = new sprrcm(sprgen);
   }

   public void spr_u2120__u2476_/* $VF was: spr℠⑶ */(sprnbm sprnbm) {
      this.spr_u201C_ = sprnbm;
   }

   public void spr_u222E__u2501_/* $VF was: spr∮━ */(sprrcm sprrcm) {
      this.spr_u2026_ = sprrcm;
   }

   public void spr_u2513__u2501_/* $VF was: spr┓━ */(sprvhm sprvhm) {
      this.spr_u2020_ = sprvhm;
   }

   public void spr_u253A__u2500_/* $VF was: spr┺─ */(sprrcm sprrcm) {
      this.spr_u201D_ = sprrcm;
   }

   /** @deprecated */
   public void spr_u253E__u2501_/* $VF was: spr┾━ */(sprjii sprjii) {
      this.spr_u2031_ = sprnbm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprjii.spr_u201C_/* $VF was: spr“ */());
   }

   public void spr_u2546__u2501_/* $VF was: spr╆━ */(sprktm sprktm) {
      this.spr_u2018_ = sprktm;
   }

   public void spr_u257E__u2500_/* $VF was: spr╾─ */(sprddm sprddm) {
      this.spr_u00B6_ = sprddm;
   }

   public void spr_u2578__u2476_/* $VF was: spr╸⑶ */(sprnbm sprnbm) {
      this.spr_u2031_ = sprnbm;
   }

   public sprdzl spr_u257F__u21AE_/* $VF was: spr╿↮ */() {
      if (this.spr_u2018_ != null && this.spr_u00B6_ != null && this.spr_u201C_ != null && this.spr_u201D_ != null && this.spr_u2026_ != null && this.spr_u2031_ != null && this.spr_u2020_ != null) {
         sprrvm sprrvmxx;
         sprrvm sprrvmx = sprrvmxx = new sprrvm(6);
         sprrvmxx.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2018_);
         sprrvmxx.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u00B6_);
         sprrvmxx.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201C_);
         sprrvm sprrvmxx__local57_17 = new sprrvm(2);
         sprrvmxx__local57_17.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
         sprrvmxx__local57_17.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2026_);
         sprrvmx.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprcen(sprrvmxx__local57_17));
         sprrvmxx__local57_17.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2031_);
         sprrvmx.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2020_);
         return sprdzl.spr_u2531__u201C_/* $VF was: spr┱“ */(new sprcen(sprrvmxx__local57_17));
      } else {
         throw new IllegalStateException(
            sprafz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "~\u0019dVq\u001a|V}\u0017~\u0012q\u0002\u007f\u0004iVv\u001fu\u001at\u00050\u0005u\u00020\u001f~VFG0\"R%s\u0013b\u0002y\u0010y\u0015q\u0002uVw\u0013~\u0013b\u0017d\u0019b"
            )
         );
      }
   }

   public void spr_u2544__u2500_/* $VF was: spr╄─ */(sprgen sprgen) {
      this.spr_u2026_ = new sprrcm(sprgen);
   }

   /** @deprecated */
   public void spr_u250E__u2500_/* $VF was: spr┎─ */(sprjii sprjii) {
      this.spr_u201C_ = sprnbm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprjii.spr_u201C_/* $VF was: spr“ */());
   }
}
