package com.spire.presentation.packages;

@sprtea
public class sprygn {
   private sprven spr_u201D_;
   private long[] spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (2 ^ 5) << 4 ^ 2 ^ 5;
      int l1 = 5 << 4 ^ 2 ^ 5;
      int i2 = 4 << 4 ^ 5 << 1;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public byte[] spr_u2585__u2504_/* $VF was: spr▅┄ */(byte[] abyte, int i) throws sprrdn {
      if (abyte == null) {
         throw new sprrdn(
            sprbjy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e[#T\"Nm^(Y?C=Nc"),
            new IllegalArgumentException(
               sprbwn.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "_ly-qhsjie=ih\u007ftcz-Yh~\u007fd}idrc'-~dmex\u007fIhey=`h~i-\u007fh=crc0chaq#\u0010\u0007Mlolphiho-slph'-~dmex\u007fIhey"
               )
            )
         );
      }

      if (i > abyte.length) {
         throw new sprrdn(
            sprbjy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e[#T\"Nm^(Y?C=Nc"),
            new IllegalArgumentException(
               sprbwn.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "_ly-qhsjie=ih\u007ftcz-Yh~\u007fd}idrc'-iex-qhsjie=}|\u007f|`xyx\u007f=`h~i-\u007fh=~plqax\u007f=yuls-r\u007f=hlx|a=yr-iex-ndgh=b{-iex-yhnytc|ytbs-|\u007fold#\u0010\u0007Mlolphiho-slph'-qhsjie"
               )
            )
         );
      }

      byte[] abyte2 = new byte[i];
      boolean flag = true;
      byte[] abyte1 = abyte2;

      int j;
      for (int k = j = 0; k < i; k = j) {
         byte b0;
         this.spr_u2509__u2505_/* $VF was: spr┉┅ */(b0 = (byte)(abyte[j] & 0xFF ^ this.spr_u2247__u2505_/* $VF was: spr≇┅ */() & 0xFF));
         abyte1[j++] = b0;
      }

      return abyte1;
   }

   public byte[] spr_u258C__u2504_/* $VF was: spr▌┄ */(byte[] abyte, int i) throws sprrdn {
      if (abyte == null) {
         throw new sprrdn(
            sprbjy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e[#T\"Nm_#Y?C=Nc"),
            new IllegalArgumentException(
               sprbwn.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "_ly-qhsjie=ih\u007ftcz-Xc~\u007fd}idrc'-iex-ma|dsYxui-pxny=ox-sbs sxqa3\u0000\u0017]|\u007f|`xyx\u007f=c|`x7=}qltcihey"
               )
            )
         );
      }

      if (i > abyte.length) {
         throw new sprrdn(
            sprbjy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e[#T\"Nm_#Y?C=Nc"),
            new IllegalArgumentException(
               sprbwn.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "_ly-qhsjie=ih\u007ftcz-Xc~\u007fd}idrc'-Iex-qhsjie=}|\u007f|`xyx\u007f=`h~i-\u007fh=~plqax\u007f=yuls-r\u007f=hlx|a=yr-iex-ndgh=b{-iex-yhnytc|ytbs-|\u007fold#\u0010\u0007Mlolphiho-slph'-qhsjie"
               )
            )
         );
      }

      byte[] abyte2 = new byte[i];
      int l = 1;
      byte[] abyte1 = abyte2;

      int j;
      for (int k = j = 0; k < i; k = j) {
         byte b0 = abyte[j];
         l = j;
         byte b1 = (byte)(abyte[j] & 0xFF ^ this.spr_u2247__u2505_/* $VF was: spr≇┅ */() & 0xFF);
         j++;
         abyte1[l] = b1;
         this.spr_u2509__u2505_/* $VF was: spr┉┅ */(b0);
      }

      return abyte1;
   }

