package com.spire.presentation.packages;

public final class sprduh implements sprpk {
   // $VF: synthetic field
   public final sprhe spr_u203C_;
   // $VF: synthetic field
   public final sprssh spr_u201D_;
   // $VF: synthetic field
   public final boolean spr_u2031_;

   // $VF: synthetic method
   private boolean spr_u2513__u233B_/* $VF was: spr┓⌻ */(sprssh arg0, int arg1, int arg2, boolean arg3) {
      return null != arg0
         && arg0.spr_u222B__u00AC_/* $VF was: spr∫¬ */() >= arg1
         && this.spr_u215A__u233B_/* $VF was: spr⅚⌻ */(arg0.spr_u2023__u203C_/* $VF was: spr‣‼ */(), arg2)
         && (!arg3 || this.spr_u215A__u233B_/* $VF was: spr⅚⌻ */(arg0.spr_u2523__u203C_/* $VF was: spr┣‼ */(), arg2));
   }

   // $VF: synthetic method
   private boolean spr_u215A__u233B_/* $VF was: spr⅚⌻ */(spreuh[] arg0, int arg1) {
      return null != arg0 && arg0.length >= arg1;
   }

   public sprduh(sprssh arg0, boolean arg1, sprhe arg2) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u2031_ = (boolean)arg1;
      this.spr_u203C_ = arg2;
   }
   public sprzi spr_u2521__u2013_/* $VF was: spr┡– */(sprzi arg0) {
      sprssh var2 = arg0 instanceof sprssh ? (sprssh)arg0 : null;
      int var3 = this.spr_u201D_.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
      int var4 = this.spr_u201D_.spr_u2023__u203C_/* $VF was: spr‣‼ */().length;
      if (this.spr_u2513__u233B_/* $VF was: spr┓⌻ */(var2, var3, var4, this.spr_u2031_)) {
         var2.spr_u233A__u233C_/* $VF was: spr⌺⌼ */();
         return var2;
      }

      sprssh var5;
      (var5 = new sprssh()).spr_u2539__u233C_/* $VF was: spr┹⌼ */(this.spr_u201D_.spr_u2521__u233C_/* $VF was: spr┡⌼ */());
      spreuh var6 = this.spr_u201D_.spr_u2156__u203B_/* $VF was: spr⅖※ */();
      if (null != var6) {
         spreuh var7 = this.spr_u203C_.spr_u2326__u00AC_/* $VF was: spr⌦¬ */(var6);
         var5.spr_u258B__u233B_/* $VF was: spr▋⌻ */(var7);
      }

      spreuh[] var11;
      spreuh[] var10000 = new spreuh[(var11 = this.spr_u201D_.spr_u2023__u203C_/* $VF was: spr‣‼ */()).length];
      boolean var10002 = true;
      spreuh[] var8 = var10000;

      int var9;
      for (int var13 = var9 = 0; var13 < var11.length; var13 = var9) {
         int var10001 = var9;
         spreuh var17 = this.spr_u203C_.spr_u2326__u00AC_/* $VF was: spr⌦¬ */(var11[var9]);
         var9++;
         var8[var10001] = var17;
      }

      var5.spr_u2122__u233B_/* $VF was: spr™⌻ */(var8);
      var5.spr_u2504__u00A7_/* $VF was: spr┄§ */(var3);
      if (this.spr_u2031_) {
         var10000 = new spreuh[var8.length];
         var10002 = true;
         spreuh[] var12 = var10000;

         int var10;
         for (int var15 = var10 = 0; var15 < var12.length; var15 = var10) {
            int var16 = var10;
            spreuh var19 = var8[var10].spr_u00AE__u2030_/* $VF was: spr®‰ */();
            var10++;
            var12[var16] = var19;
         }

         var5.spr_u2121__u233B_/* $VF was: spr℡⌻ */(var12);
      }

      return var5;
   }
}
