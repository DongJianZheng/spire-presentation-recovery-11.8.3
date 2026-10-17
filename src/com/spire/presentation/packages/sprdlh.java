package com.spire.presentation.packages;

public class sprdlh extends sprqmh implements sprlm {
   public static final int spr_u201C_ = 2;
   public static final int spr_u2018_ = 3;
   private final int spr_u2020_;
   public static final int spr_u2026_ = 0;
   public static final int spr_u203C_ = 1;
   private final sprco spr_u201D_;
   public static final int spr_u2031_ = 4;

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return new sprycn(this.spr_u2020_, this.spr_u201D_);
   }

   public static sprdlh spr_u2120__u232D_/* $VF was: spr℠⌭ */(byte[] abyte) {
      byte b0 = 3;
      return new sprdlh(3, new sprfvg(sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte)));
   }

   public static sprdlh spr_u2505__u232D_/* $VF was: spr┅⌭ */(sproug sproug) {
      return new sprdlh(3, sproug);
   }

   public int spr_u2530__u232C_/* $VF was: spr┰⌬ */() {
      return this.spr_u2020_;
   }

   public static sprdlh spr_u2444__u232D_/* $VF was: spr⑄⌭ */(byte[] abyte) {
      boolean flag = false;
      return new sprdlh(0, new sprfvg(sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte)));
   }

   public static sprdlh spr_u2503__u232D_/* $VF was: spr┃⌭ */(spryzg spryzg) {
      return new sprdlh(4, spryzg);
   }

   @Override
   public byte[] spr_u250C__u232D_/* $VF was: spr┌⌭ */() {
      switch (this.spr_u2020_) {
         case 0:
            throw new IllegalStateException(sprizd.spr_u2156__u201C_/* $VF was: spr⅖“ */("Ewr9Q.\u001d9R#\u001d>P'Q2P2S#X3"));
         case 1:
         default:
            throw new IllegalStateException(sprbeea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\fL\u0012L\u0016U\u0017\u0002\tM\u0010L\r\u0002\u001aJ\u0016K\u001aG"));
         case 2:

            byte[] abyte5;
            byte[] abyte8 = new byte[(abyte5 = sprfvg.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u201D_).spr_u222D__u21C6_/* $VF was: spr∭⇆ */()).length + 1];
            boolean flag1 = true;
            byte[] abyte4 = abyte8;
            abyte4[0] = 2;
            System.arraycopy(abyte5, 0, abyte4, 1, abyte5.length);
            return abyte4;
         case 3:
            byte[] abyte1;
            byte[] abyte7 = new byte[(abyte1 = sprfvg.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u201D_).spr_u222D__u21C6_/* $VF was: spr∭⇆ */()).length + 1];
            boolean flag = true;
            byte[] abyte = abyte7;
            abyte[0] = 3;
            System.arraycopy(abyte1, 0, abyte, 1, abyte1.length);
            return abyte;
         case 4:
            sprszm sprszm = com.spire.presentation.packages.sprszm.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u201D_);
            byte[] abyte2 = sprfvg.spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(0)).spr_u222D__u21C6_/* $VF was: spr∭⇆ */();
            byte[] abyte3 = sprfvg.spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(1)).spr_u222D__u21C6_/* $VF was: spr∭⇆ */();
            byte[] abyte6 = new byte[1];
            boolean flag2 = true;
            abyte6[0] = 4;
            return sproze.spr_u2584__u201D_/* $VF was: spr▄” */(abyte6, abyte2, abyte3);
      }
   }

   public sprco spr_u2504__u232D_/* $VF was: spr┄⌭ */() {
      return this.spr_u201D_;
   }

   public static sprdlh spr_u25A4__u232D_/* $VF was: spr▤⌭ */(sproug sproug) {
      return new sprdlh(2, sproug);
   }

   

   public static sprdlh spr_u203B__u232E_/* $VF was: spr※⌮ */(byte[] abyte) {
      byte b0 = 2;
      return new sprdlh(2, new sprfvg(sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte)));
   }

   public static sprdlh spr_u222C__u232D_/* $VF was: spr∬⌭ */(sproug sproug) {
      return new sprdlh(0, sproug);
   }

   public static com.spire.presentation.packages.sprdlh spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprdlh);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprdlh)(null);
         } else {
            com.spire.presentation.packages.sprdlh recoveredValue3 = new com.spire.presentation.packages.sprdlh((com.spire.presentation.packages.sprnvm)((com.spire.presentation.packages.sprnvm.spr_u233E__u224B_((java.lang.Object)(arg0), (int)(128)))));
            return (com.spire.presentation.packages.sprdlh)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprdlh recoveredValue4 = (com.spire.presentation.packages.sprdlh)(arg0);
         return (com.spire.presentation.packages.sprdlh)(recoveredValue4);
      }
   }

   public static sprdlh spr_u233A__u232E_/* $VF was: spr⌺⌮ */() {
      return new sprdlh(1, sprpen.spr_u2031_);
   }


   private sprdlh(com.spire.presentation.packages.sprnvm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2502__uFEFF__u2014_();
      this.spr_u2020_ = recoveredValue0;
      int recoveredValue1 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2502__uFEFF__u2014_();
      switch ((int)(recoveredValue1)) {
         case 0: case 2: case 3: {
         looprecoveredValue2: while (true) {
            if (0 != 0) {
               continue looprecoveredValue2;
            } else {
               com.spire.presentation.packages.sprqqe recoveredValue3 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2525__u2502_();
               com.spire.presentation.packages.sproug recoveredValue4 = com.spire.presentation.packages.sproug.spr_u2531__u201C_((java.lang.Object)(recoveredValue3));
               this.spr_u201D_ = recoveredValue4;
               return;
            }
         }
         }
         case 1: {
         com.spire.presentation.packages.sprqqe recoveredValue5 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2525__u2502_();
         com.spire.presentation.packages.sprfan recoveredValue6 = com.spire.presentation.packages.sprfan.spr_u2531__u201C_((java.lang.Object)(recoveredValue5));
         this.spr_u201D_ = recoveredValue6;
         return;
         }
         case 4: {
         com.spire.presentation.packages.sprqqe recoveredValue7 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2525__u2502_();
         com.spire.presentation.packages.sprszm recoveredValue8 = com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(recoveredValue7));
         this.spr_u201D_ = recoveredValue8;
         return;
         }
         default: {
         java.lang.IllegalArgumentException recoveredValue18 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprbeea.spr_u2156__u201C_((java.lang.String)(("K\u0017T\u0018N\u0010FYA\u0011M\u0010A\u001c\u0002\u000fC\u0015W\u001c\u0002"))))))))).append((int)((((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2502__uFEFF__u2014_())))))).toString())));
         throw recoveredValue18;
         }
      }
   }

   public sprdlh(int arg0, com.spire.presentation.packages.sprco arg1) {
      super();
      this.spr_u2020_ = arg0;
      this.spr_u201D_ = arg1;
      return;
   }
}
