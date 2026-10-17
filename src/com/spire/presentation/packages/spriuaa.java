package com.spire.presentation.packages;

public class spriuaa {
   public spreyaa spr_u2026_;
   public sprepaa spr_u203C_;
   public long spr_u201D_;
   public sprvwaa spr_u2031_;

   public boolean spr_u21C7__u25A5_/* $VF was: spr⇇▥ */(sprazaa sprazaa) {
      spryxaa spryxaa = sprazaa.spr_u257F__u25A5_/* $VF was: spr╿▥ */(0);
      byte[] abyte4 = new byte[this.spr_u2026_.spr_u2031_.length + this.spr_u2026_.spr_u2026_.length];
      boolean flag = true;
      byte[] abyte = abyte4;
      System.arraycopy(this.spr_u2026_.spr_u2031_, 0, abyte, 0, this.spr_u2026_.spr_u2031_.length);
      System.arraycopy(this.spr_u2026_.spr_u2026_, 0, abyte, this.spr_u2026_.spr_u2031_.length, this.spr_u2026_.spr_u2026_.length);
      byte[] abyte1 = spryxaa.spr_u2589__u2506_/* $VF was: spr▉┆ */(abyte);
      abyte4 = new byte[this.spr_u2026_.spr_u2031_.length];
      flag = true;
      byte[] abyte2 = abyte4;
      System.arraycopy(abyte1, 0, abyte2, 0, abyte2.length);
      byte[] abyte3 = new spriaia().spr_u2518__u215C_/* $VF was: spr┘⅜ */(abyte2);

      int a;
      for (int j = a = 0; j < abyte3.length; j = ++a) {
         if (abyte3[a] != abyte1[abyte2.length + a]) {
            return false;
         }
      }

      return true;
   }

   public spriuaa() {
   }

   public static spriuaa spr_u2523__u2588_/* $VF was: spr┣█ */(spreen spreen) throws Exception {
      spriuaa a = new spriuaa();
      a.spr_u2031_ = sprvwaa.spr_u2523__u2588_/* $VF was: spr┣█ */(spreen);
      long ax = sprtxaa.spr_u253E__u2504_/* $VF was: spr┾┄ */(spreen);
      a.spr_u201D_ = sprtxaa.spr_u253E__u2504_/* $VF was: spr┾┄ */(spreen);
      a.spr_u203C_ = sprepaa.spr_u25D0__u258D_/* $VF was: spr◐▍ */(spreen, a.spr_u201D_);
      a.spr_u2026_ = spreyaa.spr_u258F__u258D_/* $VF was: spr▏▍ */(spreen, 20);
      return a;
   }

   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 12 + this.spr_u203C_.spr_u222B__u2518_/* $VF was: spr∫┘ */() + this.spr_u2026_.spr_u222B__u2518_/* $VF was: spr∫┘ */();
   }

   public long spr_u25D1__u258D_/* $VF was: spr◑▍ */() {
      return this.spr_u203C_.spr_u2019_.spr_u2031_;
   }

   public spriuaa(String s) {
      this.spr_u2031_ = new sprvwaa();
      this.spr_u2031_.spr_u2031_ = 2;
      this.spr_u2031_.spr_u201D_ = 2;
      this.spr_u203C_ = new sprepaa();
      this.spr_u201D_ = this.spr_u203C_.spr_u00B6_;
      this.spr_u2026_ = new spreyaa(s, this.spr_u203C_.spr_u2026_);
   }

   public void spr_u2449__u2543_/* $VF was: spr⑉╃ */(int i, byte[] abyte) {
      this.spr_u2031_.spr_u2449__u2543_/* $VF was: spr⑉╃ */(i + 0, abyte);
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, i + 4, (int)(this.spr_u25D1__u258D_/* $VF was: spr◑▍ */() & 4294967295L));
      sprtxaa.spr_u322B__u20E1__u25A5_/* $VF was: spr㈫⃡▥ */(abyte, i + 8, (int)(this.spr_u201D_ & 4294967295L));
      this.spr_u203C_.spr_u2449__u2543_/* $VF was: spr⑉╃ */(i + 12, abyte);
      this.spr_u2026_.spr_u2449__u2543_/* $VF was: spr⑉╃ */(i + 12 + (int)(this.spr_u201D_ & 4294967295L), abyte);
   }

   public sprazaa spr_u2505__u258D_/* $VF was: spr┅▍ */(String s) {
      if (s.length() > 255) {
         throw new IllegalStateException(sprpug.spr_u2156__u201C_/* $VF was: spr⅖“ */("LP}\u0018hYkKoWj\\8Qk\u0018lWw\u0018tWv_6"));
      } else if (!this.spr_u203C_.spr_u2551__u258C_/* $VF was: spr║▌ */()) {
         throw new IllegalStateException(sprjsg.spr_u2156__u201C_/* $VF was: spr⅖“ */("q?W$T!K#P4@qG#]!P>C#E!L8GqL0W9\u00040H6K#]%I\u007f"));
      } else {
         return new sprazaa(s, this.spr_u2026_.spr_u201D_, this.spr_u203C_.spr_u2026_);
      }
   }
}
