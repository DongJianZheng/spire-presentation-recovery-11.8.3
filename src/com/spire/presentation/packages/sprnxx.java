package com.spire.presentation.packages;

public class sprnxx extends sprppx implements sprzha {
   private long spr_u2026_;
   private long spr_u203C_;
   private byte[] spr_u201D_;
   public static final int spr_u2031_ = 4113;

   @Override
   public void spr_u2590__u2584_/* $VF was: spr▐▄ */(sprujo sprujo) throws Exception {
      if (this.spr_u2517__u203C_/* $VF was: spr┗‼ */()) {
         this.spr_u203C_ = sprujo.spr_u00AC__u2518_/* $VF was: spr¬┘ */();
         this.spr_u201D_ = sprujo.spr_u2046__u2514_/* $VF was: spr⁆└ */(this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2031__u2013_/* $VF was: spr‱– */() - 4);
      } else {
         this.spr_u233A__u00AE_/* $VF was: spr⌺® */(sprujo.spr_u2046__u2514_/* $VF was: spr⁆└ */(this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2031__u2013_/* $VF was: spr‱– */()));
      }
   }

   @Override
   public long spr_u2595__u00A9_/* $VF was: spr▕© */() {
      return this.spr_u2026_;
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() throws Exception {
      if (this.spr_u2517__u203C_/* $VF was: spr┗‼ */()) {
         long i = this.spr_u201D_ != null ? this.spr_u201D_.length & 4294967295L : 0L;
         return (int)(i & 4294967295L) + 4;
      } else {
         return this.spr_u2534__u00AE_/* $VF was: spr┴® */().length;
      }
   }

   public byte[] spr_u2534__u00AE_/* $VF was: spr┴® */() throws Exception {
      return sprwfp.spr_u2524__u2503_/* $VF was: spr┤┃ */(this.spr_u201D_, (int)(this.spr_u203C_ & 4294967295L), 1);
   }

   public boolean spr_u2517__u203C_/* $VF was: spr┗‼ */() {
      return this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u232C__u2527_/* $VF was: spr⌬┧ */() == 1;
   }

   public sprnxx() {
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2585__u06E9_/* $VF was: spr▅۩ */(4113);
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u244A__u2544_/* $VF was: spr⑊╄ */((short)1);
   }

   public void spr_u2591__u2588_/* $VF was: spr░█ */(byte[] abyte, long i) throws Exception {
      this.spr_u201D_ = abyte;
      this.spr_u203C_ = i;
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u215B__u2505_/* $VF was: spr⅛┅ */(this.spr_u222B__u2518_/* $VF was: spr∫┘ */());
   }

   @Override
   public void spr_u00B6__u2122_/* $VF was: spr¶™ */(long i) {
      this.spr_u2026_ = i;
   }

   public void spr_u2444__u2589_/* $VF was: spr⑄▉ */(byte[] abyte) throws Exception {
      this.spr_u201D_ = null;
      if (abyte != null) {
         byte[] abyte1 = new byte[abyte.length];
         boolean flag = true;
         this.spr_u201D_ = abyte1;
         System.arraycopy(abyte, 0, this.spr_u201D_, 0, abyte.length);
      }

      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u215B__u2505_/* $VF was: spr⅛┅ */(this.spr_u222B__u2518_/* $VF was: spr∫┘ */());
   }

   public void spr_u2520__u2589_/* $VF was: spr┠▉ */(boolean i) {
      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u244A__u2544_/* $VF was: spr⑊╄ */((short)(i ? 1 : 0));
   }

   public void spr_u233A__u00AE_/* $VF was: spr⌺® */(byte[] abyte) throws Exception {
      this.spr_u201D_ = null;
      this.spr_u203C_ = 0L;
      if (abyte != null) {
         this.spr_u201D_ = sprwfp.spr_u222C__u2503_/* $VF was: spr∬┃ */(abyte, 1);
         this.spr_u203C_ = abyte.length;
      }

      this.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u215B__u2505_/* $VF was: spr⅛┅ */(this.spr_u222B__u2518_/* $VF was: spr∫┘ */());
   }

   @Override
   public void spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja sprfgja) throws Exception {
      if (this.spr_u201D_ == null) {
         String s = sprrgda.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "X y,j)b?j1b*eed#+ s1n7e$gex1d7j\"ne|,\u007f-+ f5\u007f<+!j1jk+\u0013b |eP(xh{5\u007f\u0018+w%t;k8q+\u0000s\ng D'a\u0016\u007f\"'e9k:u%v<eN=H*e1y*g\u0016\u007f\"'e9k:u%q;e]'j\u0015y*a h1X1lk"
         );
         throw new sprftaa(s);
      }

      if (this.spr_u2517__u203C_/* $VF was: spr┗‼ */()) {
         sprfgja.spr_u2121__u251A_/* $VF was: spr℡┚ */(this.spr_u203C_);
         sprfgja.spr_u2551__u2444_/* $VF was: spr║⑄ */(this.spr_u201D_);
      } else {
         sprfgja.spr_u2551__u2444_/* $VF was: spr║⑄ */(this.spr_u2534__u00AE_/* $VF was: spr┴® */());
      }
   }

   public byte[] spr_u215F__u2588_/* $VF was: spr⅟█ */() {
      if (this.spr_u201D_ == null) {
         return null;
      }

      byte[] abyte1 = new byte[this.spr_u201D_.length];
      boolean flag = true;
      byte[] abyte = abyte1;
      System.arraycopy(this.spr_u201D_, 0, abyte, 0, this.spr_u201D_.length);
      return abyte;
   }
}