   public static sprygn spr_u25A8__u2505_/* $VF was: spr▨┅ */(String s) throws sprtdn {
      sprygn sprygn = new sprygn();
      if (s == null) {
         throw new sprtdn(sprbjy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019R$Im_#N?CmH(K8S?_>\u001a,\u001a=[>I:U?^c"));
      }

      sprygn.spr_u2103__u2505_/* $VF was: spr℃┅ */(s);
      return sprygn;
   }

   public void spr_u2103__u2505_/* $VF was: spr℃┅ */(String s) {
      byte[] abyte = sprdym.spr_u2157__u2505_/* $VF was: spr⅗┅ */(s);

      int i;
      for (int j = i = 0; j < s.length(); j = i) {
         this.spr_u2509__u2505_/* $VF was: spr┉┅ */(abyte[i++]);
      }
   }

   public static sprygn spr_u2156__u2505_/* $VF was: spr⅖┅ */(String s, sprvzm sprvzm) throws Exception {
      spreen spreen = sprvzm.spr_u2026_;
      byte[] abyte2 = new byte[12];
      boolean flag = true;
      sprvzm.spr_u21AE_ = abyte2;
      byte[] abyte = sprvzm.spr_u21AE_;
      sprygn sprygn = new sprygn();
      if (s == null) {
         throw new sprtdn(sprbwn.spr_u2156__u201C_/* $VF was: spr⅖“ */("Yudn-xci\u007fd-ohlxt\u007fx~=l=}|~nzr\u007fy#"));
      }

      sprygn.spr_u2103__u2505_/* $VF was: spr℃┅ */(s);
      sprvzm.spr_u253D__u2504_/* $VF was: spr┽┄ */(spreen, abyte);
      byte[] abyte1;
      if ((abyte1 = sprygn.spr_u2585__u2504_/* $VF was: spr▅┄ */(abyte, abyte.length))[11] != (byte)(sprvzm.spr_u201C_ >> 24 & 0xFF)) {
         if ((sprvzm.spr_u224C_ & 8) != 8) {
            throw new sprtdn(sprbjy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019R(\u001a=[>I:U?^m^$^mT\"NmW,N.Rc"));
         }

         if (abyte1[11] != (byte)(sprvzm.spr_u2328_ >> 8 & 0xFF)) {
            throw new sprtdn(sprbwn.spr_u2156__u201C_/* $VF was: spr⅖“ */("Yuh=}|~nzr\u007fy-ydy-sbi-plinu#"));
         }
      }

      return sprygn;
   }

   private void spr_u2509__u2505_(byte arg0) {
      this.spr_u2031_[0] = (long)this.spr_u201D_.spr_u21C6__u2505_((int)(this.spr_u2031_[0] & 4294967295L), (byte)arg0);
      this.spr_u2031_[1] = (this.spr_u2031_[1] & 4294967295L) + (long)((byte)((int)(this.spr_u2031_[0] & 4294967295L)) & 255);
      this.spr_u2031_[1] = (this.spr_u2031_[1] & 4294967295L) * 134775813L + 1L;
      this.spr_u2031_[2] = (long)this.spr_u201D_.spr_u21C6__u2505_((int)(this.spr_u2031_[2] & 4294967295L), (byte)((int)((this.spr_u2031_[1] & 4294967295L) >> 24)));
   }

   private byte spr_u2247__u2505_() {
      int var1;
      return (byte)(((var1 = ((int)(this.spr_u2031_[2] & 4294967295L & 65535L) & '\uffff' | 2) & '\uffff') & '\uffff') * (var1 & '\uffff' ^ 1) >> 8);
   }

   private sprygn() {
      super();
      long[] recoveredValue0 = new long[3];
      recoveredValue0[0] = 305419896L;
      recoveredValue0[1] = 591751049L;
      recoveredValue0[2] = 878082192L;
      this.spr_u2031_ = recoveredValue0;
      com.spire.presentation.packages.sprven recoveredValue2 = new com.spire.presentation.packages.sprven();
      this.spr_u201D_ = recoveredValue2;
      return;
   }

}
