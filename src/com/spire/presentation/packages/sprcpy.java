package com.spire.presentation.packages;

public class sprcpy extends sprtwr {
   public sprqjy spr_u2026_;
   public String spr_u203C_ ;
   public static final int spr_u201D_ = 4008;

   @Override
   public int spr_u2339__u2543_/* $VF was: spr⌹╃ */() {
      return 4008;
   }

   

   public String spr_u215B__u258F_/* $VF was: spr⅛▏ */() {
      return null;
   }

   public String spr_u2513__u258F_/* $VF was: spr┓▏ */() {
      return this.spr_u203C_;
   }

   @Override
   public int spr_u2449__u2543_/* $VF was: spr⑉╃ */(int i, byte[] abyte) {
      return 0;
   }

   

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 0;
   }

   

   @Override
   public void spr_u00AC__u2544_/* $VF was: spr¬╄ */(byte[] abyte, int i, int j) {
      char[] achar1 = new char[j];
      char c0 = '\u0001';
      char[] achar = achar1;

      int a;
      for (int l = a = 0; l < j; l = a) {
         int i1 = a;
         c0 = (char)(abyte[i + a] & 0xFF);
         a++;
         achar[i1] = c0;
      }

      this.spr_u203C_ = new String(achar);
   }


   public sprcpy() {
      com.spire.presentation.packages.sprcyaa recoveredValue0 = com.spire.presentation.packages.sprcyaa.spr_uFE34_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprcyaa)(recoveredValue0)).spr_u2540_();
      super((int)(recoveredValue1), (int)(0));
      this.spr_u203C_ = null;
      ((com.spire.presentation.packages.sprtwr)(this)).spr_u2026_ = 4008;
      return;
   }

   public sprcpy(java.lang.Object arg0, int arg1, int arg2, int arg3, byte[] arg4, com.spire.presentation.packages.sprqjy arg5) {
      com.spire.presentation.packages.sprcyaa recoveredValue0 = com.spire.presentation.packages.sprcyaa.spr_uFE34_;
      int recoveredValue1 = ((com.spire.presentation.packages.sprcyaa)(recoveredValue0)).spr_u2540_();
      super((int)(recoveredValue1), (int)(0));
      this.spr_u203C_ = null;
      ((com.spire.presentation.packages.sprtwr)(this)).spr_u2026_ = arg1;
      this.spr_u2026_ = arg5;
      ((com.spire.presentation.packages.sprtwr)(this)).spr_u2019_ = arg0;
      ((com.spire.presentation.packages.sprcpy)(this)).spr_u00AC__u2544_((byte[])(arg4), (int)(arg2), (int)(arg3));
      return;
   }

   public sprcpy(com.spire.presentation.packages.sprqjy arg0) {
      java.lang.String recoveredValue0 = "";
      com.spire.presentation.packages.sprcyaa recoveredValue1 = com.spire.presentation.packages.sprcyaa.spr_uFE34_;
      int recoveredValue2 = ((com.spire.presentation.packages.sprcyaa)(recoveredValue1)).spr_u2540_();
      super((int)(recoveredValue2), (int)(0));
      this.spr_u203C_ = null;
      ((com.spire.presentation.packages.sprtwr)(this)).spr_u2026_ = 4008;
      this.spr_u2026_ = arg0;
      this.spr_u203C_ = recoveredValue0;
      com.spire.presentation.packages.sprnty recoveredValue3 = ((com.spire.presentation.packages.sprqjy)(arg0)).spr_u222F__u2026_();
      java.lang.Object recoveredValue4 = ((com.spire.presentation.packages.sprtwr)(recoveredValue3)).spr_u2019_;
      ((com.spire.presentation.packages.sprtwr)(this)).spr_u2019_ = recoveredValue4;
      return;
   }
}
