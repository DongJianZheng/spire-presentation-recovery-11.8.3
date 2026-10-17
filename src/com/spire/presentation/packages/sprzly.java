package com.spire.presentation.packages;

public class sprzly extends sprtwr {
   public static final int spr_u2020_ = 4117;
   public String spr_u2026_ ;
   private sprqjy spr_u203C_;
   private int spr_u201D_;
   public String spr_u2031_ ;

   @Override
   public int spr_u2339__u2543_/* $VF was: spr⌹╃ */() {
      return 4117;
   }

   public void spr_u252A__u2508_/* $VF was: spr┪┈ */(int i) {
      this.spr_u201D_ = i;
   }

   

   @Override
   public void spr_u00AC__u2544_/* $VF was: spr¬╄ */(byte[] abyte, int i, int j) {
      this.spr_u201D_ = sprtxaa.spr_u251C__u25A5_/* $VF was: spr├▥ */(abyte, i);
      sprfkha sprfkha = new sprfkha();
      i += 4;
      char[] achar = sprfkha.spr_u25A5__u215B_/* $VF was: spr▥⅛ */(abyte, i, j - 4);
      int a;
      int l = a = 0;

      while (l < achar.length && achar[a + 1] != 0) {
         l = ++a;
      }

      this.spr_u2026_ = new String(achar, 0, a);
      this.spr_u2031_ = this.spr_u2026_.replace(sprfbp.spr_u2156__u201C_/* $VF was: spr⅖“ */("8"), "");
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 132;
   }

   @Override
   public int spr_u2449__u2543_/* $VF was: spr⑉╃ */(int i, byte[] abyte) {
      int l = i + 4;
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, i, this.spr_u201D_);
      byte[] a;
      int j = (a = new sprfkha().spr_u2557__u2513_/* $VF was: spr╗┓ */(this.spr_u2026_)).length < 128 ? a.length : 128;

      int ax;
      for (int l1 = ax = 0; l1 < j; l1 = ax) {
         int j1 = l + ax;
         byte b0 = a[ax];
         ax++;
         abyte[j1] = b0;
      }

      for (int i1 = ax = j; i1 < 128; i1 = ax) {
         int k1 = l + ax;
         ax++;
         abyte[k1] = 0;
      }

      return 132;
   }

   

   public int spr_u25A6_/* $VF was: spr▦ */() {
      return this.spr_u201D_;
   }

   


   public sprzly(com.spire.presentation.packages.sprqjy arg0) {
      com.spire.presentation.packages.sprcyaa recoveredValue0 = com.spire.presentation.packages.sprcyaa.spr_uFE34_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprcyaa)(recoveredValue0)).spr_u2540_();
      super((int)(recoveredValue1), (int)(0));
      this.spr_u2026_ = null;
      this.spr_u2031_ = null;
      return;
   }

   public sprzly(java.lang.Object arg0, int arg1, int arg2, int arg3, byte[] arg4, com.spire.presentation.packages.sprqjy arg5) throws java.lang.Exception {
      super((java.lang.Object)(arg0), (int)(arg1), (int)(arg2), (int)(arg3), (byte[])(arg4));
      this.spr_u2026_ = null;
      this.spr_u2031_ = null;
      this.spr_u203C_ = arg5;
      ((com.spire.presentation.packages.sprzly)(this)).spr_u00AC__u2544_((byte[])(arg4), (int)(arg2), (int)(arg3));
      return;
   }

   public sprzly() {
      com.spire.presentation.packages.sprcyaa recoveredValue0 = com.spire.presentation.packages.sprcyaa.spr_uFE34_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprcyaa)(recoveredValue0)).spr_u2540_();
      super((int)(recoveredValue1), (int)(0));
      this.spr_u2026_ = null;
      this.spr_u2031_ = null;
      ((com.spire.presentation.packages.sprtwr)(this)).spr_u2026_ = 4117;
      return;
   }
}
