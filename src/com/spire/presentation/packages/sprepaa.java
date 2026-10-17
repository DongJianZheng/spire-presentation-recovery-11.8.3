package com.spire.presentation.packages;

public class sprepaa {
   public long spr_u00A9_;
   public sprbuaa spr_u2019_;
   public long spr_u00B6_;
   public long spr_u201C_;
   public int spr_u2018_;
   public long spr_u2020_;
   public long spr_u2026_;
   public long spr_u203C_;
   public int spr_u201D_;
   public String spr_u2031_;

   public void spr_u2449__u2543_/* $VF was: spr⑉╃ */(int i, byte[] abyte) {
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, i + 0, (int)(this.spr_u2019_.spr_u2031_ & 4294967295L));
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, i + 4, (int)(this.spr_u201C_ & 4294967295L));
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, i + 8, this.spr_u201D_);
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, i + 12, this.spr_u2018_);
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, i + 16, (int)(this.spr_u2026_ & 4294967295L));
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, i + 20, (int)(this.spr_u00A9_ & 4294967295L));
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, i + 24, (int)(this.spr_u2020_ & 4294967295L));
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, i + 28, (int)(this.spr_u203C_ & 4294967295L));
      byte[] a;
      System.arraycopy(a = new sprfkha().spr_u2544__u215C_/* $VF was: spr╄⅜ */(this.spr_u2031_.toCharArray()), 0, abyte, i + 32, a.length);
      sprtxaa.spr_u233E__u25A5_/* $VF was: spr⌾▥ */(abyte, i + 32 + a.length, (short)0);
   }

   public sprepaa() {
      this.spr_u2019_.spr_u3180__u258C_/* $VF was: sprㆀ▌ */(true);
      this.spr_u201C_ = 0L;
      this.spr_u201D_ = 26625;
      this.spr_u2018_ = 32772;
      this.spr_u2026_ = 40L;
      this.spr_u00A9_ = 1L;
      this.spr_u2020_ = 0L;
      this.spr_u203C_ = 0L;
      this.spr_u2031_ = "Microsoft Base Cryptographic Provider v1.0";
      this.spr_u00B6_ = 118L;
   }

   public static sprepaa spr_u25D0__u258D_/* $VF was: spr◐▍ */(spreen spreen, long i) throws Exception {
      long j = 32L;
      sprepaa a = new sprepaa();
      a.spr_u2019_ = sprbuaa.spr_u2523__u2588_/* $VF was: spr┣█ */(spreen);
      a.spr_u201C_ = sprtxaa.spr_u253E__u2504_/* $VF was: spr┾┄ */(spreen);
      a.spr_u201D_ = sprtxaa.spr_u253E__u2504_/* $VF was: spr┾┄ */(spreen);
      a.spr_u2018_ = sprtxaa.spr_u253E__u2504_/* $VF was: spr┾┄ */(spreen);
      a.spr_u2026_ = sprtxaa.spr_u253E__u2504_/* $VF was: spr┾┄ */(spreen);
      if ((a.spr_u2026_ & 4294967295L) == 0L) {
         a.spr_u2026_ = 40L;
      }

      a.spr_u00A9_ = sprtxaa.spr_u253E__u2504_/* $VF was: spr┾┄ */(spreen);
      a.spr_u2020_ = sprtxaa.spr_u253E__u2504_/* $VF was: spr┾┄ */(spreen);
      a.spr_u203C_ = sprtxaa.spr_u253E__u2504_/* $VF was: spr┾┄ */(spreen);
      int k = (int)(((i & 4294967295L) - (j & 4294967295L) & 4294967295L) / 2L - 1L);
      char[] achar = new sprfkha().spr_u25A5__u215B_/* $VF was: spr▥⅛ */(sprtxaa.spr_u2534__u25A5_/* $VF was: spr┴▥ */(spreen, k * 2), 0, k * 2);
      sprtxaa.spr_u2534__u25A5_/* $VF was: spr┴▥ */(spreen, 2);
      a.spr_u2031_ = new String(achar);
      return a;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 4 << 4 ^ 1;
      int k1 = 4 << 3;
      int l1 = (2 ^ 5) << 4 ^ 2 << 2 ^ 1;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 32 + this.spr_u2031_.length() * 2 + 2;
   }

   public boolean spr_u2551__u258C_/* $VF was: spr║▌ */() {
      if (this.spr_u2019_.spr_u2584__u258C_/* $VF was: spr▄▌ */()) {
         return false;
      }

      switch (this.spr_u2018_) {
         case 0:
         case 32772:

            return true;
         default:
            return false;
      }
   }
}
