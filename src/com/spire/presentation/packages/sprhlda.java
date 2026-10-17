package com.spire.presentation.packages;

public class sprhlda extends spreen {
   private static final int spr_u2020_ = 4;
   private byte[] spr_u2026_;
   private boolean spr_u203C_;
   private sprpdja spr_u201D_;
   private boolean spr_u2031_;

   public byte[] spr_u2584__u222B_/* $VF was: spr▄∫ */() {
      return this.spr_u201D_.spr_u2584__u222B_/* $VF was: spr▄∫ */();
   }

   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u201D_.spr_u215C__u2501_/* $VF was: spr⅜━ */(0L);
      this.spr_u201D_.spr_u25CF__u2501_/* $VF was: spr●━ */(0L);
   }

   @Override
   public int spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) {
      if (this.spr_u203C_) {
         return this.spr_u201D_.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, i, j);
      } else {
         throw new spreica(sprzvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015P&QgZ7P5T3\\([4\u0015&G\"\u0015)Z3\u0015&Y+Z0P#\u0015%LgA/\\4\u00154A5P&X"));
      }
   }

   public void spr_u2579__u215D_/* $VF was: spr╹⅝ */(long i) {
      this.spr_u2102__u215D_/* $VF was: sprℂ⅝ */(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(i >> 32, 12));
      this.spr_u2102__u215D_/* $VF was: sprℂ⅝ */(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(i, 12));
   }

   @Override
   public void spr_u222D__u00AE_/* $VF was: spr∭® */() {
      this.spr_u201D_.spr_u222D__u00AE_/* $VF was: spr∭® */();
   }

   public void spr_u252B__u215D_/* $VF was: spr┫⅝ */(short i) {
      if (this.spr_u2026_ == null) {
         byte[] abyte = new byte[4];
         boolean flag = true;
         this.spr_u2026_ = abyte;
      }

      this.spr_u2026_[0] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(i >> 8, 9);
      this.spr_u2026_[1] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(Short.valueOf((short)i), 7);
      this.spr_u215F__u00A9_/* $VF was: spr⅟© */(this.spr_u2026_, 0, 2);
   }

   public short spr_u2592__u2503_/* $VF was: spr▒┃ */() {
      byte[] abyte;
      return spresca.spr_u2158__u2157_/* $VF was: spr⅘⅗ */(
         spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */((abyte = this.spr_u2476__u215D_/* $VF was: spr⑶⅝ */(2))[0], 6) << 8 | spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[1], 6), 9
      );
   }

   @Override
   public void spr_u215F__u00A9_/* $VF was: spr⅟© */(byte[] abyte, int i, int j) {
      if (this.spr_u2031_) {
         this.spr_u201D_.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, i, j);
      } else {
         throw new spreica(
            sprhgaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "J\u0002t\u0004xPr\u0000x\u0002|\u0004t\u001fs\u0003=\u0011o\u0015=\u001er\u0004=\u0011q\u001cr\u0007x\u0014=\u0012dPi\u0018t\u0003=\u0003i\u0002x\u0011p"
            )
         );
      }
   }

   public void spr_u25A1__u00A9_/* $VF was: spr□© */(byte[] abyte) {
      this.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, 0, abyte.length);
   }

   @Override
   public void spr_u25CF__u2501_/* $VF was: spr●━ */(long i) {
      this.spr_u201D_.spr_u25CF__u2501_/* $VF was: spr●━ */(i);
   }

   public byte[] spr_u2046__u2514_/* $VF was: spr⁆└ */(int i) {
      byte[] abyte1 = new byte[i];
      boolean flag = true;
      byte[] abyte = abyte1;
      if (this.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, 0, i) != i) {
         throw new sprjmda(sprzvo.spr_u2156__u201C_/* $VF was: spr⅖“ */("W2S!P5\u00152[#P5G2["));
      } else {
         return abyte;
      }
   }

   @Override
   public long spr_u2031__u2013_/* $VF was: spr‱– */() {
      return this.spr_u201D_.spr_u2031__u2013_/* $VF was: spr‱– */();
   }

   public sprhlda(byte[] abyte) {
      sprhlda sprhlda;
      if (abyte != null) {
         sprhlda = this;
         this.spr_u201D_ = new sprpdja(abyte);
      } else {
         sprhlda = this;
         this.spr_u201D_ = new sprpdja();
      }

      sprhlda.spr_u203C_ = true;
      this.spr_u2031_ = false;
   }

   public boolean spr_u244A__u2508_/* $VF was: spr⑊┈ */() {
      return this.spr_u25A6_/* $VF was: spr▦ */() >= this.spr_u2031__u2013_/* $VF was: spr‱– */();
   }

   public void spr_u2583__u215C_/* $VF was: spr▃⅜ */(byte i) {
      if (this.spr_u2026_ == null) {
         byte[] abyte = new byte[4];
         boolean flag = true;
         this.spr_u2026_ = abyte;
      }

      this.spr_u2026_[0] = (byte)i;
      this.spr_u215F__u00A9_/* $VF was: spr⅟© */(this.spr_u2026_, 0, 1);
   }

   public int spr_u232C__u2503_/* $VF was: spr⌬┃ */() {
      byte[] abyte;
      return spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */((abyte = this.spr_u2476__u215D_/* $VF was: spr⑶⅝ */(4))[0], 6) << 24
         | spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[1], 6) << 16
         | spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[2], 6) << 8
         | spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[3], 6);
   }

   public byte spr_u3028__u215C_/* $VF was: spr〨⅜ */() {
      return this.spr_u2476__u215D_/* $VF was: spr⑶⅝ */(1)[0];
   }

   @Override
   public void spr_u215C__u2501_/* $VF was: spr⅜━ */(long i) {
      this.spr_u201D_.spr_u215C__u2501_/* $VF was: spr⅜━ */(i);
   }

   @Override
   public long spr_u2509__u2502_/* $VF was: spr┉│ */(long i, int j) {
      return this.spr_u201D_.spr_u2509__u2502_/* $VF was: spr┉│ */(i, j);
   }

   public int spr_u253C__u215D_/* $VF was: spr┼⅝ */() {
      byte[] abyte;
      return spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */((abyte = this.spr_u2476__u215D_/* $VF was: spr⑶⅝ */(3))[0], 6) << 16
         | spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[1], 6) << 8
         | spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[2], 6);
   }

   @Override
   public boolean spr_u201D__u2502_/* $VF was: spr”│ */() {
      return this.spr_u2031_;
   }

   @Override
   public boolean spr_u251D__u2502_/* $VF was: spr┝│ */() {
      return this.spr_u203C_;
   }

   @Override
   public long spr_u25A6_/* $VF was: spr▦ */() {
      return this.spr_u201D_.spr_u25A6_/* $VF was: spr▦ */();
   }

   public void spr_u2102__u215D_/* $VF was: sprℂ⅝ */(int i) {
      if (this.spr_u2026_ == null) {
         byte[] abyte = new byte[4];
         boolean flag = true;
         this.spr_u2026_ = abyte;
      }

      this.spr_u2026_[0] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(i >> 24, 9);
      this.spr_u2026_[1] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(i >> 16, 9);
      this.spr_u2026_[2] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(i >> 8, 9);
      this.spr_u2026_[3] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(i, 9);
      this.spr_u215F__u00A9_/* $VF was: spr⅟© */(this.spr_u2026_, 0, 4);
   }

   public sprhlda() {
      this.spr_u201D_ = new sprpdja(0);
      this.spr_u203C_ = false;
      this.spr_u2031_ = true;
   }

   @Override
   public boolean spr_u2046__u2502_/* $VF was: spr⁆│ */() {
      return this.spr_u201D_.spr_u2046__u2502_/* $VF was: spr⁆│ */();
   }

   public void spr_u2551__u215D_/* $VF was: spr║⅝ */(int i) {
      if (this.spr_u2026_ == null) {
         byte[] abyte = new byte[4];
         boolean flag = true;
         this.spr_u2026_ = abyte;
      }

      this.spr_u2026_[0] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(i >> 16, 9);
      this.spr_u2026_[1] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(i >> 8, 9);
      this.spr_u2026_[2] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(i, 9);
      this.spr_u215F__u00A9_/* $VF was: spr⅟© */(this.spr_u2026_, 0, 3);
   }

   private byte[] spr_u2476__u215D_(int arg0) {
      if (arg0 > 4) {
         throw new sprquha(sprhgaa.spr_u2156__u201C_("%P\u007f\ti\u0015nPp\u0011e\u0019p\u0005p"));
      } else {
         if (this.spr_u2026_ == null) {
            byte[] var10001 = new byte[4];
            boolean var10003 = true;
            this.spr_u2026_ = var10001;
         }

         if (this.spr_u2586__u00AC_(this.spr_u2026_, 0, arg0) != arg0) {
            String var10002 = sprzvo.spr_u2156__u201C_("W2S!P5\u00152[#P5G2[");
            Object[] var2 = new Object[0];
            boolean var10005 = true;
            throw new sprjmda(sprraia.spr_u215C__u2031__uFEFF__u2014_(var10002, var2));
         } else {
            return this.spr_u2026_;
         }
      }
   }
}
